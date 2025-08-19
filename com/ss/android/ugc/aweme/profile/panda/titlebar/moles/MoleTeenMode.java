package com.ss.android.ugc.aweme.profile.panda.titlebar.moles;

import X.C0HHR;
import X.C0T9N;
import X.C0XVE;
import X.C0XVG;
import X.C0XVK;
import X.C0XVL;
import X.C0XZ1;
import X.C19512111Fk;
import X.C817760Vvn;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.ProfileGeneralLargeFontModeOpt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MoleTeenMode extends C0XZ1 {
    public C0XVK e;
    public final boolean f;

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.TEEN_MODE;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final void LJIIL() {
        MutableLiveData<Boolean> mutableLiveData;
        C0XVG c0xvg = this.d;
        if (c0xvg != null && (mutableLiveData = c0xvg.a) != null) {
            mutableLiveData.postValue(Boolean.FALSE);
        }
    }

    public MoleTeenMode() {
        ProfileLargeFontModeUtil.LIZ.getClass();
        this.f = ((Boolean) ProfileLargeFontModeUtil.LIZIZ.getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    @Override // X.C0XZ1
    public final boolean LIZ() {
        boolean z;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (ComplianceServiceProvider.teenModeService().isTeenModeQuickSwitchEnable() && LJIILL()) {
                z = true;
            } else {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        int i;
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        C0XVL c0xvl = new C0XVL(fragmentActivityLIZJ);
        if (ProfileGeneralLargeFontModeOpt.LIZ()) {
            i = R.drawable.__res_0x7f085085;
        } else {
            i = R.drawable.__res_0x7f085087;
        }
        c0xvl.LIZLLL = ContextCompat.getDrawable(fragmentActivityLIZJ, i);
        c0xvl.LJ = fragmentActivityLIZJ.getString(R.string.__res_0x7f118918);
        c0xvl.LJI = LJIILJJIL();
        C0XVK c0xvkLIZ = c0xvl.LIZ();
        this.e = c0xvkLIZ;
        ViewExtensionFunctionsKt.onDebounceClick(500L, c0xvkLIZ, new ALambdaS904S0100000_20(this, 284));
    }

    @Override // X.C0XZ1
    public final void LJIJ() {
        C0XVK c0xvk;
        MutableLiveData<Boolean> mutableLiveData;
        C0XVG c0xvg = this.d;
        if (c0xvg != null && (mutableLiveData = c0xvg.a) != null) {
            mutableLiveData.postValue(Boolean.TRUE);
        }
        if (C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false)) {
            C0XVK c0xvk2 = this.e;
            if (c0xvk2 != null) {
                c0xvk2.setText(C817760Vvn.LJFF(R.string.__res_0x7f118919));
            }
        } else {
            C0XVK c0xvk3 = this.e;
            if (c0xvk3 != null) {
                c0xvk3.setText(C817760Vvn.LJFF(R.string.__res_0x7f118918));
            }
        }
        ProfileLargeFontModeUtil.LIZ.getClass();
        if (ProfileLargeFontModeUtil.LJIL() && !this.f) {
            C0XVK c0xvk4 = this.e;
            if (c0xvk4 != null) {
                c0xvk4.setText(C817760Vvn.LJFF(R.string.__res_0x7f118919));
            }
        } else if (this.f && (c0xvk = this.e) != null) {
            c0xvk.setText(C817760Vvn.LJFF(R.string.__res_0x7f11891a));
        }
        C0XVK c0xvk5 = this.e;
        if (c0xvk5 != null) {
            c0xvk5.setIconVisibility(!this.f);
        }
        if (!ProfileLargeFontModeUtil.LJIL() && !this.f) {
            C0XVK c0xvk6 = this.e;
            if (c0xvk6 != null) {
                c0xvk6.setIconVisibility(true);
            }
        } else {
            C0XVK c0xvk7 = this.e;
            if (c0xvk7 != null) {
                c0xvk7.setIconVisibility(false);
            }
        }
        C0XVK c0xvk8 = this.e;
        if (c0xvk8 != null) {
            c0xvk8.setIconVisibility(true);
        }
        C0XVK c0xvk9 = this.e;
        if (c0xvk9 != null) {
            C0XVK.D1(c0xvk9, false, false, 1);
        }
        C0HHR.LJ(this.e, new C0T9N() { // from class: X.0XU6
            @Override // X.C0T9N
            public final void LIZ(View view, AccessibilityNodeInfoCompat accessibilityNodeInfoCompat) {
                String string;
                if (C19512111Fk.LIZIZ.showProfileVisitorSwitch(AccountProxyService.userService().getCurUser(), false)) {
                    string = view.getContext().getString(R.string.__res_0x7f118919);
                } else {
                    string = view.getContext().getString(R.string.__res_0x7f118918);
                }
                accessibilityNodeInfoCompat.setContentDescription(string);
            }
        });
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        if (C0XVE.LIZ[event.ordinal()] == 1) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_yellow", 0);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("teen_fast_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleTeenMode", "com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleTeenMode", "onEvent", "(Lcom/ss/android/ugc/aweme/profile/panda/titlebar/TitleBarEvent;Lcom/ss/android/ugc/aweme/profile/model/User;)V", "0");
        }
    }
}
