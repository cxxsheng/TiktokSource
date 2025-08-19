package com.tt.miniapp.monitor.performance;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public final class JavaMemoryDegradationManager {
    public static final JavaMemoryDegradationManager INSTANCE = new JavaMemoryDegradationManager();
    public static final List<byte[]> mArrayList = new ArrayList();

    public final synchronized void free() {
        List<byte[]> list = mArrayList;
        if (list.isEmpty()) {
            return;
        }
        list.clear();
    }

    public final synchronized boolean allocate(long j) {
        int i = 0;
        if (!mArrayList.isEmpty()) {
            BdpLogger.e("JavaMemoryDegradation", "can not double allocate");
            return false;
        }
        int i2 = (int) (j / 1048576);
        if (i2 <= 0) {
            return false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mem: ");
        sb.append(j);
        BdpLogger.i("MemoryDegradation", StringBuilderCache.release(sb));
        do {
            mArrayList.add(new byte[1048576]);
            i++;
        } while (i < i2);
        return true;
    }
}
