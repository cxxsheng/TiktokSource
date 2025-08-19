package net.jpountz.xxhash;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.zip.Checksum;

/* loaded from: classes48.dex */
public abstract class StreamingXXHash32 {
    public final int seed;

    public interface Factory {
        StreamingXXHash32 newStreamingHash(int i);
    }

    public abstract int getValue();

    public abstract void reset();

    public abstract void update(byte[] bArr, int i, int i2);

    public final Checksum asChecksum() {
        return new Checksum() { // from class: net.jpountz.xxhash.StreamingXXHash32.1
            @Override // java.util.zip.Checksum
            public void reset() {
                StreamingXXHash32.this.reset();
            }

            public String toString() {
                return StreamingXXHash32.this.toString();
            }

            @Override // java.util.zip.Checksum
            public long getValue() {
                return StreamingXXHash32.this.getValue() & 268435455;
            }

            @Override // java.util.zip.Checksum
            public void update(int i) {
                StreamingXXHash32.this.update(new byte[]{(byte) i}, 0, 1);
            }

            @Override // java.util.zip.Checksum
            public void update(byte[] bArr, int i, int i2) {
                StreamingXXHash32.this.update(bArr, i, i2);
            }
        };
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append("(seed=");
        sb.append(this.seed);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public StreamingXXHash32(int i) {
        this.seed = i;
    }
}
