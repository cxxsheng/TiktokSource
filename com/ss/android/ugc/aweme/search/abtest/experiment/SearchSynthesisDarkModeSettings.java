package com.ss.android.ugc.aweme.search.abtest.experiment;

import X.C21286418Bv;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

@SettingsKey("search_synthesis_dark_mode_config")
/* loaded from: classes40.dex */
public final class SearchSynthesisDarkModeSettings {
    public static final Lazy LIZ;
    public static final C21286418Bv LIZIZ;

    static {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(862));
        LIZ = lazy;
        C21286418Bv c21286418Bv = (C21286418Bv) SettingsManager.getInstance().getValueSafely("search_synthesis_dark_mode_config", C21286418Bv.class, null);
        if (c21286418Bv == null) {
            c21286418Bv = (C21286418Bv) lazy.getValue();
        }
        LIZIZ = c21286418Bv;
    }
}
