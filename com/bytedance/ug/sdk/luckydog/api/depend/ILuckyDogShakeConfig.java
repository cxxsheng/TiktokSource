package com.bytedance.ug.sdk.luckydog.api.depend;

import X.C1153410g0m;
import com.bytedance.ug.sdk.luckydog.api.callback.ILocationCallback;
import java.util.Set;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public interface ILuckyDogShakeConfig {
    void LIZ(String str, JSONObject jSONObject, C1153410g0m c1153410g0m);

    Set<String> getGlobalDetectorBlackActivityList();

    void startScanTask();

    void startShakeUpload(String str, ILocationCallback iLocationCallback);

    void stopScanTask();
}
