package com.bytedance.bpea.basics;

import java.io.Serializable;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public interface Cert extends Serializable {
    void attachCustomInfo(Map<String, ? extends Object> map);

    String authKey();

    String certToken();

    String certType();

    Map<String, Object> customInfo();

    JSONObject toJSON();

    void validate(CertContext certContext);
}
