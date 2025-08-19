package com.ss.android.ugc.aweme.profile.panda.titlebar.moles;

import X.C098S;
import X.C0VVM;
import X.C0XVK;
import X.C0XVL;
import X.C0XVV;
import X.C0XZ1;
import X.C194969119o;
import X.C809910Vj8;
import X.C854900XYv;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.experiment.EasySwitchAccountExperiment;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.notice.MultiAccountNoticeViewModel;
import com.ss.android.ugc.aweme.profile.panda.core.PandaEventViewModel;
import com.ss.android.ugc.aweme.profile.panda.titlebar.MoleInfo;
import com.ss.android.ugc.aweme.profile.panda.titlebar.TitleBarEvent;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class MoleSwitchAccount extends C0XZ1 {
    public C0XVK e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 631));
    public final int g = 3;

    @Override // X.C0XZ1
    public final void LJIJ() {
    }

    @Override // X.C0XZ1
    public final MoleInfo LJ() {
        return MoleInfo.SWITCH_ACCOUNT;
    }

    @Override // X.C0XZ1
    public final View LJIIIZ() {
        return this.e;
    }

    @Override // X.C0XZ1
    public final boolean LIZ() {
        Boolean boolValueOf;
        if ((EasySwitchAccountExperiment.LIZ() != 3 && EasySwitchAccountExperiment.LIZ() != 4) || !EasySwitchAccountExperiment.LIZIZ() || C0VVM.LIZ() || !LJIILL()) {
            return false;
        }
        C0XZ1 c0xz1LJJLJLI = LJFF().LJJLJLI(MoleTeenMode.class);
        if (c0xz1LJJLJLI != null) {
            boolValueOf = Boolean.valueOf(c0xz1LJJLJLI.LIZ());
        } else {
            boolValueOf = null;
        }
        if (C098S.LIZIZ(boolValueOf)) {
            return false;
        }
        return true;
    }

    @Override // X.C0XZ1
    public final void LJIILIIL() {
        MultiAccountNoticeViewModel multiAccountNoticeViewModel;
        FragmentActivity fragmentActivityLIZJ = LIZJ();
        if (fragmentActivityLIZJ == null) {
            return;
        }
        C0XVL c0xvl = new C0XVL(fragmentActivityLIZJ);
        c0xvl.LIZLLL = ContextCompat.getDrawable(fragmentActivityLIZJ, R.drawable.__res_0x7f085083);
        c0xvl.LJ = fragmentActivityLIZJ.getString(R.string.__res_0x7f1170af);
        c0xvl.LJFF = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(fragmentActivityLIZJ, R.color.ConstTextInverse));
        c0xvl.LJI = LJIILJJIL();
        C0XVK c0xvkLIZ = c0xvl.LIZ();
        this.e = c0xvkLIZ;
        ViewExtensionFunctionsKt.onDebounceClick(500L, c0xvkLIZ, new ALambdaS904S0100000_20(this, 283));
        if (C0VVM.LIZ() && (multiAccountNoticeViewModel = (MultiAccountNoticeViewModel) this.f.getValue()) != null) {
            multiAccountNoticeViewModel.al1();
        }
    }

    public final void LJIJJ() {
        int i;
        String string;
        if (LJI().i && C194969119o.LIZIZ.LIZ() && !C0VVM.LIZ() && this.e != null) {
            User userLIZLLL = LIZLLL();
            if (!C854900XYv.LIZ(userLIZLLL)) {
                i = 0;
            } else {
                String uid = userLIZLLL.getUid();
                Keva keva = C809910Vj8.LIZ;
                Intrinsics.checkNotNullParameter(uid, "uid");
                Keva keva2 = C809910Vj8.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uid);
                sb.append("_switch_account_full_show_count");
                i = keva2.getInt(StringBuilderCache.release(sb), 0);
            }
            if (i < this.g) {
                C854900XYv.LIZIZ(i + 1, userLIZLLL);
                C0XVK c0xvk = this.e;
                if (c0xvk != null) {
                    FragmentActivity fragmentActivityLIZJ = LIZJ();
                    if (fragmentActivityLIZJ == null || (string = fragmentActivityLIZJ.getString(R.string.__res_0x7f1170af)) == null) {
                        string = "";
                    }
                    c0xvk.setText(string);
                    return;
                }
                return;
            }
            C0XVK c0xvk2 = this.e;
            if (c0xvk2 == null) {
                return;
            }
            C0XVK.D1(c0xvk2, false, false, 1);
        }
    }

    @Override // X.C0XZ1
    public final void LJIILLIIL(PandaEventViewModel.PageVisibleChangedEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.pageChangeBySwipOrPage == 0) {
            LJIJJ();
        }
    }

    @Override // X.C0XZ1
    public void onEvent(TitleBarEvent event, User user) {
        Intrinsics.checkNotNullParameter(event, "event");
        super.onEvent(event, user);
        if (C0XVV.LIZ[event.ordinal()] == 2) {
            LJIJJ();
        }
    }
}
