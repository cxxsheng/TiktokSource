package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes36.dex */
public final class x implements o1 {
    public final /* synthetic */ MiniAppLandingPageActivityV2 LIZ;

    public x(MiniAppLandingPageActivityV2 miniAppLandingPageActivityV2) {
        this.LIZ = miniAppLandingPageActivityV2;
    }

    @Override // com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.o1
    public final void LIZ(int i) {
        RecyclerView recyclerView = this.LIZ.E;
        if (recyclerView != null) {
            recyclerView.smoothScrollBy(0, i * 15);
        }
    }
}
