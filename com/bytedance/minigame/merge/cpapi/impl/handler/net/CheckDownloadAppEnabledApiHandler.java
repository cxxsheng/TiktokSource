package com.bytedance.minigame.merge.cpapi.impl.handler.net;

import X.AbstractC490420J4z;
import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.helper.CallbackDataHelper;
import com.minigame.merge.miniapp.net.contextservice.GameAppDownloadService;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class CheckDownloadAppEnabledApiHandler extends AbstractC490420J4z {
    public final IApiRuntime apiRuntime;

    public final IApiRuntime getApiRuntime() {
        return this.apiRuntime;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpAppContext appContext = this.apiRuntime.getAppContext();
        Activity currentActivity = appContext.getCurrentActivity();
        if (currentActivity != null && !currentActivity.isFinishing() && !currentActivity.isDestroyed()) {
            ((GameAppDownloadService) appContext.getService(GameAppDownloadService.class)).checkDownloadEnable(new ALambdaS895S0100000_11(this, 54));
        } else {
            CallbackDataHelper.buildInternalError(getApiName(), "unable to get current activity");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckDownloadAppEnabledApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.apiRuntime = apiRuntime;
    }
}
