package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760002rD;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SettingChatSectionTitleStrangersRegistry extends AbstractC760002rD {
    public static volatile SettingChatSectionTitleStrangersRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static SettingChatSectionTitleStrangersRegistry LJI() {
        if (LJFF == null) {
            synchronized (SettingChatSectionTitleStrangersRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SettingChatSectionTitleStrangersRegistry();
                }
            }
        }
        return LJFF;
    }

    @Override // X.AbstractC759902rC, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZ() {
        return false;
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

    public SettingChatSectionTitleStrangersRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117b89);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_strangers";
        this.LIZLLL = title;
        this.LJ = "stranger";
    }
}
