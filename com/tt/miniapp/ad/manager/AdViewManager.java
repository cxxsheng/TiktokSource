package com.tt.miniapp.ad.manager;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.ad.callback.AdRequestCallback;
import com.tt.miniapp.ad.context.AdContext;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.model.AdViewModel;

/* loaded from: classes43.dex */
public abstract class AdViewManager {
    public final Callback mCallback;

    public interface Callback extends AdContext {
        AdViewModel getAdViewModel();

        void onCloseAdContainer();

        void onUpdateAdContainer(int i, int i2);
    }

    public interface CreateAdViewCallback {
        void onError(int i, String str);

        void onViewCreated(View view, int i, int i2);
    }

    public abstract boolean canRefreshAd();

    public abstract View onCreateAdView(Context context);

    public abstract void onCreatePangleAdView(Context context, CreateAdViewCallback createAdViewCallback);

    public abstract void onEnterScreen();

    public abstract void onLeaveScreen();

    public abstract void onPauseAdView();

    public abstract void requestAd(AdRequestCallback adRequestCallback);

    public abstract void setAdViewVisible(boolean z);

    public abstract void updateAdViewVisible(boolean z);

    public Callback getCallback() {
        return this.mCallback;
    }

    public BdpAppContext getAppContext() {
        return this.mCallback.getAppContext();
    }

    public AdContextService getAdContextService() {
        return (AdContextService) getAppContext().getService(AdContextService.class);
    }

    public AdViewManager(Callback callback) {
        this.mCallback = callback;
    }

    public final boolean addAdView(ViewGroup viewGroup) {
        View viewOnCreateAdView = onCreateAdView(viewGroup.getContext());
        if (viewOnCreateAdView == null) {
            return false;
        }
        ViewParent parent = viewOnCreateAdView.getParent();
        if (parent instanceof ViewGroup) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, viewOnCreateAdView);
        }
        viewGroup.addView(viewOnCreateAdView, -1, -1);
        return true;
    }

    public final void addAdViewAsync(final ViewGroup viewGroup, final CreateAdViewCallback createAdViewCallback) {
        onCreatePangleAdView(viewGroup.getContext(), new CreateAdViewCallback() { // from class: com.tt.miniapp.ad.manager.AdViewManager.1
            @Override // com.tt.miniapp.ad.manager.AdViewManager.CreateAdViewCallback
            public void onError(int i, String str) {
                createAdViewCallback.onError(i, str);
            }

            @Override // com.tt.miniapp.ad.manager.AdViewManager.CreateAdViewCallback
            public void onViewCreated(View view, int i, int i2) {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
                }
                viewGroup.addView(view, -1, -1);
                createAdViewCallback.onViewCreated(view, i, i2);
            }
        });
    }
}
