import java.io.DataInput;
import java.io.DataOutput;
import java.io.IOException;
import org.apache.hadoop.io.Writable;

public class SumCountWritable implements Writable {
    private long sum;
    private long count;

    public SumCountWritable() {
        this.sum = 0;
        this.count = 0;
    }

    public SumCountWritable(long sum, long count) {
        this.sum = sum;
        this.count = count;
    }

    public long getSum() { return sum; }
    public long getCount() { return count; }
    public void set(long sum, long count) {
        this.sum = sum;
        this.count = count;
    }

    @Override
    public void write(DataOutput out) throws IOException {
        out.writeLong(sum);
        out.writeLong(count);
    }

    @Override
    public void readFields(DataInput in) throws IOException {
        sum = in.readLong();
        count = in.readLong();
    }

    @Override
    public String toString() {
        return sum + "\t" + count;
    }
}