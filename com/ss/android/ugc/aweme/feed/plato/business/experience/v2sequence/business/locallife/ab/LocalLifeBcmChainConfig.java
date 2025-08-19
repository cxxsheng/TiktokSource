package com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.business.locallife.ab;

import X.C1015980cR7;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

@SettingsKey("local_life_bcm_chain_config")
/* loaded from: classes12.dex */
public final class LocalLifeBcmChainConfig {

    @Group(isDefault = true)
    public static final C1015980cR7 LIZ = new C1015980cR7(0, 0, 20, 1024, new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), 0, 0);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(476));

    public static C1015980cR7 LIZ() {
        return (C1015980cR7) LIZIZ.getValue();
    }
}
