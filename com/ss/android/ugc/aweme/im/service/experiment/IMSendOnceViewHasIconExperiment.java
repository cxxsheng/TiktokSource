package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("im_once_view_has_icon_experiment")
/* loaded from: classes24.dex */
public final class IMSendOnceViewHasIconExperiment {
    public static final IMSendOnceViewHasIconExperiment INSTANCE = new IMSendOnceViewHasIconExperiment();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(336));

    public final boolean getValue() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
