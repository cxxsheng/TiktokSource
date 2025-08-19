package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import com.bytedance.bdp.appbase.base.utils.CpuUsageUtil;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetCpuInfoApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GetCpuInfoApiHandler extends AbsGetCpuInfoApiHandler {
    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) throws InterruptedException {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        CpuUsageUtil.InstantCpuTimes instantCpuTimes = CpuUsageUtil.getInstantCpuTimes();
        Thread.sleep(360L);
        double cpuRate = CpuUsageUtil.getCpuRate(instantCpuTimes, CpuUsageUtil.getInstantCpuTimes(), false);
        AbsGetCpuInfoApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetCpuInfoApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.cpuRate(cpuRate);
        return buildOkResult(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetCpuInfoApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
