package com.ss.android.ugc.aweme.miniapp_impl.sidebar.recentlyapp;

import X.C0XGO;
import X.C849740XEz;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;

/* loaded from: classes14.dex */
public final class p implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RecentlyUseAppsComponent a;
    public final /* synthetic */ List<C0XGO> b;

    public p(RecentlyUseAppsComponent recentlyUseAppsComponent, List<C0XGO> list) {
        this.a = recentlyUseAppsComponent;
        this.b = list;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C849740XEz c849740XEz = this.a.M;
        if (c849740XEz != null) {
            c849740XEz.a = this.b;
        }
    }
}
