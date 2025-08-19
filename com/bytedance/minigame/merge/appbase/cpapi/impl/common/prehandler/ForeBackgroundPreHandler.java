package com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeResult;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class ForeBackgroundPreHandler extends AbsApiPreHandler {
    public final String TAG;
    public final List<AbsApiPreHandler.BlockHandleApiInfo> mBlockingAsyncApiList;
    public final ForeBackgroundService mForeBackgroundService;
    public volatile boolean mIsInBackground;

    public final String getTAG() {
        return this.TAG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ForeBackgroundPreHandler(IApiRuntime apiRuntime, AbsApiPreHandler absApiPreHandler) {
        super(apiRuntime, absApiPreHandler);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        this.TAG = "ForeBackgroundPreHandler";
        this.mBlockingAsyncApiList = new ArrayList();
        ForeBackgroundService foreBackgroundService = (ForeBackgroundService) getContext().getService(ForeBackgroundService.class);
        this.mForeBackgroundService = foreBackgroundService;
        BdpLogger.d("ForeBackgroundPreHandler", "ForeBackgroundPreHandler init");
        foreBackgroundService.registerForeBackgroundListener(new ForeBackgroundService.DefaultForeBackgroundListener() { // from class: com.bytedance.minigame.merge.appbase.cpapi.impl.common.prehandler.ForeBackgroundPreHandler.1
            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onBackground() {
                BdpLogger.d(ForeBackgroundPreHandler.this.getTAG(), "onBackground");
                if (!ForeBackgroundPreHandler.this.mIsInBackground) {
                    ForeBackgroundPreHandler foreBackgroundPreHandler = ForeBackgroundPreHandler.this;
                    synchronized (foreBackgroundPreHandler) {
                        foreBackgroundPreHandler.mIsInBackground = true;
                    }
                }
                BdpLogger.d(ForeBackgroundPreHandler.this.getTAG(), "mIsInBackground", Boolean.valueOf(ForeBackgroundPreHandler.this.mIsInBackground));
            }

            @Override // com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.DefaultForeBackgroundListener, com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService.ForeBackgroundListener
            public void onForeground() {
                BdpLogger.d(ForeBackgroundPreHandler.this.getTAG(), "onForeground");
                if (ForeBackgroundPreHandler.this.mIsInBackground) {
                    ForeBackgroundPreHandler foreBackgroundPreHandler = ForeBackgroundPreHandler.this;
                    synchronized (foreBackgroundPreHandler) {
                        foreBackgroundPreHandler.mIsInBackground = false;
                        for (AbsApiPreHandler.BlockHandleApiInfo blockHandleApiInfo : foreBackgroundPreHandler.mBlockingAsyncApiList) {
                            blockHandleApiInfo.getMApiInvokeInfo().setBackFgTs(System.currentTimeMillis());
                            foreBackgroundPreHandler.continuePreHandleApi(blockHandleApiInfo);
                        }
                        foreBackgroundPreHandler.mBlockingAsyncApiList.clear();
                    }
                }
                BdpLogger.d(ForeBackgroundPreHandler.this.getTAG(), "mIsInBackground", Boolean.valueOf(ForeBackgroundPreHandler.this.mIsInBackground));
            }
        });
        synchronized (this) {
            this.mIsInBackground = foreBackgroundService.isBackground();
        }
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsApiPreHandler
    public ApiInvokeResult preHandleApi(ApiInvokeInfo apiInvokeInfo, AbsApiHandler apiHandler) {
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Intrinsics.checkNotNullParameter(apiHandler, "apiHandler");
        ApiInfoEntity apiInfoEntity = apiHandler.getApiInfoEntity();
        if (apiInfoEntity.syncCall) {
            if (apiInfoEntity.getForeBackStrategyInfo().getInterceptWhenBackgroundOverLimitTime() && this.mForeBackgroundService.isStayBackgroundOverLimitTime()) {
                return new ApiInvokeResult(true, apiHandler.buildAppInBackground());
            }
            return null;
        }
        if (this.mIsInBackground && !apiInfoEntity.getForeBackStrategyInfo().getNotBlockWhenBackground()) {
            synchronized (this) {
                if (this.mIsInBackground) {
                    this.mBlockingAsyncApiList.add(new AbsApiPreHandler.BlockHandleApiInfo(this, apiInvokeInfo, apiHandler));
                    return ApiInvokeResult.ASYNC_HANDLE;
                }
                return null;
            }
        }
        return null;
    }
}
