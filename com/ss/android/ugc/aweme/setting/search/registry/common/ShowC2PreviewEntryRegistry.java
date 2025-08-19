package com.ss.android.ugc.aweme.setting.search.registry.common;

import X.AbstractC761502rS;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PreviewEntrySettingPageSwitchExp;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ShowC2PreviewEntryRegistry extends AbstractC761502rS {
    public static volatile ShowC2PreviewEntryRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static ShowC2PreviewEntryRegistry LJI() {
        if (LJ == null) {
            synchronized (ShowC2PreviewEntryRegistry.class) {
                if (LJ == null) {
                    LJ = new ShowC2PreviewEntryRegistry();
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

    public ShowC2PreviewEntryRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117d9f);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "show_c2_preview_entry_setting_switch";
        this.LIZLLL = title;
    }

    @Override // X.AbstractC761402rR, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        if (((Boolean) C2PreviewEntrySettingPageSwitchExp.LIZ.getValue()).booleanValue() && C2FeedSwitchPreviewEntry.LIZIZ()) {
            return true;
        }
        return false;
    }
}
