package com.tt.miniapphost.ad.splash;

import X.C18YM;
import X.C18Z1;
import X.C18Z3;
import X.C18Z4;
import X.InterfaceC496340JRt;
import X.InterfaceC496350JRu;
import android.view.View;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.ad.SplashAdView;
import com.tt.miniapp.ad.context.AdContext;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapphost.ad.util.TimeLineHelper;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SplashAdManager {
    public static final Companion Companion = new Companion();
    public Callback mCallback;
    public SplashAdView mSplashAdView;
    public InterfaceC496340JRt miniSplashAdManager;
    public boolean needEnterForeground;
    public InterfaceC496350JRu task;

    public interface Callback extends AdContext {
    }

    public static final class Companion {
    }

    public interface LoadSplashAdCallback extends C18Z3 {
        @Override // X.C18Z3
        /* synthetic */ void onClick(C18YM c18ym);

        void onFailure(int i, String str);

        @Override // X.C18Z3
        /* synthetic */ void onRenderFinish(long j, boolean z);

        @Override // X.C18Z3
        /* synthetic */ void onRenderStart();

        void onResponse(int i);

        @Override // X.C18Z3
        /* synthetic */ void onSplashTimeout();

        void onSuccess(View view, InterfaceC496350JRu interfaceC496350JRu);
    }

    public final Callback getMCallback() {
        return this.mCallback;
    }

    public final SplashAdView getMSplashAdView() {
        return this.mSplashAdView;
    }

    public final boolean getNeedEnterForeground() {
        return this.needEnterForeground;
    }

    public final InterfaceC496350JRu getTask() {
        return this.task;
    }

    public final void onSplashTimeout() {
        dismissAndReleaseAd(null, true);
    }

    public final BdpAppContext getAppContext() {
        BdpAppContext appContext = this.mCallback.getAppContext();
        Intrinsics.checkNotNullExpressionValue(appContext, "mCallback.appContext");
        return appContext;
    }

    public final void onAdClick() {
        dismissAndReleaseAd(2, false);
    }

    public final void onAdSkip() {
        dismissAndReleaseAd(1, true);
    }

    public final void onMiniAppClose() {
        dismissAndReleaseAd(2, false);
    }

    public final void onRenderTimeout() {
        dismissAndReleaseAd(2, true);
    }

    public final void onViewAdded() {
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 702));
    }

    public final void setNeedEnterForeground(boolean z) {
        this.needEnterForeground = z;
    }

    public final void setTask(InterfaceC496350JRu interfaceC496350JRu) {
        this.task = interfaceC496350JRu;
    }

    public final void setMCallback(Callback callback) {
        Intrinsics.checkNotNullParameter(callback, "<set-?>");
        this.mCallback = callback;
    }

    public final void setMSplashAdView(SplashAdView splashAdView) {
        Intrinsics.checkNotNullParameter(splashAdView, "<set-?>");
        this.mSplashAdView = splashAdView;
    }

    /* renamed from: com.tt.miniapphost.ad.splash.SplashAdManager$loadSplashAd$1, reason: invalid class name */
    public static final class AnonymousClass1 implements C18Z4 {
        public final /* synthetic */ LoadSplashAdCallback $adCallback;
        public final /* synthetic */ InterfaceC496350JRu $task;

        @Override // X.C18Z4
        public void onLoadFail(int i) {
            BdpLogger.d("SplashAdManager", "load fail");
            this.$adCallback.onFailure(i, "load fail");
        }

        @Override // X.C18Z4
        public void onResponse(int i) {
            BdpLogger.d("SplashAdManager", "onResponse");
            this.$adCallback.onResponse(i);
        }

        @Override // X.C18Z4
        public void onLoadSuccess(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("load success, view:");
            sb.append(view);
            BdpLogger.d("SplashAdManager", StringBuilderCache.release(sb));
            this.$adCallback.onSuccess(view, this.$task);
        }

        public AnonymousClass1(LoadSplashAdCallback loadSplashAdCallback, InterfaceC496350JRu interfaceC496350JRu) {
            this.$adCallback = loadSplashAdCallback;
            this.$task = interfaceC496350JRu;
        }
    }

    public final void addSplashAdViewAsync(LoadSplashAdCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        BdpLogger.d("SplashAdManager", "addSplashAdViewAsync");
        TimeLineHelper timeLineHelper = new TimeLineHelper(getAppContext(), "splash");
        PageTimeLineReporter pageTimeLineReporter = new PageTimeLineReporter(getAppContext());
        timeLineHelper.startCreate();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnIO();
        chainCreate.map(new ALambdaS172S0400000_11(this, callback, timeLineHelper, pageTimeLineReporter, 42)).start();
    }

    public SplashAdManager(SplashAdView mSplashAdView, Callback mCallback) {
        Intrinsics.checkNotNullParameter(mSplashAdView, "mSplashAdView");
        Intrinsics.checkNotNullParameter(mCallback, "mCallback");
        this.mSplashAdView = mSplashAdView;
        this.mCallback = mCallback;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.tt.miniapphost.ad.splash.SplashAdManager$loadSplashAd$2] */
    public final void loadSplashAd(BdpAppContext bdpAppContext, final LoadSplashAdCallback loadSplashAdCallback) {
        C18Z1 c18z1LIZ;
        BdpLogger.d("SplashAdManager", "loadSplashAd");
        InterfaceC496340JRt interfaceC496340JRt = this.miniSplashAdManager;
        if (interfaceC496340JRt != null && (c18z1LIZ = interfaceC496340JRt.LIZ()) != 0) {
            c18z1LIZ.LIZ(new AnonymousClass1(loadSplashAdCallback, c18z1LIZ), new C18Z3() { // from class: com.tt.miniapphost.ad.splash.SplashAdManager.loadSplashAd.2
                @Override // X.C18Z3
                public void onRenderStart() {
                    BdpLogger.d("SplashAdManager", "onRenderStart");
                    loadSplashAdCallback.onRenderStart();
                }

                @Override // X.C18Z3
                public void onSplashTimeout() {
                    BdpLogger.d("SplashAdManager", "onSplashTimeout");
                    loadSplashAdCallback.onSplashTimeout();
                }

                @Override // X.C18Z3
                public void onClick(C18YM urlInfo) {
                    Intrinsics.checkNotNullParameter(urlInfo, "urlInfo");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onClick:");
                    sb.append(urlInfo);
                    BdpLogger.d("SplashAdManager", StringBuilderCache.release(sb));
                    loadSplashAdCallback.onClick(urlInfo);
                }

                @Override // X.C18Z3
                public void onRenderFinish(long j, boolean z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRenderFinish:displayTime=");
                    sb.append(j);
                    sb.append(";result=");
                    sb.append(z);
                    BdpLogger.d("SplashAdManager", StringBuilderCache.release(sb));
                    loadSplashAdCallback.onRenderFinish(j, z);
                }
            });
        } else {
            loadSplashAdCallback.onFailure(5, "not init");
        }
    }

    private final void dismissAndReleaseAd(Integer num, boolean z) {
        InterfaceC496350JRu interfaceC496350JRu;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismissAndReleaseAd, reason:");
        sb.append(num);
        BdpLogger.i("SplashAdManager", StringBuilderCache.release(sb));
        if (num != null && (interfaceC496350JRu = this.task) != null) {
            interfaceC496350JRu.release(num.intValue());
        }
        ((MiniAppViewService) getAppContext().getService(MiniAppViewService.class)).getMiniAppView().setSplashTimeout();
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 700));
        if (z && this.needEnterForeground && ((ForeBackgroundService) getAppContext().getService(ForeBackgroundService.class)).isBackground()) {
            BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 701));
            this.needEnterForeground = false;
        }
    }
}
