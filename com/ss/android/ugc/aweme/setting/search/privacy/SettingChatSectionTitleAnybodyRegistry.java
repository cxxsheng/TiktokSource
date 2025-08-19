package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760002rD;
import X.C03BS;
import X.C1IVM;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.experiment.StrangerDisturbSetting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SettingChatSectionTitleAnybodyRegistry extends AbstractC760002rD {
    public static volatile SettingChatSectionTitleAnybodyRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static SettingChatSectionTitleAnybodyRegistry LJI() {
        if (LJFF == null) {
            synchronized (SettingChatSectionTitleAnybodyRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SettingChatSectionTitleAnybodyRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC759902rC, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZ() {
        return true;
    }

    @Override // X.AbstractC759902rC, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String LIZLLL() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    public SettingChatSectionTitleAnybodyRegistry() {
        C1IVM c1ivmLIZ = StrangerDisturbSetting.LIZ();
        String title = (c1ivmLIZ == null || (title = c1ivmLIZ.LJIIIIZZ()) == null) ? C03BS.LIZ(R.string.__res_0x7f117b83) : title;
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_anybody";
        this.LIZLLL = title;
        this.LJ = "stranger";
    }
}
