package com.ss.android.ugc.aweme.lego.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("bootfinish_delay_time")
/* loaded from: classes21.dex */
public final class BootFinishDelayTimeExperiment {

    @Group(isDefault = true)
    public static final long DEFAULT = 5000;
    public static final BootFinishDelayTimeExperiment INSTANCE = new BootFinishDelayTimeExperiment();
    public static final Lazy delayTime$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(990));

    @JvmStatic
    public static /* synthetic */ void getDelayTime$annotations() {
    }

    public static final long getDelayTime() {
        return ((Number) delayTime$delegate.getValue()).longValue();
    }
}
