package com.tt.miniapp.webbridge.sync.ad;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class InsertFlowAdHandler extends BaseAdContainerHandler {
    @Override // X.C0JQ4
    public String act() {
        if (!isSupportFlowAd()) {
            callbackAppUnSupportFeature(1003);
            return CharacterUtils.empty();
        }
        BdpPool.runOnMain(new Runnable() { // from class: X.0JQ8
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$act$0();
            }
        });
        return CharacterUtils.empty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$act$0() {
        String errMsg;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertFlowAdHandler:");
        sb.append(this.mArgs);
        BdpLogger.i("InsertFlowAdHandler", StringBuilderCache.release(sb));
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.FLOW_AD;
            nativeComponentService.setComponentExperiment(nativeComponent, jSONObject);
            ParamsProvider.JsonParamsProvider jsonParamsProviderFrom = ParamsProvider.from(jSONObject);
            jsonParamsProviderFrom.put("renderType", "old");
            if (nativeComponentService.isComponentExperiment(nativeComponent)) {
                nativeComponentService.createComponentAsync(jSONObject.optString("flowAdId"), this.mRender.getWebViewId(), nativeComponent, jsonParamsProviderFrom, this);
                return;
            }
            ExtendDataFetchResult<BaseAppComponent, NativeComponentService.ComponentServiceError> extendDataFetchResultCreateComponent = nativeComponentService.createComponent(this.mRender.getWebViewId(), "flow-ad", ParamsProvider.from(jSONObject), this);
            BaseAppComponent data = extendDataFetchResultCreateComponent.getData();
            if (extendDataFetchResultCreateComponent.isSuccess() && data != null) {
                nativeComponentService.addEmbedIdToViewIdMap(jSONObject.optString("flowAdId", String.valueOf(data.getComponentId())), data.getComponentId());
                return;
            }
            if (extendDataFetchResultCreateComponent.getErrMsg() != null) {
                errMsg = extendDataFetchResultCreateComponent.getErrMsg();
            } else {
                errMsg = "";
            }
            callbackFailInternalError(errMsg);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.ad.InsertFlowAdHandler", "lam44", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("InsertFlowAdHandler", e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception is ");
            sb2.append(e.getMessage());
            callbackFail(92, StringBuilderCache.release(sb2), "F");
        }
    }
}
