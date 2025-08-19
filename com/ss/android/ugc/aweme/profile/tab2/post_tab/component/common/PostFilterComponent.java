package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.common;

import X.AbstractC19287710Rc;
import X.C039G;
import X.C0M64;
import X.C0O4K;
import X.C10UV;
import X.C1DZD;
import X.C565660M0j;
import X.InterfaceC19307810Yv;
import X.InterfaceC2263341Dbd;
import Y.AObjectS175S0100000_38;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.experiment.ProfileHotFilterExperiment;
import com.ss.android.ugc.aweme.profile.model.PostTabFragmentViewModel;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.model.AbsPostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import java.util.ArrayList;
import java.util.Collection;

/* loaded from: classes33.dex */
public final class PostFilterComponent extends AbsTabComponent implements InterfaceC2263341Dbd {
    public static final /* synthetic */ Collection j;
    public int e;
    public AbsPostAwemeModel f;
    public PostTabFragmentViewModel g;
    public boolean h;
    public final AObjectS175S0100000_38 i = new AObjectS175S0100000_38(this, 163);

    static {
        ArrayList arrayList = new ArrayList(3);
        j = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, TabPageState.CLEAR_DATA, false, "onClearData"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // X.InterfaceC565670M0k
    public final void eC() {
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return j;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostFilterComponent";
    }

    @Override // X.InterfaceC2263341Dbd
    public final boolean XR() {
        return this.h;
    }

    @Override // X.InterfaceC2263341Dbd
    public final int D90() {
        if (this.g != null) {
            return this.e;
        }
        return 0;
    }

    @Override // X.InterfaceC2263341Dbd
    public final void aF() {
        C0M64<Integer> c0m64Yk1;
        this.e = 0;
        PostTabFragmentViewModel postTabFragmentViewModel = this.g;
        if (postTabFragmentViewModel != null && (c0m64Yk1 = postTabFragmentViewModel.Yk1()) != null) {
            c0m64Yk1.postValue(-1);
        }
    }

    public final void LJIIIZ() {
        C1DZD c1dzdPy;
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null) {
            C10UV c10uvLLLI = c1dzdPy.LLLI();
            AbsPostAwemeModel absPostAwemeModelOT = c1dzdPy.oT();
            PostAwemeAdapter awemeAdapter = c1dzdPy.getAwemeAdapter();
            RecyclerView recyclerViewLJIJI = c1dzdPy.LJIJI();
            if (c10uvLLLI != null && c10uvLLLI.ay()) {
                if (absPostAwemeModelOT != null && absPostAwemeModelOT.LJJIJIIJIL()) {
                    absPostAwemeModelOT.LJJJ();
                }
                if (recyclerViewLJIJI != null && awemeAdapter != null) {
                    awemeAdapter.i(false);
                    if (c1dzdPy != null) {
                        c1dzdPy.m4(false);
                    }
                    awemeAdapter.h(0);
                    recyclerViewLJIJI.scrollToPosition(0);
                    if (c10uvLLLI != null) {
                        c10uvLLLI.setPinOnSticked(false);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC2263341Dbd
    public final void Cq0(boolean z) {
        this.h = z;
        PostTabFragmentViewModel postTabFragmentViewModel = this.g;
        if (postTabFragmentViewModel != null) {
            postTabFragmentViewModel.Cq0(z);
        }
    }

    @Override // X.InterfaceC2263341Dbd
    public final void Cj1(String str, String str2) {
        PostTabFragmentViewModel postTabFragmentViewModel;
        C0M64<Integer> c0m64Yk1;
        C0M64<Integer> c0m64Yk12;
        C0M64<Integer> c0m64Yk13;
        Fragment fragment = this.b;
        if (fragment != null && fragment.isAdded()) {
            PostTabFragmentViewModel postTabFragmentViewModel2 = this.g;
            if (postTabFragmentViewModel2 != null && (c0m64Yk13 = postTabFragmentViewModel2.Yk1()) != null) {
                c0m64Yk13.removeObserver(this.i);
            }
            PostTabFragmentViewModel postTabFragmentViewModel3 = this.g;
            if (postTabFragmentViewModel3 != null && (c0m64Yk12 = postTabFragmentViewModel3.Yk1()) != null) {
                c0m64Yk12.setValue(-1);
            }
        }
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        PostAwemeModel postAwemeModelMB = null;
        if (interfaceC19307810Yv != null) {
            postAwemeModelMB = interfaceC19307810Yv.MB(str, str2);
        }
        this.f = postAwemeModelMB;
        if (postAwemeModelMB != null) {
            postAwemeModelMB.E = 3;
        }
        Fragment fragment2 = this.b;
        if (fragment2 != null && fragment2.isAdded()) {
            Fragment fragment3 = this.b;
            if ((fragment3 instanceof LifecycleOwner) && fragment3 != null && (postTabFragmentViewModel = this.g) != null && (c0m64Yk1 = postTabFragmentViewModel.Yk1()) != null) {
                c0m64Yk1.observe(fragment3, this.i);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        PostTabFragmentViewModel postTabFragmentViewModel;
        PostTabFragmentViewModel postTabFragmentViewModel2;
        C0M64<Integer> c0m64Yk1;
        AbstractC19287710Rc abstractC19287710Rc;
        C565660M0j c565660M0jQq;
        if (i == 101) {
            PostTabFragmentViewModel.Companion companion = PostTabFragmentViewModel.Companion;
            Fragment fragment = this.b;
            companion.getClass();
            this.g = PostTabFragmentViewModel.Companion.LIZ(fragment);
            if (ProfileHotFilterExperiment.LIZ()) {
                Fragment fragment2 = this.b;
                if ((fragment2 instanceof AbstractC19287710Rc) && (abstractC19287710Rc = (AbstractC19287710Rc) fragment2) != null && (c565660M0jQq = abstractC19287710Rc.qq()) != null) {
                    Fragment fragment3 = this.b;
                    if ((fragment3 instanceof LifecycleOwner) && fragment3 != null) {
                        c565660M0jQq.LIZ(InterfaceC2263341Dbd.class, this, fragment3);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        if (i == 102) {
            this.e = 0;
            Cq0(false);
            return;
        }
        if (i == 103 && (postTabFragmentViewModel = this.g) != null) {
            C0M64<Integer> c0m64Yk12 = postTabFragmentViewModel.Yk1();
            if (c0m64Yk12 != null) {
                c0m64Yk12.removeObserver(this.i);
            }
            Fragment fragment4 = this.b;
            if ((fragment4 instanceof LifecycleOwner) && fragment4 != null && (postTabFragmentViewModel2 = this.g) != null && (c0m64Yk1 = postTabFragmentViewModel2.Yk1()) != null) {
                c0m64Yk1.observe(fragment4, this.i);
            }
        }
    }
}
