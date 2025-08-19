package com.ss.android.downloadlib.applink;

import com.ss.android.downloadlib.addownload.model.OpenAppResult;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public interface IDownloadMarketOptCheckCallback {
    void onCheckFinish(boolean z, JSONObject jSONObject, OpenAppResult openAppResult);
}
