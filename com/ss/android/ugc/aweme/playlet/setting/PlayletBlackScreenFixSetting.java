package com.ss.android.ugc.aweme.playlet.setting;

import X.C1697380uA9;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@SettingsKey("playlet_black_screen_fix_config")
/* loaded from: classes28.dex */
public final class PlayletBlackScreenFixSetting {

    @Group(isDefault = true)
    public static final C1697380uA9 LIZ = new C1697380uA9(true, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(755));

    public static C1697380uA9 LIZ() {
        return (C1697380uA9) LIZIZ.getValue();
    }
}
