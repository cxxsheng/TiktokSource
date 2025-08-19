package com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment;

import X.AbstractC21633419ej;
import X.C039G;
import X.C03F3;
import X.C0O4K;
import X.C14E0;
import X.C14E1;
import X.C14E2;
import X.C14E4;
import X.C14E5;
import X.C14E6;
import X.C14E7;
import X.C14E9;
import X.C19787112Ne;
import X.C1BN0;
import X.C1BTA;
import X.C595140NFt;
import X.C788130Up6;
import X.C827610WRw;
import X.InterfaceC1234520i7b;
import X.InterfaceC20272714Dy;
import Y.AObjectS177S0100000_40;
import Y.AObserverS270S0100000_40;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.IHomepageService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeTabAbilityCommon;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeExecutor;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.tablandguide.exp.FeedTabGuideDisableOldExperiment;
import com.ss.android.ugc.aweme.feed.settings.TabLandGuideSettings;
import com.ss.android.ugc.aweme.homepage.feedtabguide.exp.FeedTabGuideConfigExperiment;
import com.ss.android.ugc.aweme.homepage.tablandback.TabLandBackCloseReason;
import com.ss.android.ugc.aweme.homepage.tablandback.TryShowFailReason;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.exp.FeedTabLandBackFixPausedExperiment;
import com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MPFTabLandBackComponent;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes36.dex */
public final class MPFTabLandBackComponent extends BaseComponent<ViewModel> implements C14E2 {
    public static final /* synthetic */ Collection n;
    public final C827610WRw a = new C827610WRw();
    public final TransmitHandler b;
    public C14E0 c;
    public InterfaceC20272714Dy d;
    public Map<String, ? extends Object> e;
    public final Map<String, C14E7> f;
    public boolean g;
    public long h;
    public final Lazy i;
    public final C14E9 j;
    public final C14E6 k;
    public FragmentManager l;

    /* renamed from: m, reason: collision with root package name */
    public C14E5 f10396m;

    static {
        ArrayList arrayList = new ArrayList(3);
        n = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(102, 0, State.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY_VIEW, false, "onDestroyView"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return n;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFTabLandBackComponent";
    }

    public final View LLII() {
        String str;
        C14E7 c14e7;
        C14E0 c14e0 = this.c;
        if (c14e0 == null || (str = c14e0.LIZIZ) == null || (c14e7 = (C14E7) ((LinkedHashMap) this.f).get(str)) == null) {
            return null;
        }
        return c14e7.LIZJ;
    }

    @Override // X.C14E2
    public final boolean et0() {
        String str;
        C14E0 c14e0 = this.c;
        if (c14e0 != null) {
            str = c14e0.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual("homepage_hangout", str) && LLII() != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.14E9] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.14E6] */
    public MPFTabLandBackComponent() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MPFTabLandBackComponent_<init>_handler");
        this.b = transmitHandler;
        this.f = new LinkedHashMap();
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 288));
        this.j = new ActivityStack.OnAppBackGroundListener() { // from class: X.14E9
            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppForeground() {
            }

            @Override // com.ss.android.ugc.aweme.utils.ActivityStack.OnAppBackGroundListener
            public final void onAppBackground() {
                View viewLLII = this.a.LLII();
                if (viewLLII != null) {
                    this.a.LLI(viewLLII, TabLandBackCloseReason.BACKGROUND);
                }
            }
        };
        this.k = new InterfaceC1234520i7b() { // from class: X.14E6
            @Override // X.InterfaceC1234520i7b
            public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                MPFTabLandBackComponent mPFTabLandBackComponent;
                C14E0 c14e0;
                InterfaceC20272714Dy interfaceC20272714Dy;
                C14E7 c14e7;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                if (otherTabChangeInfo.LJ || (c14e0 = (mPFTabLandBackComponent = this.a).c) == null || (interfaceC20272714Dy = mPFTabLandBackComponent.d) == null) {
                    return;
                }
                if (Intrinsics.areEqual(c14e0.LIZIZ, tabId) && ((c14e7 = (C14E7) ((LinkedHashMap) this.a.f).get(tabId)) == null || c14e7.LIZ == null)) {
                    Fragment fragmentTe1 = this.a.te1(tabId);
                    if (fragmentTe1 != null) {
                        this.a.f.put(tabId, new C14E7(null, null, fragmentTe1));
                        this.a.LLIIIL(c14e0, interfaceC20272714Dy, fragmentTe1);
                        return;
                    } else {
                        interfaceC20272714Dy.LIZIZ(TryShowFailReason.FRAGMENT_IS_NULL.getDesc());
                        return;
                    }
                }
                View viewLLII = this.a.LLII();
                if (viewLLII != null) {
                    MPFTabLandBackComponent mPFTabLandBackComponent2 = this.a;
                    if (!Intrinsics.areEqual(c14e0.LIZIZ, tabId) && !mPFTabLandBackComponent2.g) {
                        mPFTabLandBackComponent2.LLI(viewLLII, TabLandBackCloseReason.CHANGE_TAB);
                    }
                }
            }
        };
    }

    public final void LLFZ() {
        FragmentManager fragmentManager;
        String str;
        QmiHandler.removeCallbacksAndMessages2(this.b, null);
        C14E0 c14e0 = this.c;
        if (c14e0 != null && (str = c14e0.LIZIZ) != null) {
            this.f.put(str, null);
        }
        this.c = null;
        this.d = null;
        this.e = null;
        C14E5 c14e5 = this.f10396m;
        if (c14e5 != null && (fragmentManager = this.l) != null) {
            fragmentManager.unregisterFragmentLifecycleCallbacks(c14e5);
        }
        this.f10396m = null;
        this.l = null;
    }

    @Override // X.C14E2
    public final boolean wx() {
        String str;
        View viewLLII;
        C14E0 c14e0 = this.c;
        if (c14e0 != null) {
            str = c14e0.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual("homepage_hangout", str) && (viewLLII = LLII()) != null) {
            LLI(viewLLII, TabLandBackCloseReason.INVISIBLE);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryCloseBackComponent, triggered by ");
            sb.append("homepage_hangout");
            sb.append(", close success");
            ALog.i("MPFTabLandBackComponent", StringBuilderCache.release(sb));
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("tryCloseBackComponent, triggered by ");
        sb2.append("homepage_hangout");
        sb2.append(", close fail");
        ALog.i("MPFTabLandBackComponent", StringBuilderCache.release(sb2));
        return false;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity activity = getActivity();
        c788130Up6.getClass();
        C788130Up6.LIZ(C14E2.class, this, activity);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onNearbyEnterTabEvent(C19787112Ne event) {
        Integer numLIZIZ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (FeedTabGuideDisableOldExperiment.LIZ() && (numLIZIZ = FeedTabGuideConfigExperiment.LIZ().LIZIZ()) != null && numLIZIZ.intValue() == 1) {
            new C14E1(FeedTabGuideConfigExperiment.LIZ().LIZ()).LJ(event.LIZIZ, event.LIZ, null);
        } else {
            TabLandGuideSettings.LIZ.getClass();
            new C14E1(TabLandGuideSettings.LIZIZ().LIZ()).LJ(event.LIZIZ, event.LIZ, null);
        }
    }

    public final Fragment te1(String str) {
        IHomeBottomTabAbility bottomTabAbility;
        String strLJIJJLI = C1BTA.LIZIZ.LJIJJLI(str);
        if (Intrinsics.areEqual(strLJIJJLI, "homepage_home")) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            IHomeTabAbilityCommon iHomeTabAbilityCommon = (IHomeTabAbilityCommon) C788130Up6.LJFF(ITopTabAbility.class, activity);
            if (iHomeTabAbilityCommon == null) {
                return null;
            }
            int tabPosition = iHomeTabAbilityCommon.getTabPosition(str);
            IMFPageAbility iMFPageAbility = (IMFPageAbility) C788130Up6.LJFF(IMFPageAbility.class, getActivity());
            if (iMFPageAbility == null) {
                return null;
            }
            return iMFPageAbility.cq0(tabPosition);
        }
        if (!Intrinsics.areEqual(strLJIJJLI, "homepage_bottom") || (bottomTabAbility = EzHomePage.getBottomTabAbility()) == null) {
            return null;
        }
        return bottomTabAbility.te1(str);
    }

    public final void LLI(View backView, TabLandBackCloseReason tabLandBackCloseReason) {
        String str;
        if (tabLandBackCloseReason == TabLandBackCloseReason.CLICK) {
            this.g = false;
        }
        this.a.getClass();
        Intrinsics.checkNotNullParameter(backView, "backView");
        if (backView.getVisibility() == 0) {
            backView.setVisibility(8);
        }
        InterfaceC20272714Dy interfaceC20272714Dy = this.d;
        if (interfaceC20272714Dy != null) {
            interfaceC20272714Dy.onClose(tabLandBackCloseReason.getDesc());
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
        this.h = 0L;
        C14E0 c14e0 = this.c;
        String str2 = null;
        if (c14e0 != null) {
            str = c14e0.LIZLLL;
            str2 = c14e0.LIZIZ;
        } else {
            str = null;
        }
        Integer numValueOf = Integer.valueOf((int) jCurrentTimeMillis);
        String desc = tabLandBackCloseReason.getDesc();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("target_page", str);
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("show_duration", numValueOf);
        eventMapBuilderNewBuilder.appendParam("disappear_reason", desc);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("return_tap_disappear", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.land.back.TabLandBackMobHelper", "com.ss.android.ugc.aweme.homepage.tab.land.back.TabLandBackMobHelper", "mobClose", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
        LLFZ();
    }

    @Override // X.C14E2
    public final void R21(C14E0 info, InterfaceC20272714Dy callback) {
        Fragment fragmentTe1;
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (Intrinsics.areEqual(info.LIZIZ, "homepage_mall") && C595140NFt.LIZIZ.LIZ(info.LIZJ)) {
            callback.LIZIZ(TryShowFailReason.AVOID.getDesc());
            return;
        }
        this.c = info;
        this.d = callback;
        this.e = null;
        if (((Boolean) FeedTabLandBackFixPausedExperiment.LIZ.getValue()).booleanValue()) {
            return;
        }
        C14E7 c14e7 = (C14E7) ((LinkedHashMap) this.f).get(info.LIZIZ);
        if ((c14e7 != null && (fragmentTe1 = c14e7.LIZ) != null) || (fragmentTe1 = te1(info.LIZIZ)) != null) {
            this.f.put(info.LIZIZ, new C14E7(null, null, fragmentTe1));
            LLIIIL(info, callback, fragmentTe1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.14E5, androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks] */
    public final void LLIIIL(final C14E0 c14e0, final InterfaceC20272714Dy interfaceC20272714Dy, final Fragment fragment) {
        FragmentManager fragmentManager;
        ViewGroup viewGroup;
        C827610WRw c827610WRw = this.a;
        FragmentActivity activity = getActivity();
        C14E4 c14e4 = c14e0.LJ;
        c827610WRw.getClass();
        Intrinsics.checkNotNullParameter(activity, "activity");
        T t2 = 0;
        t2 = 0;
        final View viewInflate = LayoutInflater.from(activity).inflate(R.layout.__res_0x7f0d15c1, (ViewGroup) null);
        AppCompatImageView appCompatImageView = (AppCompatImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bj9);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bj__res_0x7f0a0e7a);
        if (c14e4 != null) {
            Integer num = c14e4.LIZIZ;
            if (num != null) {
                appCompatImageView.setImageResource(num.intValue());
            }
            String str = c14e4.LIZ;
            if (str != null) {
                textView.setText(str);
            }
        }
        Intrinsics.checkNotNull(viewInflate);
        C14E7 c14e7 = (C14E7) ((LinkedHashMap) this.f).get(c14e0.LIZIZ);
        if (c14e7 != null) {
            c14e7.LIZJ = viewInflate;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        View view = fragment.getView();
        if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
            C14E7 c14e72 = (C14E7) ((LinkedHashMap) this.f).get(c14e0.LIZIZ);
            if (c14e72 != null) {
                c14e72.LIZIZ = viewGroup;
            }
            LLIIII(viewInflate, viewGroup, fragment);
            t2 = viewGroup;
        }
        objectRef.element = t2;
        C14E5 c14e5 = this.f10396m;
        if (c14e5 != null && (fragmentManager = this.l) != null) {
            fragmentManager.unregisterFragmentLifecycleCallbacks(c14e5);
        }
        this.l = fragment.getFragmentManager();
        ?? r3 = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.14E5
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentStopped(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentStopped(fm, f);
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentPaused(FragmentManager fm, Fragment f) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentPaused(fm, f);
                if (Intrinsics.areEqual(f, fragment)) {
                    View viewLLII = this.LLII();
                    if (viewLLII != null) {
                        this.LLI(viewLLII, TabLandBackCloseReason.INVISIBLE);
                    }
                    this.LLFZ();
                    fm.unregisterFragmentLifecycleCallbacks(this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                super.onFragmentViewCreated(fm, f, v, bundle);
                Ref.ObjectRef<ViewGroup> objectRef2 = objectRef;
                if (objectRef2.element == null) {
                    boolean z = v instanceof ViewGroup;
                    T t3 = v;
                    if (!z) {
                        t3 = 0;
                    }
                    objectRef2.element = t3;
                    if (Intrinsics.areEqual(f, fragment) && objectRef.element != null) {
                        C14E7 c14e73 = (C14E7) ((LinkedHashMap) this.f).get(c14e0.LIZIZ);
                        if (c14e73 != null) {
                            c14e73.LIZIZ = objectRef.element;
                        }
                        MPFTabLandBackComponent mPFTabLandBackComponent = this;
                        ViewGroup viewGroup2 = objectRef.element;
                        Intrinsics.checkNotNull(viewGroup2);
                        mPFTabLandBackComponent.LLIIII(viewInflate, viewGroup2, f);
                        return;
                    }
                    this.f.put(c14e0.LIZIZ, null);
                    fm.unregisterFragmentLifecycleCallbacks(this);
                    interfaceC20272714Dy.LIZIZ(TryShowFailReason.CONTAINER_VIEW_ILLEGAL.getDesc());
                }
            }
        };
        this.f10396m = r3;
        FragmentManager fragmentManager2 = this.l;
        if (fragmentManager2 != 0) {
            fragmentManager2.registerFragmentLifecycleCallbacks(r3, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0130 A[PHI: r1
      0x0130: PHI (r1v11 java.lang.Integer) = (r1v10 java.lang.Integer), (r1v13 java.lang.Integer), (r1v13 java.lang.Integer) binds: [B:49:0x0120, B:51:0x0124, B:55:0x012e] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLIIII(final android.view.View r13, android.view.ViewGroup r14, androidx.fragment.app.Fragment r15) {
        /*
            Method dump skipped, instructions count: 497
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tetris.basebusiness.mainfragment.MPFTabLandBackComponent.LLIIII(android.view.View, android.view.ViewGroup, androidx.fragment.app.Fragment):void");
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        LiveData<Boolean> liveDataVideoRecordFragmentState;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
            ActivityStack.addAppBackGroundListener(this.j);
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(this.k);
            }
            ((AbstractC21633419ej) this.i.getValue()).ul1(getActivity(), new AObserverS270S0100000_40(this, 11));
            CleanModeExecutor.INSTANCE.observeNonHolderClean(getActivity(), new AObjectS177S0100000_40(this, 59));
            IHomepageService iHomepageServiceLJII = HomepageCommonService.LJII();
            if (iHomepageServiceLJII != null && (liveDataVideoRecordFragmentState = iHomepageServiceLJII.videoRecordFragmentState()) != null) {
                liveDataVideoRecordFragmentState.observe(getActivity(), new C03F3(new ALambdaS924S0100000_40(this, 148)));
                return;
            }
            return;
        }
        if (i != 102 && i == 103) {
            LLFZ();
            EventBusWrapper.unregister(this);
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(C14E2.class, this);
            ActivityStack.removeAppBackGroundListener(this.j);
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.bH0(this.k);
            }
        }
    }
}
