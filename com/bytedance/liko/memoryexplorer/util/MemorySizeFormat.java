package com.bytedance.liko.memoryexplorer.util;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import org.eclipse.mat.SnapshotException;
import org.eclipse.mat.snapshot.ISnapshot;
import org.eclipse.mat.snapshot.model.IObject;

/* loaded from: classes49.dex */
public class MemorySizeFormat {
    public static String formatMB(long j) {
        return String.format("%.2f MB", Float.valueOf((j / 1024.0f) / 1024.0f));
    }

    public static String formatMBFromByte(long j) {
        return String.format("%.2f MB", Float.valueOf(j / 1024.0f));
    }

    public static String format(long j) {
        float f = j;
        if (f >= 1048576.0f) {
            return formatMB(j);
        }
        float f2 = f / 1024.0f;
        return String.format("%d bytes, %.2f KB, %.2f MB ", Long.valueOf(j), Float.valueOf(f2), Float.valueOf(f2 / 1024.0f));
    }

    public static String format(ISnapshot iSnapshot, int i) {
        IObject object;
        try {
            object = iSnapshot.getObject(i);
            try {
                return String.format("%s has leaked! Retained Heap Size: %s, Object : 0x%s", object.getClazz().getName(), format(object.getRetainedHeapSize()), Long.toHexString(iSnapshot.mapIdToAddress(i)));
            } catch (SnapshotException e) {
                e = e;
                CatcherTrace.reportThrowable(e, "c.b.lik1.mem2.uti.MemorySizeFormat", "for", "org/eclipse/mat/SnapshotException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("instance id : ");
                sb.append(object);
                return StringBuilderCache.release(sb);
            }
        } catch (SnapshotException e2) {
            e = e2;
            object = null;
        }
    }
}
