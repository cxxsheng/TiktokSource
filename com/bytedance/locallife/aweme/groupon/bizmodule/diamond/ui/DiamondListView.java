package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.ui;

import X.C985670beE;
import X.C986480bfX;
import X.C986590bfi;
import X.C986690bfs;
import X.C986700bft;
import X.C986730bfw;
import X.InterfaceC986710bfu;
import android.content.Context;
import android.os.Looper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.o.c2feed.core.WrapStaggeredGridLayoutManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class DiamondListView {
    public final RecyclerView LIZ;
    public final C985670beE LIZIZ;
    public final C986690bfs LIZJ;

    public final void LIZ(InterfaceC986710bfu config) {
        Intrinsics.checkNotNullParameter(config, "config");
        C986690bfs c986690bfs = this.LIZJ;
        c986690bfs.getClass();
        C986700bft c986700bft = c986690bfs.c;
        c986700bft.getClass();
        ((ArrayList) c986700bft.LIZ).add(config);
    }

    public DiamondListView(C986480bfX builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        Context context = builder.LIZ;
        RecyclerView recyclerView = builder.LIZLLL;
        this.LIZ = recyclerView;
        C986730bfw c986730bfw = builder.LIZIZ;
        this.LIZIZ = builder.LIZJ;
        Intrinsics.checkNotNull(c986730bfw);
        C986690bfs c986690bfs = new C986690bfs(c986730bfw);
        this.LIZJ = c986690bfs;
        if (recyclerView != null) {
            recyclerView.setVisibility(0);
            if (context != null) {
                recyclerView.setLayoutManager(new WrapStaggeredGridLayoutManager() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.diamond.ui.DiamondListView$1$1$1
                    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                    public final boolean canScrollHorizontally() {
                        return false;
                    }

                    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                    public final boolean canScrollVertically() {
                        return false;
                    }
                });
            }
            recyclerView.setAdapter(c986690bfs);
        }
    }

    public final void LIZIZ(final List<? extends C986590bfi> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        final C986690bfs c986690bfs = this.LIZJ;
        c986690bfs.getClass();
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            c986690bfs.LLLLIL(list);
        } else {
            c986690bfs.d.post(new Runnable() { // from class: X.0bfY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    c986690bfs.LLLLIL(list);
                }
            });
        }
    }
}
