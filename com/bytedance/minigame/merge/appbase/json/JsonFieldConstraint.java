package com.bytedance.minigame.merge.appbase.json;

import org.json.JSONObject;

/* loaded from: classes.dex */
public interface JsonFieldConstraint {
    <T> T checkConstraint(JSONObject jSONObject, String str, Class<T> cls, T t2, T t3);
}
