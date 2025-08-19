package com.tt.miniapp.ad.manager;

import android.view.ViewGroup;
import com.tt.miniapp.ad.context.AdContext;
import com.tt.miniapp.ad.context.AdContextService;

/* loaded from: classes4.dex */
public abstract class MiniAppAdManager implements IMiniAppAdManager {
    public final Callback mCallback;

    /* loaded from: classes43.dex */
    public interface Callback extends AdContext {
        ViewGroup getVideoAdContainer();

        void onCloseVideoAd();

        void onShowVideoAd();
    }

    public Callback getCallback() {
        return this.mCallback;
    }

    public AdContextService getAdContextService() {
        return (AdContextService) this.mCallback.getAppContext().getService(AdContextService.class);
    }

    public MiniAppAdManager(Callback callback) {
        this.mCallback = callback;
    }
}
