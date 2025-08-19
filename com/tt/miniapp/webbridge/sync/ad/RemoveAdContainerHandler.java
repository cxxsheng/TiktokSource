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
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RemoveAdContainerHandler extends BaseAdContainerHandler {
    @Override // X.C0JQ4
    public String act() throws InterruptedException {
        if (!isSupportBannerAd()) {
            callbackAppUnSupportFeature(1003);
            return CharacterUtils.empty();
        }
        try {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.ad.RemoveAdContainerHandler.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public void run() {
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d("RemoveAdContainerHandler", "removeAdContainer");
                    }
                    try {
                        JSONObject jSONObject = new JSONObject(RemoveAdContainerHandler.this.mArgs);
                        NativeComponentService nativeComponentService = (NativeComponentService) RemoveAdContainerHandler.this.getAppContext().getService(NativeComponentService.class);
                        if (!nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.AD)) {
                            nativeComponentService.destroyComponent(jSONObject.optInt("viewId"), null);
                        } else {
                            nativeComponentService.destroyComponentV1(jSONObject.optString("viewId"));
                        }
                        RemoveAdContainerHandler.this.callbackOk();
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.ad.RemoveAdContainerHandler$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        BdpLogger.e("RemoveAdContainerHandler", e);
                        RemoveAdContainerHandler removeAdContainerHandler = RemoveAdContainerHandler.this;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("exception is ");
                        sb.append(e.getMessage());
                        removeAdContainerHandler.callbackFail(1003, 10402, StringBuilderCache.release(sb), 92, "F");
                    }
                    countDownLatch.countDown();
                }
            });
            countDownLatch.await();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.ad.rem29", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("RemoveAdContainerHandler", e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception is ");
            sb.append(e.getMessage());
            callbackFail(1003, 10402, StringBuilderCache.release(sb), 92, "F");
        }
        return CharacterUtils.empty();
    }
}
