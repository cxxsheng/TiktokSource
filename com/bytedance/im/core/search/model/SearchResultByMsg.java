package com.bytedance.im.core.search.model;

import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;

/* loaded from: classes6.dex */
public class SearchResultByMsg implements Cloneable {
    public String a;
    public int b = IMEnum.ConversationType.SINGLE_CHAT;
    public String c;
    public int d;
    public ConversationCoreInfo e;
    public Message f;
    public String g;
    public long h;

    public final Object clone() {
        SearchResultByMsg searchResultByMsg = new SearchResultByMsg();
        searchResultByMsg.h = this.h;
        searchResultByMsg.f = this.f;
        searchResultByMsg.d = this.d;
        searchResultByMsg.a = this.a;
        searchResultByMsg.c = this.c;
        searchResultByMsg.g = this.g;
        searchResultByMsg.b = this.b;
        searchResultByMsg.e = this.e;
        return searchResultByMsg;
    }
}
