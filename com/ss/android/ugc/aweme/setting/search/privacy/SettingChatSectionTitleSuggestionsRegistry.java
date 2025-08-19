package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC760002rD;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SettingChatSectionTitleSuggestionsRegistry extends AbstractC760002rD {
    public static volatile SettingChatSectionTitleSuggestionsRegistry LJFF;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public static SettingChatSectionTitleSuggestionsRegistry LJI() {
        if (LJFF == null) {
            synchronized (SettingChatSectionTitleSuggestionsRegistry.class) {
                if (LJFF == null) {
                    LJFF = new SettingChatSectionTitleSuggestionsRegistry();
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

    public SettingChatSectionTitleSuggestionsRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117b8a);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "item_suggestions";
        this.LIZLLL = title;
        this.LJ = "mayfriend";
    }
}
