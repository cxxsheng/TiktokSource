package com.tt.miniapp.component.nativeview.video;

import X.AbstractC1804250wwW;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.device.DeviceService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class GetMediaVolumeApiHandler extends AbstractC1804250wwW {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Float data = ((DeviceService) getContext().getService(DeviceService.class)).getSystemVolume().getData();
        SandboxJsonObject sandboxJsonObject = new SandboxJsonObject();
        sandboxJsonObject.put("value", data);
        callbackOk(sandboxJsonObject);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetMediaVolumeApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
