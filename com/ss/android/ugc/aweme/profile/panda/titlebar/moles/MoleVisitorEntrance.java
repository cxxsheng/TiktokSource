package com.ss.android.ugc.aweme.profile.panda.titlebar.moles;

import X.AnonymousClass1164;
import X.C098S;
import X.C0XVU;
import X.C0XZ1;
import X.C19270310Kk;
import X.C194969119o;
import X.C19512111Fk;
import android.view.View;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.popover.DuxPopover;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.profile.ui.view.UnClickableFrameLayout;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.social.profilevisitor.VisitorEntranceView;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MoleVisitorEntrance extends C0XZ1 {
    public UnClickableFrameLayout e;
    public VisitorEntranceView f;

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.VISITOR_ENTRANCE;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final void LJIJ() {
        VisitorEntranceView visitorEntranceView = this.f;
        if (visitorEntranceView != null) {
            visitorEntranceView.P1(LIZLLL());
        }
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        Boolean boolValueOf;
        User user;
        if ((!LJIILJJIL() || ((user = this.c) != null && user.getUserType() == 0)) && LJIILJJIL()) {
            if (this.f != null) {
                boolValueOf = Boolean.valueOf(C19270310Kk.LIZIZ.LJ());
            } else {
                boolValueOf = null;
            }
            if (C098S.LIZIZ(boolValueOf)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        int iLJIIZILJ;
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        VisitorEntranceView visitorEntranceView = new VisitorEntranceView(fragmentActivityLIZJ, null, 6, 0);
        this.f = visitorEntranceView;
        visitorEntranceView.setBeforeShow(new ALambdaS851S0100000_20(this, 632));
        UnClickableFrameLayout unClickableFrameLayout = new UnClickableFrameLayout(fragmentActivityLIZJ, null);
        this.e = unClickableFrameLayout;
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIIZILJ = ProfileLargeFontModeUtil.LIZ.LIZIZ(32, 2, 4);
        } else {
            ProfileLargeFontModeUtil.LIZ.getClass();
            iLJIIZILJ = ProfileLargeFontModeUtil.LJIIZILJ(32);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(unClickableFrameLayout, new LinearLayout.LayoutParams(-2, iLJIIZILJ));
        UnClickableFrameLayout unClickableFrameLayout2 = this.e;
        if (unClickableFrameLayout2 != null) {
            unClickableFrameLayout2.addView(this.f);
        }
        UnClickableFrameLayout unClickableFrameLayout3 = this.e;
        if (unClickableFrameLayout3 != null) {
            unClickableFrameLayout3.setBackgroundResource(R.drawable.__res_0x7f084f34);
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [T, kotlin.Unit] */
    @Override // X.C0XZ1
    public final void LJIILLIIL(PandaEventViewModel.PageVisibleChangedEvent event) {
        DuxPopover duxPopover;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!event.isVisible()) {
            VisitorEntranceView visitorEntranceView = this.f;
            if (visitorEntranceView != null) {
                DuxPopover duxPopover2 = visitorEntranceView.r;
                if (duxPopover2 != null && duxPopover2.isShowing() && (duxPopover = visitorEntranceView.r) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
                }
                visitorEntranceView.s = false;
                visitorEntranceView.f12712t = false;
                return;
            }
            return;
        }
        VisitorEntranceView visitorEntranceView2 = this.f;
        if (visitorEntranceView2 != null && C194969119o.LIZIZ.LIZ() && C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false) && visitorEntranceView2.getVisibility() == 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "personal_homepage");
            eventMapBuilderNewBuilder.appendParam("profile_visitor_num", visitorEntranceView2.e);
            eventMapBuilderNewBuilder.appendParam("profile_visitor_status", AnonymousClass1164.LIZIZ.LJJIFFI().LIZLLL() ? 1 : 0);
            eventMapBuilderNewBuilder.appendParam("notice_type", "number");
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_visitor_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.social.profilevisitor.VisitorEntranceView", "com.ss.android.ugc.aweme.social.profilevisitor.VisitorEntranceView", "mobShow", "()V", "0");
        }
        VisitorEntranceView visitorEntranceView3 = this.f;
        if (visitorEntranceView3 == null) {
            return;
        }
        visitorEntranceView3.f12712t = true;
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        VisitorEntranceView visitorEntranceView;
        User userLIZLLL;
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        if (!this.a) {
            return;
        }
        int i = C0XVU.LIZ[event.ordinal()];
        if (i != 1) {
            if (i == 2 && (visitorEntranceView = this.f) != null) {
                if (LJIILJJIL()) {
                    userLIZLLL = LIZLLL();
                } else {
                    userLIZLLL = this.c;
                }
                visitorEntranceView.P1(userLIZLLL);
                return;
            }
            return;
        }
        VisitorEntranceView visitorEntranceView2 = this.f;
        if (visitorEntranceView2 == null) {
            return;
        }
        visitorEntranceView2.P1(user);
    }
}
