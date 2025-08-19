package com.ss.android.mannor.api.download;

import X.InterfaceC1565110qio;
import android.content.Context;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public interface IMannorDownloadHandler {
    void LIZIZ(JSONObject jSONObject);

    void LIZJ();

    void LIZLLL();

    void LJ(JSONObject jSONObject, InterfaceC1565110qio interfaceC1565110qio);

    void LJFF(JSONObject jSONObject, InterfaceC1565110qio interfaceC1565110qio);

    void cancelDownload(JSONObject jSONObject);

    void download(Context context, JSONObject jSONObject);

    void onDestroy();

    void subscribe(Context context, JSONObject jSONObject);

    void unSubscribe(JSONObject jSONObject);
}
