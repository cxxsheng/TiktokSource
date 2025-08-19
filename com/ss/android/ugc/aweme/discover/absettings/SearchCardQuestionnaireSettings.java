package com.ss.android.ugc.aweme.discover.absettings;

import X.C779750Uba;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchAbPreloadExp;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("search_card_add_questionnaire")
/* loaded from: classes13.dex */
public final class SearchCardQuestionnaireSettings {

    @Group(isDefault = true, value = "默认值")
    public static final C779750Uba LIZ = new C779750Uba(true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(453));

    public static boolean LIZ() {
        if (SearchAbPreloadExp.LIZIZ) {
            return ((C779750Uba) LIZIZ.getValue()).LIZ();
        }
        SettingsManager settingsManager = SettingsManager.getInstance();
        C779750Uba c779750Uba = LIZ;
        C779750Uba c779750Uba2 = (C779750Uba) settingsManager.getValueSafely("search_card_add_questionnaire", C779750Uba.class, c779750Uba);
        if (c779750Uba2 != null) {
            c779750Uba = c779750Uba2;
        }
        return c779750Uba.LIZ();
    }
}
