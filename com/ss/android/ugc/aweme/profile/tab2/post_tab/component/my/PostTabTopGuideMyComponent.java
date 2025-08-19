package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my;

import X.C039G;
import X.C0O4K;
import X.C1084570eDk;
import X.C10XK;
import X.C10Z4;
import X.C19275810Mn;
import X.C19292310Sw;
import X.C2252491CzE;
import X.C2262311DZy;
import X.C2262381Da5;
import X.C2262741Daf;
import X.InterfaceC2263461Dbp;
import X.InterfaceC2263481Dbr;
import Y.ACListenerS43S0300000_48;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commerce.EnterpriseCommonToast;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.enterprise.service.EnterpriseServiceImpl;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.ModuleDiffConf;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.adapter.HotsoonDraftEntranceManager;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.component.basic.AbsPostTabComponent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes44.dex */
public final class PostTabTopGuideMyComponent extends AbsPostTabComponent implements InterfaceC2263481Dbr {
    public static final /* synthetic */ Collection i;
    public View e;
    public ViewStub f;
    public boolean g = true;
    public boolean h;

    static {
        ArrayList arrayList = new ArrayList(4);
        i = arrayList;
        arrayList.add(new C0O4K(201, 0, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(202, -100, TabPageState.LOAD_FULL_USER, false, "onSetUser"));
        arrayList.add(new C0O4K(203, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(204, 0, TabPageState.USER_VISIBLE_HINT, false, "setUserVisibleHint"));
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return i;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostTabTopGuideMyComponent";
    }

    @Override // X.InterfaceC2263481Dbr
    public final void vf() {
        this.g = false;
    }

    public final User LJJII() {
        C2262741Daf c2262741DafLJJIFFI = LJJIFFI();
        if (c2262741DafLJJIFFI != null) {
            return c2262741DafLJJIFFI.LIZ;
        }
        return null;
    }

    @Override // X.InterfaceC2263481Dbr
    public final boolean P3() {
        View view = this.e;
        if (view == null || view.getVisibility() != 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC2263481Dbr
    public final void Fw() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            LJJIII();
            callResult.value = Unit.INSTANCE;
        }
        callScope.getCallResult();
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, com.ss.android.ugc.aweme.ability.interf.IAbility] */
    public final void LJJIII() {
        final EnterpriseCommonToast enterpriseCommonToastLJIJJ;
        String toast;
        Integer numValueOf;
        String str;
        View viewInflate;
        ModuleDiffConf moduleDiffConf;
        Integer forbidPostWorkCompanyBanner;
        Fragment fragment = this.b;
        if (fragment != null && isViewValid() && LJIJJLI() && this.g) {
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? LIZJ = LIZJ(InterfaceC2263461Dbp.class);
            objectRef.element = LIZJ;
            InterfaceC2263461Dbp interfaceC2263461Dbp = (InterfaceC2263461Dbp) LIZJ;
            if (interfaceC2263461Dbp != null && interfaceC2263461Dbp.cv0()) {
                return;
            }
            User userLJJII = LJJII();
            if (userLJJII == null || (moduleDiffConf = userLJJII.moduleDiffConf) == null || (forbidPostWorkCompanyBanner = moduleDiffConf.getForbidPostWorkCompanyBanner()) == null || forbidPostWorkCompanyBanner.intValue() != 1) {
                Aweme aweme = null;
                if (0 == 0 && (enterpriseCommonToastLJIJJ = EnterpriseServiceImpl.LJJJJLL().LJIJJ()) != null) {
                    if (this.e == null) {
                        ViewStub viewStub = this.f;
                        if (viewStub != null && (viewInflate = viewStub.inflate()) != null) {
                            ProfileDarkBgExp.LIZ(viewInflate);
                        } else {
                            viewInflate = null;
                        }
                        this.e = viewInflate;
                    }
                    View view = this.e;
                    Intrinsics.checkNotNull(view);
                    TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3md_res_0x7f0ac050);
                    View view2 = this.e;
                    Intrinsics.checkNotNull(view2);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.iv_close);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setContentDescription(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getContext().getString(R.string.__res_0x7f116d9e));
                    }
                    String jumpUrlTitle = "";
                    if (enterpriseCommonToastLJIJJ == null || (toast = enterpriseCommonToastLJIJJ.getToast()) == null) {
                        toast = "";
                    }
                    EnterpriseServiceImpl.LJJJJLL().LJJIIJ(2, 1);
                    if (enterpriseCommonToastLJIJJ != null && !TextUtils.isEmpty(enterpriseCommonToastLJIJJ.getJumpUrlTitle())) {
                        jumpUrlTitle = enterpriseCommonToastLJIJJ.getJumpUrlTitle();
                    }
                    Intrinsics.checkNotNull(jumpUrlTitle);
                    SpannableString spannableString = new SpannableString(new Regex("(.)").replace(jumpUrlTitle, "$1\u2060"));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(fragment.getResources(), R.color.__res_0x7f060180)), 0, spannableString.length(), 18);
                    final SpannableStringBuilder spannableStringBuilderAppend = new SpannableStringBuilder(StringsKt__StringsJVMKt.replace$default(toast, jumpUrlTitle, "", false, 4, (Object) null)).append((CharSequence) spannableString);
                    textView.setText(spannableStringBuilderAppend);
                    if (!this.h && LJJII() != null) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        if (enterpriseCommonToastLJIJJ != null) {
                            numValueOf = Integer.valueOf(enterpriseCommonToastLJIJJ.getId());
                        } else {
                            numValueOf = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("toast_id", numValueOf);
                        eventMapBuilderNewBuilder.appendParam("page_name", "enter_enterprise_homepage_page");
                        eventMapBuilderNewBuilder.appendParam("tab_name", C19292310Sw.LIZIZ(0));
                        C2262381Da5 c2262381Da5LJIIJ = LJIIJ();
                        if (c2262381Da5LJIIJ != null) {
                            str = c2262381Da5LJIIJ.LJIIZILJ;
                        } else {
                            str = null;
                        }
                        eventMapBuilderNewBuilder.appendParam("enter_from", str);
                        C2262381Da5 c2262381Da5LJIIJ2 = LJIIJ();
                        if (c2262381Da5LJIIJ2 != null) {
                            aweme = c2262381Da5LJIIJ2.LJII;
                        }
                        eventMapBuilderNewBuilder.appendParam("extra_ad_type", C1084570eDk.LIZ(aweme));
                        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) EnterpriseServiceImpl.LJJJJLL().LJJIJ(LJJII()));
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_tab_toast_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabTopGuideMyComponent", "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabTopGuideMyComponent", "showGuideViews", "()V", "0");
                        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder2.appendParam("text", spannableStringBuilderAppend.toString());
                        eventMapBuilderNewBuilder2.appendParam("position", 0);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("ads_enterprise_toast_show", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabTopGuideMyComponent", "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabTopGuideMyComponent", "showGuideViews", "()V", "0");
                        this.h = true;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: X.1Da2
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            ViewEventTracker.onViewClick(view3);
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                LIZ(this, view3);
                            } else {
                                OperateMonitor.onClick(view3, ViewOnClickListenerC2262351Da2.class.getName());
                                LIZ(this, view3);
                            }
                        }

                        public static void LIZ(ViewOnClickListenerC2262351Da2 viewOnClickListenerC2262351Da2, View view3) {
                            String str2;
                            Aweme aweme2;
                            viewOnClickListenerC2262351Da2.getClass();
                            EnterpriseServiceImpl.LJJJJLL().LJJIIJ(2, 2);
                            EnterpriseCommonToast enterpriseCommonToast = enterpriseCommonToastLJIJJ;
                            String simpleName = null;
                            if (enterpriseCommonToast != null && !TextUtils.isEmpty(enterpriseCommonToast.getJumpUrl())) {
                                SmartRouter.buildRoute(this.getContext(), enterpriseCommonToastLJIJJ.getJumpUrl()).open();
                                EventMapBuilder eventMapBuilderNewBuilder3 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder3.appendParam("toast_id", enterpriseCommonToastLJIJJ.getId());
                                eventMapBuilderNewBuilder3.appendParam("page_name", "enter_enterprise_homepage_page");
                                eventMapBuilderNewBuilder3.appendParam("tab_name", C19292310Sw.LIZIZ(0));
                                eventMapBuilderNewBuilder3.appendParam("state", ProfileManager.VERSION);
                                C2262381Da5 c2262381Da5LJIIJ3 = this.LJIIJ();
                                if (c2262381Da5LJIIJ3 != null) {
                                    str2 = c2262381Da5LJIIJ3.LJIIZILJ;
                                } else {
                                    str2 = null;
                                }
                                eventMapBuilderNewBuilder3.appendParam("enter_from", str2);
                                C2262381Da5 c2262381Da5LJIIJ4 = this.LJIIJ();
                                if (c2262381Da5LJIIJ4 != null) {
                                    aweme2 = c2262381Da5LJIIJ4.LJII;
                                } else {
                                    aweme2 = null;
                                }
                                eventMapBuilderNewBuilder3.appendParam("extra_ad_type", C1084570eDk.LIZ(aweme2));
                                eventMapBuilderNewBuilder3.appendParam((HashMap<? extends String, ? extends String>) EnterpriseServiceImpl.LJJJJLL().LJJIJ(this.LJJII()));
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_tab_toast_click", eventMapBuilderNewBuilder3.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabTopGuideMyComponent", "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabTopGuideMyComponent$showGuideViews$2", "com_ss_android_ugc_aweme_profile_tab2_post_tab_component_my_PostTabTopGuideMyComponent$showGuideViews$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
                                EventMapBuilder eventMapBuilderNewBuilder4 = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder4.appendParam("text", spannableStringBuilderAppend.toString());
                                eventMapBuilderNewBuilder4.appendParam("position", 0);
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("ads_enterprise_toast_click", eventMapBuilderNewBuilder4.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabTopGuideMyComponent", "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostTabTopGuideMyComponent$showGuideViews$2", "com_ss_android_ugc_aweme_profile_tab2_post_tab_component_my_PostTabTopGuideMyComponent$showGuideViews$2__onClick$___twin___", "(Landroid/view/View;)V", "0");
                            }
                            InterfaceC2263461Dbp interfaceC2263461Dbp2 = objectRef.element;
                            if (interfaceC2263461Dbp2 != null) {
                                interfaceC2263461Dbp2.qz0(8, this.e);
                            }
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",2,");
                                    sb.append(viewOnClickListenerC2262351Da2.toString());
                                    sb.append(',');
                                    if (view3 != null) {
                                        simpleName = view3.getClass().getSimpleName();
                                    }
                                    sb.append(simpleName);
                                    sb.append(',');
                                    sb.append(strLIZ);
                                    C0XNL.LIZJ.LIZ(sb.toString());
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab2.pos.com3.my.PostTabTopGuideMyComponent$showGuideViews$2", "com_ss_android_ugc_aweme_profile_tab2_post_tab_component_my_PostTabTopGuideMyComponent$showGuideViews$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    });
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS43S0300000_48(objectRef, this, enterpriseCommonToastLJIJJ, 2));
                    }
                    InterfaceC2263461Dbp interfaceC2263461Dbp2 = (InterfaceC2263461Dbp) objectRef.element;
                    if (interfaceC2263461Dbp2 != null) {
                        interfaceC2263461Dbp2.qz0(0, this.e);
                        return;
                    }
                    return;
                }
            }
            InterfaceC2263461Dbp interfaceC2263461Dbp3 = (InterfaceC2263461Dbp) objectRef.element;
            if (interfaceC2263461Dbp3 != null) {
                interfaceC2263461Dbp3.qz0(8, this.e);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i2, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C19275810Mn c19275810Mn;
        Boolean bool;
        C2262311DZy c2262311DZy;
        C2262311DZy c2262311DZy2;
        View view;
        C2262311DZy c2262311DZy3;
        C10Z4 c10z4;
        ViewStub viewStub = null;
        if (i2 == 201) {
            if ((c039g instanceof C10Z4) && (c10z4 = (C10Z4) c039g) != null) {
                view = c10z4.LIZ;
                if (view != null) {
                    viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_j_res_0x7f0aa505);
                }
            } else {
                view = null;
            }
            this.f = viewStub;
            if (C10XK.LIZ(this)) {
                Fragment fragment = this.b;
                if ((fragment instanceof C2262311DZy) && (c2262311DZy3 = (C2262311DZy) fragment) != null) {
                    Lazy<HotsoonDraftEntranceManager> lazy = HotsoonDraftEntranceManager.LIZIZ;
                    HotsoonDraftEntranceManager hotsoonDraftEntranceManagerLIZ = C2252491CzE.LIZ();
                    Intrinsics.checkNotNull(view);
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.y_p_res_0x7f0aa50b);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
                    hotsoonDraftEntranceManagerLIZ.LIZ(c2262311DZy3, (ViewStub) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 202) {
            Fw();
            return;
        }
        if (i2 == 203) {
            if (C10XK.LIZ(this)) {
                Fragment fragment2 = this.b;
                if ((fragment2 instanceof C2262311DZy) && (c2262311DZy2 = (C2262311DZy) fragment2) != null) {
                    Lazy<HotsoonDraftEntranceManager> lazy2 = HotsoonDraftEntranceManager.LIZIZ;
                    C2252491CzE.LIZ().LIZLLL(c2262311DZy2);
                    return;
                }
                return;
            }
            return;
        }
        if (i2 == 204 && (c039g instanceof C19275810Mn) && (c19275810Mn = (C19275810Mn) c039g) != null && (bool = c19275810Mn.LIZ) != null) {
            boolean zBooleanValue = bool.booleanValue();
            if (C10XK.LIZ(this) && zBooleanValue && LJIJJLI() && Intrinsics.areEqual(c19275810Mn.LIZIZ, Boolean.FALSE)) {
                Fragment fragment3 = this.b;
                if ((fragment3 instanceof C2262311DZy) && (c2262311DZy = (C2262311DZy) fragment3) != null) {
                    Lazy<HotsoonDraftEntranceManager> lazy3 = HotsoonDraftEntranceManager.LIZIZ;
                    C2252491CzE.LIZ().LIZJ(c2262311DZy);
                }
            }
        }
    }
}
