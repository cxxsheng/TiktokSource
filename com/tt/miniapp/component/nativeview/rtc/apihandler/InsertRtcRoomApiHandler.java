package com.tt.miniapp.component.nativeview.rtc.apihandler;

import X.AbstractC1793650wfQ;
import X.C1793620wfN;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import com.tt.miniapp.component.nativeview.rtc.model.RtcRoomModel;
import kotlin.jvm.internal.ALambdaS309S0300000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public final class InsertRtcRoomApiHandler extends AbstractC1793650wfQ {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsertRtcRoomApiHandler(IApiRuntime apiRuntime, ApiInfoEntity apiInfoEntity) {
        super(apiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(apiRuntime, "apiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
    }

    @Override // X.AbstractC1793650wfQ
    public void handleApi(C1793620wfN paramParser, ApiInvokeInfo apiInvokeInfo) {
        Intrinsics.checkNotNullParameter(paramParser, "paramParser");
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        BdpPool.runOnMain(new ALambdaS309S0300000_35(paramParser, this, apiInvokeInfo, 33));
    }

    public final void doInsertRtcRoom(RtcRoomModel rtcRoomModel, JSONObject jSONObject) {
        ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponent;
        BdpLogger.i("MiniAppRtc_InsertRtcRoom", "params: ", jSONObject);
        int currentWebViewId = ((MiniAppStatusService) getContext().getService(MiniAppStatusService.class)).getCurrentWebViewId();
        WebViewManager.IRender render = ((WebViewManager) getContext().getService(WebViewManager.class)).getRender(currentWebViewId);
        if (render != null && render.getWebView().isEmbedModeEnabled()) {
            NativeComponentService nativeComponentService = (NativeComponentService) getContext().getService(NativeComponentService.class);
            NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.RTC_ROOM;
            nativeComponentService.setComponentExperiment(nativeComponent, jSONObject);
            if (nativeComponentService.isComponentExperiment(nativeComponent)) {
                String str = rtcRoomModel.rtcId;
                Intrinsics.checkNotNullExpressionValue(str, "rtcRoomModel.rtcId");
                extendDataFetchResultCreateComponent = nativeComponentService.createComponentV1(str, currentWebViewId, nativeComponent, ParamsProvider.Companion.from(jSONObject));
            } else {
                extendDataFetchResultCreateComponent = nativeComponentService.createComponent(currentWebViewId, "rtcRoom", ParamsProvider.Companion.from(jSONObject), null);
                BaseAppComponent data = extendDataFetchResultCreateComponent.getData();
                if (data != null) {
                    String str2 = rtcRoomModel.rtcId;
                    Intrinsics.checkNotNullExpressionValue(str2, "rtcRoomModel.rtcId");
                    nativeComponentService.addEmbedIdToViewIdMap(str2, data.getComponentId());
                }
            }
            if (!extendDataFetchResultCreateComponent.isSuccess()) {
                String errMsg = extendDataFetchResultCreateComponent.getErrMsg();
                if (errMsg == null) {
                    errMsg = "";
                }
                callbackInternalError(errMsg);
                return;
            }
            callbackOk();
            return;
        }
        BdpLogger.e("MiniAppRtc_InsertRtcRoom", "mostly maybe embed mode not enabled");
        callbackCreateFail();
    }
}
