package com.ss.android.ugc.aweme.friends;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "融合页面，朋友列表被选中时触发")
/* loaded from: classes6.dex */
public final class MixPageFriendsListPageSelectedTrigger implements Trigger {
    public static final MixPageFriendsListPageSelectedTrigger LIZ = new MixPageFriendsListPageSelectedTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
