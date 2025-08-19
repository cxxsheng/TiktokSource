package com.ss.android.ugc.aweme.playlet.cinema;

import X.C032J;
import X.C08B4;
import X.C1233810i6S;
import X.C1297240jkl;
import X.C1297660jlR;
import X.C1299050jng;
import X.C1356290lI0;
import X.C1690660tzJ;
import X.C1697090u9g;
import X.C1697140u9l;
import X.C1700320uEt;
import X.C1B19;
import X.C1B1A;
import X.C1B20;
import X.C1B2O;
import X.C1BUA;
import X.C2202161B0p;
import X.C2202171B0q;
import X.C374230Ef4;
import X.C405830Fow;
import X.InterfaceC1697150u9m;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import X.InterfaceC2202211B0u;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.crash.Npth;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.agilelogger.ALog;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.MobEventParamsKey;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelKt;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.metrics.StayTimeEvent;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.playlet.center.mob.PlayletCenterLogger;
import com.ss.android.ugc.aweme.playlet.center.widget.PlayletCenterAppWidgetGuideHolder;
import com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment;
import com.ss.android.ugc.aweme.playlet.cinema.component.base.PlayletCinemaComponentsRoot;
import com.ss.android.ugc.aweme.playlet.exp.PlayletCinemaFirstAppearOptExperiment;
import com.ss.android.ugc.aweme.playlet.mob.MobTracker;
import com.ss.android.ugc.aweme.playlet.mob.PlayletCenterSourceHolder;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import com.ss.android.ugc.aweme.playlet.optimize.ColdStartManager;
import com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService;
import com.ss.android.ugc.aweme.playlet.service.IPlayletTabService;
import com.ss.android.ugc.aweme.playlet.service.PlayletAppWidgetGuideServiceImpl;
import com.ss.android.ugc.aweme.playlet.service.PlayletTabService;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabContainerFragment;
import com.ss.android.ugc.aweme.playlet.widget.IPlayletAppWidgetGuideService;
import com.ss.android.ugc.aweme.playlet.widget.PlayletAppWidgetGuideSource;
import com.ss.android.ugc.aweme.setting.CommonThemeServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes42.dex */
public final class PlayletCinemaFragment extends C1B2O implements LazyFragmentPagerAdapter.Laziable, C1BUA, InterfaceC202384140t {
    public InterfaceC202449143g A;
    public Observer<BreakPointUpdate> B;
    public View l;
    public String n;
    public String o;
    public String p;
    public long q;
    public boolean r;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11616t;
    public View u;

    /* renamed from: m, reason: collision with root package name */
    public String f11615m = "";
    public final PlayletCenterAppWidgetGuideHolder s = new PlayletCenterAppWidgetGuideHolder();
    public boolean v = true;
    public int w = -1;
    public final C1700320uEt x = new C1700320uEt(true);
    public final C1B20 y = new JsEventSubscriber() { // from class: X.1B20
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            String string;
            String string2;
            XReadableMap map;
            String string3;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            XReadableMap params = jsEvent.getParams();
            String str = "";
            if (params == null || (string = params.getString("enter_from")) == null) {
                string = "";
            }
            XReadableMap params2 = jsEvent.getParams();
            if (params2 == null || (string2 = params2.getString("tab_key")) == null) {
                string2 = "";
            }
            if (TextUtils.equals("playlet_skylight_tab_click", jsEvent.getEventName()) && TextUtils.equals(string, this.a.f11615m) && !TextUtils.equals(string2, this.a.g)) {
                XReadableMap params3 = jsEvent.getParams();
                if (params3 != null && (map = params3.getMap("request_query")) != null && (string3 = map.getString("conditions")) != null) {
                    str = string3;
                }
                C1B1A c1b1aCV = this.a.CV();
                c1b1aCV.getClass();
                c1b1aCV.wM(new C2202201B0t(str));
                this.a.g = string2;
            }
        }
    };
    public final Lazy z = FragmentViewModelLazyKt.createViewModelLazy(this, Reflection.getOrCreateKotlinClass(C1B1A.class), new ALambdaS838S0100000_7((Fragment) this, 1084), new ALambdaS877S0100000_46(this, 961));
    public final Lazy C = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(481));
    public final Lazy D = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 960));

    @Override // X.C1BUA
    public final void XC() {
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/playlet/cinema/PlayletCinemaFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "PlayletCinemaFragment";
    }

    public final PlayletCinemaComponentsRoot BV() {
        return (PlayletCinemaComponentsRoot) this.D.getValue();
    }

    public final C1B1A CV() {
        return (C1B1A) this.z.getValue();
    }

    public final boolean GV() {
        return TextUtils.equals(this.f11615m, "homepage_playlet_cinema");
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventCenter.unregisterJsEventSubscriber("playlet_skylight_tab_click", this.y);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        getLifecycle().removeObserver(BV());
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.q = SystemClock.elapsedRealtime();
    }

    public final boolean FV() {
        if (getParentFragment() != null && (getParentFragment() instanceof PlayletTabContainerFragment) && PlayletCinemaFirstAppearOptExperiment.LIZ().LIZLLL()) {
            return true;
        }
        return false;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.r = true;
        if (!GV()) {
            PlayletCenterAppWidgetGuideHolder playletCenterAppWidgetGuideHolder = this.s;
            Disposable disposable = playletCenterAppWidgetGuideHolder.LIZJ;
            if (disposable != null) {
                disposable.dispose();
            }
            playletCenterAppWidgetGuideHolder.LIZJ = null;
        }
    }

    @Override // X.C1B2O
    public final void AV() {
        if (TextUtils.equals(this.f11615m, "homepage_playlet_cinema") && getUserVisibleHint() && this.c != -1) {
            final long jCurrentTimeMillis = System.currentTimeMillis() - this.c;
            if (jCurrentTimeMillis > 0) {
                if (Intrinsics.areEqual("nearby", this.d)) {
                    this.d = "homepage_fresh";
                }
                Worker.postWorker(new Runnable() { // from class: X.1B2N
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        MobClickHelper.onEvent(this.a.getContext(), "stay_time", this.a.d, jCurrentTimeMillis, 0L);
                        PlayletCinemaFragment playletCinemaFragment = this.a;
                        long j = jCurrentTimeMillis;
                        playletCinemaFragment.getClass();
                        StayTimeEvent stayTimeEvent = new StayTimeEvent();
                        stayTimeEvent.LJJJJZ = String.valueOf(j);
                        stayTimeEvent.LIZJ = playletCinemaFragment.f11615m;
                        IPlayletCinemaService.LIZ.getClass();
                        C1700620uFN.LIZ().LIZIZ();
                        stayTimeEvent.LJJLI = "短剧";
                        stayTimeEvent.LJJLIIIJ = playletCinemaFragment.h;
                        stayTimeEvent.LJJLIIIIJ = playletCinemaFragment.f11615m;
                        stayTimeEvent.LJJLIIIJLLLLLLLZ = C1700620uFN.LIZ().LJIJ(false);
                        stayTimeEvent.LJJLIIJ = C1700620uFN.LIZ().LJIILJJIL();
                        HashMap map = new HashMap();
                        String strLJIILLIIL = C1700620uFN.LIZ().LJIILLIIL();
                        if (strLJIILLIIL.length() > 0) {
                            map.put("first_page_openway", strLJIILLIIL);
                        }
                        stayTimeEvent.LJJLIIIJLJLI = map;
                        if (C20191713sm.LIZJ()) {
                            stayTimeEvent.LJJLIIIJILLIZJL = C20191713sm.LIZ;
                            stayTimeEvent.LJJLIIIJJI = MobEventParamsKey.EnterMethod.getValue();
                            stayTimeEvent.LJJLIIIJJIZ = C20191713sm.LIZJ;
                        }
                        stayTimeEvent.post();
                    }
                });
            }
            this.c = -1L;
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        BV().onDestroy();
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.B;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
        this.B = null;
        super.onDestroy();
        if (!GV()) {
            C1697090u9g.LJJII("playlet_center_page_cinema");
        }
        Npth.removeTag("playlet_cinema_scene");
        EventBusWrapper.unregister(this);
    }

    public final void EV() {
        ViewGroup.LayoutParams layoutParams;
        MutableLiveData<Boolean> mutableLiveData;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View view = getView();
        CoordinatorLayout.Behavior behavior = null;
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a06)) != null) {
            layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams();
        } else {
            layoutParams = null;
        }
        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
        if (layoutParams2 != null) {
            behavior = layoutParams2.getBehavior();
        }
        AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) behavior;
        if (baseBehavior != null) {
            baseBehavior.setDragCallback(new AppBarLayout.Behavior.DragCallback() { // from class: X.1B2b
                @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
                public final boolean canDrag(AppBarLayout appBarLayout) {
                    Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
                    return true;
                }
            });
        }
        EventBusWrapper.post(new C1356290lI0(true, this.f11615m));
        try {
            C1B1A c1b1aCV = CV();
            if (c1b1aCV != null && (mutableLiveData = c1b1aCV.i) != null) {
                mutableLiveData.setValue(Boolean.FALSE);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cin.pla60", "hideSkylight", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        MutableLiveData<Boolean> mutableLiveData;
        super.onResume();
        if (GV() && this.r) {
            Lazy lazy = PlayletCenterLogger.LIZ;
            String str = this.f11615m;
            String str2 = this.n;
            if (str2 == null) {
                str2 = "";
            }
            PlayletCenterLogger.LIZIZ(str, str2);
        }
        if (!GV()) {
            this.s.LIZ(false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playlet_center_page_");
            PlayletAppWidgetGuideSource playletAppWidgetGuideSource = PlayletAppWidgetGuideSource.ENTER_PAGE_WITH_UNLOCK_FEED_ADS;
            sb.append(playletAppWidgetGuideSource.getValue());
            String strRelease = StringBuilderCache.release(sb);
            IPlayletAppWidgetGuideService iPlayletAppWidgetGuideServiceLJ = PlayletAppWidgetGuideServiceImpl.LJ();
            if (iPlayletAppWidgetGuideServiceLJ != null) {
                iPlayletAppWidgetGuideServiceLJ.LIZIZ(playletAppWidgetGuideSource, strRelease, null);
            }
        }
        C1B1A c1b1aCV = CV();
        if (c1b1aCV != null && (mutableLiveData = c1b1aCV.e) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) {
            ColdStartManager.LIZ.LJIIIZ(this.n, this.f11615m, "cinema_page_resume", true);
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        C1B1A c1b1aCV = CV();
        if (c1b1aCV != null) {
            c1b1aCV.j.clear();
        }
        if (TextUtils.equals(this.f11615m, "playlet_center_page_cinema")) {
            long jElapsedRealtime = SystemClock.elapsedRealtime() - this.q;
            String enterFrom = this.f11615m;
            String str = this.n;
            String str2 = "";
            if (str == null) {
                str = "";
            }
            String str3 = this.o;
            if (str3 != null) {
                str2 = str3;
            }
            Map<String, String> map = C1299050jng.LIZ;
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("previous_page", str);
            eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
            eventMapBuilderNewBuilder.appendParam("enter_way", "click");
            eventMapBuilderNewBuilder.appendParam("first_page_openway", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.cinema.mob.PlayletCinemaPageLogger", "com.ss.android.ugc.aweme.playlet.cinema.mob.PlayletCinemaPageLogger", "reportPageStayTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;J)V", ProfileManager.VERSION);
            C08B4.LIZ(jElapsedRealtime, this.p, this.o);
        }
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        this.A = interfaceC202449143g;
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        return BV().LJI(z);
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        this.r = true;
        BV().LIZJ(c1690660tzJ);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final void onAttach(Activity activity) {
        String str;
        Intrinsics.checkNotNullParameter(activity, "activity");
        super.onAttach(activity);
        if (activity instanceof PlayletCinemaActivity) {
            str = "playlet_center_page_cinema";
        } else {
            str = "homepage_playlet_cinema";
        }
        this.f11615m = str;
        getLifecycle().addObserver(BV());
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onPlayletTabInsertEvent(C032J c032j) {
        if (c032j == null) {
            return;
        }
        C1B1A c1b1aCV = CV();
        List<PlayletCinemaCardFeedStruct> insertData = c032j.LIZ;
        boolean z = c032j.LIZIZ;
        c1b1aCV.getClass();
        Intrinsics.checkNotNullParameter(insertData, "insertData");
        c1b1aCV.wM(new C2202161B0p(insertData, z));
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        try {
            CV().j.clear();
            CV().h.setValue(Boolean.FALSE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cin.pla60", "handlePageStop", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (GV()) {
            PlayletCenterSourceHolder.INSTANCE.getClass();
            PlayletCenterSourceHolder.LIZJ();
        }
    }

    @Subscribe
    public final void onCinemaListScrollEvent(C405830Fow event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            View view = this.u;
            if (view != null) {
                view.setVisibility(8);
            }
            this.f11616t = true;
            return;
        }
        View view2 = this.u;
        if (view2 != null) {
            view2.setVisibility(0);
        }
        this.f11616t = false;
    }

    @Subscribe
    public final void onPlayletCinemaFirstAppearEvent(C1233810i6S event) {
        View view;
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ, "homepage_playlet_cinema") && FV() && this.u == null && (view = this.l) != null) {
            initBottomView(view);
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        if (GV() && this.r) {
            Lazy lazy = PlayletCenterLogger.LIZ;
            String str = this.f11615m;
            String str2 = this.n;
            if (str2 == null) {
                str2 = "";
            }
            PlayletCenterLogger.LIZIZ(str, str2);
        }
        BV().LIZLLL(c1690660tzJ);
        if (GV()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("homepage_playlet_tab_");
            PlayletAppWidgetGuideSource playletAppWidgetGuideSource = PlayletAppWidgetGuideSource.ENTER_PAGE_WITH_UNLOCK_FEED_ADS;
            sb.append(playletAppWidgetGuideSource.getValue());
            String strRelease = StringBuilderCache.release(sb);
            IPlayletAppWidgetGuideService iPlayletAppWidgetGuideServiceLJ = PlayletAppWidgetGuideServiceImpl.LJ();
            if (iPlayletAppWidgetGuideServiceLJ != null) {
                iPlayletAppWidgetGuideServiceLJ.LIZIZ(playletAppWidgetGuideSource, strRelease, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String str;
        super.onCreate(bundle);
        if (getActivity() instanceof PlayletCinemaActivity) {
            str = "playlet_center_page_cinema";
        } else {
            str = "homepage_playlet_cinema";
        }
        this.f11615m = str;
        BV().LJ(bundle);
        if (GV()) {
            C1697090u9g.LJIJJ("homepage_playlet_cinema", null);
        } else {
            C1697090u9g.LJIJI(getArguments(), "playlet_center_page_cinema");
        }
        HashMap map = new HashMap();
        map.put("playlet_cinema_scene", this.f11615m);
        Npth.addTags(map);
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(this.f11615m);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1297660jlRLIZIZ.LJ == 0) {
            c1297660jlRLIZIZ.LJ = jCurrentTimeMillis;
        }
        EventBusWrapper.register(this);
    }

    public final void HV(boolean z) {
        RecyclerView recyclerView;
        AppBarLayout appBarLayout;
        ViewGroup.LayoutParams layoutParams;
        MutableLiveData<Boolean> mutableLiveData;
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(this.f11615m);
        if (!c1297660jlRLIZIZ.LJIIZILJ && c1297660jlRLIZIZ.LJIJJ == null) {
            c1297660jlRLIZIZ.LJIJJ = Boolean.TRUE;
        }
        View view = getView();
        CoordinatorLayout.Behavior behavior = null;
        if (view != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.cyz);
        } else {
            recyclerView = null;
        }
        View view2 = getView();
        if (view2 != null) {
            appBarLayout = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.a06);
        } else {
            appBarLayout = null;
        }
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
        if (appBarLayout != null) {
            layoutParams = appBarLayout.getLayoutParams();
        } else {
            layoutParams = null;
        }
        CoordinatorLayout.LayoutParams layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams;
        if (layoutParams2 != null) {
            behavior = layoutParams2.getBehavior();
        }
        AppBarLayout.BaseBehavior baseBehavior = (AppBarLayout.BaseBehavior) behavior;
        if (baseBehavior != null) {
            if (baseBehavior.getTopAndBottomOffset() != 0) {
                baseBehavior.setTopAndBottomOffset(0);
                if (appBarLayout != null) {
                    appBarLayout.setExpanded(true, true);
                }
            }
            baseBehavior.setDragCallback(new AppBarLayout.Behavior.DragCallback() { // from class: X.1B2c
                @Override // com.google.android.material.appbar.AppBarLayout.BaseBehavior.BaseDragCallback
                public final boolean canDrag(AppBarLayout appBarLayout2) {
                    Intrinsics.checkNotNullParameter(appBarLayout2, "appBarLayout");
                    return false;
                }
            });
        }
        EventBusWrapper.post(new C1356290lI0(false, this.f11615m));
        if (z) {
            try {
                C1B1A c1b1aCV = CV();
                if (c1b1aCV != null) {
                    c1b1aCV.wM(new C2202171B0q(false));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cin.pla60", "showSkylight", "java/lang/Exception", ProfileManager.VERSION);
                return;
            }
        }
        C1B1A c1b1aCV2 = CV();
        if (c1b1aCV2 != null && (mutableLiveData = c1b1aCV2.i) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        InterfaceC1697150u9m interfaceC1697150u9mLIZLLL;
        InterfaceC1697150u9m interfaceC1697150u9mLIZLLL2;
        if (this.x.LIZ(getContext(), null)) {
            if (!C1697140u9l.LIZJ(this.f11615m) && ((interfaceC1697150u9mLIZLLL2 = C1697140u9l.LIZLLL()) == null || !Intrinsics.areEqual(interfaceC1697150u9mLIZLLL2.key(), this.d))) {
                if (GV()) {
                    C1697090u9g.LJIJJ("homepage_playlet_cinema", null);
                } else {
                    C1697090u9g.LJIJI(getArguments(), "playlet_center_page_cinema");
                }
            }
        } else {
            MobTracker mobTracker = MobTracker.INSTANCE;
            String str = this.f11615m;
            mobTracker.getClass();
            if (!MobTracker.LJ(str) && ((interfaceC1697150u9mLIZLLL = C1697140u9l.LIZLLL()) == null || !Intrinsics.areEqual(interfaceC1697150u9mLIZLLL.key(), this.d))) {
                if (GV()) {
                    C1697090u9g.LJIJJ("homepage_playlet_cinema", null);
                } else {
                    C1697090u9g.LJIJI(getArguments(), "playlet_center_page_cinema");
                }
            }
        }
        super.handlePageResume(z);
        try {
            CV().h.setValue(Boolean.TRUE);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cin.pla60", "handlePageResume", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (GV()) {
            PlayletCenterSourceHolder playletCenterSourceHolder = PlayletCenterSourceHolder.INSTANCE;
            int i = this.w;
            playletCenterSourceHolder.getClass();
            PlayletCenterSourceHolder.LIZ(i, "homepage_playlet_cinema");
            playletCenterSourceHolder.updateSubEnterMethod("feed");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void initBottomView(android.view.View r8) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment.initBottomView(android.view.View):void");
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        int iRoundToInt;
        C1B1A c1b1aCV;
        MutableLiveData<Boolean> mutableLiveData;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        EventCenter.registerJsEventSubscriber("playlet_skylight_tab_click", this.y);
        this.l = view;
        if (Intrinsics.areEqual(this.f11615m, "homepage_playlet_cinema")) {
            int statusBarHeight = UIUtils.getStatusBarHeight(view.getContext());
            try {
                objCreateFailure = Integer.valueOf(AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pla2.cin.uti.pla130", "gpxsi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = 0;
            }
            iRoundToInt = statusBarHeight + ((Number) objCreateFailure).intValue();
        } else {
            iRoundToInt = 0;
        }
        if (IPadCommonServiceDelegate.INSTANCE.LJII()) {
            iRoundToInt += MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        view.setPadding(0, iRoundToInt, 0, 0);
        if (Intrinsics.areEqual(this.f11615m, "playlet_center_page_cinema")) {
            view.setBackgroundColor(0);
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73);
        doubleBallSwipeRefreshLayout.setOnSwipeChangeListener(this.A);
        doubleBallSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.1B1y
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                C1B1A c1b1aCV2 = this.a.CV();
                c1b1aCV2.getClass();
                c1b1aCV2.wM(new C1B17());
            }
        });
        C1B1A c1b1aCV2 = CV();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C374230Ef4.LIZ(c1b1aCV2, viewLifecycleOwner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment$initRefreshView$1$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return Boolean.valueOf(((C1B19) obj).LIZ);
            }
        }, new PlayletCinemaFragment$initRefreshView$1$3(this, doubleBallSwipeRefreshLayout, null));
        if (!FV()) {
            initBottomView(view);
        }
        IPlayletTabService iPlayletTabServiceLJJIJIIJI = PlayletTabService.LJJIJIIJI();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.content_layout);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        iPlayletTabServiceLJJIJIIJI.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        BV().LJFF(view, bundle);
        C1B1A c1b1aCV3 = CV();
        c1b1aCV3.getClass();
        c1b1aCV3.wM(new InterfaceC2202211B0u() { // from class: X.1B0v
        });
        if (!GV() && (c1b1aCV = CV()) != null && (mutableLiveData = c1b1aCV.h) != null) {
            mutableLiveData.setValue(Boolean.TRUE);
        }
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(this.f11615m);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1297660jlRLIZIZ.LJI == 0) {
            c1297660jlRLIZIZ.LJI = jCurrentTimeMillis;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Boolean] */
    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ(this.f11615m);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c1297660jlRLIZIZ.LJFF == 0) {
            c1297660jlRLIZIZ.LJFF = jCurrentTimeMillis;
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) this);
        breakPointConfig.setOrientation(3);
        OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment.onCreateView.1
            @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
            public final void onChange(BreakPointUpdate windowSizeWithPageSize) {
                Intrinsics.checkNotNullParameter(windowSizeWithPageSize, "windowSizeWithPageSize");
                BuildersKt__Builders_commonKt.launch$default(QViewModelKt.getViewModelScope(PlayletCinemaFragment.this.CV()), null, null, new PlayletCinemaFragment$onCreateView$1$onChange$1(PlayletCinemaFragment.this, windowSizeWithPageSize, null), 3, null);
            }
        };
        duxWindowAdaptManager.getClass();
        this.B = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d282a, viewGroup, false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pla2.cin.pla60", "ocv", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message == null) {
                    message = "The theme has been tampered with.";
                }
                ALog.e("PlayletCinemaFragment", message);
                Context context = getContext();
                if (context != null) {
                    context.setTheme(CommonThemeServiceImpl.createICommonThemeServicebyMonsterPlugin(false).getMainActivityThemeResId());
                }
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d282a, viewGroup, false);
            }
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d282a, viewGroup, false);
    }
}
