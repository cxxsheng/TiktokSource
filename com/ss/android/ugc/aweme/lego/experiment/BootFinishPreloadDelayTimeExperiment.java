package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;

@ABKey("bootfinish_preload_delay_time")
/* loaded from: classes.dex */
public final class BootFinishPreloadDelayTimeExperiment {

    @Group(isDefault = true)
    public static final long DEFAULT = 0;
    public static final BootFinishPreloadDelayTimeExperiment INSTANCE = new BootFinishPreloadDelayTimeExperiment();
    public static final Lazy delayTime$delegate = LazyKt__LazyJVMKt.lazy((BootFinishPreloadDelayTimeExperiment$delayTime$2) new Function0<Long>() { // from class: com.ss.android.ugc.aweme.lego.experiment.BootFinishPreloadDelayTimeExperiment$delayTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() {
            return Long.valueOf(ABManager.getInstance().getLongValue(true, "bootfinish_preload_delay_time", 31744, 0L));
        }
    });

    @JvmStatic
    public static /* synthetic */ void getDelayTime$annotations() {
    }

    public static final long getDelayTime() {
        return ((Number) delayTime$delegate.getValue()).longValue();
    }
}
