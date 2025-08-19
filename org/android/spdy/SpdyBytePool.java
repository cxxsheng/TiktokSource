package org.android.spdy;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Random;
import java.util.TreeSet;

/* loaded from: classes3.dex */
public class SpdyBytePool {
    public static Object lock = new Object();
    public static volatile SpdyBytePool gInstance = null;
    public static Random rand = new Random();
    public SpdyByteArray std = new SpdyByteArray();
    public long reused = 0;
    public TreeSet<SpdyByteArray> pool = new TreeSet<>();

    public static SpdyBytePool getInstance() {
        if (gInstance == null) {
            synchronized (lock) {
                if (gInstance == null) {
                    gInstance = new SpdyBytePool();
                }
            }
        }
        return gInstance;
    }

    public void recycle(SpdyByteArray spdyByteArray) {
        synchronized (lock) {
            this.pool.add(spdyByteArray);
            while (this.pool.size() > 100) {
                if (rand.nextBoolean()) {
                    this.pool.pollFirst();
                } else {
                    this.pool.pollLast();
                }
            }
        }
    }

    public SpdyByteArray getSpdyByteArray(int i) {
        SpdyByteArray spdyByteArrayCeiling;
        synchronized (lock) {
            SpdyByteArray spdyByteArray = this.std;
            spdyByteArray.length = i;
            spdyByteArrayCeiling = this.pool.ceiling(spdyByteArray);
            if (spdyByteArrayCeiling == null) {
                spdyByteArrayCeiling = new SpdyByteArray(i);
            } else {
                this.pool.remove(spdyByteArrayCeiling);
                this.reused += i;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSpdyByteArray: ");
        sb.append(spdyByteArrayCeiling);
        spduLog.Logi("libeasy", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("reused: ");
        sb2.append(this.reused);
        spduLog.Logi("libeasy", StringBuilderCache.release(sb2));
        return spdyByteArrayCeiling;
    }
}
