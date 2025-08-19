package com.ss.android.ugc.aweme.enterprise.settings;

import X.C194846114v;
import X.C194849114y;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("clue_btm_chain_config")
/* loaded from: classes33.dex */
public final class EnterpriseBtmChainConfigSetting {

    @Group(isDefault = true)
    public static final C194849114y LIZ = new C194849114y(new C194846114v(10, false), new C194846114v(10, false));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(179));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(178));

    public static C194846114v LIZ() {
        return (C194846114v) LIZIZ.getValue();
    }
}
