package com.ss.android.ugc.aweme.search.api.absettings;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_middle_guess_word_count")
/* loaded from: classes20.dex */
public final class SuggestWordsCountSettings {
    public static final Lazy LIZ;

    static {
        AppContextManager.INSTANCE.isHotsoon();
        LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(641));
    }

    public static int LIZ() {
        if (SearchAbPreloadExp.LIZIZ) {
            return ((Number) LIZ.getValue()).intValue();
        }
        return SettingsManager.getInstance().getIntValue("search_middle_guess_word_count", 8);
    }
}
