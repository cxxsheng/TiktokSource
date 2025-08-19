package com.ss.android.ugc.aweme.search.component.ui.settings;

import X.C1201900hGz;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("search_ai_deepthink_config")
/* loaded from: classes20.dex */
public final class SearchAiDeepThinkConfigSettings {
    public static final SearchAiDeepThinkConfigSettings LIZ = new SearchAiDeepThinkConfigSettings();

    @Group(isDefault = true, value = "空")
    public static final C1201900hGz LIZIZ = new C1201900hGz();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(703));

    public static C1201900hGz LIZ() {
        return (C1201900hGz) LIZJ.getValue();
    }
}
