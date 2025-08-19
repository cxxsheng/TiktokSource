package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsScanCodeApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ScanCodeApiHandler extends AbsScanCodeApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        ((DeviceService) getContext().getService(DeviceService.class)).scanCode(new DeviceService.ScanCodeResultListener() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.device.ScanCodeApiHandler.handleApi.1
            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService.ScanCodeResultListener
            public void onNotSupport() {
                ScanCodeApiHandler.this.callbackFeatureNotSupport();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService.ScanCodeResultListener
            public void onScanCancel() {
                ScanCodeApiHandler.this.callbackFailCancel();
            }

            @Override // com.bytedance.minigame.merge.appbase.service.protocol.device.DeviceService.ScanCodeResultListener
            public void onScanSuccess(String str, String str2) {
                ScanCodeApiHandler scanCodeApiHandler = ScanCodeApiHandler.this;
                AbsScanCodeApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsScanCodeApiHandler.CallbackParamBuilder.create();
                callbackParamBuilderCreate.result(str);
                callbackParamBuilderCreate.scanType(str2);
                scanCodeApiHandler.callbackOk(callbackParamBuilderCreate.build());
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ScanCodeApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
