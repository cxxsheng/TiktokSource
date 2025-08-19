package com.bytedance.pitaya.api;

import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface PTYSettingsCallback extends ReflectionCall {
    JSONObject getSettings(String str);
}
