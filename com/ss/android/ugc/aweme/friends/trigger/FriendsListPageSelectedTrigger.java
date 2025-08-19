package com.ss.android.ugc.aweme.friends.trigger;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "个人主页点击朋友，展示朋友列表")
/* loaded from: classes33.dex */
public final class FriendsListPageSelectedTrigger implements Trigger {
    public static final FriendsListPageSelectedTrigger LIZ = new FriendsListPageSelectedTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
