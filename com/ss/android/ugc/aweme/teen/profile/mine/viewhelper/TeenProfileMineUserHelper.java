package com.ss.android.ugc.aweme.teen.profile.mine.viewhelper;

import X.AbstractC1307870k1u;
import X.AbstractC1307960k23;
import X.C1305620jyH;
import X.C1307890k1w;
import X.InterfaceC1305120jxT;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.profile.api.model.TeenUserSelf;
import com.ss.android.ugc.aweme.teen.profile.mine.TeenProfileMineViewModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenProfileMineUserHelper extends AbstractC1307870k1u {
    public final C1307890k1w d = new AbstractC1307960k23() { // from class: X.0k1w
        @Override // X.AbstractC1307960k23
        public final void LIZ(TeenUserSelf oldUserSelf, TeenUserSelf newUserSelf) {
            Intrinsics.checkNotNullParameter(oldUserSelf, "oldUserSelf");
            Intrinsics.checkNotNullParameter(newUserSelf, "newUserSelf");
            TeenProfileMineViewModel teenProfileMineViewModel = this.LIZ.c;
            if (teenProfileMineViewModel != null) {
                teenProfileMineViewModel.e.postValue(newUserSelf);
            }
        }
    };

    @Override // X.AbstractC1307870k1u, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.AbstractC1307870k1u
    public final void onDestroy() {
        super.onDestroy();
        C1305620jyH.LIZIZ.removeTeenAccountChangeListener(this.d);
    }

    @Override // X.AbstractC1307870k1u
    public final void LIZ(final TeenAmeBaseFragment teenAmeBaseFragment) {
        Intrinsics.checkNotNullParameter(teenAmeBaseFragment, "<this>");
        C1305620jyH.LIZIZ.addTeenAccountChangeListener(this.d);
        TeenAmeBaseFragment teenAmeBaseFragment2 = this.a;
        if (teenAmeBaseFragment2 != null) {
            teenAmeBaseFragment2.uV(new InterfaceC1305120jxT() { // from class: X.0k1v
                @Override // X.InterfaceC1305120jxT
                public final void S2(boolean z) {
                    TeenProfileMineViewModel teenProfileMineViewModel;
                    Context context = teenAmeBaseFragment.getContext();
                    if (context != null) {
                        if (!NetworkUtils.isNetworkAvailable(context)) {
                            DmtToast.makeNeutralToast(context, UiExtKt.LJIILJJIL(R.string.__res_0x7f11891f)).show();
                        } else {
                            if (!z || (teenProfileMineViewModel = this.c) == null) {
                                return;
                            }
                            teenProfileMineViewModel.Zk1();
                        }
                    }
                }
            });
        }
    }

    @Override // X.AbstractC1307870k1u
    public final void LIZIZ(TeenProfileMineViewModel teenProfileMineViewModel) {
        Intrinsics.checkNotNullParameter(teenProfileMineViewModel, "<this>");
        TeenProfileMineViewModel teenProfileMineViewModel2 = this.c;
        if (teenProfileMineViewModel2 != null) {
            teenProfileMineViewModel2.e.postValue(C1305620jyH.LIZIZ.getCurUser());
        }
        LIZJ(teenProfileMineViewModel.e, new TeenProfileMineUserHelper$initViewModel$1(this));
        teenProfileMineViewModel.Zk1();
    }
}
