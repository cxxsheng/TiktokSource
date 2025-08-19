package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760002rD;
import X.C03BS;
import X.C1IVM;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.experiment.StrangerDisturbSetting;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SettingChatSectionTitleFollowingRegistry extends AbstractC760002rD {
    public static volatile SettingChatSectionTitleFollowingRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static SettingChatSectionTitleFollowingRegistry LJI() {
        if (LJFF == null) {
            synchronized (SettingChatSectionTitleFollowingRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SettingChatSectionTitleFollowingRegistry();
                }
            }
        }
        return LJFF;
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

    public SettingChatSectionTitleFollowingRegistry() {
        C1IVM c1ivmLIZ = StrangerDisturbSetting.LIZ();
        String title = (c1ivmLIZ == null || (title = c1ivmLIZ.LJIIIZ()) == null) ? C03BS.LIZ(R.string.__res_0x7f117b84) : title;
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_following";
        this.LIZLLL = title;
        this.LJ = "follow";
    }
}
