package com.ss.android.ugc.aweme.im.service.popview;

import X.C0LNW;
import com.bytedance.ies.popviewmanager.Trigger;
import com.bytedance.ies.popviewmanager.TriggerDescription;

@TriggerDescription(description = "详情页退回会话页时候弹窗")
/* loaded from: classes33.dex */
public final class ChatRoomBackToSessionListPopViewTrigger implements Trigger {
    static {
        new ChatRoomBackToSessionListPopViewTrigger();
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String getTag() {
        return C0LNW.LIZ(this);
    }

    @Override // com.bytedance.ies.popviewmanager.Trigger
    public final String[] getBlacklistTags() {
        MessagePopViewTrigger messagePopViewTrigger = MessagePopViewTrigger.LIZ;
        messagePopViewTrigger.getClass();
        return new String[]{C0LNW.LIZ(messagePopViewTrigger)};
    }
}
