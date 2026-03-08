import java.io.IOException;
import java.util.HashMap;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class TempMapperQ3 extends Mapper<Object, Text, Text, SumCountWritable> {

    private HashMap<String, SumCountWritable> yearMap = new HashMap<>();

    @Override
    public void map(Object key, Text value, Context context)
            throws IOException, InterruptedException {
        String line = value.toString();
        if (line.length() < 93) return;

        try {
            String yearStr = line.substring(15, 19);
            int temp = Integer.parseInt(line.substring(87, 92).trim());
            String quality = line.substring(92, 93);

            if (temp != 9999 && "01459".contains(quality)) {
                SumCountWritable sc = yearMap.getOrDefault(yearStr, new SumCountWritable(0, 0));
                sc.set(sc.getSum() + temp, sc.getCount() + 1);
                yearMap.put(yearStr, sc);
            }
        } catch (Exception e) { /* ignore invalid lines */ }
    }

    @Override
    protected void cleanup(Context context) throws IOException, InterruptedException {
        for (String year : yearMap.keySet()) {
            context.write(new Text(year), yearMap.get(year));
        }
    }
}