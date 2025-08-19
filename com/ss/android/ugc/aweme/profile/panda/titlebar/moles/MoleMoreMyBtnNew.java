package com.ss.android.ugc.aweme.profile.panda.titlebar.moles;

import X.C0XOL;
import X.C0XPH;
import X.C0XT3;
import X.C0XTA;
import X.C0XUX;
import X.C0XUZ;
import X.C0XVC;
import X.C0XVK;
import X.C0XVL;
import X.C0XVN;
import X.C0XZ1;
import X.C1065250dia;
import X.C1CI9;
import X.C5693023s;
import X.C788130Up6;
import X.C817760Vvn;
import X.C851220XKr;
import X.C853280XSp;
import X.InterfaceC852270XOs;
import X.InterfaceC852400XPf;
import X.InterfaceC853680XUd;
import X.InterfaceC853710XUg;
import Y.ATListenerS626S0100000_20;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.profile.event.PopWindowVM;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes14.dex */
public final class MoleMoreMyBtnNew extends C0XZ1 implements InterfaceC852400XPf {
    public C0XVK e;
    public InterfaceC853680XUd i;
    public InterfaceC853710XUg j;
    public boolean k;
    public boolean l;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 628));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 626));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 627));

    /* renamed from: m, reason: collision with root package name */
    public float f11840m = TypedValue.applyDimension(1, 8, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());

    @Override // X.InterfaceC852400XPf
    public final void consumeCaption(int i) {
    }

    @Override // X.InterfaceC852400XPf
    public final View getShowingBadgeView() {
        return null;
    }

    @Override // X.InterfaceC852400XPf
    public final boolean hasCaptionShowing() {
        return false;
    }

    @Override // X.InterfaceC852400XPf
    public final boolean hasEntryAnimShowing() {
        return false;
    }

    @Override // X.InterfaceC852400XPf
    public final void hideCaption(String str, String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
    }

    @Override // X.InterfaceC852400XPf
    public final boolean removePendantView(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return false;
    }

    @Override // X.InterfaceC852400XPf
    public final void showBubble(String businessId, String text, IHomePageBubbleListener iHomePageBubbleListener, C853280XSp c853280XSp) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // X.InterfaceC852400XPf
    public final void showCaption(String componentId, C0XUZ sideBarCaptionConfig, C0XUX c0xux, C853280XSp c853280XSp) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(sideBarCaptionConfig, "sideBarCaptionConfig");
    }

    @Override // X.InterfaceC852400XPf
    public final void showEntryAnim(C0XTA config, InterfaceC852270XOs interfaceC852270XOs) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC852400XPf
    public final boolean showPendantView(String businessId, View newPendantView, String pendantType, String realBusinessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(newPendantView, "newPendantView");
        Intrinsics.checkNotNullParameter(pendantType, "pendantType");
        Intrinsics.checkNotNullParameter(realBusinessId, "realBusinessId");
        return false;
    }

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.MORE_BTN;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.InterfaceC852400XPf
    public final View getBubbleAnchorView() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        return LJIILL();
    }

    @Override // X.InterfaceC852400XPf
    public final boolean hasAnyDotTipShowing() {
        C0XVK c0xvk = this.e;
        if (c0xvk == null || c0xvk.getDotVisibility() != 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC852400XPf
    public final int getShowingBadgeType() {
        C0XVK c0xvk;
        C0XVK c0xvk2 = this.e;
        if (c0xvk2 == null || c0xvk2.getDotVisibility() != 0 || (c0xvk = this.e) == null) {
            return 0;
        }
        return c0xvk.getDotMode();
    }

    @Override // X.InterfaceC852400XPf
    public final int getBadgeCount() {
        C0XVK c0xvk;
        C0XVK c0xvk2;
        String dotContent;
        Integer intOrNull;
        C0XVK c0xvk3 = this.e;
        if (c0xvk3 == null || c0xvk3.getDotVisibility() != 0 || (c0xvk = this.e) == null || c0xvk.getDotMode() != 2 || (c0xvk2 = this.e) == null || (dotContent = c0xvk2.getDotContent()) == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(dotContent)) == null) {
            return 0;
        }
        return intOrNull.intValue();
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        Drawable drawable = (Drawable) this.h.getValue();
        C0XVL c0xvl = new C0XVL(fragmentActivityLIZJ);
        c0xvl.LIZIZ = "full_icon";
        c0xvl.LIZLLL = drawable;
        c0xvl.LJI = LJIILJJIL();
        C0XVK c0xvkLIZ = c0xvl.LIZ();
        this.e = c0xvkLIZ;
        c0xvkLIZ.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f1186ac));
        this.f11840m = ViewConfiguration.get(fragmentActivityLIZJ).getScaledTouchSlop();
        C0XVK c0xvk = this.e;
        if (c0xvk != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, c0xvk, new ALambdaS904S0100000_20(this, 281));
        }
        if (HomeSideBarServiceProxy.INSTANCE.isSideBarPreFetchExpOpen()) {
            C0XVK c0xvk2 = this.e;
            if (c0xvk2 != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c0xvk2, new ATListenerS626S0100000_20(this, 13));
                return;
            }
            return;
        }
        C0XVK c0xvk3 = this.e;
        if (c0xvk3 == null) {
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(c0xvk3, new ATListenerS626S0100000_20(this, 14));
    }

    @Override // X.C0XZ1
    public final void LJIJ() {
        FragmentActivity fragmentActivityLIZJ;
        HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManagerI31;
        C851220XKr c851220XKr = C851220XKr.LIZIZ;
        int iLJIILJJIL = c851220XKr.LJIILJJIL();
        if (iLJIILJJIL > 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            String str = C0XPH.LIZIZ;
            if (str.length() == 0) {
                str = "personal_homepage";
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("component_id", "navigation_panel");
            if (c851220XKr.LJIILLIIL()) {
                eventMapBuilderNewBuilder.appendParam("dot_type", "badge_number");
                eventMapBuilderNewBuilder.appendParam("dot_cnt", iLJIILJJIL);
            } else {
                eventMapBuilderNewBuilder.appendParam("dot_type", "badge_dot_default");
            }
            eventMapBuilderNewBuilder.appendParam("biz_id", "notification_module");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_red_dot_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleMoreMyBtnNew", "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleMoreMyBtnNew", "show", "()V", "0");
        }
        float f = 6;
        C1065250dia.LIZ(this.e, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
        if (!this.k && (fragmentActivityLIZJ = LIZJ()) != null) {
            C788130Up6.LIZ.getClass();
            C0XT3 c0xt3 = (C0XT3) C788130Up6.LJFF(C0XT3.class, fragmentActivityLIZJ);
            if (c0xt3 != null) {
                homeSideBarEntranceLogicManagerI31 = c0xt3.I31("homepage_profile");
            } else {
                homeSideBarEntranceLogicManagerI31 = null;
            }
            this.j = homeSideBarEntranceLogicManagerI31;
            if (homeSideBarEntranceLogicManagerI31 != null) {
                homeSideBarEntranceLogicManagerI31.LJJIIZI("homepage_profile", this);
            }
            InterfaceC853710XUg interfaceC853710XUg = this.j;
            if (interfaceC853710XUg != null) {
                interfaceC853710XUg.LIZJ("homepage_profile");
            }
            this.k = true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    public final void LJIJJLI(View view) {
        LiveData liveData;
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("click_more_setting");
        mobClickObtain.setLabelName("personal_homepage");
        MobClickHelper.onEvent(mobClickObtain);
        C0XPH.LIZ = "click";
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        InterfaceC853710XUg interfaceC853710XUg = this.j;
        if (interfaceC853710XUg != null) {
            interfaceC853710XUg.LIZLLL(view, "homepage_profile");
        }
        PopWindowVM popWindowVM = (PopWindowVM) this.f.getValue();
        if (popWindowVM != null && (liveData = (LiveData) popWindowVM.a.getValue()) != null) {
            LJIIIIZZ().LJIIL.getValue().getClass();
            liveData.setValue(false);
        }
        LJIIIIZZ().LIZ();
        C851220XKr.LIZIZ.LJIJJ();
        C5693023s.LIZ.LIZIZ(2);
    }

    @Override // X.InterfaceC852400XPf
    public final void hideDotTips(String businessId, int i) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        C0XVK c0xvk = this.e;
        if (c0xvk != null) {
            c0xvk.E1(false);
        }
    }

    public final void LJIJJ(String str, String str2) {
        String strRQ;
        C0XOL c0xol = C0XOL.LIZIZ;
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility == null || (strRQ = bottomTabAbility.rQ()) == null) {
            strRQ = "";
        }
        c0xol.LJIILIIL("homepage_profile", strRQ, str, str2, HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId());
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        int i = C0XVC.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2) {
                this.l = true;
                InterfaceC853710XUg interfaceC853710XUg = this.j;
                if (interfaceC853710XUg != null) {
                    interfaceC853710XUg.LJIIIZ("homepage_profile", this);
                }
                this.j = null;
                this.i = null;
                return;
            }
            return;
        }
        C0XVK c0xvk = this.e;
        if (c0xvk == null) {
            return;
        }
        c0xvk.setIconDrawable((Drawable) this.h.getValue());
    }

    @Override // X.C0XZ1
    public final void LJIIZILJ(float f, int i, int i2) {
        C0XVN.LIZ(i, f, this.e, (C1CI9) this.g.getValue(), (C1CI9) this.h.getValue());
    }

    public final boolean LJIL(View view, float f, float f2, float f3) {
        float f4 = -f3;
        if (f >= f4 && f2 >= f4 && f < (view.getRight() - view.getLeft()) + f3 && f2 < (view.getBottom() - view.getTop()) + f3) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    @Override // X.InterfaceC852400XPf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void showDotTips(java.lang.String r4, X.C853280XSp r5, X.C1021060cZJ r6, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r7) {
        /*
            r3 = this;
            java.lang.String r0 = "businessId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            X.0XVK r1 = r3.e
            if (r1 == 0) goto Ld
            r0 = 1
            r1.E1(r0)
        Ld:
            boolean r0 = r3.l
            r2 = 0
            if (r0 != 0) goto L2c
            X.0XUd r0 = r3.i
            if (r0 != 0) goto L22
            com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy r1 = com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy.INSTANCE
            androidx.fragment.app.FragmentActivity r0 = r3.LIZJ()
            X.0XUd r0 = r1.getSideBarOuterDotDataManager(r0)
            r3.i = r0
        L22:
            X.0XUd r0 = r3.i
            if (r0 == 0) goto L2c
            java.lang.String r1 = r0.oH0(r2)
            if (r1 != 0) goto L2e
        L2c:
            java.lang.String r1 = ""
        L2e:
            java.lang.String r0 = "badge_dot_default"
            r3.LJIJJ(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleMoreMyBtnNew.showDotTips(java.lang.String, X.0XSp, X.0cZJ, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x004f  */
    @Override // X.InterfaceC852400XPf
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateNumberDotTips(java.lang.String r4, int r5, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r6, X.C853280XSp r7, java.lang.Integer r8, X.C1021060cZJ r9, kotlin.jvm.functions.Function1<? super java.lang.Integer, kotlin.Unit> r10) {
        /*
            r3 = this;
            java.lang.String r0 = "businessId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            if (r5 > 0) goto L25
            X.0XVK r0 = r3.e
            r2 = 0
            if (r0 == 0) goto L24
            int r0 = r0.getDotVisibility()
            if (r0 != 0) goto L24
            X.0XVK r0 = r3.e
            if (r0 == 0) goto L24
            int r1 = r0.getDotMode()
            r0 = 2
            if (r1 != r0) goto L24
            X.0XVK r0 = r3.e
            if (r0 == 0) goto L24
            r0.setDotVisibility(r2)
        L24:
            return
        L25:
            X.0XVK r0 = r3.e
            if (r0 == 0) goto L30
            com.bytedance.dux.badge.DuxBadgeView r0 = r0.e
            if (r0 == 0) goto L30
            r0.LJJIFFI(r5)
        L30:
            boolean r0 = r3.l
            r2 = 0
            if (r0 != 0) goto L4f
            X.0XUd r0 = r3.i
            if (r0 != 0) goto L45
            com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy r1 = com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy.INSTANCE
            androidx.fragment.app.FragmentActivity r0 = r3.LIZJ()
            X.0XUd r0 = r1.getSideBarOuterDotDataManager(r0)
            r3.i = r0
        L45:
            X.0XUd r0 = r3.i
            if (r0 == 0) goto L4f
            java.lang.String r1 = r0.KY0(r2)
            if (r1 != 0) goto L51
        L4f:
            java.lang.String r1 = ""
        L51:
            java.lang.String r0 = "badge_number"
            r3.LJIJJ(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleMoreMyBtnNew.updateNumberDotTips(java.lang.String, int, kotlin.jvm.functions.Function1, X.0XSp, java.lang.Integer, X.0cZJ, kotlin.jvm.functions.Function1):void");
    }
}
