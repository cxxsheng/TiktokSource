package com.bytedance.locallife.model.constant;

/* loaded from: classes32.dex */
public enum SaasMobParams {
    IS_SAAS("is_saas"),
    SAAS_HOS_NAME("saas_host_name");

    public final String key;

    public final String getKey() {
        return this.key;
    }

    SaasMobParams(String str) {
        this.key = str;
    }
}
