package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.feed.experiment.C2RecommendEntrySettingSwitch;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ShowC2RecommendEntryRegistry extends AbstractC761502rS {
    public static volatile ShowC2RecommendEntryRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ShowC2RecommendEntryRegistry LJI() {
        if (LJ == null) {
            synchronized (ShowC2RecommendEntryRegistry.class) {
                if (LJ == null) {
                    LJ = new ShowC2RecommendEntryRegistry();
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
        if (C2RecommendEntrySettingSwitch.LIZ() && C2RecommendFeedNewEntryExp.LJFF()) {
            return true;
        }
        return false;
    }

    public ShowC2RecommendEntryRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117da1);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "show_c2_recommend_entry_setting_switch";
        this.LIZLLL = title;
    }
}
