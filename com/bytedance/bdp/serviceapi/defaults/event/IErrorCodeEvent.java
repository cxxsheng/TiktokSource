package com.bytedance.bdp.serviceapi.defaults.event;

import org.json.JSONObject;

/* loaded from: classes4.dex */
public interface IErrorCodeEvent {
    int getCode();

    String getDetailMsg();

    JSONObject getExtraInfo();

    String getLoadFailedTypeName();

    String getMsg();

    String getOldCode();

    String getSubCode();
}
