package com.bytedance.iesgurd.core;

/* loaded from: classes26.dex */
public enum ReportNode {
    GECKO_REGISTER_BY_IREGISTER("gecko_register_by_iRegister"),
    GECKO_REGISTER_CUSTOM_PARAMS("gecko_register_custom_params"),
    CHECK_UPDATE_REQUEST("check_update_request"),
    CHECK_UPDATE_RESPONSE("check_update_response"),
    SYNC_GLOBAL_SETTING("sync_global_setting"),
    SETTINGS_RESPONSE("settings_response"),
    HIT_STORAGE_POLICY("hit_storage_policy");

    public final String tag;

    public final String getTag() {
        return this.tag;
    }

    ReportNode(String str) {
        this.tag = str;
    }
}
