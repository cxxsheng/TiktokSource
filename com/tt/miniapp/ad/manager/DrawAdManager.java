package com.tt.miniapp.ad.manager;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.ad.context.AdContext;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.model.DrawAdViewModel;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes4.dex */
public abstract class DrawAdManager {
    public static ConcurrentHashMap<String, CountDownLatch> isRequest = new ConcurrentHashMap<>();
    public int hasPreloadCache;
    public int hasRequestCache;
    public final Callback mCallback;
    public final int mComponentId;

    /* loaded from: classes43.dex */
    public interface Callback extends AdContext {
        void onDrawAdStateChange(String str, int i, String str2, String str3);
    }

    public interface CreateDrawAdCallback {
        void onError(int i, String str);

        void onViewCreated(View view, String str);
    }

    /* loaded from: classes43.dex */
    public interface DrawAdRequestCallback {
        void onFailure(int i, String str, String str2);

        void onSuccess(boolean z, Object obj);
    }

    public abstract void getDrawAdInfo(BdpAppContext bdpAppContext, DrawAdRequestCallback drawAdRequestCallback);

    public abstract void onCreateDrawAdView(DrawAdViewModel drawAdViewModel, CreateDrawAdCallback createDrawAdCallback);

    public abstract void onDestroy();

    public abstract void onEnterScreen();

    public abstract void onLeaveScreen();

    public abstract void onPagePause(int i);

    public abstract void onPageResume();

    public abstract void requestDrawAd(BdpAppContext bdpAppContext, boolean z, DrawAdRequestCallback drawAdRequestCallback);

    public Callback getCallback() {
        return this.mCallback;
    }

    public int getComponentId() {
        return this.mComponentId;
    }

    public BdpAppContext getAppContext() {
        return this.mCallback.getAppContext();
    }

    public AdContextService getAdContextService() {
        return (AdContextService) getAppContext().getService(AdContextService.class);
    }

    public void removeIsRequest(String str) {
        if (str != null) {
            isRequest.remove(str);
        }
    }

    public DrawAdManager(Callback callback, int i) {
        this.mCallback = callback;
        this.mComponentId = i;
    }

    public final void addDrawAdViewAsync(final ViewGroup viewGroup, DrawAdViewModel drawAdViewModel, final CreateDrawAdCallback createDrawAdCallback) {
        onCreateDrawAdView(drawAdViewModel, new CreateDrawAdCallback() { // from class: com.tt.miniapp.ad.manager.DrawAdManager.1
            @Override // com.tt.miniapp.ad.manager.DrawAdManager.CreateDrawAdCallback
            public void onError(int i, String str) {
                createDrawAdCallback.onError(i, str);
            }

            @Override // com.tt.miniapp.ad.manager.DrawAdManager.CreateDrawAdCallback
            public void onViewCreated(View view, String str) {
                ViewParent parent = view.getParent();
                if (parent instanceof ViewGroup) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
                }
                viewGroup.addView(view, -1, -1);
                createDrawAdCallback.onViewCreated(view, str);
            }
        });
    }
}
