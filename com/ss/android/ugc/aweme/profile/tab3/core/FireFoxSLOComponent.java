package com.ss.android.ugc.aweme.profile.tab3.core;

import X.AbstractC1328450kZ6;
import X.C039G;
import X.C039L;
import X.C0LQ7;
import X.C0O4K;
import X.C19293210Tf;
import X.C19348110g0;
import X.C19361010i5;
import X.C19361110i6;
import X.C19361310i8;
import X.C1DZZ;
import X.C2261671DXm;
import X.C2262751Dag;
import X.C411350Fxq;
import X.C411660FyL;
import X.InterfaceC2262671DaY;
import X.InterfaceC2262731Dae;
import X.InterfaceC2262881Dat;
import X.InterfaceC2263061DbB;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class FireFoxSLOComponent extends AbsTabComponent implements C0LQ7 {
    public static final /* synthetic */ Collection g;
    public int e;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 477));

    static {
        ArrayList arrayList = new ArrayList(4);
        g = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_REFRESH_RESULT, false, "onRefreshResult"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_SHOW_LOAD_MORE_ERROR, false, "onShowLoadMoreError"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_SHOW_LOAD_ERROR, false, "onShowLoadError"));
        arrayList.add(new C0O4K(104, 0, TabPageState.ON_LOAD_MORE_RESULT, false, "onLoadMoreResult"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return g;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "FireFoxSLOComponent";
    }

    public final C19361110i6 LJIIJ() {
        boolean zIsMyProfile;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null) {
            zIsMyProfile = interfaceC2262731DaeLJJJJ.isMyProfile();
        } else {
            zIsMyProfile = false;
        }
        Fragment fragment = this.b;
        if (fragment != null) {
            return C19293210Tf.LIZ(fragment, zIsMyProfile);
        }
        return null;
    }

    @Override // X.C0LQ7
    public final void jC0() {
        boolean zIsMyProfile;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        int iLJJJ = 0;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null) {
            zIsMyProfile = interfaceC2262731DaeLJJJJ.isMyProfile();
        } else {
            zIsMyProfile = false;
        }
        C2262751Dag c2262751Dag = new C2262751Dag();
        InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
        if (interfaceC2262671DaY2 != null) {
            iLJJJ = interfaceC2262671DaY2.LJJJ();
        }
        c2262751Dag.LIZ = iLJJJ;
        c2262751Dag.LIZIZ = 1;
        C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
        C19361110i6 c19361110i6LJIIJ = LJIIJ();
        if (c19361110i6LJIIJ != null) {
            c19361110i6LJIIJ.LJIIL(c19361310i8LIZ);
        }
        C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(zIsMyProfile);
        if (c19361010i5LIZ != null) {
            c19361010i5LIZ.LJII(c19361310i8LIZ);
        }
    }

    public final void LJIILIIL(Exception exc) throws JSONException {
        int iLJJJ;
        int iLJJJIL;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ2;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ2 = interfaceC2262671DaY.LJJJJ()) != null) {
            interfaceC2262731DaeLJJJJ2.isMyProfile();
        }
        InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
        boolean zIsMyProfile = false;
        if (interfaceC2262671DaY2 != null) {
            iLJJJ = interfaceC2262671DaY2.LJJJ();
        } else {
            iLJJJ = 0;
        }
        C2262751Dag c2262751Dag = new C2262751Dag();
        c2262751Dag.LIZ = iLJJJ;
        c2262751Dag.LIZIZ = 1;
        InterfaceC2262671DaY interfaceC2262671DaY3 = this.d;
        if (interfaceC2262671DaY3 != null) {
            iLJJJIL = interfaceC2262671DaY3.LJJJIL();
        } else {
            iLJJJIL = 0;
        }
        c2262751Dag.LJIIL = iLJJJIL;
        c2262751Dag.LIZLLL = exc;
        C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
        C19361110i6 c19361110i6LJIIJ = LJIIJ();
        if (c19361110i6LJIIJ != null) {
            c19361110i6LJIIJ.LJI(c19361310i8LIZ);
        }
        InterfaceC2262671DaY interfaceC2262671DaY4 = this.d;
        if (interfaceC2262671DaY4 != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY4.LJJJJ()) != null) {
            zIsMyProfile = interfaceC2262731DaeLJJJJ.isMyProfile();
        }
        C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(zIsMyProfile);
        if (c19361010i5LIZ != null) {
            c19361010i5LIZ.LIZJ(c19361310i8LIZ);
        }
    }

    public final void LJIIIZ(List<Aweme> list) throws JSONException {
        int iLJJJ;
        int size;
        int iLJJJIL;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ2;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ3;
        RecyclerView recyclerView;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ4;
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ4 = interfaceC2262671DaY.LJJJJ()) != null) {
            interfaceC2262731DaeLJJJJ4.isMyProfile();
        }
        InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
        boolean zIsMyProfile = false;
        if (interfaceC2262671DaY2 != null) {
            iLJJJ = interfaceC2262671DaY2.LJJJ();
        } else {
            iLJJJ = 0;
        }
        InterfaceC2262671DaY interfaceC2262671DaY3 = this.d;
        RecyclerView.LayoutManager layoutManager = null;
        if (interfaceC2262671DaY3 != null && (interfaceC2262731DaeLJJJJ3 = interfaceC2262671DaY3.LJJJJ()) != null && (recyclerView = interfaceC2262731DaeLJJJJ3.getRecyclerView()) != null) {
            layoutManager = recyclerView.getLayoutManager();
        }
        if (layoutManager == null) {
            C2262751Dag c2262751Dag = new C2262751Dag();
            c2262751Dag.LIZ = iLJJJ;
            c2262751Dag.LIZIZ = 1;
            ApiServerException apiServerException = new ApiServerException(18);
            apiServerException.setErrorMsg("listView or layoutManager is null");
            c2262751Dag.LIZLLL = apiServerException;
            C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
            C19361110i6 c19361110i6LJIIJ = LJIIJ();
            if (c19361110i6LJIIJ != null) {
                c19361110i6LJIIJ.LJI(c19361310i8LIZ);
            }
            InterfaceC2262671DaY interfaceC2262671DaY4 = this.d;
            if (interfaceC2262671DaY4 != null && (interfaceC2262731DaeLJJJJ2 = interfaceC2262671DaY4.LJJJJ()) != null) {
                zIsMyProfile = interfaceC2262731DaeLJJJJ2.isMyProfile();
            }
            C19361010i5 c19361010i5LIZ = C19348110g0.LIZ(zIsMyProfile);
            if (c19361010i5LIZ != null) {
                c19361010i5LIZ.LIZJ(c19361310i8LIZ);
                return;
            }
            return;
        }
        if (list != null && !list.isEmpty()) {
            size = list.size();
        } else {
            size = 0;
        }
        C2262751Dag c2262751Dag2 = new C2262751Dag();
        c2262751Dag2.LIZ = iLJJJ;
        c2262751Dag2.LIZIZ = 1;
        InterfaceC2262671DaY interfaceC2262671DaY5 = this.d;
        if (interfaceC2262671DaY5 != null) {
            iLJJJIL = interfaceC2262671DaY5.LJJJIL();
        } else {
            iLJJJIL = 0;
        }
        c2262751Dag2.LJIIL = iLJJJIL;
        c2262751Dag2.LJ = size;
        c2262751Dag2.LJIIIZ = this.e;
        c2262751Dag2.LJIIJ = 0;
        C19361310i8 c19361310i8LIZ2 = c2262751Dag2.LIZ();
        C19361110i6 c19361110i6LJIIJ2 = LJIIJ();
        if (c19361110i6LJIIJ2 != null) {
            c19361110i6LJIIJ2.LJII(c19361310i8LIZ2);
        }
        InterfaceC2262671DaY interfaceC2262671DaY6 = this.d;
        if (interfaceC2262671DaY6 != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY6.LJJJJ()) != null) {
            zIsMyProfile = interfaceC2262731DaeLJJJJ.isMyProfile();
        }
        C19361010i5 c19361010i5LIZ2 = C19348110g0.LIZ(zIsMyProfile);
        if (c19361010i5LIZ2 == null) {
            return;
        }
        c19361010i5LIZ2.LIZLLL(c19361310i8LIZ2);
    }

    public final void LJIIL(int i, List<Aweme> list) throws JSONException {
        int iLJJJ;
        AbstractC1328450kZ6 adapter;
        int iLJJJJZ;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        if (list == null) {
            return;
        }
        InterfaceC2262671DaY interfaceC2262671DaY = this.d;
        if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null) {
            interfaceC2262731DaeLJJJJ.isMyProfile();
        }
        InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
        if (interfaceC2262671DaY2 != null) {
            iLJJJ = interfaceC2262671DaY2.LJJJ();
        } else {
            iLJJJ = 0;
        }
        InterfaceC2262671DaY interfaceC2262671DaY3 = this.d;
        if (interfaceC2262671DaY3 != null) {
            adapter = interfaceC2262671DaY3.getAdapter();
        } else {
            adapter = null;
        }
        boolean z = adapter instanceof C2261671DXm;
        C2262751Dag c2262751Dag = new C2262751Dag();
        c2262751Dag.LIZ = iLJJJ;
        c2262751Dag.LIZIZ = 4;
        c2262751Dag.LJ = i;
        InterfaceC2262671DaY interfaceC2262671DaY4 = this.d;
        if (interfaceC2262671DaY4 != null) {
            iLJJJJZ = interfaceC2262671DaY4.LJJJJZ();
        } else {
            iLJJJJZ = 0;
        }
        c2262751Dag.LJIIL = iLJJJJZ;
        c2262751Dag.LJFF = 0L;
        c2262751Dag.LJIIIZ = this.e;
        c2262751Dag.LJIIJ = 0;
        c2262751Dag.LJIIJJI = false;
        C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
        C19361110i6 c19361110i6LJIIJ = LJIIJ();
        if (c19361110i6LJIIJ != null) {
            c19361110i6LJIIJ.LJII(c19361310i8LIZ);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    public final void LJI(Fragment fragment, Fragment root, InterfaceC2262671DaY interfaceC2262671DaY) {
        InterfaceC2262881Dat interfaceC2262881Dat;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        super.LJI(fragment, root, interfaceC2262671DaY);
        if (C1DZZ.LIZ(this) && (interfaceC2262881Dat = (InterfaceC2262881Dat) LIZJ(InterfaceC2262881Dat.class)) != null) {
            interfaceC2262881Dat.Ci1((InterfaceC2263061DbB) this.f.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) throws JSONException {
        C411350Fxq c411350Fxq;
        C039L c039l;
        int iLJJJ;
        C039L c039l2;
        InterfaceC2262731Dae interfaceC2262731DaeLJJJJ;
        C411660FyL c411660FyL;
        Exception exc = null;
        list = null;
        List<Aweme> list = null;
        exc = null;
        Exception exc2 = null;
        exc = null;
        if (i == 101) {
            if (!C1DZZ.LIZ(this)) {
                this.e = 1;
                if ((c039g instanceof C411660FyL) && (c411660FyL = (C411660FyL) c039g) != null) {
                    list = c411660FyL.LIZ;
                }
                LJIIIZ(list);
                return;
            }
            return;
        }
        if (i == 102) {
            if (!C1DZZ.LIZ(this)) {
                InterfaceC2262671DaY interfaceC2262671DaY = this.d;
                if (interfaceC2262671DaY != null && (interfaceC2262731DaeLJJJJ = interfaceC2262671DaY.LJJJJ()) != null) {
                    interfaceC2262731DaeLJJJJ.isMyProfile();
                }
                InterfaceC2262671DaY interfaceC2262671DaY2 = this.d;
                int iLJJJJZ = 0;
                if (interfaceC2262671DaY2 != null) {
                    iLJJJ = interfaceC2262671DaY2.LJJJ();
                } else {
                    iLJJJ = 0;
                }
                C2262751Dag c2262751Dag = new C2262751Dag();
                c2262751Dag.LIZ = iLJJJ;
                c2262751Dag.LIZIZ = 4;
                InterfaceC2262671DaY interfaceC2262671DaY3 = this.d;
                if (interfaceC2262671DaY3 != null) {
                    iLJJJJZ = interfaceC2262671DaY3.LJJJJZ();
                }
                c2262751Dag.LJIIL = iLJJJJZ;
                if ((c039g instanceof C039L) && (c039l2 = (C039L) c039g) != null) {
                    exc2 = c039l2.LIZ;
                }
                c2262751Dag.LIZLLL = exc2;
                C19361310i8 c19361310i8LIZ = c2262751Dag.LIZ();
                C19361110i6 c19361110i6LJIIJ = LJIIJ();
                if (c19361110i6LJIIJ != null) {
                    c19361110i6LJIIJ.LJI(c19361310i8LIZ);
                    return;
                }
                return;
            }
            return;
        }
        if (i == 103) {
            if (!C1DZZ.LIZ(this)) {
                if ((c039g instanceof C039L) && (c039l = (C039L) c039g) != null) {
                    exc = c039l.LIZ;
                }
                LJIILIIL(exc);
                return;
            }
            return;
        }
        if (i == 104 && !C1DZZ.LIZ(this) && (c039g instanceof C411350Fxq) && (c411350Fxq = (C411350Fxq) c039g) != null) {
            LJIIL(c411350Fxq.LIZIZ, c411350Fxq.LIZJ);
        }
    }
}
