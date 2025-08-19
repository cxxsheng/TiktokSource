package com.ss.android.ugc.aweme.ml.video.channel.newarch.component;

import X.C0OC7;
import X.C0OC9;
import X.C1B63;
import X.C1B8J;
import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.CardUIOpt2;
import com.ss.android.ugc.aweme.ml.video.channel.experiment.MLVideoCliPaddingConfig;
import com.ss.android.ugc.aweme.profile.util.extensions.UtilityKotlinExtentionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class DecorationComponent extends C1B8J {
    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        RecyclerView recyclerView;
        int i;
        RecyclerView.ItemDecoration c0oc7;
        Intrinsics.checkNotNullParameter(view, "view");
        C1B63 c1b63 = LJIILIIL().getViewContext().LIZ;
        if (c1b63 != null && (recyclerView = c1b63.getRecyclerView()) != null) {
            if (CardUIOpt2.LIZ()) {
                i = 2;
            } else {
                i = 4;
            }
            int dpInt = UtilityKotlinExtentionsKt.getDpInt(i);
            recyclerView.setClipToPadding(((Boolean) MLVideoCliPaddingConfig.LIZ.getValue()).booleanValue());
            recyclerView.setPadding(dpInt, 0, dpInt, 0);
            if (CardUIOpt2.LIZ()) {
                c0oc7 = new C0OC9();
            } else {
                c0oc7 = new C0OC7();
            }
            recyclerView.addItemDecoration(c0oc7);
        }
    }
}
