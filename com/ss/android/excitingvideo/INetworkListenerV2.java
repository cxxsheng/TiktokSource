package com.ss.android.excitingvideo;

import com.ss.android.excitingvideo.INetworkListener;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface INetworkListenerV2 extends INetworkListener {
    String getFetchApiUrlPrefix();

    void requestGet(String str, Map<String, String> map, INetworkListener.NetworkCallback networkCallback);

    void requestPostForm(String str, Map<String, String> map, Map<String, String> map2, INetworkListener.NetworkCallback networkCallback);

    void requestPostJson(String str, JSONObject jSONObject, Map<String, String> map, INetworkListener.NetworkCallback networkCallback);
}
