package com.ss.android.ugc.aweme.profile.tab2.fav_tab.component;

import X.AbstractC2262411Da8;
import X.C039G;
import X.C0O4K;
import X.C10RN;
import X.C112J;
import X.C112K;
import X.C1DZN;
import X.C1DZZ;
import X.C2262181DZl;
import X.InterfaceC2262541DaL;
import X.InterfaceC2262671DaY;
import X.InterfaceC2262881Dat;
import X.InterfaceC2263211DbQ;
import X.InterfaceC2263371Dbg;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.fav_tab.component.FavTabComponent;
import com.ss.android.ugc.aweme.profile.tab3.core.FireFoxAwemeListFragment;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileFavTabVisibleTrigger;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FavTabComponent extends AbsTabComponent implements InterfaceC2263211DbQ {
    public static final /* synthetic */ Collection f;
    public C2262181DZl e;

    static {
        ArrayList arrayList = new ArrayList(3);
        f = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_RECYCLERVIEW_LAYOUT_COMPLETED, false, "onRecyclerViewLayoutCompleted"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return f;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "FavTabComponent";
    }

    @Override // X.InterfaceC2263211DbQ
    public final C1DZN jq() {
        FireFoxAwemeListFragment fireFoxAwemeListFragment;
        if (this.e == null) {
            Fragment fragment = this.b;
            if ((fragment instanceof FireFoxAwemeListFragment) && (fireFoxAwemeListFragment = (FireFoxAwemeListFragment) fragment) != null) {
                this.e = new C2262181DZl(fireFoxAwemeListFragment);
            }
        }
        return this.e;
    }

    @Override // X.InterfaceC2263211DbQ
    public final boolean tryRefreshList() {
        AbstractC2262411Da8 abstractC2262411Da8;
        Fragment fragment = this.b;
        if (!(fragment instanceof FireFoxAwemeListFragment) || !(fragment instanceof FireFoxAwemeListFragment) || (abstractC2262411Da8 = (AbstractC2262411Da8) fragment) == null) {
            return false;
        }
        return abstractC2262411Da8.tryRefreshList();
    }

    @Override // X.InterfaceC2263211DbQ
    public final void onItemDeleted(int i) {
        AbstractC2262411Da8 abstractC2262411Da8;
        if (C1DZZ.LIZ(this)) {
            InterfaceC2262881Dat interfaceC2262881Dat = (InterfaceC2262881Dat) LIZJ(InterfaceC2262881Dat.class);
            if (interfaceC2262881Dat != null) {
                interfaceC2262881Dat.onItemDeleted(i);
                return;
            }
            return;
        }
        Fragment fragment = this.b;
        if ((fragment instanceof FireFoxAwemeListFragment) && (fragment instanceof FireFoxAwemeListFragment) && (abstractC2262411Da8 = (AbstractC2262411Da8) fragment) != null) {
            abstractC2262411Da8.onItemDeleted(i);
        }
    }

    @Override // X.InterfaceC2263211DbQ
    public final void onItemInserted(List<Aweme> list, int i) {
        AbstractC2262411Da8 abstractC2262411Da8;
        if (C1DZZ.LIZ(this)) {
            InterfaceC2262881Dat interfaceC2262881Dat = (InterfaceC2262881Dat) LIZJ(InterfaceC2262881Dat.class);
            if (interfaceC2262881Dat != null) {
                interfaceC2262881Dat.onItemInserted(list, 0);
                return;
            }
            return;
        }
        Fragment fragment = this.b;
        if ((fragment instanceof FireFoxAwemeListFragment) && (abstractC2262411Da8 = (AbstractC2262411Da8) fragment) != null) {
            abstractC2262411Da8.onItemInserted(list, 0);
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    public final void LJI(Fragment fragment, Fragment root, InterfaceC2262671DaY interfaceC2262671DaY) {
        InterfaceC2262541DaL interfaceC2262541DaL;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(root, "root");
        super.LJI(fragment, root, interfaceC2262671DaY);
        if (C1DZZ.LIZ(this) && (interfaceC2262541DaL = (InterfaceC2262541DaL) LIZJ(InterfaceC2262541DaL.class)) != null) {
            interfaceC2262541DaL.sE0(new InterfaceC2263371Dbg() { // from class: X.1DZY
                @Override // X.InterfaceC2263371Dbg
                public final void LJFF(RecyclerView.ViewHolder viewHolder) {
                }

                @Override // X.InterfaceC2263371Dbg
                public final void LLJILJILJ() {
                    RecyclerView recyclerViewLJIJI;
                    RecyclerView.LayoutManager layoutManager;
                    Fragment fragment2;
                    FavTabComponent favTabComponent = this.LIZ;
                    C2262181DZl c2262181DZl = favTabComponent.e;
                    if (c2262181DZl != null && (recyclerViewLJIJI = c2262181DZl.LJIJI()) != null && (layoutManager = recyclerViewLJIJI.getLayoutManager()) != null && layoutManager.getChildCount() > 0 && (fragment2 = favTabComponent.b) != null) {
                        ((C10RN) ViewModelProviders.of(fragment2).get(C10RN.class)).c.setValue(Boolean.TRUE);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        C2262181DZl c2262181DZl;
        RecyclerView recyclerViewLJIJI;
        RecyclerView.LayoutManager layoutManager;
        Fragment fragment;
        if (i == 101) {
            if (!C1DZZ.LIZ(this) && (c2262181DZl = this.e) != null && (recyclerViewLJIJI = c2262181DZl.LJIJI()) != null && (layoutManager = recyclerViewLJIJI.getLayoutManager()) != null && layoutManager.getChildCount() > 0 && (fragment = this.b) != null) {
                ((C10RN) ViewModelProviders.of(fragment).get(C10RN.class)).c.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        if (i == 102) {
            EventBusWrapper.register(this);
            FragmentActivity fragmentActivityLIZLLL = LIZLLL();
            Fragment fragment2 = this.b;
            if (fragmentActivityLIZLLL != null && fragment2 != null) {
                PopViewManager.LJIIJJI(C112K.LIZ(C112J.LIZJ, fragmentActivityLIZLLL, fragment2), ProfileFavTabVisibleTrigger.LIZ);
                return;
            }
            return;
        }
        if (i == 103) {
            EventBusWrapper.unregister(this);
        }
    }
}
