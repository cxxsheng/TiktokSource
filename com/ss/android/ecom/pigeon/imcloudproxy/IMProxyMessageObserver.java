package com.ss.android.ecom.pigeon.imcloudproxy;

import java.util.List;
import java.util.Map;

/* loaded from: classes19.dex */
public interface IMProxyMessageObserver {
    void onAddMessage(int i, IMProxyMessage iMProxyMessage);

    void onDelMessage(IMProxyMessage iMProxyMessage);

    void onGetMessage(List<? extends IMProxyMessage> list, int i, IMProxyReceiveMsgExtra iMProxyReceiveMsgExtra);

    void onLoadNewer(List<? extends IMProxyMessage> list, boolean z);

    void onLoadOlder(List<? extends IMProxyMessage> list, boolean z);

    void onQueryMessage(List<? extends IMProxyMessage> list, int i, String str);

    void onRecallMessage(IMProxyMessage iMProxyMessage);

    void onSendMessage(int i, IMProxyMessage iMProxyMessage, IMProxySendMetrics iMProxySendMetrics);

    void onUpdateMessage(List<? extends IMProxyMessage> list, Map<String, Map<String, String>> map, int i);
}
