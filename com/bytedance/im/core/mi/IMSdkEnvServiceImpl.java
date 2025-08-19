package com.bytedance.im.core.mi;

import com.bytedance.im.core.client.ICloudConfig;
import com.bytedance.im.core.client.IMOptions;
import com.bytedance.im.core.client.mi.IIMSdkEnvService;
import com.bytedance.im.core.dependency.IClientBridge;
import com.bytedance.im.core.internal.CloudConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMSdkEnvServiceImpl implements IIMSdkEnvService {
    public final IMSdkContext LIZ;

    @Override // com.bytedance.im.core.client.mi.IIMSdkEnvService
    public final IClientBridge getBridge() {
        return this.LIZ.getBridge();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkEnvService
    public final IMOptions getOptions() {
        return this.LIZ.getOptions();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkEnvService
    public final ICloudConfig getCloudConfig() {
        return (ICloudConfig) this.LIZ.LJIILJJIL(CloudConfig.class);
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkEnvService
    public final boolean isClientInited() {
        return this.LIZ.LJIIIZ.isClientInited();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkEnvService
    public final boolean isEnableMessageNotFloatAndNotHint() {
        return this.LIZ.LJIIIZ.getBridge().isEnableMessageNotFloatAndNotHint();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkEnvService
    public final boolean isLogin() {
        return this.LIZ.LJIIIZ.isLogin();
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkEnvService
    public final boolean isPagination() {
        return this.LIZ.LJIIIZ.isPagination();
    }

    public IMSdkEnvServiceImpl(IMSdkContext imSdkContext) {
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.LIZ = imSdkContext;
    }

    @Override // com.bytedance.im.core.client.mi.IIMSdkEnvService
    public final boolean isInited(int i) {
        return this.LIZ.LJIIIZ.isInited(i);
    }
}
