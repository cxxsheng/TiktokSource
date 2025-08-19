package com.bytedance.pitaya.api;

import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.jniwrapper.ReflectionCall;

/* loaded from: classes7.dex */
public interface PTYCepCallback extends ReflectionCall {
    void onFinish(boolean z, PTYError pTYError, PTYCepResult pTYCepResult);
}
