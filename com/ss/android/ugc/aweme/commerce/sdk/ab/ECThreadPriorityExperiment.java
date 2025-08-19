package com.ss.android.ugc.aweme.commerce.sdk.ab;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

@ABKey("ec_request_dynamic_thread_priority")
/* loaded from: classes.dex */
public final class ECThreadPriorityExperiment {
    public static final ECThreadPriorityExperiment LIZ = new ECThreadPriorityExperiment();

    @Group(isDefault = true, value = "关闭请求优先级优化")
    public static final ThreadPriorityConfig LIZIZ = new ThreadPriorityConfig(null, null, null, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy((ECThreadPriorityExperiment$VALUE$2) new Function0<ThreadPriorityConfig>() { // from class: com.ss.android.ugc.aweme.commerce.sdk.ab.ECThreadPriorityExperiment$VALUE$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ThreadPriorityConfig invoke() {
            try {
                ABManager aBManager = ABManager.getInstance();
                ThreadPriorityConfig threadPriorityConfig = ECThreadPriorityExperiment.LIZIZ;
                ThreadPriorityConfig threadPriorityConfig2 = (ThreadPriorityConfig) aBManager.getValueSafely(true, "ec_request_dynamic_thread_priority", 31744, ThreadPriorityConfig.class, threadPriorityConfig);
                if (threadPriorityConfig2 == null) {
                    ECThreadPriorityExperiment.LIZ.getClass();
                    return threadPriorityConfig;
                }
                return threadPriorityConfig2;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.ab.ECThreadPriorityExperiment$VALUE$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                ECThreadPriorityExperiment.LIZ.getClass();
                return ECThreadPriorityExperiment.LIZIZ;
            }
        }
    });

    public static ThreadPriorityConfig LIZ() {
        return (ThreadPriorityConfig) LIZJ.getValue();
    }
}
