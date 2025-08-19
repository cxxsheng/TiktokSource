package com.bytedance.pitaya.api;

import X.C2333001GDv;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;

/* loaded from: classes47.dex */
public interface PTYSocketStateCallback extends ReflectionCall {
    public static final C2333001GDv Companion = new Object() { // from class: X.1GDv
    };

    void onSocketStateChange(String str, String str2);
}
