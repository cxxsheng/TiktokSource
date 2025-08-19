package com.tt.miniapp.component.nativeview;

import com.bytedance.bdp.appbase.context.service.ContextService;
import com.tt.miniapp.ad.SplashAdView;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.video.patchad.PatchAdVideoCallback;
import com.tt.miniapp.video.plugin.base.IVideoPlugin;

/* loaded from: classes4.dex */
public class AdContainerService extends ContextService<MiniAppContext> {
    public StatefulNativeComponent createAdContainerComponent() {
        return null;
    }

    public StatefulNativeComponent createDrawAdComponent() {
        return null;
    }

    public StatefulNativeComponent createFlowAdComponent() {
        return null;
    }

    public SplashAdView createSplashAdview() {
        return null;
    }

    public IVideoPlugin createVideoAdPlugin(PatchAdVideoCallback patchAdVideoCallback) {
        return null;
    }

    public AdContainerService(MiniAppContext miniAppContext) {
        super(miniAppContext);
    }
}
