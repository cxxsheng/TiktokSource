package com.ss.android.socialbase.appdownloader.util.parser.manifest;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.InputStream;

/* loaded from: classes41.dex */
public class CountingInputStream extends ProxyInputStream {
    public long count;

    public synchronized long getByteCount() {
        return this.count;
    }

    public synchronized long resetByteCount() {
        long j;
        j = this.count;
        this.count = 0L;
        return j;
    }

    public int getCount() {
        long byteCount = getByteCount();
        if (byteCount <= 2147483647L) {
            return (int) byteCount;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The byte count ");
        sb.append(byteCount);
        sb.append(" is too large to be converted to an int");
        throw new ArithmeticException(StringBuilderCache.release(sb));
    }

    public int resetCount() {
        long jResetByteCount = resetByteCount();
        if (jResetByteCount <= 2147483647L) {
            return (int) jResetByteCount;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The byte count ");
        sb.append(jResetByteCount);
        sb.append(" is too large to be converted to an int");
        throw new ArithmeticException(StringBuilderCache.release(sb));
    }

    public CountingInputStream(InputStream inputStream) {
        super(inputStream);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.ProxyInputStream
    public synchronized void afterRead(int i) {
        if (i != -1) {
            this.count += i;
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.manifest.ProxyInputStream, java.io.FilterInputStream, java.io.InputStream
    public synchronized long skip(long j) {
        long jSkip;
        jSkip = super.skip(j);
        this.count += jSkip;
        return jSkip;
    }
}
