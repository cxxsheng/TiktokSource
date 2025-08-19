package com.bytedance.minigame.merge.cpapi.impl.handler.device;

import android.app.ActivityManager;
import com.bytedance.bdp.appbase.base.entity.PerformanceEntity;
import com.bytedance.bdp.appbase.base.utils.MemoryUtil;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.minigame.merge.cpapi.apt.api.miniprogram.handler.AbsGetMemInfoSyncApiHandler;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class GetMemInfoSyncApiHandler extends AbsGetMemInfoSyncApiHandler {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        long j;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        PerformanceEntity.MemoryInfo memoryInfo = MemoryUtil.getMemoryInfo(getContext().getCurrentActivity());
        if (memoryInfo == null) {
            memoryInfo = new PerformanceEntity.MemoryInfo();
        }
        Object systemService = getContext().getApplicationContext().getSystemService("activity");
        if (systemService instanceof ActivityManager) {
            ActivityManager.MemoryInfo memoryInfo2 = new ActivityManager.MemoryInfo();
            ((ActivityManager) systemService).getMemoryInfo(memoryInfo2);
            j = memoryInfo2.totalMem;
        } else {
            j = 0;
        }
        AbsGetMemInfoSyncApiHandler.CallbackParamBuilder callbackParamBuilderCreate = AbsGetMemInfoSyncApiHandler.CallbackParamBuilder.create();
        callbackParamBuilderCreate.platform();
        callbackParamBuilderCreate.totalBytes(Long.valueOf(j));
        callbackParamBuilderCreate.javaHeapMax(Long.valueOf(memoryInfo.javaHeapMaxSize * 1024));
        callbackParamBuilderCreate.javaHeapUsed(Long.valueOf(memoryInfo.javaHeapUsedSize * 1024));
        callbackParamBuilderCreate.totalPss(Long.valueOf(memoryInfo.totalPss * 1024));
        callbackParamBuilderCreate.nativePss(Long.valueOf(memoryInfo.nativePss * 1024));
        callbackParamBuilderCreate.dalvikPss(Long.valueOf(memoryInfo.dalvikPss * 1024));
        callbackParamBuilderCreate.otherPss(Long.valueOf(memoryInfo.otherPss * 1024));
        callbackParamBuilderCreate.appUsed(0L);
        callbackParamBuilderCreate.systemUsed(0L);
        return buildOkResult(callbackParamBuilderCreate.build());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetMemInfoSyncApiHandler(IApiRuntime sandboxAppApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(sandboxAppApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(sandboxAppApiRuntime, "sandboxAppApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }
}
