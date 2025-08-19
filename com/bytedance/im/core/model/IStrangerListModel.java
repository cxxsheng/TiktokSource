package com.bytedance.im.core.model;

import X.AbstractC20455714uG;
import X.C1860280yOt;

/* loaded from: classes37.dex */
public interface IStrangerListModel {

    public static final class Companion {
        static {
            new Companion();
        }
    }

    void Ih(Conversation conversation);

    void Jh(Conversation conversation);

    void Kh(AbstractC20455714uG abstractC20455714uG);

    void LJJJLL(Conversation conversation);

    int LJJJLZIJ();

    boolean Lh(int i, String str);

    void Mh(C1860280yOt c1860280yOt);

    void Nh(String str);

    void Y3();

    Conversation getConversation(long j);

    Conversation getConversation(String str);

    boolean isLoading();

    void onUpdateConversation(Conversation conversation, int i);

    boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo);

    void reset();

    void unregister();

    void xb();

    boolean yb(String str);
}
