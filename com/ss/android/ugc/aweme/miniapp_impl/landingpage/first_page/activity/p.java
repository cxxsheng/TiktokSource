package com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.activity;

import androidx.recyclerview.widget.GridLayoutManager;
import com.ss.android.ugc.aweme.miniapp_impl.landingpage.first_page.adapter.c;

/* loaded from: classes36.dex */
public final class p extends GridLayoutManager.SpanSizeLookup {
    public final /* synthetic */ MiniAppLandingPageActivity LIZ;

    public p(MiniAppLandingPageActivity miniAppLandingPageActivity) {
        this.LIZ = miniAppLandingPageActivity;
    }

    @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
    public final int getSpanSize(int i) {
        Integer numValueOf;
        c cVar = this.LIZ.u;
        if (cVar != null && (numValueOf = Integer.valueOf(cVar.getItemViewType(i))) != null && numValueOf.intValue() == 6) {
            return 1;
        }
        return 2;
    }
}
