package com.bytedance.minigame.merge.cpapi.impl.handler.net;

import X.C0JOE;
import X.C0JOF;
import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.bytedance.bdp.appbase.network.BdpRequestHelper;
import com.minigame.merge.miniapp.net.contextservice.GameAppDownloadService;
import kotlin.jvm.internal.ALambdaS484S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CreateDownloadGameAppTaskApiHandler extends C0JOE {
    public final int NO_PACKAGE_EXIT_CODE;
    public final IApiRuntime apiRuntime;
    public int taskId;

    public final IApiRuntime getApiRuntime() {
        return this.apiRuntime;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsSyncApiHandler
    public ApiCallbackData handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpAppContext appContext = this.apiRuntime.getAppContext();
        Activity currentActivity = appContext.getCurrentActivity();
        if (currentActivity == null || currentActivity.isFinishing() || currentActivity.isDestroyed()) {
            CallbackDataHelper.buildInternalError(getApiName(), "unable to get current activity");
        }
        this.taskId = BdpRequestHelper.INSTANCE.generateRequestId();
        ((GameAppDownloadService) appContext.getService(GameAppDownloadService.class)).openDownloadAppPage(new ALambdaS484S0200000_11(apiInvokeInfo, this, 10));
        C0JOF c0jof = new C0JOF();
        c0jof.LIZ.put("downloadGameTaskId", Integer.valueOf(this.taskId));
        return buildOkResult(c0jof.LIZ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateDownloadGameAppTaskApiHandler(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsSyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.0JOE
            public BdpAppContext mContext;

            public BdpAppContext getContext() {
                return this.mContext;
            }

            public final ApiCallbackData buildCreateDownloadGameTaskFail() {
                return ApiCallbackData.Builder.createFail(getApiName(), "need call checkDownloadGameEnabled first", 21100, 11, "D").build();
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.mContext = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.apiRuntime = apiRuntime;
        this.NO_PACKAGE_EXIT_CODE = 10;
    }
}
