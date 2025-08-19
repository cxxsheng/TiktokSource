package com.ss.android.ugc.aweme.ad.download.api.handler;

import X.C11UZ;
import android.content.Context;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IJsAppDownloadManager {
    void LIZ(Context context);

    void LIZIZ(JSONObject jSONObject);

    void LIZJ();

    void LIZLLL();

    void LJ(JSONObject jSONObject, C11UZ c11uz);

    void LJFF(JSONObject jSONObject, C11UZ c11uz);

    void LJII(JSONObject jSONObject, C11UZ c11uz);

    void cancelDownload(JSONObject jSONObject);

    AdDownloadModel download(Context context, JSONObject jSONObject);

    void onDestroy();

    void onPause();

    void subscribe(Context context, JSONObject jSONObject);

    void unSubscribe(JSONObject jSONObject);
}
