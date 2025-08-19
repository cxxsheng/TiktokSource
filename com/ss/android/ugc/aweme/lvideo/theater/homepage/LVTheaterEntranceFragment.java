package com.ss.android.ugc.aweme.lvideo.theater.homepage;

import X.C03VU;
import X.C09HE;
import X.C09HI;
import X.C09HY;
import X.C0B0V;
import X.C0B0W;
import X.C0O2Z;
import X.C1690660tzJ;
import X.C1690690tzM;
import X.C1697090u9g;
import X.C1B2O;
import X.C1G05;
import X.C1G07;
import X.C1G09;
import X.C2384909Ga;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterRecommendLayoutStyleExperiment;
import com.ss.android.ugc.aweme.lvideo.ab.TheaterTabAutoPlayBugFixExperiment;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp.LvTheaterDynamicABExp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.module.LVTheaterPageRootModule;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS83S2100000_50;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes47.dex */
public class LVTheaterEntranceFragment extends C1B2O implements C0O2Z {
    public Map<Integer, View> l = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11140m = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 370));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 368));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 367));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 366));
    public final QUIManager q = new QUIManager();
    public final C0B0V r;
    public final C0B0W s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f11141t;

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/lvideo/theater/homepage/LVTheaterEntranceFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LVTheaterEntranceFragment";
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        return false;
    }

    @Override // androidx.fragment.app.Fragment, androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        return this.s.c;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() throws JSONException {
        super.onDestroyView();
        this.q.unbind(LVTheaterPageRootModule.class);
        ((LinkedHashMap) this.l).clear();
    }

    public LVTheaterEntranceFragment() {
        C0B0V c0b0v = new C0B0V(super.getLifecycle(), toString());
        this.r = c0b0v;
        this.s = new C0B0W(c0b0v.b);
        this.f11141t = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 369));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onHiddenChanged(boolean z) {
        this.r.LIZ(!z);
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        BtmSDK.INSTANCE.onPageHide((Fragment) this, (Boolean) null);
        this.r.LIZ(false);
    }

    @Override // X.C0O2Z
    public final void T7(int i) {
        C1690660tzJ c1690660tzJ = new C1690660tzJ(4, 2, 0);
        boolean zPush = SceneContextTracker.push(this, "handleResumeP", "fragment");
        handleResumeP(c1690660tzJ);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.C0O2Z
    public final void W0(int i) {
        C1690660tzJ c1690660tzJ = new C1690660tzJ(4, 2, 0);
        boolean zPush = SceneContextTracker.push(this, "handlePauseP", "fragment");
        handlePauseP(c1690660tzJ);
        SceneContextTracker.pop(zPush);
    }

    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
        this.r.LIZ(true);
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        BtmSDK.INSTANCE.onPageHide((Fragment) this, (Boolean) null);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.l == null) {
            this.l = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.l).get(Integer.valueOf(R.id.sy__res_0x7f0a7cee));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sy__res_0x7f0a7cee)) != null) {
                this.l.put(Integer.valueOf(R.id.sy__res_0x7f0a7cee), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
        this.r.LIZ(true);
        C2384909Ga c2384909Ga = (C2384909Ga) TheaterTabAutoPlayBugFixExperiment.LIZIZ.getValue();
        if (c2384909Ga != null && c2384909Ga.LIZ) {
            TheaterRecommendLayoutStyleExperiment.LIZ.getClass();
            if (!TheaterRecommendLayoutStyleExperiment.LIZIZ()) {
                ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).resumePlay();
            }
        }
    }

    @Override // X.C0O2Z
    public final boolean yO(int i) {
        String strFH0;
        FragmentActivity activity = getActivity();
        if (activity == null || activity.getApplication() == null || _$_findCachedViewById(R.id.sy__res_0x7f0a7cee) == null) {
            return false;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        String str = null;
        if (bottomTabAbility != null) {
            strFH0 = bottomTabAbility.fH0();
        } else {
            strFH0 = null;
        }
        if (i != 1) {
            if (i == 2) {
                str = "click_tab";
            }
        } else {
            str = "click_button_icon";
        }
        PageState value = ((C09HY) this.n.getValue()).h.getValue();
        PageState pageState = PageState.Refresh;
        if (value != pageState && ((C09HY) this.o.getValue()).h.getValue() != pageState && NetworkUtils.isNetworkAvailable(getContext())) {
            if (!((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.sy__res_0x7f0a7cee)).i.isFinished()) {
                return false;
            }
            ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.sy__res_0x7f0a7cee)).setRefreshing(true);
            if (LvTheaterDynamicABExp.LIZ()) {
                ((C09HY) this.o.getValue()).cl1(new ALambdaS83S2100000_50(str, strFH0, this, 2), new ALambdaS881S0100000_50(this, 229), false);
                return true;
            }
            ((C09HY) this.n.getValue()).cl1(new ALambdaS83S2100000_50(str, strFH0, this, 3), new ALambdaS881S0100000_50(this, 230), false);
            return true;
        }
        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility2 != null) {
            bottomTabAbility2.p40(strFH0, false);
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Lifecycle lifecycle;
        super.onCreate(bundle);
        C0B0W c0b0w = this.s;
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null) {
            lifecycle = parentFragment.getLifecycle();
        } else {
            lifecycle = null;
        }
        Lifecycle lifecycle2 = c0b0w.b;
        if (lifecycle != lifecycle2) {
            if (lifecycle2 != null) {
                lifecycle2.removeObserver(c0b0w);
            }
            if (lifecycle != null) {
                lifecycle.addObserver(c0b0w);
            }
            c0b0w.b = lifecycle;
        }
        getLifecycle().addObserver((LifecycleObserver) this.f11141t.getValue());
        C1G09 c1g09 = new C1G09();
        c1g09.LIZ(getArguments());
        getLifecycle().addObserver(c1g09);
        C09HI c09hi = (C09HI) this.f11140m.getValue();
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null) {
            c09hi.g = "lvideo_page";
            String string = arguments.getString("from_page");
            if (string == null && (string = arguments.getString("entrance", "")) == null) {
                string = "";
            }
            c09hi.h = string;
            c09hi.Zk1(arguments);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str2 = ((C09HI) this.f11140m.getValue()).g;
            if (str2 == null) {
                str2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("previous_page", c09hi.h);
            for (Map.Entry<String, String> entry : new C09HE(c09hi).LIZ().entrySet()) {
                eventMapBuilderNewBuilder.appendParamIfNotNull(entry.getKey(), entry.getValue());
            }
            String str3 = ((C09HI) this.f11140m.getValue()).g;
            if (str3 == null) {
                str3 = "";
            }
            Map<String, String> mapLJII = C1697090u9g.LJII(str3, "enter_lvideo_page", null, null, null, Boolean.FALSE);
            if (mapLJII != null) {
                for (Map.Entry<String, String> entry2 : mapLJII.entrySet()) {
                    eventMapBuilderNewBuilder.appendParam(entry2.getKey(), entry2.getValue());
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_lvideo_page", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.lvideo.theater.homepage.LVTheaterEntranceFragment", "com.ss.android.ugc.aweme.lvideo.theater.homepage.LVTheaterEntranceFragment", "initPage", "()V", "0");
        }
        Pair[] pairArr = new Pair[2];
        String str4 = c09hi.g;
        if (str4 == null) {
            str4 = "";
        }
        pairArr[0] = TuplesKt.to("enter_from", str4);
        String str5 = c09hi.h;
        if (str5 != null) {
            str = str5;
        }
        pairArr[1] = TuplesKt.to("previous_page", str);
        new C03VU(this, MapsKt__MapsKt.hashMapOf(pairArr));
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.q.bind(LVTheaterPageRootModule.class, new C1G05());
        EventBusWrapper.post(new C1G07("page_ui_end"));
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        QUIManager qUIManager = this.q;
        LVTheaterPageRootModule lVTheaterPageRootModule = new LVTheaterPageRootModule();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        qUIManager.init(lVTheaterPageRootModule, contextRequireContext, this);
        return this.q.rootView();
    }
}
