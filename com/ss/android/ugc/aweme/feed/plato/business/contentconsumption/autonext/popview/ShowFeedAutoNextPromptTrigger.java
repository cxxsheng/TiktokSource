package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.autonext.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "用户连续下滑视频到达一定次数时")
/* loaded from: classes6.dex */
public final class ShowFeedAutoNextPromptTrigger implements Trigger {
    public static final ShowFeedAutoNextPromptTrigger LIZ = new ShowFeedAutoNextPromptTrigger();

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        return new String[0];
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }
}
