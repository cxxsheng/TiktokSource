package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component;

import X.C1B8J;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedConfig;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes42.dex */
public final class SupportFoldComponent extends C1B8J {
    public Observer<BreakPointUpdate> b;
    public int c;

    @Override // X.C1B8J
    public final void LJIL() {
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        Observer<BreakPointUpdate> observer = this.b;
        duxWindowAdaptManager.getClass();
        DuxWindowAdaptManager.LJIJ(observer);
    }

    public SupportFoldComponent() {
        DuxWindowAdaptManager.INSTANCE.getClass();
        this.c = DuxWindowAdaptManager.LJI(null).LIZJ;
    }

    public final void LJJIIJZLJL() {
        boolean z;
        if (LJIILIIL().getArguments().LIZ.LIZ.LIZIZ) {
            int i = this.c;
            DuxWindowAdaptManager.INSTANCE.getClass();
            int iFindFirstVisibleItemPosition = 0;
            if (i != DuxWindowAdaptManager.LJI(null).LIZJ) {
                this.c = DuxWindowAdaptManager.LJI(null).LIZJ;
                z = true;
            } else {
                z = false;
            }
            Lazy lazy = DCPadHelper.LIZ;
            int iLIZ = DCPadHelper.LIZ(LJIILIIL().getContext());
            C2Feed c2Feed = ((C2FeedComponent) LJIILIIL().N20(Reflection.getOrCreateKotlinClass(C2FeedComponent.class))).q;
            if (c2Feed != null) {
                C2FeedConfig c2FeedConfig = c2Feed.b;
                if (c2FeedConfig == null || c2FeedConfig.LJJIJLIJ != iLIZ || (z && c2Feed != null)) {
                    C2FeedConfig c2FeedConfig2 = c2Feed.b;
                    if (c2FeedConfig2 != null) {
                        c2FeedConfig2.LJJIJLIJ = iLIZ;
                    }
                    RecyclerView recyclerView = c2Feed.getRecyclerView();
                    if (recyclerView != null) {
                        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                        if (layoutManager instanceof StaggeredGridLayoutManager) {
                            StaggeredGridLayoutManager staggeredGridLayoutManager = (StaggeredGridLayoutManager) layoutManager;
                            int[] iArr = new int[staggeredGridLayoutManager.getSpanCount()];
                            staggeredGridLayoutManager.findFirstVisibleItemPositions(iArr);
                            iFindFirstVisibleItemPosition = iArr[0];
                        } else if (layoutManager instanceof LinearLayoutManager) {
                            iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                        }
                        c2Feed.LJIILJJIL();
                        ((C2FeedComponent) LJIILIIL().N20(Reflection.getOrCreateKotlinClass(C2FeedComponent.class))).LJJIJL(c2Feed);
                        LifecycleOwnerKt.getLifecycleScope(LJIILIIL().getFragment()).launchWhenResumed(new SupportFoldComponent$checkColumn$1$1(recyclerView, iFindFirstVisibleItemPosition, this, null));
                    }
                }
            }
        }
    }

    @Override // X.C1B8J
    public final void LJIILL(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        LJJIIJZLJL();
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (IFoldCommonServiceDelegate.INSTANCE.isFoldDevice() || IPadCommonServiceDelegate.INSTANCE.isPad()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Fragment fragment = LJIILIIL().getFragment();
            if (!(fragment instanceof LifecycleOwner)) {
                fragment = null;
            }
            BreakPointConfig breakPointConfig = new BreakPointConfig((LifecycleOwner) fragment);
            breakPointConfig.setOrientation(3);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.1B80
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    RecyclerView recyclerView;
                    RecyclerView.Adapter adapter;
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    this.a.LJIILIIL().M70(new InterfaceC534800KrT(breakPointUpdate) { // from class: X.0ttW
                        public final BreakPointUpdate LIZ;

                        public final int hashCode() {
                            return Objects.hash(this.LIZ);
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("BreakPointChangeEvent:%s", this.LIZ);
                        }

                        {
                            Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                            this.LIZ = breakPointUpdate;
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (!(obj instanceof C1687070ttW)) {
                                return false;
                            }
                            return CheckNpe.checkEqual(new Object[]{((C1687070ttW) obj).LIZ}, new Object[]{this.LIZ});
                        }
                    }, IDispatcher.EventType.NONE);
                    if (this.a.LJIILIIL().getArguments().LIZ.LIZ.LIZIZ) {
                        this.a.LJJIIJZLJL();
                        return;
                    }
                    this.a.LJIILIIL().LIZLLL(new C2007507mw(breakPointUpdate.getPageSize().LIZJ));
                    C1B63 c1b63 = this.a.LJIILIIL().getViewContext().LIZ;
                    if (c1b63 == null || (recyclerView = c1b63.getRecyclerView()) == null || (adapter = recyclerView.getAdapter()) == null) {
                        return;
                    }
                    adapter.notifyDataSetChanged();
                }
            };
            duxWindowAdaptManager.getClass();
            this.b = DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
    }
}
