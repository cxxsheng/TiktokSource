package com.bytedance.minigame.merge.cpapi.impl.handler.vconsole;

import X.AbstractC489990J3i;
import X.C490000J3j;
import android.app.Activity;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiCallbackData;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.minigame.merge.app.miniapp.business.debug.contextservice.SwitchManager;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SetEnableDebugApiHandler extends AbstractC489990J3i {
    public final IApiRuntime apiRuntime;

    public final IApiRuntime getApiRuntime() {
        return this.apiRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SetEnableDebugApiHandler(final IApiRuntime apiRuntime, final ApiInfoEntity apiInfoEntity) {
        new AbsAsyncApiHandler(apiRuntime, apiInfoEntity) { // from class: X.0J3i
            public BdpAppContext mContext;

            public abstract void handleApi(C490000J3j c490000J3j, ApiInvokeInfo apiInvokeInfo);

            public BdpAppContext getContext() {
                return this.mContext;
            }

            @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
            public final void handleApi(ApiInvokeInfo apiInvokeInfo) {
                C490000J3j c490000J3j = new C490000J3j(apiInvokeInfo);
                ApiCallbackData apiCallbackData = c490000J3j.LIZ;
                if (apiCallbackData != null) {
                    callbackData(apiCallbackData);
                } else {
                    handleApi(c490000J3j, apiInvokeInfo);
                }
            }

            {
                super(apiRuntime, apiInfoEntity);
                this.mContext = apiRuntime.getAppContext();
            }
        };
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        this.apiRuntime = apiRuntime;
    }

    @Override // X.AbstractC489990J3i
    public void handleApi(C490000J3j paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpAppContext appContext = this.apiRuntime.getAppContext();
        Activity currentActivity = appContext.getCurrentActivity();
        if (currentActivity != null && !currentActivity.isFinishing() && !currentActivity.isDestroyed()) {
            SwitchManager switchManager = (SwitchManager) appContext.getService(SwitchManager.class);
            Boolean bool = paramParser.LIZIZ;
            Intrinsics.checkNotNullExpressionValue(bool, "paramParser.enableDebug");
            if (bool.booleanValue()) {
                if (switchManager.isVConsoleSwitchOn()) {
                    callbackOk();
                    return;
                }
                switchManager.setVConsoleSwitchOn(currentActivity, true, "api");
            } else {
                if (!switchManager.isVConsoleSwitchOn()) {
                    callbackOk();
                    return;
                }
                switchManager.setVConsoleSwitchOn(currentActivity, false, "api");
            }
            callbackOk();
            ((LaunchAppService) appContext.getService(LaunchAppService.class)).restartApp(false, "api set enable debug");
            return;
        }
        callbackData(ApiCallbackData.Builder.Companion.createFail(getApiName(), "unable to get current activity", 20000).build());
    }
}
