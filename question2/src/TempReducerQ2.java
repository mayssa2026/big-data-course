import java.io.IOException;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class TempReducerQ2 extends Reducer<Text, SumCountWritable, Text, Text> {

    private Text result = new Text();

    @Override
    public void reduce(Text key, Iterable<SumCountWritable> values, Context context)
            throws IOException, InterruptedException {
        long sum = 0;
        long count = 0;

        for (SumCountWritable val : values) {
            sum += val.getSum();
            count += val.getCount();
        }

        double avg = sum / 10.0 / count; // divide by 10 for °C
        result.set(String.valueOf(avg));
        context.write(key, result);
    }
}