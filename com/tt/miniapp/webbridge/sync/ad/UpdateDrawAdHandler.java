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
public class UpdateDrawAdHandler extends BaseAdContainerHandler {
    @Override // X.C0JQ4
    public String act() {
        if (!isSupportDrawAd()) {
            callbackAppUnSupportFeature(1003);
            return CharacterUtils.empty();
        }
        BdpPool.runOnMain(new Runnable() { // from class: X.0JQ9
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
        sb.append("updateDrawAd");
        sb.append(this.mArgs);
        BdpLogger.i("UpdateDrawAdHandler", StringBuilderCache.release(sb));
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.DRAW_AD)) {
                String strOptString = jSONObject.optString("embedId");
                if (nativeComponentService.hasComponentV1(strOptString)) {
                    nativeComponentService.updateComponentAsync(strOptString, ParamsProvider.from(jSONObject), this);
                    return;
                } else {
                    callbackFail(1, "component not found ", "F");
                    return;
                }
            }
            int iOptInt = jSONObject.optInt("embedId");
            if (nativeComponentService.hasComponent(iOptInt)) {
                nativeComponentService.updateComponent(iOptInt, ParamsProvider.from(jSONObject), this);
            } else {
                callbackFail(1, "component not found ", "F");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.ad.upd19", "lam44", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("UpdateDrawAdHandler", e);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("exception is ");
            sb2.append(e.getMessage());
            callbackFail(92, StringBuilderCache.release(sb2), "F");
        }
    }
}
