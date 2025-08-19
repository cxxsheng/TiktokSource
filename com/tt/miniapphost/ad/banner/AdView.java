package com.tt.miniapphost.ad.banner;

import android.content.Context;
import android.view.View;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.ad.callback.AdRequestCallback;
import com.tt.miniapp.ad.context.AdContext;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.ad.manager.AdViewManager;
import com.tt.miniapp.view.ScreenVisibilityDetector;

/* loaded from: classes43.dex */
public abstract class AdView<T extends View> {
    public final AdViewManager.Callback mCallback;
    public T mView;

    public abstract boolean canRefreshAd();

    public abstract T createAdView(Context context);

    public String getAdFrom() {
        return "applet";
    }

    public abstract void hide();

    public void onEnterScreen() {
    }

    public void onLeaveScreen() {
    }

    public void reportShowEvent() {
    }

    public void reportShowOverEvent() {
    }

    public abstract void requestAd(AdRequestCallback adRequestCallback, boolean z);

    public abstract void show();

    public AdContext getAdContext() {
        return this.mCallback;
    }

    public T getAdView() {
        return this.mView;
    }

    public boolean isShowInScreen() {
        return ScreenVisibilityDetector.isShowInScreen(this.mView);
    }

    public AdContextService getAdContextService() {
        return (AdContextService) getAppContext().getService(AdContextService.class);
    }

    public BdpAppContext getAppContext() {
        return getAdContext().getAppContext();
    }

    public int getVisibility() {
        T t2 = this.mView;
        if (t2 != null) {
            return t2.getVisibility();
        }
        return 8;
    }

    public AdView(AdViewManager.Callback callback) {
        this.mCallback = callback;
    }

    private int makeMeasureSpec(int i) {
        if (i > 0) {
            return View.MeasureSpec.makeMeasureSpec(i, 1073741824);
        }
        return View.MeasureSpec.makeMeasureSpec(0, 0);
    }

    public void createAdViewAsync(Context context, AdViewManager.CreateAdViewCallback createAdViewCallback) {
        createAdViewCallback.onError(1003, "createAdViewAsync not implement");
    }

    public int[] measure(int i, int i2) {
        int[] iArr = new int[2];
        T t2 = this.mView;
        if (t2 == null) {
            return iArr;
        }
        if (i > 0 && i2 > 0) {
            iArr[0] = i;
            iArr[1] = i2;
            return iArr;
        }
        t2.measure(makeMeasureSpec(i), makeMeasureSpec(i2));
        iArr[0] = this.mView.getMeasuredWidth();
        iArr[1] = this.mView.getMeasuredHeight();
        return iArr;
    }
}
