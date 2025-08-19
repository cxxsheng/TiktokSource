package com.bytedance.ies.ugc.nunki.impl.optimize;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("main_thread_delay_executor_by_vsync")
/* loaded from: classes.dex */
public final class MainThreadDelayExecutorByVSyncExp {
    public static final CopyOnWriteArrayList<Runnable> LIZ = new CopyOnWriteArrayList<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MainThreadDelayExecutorByVSyncExp$enable$2) new Function0<Boolean>() { // from class: com.bytedance.ies.ugc.nunki.impl.optimize.MainThreadDelayExecutorByVSyncExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            try {
                if (ABManager.getInstance().getIntValue(true, "main_thread_delay_executor_by_vsync", 31744, 0) == 1) {
                    z = true;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.nun.im.opt.MainThreadDelayExecutorByVSyncExp$enable$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return Boolean.valueOf(z);
        }
    });
}
