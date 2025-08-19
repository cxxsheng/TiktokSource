package com.ss.android.ugc.aweme.profile;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "主态主页的收藏的子tab被选中的时候")
/* loaded from: classes33.dex */
public final class ProfileCollectSubTabChangeTrigger implements Trigger {
    public static final ProfileCollectSubTabChangeTrigger LIZ = new ProfileCollectSubTabChangeTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[]{"ProfileVideoCollectionTabTrigger"};
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
