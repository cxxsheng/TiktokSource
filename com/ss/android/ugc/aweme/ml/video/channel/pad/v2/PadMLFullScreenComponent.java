package com.ss.android.ugc.aweme.ml.video.channel.pad.v2;

import X.AnonymousClass0976;
import X.C0FPX;
import X.C0WI7;
import X.C0WI8;
import X.C1227850hwq;
import X.C1268960j19;
import X.C1689430txK;
import X.C1690660tzJ;
import X.C1701930uHU;
import X.C1B2O;
import X.C1B54;
import X.C2008707n8;
import X.C374230Ef4;
import X.C801802xx;
import X.InterfaceC1297170jke;
import X.InterfaceC1388805Ox;
import X.InterfaceC1659530tB6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS45S0100000_8;
import Y.AObjectS170S0100000_33;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.indicator.IndicatorExternalsKt;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QStateViewModel;
import com.ss.android.ugc.aweme.ml.video.channel.MLVideoChannelFragment;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.ml.video.channel.api.MLVideoChannelType;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v2.PadMLFullScreenComponent;
import com.ss.android.ugc.aweme.ml.video.channel.pad.v2.view.DrawerContainerView;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes28.dex */
public final class PadMLFullScreenComponent extends AbsFeedComponent {
    public DrawerLayout j;
    public View k;
    public DuxImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final TransmitHandler f11345m;
    public long n;
    public C1B2O o;
    public final C0FPX p;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "PadMLFullScreenComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        super.onPageSelected(i);
        EventBusWrapper.post(new C2008707n8(i + 1));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handlePauseP(params);
        C1B2O c1b2o = this.o;
        if (c1b2o != null) {
            boolean zPush = SceneContextTracker.push(c1b2o, "handleResumeP", "fragment");
            c1b2o.handleResumeP(params);
            SceneContextTracker.pop(zPush);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        C1B2O c1b2o = this.o;
        if (c1b2o != null) {
            boolean zPush = SceneContextTracker.push(c1b2o, "handleResumeP", "fragment");
            c1b2o.handleResumeP(params);
            SceneContextTracker.pop(zPush);
        }
    }

    @Subscribe
    public final void onRecommendUserLoaded(C801802xx isLoad) {
        Intrinsics.checkNotNullParameter(isLoad, "isLoad");
        DrawerLayout drawerLayout = this.j;
        if (drawerLayout != null) {
            drawerLayout.openDrawer(3);
        }
        C1689430txK.LIZ = "auto";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0FPX] */
    public PadMLFullScreenComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "PadMLFullScreenComponent_<init>_handler");
        this.f11345m = transmitHandler;
        this.p = new Runnable() { // from class: X.0FPX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DrawerLayout drawerLayout = this.a.j;
                if (drawerLayout != null) {
                    drawerLayout.closeDrawer(3);
                }
                C1689430txK.LIZ = "auto";
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        ViewGroup viewGroup;
        final DrawerLayout drawerLayout;
        try {
            if (LJJLIIJ() != null) {
                QStateViewModel qStateViewModel = (QStateViewModel) ViewModelProviders.of(LJJLIIJ()).get(C1B54.class);
                if (qStateViewModel != null) {
                    C374230Ef4.LIZ(qStateViewModel, LJJLIIJ(), new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.ml.video.channel.pad.v2.PadMLFullScreenComponent$observeRefreshingState$1
                        @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                        public Object get(Object obj) {
                            return Boolean.valueOf(((C1701930uHU) obj).LIZ);
                        }
                    }, new PadMLFullScreenComponent$observeRefreshingState$2(this, null));
                }
            }
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.pad1.v2.pad43", "gvmod", "java/lang/IllegalStateException", ProfileManager.VERSION);
        }
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d25d9, viewGroup, false);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate instanceof DrawerLayout) {
                drawerLayout = (DrawerLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            } else {
                drawerLayout = null;
            }
            this.j = drawerLayout;
            if (drawerLayout != null) {
                drawerLayout.addDrawerListener(new DrawerLayout.DrawerListener() { // from class: X.0uHX
                    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                    public final void onDrawerStateChanged(int i) {
                        if (i == 1) {
                            C1689430txK.LIZ = "slide";
                        }
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(drawerLayout, R.id.fy8);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                            DrawerLayout drawerLayout2 = drawerLayout;
                            if (i == 0 && Intrinsics.areEqual(C1689430txK.LIZ, "auto") && drawerLayout2.isDrawerOpen(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) {
                                C1689430txK.LIZ = "click";
                            }
                        }
                    }

                    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                    public final void onDrawerOpened(View drawerView) {
                        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                        PadMLFullScreenComponent padMLFullScreenComponent = this.LIZ;
                        TransmitHandler transmitHandler = padMLFullScreenComponent.f11345m;
                        QmiHandler.removeCallbacks2(transmitHandler, padMLFullScreenComponent.p);
                        transmitHandler.postDelayed(padMLFullScreenComponent.p, 5000L);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", C2384211IEu.LIZIZ.LJIILLIIL());
                        eventMapBuilderNewBuilder.appendParam("enter_method", C1689430txK.LIZ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_mediumvideo_list_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "mobFeedListShow", "()V", "0");
                        this.LIZ.n = SystemClock.elapsedRealtime();
                        C1689430txK.LIZ = "click";
                    }

                    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                    public final void onDrawerClosed(View drawerView) {
                        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                        PadMLFullScreenComponent padMLFullScreenComponent = this.LIZ;
                        QmiHandler.removeCallbacks2(padMLFullScreenComponent.f11345m, padMLFullScreenComponent.p);
                        C1233380i5l c1233380i5l = C1233380i5l.LIZ;
                        FragmentActivity activity = this.LIZ.LJJLIIJ();
                        View view2 = this.LIZ.k;
                        c1233380i5l.getClass();
                        Intrinsics.checkNotNullParameter(activity, "activity");
                        if (view2 != null) {
                            Keva keva = C1233380i5l.LIZIZ;
                            if (!keva.getBoolean("is_drawer_guide_shown", false)) {
                                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                                builder.setXOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                                builder.setBubbleText("展开列表快速筛选视频");
                                builder.build().show(view2, 5, true);
                                keva.storeBoolean("is_drawer_guide_shown", true);
                            }
                        }
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.LIZ.n;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", C2384211IEu.LIZIZ.LJIILLIIL());
                        eventMapBuilderNewBuilder.appendParam("exit_method", C1689430txK.LIZ);
                        eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("pad_mediumvideo_list_stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "com.ss.android.ugc.aweme.ml.video.channel.pad.base.mob.PadMLVideoChannelMobHelper", "mobFeedListStayTime", "(J)V", "0");
                        C1689430txK.LIZ = "click";
                    }

                    @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
                    public final void onDrawerSlide(View drawerView, float f) {
                        Intrinsics.checkNotNullParameter(drawerView, "drawerView");
                        DuxWindowAdaptManager.INSTANCE.getClass();
                        float f2 = 287;
                        float fMax = Math.max((MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - ((1 - f) * DuxWindowAdaptManager.LJI(null).LIZJ)) / MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0.0f);
                        View view2 = this.LIZ.k;
                        if (view2 != null) {
                            view2.setTranslationX(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) * fMax);
                        }
                        DuxImageView duxImageView = this.LIZ.l;
                        if (duxImageView != null) {
                            duxImageView.setRotation((-180) * fMax);
                        }
                    }
                });
                drawerLayout.setScrimColor(0);
                drawerLayout.setDrawerLockMode(0);
                IMLVideoChannelService.LIZ.getClass();
                MLVideoChannelFragment mLVideoChannelFragmentLJIJJLI = C1268960j19.LIZ().LJIJJLI(MLVideoChannelType.PAD_LONG_VIDEO_FEED_DRAWER_PAGE);
                if ((mLVideoChannelFragmentLJIJJLI instanceof C1B2O) && mLVideoChannelFragmentLJIJJLI != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = LJJLIIJ().getSupportFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.add(R.id.if0, mLVideoChannelFragmentLJIJJLI);
                    fragmentTransactionBeginTransaction.commit();
                } else {
                    mLVideoChannelFragmentLJIJJLI = null;
                }
                this.o = mLVideoChannelFragmentLJIJJLI;
                final DrawerContainerView drawerContainerView = (DrawerContainerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(drawerLayout, R.id.fy8);
                if (drawerContainerView != null) {
                    DuxWindowAdaptManager.INSTANCE.getClass();
                    IndicatorExternalsKt.LIZ(drawerContainerView, DuxWindowAdaptManager.LJI(null).LIZJ);
                    Fragment fragment = getFragment();
                    if (fragment != null) {
                        DuxWindowAdaptManager.LJ(new C1227850hwq(fragment), false, new InterfaceC1297170jke() { // from class: X.0uHY
                            @Override // X.InterfaceC1297170jke
                            public final void onChange(C1I11 windowSizeUpdate) {
                                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                                IndicatorExternalsKt.LIZ(drawerContainerView, windowSizeUpdate.LIZIZ.LIZJ);
                            }
                        });
                    }
                    drawerContainerView.setOnTouchStartListener(new InterfaceC1388805Ox() { // from class: X.0FPW
                        @Override // X.InterfaceC1388805Ox
                        public final void LIZJ() {
                            PadMLFullScreenComponent padMLFullScreenComponent = this.LIZ;
                            QmiHandler.removeCallbacks2(padMLFullScreenComponent.f11345m, padMLFullScreenComponent.p);
                        }

                        @Override // X.InterfaceC1388805Ox
                        public final void LIZ() {
                            PadMLFullScreenComponent padMLFullScreenComponent = this.LIZ;
                            TransmitHandler transmitHandler = padMLFullScreenComponent.f11345m;
                            QmiHandler.removeCallbacks2(transmitHandler, padMLFullScreenComponent.p);
                            transmitHandler.postDelayed(padMLFullScreenComponent.p, 5000L);
                        }
                    });
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(drawerLayout, R.id.v9__res_0x7f0a9185);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS45S0100000_8(this, 75));
                }
                ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(drawerLayout, R.id.ic2);
                if (viewGroup2 != null) {
                    Iterator<View> it = new C0WI8(viewGroup).iterator();
                    while (true) {
                        C0WI7 c0wi7 = (C0WI7) it;
                        if (!c0wi7.hasNext()) {
                            break;
                        }
                        View view2 = (View) c0wi7.next();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2);
                        viewGroup2.addView(view2);
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(drawerLayout.getContext()), R.layout.__res_0x7f0d25d8, viewGroup, false);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.gj6);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                        AnonymousClass0976.LJFF(8, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, new ACListenerS40S0100000_2(drawerLayout, 3185));
                    }
                    this.l = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2, R.id.gj5);
                    this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2;
                    viewGroup2.addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate2);
                }
            }
            viewGroup.addView(this.j);
        }
        CleanModeExecutor.INSTANCE.observeNonHolderClean(getFragment(), getEventType(), new AObjectS170S0100000_33(this, 309));
    }
}
