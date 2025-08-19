package com.ss.android.ecom.pigeon.imcloudproxy;

import java.util.List;

/* loaded from: classes19.dex */
public interface IMProxyConvReadInfoHelper {
    List<IMProxyConversationReadInfoModel> getConversationReadInfo(String str);

    IMProxyMessageReadStatusModel getMsgReadInfo(IMProxyMessage iMProxyMessage);

    void updateNetReadInfo(List<String> list, String str);
}
