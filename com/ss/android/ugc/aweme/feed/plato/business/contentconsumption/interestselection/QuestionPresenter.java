package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection;

import X.C1025120cfr;
import X.C1398770mOW;
import X.C1655810t56;
import X.C1667130tNM;
import X.C1667150tNO;
import X.C1690660tzJ;
import X.C19948512ue;
import X.C818150VwQ;
import Y.AObserverS259S0100000_29;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.groot.log.QuestionnaireAILogger;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS558S0200000_33;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class QuestionPresenter extends C818150VwQ {
    public final MonitorScrollFrameLayout a;
    public C1667130tNM b;
    public FeedItemFragmentVM c;
    public C1655810t56 d;
    public int e;
    public FrameLayout f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        release();
    }

    public final boolean T() {
        if (!Intrinsics.areEqual(this.videoItemParams.getEventType(), "homepage_mediumvideo") && !Intrinsics.areEqual(this.videoItemParams.getEventType(), "compilation_play")) {
            return false;
        }
        return true;
    }

    public final void release() {
        QLiveData<Integer> qLiveData;
        QLiveData<C1690660tzJ> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        C1667130tNM c1667130tNM = this.b;
        if (c1667130tNM != null) {
            if ((c1667130tNM.LJIILLIIL & 4) == 4) {
                c1667130tNM.LIZLLL(false);
            }
            c1667130tNM.LJII(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c1667130tNM.LIZIZ);
            c1667130tNM.LIZ.setMonitor(null);
            c1667130tNM.LIZ.setDisablePinch(false);
            EventBus.getDefault().unregister(c1667130tNM);
            FeedItemFragmentVM feedItemFragmentVM = this.c;
            if (feedItemFragmentVM != null && (qLiveData3 = feedItemFragmentVM.b) != null) {
                qLiveData3.removeObserver((Observer) this.g.getValue());
            }
            FeedItemFragmentVM feedItemFragmentVM2 = this.c;
            if (feedItemFragmentVM2 != null && (qLiveData2 = feedItemFragmentVM2.K4) != null) {
                qLiveData2.removeObserver((Observer) this.h.getValue());
            }
            C1655810t56 c1655810t56 = this.d;
            if (c1655810t56 != null && (qLiveData = c1655810t56.z) != null) {
                qLiveData.removeObserver((Observer) this.i.getValue());
            }
            this.videoItemParams.mFeedContext.feedPlayerContext().removeObserverForever((C1398770mOW) this.j.getValue());
        }
        this.b = null;
    }

    public QuestionPresenter(MonitorScrollFrameLayout monitorScrollFrameLayout) {
        Intrinsics.checkNotNullParameter(monitorScrollFrameLayout, "monitorScrollFrameLayout");
        this.a = monitorScrollFrameLayout;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 362));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 361));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS864S0100000_33(this, 363));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS860S0100000_29(this, 326));
    }

    @Subscribe
    public final void onLongVideoQuestionEvent(C1667150tNO event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = QuestionnaireAILogger.LIZ;
        String eventType = this.videoItemParams.getEventType();
        Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive questionnaire insert event: aweme_id = ");
        sb.append(event.LIZ);
        QuestionnaireAILogger.LIZIZ(eventType, StringBuilderCache.release(sb));
        if (T() && Intrinsics.areEqual(this.videoItemParams.getAweme().getAid(), event.LIZ)) {
            MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS558S0200000_33(event, this, 30));
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(final Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = this.videoItemParams.feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        this.c = feedItemFragmentVM;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b6) != null) {
            qLiveData.observe(fragment, new AObserverS259S0100000_29(this, 80));
        }
        super.observeVM(fragment);
        if (T()) {
            EventBusWrapper.register(this);
            fragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0lXJ
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    fragment.getLifecycle().removeObserver(this);
                    EventBusWrapper.unregister(this);
                    Lazy lazy = QuestionnaireAILogger.LIZ;
                    String eventType = this.videoItemParams.getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("unregister questionnaire insert event: aweme_id = ");
                    sb.append(this.videoItemParams.getAweme().getAid());
                    QuestionnaireAILogger.LIZIZ(eventType, StringBuilderCache.release(sb));
                }
            });
            C19948512ue c19948512ue = new C19948512ue();
            c19948512ue.LJIIJJI(this.videoItemParams.getAweme().getAid(), "awemeId");
            c19948512ue.LIZIZ = this.videoItemParams.getAweme();
            SmartServiceManager.Companion.instance().onNotifyCommonEvent("long_video_inner_created", c19948512ue);
            Lazy lazy = QuestionnaireAILogger.LIZ;
            String eventType = this.videoItemParams.getEventType();
            Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register questionnaire insert event: aweme_id = ");
            sb.append(this.videoItemParams.getAweme().getAid());
            QuestionnaireAILogger.LIZIZ(eventType, StringBuilderCache.release(sb));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void U(boolean r13) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPresenter.U(boolean):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:69:0x011a, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2.version, "4.1") != false) goto L70;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013e  */
    @Override // X.C818150VwQ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel r8) {
        /*
            Method dump skipped, instructions count: 374
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection.QuestionPresenter.onBindSafe(com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
