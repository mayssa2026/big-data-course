import java.io.IOException;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Mapper;

public class TempMapperQ2 extends Mapper<Object, Text, Text, SumCountWritable> {

    private Text year = new Text();
    private SumCountWritable sumCount = new SumCountWritable();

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
                year.set(yearStr);
                sumCount.set(temp, 1);
                context.write(year, sumCount);
            }
        } catch (Exception e) { /* ignore invalid lines */ }
    }
}