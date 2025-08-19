package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@ABKey("aigc_ugc_fusion_inspire_card_operational_config")
/* loaded from: classes2.dex */
public final class AigcUgcFusionInspireCardOperationalConfig {
    public static final AigcUgcFusionInspireCardOperationalConfig INSTANCE = new AigcUgcFusionInspireCardOperationalConfig();

    @Group(isDefault = true, value = "默认")
    public static final InspireCardOperationalConfig Default = new InspireCardOperationalConfig("125058765", CollectionsKt__CollectionsJVMKt.listOf(43018), 9, 16);
    public static final Lazy opreationalConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(534));

    @JvmStatic
    public static /* synthetic */ void getOpreationalConfig$annotations() {
    }

    public static final InspireCardOperationalConfig getOpreationalConfig() {
        return (InspireCardOperationalConfig) opreationalConfig$delegate.getValue();
    }
}
