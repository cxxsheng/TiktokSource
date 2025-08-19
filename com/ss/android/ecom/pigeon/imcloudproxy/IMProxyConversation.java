package com.ss.android.ecom.pigeon.imcloudproxy;

import X.C1100310ed8;
import java.util.List;
import java.util.Map;

/* loaded from: classes19.dex */
public interface IMProxyConversation {
    int LIZ();

    C1100310ed8 LIZIZ(int i);

    IMProxyConversation clone();

    String draftContent();

    int getBadgeCount();

    IMProxyConversationCoreInfo getConversationCoreInfo();

    StringBuilder getConversationDebugInfo();

    String getConversationId();

    String getConversationNotice();

    long getConversationShortId();

    IMProxyConversationSubInfo getConversationSubInfo();

    int getConversationType();

    Map<String, String> getCoreInfoExt();

    Map<String, String> getCoreInfoExtNotNull();

    Long getDraftTime();

    int getInboxType();

    IMProxyMessage getLastMessage();

    Map<String, String> getLocalExt();

    List<IMProxyMember> getMemberList();

    long getMinIndex();

    long getReadIndex();

    Map<String, String> getSettingInfoExt();

    long getUnreadCount();

    long getUnreadCountWithType(int i);

    long getUpdateTime();

    boolean hasMore();

    boolean isConversationDissolved();

    boolean isMember();

    boolean isMute();

    boolean isStickTop();

    void queryMemberList(IMProxyCallback<List<IMProxyMember>> iMProxyCallback);
}
