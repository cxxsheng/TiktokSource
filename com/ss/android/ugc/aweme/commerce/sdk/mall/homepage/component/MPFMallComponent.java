package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.component;

import X.C039G;
import X.C0NE6;
import X.C0NET;
import X.C0NGJ;
import X.C0O38;
import X.C0O4F;
import X.C0O4K;
import X.C1690660tzJ;
import X.C1BQP;
import X.C1BSL;
import X.C2306601FAh;
import X.C582920Mmt;
import X.C585360Mqp;
import X.C788130Up6;
import X.C8210032n;
import X.InterfaceC2210001BUt;
import X.InterfaceC583500Mnp;
import Y.ASListenerS7S0100000_14;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallBaseComponentGroup;
import com.ss.android.ugc.aweme.commerce.sdk.mall.abs.MallPageState;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.component.GuideComponent;
import com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.view.ECMallMultiTabFragment;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MPFMallComponent extends BaseComponent<ViewModel> implements C0O38 {
    public static final /* synthetic */ Collection c;
    public int a;
    public C0O4F b;

    static {
        ArrayList arrayList = new ArrayList(5);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(103, 0, State.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(104, 0, State.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(105, 0, State.BOTTOM_TAB_CLICK, false, "onBottomTabClick"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFMallComponent";
    }

    public MPFMallComponent() {
        new ASListenerS7S0100000_14(this, 31);
    }

    @Override // X.C0O38
    public final void Om(Intent intent) {
        C0O4F c0o4f = this.b;
        if (c0o4f != null) {
            c0o4f.LIZIZ(MallPageState.JUMP_TO_MALL, null, new C0NET(intent, null, null, 6));
        }
    }

    /* JADX WARN: Type inference failed for: r0v38, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v40, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        String string;
        String strCurrentShowTab;
        TabRouteConfig tabRouteConfigLIZ;
        final Fragment currentFragment;
        ECMallMultiTabFragment eCMallMultiTabFragment;
        String string2;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(C0O38.class, this, activity);
            final Fragment fragment = getFragment();
            if (fragment != null) {
                C0O4F c0o4f = new C0O4F(CollectionsKt__CollectionsKt.mutableListOf(new MallBaseComponentGroup<ViewModel, C582920Mmt>(fragment) { // from class: X.0N9F
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(fragment);
                        Intrinsics.checkNotNullParameter(fragment, "fragment");
                        LIZ(new GuideComponent());
                    }
                }));
                this.b = c0o4f;
                c0o4f.LIZ(fragment, "MPFMallComponent");
                return;
            }
            return;
        }
        if (i == 102) {
            C0O4F c0o4f2 = this.b;
            if (c0o4f2 != null) {
                c0o4f2.LIZIZ(MallPageState.ON_VIEW_CREATED, null, null);
            }
            C2306601FAh c2306601FAh = MallTabAbility.LIZIZ;
            c2306601FAh.getClass();
            C8210032n.LIZIZ.LIZIZ(c2306601FAh, "homepage_mall");
            return;
        }
        if (i == 103) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            return;
        }
        if (i == 104) {
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = Unit.INSTANCE;
            }
            callScope2.getCallResult();
            C0O4F c0o4f3 = this.b;
            if (c0o4f3 != null) {
                c0o4f3.LIZIZ(MallPageState.ON_DESTROY, null, null);
            }
            C0O4F c0o4f4 = this.b;
            if (c0o4f4 != null) {
                c0o4f4.LJ();
            }
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(C0O38.class, this);
            return;
        }
        if (i == 105) {
            final String str = "";
            if (bundle == null || (string = bundle.getString("bottomTabName")) == null) {
                string = "";
            }
            if (Intrinsics.areEqual("MALL", string)) {
                ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
                if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
                    iCommerceServiceCreateICommerceServicebyMonsterPlugin.prefetchMallApis("homepage_bottom_tab");
                }
                CommerceService.createICommerceServicebyMonsterPlugin(false).onClickToMall();
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility != null) {
                    strCurrentShowTab = bottomTabAbility.currentShowTab();
                } else {
                    strCurrentShowTab = null;
                }
                if (Intrinsics.areEqual(strCurrentShowTab, "homepage_mall")) {
                    InterfaceC583500Mnp interfaceC583500MnpLIZLLL = C585360Mqp.LIZLLL();
                    if (interfaceC583500MnpLIZLLL != null && interfaceC583500MnpLIZLLL.dO()) {
                        return;
                    }
                    C0NE6.d4.getClass();
                    C0NE6 c0ne6LIZ = C0NGJ.LIZ();
                    if (c0ne6LIZ == null) {
                        return;
                    }
                    c0ne6LIZ.Ft0();
                    return;
                }
                if (bundle == null || (tabRouteConfigLIZ = (TabRouteConfig) bundle.getParcelable("hp_route_config")) == null) {
                    tabRouteConfigLIZ = C1BQP.LIZ();
                }
                tabRouteConfigLIZ.c.length();
                C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                if (iMPFPageAbility != null) {
                    iMPFPageAbility.qC("MALL", tabRouteConfigLIZ);
                }
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null) {
                    currentFragment = bottomTabAbility2.getCurrentFragment();
                } else {
                    currentFragment = null;
                }
                if (!(currentFragment instanceof InterfaceC2210001BUt)) {
                    return;
                }
                if (bundle != null && (string2 = bundle.getString("enter_from")) != null) {
                    str = string2;
                }
                InterfaceC2210001BUt interfaceC2210001BUt = (InterfaceC2210001BUt) currentFragment;
                interfaceC2210001BUt.ro(str);
                if ((currentFragment instanceof ECMallMultiTabFragment) && (eCMallMultiTabFragment = (ECMallMultiTabFragment) currentFragment) != null) {
                    eCMallMultiTabFragment.Dk(true);
                    eCMallMultiTabFragment.W5(true);
                    eCMallMultiTabFragment.qO(new C1690660tzJ(4, 2, 0));
                }
                if (interfaceC2210001BUt.Rc()) {
                    interfaceC2210001BUt.mo(str, "click_button_icon", null);
                } else {
                    currentFragment.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.08FZ
                        public final /* synthetic */ String c = "click_button_icon";

                        @Override // androidx.lifecycle.LifecycleEventObserver
                        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                            if (event == Lifecycle.Event.ON_RESUME) {
                                onResumed();
                            }
                        }

                        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
                        public final void onResumed() {
                            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                            QmiHandler.setName2(transmitHandler, "MPFMallComponent$onBottomTabClick$2_onResumed");
                            final Fragment fragment2 = currentFragment;
                            final String str2 = str;
                            final String str3 = this.c;
                            transmitHandler.post(new Runnable() { // from class: X.08Fa
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ((InterfaceC2210001BUt) fragment2).mo(str2, str3, null);
                                    fragment2.getLifecycle().removeObserver(this);
                                }
                            });
                        }
                    });
                }
            }
        }
    }
}
