package com.ss.android.ugc.aweme.sidebar.entrance;

import X.AbstractC21647719h2;
import X.C0XW1;
import X.C20517915Ag;
import X.C20524115Cq;
import X.C2396821IlR;
import X.C565630M0g;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JxWatchLaterIconOptExp;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class HomeSideBarEntranceJX extends C20517915Ag implements ByteXGenericLifecycleObserver {
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final C20524115Cq LIZ() {
        if (JxWatchLaterIconOptExp.LIZ()) {
            return new C20524115Cq(R.drawable.__res_0x7f0824ad, R.drawable.__res_0x7f0824ab, false, false, 28);
        }
        return new C20524115Cq(R.drawable.__res_0x7f0824ac, R.drawable.__res_0x7f0824aa, false, false, 28);
    }

    @Override // X.C20517915Ag
    public final void LJIIIIZZ() {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_mediumvideo");
        eventMapBuilderNewBuilder.appendParam("enter_method", "auto");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_watch_later_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceJX", "com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceJX", "onEntranceCreated", "()V", "0");
    }

    public final void LJIILIIL() {
        String strCurrentShowTab;
        String strCurrentShowTab2;
        FragmentActivity activity = this.a.LIZ().getActivity();
        if (activity != null) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab()) == null) {
                strCurrentShowTab = "show_slide_bar";
            }
            TabRouteConfig tabRouteConfig = new TabRouteConfig(strCurrentShowTab, "click", "HomeSideBarEntranceJX_showSlideBar", 0);
            AbstractC21647719h2.w.getClass();
            C565630M0g.LIZ(activity).Hl1(tabRouteConfig, HomeSideBarServiceProxy.INSTANCE.getSideBarPageName(), true);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null) {
                strCurrentShowTab2 = topTabAbility2.currentShowTab();
            } else {
                strCurrentShowTab2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", strCurrentShowTab2);
            eventMapBuilderNewBuilder.appendParam("enter_method", "click");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_watch_later_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceJX", "com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceJX", "showSlideBar", "()V", "0");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSideBarEntranceJX(C0XW1 entranceContext) {
        super(entranceContext);
        Intrinsics.checkNotNullParameter(entranceContext, "entranceContext");
    }

    @Override // X.C20517915Ag, X.InterfaceC2254871D7i
    public final void LIZLLL(View view) {
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(view, "view");
        if (!AccountProxyService.userService().isLogin()) {
            Context context = view.getContext();
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility == null || (strCurrentShowTab = topTabAbility.currentShowTab()) == null) {
                strCurrentShowTab = "";
            }
            AccountProxyService.showLogin(context, strCurrentShowTab, "click_watch_later_entrance", null, new AccountProxyService.OnLoginCallback() { // from class: X.0XUj
                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                    AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                }

                @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                public final void onResultOK() {
                    String strCurrentShowTab2;
                    String strCurrentShowTab3;
                    FragmentActivity activity = this.a.a.LIZ().getActivity();
                    if (activity != null) {
                        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                        if (topTabAbility2 == null || (strCurrentShowTab2 = topTabAbility2.currentShowTab()) == null) {
                            strCurrentShowTab2 = "on_entrance_click";
                        }
                        TabRouteConfig tabRouteConfig = new TabRouteConfig(strCurrentShowTab2, "click", "HomeSideBarEntranceJX_onEntranceClick", 0);
                        AbstractC21647719h2.w.getClass();
                        C565630M0g.LIZ(activity).Hl1(tabRouteConfig, HomeSideBarServiceProxy.INSTANCE.getSideBarPageName(), true);
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
                        if (topTabAbility3 != null) {
                            strCurrentShowTab3 = topTabAbility3.currentShowTab();
                        } else {
                            strCurrentShowTab3 = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("enter_from", strCurrentShowTab3);
                        eventMapBuilderNewBuilder.appendParam("enter_method", "click");
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_watch_later_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceJX", "com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceJX$onEntranceClick$1", "onResultOK", "()V", "0");
                    }
                }
            });
            return;
        }
        FragmentActivity activity = this.a.LIZ().getActivity();
        if (activity != null && C2396821IlR.LIZIZ.LJIIL()) {
            IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
            if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(activity)) {
                iPadMultiScreenDelegate.LIZJ(activity, true, "click_sidebar", new ALambdaS851S0100000_20(this, 781));
                return;
            }
        }
        LJIILIIL();
    }
}
