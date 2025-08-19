package com.ss.android.ugc.aweme.profile.tab2.collect_tab.component;

import X.C039G;
import X.C0O4K;
import X.C10J8;
import X.C10RM;
import X.C10RN;
import X.C1DZJ;
import X.C2261681DXn;
import X.C2262441DaB;
import X.C2262631DaU;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectTabVideoFragment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes44.dex */
public final class CollectVideoTabComponent extends AbsTabComponent implements C10RM {
    public static final /* synthetic */ Collection f;
    public C2262631DaU e;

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
        return "CollectVideoTabComponent";
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1DaU] */
    @Override // X.C10RM
    public final C1DZJ xn() {
        final CollectTabVideoFragment collectTabVideoFragment;
        if (this.e == null) {
            Fragment fragment = this.b;
            if ((fragment instanceof CollectTabVideoFragment) && (collectTabVideoFragment = (CollectTabVideoFragment) fragment) != null) {
                this.e = new C1DZJ(collectTabVideoFragment) { // from class: X.1DaU
                    public final CollectTabVideoFragment a;

                    @Override // X.C1DZJ
                    public final String AT0() {
                        return this.a.AT0();
                    }

                    @Override // X.C1DZJ
                    public final RecyclerView LJIJI() {
                        return this.a.o;
                    }

                    @Override // X.C1DZJ
                    public final C1332540kfh LJJJJ() {
                        return this.a.v1;
                    }

                    @Override // X.C1DZJ
                    public final boolean YG() {
                        this.a.getClass();
                        return false;
                    }

                    @Override // X.C1DZJ
                    public final C2261681DXn getAwemeAdapter() {
                        return this.a.f11861X;
                    }

                    @Override // X.C1DZJ
                    public final RecyclerView.LayoutManager getLayoutManager() {
                        return this.a.y;
                    }

                    @Override // X.C1DZJ
                    public final C2262441DaB getModel() {
                        return this.a.z.b;
                    }

                    @Override // X.C1DZJ
                    public final String getTabName() {
                        return this.a.d;
                    }

                    @Override // X.C1DZJ
                    public final String getUserId() {
                        return this.a.u;
                    }

                    @Override // X.C1DZJ
                    public final void xW() {
                        this.a.getClass();
                    }

                    @Override // X.C1DZJ
                    public final Integer LJJJ() {
                        return Integer.valueOf(this.a.K);
                    }

                    @Override // X.C1DZJ
                    public final Boolean P0() {
                        return Boolean.valueOf(this.a.F);
                    }

                    @Override // X.C1DZJ
                    public final Boolean isMyProfile() {
                        return Boolean.valueOf(this.a.L);
                    }

                    @Override // X.C1DZJ
                    public final Boolean isViewValid() {
                        return Boolean.valueOf(this.a.isViewValid());
                    }

                    @Override // X.C1DZJ
                    public final int uU0() {
                        RecyclerView.LayoutManager layoutManager = this.a.y;
                        if (layoutManager instanceof GridLayoutManager) {
                            return ((GridLayoutManager) layoutManager).getSpanCount();
                        }
                        if (layoutManager instanceof StaggeredGridLayoutManager) {
                            return ((StaggeredGridLayoutManager) layoutManager).getSpanCount();
                        }
                        return 1;
                    }

                    {
                        Intrinsics.checkNotNullParameter(collectTabVideoFragment, "fragment");
                        this.a = collectTabVideoFragment;
                    }
                };
            }
        }
        return this.e;
    }

    @Subscribe
    public final void onBatchManageEvent(C10J8 event) {
        CollectTabVideoFragment collectTabVideoFragment;
        C2261681DXn awemeAdapter;
        C2262441DaB model;
        Intrinsics.checkNotNullParameter(event, "event");
        C1DZJ c1dzjXn = xn();
        List<Aweme> items = null;
        if (c1dzjXn != null && (model = c1dzjXn.getModel()) != null) {
            items = model.getItems();
        }
        C1DZJ c1dzjXn2 = xn();
        if (c1dzjXn2 != null && (awemeAdapter = c1dzjXn2.getAwemeAdapter()) != null) {
            awemeAdapter.setData(items);
            awemeAdapter.notifyDataSetChanged();
        }
        Fragment fragment = this.b;
        if ((fragment instanceof CollectTabVideoFragment) && (collectTabVideoFragment = (CollectTabVideoFragment) fragment) != null) {
            collectTabVideoFragment.syncData();
        }
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    public final void run(int i, TabPageState tabPageState, Bundle bundle, C039G c039g, boolean z) {
        RecyclerView.LayoutManager layoutManager;
        Fragment fragment;
        Fragment parentFragment;
        if (i == 101) {
            C1DZJ c1dzjXn = xn();
            if (c1dzjXn != null && (layoutManager = c1dzjXn.getLayoutManager()) != null && layoutManager.getChildCount() > 0 && (fragment = this.b) != null && (parentFragment = fragment.getParentFragment()) != null) {
                ((C10RN) ViewModelProviders.of(parentFragment).get(C10RN.class)).a.setValue(Boolean.TRUE);
                return;
            }
            return;
        }
        if (i == 102) {
            EventBusWrapper.register(this);
        } else if (i == 103) {
            EventBusWrapper.unregister(this);
        }
    }
}
