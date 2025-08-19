package com.bytedance.creativex.mediaimport.view.internal.base;

import X.AbstractC1359480lN9;
import X.C703340Rbd;
import X.InterfaceC1370450leq;
import X.InterfaceC21119517e2;
import X.InterfaceC568090M9s;
import Y.AObjectS166S0100000_29;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import io.reactivex.disposables.Disposable;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class BaseMediaCoreListView<DATA> implements InterfaceC1370450leq<DATA> {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final InterfaceC568090M9s<DATA> LIZJ;
    public final ViewGroup LIZLLL;
    public final boolean LJ;
    public View LJFF;
    public RecyclerView LJI;
    public InterfaceC21119517e2<CommonUiState> LJII;
    public AbstractC1359480lN9<DATA> LJIIIIZZ;
    public Disposable LJIIIZ;

    public int LIZLLL(int i) {
        return i;
    }

    public abstract AbstractC1359480lN9<DATA> LJIIJJI();

    public abstract RecyclerView.LayoutManager LJIILIIL(RecyclerView recyclerView);

    public RecyclerView.Adapter<RecyclerView.ViewHolder> LJIIIZ() {
        return LJFF();
    }

    @Override // X.InterfaceC1370450leq
    public void loadData() {
        InterfaceC568090M9s<DATA> interfaceC568090M9s = this.LIZJ;
        if (interfaceC568090M9s != null) {
            interfaceC568090M9s.LJLIL();
        }
    }

    @Override // X.InterfaceC1370450leq
    public final View LIZ() {
        if (this.LJFF == null) {
            LJII();
        }
        return LJ();
    }

    public final View LJ() {
        View view = this.LJFF;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    public final AbstractC1359480lN9<DATA> LJFF() {
        AbstractC1359480lN9<DATA> abstractC1359480lN9 = this.LJIIIIZZ;
        if (abstractC1359480lN9 != null) {
            return abstractC1359480lN9;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataAdapter");
        return null;
    }

    public final RecyclerView LJI() {
        RecyclerView recyclerView = this.LJI;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        return null;
    }

    public LiveData<List<DATA>> LJIILL() {
        InterfaceC568090M9s<DATA> interfaceC568090M9s = this.LIZJ;
        if (interfaceC568090M9s != null) {
            return interfaceC568090M9s.getListData();
        }
        return null;
    }

    @Override // X.InterfaceC1370450leq
    public final void destroy() {
        Disposable disposable = this.LJIIIZ;
        if (disposable != null) {
            if (!disposable.isDisposed()) {
                disposable.dispose();
            }
            this.LJIIIZ = null;
        }
        InterfaceC568090M9s<DATA> interfaceC568090M9s = this.LIZJ;
        if (interfaceC568090M9s != null) {
            interfaceC568090M9s.getListData().removeObservers(this.LIZIZ);
            interfaceC568090M9s.LJIILIIL().removeObservers(this.LIZIZ);
        }
    }

    public void LJII() {
        View viewLJIIJ = LJIIJ(this.LIZLLL);
        Intrinsics.checkNotNullParameter(viewLJIIJ, "<set-?>");
        this.LJFF = viewLJIIJ;
        View content = LJ();
        Intrinsics.checkNotNullParameter(content, "content");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.qoa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        recyclerView.setLayoutManager(LJIILIIL(recyclerView));
        this.LJI = recyclerView;
        InterfaceC21119517e2<CommonUiState> interfaceC21119517e2LJIILLIIL = LJIILLIIL(LJ());
        Intrinsics.checkNotNullParameter(interfaceC21119517e2LJIILLIIL, "<set-?>");
        this.LJII = interfaceC21119517e2LJIILLIIL;
        AbstractC1359480lN9<DATA> abstractC1359480lN9LJIIJJI = LJIIJJI();
        Intrinsics.checkNotNullParameter(abstractC1359480lN9LJIIJJI, "<set-?>");
        this.LJIIIIZZ = abstractC1359480lN9LJIIJJI;
        LJI().setAdapter(LJIIIZ());
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        LiveData<List<DATA>> liveDataLJIILL = LJIILL();
        if (liveDataLJIILL != null) {
            liveDataLJIILL.observe(lifecycleOwner, new AObjectS166S0100000_29(this, 24));
        }
        InterfaceC568090M9s<DATA> interfaceC568090M9s = this.LIZJ;
        if (interfaceC568090M9s != null) {
            interfaceC568090M9s.LJIILIIL().observe(lifecycleOwner, new AObjectS166S0100000_29(this, 25));
        }
    }

    @Override // X.InterfaceC1370450leq
    public final View LIZJ(int i) {
        if (i < 0) {
            return null;
        }
        RecyclerView.LayoutManager layoutManager = LJI().getLayoutManager();
        if (!(layoutManager instanceof LinearLayoutManager) || layoutManager == null) {
            return null;
        }
        return layoutManager.findViewByPosition(LIZLLL(i));
    }

    public View LJIIJ(ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d375e, viewGroup, this.LJ);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public final void LJIIZILJ(int i) {
        int iLIZLLL;
        LinearLayoutManager linearLayoutManager;
        if (i >= 0) {
            iLIZLLL = LIZLLL(i);
        } else {
            iLIZLLL = 0;
        }
        RecyclerView.LayoutManager layoutManager = LJI().getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
            linearLayoutManager.scrollToPositionWithOffset(iLIZLLL, 0);
        }
    }

    public int LJIIIIZZ(int i) {
        if (i >= LJFF().getItemCount()) {
            if (LJFF().getItemCount() == 0) {
                return 0;
            }
            return LJFF().getItemCount() - 1;
        }
        return i;
    }

    public InterfaceC21119517e2<CommonUiState> LJIILLIIL(View content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(CommonUiState.LOADING, AFLambdaS387S0000000_29.get$arr$(7)), TuplesKt.to(CommonUiState.EMPTY, AFLambdaS387S0000000_29.get$arr$(9)));
        Context context = content.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C703340Rbd c703340Rbd = new C703340Rbd(context, mapMapOf, CommonUiState.NONE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c703340Rbd, new FrameLayout.LayoutParams(-1, -1));
        View viewLJ = LJ();
        Intrinsics.checkNotNull(viewLJ, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) viewLJ).addView(c703340Rbd);
        return c703340Rbd;
    }

    public DiffUtil.Callback LJIIL(final List<? extends DATA> oldList, final List<? extends DATA> newList) {
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        return new DiffUtil.Callback() { // from class: X.0lPB
            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return newList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return oldList.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final Object getChangePayload(int i, int i2) {
                return C1360750lPC.LIZ;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return Intrinsics.areEqual(oldList.get(i), newList.get(i2));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                if (oldList.get(i) == newList.get(i2)) {
                    return true;
                }
                return false;
            }
        };
    }

    public ListUpdateCallback LJIILJJIL(AbstractC1359480lN9<DATA> adapter, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        return new AdapterListUpdateCallback(adapter);
    }

    public BaseMediaCoreListView(Context context, LifecycleOwner lifecycle, InterfaceC568090M9s<DATA> interfaceC568090M9s, ViewGroup viewGroup, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LIZ = context;
        this.LIZIZ = lifecycle;
        this.LIZJ = interfaceC568090M9s;
        this.LIZLLL = viewGroup;
        this.LJ = z;
    }
}
