package com.ss.android.ugc.aweme.profile.viewmodel;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "主态主页喜欢TAB创建时候")
/* loaded from: classes33.dex */
public final class ProfileFavTabVisibleTrigger implements Trigger {
    public static final ProfileFavTabVisibleTrigger LIZ = new ProfileFavTabVisibleTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"ProfileVideoCollectionTabTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
