package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import X.C965470b7e;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("homepage_mediumvideo_config")
/* loaded from: classes17.dex */
public final class MediumVideoChannelSetting {

    @Group(isDefault = true, value = "线上对照")
    public static final C965470b7e LIZ;
    public static final Lazy LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, X.0b7e] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new C965470b7e();
        }
        LIZ = (C965470b7e) callScope.getCallResult().value;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(754));
    }
}
