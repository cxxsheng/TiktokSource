package com.bytedance.pitaya.api;

import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public interface PTYPackageFilterCallback extends ReflectionCall {
    JSONObject getFilter();
}
