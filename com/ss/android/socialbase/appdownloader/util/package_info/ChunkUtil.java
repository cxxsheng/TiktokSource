package com.ss.android.socialbase.appdownloader.util.package_info;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;

/* loaded from: classes3.dex */
public class ChunkUtil {
    public static final void readCheckType(IntReader intReader, int i) throws IOException {
        int i2 = intReader.readInt();
        if (i2 == i) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Expected chunk of type 0x");
        sb.append(Integer.toHexString(i));
        sb.append(", read 0x");
        sb.append(Integer.toHexString(i2));
        sb.append(".");
        throw new IOException(StringBuilderCache.release(sb));
    }
}
