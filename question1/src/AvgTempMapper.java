import java.io.IOException;

import org.apache.hadoop.io.IntWritable;
import org.apache.hadoop.io.DoubleWritable;
import org.apache.hadoop.io.LongWritable;
import org.apache.hadoop.io.Text;

import org.apache.hadoop.mapreduce.Mapper;

public class AvgTempMapper extends Mapper<LongWritable, Text, Text, DoubleWritable> {

    private Text year = new Text();
    private DoubleWritable temperature = new DoubleWritable();

    public void map(LongWritable key, Text value, Context context)
            throws IOException, InterruptedException {

        String line = value.toString();

        try {

            String yearStr = line.substring(15, 19);
            String tempStr = line.substring(87, 92);

            int temp = Integer.parseInt(tempStr);

            if (temp != 9999) {

                double realTemp = temp / 10.0;

                year.set(yearStr);
                temperature.set(realTemp);

                context.write(year, temperature);
            }

        } catch (Exception e) {
            // ignore malformed lines
        }
    }
}