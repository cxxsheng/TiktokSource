package com.bytedance.creativex.mediaimport.view.internal.base;

import X.AbstractC1021200cZX;
import X.AbstractC1021210cZY;
import X.AbstractC1359480lN9;
import X.AbstractC1758160vkB;
import X.C0MD9;
import X.C0U20;
import X.C1FV0;
import X.C1FV1;
import X.C1FV2;
import X.InterfaceC21119517e2;
import X.InterfaceC568420MAz;
import Y.AConsumerS137S0100000_50;
import Y.AObjectS185S0100000_50;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialSelectionListView;
import com.bytedance.creativex.mediaimport.view.internal.selector.CenterLayoutManager;
import com.bytedance.creativex.mediaimport.view.internal.selector.MaterialSelectionItemMovedCallback;
import com.bytedance.creativex.mediaimport.view.internal.viewholder.SelectionListViewHolder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import io.reactivex.Observable;
import io.reactivex.subjects.BehaviorSubject;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1032S0100000_50;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class BaseMaterialSelectionListView<DATA> extends BaseMediaCoreListView<DATA> {
    public final InterfaceC568420MAz<DATA> LJIIJ;
    public final C1FV0 LJIIJJI;
    public final BehaviorSubject<C0MD9<DATA>> LJIIL;
    public final BehaviorSubject<AbstractC1758160vkB> LJIILIIL;
    public C1FV2 LJIILJJIL;
    public C1FV1 LJIILL;
    public final Function3<DATA, Integer, MaterialSelectedState, Unit> LJIILLIIL;
    public final Function3<DATA, Integer, MaterialSelectedState, Unit> LJIIZILJ;

    public abstract SelectionListViewHolder LJIJ(ViewGroup viewGroup, int i, Function3 function3, Function3 function32);

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final AbstractC1359480lN9<DATA> LJIIJJI() {
        return new AbstractC1359480lN9<DATA>() { // from class: X.1FUx
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                LLLLJI(holder, i, false);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                BaseMaterialSelectionListView<DATA> baseMaterialSelectionListView = this.b;
                return baseMaterialSelectionListView.LJIJ(parent, i, baseMaterialSelectionListView.LJIILLIIL, baseMaterialSelectionListView.LJIIZILJ);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                LLLLJI(holder, i, !payloads.isEmpty());
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r3v1, types: [DATA, X.0M9j, java.lang.Object] */
            public final void LLLLJI(RecyclerView.ViewHolder holder, int i, boolean z) {
                MaterialSelectedState materialSelectedStateDV0;
                SelectionListViewHolder selectionListViewHolder;
                DATA dataLJFF = this.b.LJFF().LJFF(i);
                BaseMaterialSelectionListView<DATA> baseMaterialSelectionListView = this.b;
                MaterialSelectedState materialSelectedStateLJIJI = baseMaterialSelectionListView.LJIJI(dataLJFF);
                InterfaceC568420MAz<DATA> interfaceC568420MAz = baseMaterialSelectionListView.LJIIJ;
                if (interfaceC568420MAz == null || (materialSelectedStateDV0 = interfaceC568420MAz.dV0(dataLJFF)) == null) {
                    materialSelectedStateDV0 = MaterialSelectedState.NON_SELECTED;
                }
                C1CYF c1cyf = new C1CYF(materialSelectedStateLJIJI, materialSelectedStateDV0, z);
                this.b.getClass();
                ?? data = (DATA) ((InterfaceC568000M9j) dataLJFF);
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                if ((holder instanceof SelectionListViewHolder) && (selectionListViewHolder = (SelectionListViewHolder) holder) != null) {
                    C1FV6 c1fv6 = (C1FV6) selectionListViewHolder.c.getValue();
                    if (c1fv6 != 0) {
                        c1fv6.LIZ(i, data, c1cyf);
                    }
                    selectionListViewHolder.a = data;
                    selectionListViewHolder.b = c1cyf.LIZIZ;
                }
            }
        };
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final LiveData<List<DATA>> LJIILL() {
        InterfaceC568420MAz<DATA> interfaceC568420MAz = this.LJIIJ;
        if (interfaceC568420MAz != null) {
            return interfaceC568420MAz.Q71();
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1FV1, androidx.recyclerview.widget.RecyclerView$Adapter<androidx.recyclerview.widget.RecyclerView$ViewHolder>] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1FV2] */
    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> LJIIIZ() {
        AbstractC1359480lN9<DATA> abstractC1359480lN9LJFF = LJFF();
        if (this.LJIIJJI.LIZLLL) {
            ?? r0 = new AbstractC1021210cZY(this, abstractC1359480lN9LJFF) { // from class: X.1FV2
                public final /* synthetic */ BaseMaterialSelectionListView<DATA> d;

                @Override // X.AbstractC1021210cZY
                public final RecyclerView.ViewHolder LLJLLL(ViewGroup parent) {
                    RecyclerView.ViewHolder viewHolderInvoke;
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Function1<? super ViewGroup, ? extends RecyclerView.ViewHolder> function1 = this.d.LJIIJJI.LJ;
                    if (function1 != null && (viewHolderInvoke = function1.invoke(parent)) != null) {
                        return viewHolderInvoke;
                    }
                    this.d.getClass();
                    return new C2277011Dxg(parent);
                }

                @Override // X.AbstractC1021210cZY
                public final void LLLLL(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Function1<? super RecyclerView.ViewHolder, Boolean> function1 = this.d.LJIIJJI.LJFF;
                    if (function1 != null && function1.invoke(holder).booleanValue()) {
                        return;
                    }
                    this.d.getClass();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(abstractC1359480lN9LJFF, true);
                    Intrinsics.checkNotNullParameter(abstractC1359480lN9LJFF, "delegate");
                    this.d = this;
                }
            };
            this.LJIILJJIL = r0;
            abstractC1359480lN9LJFF = r0;
        }
        if (this.LJIIJJI.LJI) {
            ?? r02 = new AbstractC1021200cZX(this, abstractC1359480lN9LJFF) { // from class: X.1FV1
                public final /* synthetic */ BaseMaterialSelectionListView<DATA> d;

                @Override // X.AbstractC1021200cZX
                public final void onBindFooterViewHolder(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Function1<? super RecyclerView.ViewHolder, Boolean> function1 = this.d.LJIIJJI.LJIIIIZZ;
                    if (function1 != null && function1.invoke(holder).booleanValue()) {
                        return;
                    }
                    this.d.getClass();
                }

                @Override // X.AbstractC1021200cZX
                public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
                    RecyclerView.ViewHolder viewHolderInvoke;
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Function1<? super ViewGroup, ? extends RecyclerView.ViewHolder> function1 = this.d.LJIIJJI.LJII;
                    if (function1 != null && (viewHolderInvoke = function1.invoke(parent)) != null) {
                        return viewHolderInvoke;
                    }
                    this.d.getClass();
                    return new C2277011Dxg(parent);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(abstractC1359480lN9LJFF, true);
                    Intrinsics.checkNotNullParameter(abstractC1359480lN9LJFF, "delegate");
                    this.d = this;
                }
            };
            this.LJIILL = r02;
            return r02;
        }
        return abstractC1359480lN9LJFF;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public void LJII() {
        super.LJII();
        LJI().setItemAnimator(this.LJIIJJI.LIZ);
        C1FV0 c1fv0 = this.LJIIJJI;
        if (c1fv0.LIZIZ) {
            MaterialSelectionItemMovedCallback materialSelectionItemMovedCallback = new MaterialSelectionItemMovedCallback(c1fv0.LJIIIZ, c1fv0.LJIIJ, c1fv0.LJIIJJI);
            Observable<AbstractC1758160vkB> observableHide = materialSelectionItemMovedCallback.LIZIZ.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
            observableHide.subscribe(new AConsumerS137S0100000_50((Function1) new ALambdaS934S0100000_50(this, (BaseMaterialSelectionListView<Object>) 59), 14));
            new ItemTouchHelper((ItemTouchHelper.Callback) materialSelectionItemMovedCallback.LJ.getValue()).attachToRecyclerView(LJI());
        }
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        InterfaceC568420MAz<DATA> interfaceC568420MAz = this.LJIIJ;
        if (interfaceC568420MAz != null) {
            interfaceC568420MAz.Q71().observe(lifecycleOwner, new AObjectS185S0100000_50(this, 5));
            interfaceC568420MAz.ub().observe(lifecycleOwner, new AObjectS185S0100000_50(this, 6));
        }
    }

    public MaterialSelectedState LJIJI(DATA data) {
        return MaterialSelectedState.NON_SELECTED;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final InterfaceC21119517e2<CommonUiState> LJIILLIIL(View content) {
        Intrinsics.checkNotNullParameter(content, "content");
        return new InterfaceC21119517e2<CommonUiState>() { // from class: X.0lNA
            @Override // X.InterfaceC21119517e2
            public final Enum getState() {
                return CommonUiState.NONE;
            }

            @Override // X.InterfaceC21119517e2
            public final void setState(Enum state) {
                Intrinsics.checkNotNullParameter(state, "state");
            }
        };
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final int LIZLLL(int i) {
        C1FV2 c1fv2;
        if (this.LJIIJJI.LIZLLL && (c1fv2 = this.LJIILJJIL) != null) {
            return i + c1fv2.LLLLJI();
        }
        return i;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final RecyclerView.LayoutManager LJIILIIL(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        return new CenterLayoutManager(this.LIZ);
    }

    public void LJIJJ(boolean z) {
        C0U20.LIZIZ(LJI(), !z);
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final int LJIIIIZZ(int i) {
        C1FV2 c1fv2;
        if (this.LJIIJJI.LIZLLL && (c1fv2 = this.LJIILJJIL) != null) {
            i -= c1fv2.LLLLJI();
        }
        return super.LJIIIIZZ(i);
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public View LJIIJ(ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d3767, viewGroup, true);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseMaterialSelectionListView(Context context, LifecycleOwner lifecycle, InterfaceC568420MAz<DATA> interfaceC568420MAz, ViewGroup viewGroup, boolean z, Function1<? super C1FV0, Unit> function1) {
        super(context, lifecycle, null, viewGroup, z);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LJIIJ = interfaceC568420MAz;
        C1FV0 c1fv0 = new C1FV0(new ALambdaS907S0100000_23(this, 9), new ALambdaS907S0100000_23(this, 10));
        this.LJIIJJI = c1fv0;
        BehaviorSubject<C0MD9<DATA>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.LJIIL = behaviorSubjectCreate;
        BehaviorSubject<AbstractC1758160vkB> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.LJIILIIL = behaviorSubjectCreate2;
        this.LJIILLIIL = new ALambdaS1032S0100000_50(this, 2);
        this.LJIIZILJ = new ALambdaS1032S0100000_50(this, 1);
        if (function1 != null) {
            function1.invoke(c1fv0);
        }
    }
}
