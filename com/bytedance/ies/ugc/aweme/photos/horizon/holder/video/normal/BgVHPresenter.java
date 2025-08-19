package com.bytedance.ies.ugc.aweme.photos.horizon.holder.video.normal;

import X.C03IY;
import X.C1657820t8L;
import X.C1662890tGW;
import com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter;
import com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct;
import com.ss.android.ugc.aweme.horizon.viewmodel.HolderAbilityVM;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class BgVHPresenter extends CommonVHPresenter {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BgVHPresenter(C1662890tGW vhContext) {
        super(vhContext);
        Intrinsics.checkNotNullParameter(vhContext, "vhContext");
    }

    @Override // com.ss.android.ugc.aweme.horizon.holder.CommonVHPresenter
    public final void LJIIIIZZ(CommonHorizonStruct struct, int i) {
        C1657820t8L<Boolean> c1657820t8L;
        Intrinsics.checkNotNullParameter(struct, "struct");
        HolderAbilityVM holderAbilityVM = this.o;
        if (holderAbilityVM != null && (c1657820t8L = holderAbilityVM.d) != null) {
            c1657820t8L.LIZJ(this.d, new C03IY(new ALambdaS917S0100000_33(this, 112)));
        }
    }
}
