package com.tt.miniapp.ad.manager;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.ad.context.AdContext;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.manager.VideoPatchAdView;

/* loaded from: classes43.dex */
public abstract class VideoPatchAdManager {
    public final Callback mCallback;

    public interface Callback extends AdContext {
    }

    public interface RequestCallback {
        void onFailure(int i, String str);

        void onSuccess();
    }

    public abstract VideoPatchAdView createVideoPatchAdView(VideoPatchAdView.Callback callback);

    public abstract void preloadPostRollAd(String str, RequestCallback requestCallback);

    public abstract void preloadPreRollAd(String str, RequestCallback requestCallback);

    public Callback getCallback() {
        return this.mCallback;
    }

    public BdpAppContext getAppContext() {
        return this.mCallback.getAppContext();
    }

    public AdContextService getAdContextService() {
        return (AdContextService) getAppContext().getService(AdContextService.class);
    }

    public VideoPatchAdManager(Callback callback) {
        this.mCallback = callback;
    }
}
