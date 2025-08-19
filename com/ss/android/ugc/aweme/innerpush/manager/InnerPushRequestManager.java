package com.ss.android.ugc.aweme.innerpush.manager;

import X.InterfaceC2247141Cqb;
import android.app.Activity;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.innerpush.api.callback.OnInnerPushStateChangeListener;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.IMCBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushPerformanceMonitor;
import com.ss.android.ugc.aweme.innerpush.preload.InnerPushViewPreloader;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.innerpush.tools.PageUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushRequestManager implements InterfaceC2247141Cqb {
    public static final InnerPushRequestManager INSTANCE;

    @Override // X.InterfaceC2247141Cqb
    public void onMainActivityResumed() {
    }

    public final void hideShowingInnerPush() {
        InnerPushHandleCenter.INSTANCE.hideShowingInnerPush(true, false);
    }

    public final boolean isInnerPushShowing() {
        return InnerPushHandleCenter.INSTANCE.isInnerPushShowing$innerpush_release();
    }

    @Override // X.InterfaceC2247141Cqb
    public void onAppEnterBackGround() {
        InnerPushHandleCenter.INSTANCE.setAppStatus(false);
    }

    public final void removeAllInnerPushByForce() {
        InnerPushHandleCenter.INSTANCE.removeAllInnerPushByForce();
    }

    public final void init() {
        InnerPushLog2.i(InnerPushModuleTag.DEFAULT, "InnerPushRequestManager init", null);
    }

    @Override // X.InterfaceC2247141Cqb
    public void onAppEnterForeground() {
        InnerPushHandleCenter innerPushHandleCenter = InnerPushHandleCenter.INSTANCE;
        innerPushHandleCenter.setAppStatus(true);
        innerPushHandleCenter.trigger(200L);
    }

    static {
        InnerPushRequestManager innerPushRequestManager = new InnerPushRequestManager();
        INSTANCE = innerPushRequestManager;
        IIMMainProxy imMainProxy = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getImMainProxy();
        if (imMainProxy != null) {
            imMainProxy.registerAppStateCallback(innerPushRequestManager);
        }
    }

    public final void registerOnInnerPushShowListener(OnInnerPushStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InnerPushHandleCenter.INSTANCE.registerOnInnerPushShowListener(listener);
    }

    public final void removeInnerPushByType(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        InnerPushHandleCenter.INSTANCE.removeAllBannerWithType(type);
    }

    public final void unregisterOnInnerPushShowListener(OnInnerPushStateChangeListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        InnerPushHandleCenter.INSTANCE.unregisterOnInnerPushShowListener(listener);
    }

    public final String addInnerPushRequest(InnerPushRequest bannerRequest, IInnerPushHandler handler) {
        Intrinsics.checkNotNullParameter(bannerRequest, "bannerRequest");
        Intrinsics.checkNotNullParameter(handler, "handler");
        if (handler instanceof LocalBaseInnerPushHandler) {
            Activity currentActivity = PageUtil.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                InnerPushViewPreloader.INSTANCE.preloadViews(currentActivity);
            }
            if (!TextUtils.equals(bannerRequest.getBannerType(), "im_banner_id")) {
                InnerPushPerformanceMonitor.INSTANCE.reportPushArrive(bannerRequest);
            }
        }
        if (handler instanceof IMCBaseInnerPushHandler) {
            InnerPushPerformanceMonitor.INSTANCE.reportPushRequestEnd(bannerRequest);
        }
        InnerPushHandleCenter innerPushHandleCenter = InnerPushHandleCenter.INSTANCE;
        bannerRequest.autoFillParams();
        return innerPushHandleCenter.addInnerPushRequest(bannerRequest, handler);
    }
}
