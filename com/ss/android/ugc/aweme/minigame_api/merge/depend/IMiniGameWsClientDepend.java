package com.ss.android.ugc.aweme.minigame_api.merge.depend;

import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public interface IMiniGameWsClientDepend {

    public interface OnMessageReceiveListener {
        void onConnection(int i, String str, JSONObject jSONObject);

        void onFeedBackLog(String str);

        void onMessage(byte[] bArr, int i);
    }

    boolean isConnected();

    void onParameterChange(Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2);

    void openConnection(Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2);

    boolean sendMessage(byte[] bArr, int i);

    void stopConnection();
}
