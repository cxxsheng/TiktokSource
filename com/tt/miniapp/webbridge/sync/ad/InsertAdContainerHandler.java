package com.tt.miniapp.webbridge.sync.ad;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.ParamsProvider;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class InsertAdContainerHandler extends BaseAdContainerHandler {
    @Override // X.C0JQ4
    public String act() {
        if (!isSupportBannerAd()) {
            callbackAppUnSupportFeature(1003);
            return CharacterUtils.empty();
        }
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.tt.miniapp.webbridge.sync.ad.InsertAdContainerHandler.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("insertAdContainer:");
                sb.append(InsertAdContainerHandler.this.mArgs);
                BdpLogger.i("InsertAdContainerHandler", StringBuilderCache.release(sb));
                try {
                    JSONObject jSONObject = new JSONObject(InsertAdContainerHandler.this.mArgs);
                    NativeComponentService nativeComponentService = (NativeComponentService) InsertAdContainerHandler.this.getAppContext().getService(NativeComponentService.class);
                    NativeComponentService.NativeComponent nativeComponent = NativeComponentService.NativeComponent.AD;
                    nativeComponentService.setComponentExperiment(nativeComponent, jSONObject);
                    if (nativeComponentService.isComponentExperiment(nativeComponent)) {
                        nativeComponentService.createComponentAsync(jSONObject.optString("adId"), InsertAdContainerHandler.this.mRender.getWebViewId(), nativeComponent, ParamsProvider.from(jSONObject), InsertAdContainerHandler.this);
                    } else {
                        nativeComponentService.createComponent(InsertAdContainerHandler.this.mRender.getWebViewId(), "ad", ParamsProvider.from(jSONObject), InsertAdContainerHandler.this);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.web1.sy.ad.InsertAdContainerHandler$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("InsertAdContainerHandler", e);
                    InsertAdContainerHandler insertAdContainerHandler = InsertAdContainerHandler.this;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("exception is ");
                    sb2.append(e.getMessage());
                    insertAdContainerHandler.callbackFail(1003, 10402, StringBuilderCache.release(sb2), 92, "F");
                }
            }
        });
        return CharacterUtils.empty();
    }
}
