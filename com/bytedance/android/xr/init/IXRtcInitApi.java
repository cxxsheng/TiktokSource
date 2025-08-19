package com.bytedance.android.xr.init;

import X.InterfaceC1813140xAr;
import X.InterfaceC1820290xMO;
import com.bytedance.android.xrsdk.api.model.InitScene;

/* loaded from: classes22.dex */
public interface IXRtcInitApi {
    void initXRtcIfNeed(InitScene initScene, InterfaceC1820290xMO interfaceC1820290xMO);

    void inject(InterfaceC1813140xAr interfaceC1813140xAr);

    boolean isInit();
}
