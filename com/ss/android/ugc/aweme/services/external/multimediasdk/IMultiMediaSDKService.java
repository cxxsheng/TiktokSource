package com.ss.android.ugc.aweme.services.external.multimediasdk;

import java.util.HashMap;

/* loaded from: classes5.dex */
public interface IMultiMediaSDKService {
    void configEnv(HashMap<String, String> map);

    HashMap<String, String> getBuildConfig();

    String getValue(String str);

    void setValues(HashMap<String, String> map);
}
