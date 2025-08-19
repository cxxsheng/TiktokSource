package com.ss.android.ugc.aweme.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("out_of_memory_error_heap_gc")
/* loaded from: classes.dex */
public final class OutOfMemoryErrorHeapGCExperiment {
    public static final Lazy LIZ;

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    static {
        new OutOfMemoryErrorHeapGCExperiment();
        LIZ = LazyKt__LazyJVMKt.lazy((OutOfMemoryErrorHeapGCExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ab.OutOfMemoryErrorHeapGCExperiment$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                int intValue = 0;
                try {
                    intValue = ABManager.getInstance().getIntValue(true, "out_of_memory_error_heap_gc", 31744, 0);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ab.OutOfMemoryErrorHeapGCExperiment$value$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                }
                return Integer.valueOf(intValue);
            }
        });
    }
}
