package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C2252141Cyf;
import com.ss.android.ugc.aweme.search.abtest.experiment.GuessSearchEntrySwitchExperiment;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchSettingsDisplayNameSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class SwitchGuessSearchRegistry extends AbstractC761502rS {
    public static volatile SwitchGuessSearchRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static SwitchGuessSearchRegistry LJI() {
        if (LJ == null) {
            synchronized (SwitchGuessSearchRegistry.class) {
                if (LJ == null) {
                    LJ = new SwitchGuessSearchRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return ((Boolean) GuessSearchEntrySwitchExperiment.LIZ.getValue()).booleanValue();
    }

    public SwitchGuessSearchRegistry() {
        String title = ((C2252141Cyf) SearchSettingsDisplayNameSettings.LIZIZ.getValue()).LIZ();
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_guess_search";
        this.LIZLLL = title;
    }
}
