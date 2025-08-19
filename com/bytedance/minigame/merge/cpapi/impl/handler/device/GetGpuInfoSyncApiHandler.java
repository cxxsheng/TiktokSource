package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.base.utils.GpuUtil;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.common.graphics.GraphicsMonitor;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetGpuInfoSyncApiHandler;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class GetGpuInfoSyncApiHandler extends AbsGetGpuInfoSyncApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) throws IOException {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        double gpuUsage = GpuUtil.INSTANCE.getGpuUsage(false);
        double byteGpu = GraphicsMonitor.getByteGpu();
        AbsGetGpuInfoSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetGpuInfoSyncApiHandler.CallbackParamBuilder.create();
        if (gpuUsage <= 0.0d) {
            gpuUsage = 0.0d;
        }
        callbackParamBuilderCreate.gpuRate(gpuUsage);
        if (byteGpu <= 0.0d) {
            byteGpu = 0.0d;
        }
        callbackParamBuilderCreate.gpuLoad(byteGpu);
        return buildOkResult(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetGpuInfoSyncApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
