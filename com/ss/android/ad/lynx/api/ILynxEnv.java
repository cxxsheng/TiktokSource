package com.ss.android.ad.lynx.api;

import com.bytedance.android.ad.sdk.spi.ReflectServiceFactory;

@ReflectServiceFactory(implClassName = "com.ss.android.ad.lynx.apiimpl.LynxEnvImpl")
/* loaded from: classes40.dex */
public interface ILynxEnv {
    boolean hasInited();
}
