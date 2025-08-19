package com.ss.android.ugc.aweme.ad.download.api;

import X.C1555630qTW;
import X.C19573211bD;
import X.C19574011bL;
import X.C19576611bl;
import X.C19586611dN;
import android.content.Context;
import com.ss.android.ugc.aweme.ad.download.api.handler.IJsAppDownloadManager;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public interface IAdDownloadService {
    void LIZ(Context context, String str, String str2, String str3, JSONObject jSONObject, String str4);

    C19573211bD LIZIZ();

    void LIZJ(Context context, String str, String str2, String str3, JSONObject jSONObject, boolean z);

    void LIZLLL();

    C1555630qTW LJ();

    C19576611bl LJFF();

    C19586611dN LJI(C19574011bL c19574011bL);

    IJsAppDownloadManager createBridgeDownloadHandler(Context context, JsDownloadListener jsDownloadListener);
}
