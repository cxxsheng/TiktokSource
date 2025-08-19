package com.ss.android.ugc.aweme.pinch.pip.component;

import X.C1025120cfr;
import X.C1075890dzk;
import X.C1655810t56;
import X.C1667960tOh;
import X.C1668090tOu;
import X.C1668100tOv;
import X.C1668110tOw;
import X.C871930Y2i;
import X.HandlerC1668070tOs;
import X.InterfaceC1657860t8P;
import X.InterfaceC1659530tB6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import Y.AConsumerS120S0100000_33;
import Y.AOSubscribeS763S0100000_12;
import Y.AObjectS170S0100000_33;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.Observer;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.experiments.PortraitSupportTimingCloseExp;
import com.ss.android.ugc.aweme.experiment.FirstFrameKevaOpt;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.IPinchViewModel;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.floatwindow.FloatWinMgr;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.CommonHorizonView;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.pinch.FamiliarPIPServiceImpl;
import com.ss.android.ugc.aweme.pinch.pip.component.FeedPIPComponentV2;
import com.ss.android.ugc.aweme.pinch.pip.experiment.FeedPIPGuideCloseSetting;
import com.ss.android.ugc.aweme.pinch.pip.experiment.FeedPIPKevaOptSwitch;
import com.ss.android.ugc.aweme.pinch.pip.window.FloatWindow;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class FeedPIPComponentV2 extends AbsFeedComponent implements ByteXGenericLifecycleObserver {
    public final Lazy A;
    public int B;
    public PopupWindow C;
    public Triple<String, String, Float> D;
    public final AObjectS170S0100000_33 E;
    public final String j;
    public final int k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final long f11571m;
    public final HandlerC1668070tOs n;
    public final Lazy o;
    public InterfaceC1657860t8P p;
    public final Lazy q;
    public FloatWindow r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11572t;
    public boolean u;
    public boolean v;
    public int w;
    public final CompositeDisposable x;
    public final C1668090tOu y;
    public final Lazy z;

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void activityOnResume() {
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "FeedPIPComponentV2";
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            activityOnResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            activityOnPause();
        }
    }

    public final IPinchViewModel LJLJI() {
        return (IPinchViewModel) this.o.getValue();
    }

    public final void LJJZ() {
        PopupWindow popupWindow;
        PopupWindow popupWindow2 = this.C;
        if (popupWindow2 != null && popupWindow2.isShowing() && (popupWindow = this.C) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
        }
    }

    public final boolean LJLL() {
        VideoItemParams videoItemParams;
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder == null || (videoItemParams = currentViewHolder.getVideoItemParams()) == null || !videoItemParams.LJJJLL()) {
            return false;
        }
        return true;
    }

    public final Aweme LJL() {
        IFeedViewHolder currentViewHolder;
        if (!AggregatedPlayerRefactorExperiment.LIZJ(getCurrentViewHolder())) {
            if (LJLL()) {
                IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
                if (currentViewHolder2 != null && (currentViewHolder = currentViewHolder2.getCurrentViewHolder()) != null) {
                    return currentViewHolder.getAweme();
                }
                return null;
            }
            return getCurrentAweme();
        }
        return getCurrentAweme();
    }

    public final C1655810t56 LJLIL() {
        VideoItemParams videoItemParams;
        C1025120cfr c1025120cfr;
        IFeedViewHolder currentViewHolder = getCurrentViewHolder();
        if (currentViewHolder == null || (videoItemParams = currentViewHolder.getVideoItemParams()) == null || (c1025120cfr = videoItemParams.feedItemFragment) == null) {
            return null;
        }
        if (c1025120cfr.getActivity() != null && !c1025120cfr.isDetached()) {
            return (C1655810t56) ViewModelProviders.of(c1025120cfr, c1025120cfr.getFactory()).get(C1655810t56.class);
        }
        IFeedViewHolder currentViewHolder2 = getCurrentViewHolder();
        if (currentViewHolder2 == null) {
            return null;
        }
        return currentViewHolder2.getFeedFamiliarVM();
    }

    public final List<String> LJLJJLL() {
        Aweme awemeY01;
        String storyWrappedAwemeId;
        if (LJLL()) {
            InterfaceC1657860t8P interfaceC1657860t8PLJLJL = LJLJL();
            if (interfaceC1657860t8PLJLJL != null) {
                Aweme currentAweme = getCurrentAweme();
                if (currentAweme != null) {
                    storyWrappedAwemeId = currentAweme.getStoryWrappedAwemeId();
                } else {
                    storyWrappedAwemeId = null;
                }
                awemeY01 = interfaceC1657860t8PLJLJL.Y01(storyWrappedAwemeId);
            } else {
                awemeY01 = null;
            }
            InterfaceC1657860t8P interfaceC1657860t8PLJLJL2 = LJLJL();
            if (interfaceC1657860t8PLJLJL2 == null) {
                return null;
            }
            return interfaceC1657860t8PLJLJL2.Wb0(awemeY01);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final InterfaceC1657860t8P LJLJL() {
        Fragment fragment = getFragment();
        if (fragment == null) {
            return null;
        }
        if (this.p == null && fragment.isAdded()) {
            this.p = FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, getEventType());
        }
        return this.p;
    }

    public final void LJLLI() {
        Keva keva = C1668100tOv.LIZ;
        String str = C1668100tOv.LJFF;
        String string = keva.getString(str, "");
        if (!TextUtils.isEmpty(string)) {
            keva.erase(str);
            C1667960tOh.LIZ(null, "kill", string, 1);
            C1667960tOh.LIZIZ(Long.valueOf(keva.getLong("showing_duration", 0L)), string, getCurrentAweme());
            keva.storeLong("showing_duration", 0L);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0038  */
    @androidx.lifecycle.OnLifecycleEvent(androidx.lifecycle.Lifecycle.Event.ON_PAUSE)
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void activityOnPause() {
        /*
            r4 = this;
            com.bytedance.keva.Keva r0 = X.C1668100tOv.LIZ
            long r2 = android.os.SystemClock.elapsedRealtime()
            com.bytedance.keva.Keva r1 = X.C1668100tOv.LIZ
            java.lang.String r0 = "pinch_pause"
            r1.storeLong(r0, r2)
            X.0tB6 r0 = r4.a
            com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext r1 = r0.feedPlayerContext()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.LJL()
            boolean r0 = r1.LJIJJLI(r0)
            if (r0 != 0) goto L38
            kotlin.Lazy r0 = r4.q
            java.lang.Object r0 = r0.getValue()
            X.0tBT r0 = (X.C1659760tBT) r0
            r2 = 0
            if (r0 == 0) goto L39
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.c
            if (r0 == 0) goto L39
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L39
        L38:
            r2 = 1
        L39:
            r4.u = r2
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.pip.component.FeedPIPComponentV2.activityOnPause():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        FragmentActivity activity;
        Lifecycle lifecycle;
        super.onDestroyView();
        CrashlyticsWrapper.log(6, this.j, "onDestroyView");
        FloatWindow floatWindow = this.r;
        if (floatWindow != null) {
            floatWindow.g.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
            CommonHorizonView commonHorizonView = floatWindow.r;
            if (commonHorizonView != null) {
                commonHorizonView.onDestroy();
            }
        }
        CompositeDisposable compositeDisposable = this.x;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
        Fragment fragment = getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.removeObserver(this);
        }
        ProcessLifecycleOwner.Companion.get().getLifecycle().removeObserver(this.y);
        if (PortraitSupportTimingCloseExp.LIZ()) {
            FamiliarPIPServiceImpl familiarPIPServiceImpl = FamiliarPIPServiceImpl.LIZ;
            ((LiveData) FamiliarPIPServiceImpl.LIZIZ.getValue()).removeObserver((Observer) this.A.getValue());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x001f  */
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPause() {
        /*
            r1 = this;
            super.onPause()
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r1.getCurrentViewHolder()
            boolean r0 = com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment.LIZJ(r0)
            if (r0 == 0) goto L30
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r1.getCurrentViewHolder()
            if (r0 == 0) goto L52
            X.0t56 r0 = r0.getFeedFamiliarVM()
            if (r0 == 0) goto L52
            X.0t56 r0 = r0.Yk1()
        L1d:
            if (r0 == 0) goto L52
            kotlin.jvm.functions.Function0<java.lang.Boolean> r0 = r0.f3555O
            if (r0 == 0) goto L52
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
        L2d:
            r1.v = r0
            return
        L30:
            boolean r0 = r1.LJLL()
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r1.getCurrentViewHolder()
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r0.getCurrentViewHolder()
            if (r0 == 0) goto L52
            X.0t56 r0 = r0.getFeedFamiliarVM()
            goto L1d
        L47:
            com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r0 = r1.getCurrentViewHolder()
            if (r0 == 0) goto L52
            X.0t56 r0 = r0.getFeedFamiliarVM()
            goto L1d
        L52:
            r0 = 1
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.pinch.pip.component.FeedPIPComponentV2.onPause():void");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onResume() {
        Integer numLIZJ;
        int iIntValue;
        View viewInflate;
        TextView textView;
        TextView textView2;
        Integer numLIZIZ;
        QArchLiveData<C1075890dzk> qArchLiveData;
        super.onResume();
        C1655810t56 c1655810t56LJLIL = LJLIL();
        if (c1655810t56LJLIL != null && (qArchLiveData = c1655810t56LJLIL.s) != null) {
            qArchLiveData.removeObserver(this.E);
        }
        this.D = null;
        this.v = true;
        FloatWindow floatWindow = this.r;
        if (floatWindow != null) {
            floatWindow.LJ(null);
        }
        this.r = null;
        if (this.f11572t) {
            this.f11572t = false;
            Lazy lazy = FeedPIPGuideCloseSetting.LIZIZ;
            C1668110tOw c1668110tOw = (C1668110tOw) lazy.getValue();
            if (c1668110tOw != null && (numLIZJ = c1668110tOw.LIZJ()) != null) {
                int iIntValue2 = numLIZJ.intValue();
                Keva keva = C1668100tOv.LIZ;
                if (keva.getInt(C1668100tOv.LIZJ, 0) >= iIntValue2) {
                    C1668110tOw c1668110tOw2 = (C1668110tOw) lazy.getValue();
                    if (c1668110tOw2 != null && (numLIZIZ = c1668110tOw2.LIZIZ()) != null) {
                        iIntValue = numLIZIZ.intValue();
                    } else {
                        iIntValue = 2;
                    }
                    String str = C1668100tOv.LIZLLL;
                    if (keva.getInt(str, 0) < iIntValue) {
                        keva.storeInt(str, keva.getInt(str, 0) + 1);
                        C1668100tOv.LIZ(Boolean.FALSE);
                        PopupWindow popupWindow = new PopupWindow(LJJLIIJ());
                        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                        if (layoutInflaterFrom != null && (viewInflate = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d098c, (ViewGroup) null)) != null) {
                            ViewGroup.LayoutParams layoutParams = viewInflate.getLayoutParams();
                            if (layoutParams != null) {
                                layoutParams.height = (int) UIUtils.dip2Px(getContext(), 56.0f);
                            }
                            popupWindow.setContentView(viewInflate);
                            popupWindow.setWidth(((Number) this.z.getValue()).intValue() - ((int) UIUtils.dip2Px(getContext(), 20.0f)));
                            popupWindow.setHeight((int) UIUtils.dip2Px(getContext(), 56.0f));
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3og_res_0x7f0ac0a3);
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof TextView) && (textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                                textView2.setText("你可以选择关闭画中画功能");
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3n0_res_0x7f0ac08f);
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof TextView) && (textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2) != null) {
                                    textView.setText("去设置");
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, new ACListenerS42S0100000_4(this, 451));
                            }
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.li4);
                            if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof View) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(viewInflate, 3343));
                            }
                        }
                        popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, LJJLIIJ().findViewById(android.R.id.content), 8388691, (int) UIUtils.dip2Px(getContext(), 10.0f), (int) UIUtils.dip2Px(getContext(), 46.0f));
                        sendEmptyMessageDelayed(this.k, PageSessionHandleDelay.DEFAULT);
                        TrackerAttributionWrapper.LIZLLL("small_window_snackbar_show", "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "com.ss.android.ugc.aweme.pinch.pip.util.FeedPIPMobHelper", "guideCloseBarShow", "()V", "0");
                        this.C = popupWindow;
                    }
                }
            }
        }
    }

    @Subscribe
    public final void onVideoPlayerEvent(C871930Y2i status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.s = false;
        if (status.LIZJ == 8) {
            this.s = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0tOu] */
    public FeedPIPComponentV2(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = "FeedPIPComponentV2";
        this.k = 20;
        this.l = 10;
        this.f11571m = 1000L;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0tOs
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                FloatWindow floatWindow;
                FloatWinMgr floatWinMgr;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                int i = msg.what;
                FeedPIPComponentV2 feedPIPComponentV2 = this.r;
                if (i == feedPIPComponentV2.k) {
                    feedPIPComponentV2.LJJZ();
                    return;
                }
                if (i != feedPIPComponentV2.l || (floatWindow = feedPIPComponentV2.r) == null || !floatWindow.LJIIJJI()) {
                    return;
                }
                Keva keva = C1668100tOv.LIZ;
                FloatWindow floatWindow2 = this.r.r;
                long jLIZLLL = 0;
                if (floatWindow2 != null && (floatWinMgr = floatWindow2.h) != null) {
                    jLIZLLL = floatWinMgr.LIZLLL();
                }
                C1668100tOv.LIZ.storeLong("showing_duration", jLIZLLL);
                FeedPIPComponentV2 feedPIPComponentV22 = this.r;
                sendEmptyMessageDelayed(feedPIPComponentV22.l, feedPIPComponentV22.f11571m);
            }
        };
        QmiHandler.setName2(transmitHandler, "FeedPIPComponentV2_<init>_H");
        this.n = (HandlerC1668070tOs) transmitHandler;
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 876));
        this.q = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 875));
        this.v = true;
        this.x = new CompositeDisposable();
        this.y = new ByteXGenericLifecycleObserver() { // from class: X.0tOu
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_STOP) {
                    onAppBackgrounded();
                } else if (event == Lifecycle.Event.ON_START) {
                    onAppForegrounded();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_START)
            public final void onAppForegrounded() {
                this.a.getClass();
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
            public final void onAppBackgrounded() {
                Fragment fragment;
                FragmentActivity activity;
                this.a.getClass();
                IPinchViewModel iPinchViewModelLJLJI = this.a.LJLJI();
                if (iPinchViewModelLJLJI != null && iPinchViewModelLJLJI.Eg1() && (fragment = this.a.getFragment()) != null && (activity = fragment.getActivity()) != null && Integer.valueOf(activity.hashCode()).equals(Integer.valueOf(this.a.w))) {
                    final FeedPIPComponentV2 feedPIPComponentV2 = this.a;
                    feedPIPComponentV2.n.post(new Runnable() { // from class: X.0tOq
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:104:0x01cc  */
                        /* JADX WARN: Removed duplicated region for block: B:163:0x02f2 A[PHI: r0
                          0x02f2: PHI (r0v94 com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder) = 
                          (r0v49 com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder)
                          (r0v104 com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder)
                         binds: [B:105:0x01d2, B:103:0x01ca] A[DONT_GENERATE, DONT_INLINE]] */
                        /* JADX WARN: Removed duplicated region for block: B:177:0x0336  */
                        /* JADX WARN: Removed duplicated region for block: B:179:0x033c  */
                        /* JADX WARN: Removed duplicated region for block: B:212:0x03a7  */
                        /* JADX WARN: Removed duplicated region for block: B:9:0x002c  */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() {
                            /*
                                Method dump skipped, instructions count: 957
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1668050tOq.run():void");
                        }
                    });
                }
            }
        };
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 613));
        this.A = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 877));
        this.B = -1;
        this.E = new AObjectS170S0100000_33(this, 342);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        FragmentActivity activity;
        Lifecycle lifecycle;
        EventBusWrapper.register(this);
        IPinchViewModel iPinchViewModelLJLJI = LJLJI();
        if (iPinchViewModelLJLJI != null) {
            iPinchViewModelLJLJI.V30(getFragment(), new AObjectS170S0100000_33(this, 343));
        }
        this.w = LJJLIIJ().hashCode();
        Disposable disposableSubscribe = AppMonitor.INSTANCE.getActivityResumedOb().subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 537), 72));
        CompositeDisposable compositeDisposable = this.x;
        if (compositeDisposable != null) {
            compositeDisposable.add(disposableSubscribe);
        }
        if (FirstFrameKevaOpt.LIZ() && true == ((Boolean) FeedPIPKevaOptSwitch.LIZ.getValue()).booleanValue()) {
            Disposable disposableSubscribe2 = Observable.create(new AOSubscribeS763S0100000_12(this, 17)).subscribeOn(Schedulers.io()).subscribe(new AConsumerS120S0100000_33((Function1) new ALambdaS917S0100000_33(this, 536), 72), new AConsumerS120S0100000_33((Function1) AFLambdaS383S0000000_25.get$arr$(466), 72));
            CompositeDisposable compositeDisposable2 = this.x;
            if (compositeDisposable2 != null) {
                compositeDisposable2.add(disposableSubscribe2);
            }
        } else {
            LJLLI();
        }
        Fragment fragment = getFragment();
        if (fragment != null && (activity = fragment.getActivity()) != null && (lifecycle = activity.getLifecycle()) != null) {
            lifecycle.addObserver(this);
        }
        ProcessLifecycleOwner.Companion.get().getLifecycle().addObserver(this.y);
        if (PortraitSupportTimingCloseExp.LIZ()) {
            FamiliarPIPServiceImpl familiarPIPServiceImpl = FamiliarPIPServiceImpl.LIZ;
            ((LiveData) FamiliarPIPServiceImpl.LIZIZ.getValue()).observeForever((Observer) this.A.getValue());
        }
    }
}
