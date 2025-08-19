package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C1IUN;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.experiment.BrowsingHistoryTitleSettings;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SwitchHistoryPlayRecordRegistry extends AbstractC761502rS {
    public static volatile SwitchHistoryPlayRecordRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static SwitchHistoryPlayRecordRegistry LJI() {
        if (LJFF == null) {
            synchronized (SwitchHistoryPlayRecordRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SwitchHistoryPlayRecordRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getPageUrl() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public SwitchHistoryPlayRecordRegistry() {
        String title = (String) BrowsingHistoryTitleSettings.LIZ.getValue();
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "switch_history_play_record";
        this.LIZLLL = title;
        this.LJ = "aweme://setting/browsing_history";
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (ABManager.getInstance().getBooleanValue(true, "user_with_play_history", 31744, true) || C1IUN.LIZJ.LLJJJ()) {
            return true;
        }
        return false;
    }
}
