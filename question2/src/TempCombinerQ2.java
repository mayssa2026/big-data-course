import java.io.IOException;
import org.apache.hadoop.io.Text;
import org.apache.hadoop.mapreduce.Reducer;

public class TempCombinerQ2 extends Reducer<Text, SumCountWritable, Text, SumCountWritable> {

    private SumCountWritable result = new SumCountWritable();

    @Override
    public void reduce(Text key, Iterable<SumCountWritable> values, Context context)
            throws IOException, InterruptedException {
        long sum = 0;
        long count = 0;
        for (SumCountWritable val : values) {
            sum += val.getSum();
            count += val.getCount();
        }
        result.set(sum, count);
        context.write(key, result);
    }
}