package com.ss.android.ecom.pigeon.imcloudproxy;

import java.util.List;

/* loaded from: classes19.dex */
public interface IMProxyConversationListModel {
    void addObserver(IMProxyConversationObserver iMProxyConversationObserver);

    void clearUnreadCountInfoData(IMProxyCallback<Boolean> iMProxyCallback);

    void createConversation(IMProxyCreateConversationBean iMProxyCreateConversationBean, IMProxyCallback<IMProxyConversation> iMProxyCallback);

    void deleteOldConversation(long j, int i);

    void fetchAllConversation(int i);

    void fetchAllOpenConversation(int i);

    void fetchPageConversationList(int i);

    void getAllConversation();

    List<IMProxyConversation> getAllConversationSync();

    void getAllRemainConversation();

    IMProxyConversation getConversation(String str);

    int getConversationCountNoSort();

    void getConversationFromDB(String str, IMProxyCallback<IMProxyConversation> iMProxyCallback);

    boolean isConversationForeground(String str);

    void markAllConversationRead();

    void markConversationRead(String str);

    void refreshLoadedConversations();

    void removeObserver(IMProxyConversationObserver iMProxyConversationObserver);
}
