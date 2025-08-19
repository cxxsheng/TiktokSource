package com.ss.android.ugc.aweme.c2page.impl.component.newarch;

import X.C0ME3;
import X.C1B63;
import X.C1B8J;
import X.C1BBR;
import X.C1BBY;
import X.C1BHH;
import X.C788130Up6;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FeedAbilityComponent extends C1B8J implements C1BHH {
    @Override // X.C1BHH
    public final RecyclerView getRecyclerView() {
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null) {
            return c1b63.getRecyclerView();
        }
        return null;
    }

    @Override // X.C1B8J
    public final void LJIJ() {
        FragmentActivity activity = LJIILIIL().getFragment().getActivity();
        if (activity != null && (!activity.isDestroyed())) {
            C788130Up6.LIZ.getClass();
            C788130Up6.LIZ(C1BHH.class, this, activity);
        }
    }

    @Override // X.C1BHH
    public final C1BBY I4(C0ME3 context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C1BBR.LJI(context);
    }
}
