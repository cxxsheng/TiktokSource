package com.bytedance.bdp.serviceapi.defaults.network;

import java.util.List;
import java.util.Map;

/* loaded from: classes43.dex */
public interface BdpWsClient {

    public interface OnStateChangeListener {
        void onConnStateChange(int i, String str, String str2);

        void onMessage(byte[] bArr, int i);
    }

    boolean isConnected();

    void onParameterChange(Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2);

    void openConnection(Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2);

    boolean sendMessage(byte[] bArr, int i);

    void stopConnection();
}
