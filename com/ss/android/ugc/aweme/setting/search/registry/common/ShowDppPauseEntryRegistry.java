package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.ab.DetailPagePauseEnableSetting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ShowDppPauseEntryRegistry extends AbstractC761502rS {
    public static volatile ShowDppPauseEntryRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ShowDppPauseEntryRegistry LJI() {
        if (LJ == null) {
            synchronized (ShowDppPauseEntryRegistry.class) {
                if (LJ == null) {
                    LJ = new ShowDppPauseEntryRegistry();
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

    public ShowDppPauseEntryRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117da4);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "show_dpp_pause_entry_setting_switch";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (DetailPagePauseConfig.LIZ() && ((Boolean) DetailPagePauseEnableSetting.LIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }
}
