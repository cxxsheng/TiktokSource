package com.bytedance.android.xr.xrsdk_api.business;

import com.bytedance.android.xr.group.IVoipService;
import com.bytedance.android.xrsdk.api.model.InitScene;

/* loaded from: classes31.dex */
public interface IXrRtcSdkAbility {
    IXrRtcServiceUtils getIXrRtcInfoUtils();

    IVoipService getIXrRtcService();

    void init(InitScene initScene);
}
