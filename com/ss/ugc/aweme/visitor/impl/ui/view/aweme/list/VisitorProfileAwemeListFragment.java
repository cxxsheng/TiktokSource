package com.ss.ugc.aweme.visitor.impl.ui.view.aweme.list;

import X.C1017930cUG;
import X.C1328290kYq;
import X.C14HE;
import X.C290610BKm;
import X.C359600DwZ;
import X.C874370YBs;
import X.C920003bv;
import X.InterfaceC1017920cUF;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS50S0100000_13;
import android.graphics.Rect;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.MtEmptyView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import com.ss.ugc.aweme.visitor.impl.ui.presenter.VisitorProfileAwemeListViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS840S0100000_9;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes6.dex */
public final class VisitorProfileAwemeListFragment extends AmeBaseFragment implements InterfaceC1017920cUF {
    public RecyclerView c;
    public DmtStatusView d;
    public DmtStatusView.Builder e;
    public boolean h;
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 755));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS840S0100000_9(this, 626));
    public final C359600DwZ j = new RecyclerView.ItemDecoration() { // from class: X.0DwZ
        @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
        public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
            GridLayoutManager gridLayoutManager;
            GridLayoutManager.LayoutParams layoutParams;
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
            if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
                ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                if ((layoutParams2 instanceof GridLayoutManager.LayoutParams) && (layoutParams = (GridLayoutManager.LayoutParams) layoutParams2) != null) {
                    int spanCount = gridLayoutManager.getSpanCount();
                    if (1 == layoutParams.getSpanSize()) {
                        int spanIndex = layoutParams.getSpanIndex();
                        outRect.left = (spanIndex * iRoundToInt) / spanCount;
                        outRect.right = iRoundToInt - (((spanIndex + 1) * iRoundToInt) / spanCount);
                        outRect.top = iRoundToInt;
                    }
                }
            }
        }
    };
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 756));

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/ugc/aweme/visitor/impl/ui/view/aweme/list/VisitorProfileAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VisitorProfileAwemeListFragment";
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return this.h;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        EventBusWrapper.unregister(this);
    }

    public final C874370YBs uV() {
        return (C874370YBs) this.f.getValue();
    }

    public final VisitorProfileAwemeListViewModel vV() {
        return (VisitorProfileAwemeListViewModel) this.g.getValue();
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        if (this.h) {
            uV().showLoadMoreLoading();
            uV().setShowFooter(true);
            uV().getClass();
            vV().Yk1(null);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        this.h = z;
        if (!z) {
            uV().o = null;
            uV().setShowFooter(true);
            uV().LLLLLLLLLL();
            return;
        }
        uV().o = null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onAwemeDiggEvent(C1328290kYq event) {
        Aweme aweme;
        boolean z;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ()) {
            Object obj = event.LIZIZ;
            if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
                List<Aweme> value = vV().c.getValue();
                if (value == null) {
                    value = new ArrayList<>();
                }
                Iterator<Aweme> it = value.iterator();
                int i = 0;
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(it.next().getAid(), aweme.getAid())) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                if (i != -1) {
                    z = true;
                } else {
                    z = false;
                }
                int i2 = event.LIZ;
                if (i2 == 1) {
                    if (!z) {
                        value.add(0, aweme);
                    }
                } else if (i2 == 2 && z) {
                    value.remove(i);
                }
                vV().c.setValue(value);
                uV().notifyDataSetChanged();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        RecyclerView recyclerView = null;
        if (getContext() != null) {
            View view2 = getView();
            if (view2 != null) {
                dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.bh5);
            } else {
                dmtStatusView = null;
            }
            this.d = dmtStatusView;
            DmtStatusView.Builder builder = new DmtStatusView.Builder(getContext());
            this.e = builder;
            builder.useDefaultLoadingView();
            View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d44d8, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.zt__res_0x7f0aa846), new ACListenerS50S0100000_13(this, 268));
            DmtStatusView.Builder builder2 = this.e;
            if (builder2 != null) {
                builder2.setEmptyView(viewInflate);
            }
            MtEmptyView mtEmptyViewLIZ = MtEmptyView.LIZ(getContext());
            DmtDefaultStatus.Builder builder3 = new DmtDefaultStatus.Builder(getContext());
            builder3.desc(R.string.__res_0x7f110ad1);
            mtEmptyViewLIZ.setStatus(builder3.build());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mtEmptyViewLIZ, new ACListenerS43S0100000_6(this, 621));
            DmtStatusView.Builder builder4 = this.e;
            if (builder4 != null) {
                builder4.setErrorView(mtEmptyViewLIZ);
            }
            DmtStatusView dmtStatusView2 = this.d;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setBuilder(this.e);
            }
        }
        View view3 = getView();
        if (view3 != null) {
            recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.bh8);
        }
        this.c = recyclerView;
        int i = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        FragmentActivity activity = getActivity();
        c14he.getClass();
        int iLJ = C14HE.LJ(activity);
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 != null) {
            recyclerView2.setPadding(0, 0, 0, iLJ);
        }
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 != null) {
            recyclerView3.setLayoutManager(new WrapGridLayoutManager(getActivity(), 3));
            recyclerView3.setAdapter(uV());
            recyclerView3.setOnFlingListener(new C1017930cUG(this.c, this));
            recyclerView3.addItemDecoration(this.j);
        }
        vV().e.observe(getViewLifecycleOwner(), new C290610BKm(new ALambdaS897S0100000_13(this, 675)));
        vV().f.observe(getViewLifecycleOwner(), new C290610BKm(new ALambdaS897S0100000_13(this, 676)));
        vV().d.observe(getViewLifecycleOwner(), new C290610BKm(new ALambdaS897S0100000_13(this, 677)));
        vV().c.observe(getViewLifecycleOwner(), new C290610BKm(new ALambdaS897S0100000_13(this, 678)));
        DmtStatusView dmtStatusView3 = this.d;
        if (dmtStatusView3 != null) {
            dmtStatusView3.showLoading();
        }
        vV().refresh();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d44d9, viewGroup, false);
    }
}
