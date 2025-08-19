package com.ss.android.ugc.aweme.bizlogic.follow.greeting;

import X.C19388110mS;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("follow_btn_downgrade_config")
/* loaded from: classes33.dex */
public final class FamiliarFollowBtnDowngradeSettings {
    public static final FamiliarFollowBtnDowngradeSettings LIZ = new FamiliarFollowBtnDowngradeSettings();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS336S0000000_38.get$arr$(101));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(102));

    public final boolean LIZIZ() {
        return LIZ().LIZJ();
    }

    public final boolean LIZJ() {
        return LIZ().LJ();
    }

    public static C19388110mS LIZ() {
        C19388110mS c19388110mS = (C19388110mS) LIZIZ.getValue();
        if (c19388110mS == null) {
            return (C19388110mS) LIZJ.getValue();
        }
        return c19388110mS;
    }
}
