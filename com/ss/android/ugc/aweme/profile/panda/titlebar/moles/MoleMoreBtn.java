package com.ss.android.ugc.aweme.profile.panda.titlebar.moles;

import X.AbstractC21633419ej;
import X.C0XPH;
import X.C0XVD;
import X.C0XVK;
import X.C0XVL;
import X.C0XVN;
import X.C0XZ1;
import X.C1065250dia;
import X.C1BQX;
import X.C1CI9;
import X.C5693023s;
import X.C817760Vvn;
import X.C851220XKr;
import X.C853610XTw;
import X.InterfaceC829820Wa9;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.gateway.TabRouteConfig;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.event.PopWindowVM;
import com.ss.android.ugc.aweme.profile.experiment.ProfileDotFixSetting;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.ProfileSideBarOuterEntryDotManager;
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

/* loaded from: classes14.dex */
public final class MoleMoreBtn extends C0XZ1 {
    public C0XVK e;
    public ProfileSideBarOuterEntryDotManager f;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 623));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 621));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 622));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 619));
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 620));
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 624));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f11839m = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 625));

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.MORE_BTN;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        if (!LJIILL() && LJIILJJIL()) {
            return false;
        }
        return true;
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        Drawable drawable;
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        if (LJIILJJIL()) {
            drawable = (Drawable) this.k.getValue();
        } else {
            drawable = (Drawable) this.f11839m.getValue();
        }
        C0XVL c0xvl = new C0XVL(fragmentActivityLIZJ);
        c0xvl.LIZIZ = "full_icon";
        c0xvl.LIZLLL = drawable;
        c0xvl.LJI = LJIILJJIL();
        C0XVK c0xvkLIZ = c0xvl.LIZ();
        this.e = c0xvkLIZ;
        c0xvkLIZ.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f1186ac));
        C0XVK c0xvk = this.e;
        if (c0xvk != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, c0xvk, new ALambdaS904S0100000_20(this, 280));
        }
        if (LJIILJJIL()) {
            HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
            if (homeSideBarServiceProxy.isHomeProfileSideBarExpOpen() && homeSideBarServiceProxy.disableEntranceBadgeShow("homepage_profile")) {
                C1BQX.LIZIZ.LIZLLL("MoleMoreBtn", "initDotHandler: disableEntranceBadgeShow");
                return;
            }
            if (this.f == null) {
                this.f = new ProfileSideBarOuterEntryDotManager(LIZJ(), LJI().LJIJJLI(), this.e);
            }
            ProfileSideBarOuterEntryDotManager profileSideBarOuterEntryDotManager = this.f;
            if (profileSideBarOuterEntryDotManager == null) {
                return;
            }
            profileSideBarOuterEntryDotManager.LIZ();
        }
    }

    @Override // X.C0XZ1
    public final void LJIJ() {
        if (LJIILJJIL()) {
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
                TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_red_dot_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleMoreBtn", "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleMoreBtn", "show", "()V", "0");
            }
            float f = 6;
            C1065250dia.LIZ(this.e, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
        }
    }

    /* JADX WARN: Type inference failed for: r0v18, types: [T, kotlin.Unit] */
    public final void LJIJJ(View view) {
        LiveData liveData;
        InterfaceC829820Wa9 homeSideBarAbility;
        MobClick mobClickObtain = MobClick.obtain();
        mobClickObtain.setEventName("click_more_setting");
        mobClickObtain.setLabelName("personal_homepage");
        MobClickHelper.onEvent(mobClickObtain);
        C0XPH.LIZ = "click";
        if (HomeSideBarServiceProxy.INSTANCE.isHomeProfileSideBarExpOpen() && (homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility()) != null) {
            homeSideBarAbility.setEnterMethod("click", false);
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        AbstractC21633419ej abstractC21633419ej = (AbstractC21633419ej) this.g.getValue();
        if (abstractC21633419ej != null) {
            abstractC21633419ej.Gl1("page_setting", new TabRouteConfig("on_click_for_mine", "click", "MoleMoreBtn_enterSetting", 0));
        }
        PopWindowVM popWindowVM = (PopWindowVM) this.h.getValue();
        if (popWindowVM != null && (liveData = (LiveData) popWindowVM.a.getValue()) != null) {
            LJIIIIZZ().LJIIL.getValue().getClass();
            liveData.setValue(false);
        }
        LJIIIIZZ().LIZ();
        C5693023s.LIZ.LIZIZ(2);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJJLI(boolean r13) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleMoreBtn.LJIJJLI(boolean):void");
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        Drawable drawable;
        C853610XTw c853610XTw;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        int i = C0XVD.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2 && LJIILJJIL()) {
                ProfileSideBarOuterEntryDotManager profileSideBarOuterEntryDotManager = this.f;
                if (profileSideBarOuterEntryDotManager != null && (c853610XTw = profileSideBarOuterEntryDotManager.LJ) != null && ProfileDotFixSetting.LIZIZ) {
                    ProfileDotManager.a.getClass();
                    ProfileDotManager.LLIIIZ("slideSetting", c853610XTw);
                    profileSideBarOuterEntryDotManager.LJ = null;
                }
                this.f = null;
                return;
            }
            return;
        }
        C0XVK c0xvk = this.e;
        if (c0xvk == null) {
            return;
        }
        if (LJIILJJIL()) {
            drawable = (Drawable) this.k.getValue();
        } else {
            drawable = (Drawable) this.f11839m.getValue();
        }
        c0xvk.setIconDrawable(drawable);
    }

    @Override // X.C0XZ1
    public final void LJIIZILJ(float f, int i, int i2) {
        if (LJIILJJIL()) {
            C0XVN.LIZ(i, f, this.e, (C1CI9) this.j.getValue(), (C1CI9) this.k.getValue());
        } else {
            C0XVN.LIZ(i, f, this.e, (C1CI9) this.l.getValue(), (C1CI9) this.f11839m.getValue());
        }
    }
}
