package com.bytedance.ies.xbridge.model.idl;

import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public interface XBaseModel {
    Map<String, Object> convert();

    JSONObject toJSON();
}
