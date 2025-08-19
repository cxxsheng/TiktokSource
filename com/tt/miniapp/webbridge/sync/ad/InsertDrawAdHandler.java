package com.tt.miniapp.webbridge.sync.ad;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.ad.service.AdEventService;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class InsertDrawAdHandler extends BaseAdContainerHandler {
    @Override // X.C0JQ4
    public String act() {
        if (!isSupportDrawAd()) {
            callbackAppUnSupportFeature(1003);
            AdEventService adEventService = (AdEventService) BdpManager.getInst().getService(AdEventService.class);
            adEventService.drawAdShowStart(getAppContext(), "", -1);
            adEventService.drawAdShowEndFail(getAppContext(), "", -1, "none", 1003, "feature is not supported in app", -1, -1);
            return CharacterUtils.empty();
        }
        BdpPool.runOnMain(new Runnable() { // from class: X.0JQ7
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$act$0();
            }
        });
        return CharacterUtils.empty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$act$0() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("insertDrawAdHandler:");
        sb.append(this.mArgs);
        BdpLogger.i("InsertDrawAdHandler", StringBuilderCache.release(sb));
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.DRAW_AD;
            nativeComponentService.setComponentExperiment(nativeComponent, jSONObject);
            ParamsProvider.JsonParamsProvider jsonParamsProviderFrom = ParamsProvider.from(jSONObject);
            if (nativeComponentService.isComponentExperiment(nativeComponent)) {
                nativeComponentService.createComponentAsync(jSONObject.optString("embedId"), this.mRender.getWebViewId(), nativeComponent, jsonParamsProviderFrom, this);
            } else {
                nativeComponentService.createComponent(this.mRender.getWebViewId(), "draw-ad", jsonParamsProviderFrom, this);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.ad.ins29", "lam44", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("InsertDrawAdHandler", e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception is ");
            sb2.append(e.getMessage());
            callbackFail(92, StringBuilderCache.release(sb2), "F");
        }
    }
}
