package com.ss.android.excitingvideo.sdk;

import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.Response;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public interface IAdRequestListener {
    void error(int i, String str, JSONObject jSONObject, Response response);

    void success(List<BaseAd> list, Response response);
}
