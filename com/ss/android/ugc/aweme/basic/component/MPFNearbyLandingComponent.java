package com.ss.android.ugc.aweme.basic.component;

import X.AbstractC21647719h2;
import X.C039G;
import X.C0O4K;
import X.C1006140cBF;
import X.C1BQP;
import X.C1BSL;
import X.C1BSN;
import X.C2401111IsM;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1339640kr9;
import android.os.Bundle;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.basic.interceptor.NearbyEnterWithUndertakeInterceptor;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.main.landing.boot.BootLandingServiceImpl;
import com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MPFNearbyLandingComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection a;

    static {
        ArrayList arrayList = new ArrayList(2);
        a = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BEFORE_SUPER_ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.BEFORE_SUPER_ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return a;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFNearbyLandingComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        InterfaceC1339640kr9 interfaceC1339640kr9;
        LifecycleOwner viewLifecycleOwner;
        super.run(i, state, bundle, c039g, z);
        Boolean boolValueOf = null;
        if (i == 101) {
            C1006140cBF.LJIL(null, NearbyPageType.TAB_NEARBY);
            C1006140cBF.LJIL(null, NearbyPageType.TAB_GROUP_BUY);
            C1006140cBF.LJIL(null, NearbyPageType.PAGE_GROUP_BUY);
            return;
        }
        if (i == 102) {
            IHomePageRouteService iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ();
            if (iHomePageRouteServiceLJIIIIZZ != null) {
                Fragment fragment = getFragment();
                if (fragment != null) {
                    viewLifecycleOwner = fragment.getViewLifecycleOwner();
                } else {
                    viewLifecycleOwner = null;
                }
                iHomePageRouteServiceLJIIIIZZ.LJFF(viewLifecycleOwner, new IRouteListener() { // from class: X.0cNI
                    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                    public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(type, "type");
                    }

                    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                    public final void onSuccess(String tabId, IRouteListener.SuccessType type) {
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(type, "type");
                    }

                    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                    public final void Lx(Bundle params, String tabId, String scene) {
                        NearbyPageType nearbyPageType;
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(scene, "scene");
                        Intrinsics.checkNotNullParameter(params, "params");
                        C1013620cNJ.LIZ(tabId, scene, params);
                        if (!Intrinsics.areEqual(tabId, "homepage_nearby") && !Intrinsics.areEqual(tabId, "homepage_groupon")) {
                            return;
                        }
                        if (Intrinsics.areEqual(tabId, "homepage_nearby")) {
                            nearbyPageType = NearbyPageType.TAB_NEARBY;
                        } else {
                            nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
                        }
                        if (NearbyEnterWithUndertakeInterceptor.b) {
                            return;
                        }
                        C998550bz0.LIZIZ(params, nearbyPageType);
                    }
                });
            }
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity activity = getActivity();
            c565630M0g.getClass();
            ActivityResultCaller activityResultCallerDl1 = C565630M0g.LIZ(activity).dl1("page_feed");
            if ((activityResultCallerDl1 instanceof InterfaceC1339640kr9) && (interfaceC1339640kr9 = (InterfaceC1339640kr9) activityResultCallerDl1) != null) {
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                FragmentActivity activity2 = getActivity();
                c788130Up6.getClass();
                C1BSN c1bsn = (C1BSN) C788130Up6.LJFF(C1BSN.class, activity2);
                if (c1bsn != null) {
                    boolValueOf = Boolean.valueOf(c1bsn.wE0());
                }
                IBootLandingService iBootLandingServiceLJIIIZ = BootLandingServiceImpl.LJIIIZ();
                if (Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && iBootLandingServiceLJIIIZ.LJI() && !interfaceC1339640kr9.isLandingRecommendByPush() && !SplashAdServices.getSplashAdService().LJJIIZI(getActivity().getIntent())) {
                    C2401111IsM.LIZIZ.LLII();
                    C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                    if (iMPFPageAbility != null) {
                        TabRouteConfig tabRouteConfig = new TabRouteConfig("nearby_landing", "landing", "MPFNearbyLandingComponent_onViewCreated", 0);
                        String strLIZJ = C1BQP.LIZJ(getActivity().getIntent());
                        Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
                        tabRouteConfig.e = strLIZJ;
                        Bundle extras = getActivity().getIntent().getExtras();
                        if (extras == null) {
                            extras = new Bundle();
                        }
                        tabRouteConfig.f = extras;
                        iMPFPageAbility.F01(tabRouteConfig, "", false);
                    }
                }
            }
        }
    }
}
