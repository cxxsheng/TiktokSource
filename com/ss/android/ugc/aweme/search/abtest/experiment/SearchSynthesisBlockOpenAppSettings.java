package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C2218261Bl7;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("search_jump_regulate")
/* loaded from: classes36.dex */
public final class SearchSynthesisBlockOpenAppSettings {
    public static final Lazy LIZ;
    public static final C2218261Bl7 LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(823));
        LIZ = lazy;
        C2218261Bl7 c2218261Bl7 = (C2218261Bl7) SettingsManager.getInstance().getValueSafely("search_jump_regulate", C2218261Bl7.class, null);
        if (c2218261Bl7 == null) {
            c2218261Bl7 = (C2218261Bl7) lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(c2218261Bl7, "<get-defaultValue>(...)");
        }
        LIZIZ = c2218261Bl7;
    }
}
