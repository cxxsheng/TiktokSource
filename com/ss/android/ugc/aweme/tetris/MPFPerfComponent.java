package com.ss.android.ugc.aweme.tetris;

import X.C0M1D;
import X.C1671660tUf;
import X.InterfaceC2209471BSs;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.experiment.ReduceSetDecorBgFix;
import com.ss.android.ugc.aweme.lego.lazy.MainPageTabSwitchEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes12.dex */
public final class MPFPerfComponent extends BaseComponent<ViewModel> {
    public final C1671660tUf a = new InterfaceC2209471BSs() { // from class: X.0tUf
        public final void LIZ(String str, String str2, boolean z, boolean z2) {
            int iIntValue;
            Fragment fragment = this.a.getFragment();
            Intrinsics.checkNotNull(fragment, "null cannot be cast to non-null type com.bytedance.ies.uikit.base.AbsFragment");
            if (!((AbsFragment) fragment).isViewValid()) {
                return;
            }
            if (PlayerSettingCenter.isTranslateSelectedSurfaceWhenSwitchTab() && (Intrinsics.areEqual("HOME", str2) || Intrinsics.areEqual("HOME", str) || Intrinsics.areEqual("FAMILIAR", str2) || Intrinsics.areEqual("FAMILIAR", str) || Intrinsics.areEqual("FOLLOW", str2) || Intrinsics.areEqual("FOLLOW", str))) {
                int iIntValue2 = 0;
                if (!StringsKt__StringsJVMKt.equals$default(str2, str, false, 2, null)) {
                    Integer numLLFZ = this.a.LLFZ(str2);
                    if (numLLFZ != null) {
                        iIntValue = numLLFZ.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    Integer numLLFZ2 = this.a.LLFZ(str);
                    if (numLLFZ2 != null) {
                        iIntValue2 = numLLFZ2.intValue();
                    }
                    EventBusWrapper.post(new MainPageTabSwitchEvent(iIntValue, iIntValue2));
                }
            }
            if (ReduceSetDecorBgFix.LIZ()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.a.getActivity().getWindow()).setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.a.getActivity().getResources(), R.color.ConstBGInverse));
            }
        }

        @Override // X.InterfaceC2209471BSs
        public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
            LIZ(str, str2, z, z2);
        }
    };

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFPerfComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.InterfaceC977603lD
    public final void init(Object fragmentOrActivity) {
        Intrinsics.checkNotNullParameter(fragmentOrActivity, "fragmentOrActivity");
        super.init(fragmentOrActivity);
        C0M1D.LIZ(getActivity()).x7(this.a);
    }

    public final Integer LLFZ(String str) {
        Fragment fragmentPc1;
        if (Intrinsics.areEqual("HOME", str)) {
            IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
            if (iMFPageAbility != null && (fragmentPc1 = iMFPageAbility.Pc1()) != null) {
                return Integer.valueOf(fragmentPc1.hashCode());
            }
            return null;
        }
        Fragment fragmentCQ0 = C0M1D.LIZ(getActivity()).cQ0(str);
        if (fragmentCQ0 != null) {
            return Integer.valueOf(fragmentCQ0.hashCode());
        }
        return null;
    }
}
