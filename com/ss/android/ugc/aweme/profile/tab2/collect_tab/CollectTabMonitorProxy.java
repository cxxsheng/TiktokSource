package com.ss.android.ugc.aweme.profile.tab2.collect_tab;

import X.C083W;
import X.C14F5;
import X.C14F6;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19293210Tf;
import X.C19348110g0;
import X.C19361010i5;
import X.C19361310i8;
import X.C2178201A6l;
import X.C2261681DXn;
import X.C2262441DaB;
import X.C2262491DaG;
import X.C2262751Dag;
import X.C566650M4e;
import X.InterfaceC2262781Daj;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class CollectTabMonitorProxy implements InterfaceC2262781Daj {
    public final InterfaceC2262781Daj a;
    public final CollectTabVideoFragment b;
    public final Lazy c;

    @Override // X.InterfaceC2262781Daj
    public final void onDelete(C083W c083w) {
    }

    @Override // X.InterfaceC2262781Daj
    public final void onItemChanged(int i) {
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadMoreLoading() {
        this.a.showLoadMoreLoading();
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoading() {
        this.a.showLoading();
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadEmpty() throws JSONException {
        int i;
        C2262441DaB c2262441DaB;
        C2262441DaB c2262441DaB2;
        CollectTabVideoFragment collectTabVideoFragment = this.b;
        boolean z = collectTabVideoFragment.L;
        int i2 = collectTabVideoFragment.K;
        C14F6.LIZIZ(i2, z);
        if (!this.b.isViewValid()) {
            return;
        }
        C2262751Dag c2262751Dag = new C2262751Dag();
        c2262751Dag.LIZ = i2;
        c2262751Dag.LJIIL = 12;
        c2262751Dag.LIZIZ = 1;
        C2262491DaG c2262491DaG = this.b.z;
        int i3 = 0;
        if (c2262491DaG != null && (c2262441DaB2 = c2262491DaG.b) != null) {
            i = c2262441DaB2.h;
        } else {
            i = 0;
        }
        c2262751Dag.LJIIIZ = i;
        if (c2262491DaG != null && (c2262441DaB = c2262491DaG.b) != null) {
            i3 = c2262441DaB.i;
        }
        c2262751Dag.LJIIJ = i3;
        C19293210Tf.LIZ(this.b, z).LJII(c2262751Dag.LIZ());
        C14F5.LIZLLL(i2, z);
        this.a.showLoadEmpty();
    }

    @Override // X.InterfaceC2262781Daj
    public final void onItemDeleted(int i) {
        this.a.onItemDeleted(i);
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadError(Exception exc) throws JSONException {
        CollectTabVideoFragment collectTabVideoFragment = this.b;
        boolean z = collectTabVideoFragment.L;
        int i = collectTabVideoFragment.K;
        C14F6.LIZIZ(i, z);
        if (!this.b.isViewValid()) {
            return;
        }
        C566650M4e.LIZIZ(i, exc, false);
        C14F5.LIZIZ(i, C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), z);
        this.a.showLoadError(exc);
        C2262751Dag c2262751Dag = new C2262751Dag();
        c2262751Dag.LIZ = i;
        c2262751Dag.LJIIL = 12;
        c2262751Dag.LIZIZ = 1;
        c2262751Dag.LIZLLL = exc;
        C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
        if (!Intrinsics.areEqual(this.b.u, AccountProxyService.userService().getCurUserId())) {
            c19361310i8LIZ.LJIIZILJ = false;
            String str = this.b.u;
            if (str == null) {
                str = "";
            }
            c19361310i8LIZ.LJIJ = str;
        }
        C19293210Tf.LIZ(this.b, z).LJI(c19361310i8LIZ);
        C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(z);
        if (c19361010i5LIZ != null) {
            c19361010i5LIZ.LIZJ(c19361310i8LIZ);
        }
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void showLoadMoreError(Exception exc) throws JSONException {
        int i;
        this.a.showLoadMoreError(exc);
        if (!this.b.isViewValid()) {
            return;
        }
        CollectTabVideoFragment collectTabVideoFragment = this.b;
        boolean z = collectTabVideoFragment.L;
        int i2 = collectTabVideoFragment.K;
        C566650M4e.LIZIZ(i2, exc, true);
        C14F5.LIZIZ(i2, C2178201A6l.LIZ(AppContextManager.INSTANCE.getApplicationContext(), exc), z);
        C2262751Dag c2262751Dag = new C2262751Dag();
        c2262751Dag.LIZ = i2;
        c2262751Dag.LJIIL = 12;
        c2262751Dag.LIZIZ = 4;
        c2262751Dag.LIZLLL = exc;
        if (!z) {
            C19290610Sf c19290610SfLIZ = C19288310Ri.LIZ(this.b);
            int i3 = -1;
            if (c19290610SfLIZ != null) {
                i = c19290610SfLIZ.LJIJ;
            } else {
                i = -1;
            }
            c2262751Dag.LJIILLIIL = i;
            C19290610Sf c19290610SfLIZ2 = C19288310Ri.LIZ(this.b);
            if (c19290610SfLIZ2 != null) {
                i3 = c19290610SfLIZ2.LJIIZILJ;
            }
            c2262751Dag.LJIILL = i3;
        }
        C19293210Tf.LIZ(this.b, z).LJI(c2262751Dag.LIZ());
    }

    @Override // X.InterfaceC2262781Daj
    public final void onItemInserted(List<Aweme> list, int i) {
        this.a.onItemInserted(list, i);
    }

    public CollectTabMonitorProxy(InterfaceC2262781Daj proxy, CollectTabVideoFragment fragment) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = proxy;
        this.b = fragment;
        this.c = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS879S0100000_48(this, 458));
    }

    @Override // X.InterfaceC2262781Daj
    public final void Zb(FeedItemList feedItemList, int i) throws JSONException {
        int i2;
        int i3;
        C2262441DaB c2262441DaB;
        C2262441DaB c2262441DaB2;
        this.a.Zb(feedItemList, i);
        CollectTabVideoFragment collectTabVideoFragment = this.b;
        int i4 = collectTabVideoFragment.K;
        C2261681DXn c2261681DXn = collectTabVideoFragment.f11861X;
        int i5 = collectTabVideoFragment.W;
        if (feedItemList != null) {
            boolean z = collectTabVideoFragment.L;
            if (collectTabVideoFragment.isViewValid() && c2261681DXn != null) {
                C14F5.LIZLLL(i4, z);
                C2262751Dag c2262751Dag = new C2262751Dag();
                c2262751Dag.LIZ = i4;
                c2262751Dag.LIZIZ = 4;
                c2262751Dag.LJIIL = 12;
                c2262751Dag.LJ = i;
                long j = c2261681DXn.P0;
                c2261681DXn.P0 = 0L;
                c2262751Dag.LJFF = j;
                C2262491DaG c2262491DaG = this.b.z;
                boolean z2 = false;
                if (c2262491DaG != null && (c2262441DaB2 = c2262491DaG.b) != null) {
                    i2 = c2262441DaB2.h;
                } else {
                    i2 = 0;
                }
                c2262751Dag.LJIIIZ = i2;
                if (c2262491DaG != null && (c2262441DaB = c2262491DaG.b) != null) {
                    i3 = c2262441DaB.i;
                } else {
                    i3 = 0;
                }
                c2262751Dag.LJIIJ = i3;
                if (i5 == 1) {
                    z2 = true;
                }
                c2262751Dag.LJIIJJI = z2;
                C19293210Tf.LIZ(this.b, z).LJII(c2262751Dag.LIZ());
            }
        }
    }

    @Override // X.InterfaceC2262781Daj, X.C0XH9
    public final void onRefreshResult(List<Aweme> list, boolean z) throws JSONException {
        int size;
        RecyclerView.LayoutManager layoutManager;
        int i;
        C2262441DaB c2262441DaB;
        C2262441DaB c2262441DaB2;
        this.a.onRefreshResult(list, z);
        CollectTabVideoFragment collectTabVideoFragment = this.b;
        RecyclerView recyclerView = collectTabVideoFragment.o;
        boolean z2 = collectTabVideoFragment.L;
        int i2 = collectTabVideoFragment.K;
        int i3 = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        if (recyclerView != null) {
            layoutManager = recyclerView.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager != null) {
            C2262751Dag c2262751Dag = new C2262751Dag();
            c2262751Dag.LIZ = i2;
            c2262751Dag.LJIIL = 12;
            c2262751Dag.LIZIZ = 1;
            c2262751Dag.LJ = size;
            C2262491DaG c2262491DaG = this.b.z;
            if (c2262491DaG != null && (c2262441DaB2 = c2262491DaG.b) != null) {
                i = c2262441DaB2.h;
            } else {
                i = 0;
            }
            c2262751Dag.LJIIIZ = i;
            if (c2262491DaG != null && (c2262441DaB = c2262491DaG.b) != null) {
                i3 = c2262441DaB.i;
            }
            c2262751Dag.LJIIJ = i3;
            C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
            C19293210Tf.LIZ(this.b, z2).LJII(c19361310i8LIZ);
            C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(z2);
            if (c19361010i5LIZ != null) {
                c19361010i5LIZ.LIZLLL(c19361310i8LIZ);
                return;
            }
            return;
        }
        C2262751Dag c2262751Dag2 = new C2262751Dag();
        c2262751Dag2.LIZ = i2;
        c2262751Dag2.LJIIL = 12;
        c2262751Dag2.LIZIZ = 1;
        ApiServerException apiServerException = new ApiServerException(18);
        apiServerException.setErrorMsg("listView or layoutManager is null");
        c2262751Dag2.LIZLLL = apiServerException;
        C19361310i8 c19361310i8LIZ2 = c2262751Dag2.LIZ();
        C19293210Tf.LIZ(this.b, z2).LJI(c19361310i8LIZ2);
        C19361010i5 c19361010i5LIZ2 = C19348110g0.LIZ(z2);
        if (c19361010i5LIZ2 == null) {
            return;
        }
        c19361010i5LIZ2.LIZJ(c19361310i8LIZ2);
    }
}
