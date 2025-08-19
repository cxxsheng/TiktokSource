package com.ss.android.ugc.aweme.homepage.controller;

import X.C039G;
import X.C0O4K;
import X.C0XXT;
import X.C0XY5;
import X.C1790680wad;
import X.C1791160wbP;
import X.C1AS3;
import X.C1BN0;
import X.C788130Up6;
import X.C854540XXl;
import X.C854550XXm;
import X.C854620XXt;
import X.C854630XXu;
import X.C854680XXz;
import X.InterfaceC1234520i7b;
import X.InterfaceC1790950wb4;
import X.InterfaceC1791130wbM;
import X.InterfaceC854330XWq;
import X.InterfaceC854650XXw;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IHomePizzaAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.controller.MPFHomeControllerGuideComponent;
import com.ss.android.ugc.aweme.homepage.controller.setting.HomePageControllerSetting;
import com.ss.android.ugc.aweme.homepage.experiment.HomePageControllerExpr;
import com.ss.android.ugc.aweme.homepage.popguide.TabPopGuideVerifyResult;
import com.ss.android.ugc.aweme.homepage.popguide.TabPopGuideViewManager;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.local_test.LocalTestApi;
import com.ss.android.ugc.aweme.local_test.services.homepage.IHomepageDebugService;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS102S1200000_20;
import kotlin.jvm.internal.ALambdaS145S1100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes14.dex */
public final class MPFHomeControllerGuideComponent extends BaseComponent<ViewModel> implements InterfaceC854650XXw {
    public static final /* synthetic */ Collection g;
    public InterfaceC1790950wb4 a;
    public TabPopGuideViewManager b;
    public long c;
    public final C854680XXz d = new C0XY5() { // from class: X.0XXz
        @Override // X.C0XY5
        public final void onHide() {
            C1AS3.LIZIZ.LIZ("MPFHomeControllerGuide", "guide hide");
            DialogShowingManager.Companion.getInstance(this.LIZ.getActivity()).setHomePageControllerGuidePanelShowing(false);
        }

        @Override // X.C0XY5
        public final void LIZIZ(TabPopGuideVerifyResult result) {
            String strCurrentShowTab;
            String strLIZLLL;
            List<C0XY0> list;
            Intrinsics.checkNotNullParameter(result, "result");
            if (result == TabPopGuideVerifyResult.SUCCESS) {
                C1AS3.LIZIZ.LIZ("MPFHomeControllerGuide", "guide show");
                this.LIZ.c = SystemClock.elapsedRealtime();
                DialogShowingManager.Companion.getInstance(this.LIZ.getActivity()).setHomePageControllerGuidePanelShowing(true);
                IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
                if (homePizzaAbility != null) {
                    homePizzaAbility.ka(this.LIZ.a);
                }
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                String strJoinToString$default = null;
                if (topTabAbility != null) {
                    strCurrentShowTab = topTabAbility.currentShowTab(true);
                } else {
                    strCurrentShowTab = null;
                }
                TabPopGuideViewManager tabPopGuideViewManager = this.LIZ.b;
                if (tabPopGuideViewManager != null) {
                    strLIZLLL = tabPopGuideViewManager.LIZLLL();
                } else {
                    strLIZLLL = null;
                }
                TabPopGuideViewManager tabPopGuideViewManager2 = this.LIZ.b;
                if (tabPopGuideViewManager2 != null && (list = tabPopGuideViewManager2.LJI) != null) {
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((C0XY0) it.next()).LIZ);
                    }
                    strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", strCurrentShowTab);
                eventMapBuilderNewBuilder.appendParam("enter_method", strLIZLLL);
                eventMapBuilderNewBuilder.appendParam("show_icon_list", strJoinToString$default);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_trans_panel_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.controller.util.HomePageControllerGuideMobHelper", "com.ss.android.ugc.aweme.homepage.controller.util.HomePageControllerGuideMobHelper", "mobGuideShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
                return;
            }
            C1AS3 c1as3 = C1AS3.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("guide show failed: ");
            sb.append(result.getMessage());
            c1as3.LIZ("MPFHomeControllerGuide", StringBuilderCache.release(sb));
            DialogShowingManager.Companion.getInstance(this.LIZ.getActivity()).setHomePageControllerGuidePanelShowing(false);
        }

        @Override // X.C0XY5
        public final void LIZ(String itemId) {
            String strCurrentShowTab;
            String strLIZLLL;
            ITopTabAbility topTabAbility;
            Context context;
            Intrinsics.checkNotNullParameter(itemId, "itemId");
            C1AS3 c1as3 = C1AS3.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onClick ");
            sb.append(itemId);
            c1as3.LIZ("MPFHomeControllerGuide", StringBuilderCache.release(sb));
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            View viewFindViewById = null;
            if (topTabAbility2 != null) {
                strCurrentShowTab = topTabAbility2.currentShowTab(true);
            } else {
                strCurrentShowTab = null;
            }
            TabPopGuideViewManager tabPopGuideViewManager = this.LIZ.b;
            if (tabPopGuideViewManager != null) {
                strLIZLLL = tabPopGuideViewManager.LIZLLL();
            } else {
                strLIZLLL = null;
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", strCurrentShowTab);
            eventMapBuilderNewBuilder.appendParam("enter_method", strLIZLLL);
            eventMapBuilderNewBuilder.appendParam("click_icon", itemId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_trans_panel_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.controller.util.HomePageControllerGuideMobHelper", "com.ss.android.ugc.aweme.homepage.controller.util.HomePageControllerGuideMobHelper", "mobGuideClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
            if (Intrinsics.areEqual(itemId, "convenient_settings")) {
                C0XXT mPFHomePageControllerAbility = EzHomePage.getMPFHomePageControllerAbility();
                if (mPFHomePageControllerAbility != null) {
                    mPFHomePageControllerAbility.open("convenient_settings");
                }
            } else if (Intrinsics.areEqual(itemId, "channel_switch_button") && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
                MPFHomeControllerGuideComponent mPFHomeControllerGuideComponent = this.LIZ;
                String strCurrentSelectTab = topTabAbility.currentSelectTab(true);
                String str = "homepage_hot";
                if (Intrinsics.areEqual(strCurrentSelectTab, "homepage_hot")) {
                    str = "homepage_square";
                }
                ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
                if (topTabAbility3 != null) {
                    if (Intrinsics.areEqual(str, "homepage_square")) {
                        C2VariableStore.INSTANCE.getClass();
                        C2VariableStore.LJIIIZ(str).LJII = System.currentTimeMillis();
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        FragmentActivity activity = mPFHomeControllerGuideComponent.getActivity();
                        if (activity != null) {
                            viewFindViewById = activity.findViewById(R.id._4t4_res_0x7f0ac7d3);
                        }
                        if ((viewFindViewById instanceof InterfaceC2207861BMn) && viewFindViewById != null) {
                            linkedHashMap.put("preload_viewpager", viewFindViewById);
                        }
                        linkedHashMap.put("preload_page", "homepage_square");
                        Fragment fragment = mPFHomeControllerGuideComponent.getFragment();
                        if (fragment != null && (context = fragment.getContext()) != null) {
                            linkedHashMap.put("preload_context", context);
                        }
                        C2206801BIl.LIZ(linkedHashMap);
                    }
                    topTabAbility3.getViewModel().f = true;
                    Bundle bundle = new Bundle();
                    FragmentBundleDataDelegateKt.put(bundle, "enter_from", strCurrentSelectTab);
                    FragmentBundleDataDelegateKt.put(bundle, "enterType", "mini_control");
                    FragmentBundleDataDelegateKt.put(bundle, "parentTabId", "homepage_hot_container");
                    FragmentBundleDataDelegateKt.put(bundle, "route_cid", "MPFHomeControllerGuideComponent_CHANNEL_SWITCH_BUTTON");
                    topTabAbility3.switchToTab(str, bundle);
                    topTabAbility3.getViewModel().f = false;
                }
            }
            IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
            if (homePizzaAbility != null) {
                homePizzaAbility.M7(this.LIZ.a);
            }
            TabPopGuideViewManager tabPopGuideViewManager2 = this.LIZ.b;
            if (tabPopGuideViewManager2 != null) {
                tabPopGuideViewManager2.LJ();
            }
        }
    };
    public final MPFHomeControllerGuideComponent$controllerStateListener$1 e = new InterfaceC854330XWq() { // from class: com.ss.android.ugc.aweme.homepage.controller.MPFHomeControllerGuideComponent$controllerStateListener$1
        @Override // X.InterfaceC854330XWq
        public final void onOpen() {
        }

        @Override // X.InterfaceC854330XWq
        public final void onClose(String enterMethod) {
            String strLIZIZ;
            C854540XXl c854540XXlLIZJ;
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            if (Intrinsics.areEqual(enterMethod, "convenient_settings")) {
                if (!HomePageControllerExpr.LIZIZ().LIZJ()) {
                    C1AS3.LIZIZ.LIZ("MPFHomeControllerGuide", "controller long click show disable.");
                    return;
                }
                HomePageControllerSetting.LIZ.getClass();
                C854550XXm c854550XXmLIZ = HomePageControllerSetting.LIZ().LIZ();
                if (c854550XXmLIZ != null) {
                    strLIZIZ = c854550XXmLIZ.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                if (TextUtils.isEmpty(strLIZIZ)) {
                    C1AS3.LIZIZ.LIZ("MPFHomeControllerGuide", "bubbleComponentId is empty");
                    return;
                }
                C854550XXm c854550XXmLIZ2 = HomePageControllerSetting.LIZ().LIZ();
                if (c854550XXmLIZ2 != null && (c854540XXlLIZJ = c854550XXmLIZ2.LIZJ()) != null) {
                    if (c854540XXlLIZJ.LIZLLL() && !TextUtils.isEmpty(c854540XXlLIZJ.LIZIZ())) {
                        MPFHomeControllerGuideComponent mPFHomeControllerGuideComponent = this.a;
                        Intrinsics.checkNotNull(strLIZIZ);
                        ALambdaS102S1200000_20 aLambdaS102S1200000_20 = new ALambdaS102S1200000_20(this, strLIZIZ, c854540XXlLIZJ, 4);
                        mPFHomeControllerGuideComponent.getClass();
                        MPFHomeControllerGuideComponent.LLFZ(strLIZIZ, aLambdaS102S1200000_20);
                        return;
                    }
                    C1AS3 c1as3 = C1AS3.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onClose, showBubbleGuideEnable: ");
                    sb.append(c854540XXlLIZJ.LIZLLL());
                    sb.append(", ");
                    sb.append(c854540XXlLIZJ.LIZIZ());
                    c1as3.LIZ("MPFHomeControllerGuide", StringBuilderCache.release(sb));
                }
            }
        }
    };
    public final C854620XXt f = new InterfaceC1234520i7b() { // from class: X.0XXt
        @Override // X.InterfaceC1234520i7b
        public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
            TabPopGuideViewManager tabPopGuideViewManager = this.a.b;
            if (tabPopGuideViewManager != null && tabPopGuideViewManager.LJFF()) {
                C1AS3.LIZIZ.LIZ("MPFHomeControllerGuide", "tab changed, hide tab guide.");
                TabPopGuideViewManager tabPopGuideViewManager2 = this.a.b;
                if (tabPopGuideViewManager2 != null) {
                    tabPopGuideViewManager2.LJ();
                }
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(2);
        g = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFHomeControllerGuideComponent";
    }

    @Override // X.InterfaceC854650XXw
    public final void hide(String str) {
        C1AS3 c1as3 = C1AS3.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hide, caller: ");
        sb.append("back_press");
        c1as3.LIZ("MPFHomeControllerGuide", StringBuilderCache.release(sb));
        TabPopGuideViewManager tabPopGuideViewManager = this.b;
        if (tabPopGuideViewManager != null) {
            tabPopGuideViewManager.LJ();
        }
    }

    @Subscribe
    public final void onRefresh(C854630XXu event) {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        long jLIZ;
        Boolean boolValueOf;
        C854540XXl c854540XXlLIZJ;
        IHomepageDebugService homepageDebugService;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ && event.LIZIZ == 1 && event.LIZJ == 1) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            String strLIZ = null;
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab2 = topTabAbility.currentShowTab(true);
                } else {
                    strCurrentShowTab2 = null;
                }
                if (Intrinsics.areEqual(strCurrentShowTab2, "homepage_hot") || (Intrinsics.areEqual(strCurrentShowTab2, "homepage_square") && (homepageDebugService = ((LocalTestApi) ServiceManager.get().getService(LocalTestApi.class)).getHomepageDebugService()) != null && homepageDebugService.isMockMockSquareTabGuideSwitch())) {
                    HomePageControllerSetting.LIZ.getClass();
                    C854550XXm c854550XXmLIZ = HomePageControllerSetting.LIZ().LIZ();
                    if (c854550XXmLIZ != null && (c854540XXlLIZJ = c854550XXmLIZ.LIZJ()) != null) {
                        jLIZ = c854540XXlLIZJ.LIZ();
                    } else {
                        jLIZ = PageSessionHandleDelay.DEFAULT;
                    }
                    C1AS3 c1as3 = C1AS3.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("isShowing: ");
                    TabPopGuideViewManager tabPopGuideViewManager = this.b;
                    if (tabPopGuideViewManager != null) {
                        boolValueOf = Boolean.valueOf(tabPopGuideViewManager.LJFF());
                    } else {
                        boolValueOf = null;
                    }
                    sb.append(boolValueOf);
                    sb.append(", last show ");
                    sb.append(SystemClock.elapsedRealtime() - this.c);
                    sb.append("ms ago, min interval ");
                    sb.append(jLIZ);
                    sb.append("ms.");
                    c1as3.LIZLLL("MPFHomeControllerGuide", StringBuilderCache.release(sb));
                    TabPopGuideViewManager tabPopGuideViewManager2 = this.b;
                    if ((tabPopGuideViewManager2 != null && tabPopGuideViewManager2.LJFF()) || SystemClock.elapsedRealtime() - this.c <= jLIZ) {
                        return;
                    }
                    C854550XXm c854550XXmLIZ2 = HomePageControllerSetting.LIZ().LIZ();
                    if (c854550XXmLIZ2 != null) {
                        strLIZ = c854550XXmLIZ2.LIZ();
                    }
                    if (TextUtils.isEmpty(strLIZ)) {
                        c1as3.LIZ("MPFHomeControllerGuide", "tabGuide ComponentId empty, abort show.");
                    } else {
                        Intrinsics.checkNotNull(strLIZ);
                        this.a = LLFZ(strLIZ, new ALambdaS904S0100000_20(this, 225));
                    }
                }
            }
        }
    }

    public static InterfaceC1790950wb4 LLFZ(String componentId, Function1 function1) {
        InterfaceC1790950wb4 interfaceC1790950wb4Hd;
        InterfaceC1791130wbM engine;
        C1791160wbP c1791160wbP = new C1791160wbP();
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        c1791160wbP.LIZ = componentId;
        c1791160wbP.LIZJ = true;
        C1790680wad c1790680wadLIZ = c1791160wbP.LIZ();
        IHomePizzaAbility homePizzaAbility = EzHomePage.INSTANCE.getHomePizzaAbility();
        if (homePizzaAbility != null) {
            interfaceC1790950wb4Hd = homePizzaAbility.hd(c1790680wadLIZ);
        } else {
            interfaceC1790950wb4Hd = null;
        }
        if (interfaceC1790950wb4Hd == null) {
            C1AS3 c1as3 = C1AS3.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(componentId);
            sb.append("] create pzComponent null.");
            c1as3.LIZ("MPFHomeControllerGuide", StringBuilderCache.release(sb));
            return null;
        }
        if (homePizzaAbility != null && (engine = homePizzaAbility.getEngine()) != null) {
            engine.LIZLLL(interfaceC1790950wb4Hd, new ALambdaS145S1100000_20(function1, (Function1<? super Boolean, Unit>) componentId, (String) 7));
            return interfaceC1790950wb4Hd;
        }
        C1AS3 c1as32 = C1AS3.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('[');
        sb2.append(componentId);
        sb2.append("] create pzEngine null.");
        c1as32.LIZ("MPFHomeControllerGuide", StringBuilderCache.release(sb2));
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            EventBusWrapper.register(this);
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity activity = getActivity();
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC854650XXw.class, this, activity);
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(this.f);
            }
            C0XXT mPFHomePageControllerAbility = EzHomePage.getMPFHomePageControllerAbility();
            if (mPFHomePageControllerAbility != null) {
                mPFHomePageControllerAbility.pt0(this.e);
                return;
            }
            return;
        }
        if (i == 102) {
            EventBusWrapper.unregister(this);
            C788130Up6.LIZ.getClass();
            C788130Up6.LJIIIIZZ(InterfaceC854650XXw.class, this);
            C1BN0 mPFTabChangeAbility2 = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility2 != null) {
                mPFTabChangeAbility2.bH0(this.f);
            }
            C0XXT mPFHomePageControllerAbility2 = EzHomePage.getMPFHomePageControllerAbility();
            if (mPFHomePageControllerAbility2 != null) {
                mPFHomePageControllerAbility2.Ob1(this.e);
            }
        }
    }
}
