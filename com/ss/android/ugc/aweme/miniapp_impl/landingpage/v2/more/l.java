package com.ss.android.ugc.aweme.miniapp_impl.landingpage.v2.more;

import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes20.dex */
public final class l implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MiniAppLandingPageMoreFragment a;

    public l(MiniAppLandingPageMoreFragment miniAppLandingPageMoreFragment) {
        this.a = miniAppLandingPageMoreFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        RecyclerView recyclerView = this.a.j;
        if (recyclerView != null) {
            recyclerView.scrollToPosition(0);
        }
    }
}
