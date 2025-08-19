package com.ss.android.ugc.aweme.homepage.profile.component;

import X.AbstractC21647719h2;
import X.C018R;
import X.C039G;
import X.C0M4G;
import X.C0O4K;
import X.C0VSS;
import X.C0XU1;
import X.C0XU2;
import X.C11AQ;
import X.C11AR;
import X.C1328330kYu;
import X.C13EV;
import X.C16EO;
import X.C19293310Tg;
import X.C19348110g0;
import X.C19361010i5;
import X.C19361910iE;
import X.C19512111Fk;
import X.C1BQP;
import X.C1BSL;
import X.C1BTA;
import X.C21626919dg;
import X.C2397761Imx;
import X.C565630M0g;
import X.C788130Up6;
import X.InterfaceC1339640kr9;
import X.InterfaceC19284810Pz;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.common.lib.MobClickCombiner;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.poi.PoiRequestApiServiceImpl;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class MPFProfileTabClickComponent extends BaseComponent<ViewModel> {
    public static final C11AR a;
    public static final /* synthetic */ Collection b;

    /* JADX WARN: Type inference failed for: r0v1, types: [X.11AR] */
    static {
        ArrayList arrayList = new ArrayList(1);
        b = arrayList;
        arrayList.add(new C0O4K(101, 0, State.BOTTOM_TAB_CLICK, false, "onBottomTabClick"));
        a = new Object() { // from class: X.11AR
        };
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFProfileTabClickComponent";
    }

    /* JADX WARN: Type inference failed for: r1v21, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r4v16, types: [T, kotlin.Unit] */
    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) throws Resources.NotFoundException {
        String string;
        AbsFragment absFragment;
        TabRouteConfig tabRouteConfigLIZ;
        View containerView;
        String string2;
        String aid;
        String title;
        String str;
        Resources resources;
        Context context;
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            String string3 = null;
            if (bundle != null) {
                string = bundle.getString("bottomTabName");
            } else {
                string = null;
            }
            if (getFragment() != null && Intrinsics.areEqual("USER", string)) {
                ActivityResultCaller fragment = getFragment();
                Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.ss.android.ugc.aweme.main.page.IMainPageFragment");
                C565630M0g c565630M0g = AbstractC21647719h2.w;
                FragmentActivity activity = getActivity();
                c565630M0g.getClass();
                AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
                C21626919dg c21626919dgLIZ = C0M4G.LIZ(getActivity());
                String str2 = abstractC21647719h2LIZ.j;
                Fragment fragment2 = getFragment();
                Intrinsics.checkNotNull(fragment2);
                C0XU2 c0xu2LIZ = C0XU1.LIZ(fragment2);
                ((InterfaceC1339640kr9) fragment).hideSomeMainPageView();
                Fragment fragment3 = getFragment();
                if (fragment3 != null && (context = fragment3.getContext()) != null) {
                    IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).memoriesService().localMemoryHelper().initialize(context);
                }
                String str3 = "personal_homepage";
                String str4 = "";
                boolean z2 = false;
                if (!AccountProxyService.userService().isLogin() && !C1328330kYu.LIZIZ.isEnable()) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility != null) {
                        containerView = bottomTabAbility.getContainerView();
                    } else {
                        containerView = null;
                    }
                    if (!NoDoubleClickUtils.isDoubleClick(containerView)) {
                        Fragment fragment4 = getFragment();
                        if (fragment4 != null) {
                            string2 = fragment4.getString(R.string.__res_0x7f116f9d);
                        } else {
                            string2 = null;
                        }
                        Aweme aweme = c21626919dgLIZ.i;
                        if (aweme == null) {
                            aid = "";
                        } else {
                            Intrinsics.checkNotNull(aweme);
                            aid = aweme.getAid();
                        }
                        String str5 = c0xu2LIZ.b;
                        CallScope callScope = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope.getHasMatched()) {
                            callScope.getCallResult().value = Unit.INSTANCE;
                        }
                        callScope.getCallResult();
                        IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                        if (bottomTabAbility2 != null) {
                            String strLJJI = C1BTA.LIZIZ.LJJI("USER");
                            if (strLJJI != null) {
                                str4 = strLJJI;
                            }
                            title = bottomTabAbility2.getTitle(str4);
                        } else {
                            title = null;
                        }
                        Fragment fragment5 = getFragment();
                        if (fragment5 != null && (resources = fragment5.getResources()) != null) {
                            string3 = resources.getString(R.string.__res_0x7f1170a3);
                        }
                        if (TextUtils.equals(title, string3)) {
                            str = "click_denglu";
                        } else {
                            str = "click_mine";
                            str3 = str5;
                        }
                        C788130Up6 c788130Up6 = C788130Up6.LIZ;
                        FragmentActivity activity2 = getActivity();
                        c788130Up6.getClass();
                        C11AQ c11aq = (C11AQ) C788130Up6.LJFF(C11AQ.class, activity2);
                        if (c11aq != null && c11aq.yU()) {
                            z2 = true;
                            str = "click_mine_status_show";
                        }
                        CallScope callScope2 = new CallScope();
                        AwemePaasTargetUtilsKt.getCurrentAppTarget();
                        if (!callScope2.getHasMatched()) {
                            callScope2.getCallResult().value = Unit.INSTANCE;
                        }
                        callScope2.getCallResult();
                        FragmentActivity activity3 = getActivity();
                        Intrinsics.checkNotNull(str3);
                        C0VSS c0vss = new C0VSS();
                        c0vss.LIZ.putString("login_title", string2);
                        c0vss.LIZ.putString("group_id", aid);
                        c0vss.LIZ.putString("log_pb", C16EO.LJIJ(aid));
                        if (z2) {
                            c0vss.LIZ("is_login_guide", true);
                            c0vss.LIZIZ("login_guide_scene", "mine_tab");
                        }
                        AccountProxyService.showLogin(activity3, str3, str, c0vss.LIZ, new AccountProxyService.OnLoginCallback() { // from class: X.0cMf
                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final /* synthetic */ void onResultCancelled(Bundle bundle2) {
                                AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle2);
                            }

                            @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                            public final void onResultOK() throws Resources.NotFoundException {
                                String string4;
                                Resources resources2;
                                IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
                                if (bottomTabAbility3 != null) {
                                    String strLJJI2 = C1BTA.LIZIZ.LJJI("USER");
                                    if (strLJJI2 == null) {
                                        strLJJI2 = "";
                                    }
                                    Fragment fragment6 = this.a.getFragment();
                                    if (fragment6 != null && (resources2 = fragment6.getResources()) != null) {
                                        string4 = resources2.getString(R.string.__res_0x7f116f9c);
                                    } else {
                                        string4 = null;
                                    }
                                    bottomTabAbility3.updateTitle(strLJJI2, string4, Boolean.FALSE, false);
                                }
                                CrashlyticsWrapper.log(4, "LightHintController", "login light hint back to ME");
                            }
                        });
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual("USER", str2)) {
                    if (C19293310Tg.LIZ <= 0) {
                        C19293310Tg.LIZ = System.currentTimeMillis();
                    }
                    if (C018R.LIZ) {
                        C19361010i5 c19361010i5 = new C19361010i5(true, "self_homepage");
                        C19348110g0.LIZ = c19361010i5;
                        c19361010i5.LIZ.LIZIZ();
                        c19361010i5.LIZ.LIZ(null, "event_my_tab_click");
                    }
                    C19361910iE.LIZIZ(getActivity(), true).LJ = true;
                    C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
                    InterfaceC19284810Pz interfaceC19284810PzCollectionFolderService = c19512111Fk.collectionFolderService();
                    if (interfaceC19284810PzCollectionFolderService != null) {
                        interfaceC19284810PzCollectionFolderService.LIZIZ();
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_click", new HashMap(), "com.ss.android.ugc.aweme.homepage.profile.component.MPFProfileTabClickComponent", "com.ss.android.ugc.aweme.homepage.profile.component.MPFProfileTabClickComponent", "onBottomTabClick", "(Landroid/os/Bundle;Lcom/ss/android/ugc/aweme/tetris/interf/IModel;)V", "0");
                    if (bundle == null || (tabRouteConfigLIZ = (TabRouteConfig) bundle.getParcelable("hp_route_config")) == null) {
                        tabRouteConfigLIZ = C1BQP.LIZ();
                    }
                    tabRouteConfigLIZ.c.length();
                    C1BSL iMPFPageAbility = EzHomePage.getIMPFPageAbility();
                    if (iMPFPageAbility != null) {
                        iMPFPageAbility.qC("USER", tabRouteConfigLIZ);
                    }
                    c19512111Fk.onMyProfileFragmentBottomTabClick(abstractC21647719h2LIZ.Yk1(), getActivity());
                    PoiRequestApiServiceImpl.LJIIL().LIZIZ();
                }
                if (NoticeManager.LJIIIIZZ(4)) {
                    NoticeManager.LIZ("MPFProfileTabClickComponent_onBottomTabClick", 4);
                }
                MobClickCombiner.onEvent(getActivity(), "personal_homepage", "click");
                C2397761Imx c2397761Imx = C2397761Imx.LIZIZ;
                c2397761Imx.getDouLabService().LIZIZ(getActivity());
                if (!c2397761Imx.getDouLabService().LIZ(false)) {
                    Fragment fragment6 = getFragment();
                    if (!(fragment6 instanceof AbsFragment) || (absFragment = (AbsFragment) fragment6) == null || absFragment.isViewValid()) {
                        a.getClass();
                        ComponentCallbacks2 mainActivity = ActivityStack.getMainActivity();
                        if (mainActivity instanceof LifecycleOwner) {
                            C788130Up6.LIZ.getClass();
                            C13EV c13ev = (C13EV) C788130Up6.LJFF(C13EV.class, (LifecycleOwner) mainActivity);
                            if (c13ev != null) {
                                c13ev.eb0("USER", "", false, null);
                            }
                        }
                        C19512111Fk.LIZIZ.getProfileYellowPointUtils().LIZIZ(1);
                    }
                } else {
                    C19512111Fk.LIZIZ.getProfileYellowPointUtils().LIZIZ(1);
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("fromTab", str2);
                bundle2.putString("toTab", string);
                bundle2.putBoolean("isColdBoot", false);
                C788130Up6 c788130Up62 = C788130Up6.LIZ;
                FragmentActivity activity4 = getActivity();
                c788130Up62.getClass();
                C11AQ c11aq2 = (C11AQ) C788130Up6.LJFF(C11AQ.class, activity4);
                if (c11aq2 == null) {
                    return;
                }
                c11aq2.KP0();
            }
        }
    }
}
