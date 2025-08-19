package com.tt.miniapphost.ad;

import com.tt.miniapp.ad.SplashAdView;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.AdContainerService;
import com.tt.miniapp.component.nativeview.StatefulNativeComponent;
import com.tt.miniapp.video.patchad.PatchAdVideoCallback;
import com.tt.miniapp.video.plugin.base.IVideoPlugin;
import com.tt.miniapphost.ad.banner.AdContainerComponent;
import com.tt.miniapphost.ad.flow.host.FlowAdComponent;
import com.tt.miniapphost.ad.mannor.draw.DrawAdComponent;
import com.tt.miniapphost.ad.splash.SplashAdViewExpand;

/* loaded from: classes4.dex */
public class AdContainerServiceImpl extends AdContainerService {
    @Override // com.tt.miniapp.component.nativeview.AdContainerService
    public IVideoPlugin createVideoAdPlugin(PatchAdVideoCallback patchAdVideoCallback) {
        return null;
    }

    @Override // com.tt.miniapp.component.nativeview.AdContainerService
    public StatefulNativeComponent createAdContainerComponent() {
        return new AdContainerComponent(getAppContext());
    }

    @Override // com.tt.miniapp.component.nativeview.AdContainerService
    public StatefulNativeComponent createDrawAdComponent() {
        return new DrawAdComponent(getAppContext());
    }

    @Override // com.tt.miniapp.component.nativeview.AdContainerService
    public StatefulNativeComponent createFlowAdComponent() {
        return new FlowAdComponent(getAppContext());
    }

    @Override // com.tt.miniapp.component.nativeview.AdContainerService
    public SplashAdView createSplashAdview() {
        return new SplashAdViewExpand(getAppContext());
    }

    public AdContainerServiceImpl(MiniAppContext miniAppContext) {
        super(miniAppContext);
    }
}
