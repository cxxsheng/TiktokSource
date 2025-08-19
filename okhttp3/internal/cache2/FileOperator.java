package okhttp3.internal.cache2;

import java.io.IOException;
import java.nio.channels.FileChannel;
import okio.Buffer;

/* loaded from: classes41.dex */
public final class FileOperator {
    public final FileChannel fileChannel;

    public FileOperator(FileChannel fileChannel) {
        this.fileChannel = fileChannel;
    }

    public void read(long j, Buffer buffer, long j2) throws IOException {
        long j3 = j2;
        long j4 = j;
        if (j3 < 0) {
            throw new IndexOutOfBoundsException();
        }
        while (j3 > 0) {
            long jTransferTo = this.fileChannel.transferTo(j4, j3, buffer);
            j4 += jTransferTo;
            j3 -= jTransferTo;
        }
    }

    public void write(long j, Buffer buffer, long j2) throws IOException {
        long j3 = j2;
        long j4 = j;
        if (j3 >= 0 && j3 <= buffer.size()) {
            while (j3 > 0) {
                long jTransferFrom = this.fileChannel.transferFrom(buffer, j4, j3);
                j4 += jTransferFrom;
                j3 -= jTransferFrom;
            }
            return;
        }
        throw new IndexOutOfBoundsException();
    }
}
