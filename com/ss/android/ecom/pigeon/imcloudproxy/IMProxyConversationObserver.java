package com.ss.android.ecom.pigeon.imcloudproxy;

import java.util.List;
import java.util.Map;
import kotlin.Deprecated;

/* loaded from: classes6.dex */
public interface IMProxyConversationObserver {
    void onAddMembers(IMProxyConversation iMProxyConversation, List<? extends IMProxyMember> list);

    void onCreateConversation(IMProxyConversation iMProxyConversation);

    void onDeleteConversation(IMProxyConversation iMProxyConversation);

    void onDissolveConversation(IMProxyConversation iMProxyConversation);

    @Deprecated(message = "已废弃")
    void onQueryConversation(Map<String, IMProxyConversation> map);

    void onQueryConversationPage(Map<String, IMProxyConversation> map, boolean z);

    void onRemoveMembers(IMProxyConversation iMProxyConversation, List<? extends IMProxyMember> list);

    void onUpdateConversation(IMProxyConversation iMProxyConversation, int i);
}
