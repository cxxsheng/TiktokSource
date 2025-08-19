package com.ss.android.ugc.aweme.local_test.services.ad.info;

import X.InterfaceC21402018iV;
import android.app.Activity;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface IAdInfoVisualService {
    void clearAdInfo();

    void initLaunchService();

    void releaseAdInfoService(Activity activity);

    void setAdInfo(AwemeRawAd awemeRawAd, JSONObject jSONObject, InterfaceC21402018iV interfaceC21402018iV);

    void showAdInfoFloatingEntry(Activity activity);
}
