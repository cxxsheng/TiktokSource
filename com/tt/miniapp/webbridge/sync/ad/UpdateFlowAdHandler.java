package com.tt.miniapp.webbridge.sync.ad;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UpdateFlowAdHandler extends BaseAdContainerHandler {
    @Override // X.C0JQ4
    public String act() {
        if (!isSupportDrawAd()) {
            callbackAppUnSupportFeature(1003);
            return CharacterUtils.empty();
        }
        BdpPool.runOnMain(new Runnable() { // from class: X.0JQA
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
        sb.append("updateFlowAd");
        sb.append(this.mArgs);
        BdpLogger.i("UpdateFlowAdHandler", StringBuilderCache.release(sb));
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.FLOW_AD)) {
                String strOptString = jSONObject.optString("flowAdId");
                if (nativeComponentService.hasComponentV1(strOptString)) {
                    nativeComponentService.updateComponentAsync(strOptString, ParamsProvider.from(jSONObject), this);
                    return;
                } else {
                    callbackFail(1, "component not found ", "F");
                    return;
                }
            }
            int iOptInt = jSONObject.optInt("flowAdId");
            if (nativeComponentService.hasComponent(iOptInt)) {
                nativeComponentService.updateComponent(iOptInt, ParamsProvider.from(jSONObject), this);
            } else {
                callbackFail(1, "component not found ", "F");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.ad.UpdateFlowAdHandler", "lam44", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("UpdateFlowAdHandler", e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception is ");
            sb2.append(e.getMessage());
            callbackFail(92, StringBuilderCache.release(sb2), "F");
        }
    }
}
