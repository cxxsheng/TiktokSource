package com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness;

import X.C0VRC;
import X.C0VRF;
import X.C0VRG;
import X.C0VRI;
import X.C1258404pP;
import X.C1362860lSb;
import android.view.View;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class EBusinessMultiAccountAddUserViewHolder extends C0VRC {
    public final C0VRF a;

    @Override // X.C0VRC
    public final void h2(C0VRI c0vri) {
        if ((c0vri instanceof C0VRG) && c0vri != null) {
            View view = this.itemView;
            view.setEnabled(true);
            view.setAlpha(1.0f);
            C1362860lSb.LIZJ(view);
            C1258404pP.LIZJ(view, new ALambdaS903S0100000_19(this, NitaOptAB.OPEN_ALL));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EBusinessMultiAccountAddUserViewHolder(View itemView, AmeSSActivity activity, C0VRF clickListener) {
        super(itemView, activity);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        this.a = clickListener;
    }
}
