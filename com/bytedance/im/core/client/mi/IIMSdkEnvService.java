package com.bytedance.im.core.client.mi;

import com.bytedance.im.core.client.ICloudConfig;
import com.bytedance.im.core.client.IMOptions;
import com.bytedance.im.core.dependency.IClientBridge;

/* loaded from: classes37.dex */
public interface IIMSdkEnvService {
    IClientBridge getBridge();

    ICloudConfig getCloudConfig();

    IMOptions getOptions();

    boolean isClientInited();

    boolean isEnableMessageNotFloatAndNotHint();

    boolean isInited(int i);

    boolean isLogin();

    boolean isPagination();
}
