package com.ttnet.org.chromium.base.memory;

import android.os.Debug;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.Log;
import java.io.IOException;

/* loaded from: classes3.dex */
public final class JavaHeapDumpGenerator {
    public static boolean generateHprof(String str) throws IOException {
        try {
            Debug.dumpHprofData(str);
            return true;
        } catch (IOException e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Error writing to file ");
            sb.append(str);
            sb.append(". Error: ");
            sb.append(e.getMessage());
            Log.i("JavaHprofGenerator", StringBuilderCache.release(sb), new Object[0]);
            return false;
        }
    }
}
