package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.more;

import X.AbstractC1401105Tq;
import X.C20227113yU;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.second_page.adapter.b;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class k extends AbstractC1401105Tq {
    public final /* synthetic */ MiniAppLandingPageMoreFragment g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment, Context context) {
        super(context);
        this.g = miniAppLandingPageMoreFragment;
        Intrinsics.checkNotNull(context);
    }

    @Override // X.AbstractC1401105Tq
    public final int LIZLLL(View view, RecyclerView parent) {
        boolean z;
        C20227113yU c20227113yU;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(parent, "parent");
        int childAdapterPosition = parent.getChildAdapterPosition(view);
        b bVar = this.g.d;
        if (bVar != null && bVar.getItemViewType(childAdapterPosition) == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z || childAdapterPosition < 0 || (c20227113yU = this.g.e) == null || childAdapterPosition >= c20227113yU.LIZ.size()) {
            return -1;
        }
        return childAdapterPosition;
    }
}
