package com.ss.android.cert.manager.api;

import android.content.Context;
import com.ss.android.cert.manager.callback.CertCallback;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public interface IAliyunCert extends IPlugin {
    void doFaceLiveness(Context context, Map<String, String> map, CertCallback certCallback);

    String getMetaInfos(Context context);

    JSONObject getSession();

    void init(Context context);
}
