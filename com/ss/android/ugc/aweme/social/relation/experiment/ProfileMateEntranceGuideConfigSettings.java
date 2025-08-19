package com.ss.android.ugc.aweme.social.relation.experiment;

import X.C19431710tU;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("profile_mate_entrance_guide_config")
/* loaded from: classes33.dex */
public final class ProfileMateEntranceGuideConfigSettings {

    @Group(isDefault = true, value = "线上")
    public static final C19431710tU LIZ = new C19431710tU(null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) AFLambdaS336S0000000_38.get$arr$(688));

    public static C19431710tU LIZ() {
        return (C19431710tU) LIZIZ.getValue();
    }
}
