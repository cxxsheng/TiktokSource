package com.tt.miniapp.webbridge.sync.ad;

import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import java.util.concurrent.CountDownLatch;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class RemoveDrawAdHandler extends BaseAdContainerHandler {
    @Override // X.C0JQ4
    public String act() throws InterruptedException {
        if (!isSupportDrawAd()) {
            callbackAppUnSupportFeature(1003);
            return CharacterUtils.empty();
        }
        try {
            final CountDownLatch countDownLatch = new CountDownLatch(1);
            BdpPool.runOnMain(new Runnable() { // from class: X.0JQ5
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$act$0(countDownLatch);
                }
            });
            countDownLatch.await();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.ad.rem13", "act1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("RemoveDrawAdHandler", e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception is ");
            sb.append(e.getMessage());
            callbackFail(92, StringBuilderCache.release(sb), "F");
        }
        return CharacterUtils.empty();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$act$0(CountDownLatch countDownLatch) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("RemoveDrawAdHandler", "removeDrawAd");
        }
        try {
            JSONObject jSONObject = new JSONObject(this.mArgs);
            NativeComponentService nativeComponentService = (NativeComponentService) getAppContext().getService(NativeComponentService.class);
            if (!nativeComponentService.isComponentExperiment(NativeComponentService.NativeComponent.DRAW_AD)) {
                nativeComponentService.destroyComponent(jSONObject.optInt("embedId"), null);
            } else {
                nativeComponentService.destroyComponentV1(jSONObject.optString("embedId"));
            }
            callbackOk();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.ad.rem13", "lam44", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("RemoveDrawAdHandler", e);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("exception is ");
            sb.append(e.getMessage());
            callbackFail(92, StringBuilderCache.release(sb), "F");
        }
        countDownLatch.countDown();
    }
}
