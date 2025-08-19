package com.ss.android.ugc.aweme.storytab.exp;

import X.C1D02;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("story24_tab_settings")
/* loaded from: classes44.dex */
public final class StoryTabSettings {

    @Group(isDefault = true, value = "默认")
    public static final C1D02 LIZ = new C1D02();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, (Function0) AFLambdaS346S0000000_48.get$arr$(665));

    public static C1D02 LIZ() {
        return (C1D02) LIZIZ.getValue();
    }
}
