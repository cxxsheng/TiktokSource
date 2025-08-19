package com.bytedance.im.core.client;

import com.bytedance.im.core.model.Conversation;

/* loaded from: classes37.dex */
public interface UnreadCountCalculator {
    long calculateUnreadCount(Conversation conversation);

    boolean forceUpdateBizUnreadCount();

    boolean shouldShowNotify(Conversation conversation);

    void updateBizUnreadCountCallBack();
}
