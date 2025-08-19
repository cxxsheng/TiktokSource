package com.ss.android.ugc.aweme.rewarded_ad.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.rewarded_ad.model.PangolinAdSdkConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;

@ABKey("pangolin_ad_sdk_config")
/* loaded from: classes43.dex */
public final class PangolinAdSdkConfigAb {
    public static final PangolinAdSdkConfigAb INSTANCE = new PangolinAdSdkConfigAb();

    @Group(isDefault = true, value = "默认")
    public static final PangolinAdSdkConfig LIZ = new PangolinAdSdkConfig(null, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(111));

    public final PangolinAdSdkConfig get() {
        return (PangolinAdSdkConfig) LIZIZ.getValue();
    }
}
