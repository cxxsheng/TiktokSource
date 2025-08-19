package com.bytedance.im.core.client;

import com.bytedance.im.core.model.Conversation;

/* loaded from: classes37.dex */
public interface IUnReadGroupOwnerMsgConFilter {
    boolean needQueryFromLocalDB(Conversation conversation);
}
