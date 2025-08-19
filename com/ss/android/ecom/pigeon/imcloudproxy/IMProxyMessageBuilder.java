package com.ss.android.ecom.pigeon.imcloudproxy;

/* loaded from: classes19.dex */
public interface IMProxyMessageBuilder {
    IMProxyMessage build();

    IMProxyMessageBuilder content(String str);

    IMProxyMessageBuilder conversation(IMProxyConversation iMProxyConversation);

    IMProxyMessageBuilder msgType(int i);
}
