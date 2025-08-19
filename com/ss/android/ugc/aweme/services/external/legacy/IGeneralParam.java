package com.ss.android.ugc.aweme.services.external.legacy;

import java.util.HashMap;

/* loaded from: classes9.dex */
public interface IGeneralParam {
    String getParamByKey(String str);

    void setNetWorkInfoCallback();

    void setParamWithKey(String str, String str2);

    void setParams(HashMap<String, String> map);
}
