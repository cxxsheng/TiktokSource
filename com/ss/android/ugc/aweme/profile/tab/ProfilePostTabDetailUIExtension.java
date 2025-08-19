package com.ss.android.ugc.aweme.profile.tab;

import com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension;
import com.ss.android.ugc.aweme.detail.extensions.ui.DetailUIConfig;
import com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam;

/* loaded from: classes6.dex */
public final class ProfilePostTabDetailUIExtension extends DetailFeedUIExtension<ProfileDetailParam> {
    @Override // com.ss.android.ugc.aweme.detail.extensions.ui.DetailFeedUIExtension
    public DetailUIConfig uiConfig() {
        DetailUIConfig detailUIConfig = new DetailUIConfig();
        detailUIConfig.setEnableAutoPlay(Boolean.TRUE);
        return detailUIConfig;
    }
}
