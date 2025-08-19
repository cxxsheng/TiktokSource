package com.bytedance.sdk.xbridge.cn.registry.core.model.idl;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public interface XBaseModel {
    Map<String, Object> convert();

    JSONObject toJSON();
}
