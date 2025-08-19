package com.ss.android.ugc.aweme.setting.search.privacy;

import X.AbstractC729402mH;

/* loaded from: classes12.dex */
public final class PrivacyCollectItemCollectFolderManageRegistry extends AbstractC729402mH {
    public static volatile PrivacyCollectItemCollectFolderManageRegistry LJ;
    public final String LIZJ = "privacy_collect_item_collect_folder_manage";
    public final String LIZLLL = "收藏夹管理";

    public static PrivacyCollectItemCollectFolderManageRegistry LJI() {
        if (LJ == null) {
            synchronized (PrivacyCollectItemCollectFolderManageRegistry.class) {
                if (LJ == null) {
                    LJ = new PrivacyCollectItemCollectFolderManageRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // X.AbstractC729402mH, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }
}
