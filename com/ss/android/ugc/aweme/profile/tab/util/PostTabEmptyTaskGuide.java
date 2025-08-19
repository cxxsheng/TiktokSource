package com.ss.android.ugc.aweme.profile.tab.util;

import X.C0L4L;
import X.C0WV8;
import X.C10N8;
import X.C10UV;
import X.C10XJ;
import X.C11EO;
import X.C11ER;
import X.C11ET;
import X.C11EU;
import X.C11EW;
import X.C11EY;
import X.C11EZ;
import X.C1313904yM;
import X.C19287610Rb;
import X.C19290810Sh;
import X.C19295510Uc;
import X.C19499111Ak;
import X.C19508511Ea;
import X.C19509011Ef;
import X.C19509711Em;
import X.C19510311Es;
import X.C2259911DQs;
import X.C291650BOm;
import X.C539650KzI;
import X.C788130Up6;
import X.C851710XMo;
import X.InterfaceC1327330kXI;
import X.InterfaceC19509311Ei;
import X.InterfaceC19509511Ek;
import X.InterfaceC19509611El;
import X.InterfaceC291660BOn;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProvider;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.indicator.DuxCarouselIndicator;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.model.TextExtraStruct;
import com.ss.android.ugc.aweme.profile.api.ProfileTipActionType;
import com.ss.android.ugc.aweme.profile.experiment.CardTitleConfig;
import com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabEmptyTaskGuideExp;
import com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabTaskCardConfig;
import com.ss.android.ugc.aweme.profile.guide.flow.AbsGuideFillFlowManager;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.root.PandaMyRoot;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.presenter.AvatarPresenter;
import com.ss.android.ugc.aweme.profile.settings.ProfileEmptyGuidePublishSchemaSettings;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.profile.ui.ProfileTipManager;
import com.ss.android.ugc.aweme.profile.ui.core.MyPandaFragment;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.profile.viewmodel.MyProfileGuideViewModel;
import com.ss.android.ugc.aweme.profile.widgets.MyProfileGuideWidget;
import com.ss.android.ugc.aweme.social.relation.userinfo.guide.data.ProfileUserInfoTaskHorizontalCardExp;
import com.ss.android.ugc.aweme.social.relation.userinfo.guide.data.ProfileUserTaskHorizonCardSettings;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public final class PostTabEmptyTaskGuide extends C10XJ {
    public static final /* synthetic */ int LJIJI = 0;
    public final InterfaceC19509311Ei LIZIZ;
    public View LIZJ;
    public LinearLayout LIZLLL;
    public LinearLayout LJ;
    public C291650BOm LJFF;
    public final C19509711Em LJI;
    public ViewPager LJII;
    public C11EW LJIIIIZZ;
    public DuxCarouselIndicator LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;
    public C11ET LJIIL;
    public int LJIILIIL;
    public boolean LJIILJJIL;
    public long LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public C19499111Ak LJIJ;

    @Override // X.C10XJ
    public final void LJ() {
    }

    @Override // X.C10XJ
    public final View LIZJ() {
        return this.LIZJ;
    }

    @Override // X.C10XJ
    public final int LIZLLL() {
        return DuxUnitExtensionKt.dp2px(180);
    }

    public final C11ET LJIIJ() {
        return C11ER.LIZ(this.LIZIZ.LIZIZ());
    }

    @Override // X.C10XJ
    public final boolean LIZ() {
        PostTabFragment2 postTabFragment2LIZIZ;
        if (!ProfilePostTabEmptyTaskGuideExp.LIZIZ() || (postTabFragment2LIZIZ = this.LIZIZ.LIZIZ()) == null) {
            return false;
        }
        DmtStatusView dmtStatusView = postTabFragment2LIZIZ.l;
        if (dmtStatusView == null) {
            LJFF();
            return true;
        }
        if (dmtStatusView.getVisibility() == 0) {
            if (!dmtStatusView.isShowingEmpty() && !C10N8.LIZ(postTabFragment2LIZIZ)) {
                return false;
            }
            LJFF();
            dmtStatusView.setVisibility(8);
        } else {
            LJFF();
        }
        return true;
    }

    @Override // X.C10XJ
    public final void LIZIZ() {
        ViewPager viewPager;
        if (Intrinsics.areEqual(this.LIZJ, this.LIZLLL) && this.LIZIZ.LLLI() != null && (viewPager = this.LJII) != null) {
            C10UV c10uvLLLI = this.LIZIZ.LLLI();
            Intrinsics.checkNotNull(c10uvLLLI);
            viewPager.removeOnPageChangeListener(c10uvLLLI);
        }
        PostTabFragment2 postTabFragment2LIZIZ = this.LIZIZ.LIZIZ();
        if (postTabFragment2LIZIZ != null) {
            C788130Up6.LIZ.getClass();
            InterfaceC19509511Ek interfaceC19509511Ek = (InterfaceC19509511Ek) C788130Up6.LJFF(InterfaceC19509511Ek.class, postTabFragment2LIZIZ);
            if (interfaceC19509511Ek != null) {
                interfaceC19509511Ek.X01();
            }
        }
        ViewGroup rootView = this.LIZ.getRootView();
        if (rootView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(rootView, this.LIZJ);
        }
    }

    public final void LJII() {
        AbsGuideFillFlowManager absGuideFillFlowManagerLIZIZ = ((InterfaceC1327330kXI) this.LJIIJJI.getValue()).LIZIZ();
        FragmentManager fragmentManagerLIZ = this.LIZIZ.LIZ();
        Intrinsics.checkNotNull(fragmentManagerLIZ);
        absGuideFillFlowManagerLIZIZ.LJII(fragmentManagerLIZ, AFLambdaS396S0000000_38.get$arr$(417));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("card_type", "nickname");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_task_card_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide", "com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide", "clickNickNameCell", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<X.C11EY> LJIIJJI() {
        /*
            r9 = this;
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r8 = r0.getCurUser()
            java.lang.String r0 = "getCurUser(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r0)
            X.11Ei r0 = r9.LIZIZ
            androidx.fragment.app.FragmentManager r0 = r0.LIZ()
            r4 = 0
            r1 = 0
            if (r0 == 0) goto L75
            X.11Ei r0 = r9.LIZIZ
            android.content.Context r0 = r0.getContext()
            boolean r0 = X.C10M9.LIZ(r0, r8, r4)
            if (r0 != 0) goto L75
            boolean r0 = r8.nicknameUpdateReminder()
            if (r0 == 0) goto L4f
            X.11EY r7 = new X.11EY
            com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabTaskCardConfig r0 = com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabEmptyTaskGuideExp.LIZ()
            if (r0 == 0) goto Le1
            com.ss.android.ugc.aweme.profile.experiment.CardTitleConfig r6 = r0.getNameCardConfig()
        L3a:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            Y.ACListenerS40S0100000_2 r5 = new Y.ACListenerS40S0100000_2
            r0 = 3515(0xdbb, float:4.926E-42)
            r5.<init>(r9, r0)
            java.lang.String r2 = "nickname"
            r0 = 2131242475(0x7f082deb, float:1.8101343E38)
            r7.<init>(r2, r0, r6, r5)
            r3.add(r7)
        L4f:
            boolean r0 = r8.avatarUpdateReminder()
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabTaskCardConfig r0 = com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabEmptyTaskGuideExp.LIZ()
            if (r0 == 0) goto L75
            com.ss.android.ugc.aweme.profile.experiment.CardTitleConfig r7 = r0.getAvatarCardConfig()
            if (r7 == 0) goto L75
            X.11EY r6 = new X.11EY
            Y.ACListenerS40S0100000_2 r5 = new Y.ACListenerS40S0100000_2
            r0 = 3516(0xdbc, float:4.927E-42)
            r5.<init>(r9, r0)
            java.lang.String r2 = "head"
            r0 = 2131242492(0x7f082dfc, float:1.8101377E38)
            r6.<init>(r2, r0, r7, r5)
            r3.add(r6)
        L75:
            X.11Ei r0 = r9.LIZIZ
            com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2 r0 = r0.LIZIZ()
            X.10Sh r2 = X.C19287610Rb.LIZIZ(r0)
            if (r2 == 0) goto Lb5
            java.lang.Class<com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesRichExt> r0 = com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesRichExt.class
            X.10TV r0 = r2.LIZIZ(r0)
            com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesRichExt r0 = (com.ss.android.ugc.aweme.profile.panda.PandaCardEntriesRichExt) r0
            if (r0 == 0) goto Lb5
            boolean r2 = r0.LJJLJ()
            r0 = 1
            if (r2 != r0) goto Lb5
        L92:
            X.11ET r0 = r9.LJIIL
            if (r0 != 0) goto Lae
        L96:
            X.11EY r5 = new X.11EY
            com.ss.android.ugc.aweme.profile.experiment.CardTitleConfig r4 = r9.LJIIIZ(r4)
            Y.ACListenerS40S0100000_2 r2 = new Y.ACListenerS40S0100000_2
            r0 = 3517(0xdbd, float:4.928E-42)
            r2.<init>(r9, r0)
            java.lang.String r1 = "publish"
            r0 = 2131241599(0x7f082a7f, float:1.8099566E38)
            r5.<init>(r1, r0, r4, r2)
            r3.add(r5)
        Lae:
            int r0 = r3.size()
            r9.LJIILIIL = r0
            return r3
        Lb5:
            com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel$Companion r2 = com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel.Companion
            X.11Ei r0 = r9.LIZIZ
            com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2 r0 = r0.LIZIZ()
            r2.getClass()
            com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel r0 = com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel.Companion.LIZ(r0)
            if (r0 == 0) goto Ldc
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            java.lang.String r2 = r0.getCurUserId()
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel$StripePosition> r0 = com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel.stripePositionMap
            java.lang.Object r0 = r0.get(r2)
            if (r0 == 0) goto Ldc
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel$StripePosition> r0 = com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel.stripePositionMap
            java.lang.Object r1 = r0.get(r2)
        Ldc:
            com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel$StripePosition r0 = com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel.StripePosition.MOVE_UP_UNDER_CARD
            if (r1 != r0) goto L96
            goto L92
        Le1:
            r6 = r1
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide.LJIIJJI():java.util.List");
    }

    public final void LJI() {
        String str;
        Activity activityLIZ;
        FragmentActivity fragmentActivity;
        Lifecycle lifecycle;
        boolean zAvatarUpdateReminder = AccountProxyService.userService().getCurUser().avatarUpdateReminder();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("enter_method", "homepage_task_card");
        if (zAvatarUpdateReminder) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        eventMapBuilderNewBuilder.appendParam("is_first_replace", str);
        C0L4L.LIZ(eventMapBuilderNewBuilder);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("replace_profile_info", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.relation.avatar.logic.AvatarMobHelper", "com.ss.android.ugc.aweme.social.relation.avatar.logic.AvatarMobHelper", "mobReplaceProfileInfoByAvatar", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
        if (AccountProxyService.userService().getCurUser().avatarUpdateReminder()) {
            Context context = this.LIZIZ.getContext();
            if (context != null) {
                activityLIZ = C0WV8.LIZ(context);
            } else {
                activityLIZ = null;
            }
            if (activityLIZ instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) activityLIZ;
            } else {
                fragmentActivity = null;
            }
            if (this.LJIJ == null && fragmentActivity != null) {
                this.LJIJ = new C19499111Ak(fragmentActivity);
            }
            C19499111Ak c19499111Ak = this.LJIJ;
            if (c19499111Ak != null) {
                c19499111Ak.e = fragmentActivity;
                if (!c19499111Ak.f) {
                    c19499111Ak.f = true;
                    LifecycleOwner lifecycleOwner = c19499111Ak.a;
                    if (lifecycleOwner != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                        lifecycle.addObserver(c19499111Ak);
                    }
                }
                if (fragmentActivity != null && c19499111Ak.d == null) {
                    AvatarPresenter avatarPresenter = new AvatarPresenter();
                    avatarPresenter.setMobInfo(c19499111Ak.b, c19499111Ak.c);
                    c19499111Ak.d = avatarPresenter;
                    avatarPresenter.bindView(c19499111Ak.g);
                    AvatarPresenter avatarPresenter2 = c19499111Ak.d;
                    if (avatarPresenter2 != null) {
                        avatarPresenter2.initHeadUploadHelper(fragmentActivity, null);
                    }
                }
                C539650KzI c539650KzI = new C539650KzI(11, fragmentActivity, null, null);
                c539650KzI.LJI = true;
                c539650KzI.LJII = c19499111Ak.a;
                c539650KzI.LJ = c19499111Ak.b;
                c539650KzI.LJFF = c19499111Ak.c;
                AvatarPresenter avatarPresenter3 = c19499111Ak.d;
                if (avatarPresenter3 != null) {
                    avatarPresenter3.startChangeAvatarWithCameraOpt(c539650KzI);
                }
            }
        } else {
            FragmentManager fragmentManagerLIZ = this.LIZIZ.LIZ();
            if (fragmentManagerLIZ != null) {
                ((InterfaceC1327330kXI) this.LJIIJ.getValue()).LIZIZ().LJII(fragmentManagerLIZ, AFLambdaS396S0000000_38.get$arr$(417));
            }
        }
        EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder2.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder2.appendParam("card_type", "head");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_task_card_click", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide", "com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide", "clickChangeAvatar", "()V", "0");
    }

    @Override // X.C10XJ
    public final void LJFF() throws Resources.NotFoundException {
        PandaMyRoot pandaMyRoot;
        boolean z;
        View view = this.LIZJ;
        if (view == null) {
            View view2 = null;
            InterfaceC291660BOn interfaceC291660BOn = null;
            view2 = null;
            view2 = null;
            if (this.LIZIZ.getContext() != null) {
                if (ProfileUserInfoTaskHorizontalCardExp.LIZ()) {
                    Context context = this.LIZIZ.getContext();
                    if (context != null) {
                        C291650BOm c291650BOm = new C291650BOm(context);
                        C10UV c10uvLLLI = this.LIZIZ.LLLI();
                        if (c10uvLLLI instanceof InterfaceC291660BOn) {
                            interfaceC291660BOn = (InterfaceC291660BOn) c10uvLLLI;
                        }
                        c291650BOm.c = interfaceC291660BOn;
                        this.LJFF = c291650BOm;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c291650BOm, new ViewGroup.LayoutParams(-1, -2));
                        LJIILJJIL();
                    }
                    view2 = this.LJFF;
                } else {
                    ProfilePostTabTaskCardConfig profilePostTabTaskCardConfigLIZ = ProfilePostTabEmptyTaskGuideExp.LIZ();
                    if (profilePostTabTaskCardConfigLIZ != null && profilePostTabTaskCardConfigLIZ.getTaskCardStyle() == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        List data = CollectionsKt__CollectionsJVMKt.shuffled(LJIIJJI());
                        Intrinsics.checkNotNullParameter(data, "data");
                        if (this.LIZIZ.getContext() != null) {
                            Context context2 = this.LIZIZ.getContext();
                            Intrinsics.checkNotNull(context2);
                            if (this.LIZLLL == null) {
                                LayoutInflater layoutInflaterFrom = LayoutInflater.from(context2);
                                Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                                C11EW c11ew = new C11EW(context2, layoutInflaterFrom);
                                this.LJIIIIZZ = c11ew;
                                ViewPager viewPager = new ViewPager(context2);
                                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, DuxUnitExtensionKt.dp2px(168));
                                marginLayoutParams.topMargin = DuxUnitExtensionKt.dp2px(12);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewPager, marginLayoutParams);
                                viewPager.setAdapter(c11ew);
                                viewPager.setPageMargin(DuxUnitExtensionKt.dp2px(8));
                                viewPager.setPadding(DuxUnitExtensionKt.dp2px(16), 0, DuxUnitExtensionKt.dp2px(16), 0);
                                viewPager.setClipToPadding(false);
                                this.LJII = viewPager;
                                ((ArrayList) c11ew.a).clear();
                                ((ArrayList) c11ew.a).addAll(data);
                                c11ew.notifyDataSetChanged();
                                DuxCarouselIndicator duxCarouselIndicator = new DuxCarouselIndicator(context2, null, 14);
                                ViewGroup.MarginLayoutParams marginLayoutParams2 = new ViewGroup.MarginLayoutParams(-2, -2);
                                marginLayoutParams2.topMargin = DuxUnitExtensionKt.dp2px(10);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxCarouselIndicator, marginLayoutParams2);
                                duxCarouselIndicator.setViewPager(viewPager, c11ew.getCount());
                                duxCarouselIndicator.setDotsColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.BGInput));
                                duxCarouselIndicator.setSelectedDotColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context2, R.color.__res_0x7f060187));
                                this.LJIIIZ = duxCarouselIndicator;
                                LinearLayout linearLayout = new LinearLayout(context2);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new ViewGroup.LayoutParams(-1, -2));
                                linearLayout.setOrientation(1);
                                linearLayout.setGravity(1);
                                linearLayout.addView(viewPager);
                                linearLayout.addView(duxCarouselIndicator);
                                this.LIZLLL = linearLayout;
                                C10UV c10uvLLLI2 = this.LIZIZ.LLLI();
                                if (c10uvLLLI2 != null) {
                                    viewPager.addOnPageChangeListener(c10uvLLLI2);
                                    c10uvLLLI2.setConflictScrollableView(viewPager);
                                }
                                Iterator it = data.iterator();
                                while (it.hasNext()) {
                                    LJIILIIL((C11EY) it.next());
                                }
                            }
                        }
                        view2 = this.LIZLLL;
                    } else {
                        ProfilePostTabTaskCardConfig profilePostTabTaskCardConfigLIZ2 = ProfilePostTabEmptyTaskGuideExp.LIZ();
                        if (profilePostTabTaskCardConfigLIZ2 != null && profilePostTabTaskCardConfigLIZ2.getTaskCardStyle() == 2) {
                            List<C11EY> listLJIIJJI = LJIIJJI();
                            Context context3 = this.LIZIZ.getContext();
                            if (context3 != null) {
                                if (this.LJ == null) {
                                    LinearLayout linearLayout2 = new LinearLayout(context3);
                                    ViewGroup.MarginLayoutParams marginLayoutParams3 = new ViewGroup.MarginLayoutParams(-2, -2);
                                    marginLayoutParams3.topMargin = DuxUnitExtensionKt.dp2px(12);
                                    marginLayoutParams3.setMarginStart(DuxUnitExtensionKt.dp2px(16));
                                    marginLayoutParams3.setMarginEnd(DuxUnitExtensionKt.dp2px(16));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout2, marginLayoutParams3);
                                    linearLayout2.setOrientation(1);
                                    linearLayout2.setPadding(0, DuxUnitExtensionKt.dp2px(10), 0, 0);
                                    this.LJ = linearLayout2;
                                }
                                LJIILL(listLJIIJJI, true);
                            }
                            view2 = this.LJ;
                        }
                    }
                }
            }
            this.LIZJ = view2;
            ViewGroup rootView = this.LIZ.getRootView();
            if (rootView != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(rootView, this.LIZJ);
            }
            ViewGroup rootView2 = this.LIZ.getRootView();
            if (rootView2 != null) {
                rootView2.addView(this.LIZJ);
            }
            View view3 = this.LIZJ;
            if (view3 != null) {
                LayoutParamExtensionsKt.setLayoutGravity(view3, 1);
            }
            C11ET c11etLJIIJ = LJIIJ();
            C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this.LIZIZ.LIZIZ());
            long jLongValue = 0;
            if (c19290810ShLIZIZ != null && (pandaMyRoot = (PandaMyRoot) c19290810ShLIZIZ.LIZIZ(PandaMyRoot.class)) != null) {
                ProfileTipActionType actionType = ProfileTipActionType.ACTION_SHOW;
                Intrinsics.checkNotNullParameter(actionType, "actionType");
                MyProfileGuideWidget myProfileGuideWidget = pandaMyRoot.x;
                if (myProfileGuideWidget != null) {
                    myProfileGuideWidget.LJIILLIIL(c11etLJIIJ, actionType, 0L);
                }
            }
            Long lLIZIZ = C11ER.LIZIZ(this.LIZIZ.LIZIZ());
            if (lLIZIZ != null) {
                jLongValue = lLIZIZ.longValue();
            }
            this.LJIILL = jLongValue;
            LJIIL(c11etLJIIJ, true);
            PandaLog.LIZLLL("PostTabEmptyTaskGuide", "first show");
            return;
        }
        LJIILLIIL(view);
    }

    public final void LJIILJJIL() {
        C19509011Ef c19509011Ef;
        List<? extends C19509011Ef> task;
        String strLIZJ;
        String strLIZJ2;
        String strLIZJ3;
        C291650BOm c291650BOm = this.LJFF;
        if (c291650BOm != null) {
            boolean z = false;
            final Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to("nickname", new ALambdaS922S0100000_38(this, 728)), TuplesKt.to("head", new ALambdaS922S0100000_38(this, 729)));
            User curUser = AccountProxyService.userService().getCurUser();
            Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
            C19509711Em c19509711Em = this.LJI;
            Function1<String, Function1<? super View, ? extends Unit>> function1 = new Function1<String, Function1<? super View, ? extends Unit>>() { // from class: com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide$getTaskConfigV2$tasks$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Function1<? super View, ? extends Unit> invoke(String str) {
                    String it = str;
                    Intrinsics.checkNotNullParameter(it, "it");
                    return mapMapOf.get(it);
                }
            };
            c19509711Em.getClass();
            List<C19508511Ea> listLIZLLL = ProfileUserTaskHorizonCardSettings.LIZ().LIZLLL();
            if (listLIZLLL == null) {
                task = CollectionsKt__CollectionsKt.emptyList();
            } else {
                List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C11EZ[]{new C11EZ() { // from class: X.11Eh
                    public final String LIZIZ = "nickname";

                    @Override // X.InterfaceC19509611El
                    public final void LIZIZ(C19510111Eq param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // X.InterfaceC19509611El
                    public final String getTaskType() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC19509611El
                    public final boolean LIZ(C19510311Es param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        User user = param.LIZ;
                        if (user != null && user.nicknameUpdateReminder()) {
                            return true;
                        }
                        return false;
                    }
                }, new C11EZ() { // from class: X.11Eg
                    public final String LIZIZ = "head";

                    @Override // X.InterfaceC19509611El
                    public final void LIZIZ(C19510111Eq param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // X.InterfaceC19509611El
                    public final String getTaskType() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC19509611El
                    public final boolean LIZ(C19510311Es param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        User user = param.LIZ;
                        if (user != null && user.avatarUpdateReminder()) {
                            return true;
                        }
                        return false;
                    }
                }, new C11EZ() { // from class: X.11En
                    public final String LIZIZ = "publish";

                    @Override // X.InterfaceC19509611El
                    public final boolean LIZ(C19510311Es param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                        return true;
                    }

                    @Override // X.InterfaceC19509611El
                    public final void LIZIZ(C19510111Eq param) {
                        Intrinsics.checkNotNullParameter(param, "param");
                    }

                    @Override // X.C11EZ, X.InterfaceC19509611El
                    public final boolean LIZJ() {
                        return true;
                    }

                    @Override // X.InterfaceC19509611El
                    public final String getTaskType() {
                        return this.LIZIZ;
                    }
                }, new C11EZ() { // from class: X.11EX
                    public final String LIZIZ = "bio";

                    @Override // X.InterfaceC19509611El
                    public final String getTaskType() {
                        return this.LIZIZ;
                    }

                    @Override // X.InterfaceC19509611El
                    public final boolean LIZ(C19510311Es param) {
                        boolean z2;
                        String enterpriseVerifyReason;
                        Intrinsics.checkNotNullParameter(param, "param");
                        User user = param.LIZ;
                        boolean z3 = !C10RI.LJJIIJZLJL(user);
                        String enterpriseVerifyReason2 = null;
                        if (user != null && (enterpriseVerifyReason = user.getEnterpriseVerifyReason()) != null && enterpriseVerifyReason.length() != 0) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        boolean z4 = !z2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isNotSupport:");
                        sb.append(z3);
                        sb.append(", reason:");
                        if (user != null) {
                            enterpriseVerifyReason2 = user.getEnterpriseVerifyReason();
                        }
                        sb.append(enterpriseVerifyReason2);
                        RelationLog.i("profile_task", StringBuilderCache.release(sb));
                        if (user != null) {
                            String signature = user.getSignature();
                            if (signature == null || signature.length() == 0) {
                                List<TextExtraStruct> signatureExtraList = user.getSignatureExtraList();
                                if ((signatureExtraList == null || signatureExtraList.isEmpty()) && !z3 && !z4) {
                                    return true;
                                }
                                return false;
                            }
                            return false;
                        }
                        return false;
                    }

                    @Override // X.InterfaceC19509611El
                    public final void LIZIZ(C19510111Eq param) {
                        Context context;
                        Intrinsics.checkNotNullParameter(param, "param");
                        Intrinsics.checkNotNullParameter(this, "infoTask");
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                        eventMapBuilderNewBuilder.appendParam("card_type", this.LIZIZ);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_task_card_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.relation.userinfo.guide.data.UserInfoTaskManagerV2", "com.ss.android.ugc.aweme.social.relation.userinfo.guide.data.UserInfoTaskManagerV2$Companion", "mobTaskClick", "(Lcom/ss/android/ugc/aweme/social/relation/userinfo/guide/data/IUserInfoTask;)V", "0");
                        View view = param.LIZ;
                        if (view != null && (context = view.getContext()) != null) {
                            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "aweme://profile_edit_self_brief");
                            smartRouteBuildRoute.withParam("back_to_edit_profile", true);
                            smartRouteBuildRoute.withParam("signature_enter_method", "homepage_task_card");
                            smartRouteBuildRoute.open();
                        }
                    }
                }});
                LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(listListOf, 10)), 16));
                for (Object obj : listListOf) {
                    linkedHashMap.put(((InterfaceC19509611El) obj).getTaskType(), obj);
                }
                ArrayList arrayList = new ArrayList();
                Iterator<T> it = listLIZLLL.iterator();
                while (it.hasNext()) {
                    InterfaceC19509611El interfaceC19509611El = (InterfaceC19509611El) linkedHashMap.get(((C19508511Ea) it.next()).LJ());
                    C19510311Es c19510311Es = new C19510311Es(curUser);
                    if (interfaceC19509611El != null && interfaceC19509611El.LIZ(c19510311Es)) {
                        arrayList.add(interfaceC19509611El);
                    }
                }
                ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    final InterfaceC19509611El interfaceC19509611El2 = (InterfaceC19509611El) it2.next();
                    final Function1<? super View, ? extends Unit> function1Invoke = function1.invoke(interfaceC19509611El2.getTaskType());
                    if (function1Invoke != null) {
                        c19509011Ef = new C19509011Ef(interfaceC19509611El2) { // from class: X.11Ed
                            @Override // X.C19509011Ef, X.InterfaceC19509611El
                            public final void LIZIZ(C19510111Eq param) {
                                Intrinsics.checkNotNullParameter(param, "param");
                                function1Invoke.invoke(param.LIZ);
                            }
                        };
                    } else {
                        c19509011Ef = new C19509011Ef(interfaceC19509611El2);
                    }
                    arrayList2.add(c19509011Ef);
                }
                int iLIZIZ = ProfileUserTaskHorizonCardSettings.LIZ().LIZIZ();
                int size = arrayList2.size();
                task = arrayList2;
                if (size > iLIZIZ) {
                    task = CollectionsKt___CollectionsKt.slice((List) arrayList2, RangesKt___RangesKt.until(0, iLIZIZ));
                }
            }
            C19509711Em c19509711Em2 = this.LJI;
            c19509711Em2.getClass();
            Intrinsics.checkNotNullParameter(task, "task");
            for (InterfaceC19509611El interfaceC19509611El3 : task) {
                if (!c19509711Em2.LIZ.contains(interfaceC19509611El3.getTaskType())) {
                    c19509711Em2.LIZ.add(interfaceC19509611El3.getTaskType());
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
                    eventMapBuilderNewBuilder.appendParam("card_type", interfaceC19509611El3.getTaskType());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_task_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.relation.userinfo.guide.data.UserInfoTaskManagerV2", "com.ss.android.ugc.aweme.social.relation.userinfo.guide.data.UserInfoTaskManagerV2", "mobCardShow", "(Ljava/util/List;)V", "0");
                }
            }
            CardTitleConfig postConfig = LJIIIZ(true);
            C19509711Em c19509711Em3 = this.LJI;
            final ALambdaS922S0100000_38 aLambdaS922S0100000_38 = new ALambdaS922S0100000_38(this, 727);
            c19509711Em3.getClass();
            Intrinsics.checkNotNullParameter(postConfig, "postConfig");
            Iterator<? extends C19509011Ef> it3 = task.iterator();
            int i = 0;
            while (true) {
                if (it3.hasNext()) {
                    if (Intrinsics.areEqual(it3.next().getTaskType(), "publish")) {
                        break;
                    } else {
                        i++;
                    }
                } else {
                    i = -1;
                    break;
                }
            }
            final C19509011Ef c19509011Ef2 = (C19509011Ef) CollectionsKt___CollectionsKt.getOrNull(task, i);
            List<? extends C19509011Ef> list = task;
            list = task;
            if (i >= 0 && c19509011Ef2 != null) {
                final C19508511Ea displayConfig = c19509011Ef2.getDisplayConfig();
                String buttonText = postConfig.getButtonText();
                if (buttonText != null && buttonText.length() != 0) {
                    displayConfig.LJI(postConfig.getButtonText());
                }
                String mainTitle = postConfig.getMainTitle();
                if (mainTitle != null && mainTitle.length() != 0) {
                    displayConfig.LJIIJ(postConfig.getMainTitle());
                }
                String subTitle = postConfig.getSubTitle();
                if (subTitle != null && subTitle.length() != 0) {
                    displayConfig.LJIIIZ(postConfig.getSubTitle());
                }
                UrlModel iconUrl = postConfig.getIconUrl();
                if (iconUrl != null && (strLIZJ = C2259911DQs.LIZJ(iconUrl)) != null && strLIZJ.length() != 0) {
                    UrlModel iconUrl2 = postConfig.getIconUrl();
                    String str = "";
                    if (iconUrl2 == null || (strLIZJ2 = C2259911DQs.LIZJ(iconUrl2)) == null) {
                        strLIZJ2 = "";
                    }
                    displayConfig.LJII(strLIZJ2);
                    UrlModel iconUrl3 = postConfig.getIconUrl();
                    if (iconUrl3 != null && (strLIZJ3 = C2259911DQs.LIZJ(iconUrl3)) != null) {
                        str = strLIZJ3;
                    }
                    displayConfig.LJIIIIZZ(str);
                }
                C19509011Ef c19509011Ef3 = new C19509011Ef(displayConfig, c19509011Ef2, aLambdaS922S0100000_38) { // from class: X.11Ec
                    public final C19508511Ea LIZJ;
                    public final /* synthetic */ Function1<Boolean, Unit> LIZLLL;

                    @Override // X.C19509011Ef, X.InterfaceC19509611El
                    public final C19508511Ea getDisplayConfig() {
                        return this.LIZJ;
                    }

                    @Override // X.C19509011Ef, X.InterfaceC19509611El
                    public final void LIZIZ(C19510111Eq param) {
                        boolean z2;
                        Intrinsics.checkNotNullParameter(param, "param");
                        Function1<Boolean, Unit> function12 = this.LIZLLL;
                        if (param.LIZIZ == 0) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        function12.invoke(Boolean.valueOf(z2));
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(c19509011Ef2);
                        this.LIZLLL = aLambdaS922S0100000_38;
                        this.LIZJ = displayConfig;
                    }
                };
                if (postConfig.getIconUrl() != null) {
                    z = true;
                }
                c19509011Ef3.LIZIZ = z;
                List<? extends C19509011Ef> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) task);
                mutableList.set(i, c19509011Ef3);
                list = mutableList;
            }
            c291650BOm.setTaskList(list);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PostTabEmptyTaskGuide(InterfaceC19509311Ei provider) {
        super(provider);
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZIZ = provider;
        this.LJI = new C19509711Em();
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 605));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 606));
        this.LJIILJJIL = true;
    }

    public final void LJIILIIL(C11EY c11ey) {
        C11ET c11et;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("card_type", c11ey.LIZ);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_task_card_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide", "com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide", "mobTaskCardShow", "(Lcom/ss/android/ugc/aweme/profile/tab/util/TaskConfig;)V", "0");
        if (Intrinsics.areEqual(c11ey.LIZ, "publish") && (c11et = this.LJIIL) != null) {
            C11EU.LJII(C11EU.LIZ, c11et, true, null, this.LJIILIIL, 4);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIIIZZ(boolean z) {
        String strLJIIL;
        String strLIZ;
        String str;
        String strLJIIJJI;
        Object value = ProfileEmptyGuidePublishSchemaSettings.LIZ.getValue();
        String strLJIIJJI2 = null;
        if (z) {
            String[] strArr = new String[3];
            C11ET c11et = this.LJIIL;
            if (c11et != null) {
                strLJIIJJI = c11et.LJIIJJI();
            } else {
                strLJIIJJI = null;
            }
            strArr[0] = strLJIIJJI;
            C11ET c11et2 = this.LJIIL;
            if (c11et2 != null) {
                strLJIIJJI2 = c11et2.LJIIL();
            }
            strArr[1] = strLJIIJJI2;
            strArr[2] = value;
            strLIZ = C19295510Uc.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) strArr));
        } else {
            String[] strArr2 = new String[3];
            C11ET c11et3 = this.LJIIL;
            if (c11et3 != null) {
                strLJIIL = c11et3.LJIIL();
            } else {
                strLJIIL = null;
            }
            strArr2[0] = strLJIIL;
            C11ET c11et4 = this.LJIIL;
            if (c11et4 != null) {
                strLJIIJJI2 = c11et4.LJIIJJI();
            }
            strArr2[1] = strLJIIJJI2;
            strArr2[2] = value;
            strLIZ = C19295510Uc.LIZ(CollectionsKt__CollectionsKt.listOf((Object[]) strArr2));
        }
        SmartRouter.buildRoute(this.LIZIZ.getContext(), strLIZ).open();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
        eventMapBuilderNewBuilder.appendParam("card_type", "publish");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_task_card_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide", "com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide", "clickPublishCell", "(Z)V", "0");
        C11ET c11et5 = this.LJIIL;
        if (c11et5 != null) {
            C11EU c11eu = C11EU.LIZ;
            if (z) {
                str = "btn";
            } else {
                str = "icon";
            }
            C11EU.LJI(c11eu, c11et5, str, strLIZ, true, null, this.LJIILIIL, 16);
        }
        PostTabFragment2 postTabFragment2LIZIZ = this.LIZIZ.LIZIZ();
        if (postTabFragment2LIZIZ != null) {
            postTabFragment2LIZIZ.KV().eV(8, LJIIJ());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:83:0x0157  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.profile.experiment.CardTitleConfig LJIIIZ(boolean r12) {
        /*
            Method dump skipped, instructions count: 415
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide.LJIIIZ(boolean):com.ss.android.ugc.aweme.profile.experiment.CardTitleConfig");
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILLIIL(android.view.View r10) {
        /*
            Method dump skipped, instructions count: 496
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide.LJIILLIIL(android.view.View):void");
    }

    public final void LJIIL(C11ET c11et, boolean z) {
        C11ET c11etLJIIJ;
        String strLJFF;
        JSONObject jSONObjectLJJIIJZLJL;
        PandaMyRoot pandaMyRoot;
        MyProfileGuideWidget myProfileGuideWidget;
        MyProfileGuideViewModel myProfileGuideViewModelLJI;
        MyPandaFragment myPandaFragment;
        PandaMyRoot pandaMyRoot2;
        MyProfileGuideWidget myProfileGuideWidget2;
        PandaMyRoot pandaMyRoot3;
        if (!this.LJIIZILJ && c11et != null && Intrinsics.areEqual(c11et.LJIIIZ(), Boolean.TRUE) && (c11etLJIIJ = LJIIJ()) != null && (strLJFF = c11etLJIIJ.LJFF()) != null && (jSONObjectLJJIIJZLJL = CommonUtilsKt.LJJIIJZLJL(strLJFF)) != null) {
            MyProfileGuideWidget myProfileGuideWidget3 = null;
            if (z) {
                String strOptString = jSONObjectLJJIIJZLJL.optString("homepage_publish_guide_id");
                String strOptString2 = jSONObjectLJJIIJZLJL.optString("homepage_publish_guide_type");
                Lazy<Keva> lazy = ProfileTipManager.LIZLLL;
                C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this.LIZIZ.LIZIZ());
                if (c19290810ShLIZIZ != null && (pandaMyRoot3 = (PandaMyRoot) c19290810ShLIZIZ.LIZIZ(PandaMyRoot.class)) != null) {
                    myProfileGuideWidget2 = pandaMyRoot3.x;
                } else {
                    myProfileGuideWidget2 = null;
                }
                Intrinsics.checkNotNull(strOptString);
                Intrinsics.checkNotNull(strOptString2);
                C11EO.LIZ(myProfileGuideWidget2, strOptString, strOptString2);
            }
            C19290810Sh c19290810ShLIZIZ2 = C19287610Rb.LIZIZ(this.LIZIZ.LIZIZ());
            if (c19290810ShLIZIZ2 != null && (pandaMyRoot2 = (PandaMyRoot) c19290810ShLIZIZ2.LIZIZ(PandaMyRoot.class)) != null) {
                myProfileGuideWidget3 = pandaMyRoot2.x;
            }
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 731), BuildConfig.VERSION_CODE));
            C19290810Sh c19290810ShLIZIZ3 = C19287610Rb.LIZIZ(this.LIZIZ.LIZIZ());
            if (c19290810ShLIZIZ3 != null && (myPandaFragment = c19290810ShLIZIZ3.c) != null) {
                ((PandaEventViewModel) C851710XMo.LIZIZ(ViewModelProvider.Companion, myPandaFragment).get(Reflection.getOrCreateKotlinClass(PandaEventViewModel.class))).a.observe(myPandaFragment.getViewLifecycleOwner(), new C1313904yM(new ALambdaS511S0200000_38(this, myProfileGuideWidget3, 119)));
                this.LJIIZILJ = true;
            }
            C19290810Sh c19290810ShLIZIZ4 = C19287610Rb.LIZIZ(this.LIZIZ.LIZIZ());
            if (c19290810ShLIZIZ4 != null && (pandaMyRoot = (PandaMyRoot) c19290810ShLIZIZ4.LIZIZ(PandaMyRoot.class)) != null && (myProfileGuideWidget = pandaMyRoot.x) != null && (myProfileGuideViewModelLJI = myProfileGuideWidget.LJI()) != null) {
                myProfileGuideViewModelLJI.Yk1(new ALambdaS922S0100000_38(this, 730));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01a3  */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v2 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILL(java.util.List<X.C11EY> r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 936
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.util.PostTabEmptyTaskGuide.LJIILL(java.util.List, boolean):void");
    }
}
