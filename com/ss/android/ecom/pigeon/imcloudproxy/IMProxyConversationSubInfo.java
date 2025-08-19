package com.ss.android.ecom.pigeon.imcloudproxy;

import java.util.List;
import java.util.Map;

/* loaded from: classes19.dex */
public interface IMProxyConversationSubInfo {
    String getBizStatus();

    int getConversationType();

    Map<String, String> getExtra();

    List<IMProxyMember> getMemberList();

    long getShortId();

    int getStatus();
}
