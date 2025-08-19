package com.ss.android.ugc.aweme.feed.search_article.presenter;

import X.C1020930cZ6;
import X.C1020940cZ7;
import X.C1226520huh;
import X.C1226560hul;
import X.C1226570hum;
import X.C1226580hun;
import X.C14HE;
import X.C818150VwQ;
import X.ViewOnLayoutChangeListenerC1226600hup;
import Y.AObjectS161S0100000_23;
import Y.AObjectS164S0100000_26;
import Y.AObjectS79S0200000_23;
import Y.AObserverS256S0100000_26;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.view.Display;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.anniex.ui.IAnnieXLifeCycle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.ui.common.utils.ScreenInfo;
import com.bytedance.ies.bullet.ui.common.utils.ViewUtil;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxError;
import com.lynx.tasm.LynxViewClient;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.behavior.ImageInterceptor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.search_article.presenter.FeedLongArticleLynxPresenter;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import javax.xml.transform.Transformer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class FeedLongArticleLynxPresenter extends C818150VwQ {
    public AnnieXLynxView c;
    public boolean d;
    public AnnieXLynxModel e;
    public Disposable i;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS832S0100000_1(this, 250));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 265));
    public final List<IEvent> f = new CopyOnWriteArrayList();
    public final C1020930cZ6 g = new IAnnieXLifeCycle() { // from class: X.0cZ6
        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onDataUpdated(AnnieXLynxView annieXLynxView) {
            IAnnieXLifeCycle.DefaultImpls.onDataUpdated(this, annieXLynxView);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onFirstScreen(AnnieXLynxView annieXLynxView) {
            IAnnieXLifeCycle.DefaultImpls.onFirstScreen(this, annieXLynxView);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onPageUpdate(AnnieXLynxView annieXLynxView) {
            IAnnieXLifeCycle.DefaultImpls.onPageUpdate(this, annieXLynxView);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onRuntimeReady(AnnieXLynxView annieXLynxView) {
            IAnnieXLifeCycle.DefaultImpls.onRuntimeReady(this, annieXLynxView);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onScrollStart(LynxViewClient.ScrollInfo scrollInfo) {
            IAnnieXLifeCycle.DefaultImpls.onScrollStart(this, scrollInfo);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onScrollStop(LynxViewClient.ScrollInfo scrollInfo) {
            IAnnieXLifeCycle.DefaultImpls.onScrollStop(this, scrollInfo);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onTemplateBundleReady(TemplateBundle templateBundle) {
            IAnnieXLifeCycle.DefaultImpls.onTemplateBundleReady(this, templateBundle);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onTimingSetup(Map<String, Object> map) {
            IAnnieXLifeCycle.DefaultImpls.onTimingSetup(this, map);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final String shouldRedirectImageUrl(String str) {
            return IAnnieXLifeCycle.DefaultImpls.shouldRedirectImageUrl(this, str);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onFirstLoadPerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
            IAnnieXLifeCycle.DefaultImpls.onFirstLoadPerfReady(this, annieXLynxView, jSONObject);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onLoadFailed(AnnieXLynxView annieXLynxView, String str) {
            IAnnieXLifeCycle.DefaultImpls.onLoadFailed(this, annieXLynxView, str);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onLoadStart(Uri uri, AnnieXLynxView annieXLynxView) {
            IAnnieXLifeCycle.DefaultImpls.onLoadStart(this, uri, annieXLynxView);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onPageStart(AnnieXLynxView annieXLynxView, String str) {
            IAnnieXLifeCycle.DefaultImpls.onPageStart(this, annieXLynxView, str);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onReceivedError(AnnieXLynxView annieXLynxView, String str) {
            IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, str);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onTemplateReady(String str, boolean z) {
            IAnnieXLifeCycle.DefaultImpls.onTemplateReady(this, str, z);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onUpdatePerfReady(AnnieXLynxView annieXLynxView, JSONObject jSONObject) {
            IAnnieXLifeCycle.DefaultImpls.onUpdatePerfReady(this, annieXLynxView, jSONObject);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onReceivedError(AnnieXLynxView annieXLynxView, LynxError lynxError) {
            IAnnieXLifeCycle.DefaultImpls.onReceivedError(this, annieXLynxView, lynxError);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onLoadFail(Uri uri, Throwable e) {
            Intrinsics.checkNotNullParameter(uri, "uri");
            Intrinsics.checkNotNullParameter(e, "e");
            IAnnieXLifeCycle.DefaultImpls.onLoadFail(this, uri, e);
            this.a.d = false;
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("lynx load failed: ");
            sb.append(uri);
            feedCommonLogger.LJ(StringBuilderCache.release(sb), e);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onLoadUriSuccess(Uri uri, AnnieXLynxView annieXLynxView) {
            IAnnieXLifeCycle.DefaultImpls.onLoadUriSuccess(this, uri, annieXLynxView);
            FeedLongArticleLynxPresenter feedLongArticleLynxPresenter = this.a;
            feedLongArticleLynxPresenter.d = true;
            feedLongArticleLynxPresenter.T();
            FeedLongArticleLynxPresenter feedLongArticleLynxPresenter2 = this.a;
            QLiveData<Aweme> qLiveData = feedLongArticleLynxPresenter2.j;
            LifecycleOwner lifecycleOwner = feedLongArticleLynxPresenter2.getQContext().lifecycleOwner();
            AObjectS161S0100000_23 aObjectS161S0100000_23 = new AObjectS161S0100000_23(feedLongArticleLynxPresenter2, 81);
            Intrinsics.checkNotNullParameter(qLiveData, "<this>");
            Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
            qLiveData.observe(lifecycleOwner, new AObjectS79S0200000_23(aObjectS161S0100000_23, qLiveData, 2));
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onModuleMethodInvoked(String str, String str2, int i) {
            IAnnieXLifeCycle.DefaultImpls.onModuleMethodInvoked(this, str, str2, i);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
            IAnnieXLifeCycle.DefaultImpls.onTimingUpdate(this, map, map2, str);
        }

        @Override // com.bytedance.android.anniex.ui.IAnnieXLifeCycle
        public final void loadImage(Context context, String str, String str2, float f, float f2, Transformer transformer, ImageInterceptor.CompletionHandler completionHandler) {
            IAnnieXLifeCycle.DefaultImpls.loadImage(this, context, str, str2, f, f2, transformer, completionHandler);
        }
    };
    public final C1226580hun h = new JsEventSubscriber() { // from class: X.0hun
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            String sessionId = null;
            if (params != null && (string = params.getString("containerID")) != null && string.length() != 0) {
                AnnieXLynxView annieXLynxView = this.a.c;
                if (annieXLynxView != null) {
                    sessionId = annieXLynxView.getSessionId();
                }
                if (Intrinsics.areEqual(string, sessionId)) {
                    this.a.videoItemParams.mFeedContext.feedMobContext().LJIJ();
                }
            }
        }
    };
    public final QLiveData<Aweme> j = new QLiveData<>();
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 249));
    public C1226570hum l = new C1226570hum(0, 0, 0, 0);

    /* renamed from: m, reason: collision with root package name */
    public final ViewOnLayoutChangeListenerC1226600hup f10078m = new View.OnLayoutChangeListener() { // from class: X.0hup
        @Override // android.view.View.OnLayoutChangeListener
        public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.a.X();
        }
    };
    public final C1020940cZ7 n = new C1020940cZ7(this);

    public final void T() {
        if (this.c == null) {
            return;
        }
        for (IEvent iEvent : this.f) {
            AnnieXLynxView annieXLynxView = this.c;
            if (annieXLynxView != null) {
                annieXLynxView.sendEvent(iEvent.getName(), iEvent.getParams(), true);
            }
        }
        ((CopyOnWriteArrayList) this.f).clear();
    }

    public final C1226570hum U() {
        int iIntValue;
        int iLIZ;
        View viewRootView = getQContext().getUiManager().rootView();
        if (C14HE.LJIIJJI() != 0) {
            iIntValue = ((Number) this.k.getValue()).intValue();
        } else {
            iIntValue = ((Number) this.k.getValue()).intValue() + DuxUnitExtensionKt.LIZ(Integer.valueOf(UIUtils.getStatusBarHeight(viewRootView.getContext())));
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.id__res_0x7f0a3a35);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            iLIZ = DuxUnitExtensionKt.LIZ(Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getWidth()));
        } else {
            iLIZ = 61;
        }
        return new C1226570hum(iIntValue, iLIZ, DuxUnitExtensionKt.LIZ(Integer.valueOf(viewRootView.getHeight() - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewRootView, R.id.ig__res_0x7f0a3aad).getHeight())) + 64, 0);
    }

    public final void X() {
        String nickname;
        C1226570hum c1226570humU = U();
        if (!Intrinsics.areEqual(this.l, c1226570humU)) {
            this.l = c1226570humU;
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("left", this.l.LIZLLL);
            jSONObject.put("right", this.l.LIZIZ);
            jSONObject.put("top", this.l.LIZ);
            jSONObject.put("bottom", this.l.LIZJ);
            W("setContentInsets", jSONObject);
            FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            User author = this.videoItemParams.getAweme().getAuthor();
            if (author != null) {
                nickname = author.getNickname();
            } else {
                nickname = null;
            }
            sb.append(nickname);
            sb.append(" sendContentInsetsEvent: ");
            sb.append(this.l);
            feedCommonLogger.i("LongArticleLynx", StringBuilderCache.release(sb), this.videoItemParams.getAweme().getAid());
        }
    }

    @Override // X.C818150VwQ, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        ((CopyOnWriteArrayList) this.f).clear();
        this.j.removeObservers(getQContext().lifecycleOwner());
        this.j.setValue(null);
        Disposable disposable = this.i;
        if (disposable != null) {
            disposable.dispose();
        }
        this.i = null;
        this.l = new C1226570hum(0, 0, 0, 0);
        getQContext().getUiManager().rootView().removeOnLayoutChangeListener(this.f10078m);
        EventCenter.unregisterJsEventSubscriber("playEnd", this.h);
    }

    public final void V() {
        Display display;
        GlobalPropsHelper globalPropsHelper = GlobalPropsHelper.INSTANCE;
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        globalPropsHelper.getClass();
        GlobalPropsHelper.LJIL(fragmentActivityActivity);
        AnnieXLynxView annieXLynxView = this.c;
        if (annieXLynxView != null) {
            Map<String, Object> mapYk1 = ((C1226560hul) this.b.getValue()).Yk1(getQContext().activity());
            if (annieXLynxView.getHeight() > 0 && annieXLynxView.getWidth() > 0) {
                mapYk1.put("screenHeightPx", Integer.valueOf(annieXLynxView.getHeight()));
                mapYk1.put("screenWidthPx", Integer.valueOf(annieXLynxView.getWidth()));
                BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
                double height = annieXLynxView.getHeight();
                Context context = getQContext().context();
                bulletDeviceUtils.getClass();
                mapYk1.put("screenHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, height)));
                mapYk1.put("screenWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(getQContext().context(), annieXLynxView.getWidth())));
                mapYk1.put("contentHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(getQContext().context(), annieXLynxView.getHeight())));
                mapYk1.put("contentWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(getQContext().context(), annieXLynxView.getWidth())));
                mapYk1.put("containerHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(getQContext().context(), annieXLynxView.getHeight())));
                mapYk1.put("containerWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(getQContext().context(), annieXLynxView.getWidth())));
            }
            annieXLynxView.updateGlobalProps(mapYk1);
        }
        if (!IPadCommonServiceDelegate.INSTANCE.isPad() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return;
        }
        if (Build.VERSION.SDK_INT >= 30) {
            Activity activityLIZ = C1226520huh.LIZ(getQContext().context());
            if (activityLIZ != null && (display = activityLIZ.getDisplay()) != null) {
                display.getMode().getPhysicalHeight();
                display.getMode().getPhysicalWidth();
            }
        } else {
            ScreenInfo screenInfo = ViewUtil.INSTANCE.getScreenInfo(getQContext().context());
            if (screenInfo != null) {
                screenInfo.getHeight();
            }
        }
        try {
            W("windowResize", null);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.search_article.pre.FeedLongArticleLynxPresenter", "sendWindowReSizeEvent", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QLiveData<Integer> doAdaptation;
        QLiveData<String> qLiveData;
        QLiveData<String> qLiveData2;
        QLiveData<String> qLiveData3;
        QLiveData<Boolean> qLiveData4;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        fragment.getLifecycle().addObserver(this.n);
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) this.a.getValue();
        if (feedItemFragmentVM != null && (qLiveData4 = feedItemFragmentVM.b) != null) {
            qLiveData4.observe(fragment, new AObserverS256S0100000_26(this, 27));
        }
        FeedItemFragmentVM feedItemFragmentVM2 = (FeedItemFragmentVM) this.a.getValue();
        if (feedItemFragmentVM2 != null && (qLiveData3 = feedItemFragmentVM2.k) != null) {
            qLiveData3.observe(fragment, new AObserverS256S0100000_26(this, 28));
        }
        FeedItemFragmentVM feedItemFragmentVM3 = (FeedItemFragmentVM) this.a.getValue();
        if (feedItemFragmentVM3 != null && (qLiveData2 = feedItemFragmentVM3.i) != null) {
            qLiveData2.observe(fragment, new AObserverS256S0100000_26(this, 29));
        }
        FeedItemFragmentVM feedItemFragmentVM4 = (FeedItemFragmentVM) this.a.getValue();
        if (feedItemFragmentVM4 != null && (qLiveData = feedItemFragmentVM4.h) != null) {
            qLiveData.observe(fragment, new AObserverS256S0100000_26(this, 30));
        }
        FeedItemFragmentVM feedItemFragmentVM5 = (FeedItemFragmentVM) this.a.getValue();
        if (feedItemFragmentVM5 != null && (doAdaptation = feedItemFragmentVM5.getDoAdaptation()) != null) {
            doAdaptation.observe(fragment, new AObserverS256S0100000_26(this, 31));
        }
        DialogShowingManager.Companion.getInstance(getQContext().context()).observeLiveData("any_panel", getQContext().lifecycleOwner(), new AObjectS164S0100000_26(this, 77));
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x0175  */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel r16) {
        /*
            Method dump skipped, instructions count: 494
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.search_article.presenter.FeedLongArticleLynxPresenter.onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }

    public final void W(final String str, final JSONObject jSONObject) {
        ((CopyOnWriteArrayList) this.f).add(new IEvent(str, jSONObject) { // from class: X.0huq
            public final String LIZ;
            public final Object LIZIZ;

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return this.LIZ;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                return this.LIZIZ;
            }

            {
                this.LIZ = str;
                this.LIZIZ = jSONObject;
            }
        });
        T();
    }
}
