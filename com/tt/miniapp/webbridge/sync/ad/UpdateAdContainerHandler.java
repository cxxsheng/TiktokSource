package com.tt.miniapp.webbridge.sync.ad;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class UpdateAdContainerHandler extends BaseAdContainerHandler {
    @Override // X.C0JQ4
    public String act() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("UpdateAdContainerHandler", "call updateAdContainer");
        }
        if (!isSupportBannerAd()) {
            callbackAppUnSupportFeature(1003);
            return CharacterUtils.empty();
        }
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.ad.UpdateAdContainerHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateAdContainer:");
                sb.append(UpdateAdContainerHandler.this.mArgs);
                BdpLogger.i("UpdateAdContainerHandler", StringBuilderCache.release(sb));
                try {
                    JSONObject jSONObject = new JSONObject(UpdateAdContainerHandler.this.mArgs);
                    NativeComponentService nativeComponentService = (NativeComponentService) UpdateAdContainerHandler.this.getAppContext().getService(NativeComponentService.class);
                    if (nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.AD)) {
                        String strOptString = jSONObject.optString("viewId");
                        if (nativeComponentService.hasComponentV1(strOptString)) {
                            nativeComponentService.updateComponentAsync(strOptString, ParamsProvider.from(jSONObject), UpdateAdContainerHandler.this);
                            return;
                        } else {
                            UpdateAdContainerHandler.this.callbackFail(1003, 21101, "The banner advertisement for current adUnitId doesn't exist", 4, "F");
                            return;
                        }
                    }
                    int iOptInt = jSONObject.optInt("viewId");
                    if (nativeComponentService.hasComponent(iOptInt)) {
                        nativeComponentService.updateComponent(iOptInt, ParamsProvider.from(jSONObject), UpdateAdContainerHandler.this);
                    } else {
                        UpdateAdContainerHandler.this.callbackFail(1003, 21101, "The banner advertisement for current adUnitId doesn't exist", 4, "F");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.ad.UpdateAdContainerHandler$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("UpdateAdContainerHandler", e);
                    UpdateAdContainerHandler updateAdContainerHandler = UpdateAdContainerHandler.this;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("exception is ");
                    sb2.append(e.getMessage());
                    updateAdContainerHandler.callbackFail(1003, 10402, StringBuilderCache.release(sb2), 92, "F");
                }
            }
        });
        return CharacterUtils.empty();
    }
}
