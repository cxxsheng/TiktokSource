package com.bytedance.creativex.mediaimport.view.internal.base;

import X.AbstractC1021200cZX;
import X.AbstractC1021210cZY;
import X.AbstractC1359480lN9;
import X.AbstractC2312141FVp;
import X.C0M99;
import X.C1FVW;
import X.C1FVY;
import X.C212569180m;
import X.C2311991FVa;
import X.C2312631FXm;
import X.C557390Lmo;
import X.C567970M9g;
import X.C703340Rbd;
import X.InterfaceC1360780lPF;
import X.InterfaceC21119517e2;
import X.InterfaceC212568180l;
import X.InterfaceC212570180n;
import X.InterfaceC212571180o;
import X.InterfaceC2312011FVc;
import X.InterfaceC2312021FVd;
import X.InterfaceC546960LQl;
import X.InterfaceC567960M9f;
import X.InterfaceC568420MAz;
import X.InterfaceC568440MBb;
import Y.AConsumerS137S0100000_50;
import Y.AObjectS151S0100000_13;
import Y.AObjectS185S0100000_50;
import Y.AObjectS70S0200000_13;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.AdapterListUpdateCallback;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.ListUpdateCallback;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.creativex.mediaimport.repository.api.BuiltInMaterialType;
import com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView;
import com.bytedance.creativex.mediaimport.view.internal.viewholder.MediaSelectViewHolder;
import com.bytedance.creativex.mediaimport.widget.HeaderItemDecorationAdapterFactory;
import com.ss.android.ugc.tools.CukaieManifest;
import com.ss.android.ugc.tools.utils.UIUtils;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS367S0000000_13;
import kotlin.jvm.internal.ALambdaS1032S0100000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS934S0100000_50;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class BaseMediaSelectListView<DATA> extends BaseMediaCoreListView<DATA> implements InterfaceC1360780lPF<DATA> {
    public final InterfaceC546960LQl LJIIJ;
    public final InterfaceC568420MAz<DATA> LJIIJJI;
    public final InterfaceC567960M9f<DATA> LJIIL;
    public final InterfaceC568440MBb<C0M99> LJIILIIL;
    public final C1FVW<DATA> LJIILJJIL;
    public int LJIILL;
    public C1FVY LJIILLIIL;
    public final Function3<DATA, Integer, MaterialSelectedState, Unit> LJIIZILJ;
    public final Function3<DATA, Integer, MaterialSelectedState, Unit> LJIJ;
    public final Function3<DATA, Integer, MaterialSelectedState, Unit> LJIJI;
    public final PublishSubject LJIJJ;
    public final C2311991FVa LJIJJLI;
    public final Lazy LJIL;

    /* loaded from: classes6.dex */
    public static final class ExtraMaterialSourceConfigure {
        public final Function1<? super InterfaceC546960LQl, Integer> LIZ = AFLambdaS367S0000000_13.get$arr$(25);
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final DiffUtil.Callback LJIIL(List<? extends DATA> oldList, List<? extends DATA> newList) {
        Intrinsics.checkNotNullParameter(oldList, "oldList");
        Intrinsics.checkNotNullParameter(newList, "newList");
        return null;
    }

    public abstract MediaSelectViewHolder LJIJI(ViewGroup viewGroup, int i, Function3 function3, Function3 function32);

    public final void LJIJ() {
        super.loadData();
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final AbstractC1359480lN9<DATA> LJIIJJI() {
        return new AbstractC1359480lN9<DATA>() { // from class: X.1FVS
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final int getItemViewType(int i) {
                DATA dataLJFF = this.b.LJFF().LJFF(i);
                BaseMediaSelectListView<DATA> baseMediaSelectListView = this.b;
                Function2<? super Integer, ? super DATA, Integer> function2 = baseMediaSelectListView.LJIILJJIL.LJJIJIIJI;
                if (function2 != null) {
                    return function2.invoke(Integer.valueOf(i), dataLJFF).intValue();
                }
                baseMediaSelectListView.getClass();
                return 0;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                LLLLJI(holder, i, false);
            }

            /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final androidx.recyclerview.widget.RecyclerView.ViewHolder onCreateViewHolder(android.view.ViewGroup r6, int r7) {
                /*
                    r5 = this;
                    java.lang.String r0 = "parent"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                    com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView<DATA> r2 = r5.b
                    X.1FVW<DATA> r1 = r2.LJIILJJIL
                    boolean r0 = r1.LJIJJLI
                    if (r0 == 0) goto L3b
                    kotlin.jvm.functions.Function3<DATA, java.lang.Integer, com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState, kotlin.Unit> r4 = r2.LJIJ
                Lf:
                    kotlin.jvm.functions.Function4<? super android.view.ViewGroup, ? super java.lang.Integer, ? super kotlin.jvm.functions.Function3<? super DATA, ? super java.lang.Integer, ? super com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState, kotlin.Unit>, ? super kotlin.jvm.functions.Function3<? super DATA, ? super java.lang.Integer, ? super com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState, kotlin.Unit>, ? extends androidx.recyclerview.widget.RecyclerView$ViewHolder> r3 = r1.LJJIJIIJIL
                    if (r3 == 0) goto L32
                    java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
                    com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView<DATA> r0 = r5.b
                    kotlin.jvm.functions.Function3<DATA, java.lang.Integer, com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState, kotlin.Unit> r1 = r0.LJIIZILJ
                    kotlin.jvm.functions.Function3<DATA, java.lang.Integer, com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState, kotlin.Unit> r0 = r0.LJIJI
                    java.lang.Object r3 = r3.invoke(r6, r2, r1, r0)
                    androidx.recyclerview.widget.RecyclerView$ViewHolder r3 = (androidx.recyclerview.widget.RecyclerView.ViewHolder) r3
                    if (r3 == 0) goto L32
                L25:
                    com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView<DATA> r2 = r5.b
                    android.view.View r1 = r3.itemView
                    java.lang.String r0 = "itemView"
                    kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
                    r2.LJIJJ(r1)
                    return r3
                L32:
                    com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaSelectListView<DATA> r1 = r5.b
                    kotlin.jvm.functions.Function3<DATA, java.lang.Integer, com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState, kotlin.Unit> r0 = r1.LJIJI
                    com.bytedance.creativex.mediaimport.view.internal.viewholder.MediaSelectViewHolder r3 = r1.LJIJI(r6, r7, r4, r0)
                    goto L25
                L3b:
                    kotlin.jvm.functions.Function3<DATA, java.lang.Integer, com.bytedance.creativex.mediaimport.view.internal.MaterialSelectedState, kotlin.Unit> r4 = r2.LJIIZILJ
                    goto Lf
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1FVS.onCreateViewHolder(android.view.ViewGroup, int):androidx.recyclerview.widget.RecyclerView$ViewHolder");
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i, List<Object> payloads) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(payloads, "payloads");
                LLLLJI(holder, i, !payloads.isEmpty());
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v1, types: [DATA, X.0M9j, java.lang.Object] */
            public final void LLLLJI(RecyclerView.ViewHolder holder, int i, boolean z) {
                MaterialSelectedState materialSelectedStateDV0;
                int iMg;
                boolean zMy;
                boolean zHY0;
                C1FVR c1fvr;
                DATA dataLJFF = this.b.LJFF().LJFF(i);
                BaseMediaSelectListView<DATA> baseMediaSelectListView = this.b;
                InterfaceC568420MAz<DATA> interfaceC568420MAz = baseMediaSelectListView.LJIIJJI;
                if (interfaceC568420MAz == null || (materialSelectedStateDV0 = interfaceC568420MAz.dV0(dataLJFF)) == null) {
                    materialSelectedStateDV0 = MaterialSelectedState.NON_SELECTED;
                }
                InterfaceC568420MAz<DATA> interfaceC568420MAz2 = baseMediaSelectListView.LJIIJJI;
                if (interfaceC568420MAz2 != null) {
                    iMg = interfaceC568420MAz2.mg(dataLJFF);
                } else {
                    iMg = -1;
                }
                InterfaceC568420MAz<DATA> interfaceC568420MAz3 = baseMediaSelectListView.LJIIJJI;
                if (interfaceC568420MAz3 != null) {
                    zMy = interfaceC568420MAz3.My(dataLJFF);
                } else {
                    zMy = false;
                }
                InterfaceC568420MAz<DATA> interfaceC568420MAz4 = baseMediaSelectListView.LJIIJJI;
                if (interfaceC568420MAz4 != null) {
                    zHY0 = interfaceC568420MAz4.HY0(dataLJFF);
                } else {
                    zHY0 = true;
                }
                boolean zK31 = true;
                C1CYP c1cyp = new C1CYP(materialSelectedStateDV0, iMg, z, true, zMy, zHY0);
                if (baseMediaSelectListView.LJIILJJIL.LJIL) {
                    InterfaceC568420MAz<DATA> interfaceC568420MAz5 = baseMediaSelectListView.LJIIJJI;
                    if (interfaceC568420MAz5 != null) {
                        zK31 = interfaceC568420MAz5.k31(dataLJFF);
                    }
                    MaterialSelectedState selectedState = c1cyp.LIZ;
                    int i2 = c1cyp.LIZIZ;
                    boolean z2 = c1cyp.LIZJ;
                    boolean z3 = c1cyp.LJ;
                    boolean z4 = c1cyp.LJFF;
                    Intrinsics.checkNotNullParameter(selectedState, "selectedState");
                    c1cyp = new C1CYP(selectedState, i2, z2, zK31, z3, z4);
                }
                Function4<? super RecyclerView.ViewHolder, ? super Integer, ? super DATA, ? super C1FVM, Boolean> function4 = this.b.LJIILJJIL.LJJIJIL;
                if (function4 != null && function4.invoke(holder, Integer.valueOf(i), dataLJFF, c1cyp).booleanValue()) {
                    return;
                }
                this.b.getClass();
                ?? data = (DATA) ((InterfaceC568000M9j) dataLJFF);
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(data, "data");
                if (!(holder instanceof C1FVR) || (c1fvr = (C1FVR) holder) == 0) {
                    return;
                }
                c1fvr.h2(data, i, c1cyp);
                c1fvr.c = data;
                c1fvr.d = c1cyp.LIZ;
                c1fvr.e = c1cyp.LJFF;
            }
        };
    }

    @Override // X.InterfaceC1360780lPF
    public final Observable<AbstractC2312141FVp<DATA>> LIZIZ() {
        Observable<AbstractC2312141FVp<DATA>> observable = (Observable<AbstractC2312141FVp<DATA>>) this.LJIJJ.hide();
        Intrinsics.checkNotNullExpressionValue(observable, "hide(...)");
        return observable;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1FVY] */
    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final RecyclerView.Adapter<RecyclerView.ViewHolder> LJIIIZ() {
        final AbstractC1359480lN9<DATA> abstractC1359480lN9LJFF = LJFF();
        if (this.LJIILJJIL.LJJ) {
            ?? r0 = new AbstractC1021210cZY(this, abstractC1359480lN9LJFF) { // from class: X.1FVY
                public final /* synthetic */ BaseMediaSelectListView<DATA> d;

                @Override // X.AbstractC1021210cZY
                public final RecyclerView.ViewHolder LLJLLL(ViewGroup parent) {
                    RecyclerView.ViewHolder c2277011Dxg;
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Function1<? super ViewGroup, ? extends RecyclerView.ViewHolder> function1 = this.d.LJIILJJIL.LJJII;
                    if (function1 == null || (c2277011Dxg = function1.invoke(parent)) == null) {
                        this.d.getClass();
                        c2277011Dxg = new C2277011Dxg(parent);
                    }
                    BaseMediaSelectListView<DATA> baseMediaSelectListView = this.d;
                    if (!baseMediaSelectListView.LJIILJJIL.LJJIFFI) {
                        View itemView = c2277011Dxg.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        baseMediaSelectListView.LJIJJ(itemView);
                    }
                    return c2277011Dxg;
                }

                @Override // X.AbstractC1021210cZY
                public final void LLLLL(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Function1<? super RecyclerView.ViewHolder, Boolean> function1 = this.d.LJIILJJIL.LJJIII;
                    if (function1 != null && function1.invoke(holder).booleanValue()) {
                        return;
                    }
                    this.d.getClass();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(abstractC1359480lN9LJFF, this.LJIILJJIL.LJJI);
                    Intrinsics.checkNotNullParameter(abstractC1359480lN9LJFF, "delegate");
                    this.d = this;
                }

                @Override // X.AbstractC1021210cZY, X.AbstractC1021180cZV
                public final int LLLLIL(int i, GridLayoutManager gridLayoutManager) {
                    Intrinsics.checkNotNullParameter(gridLayoutManager, "gridLayoutManager");
                    if (getItemViewType(i) == -2147483646) {
                        if (this.d.LJIILJJIL.LJJIFFI) {
                            return gridLayoutManager.getSpanCount();
                        }
                        return 1;
                    }
                    return super.LLLLIL(i, gridLayoutManager);
                }
            };
            this.LJIILLIIL = r0;
            abstractC1359480lN9LJFF = r0;
        }
        if (this.LJIILJJIL.LJJIIJ) {
            return new AbstractC1021200cZX(this, abstractC1359480lN9LJFF) { // from class: X.1FVX
                public final /* synthetic */ BaseMediaSelectListView<DATA> d;

                @Override // X.AbstractC1021200cZX
                public final void onBindFooterViewHolder(RecyclerView.ViewHolder holder) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Function1<? super RecyclerView.ViewHolder, Boolean> function1 = this.d.LJIILJJIL.LJJIJ;
                    if (function1 != null && function1.invoke(holder).booleanValue()) {
                        return;
                    }
                    this.d.getClass();
                }

                @Override // X.AbstractC1021200cZX
                public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
                    RecyclerView.ViewHolder c2277011Dxg;
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    Function1<? super ViewGroup, ? extends RecyclerView.ViewHolder> function1 = this.d.LJIILJJIL.LJJIIZI;
                    if (function1 == null || (c2277011Dxg = function1.invoke(parent)) == null) {
                        this.d.getClass();
                        c2277011Dxg = new C2277011Dxg(parent);
                    }
                    BaseMediaSelectListView<DATA> baseMediaSelectListView = this.d;
                    if (!baseMediaSelectListView.LJIILJJIL.LJJIIZ) {
                        View itemView = c2277011Dxg.itemView;
                        Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
                        baseMediaSelectListView.LJIJJ(itemView);
                    }
                    return c2277011Dxg;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(abstractC1359480lN9LJFF, this.LJIILJJIL.LJJIIJZLJL);
                    Intrinsics.checkNotNullParameter(abstractC1359480lN9LJFF, "delegate");
                    this.d = this;
                }

                @Override // X.AbstractC1021200cZX, X.AbstractC1021180cZV
                public final int LLLLIL(int i, GridLayoutManager gridLayoutManager) {
                    Intrinsics.checkNotNullParameter(gridLayoutManager, "gridLayoutManager");
                    if (getItemViewType(i) == Integer.MIN_VALUE) {
                        if (this.d.LJIILJJIL.LJJIIZ) {
                            return gridLayoutManager.getSpanCount();
                        }
                        return 1;
                    }
                    return super.LLLLIL(i, gridLayoutManager);
                }
            };
        }
        return abstractC1359480lN9LJFF;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView, X.InterfaceC1370450leq
    public final void loadData() {
        MutableLiveData mutableLiveDataLIZIZ;
        if (this.LJIILJJIL.LIZLLL) {
            InterfaceC568440MBb<C0M99> interfaceC568440MBb = this.LJIILIIL;
            if (interfaceC568440MBb != null && (mutableLiveDataLIZIZ = interfaceC568440MBb.LIZIZ()) != null) {
                mutableLiveDataLIZIZ.observe(this.LIZIZ, new AObjectS70S0200000_13(this, mutableLiveDataLIZIZ, 0));
                return;
            }
            return;
        }
        super.loadData();
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final void LJII() throws Throwable {
        InterfaceC212570180n interfaceC212570180n;
        InterfaceC212570180n interfaceC212570180n2;
        super.LJII();
        LJI().setHasFixedSize(true);
        C1FVW<DATA> c1fvw = this.LJIILJJIL;
        int screenWidth = UIUtils.getScreenWidth(this.LIZ);
        float fDip2Px = UIUtils.dip2Px(this.LIZ, c1fvw.LJIILLIIL);
        float fDip2Px2 = UIUtils.dip2Px(this.LIZ, c1fvw.LJIIZILJ);
        this.LJIILL = (int) (((screenWidth - ((r1 - 1) * fDip2Px)) - (fDip2Px2 * 2)) / c1fvw.LIZ);
        C1FVW<DATA> c1fvw2 = this.LJIILJJIL;
        InterfaceC212568180l c212569180m = c1fvw2.LJIJI;
        if (c212569180m == null) {
            c212569180m = new C212569180m(c1fvw2.LIZ, (int) UIUtils.dip2Px(CukaieManifest.LIZ(), c1fvw2.LJII), c1fvw2.LJI, (int) UIUtils.dip2Px(CukaieManifest.LIZ(), c1fvw2.LJIIIIZZ));
        }
        if ((c212569180m instanceof InterfaceC212570180n) && (interfaceC212570180n2 = (InterfaceC212570180n) c212569180m) != null) {
            interfaceC212570180n2.LIZ(this.LJIJJLI);
        }
        InterfaceC2312021FVd headerItemDecorationAdapterFactory = c1fvw2.LJIJJ;
        if (headerItemDecorationAdapterFactory == null) {
            headerItemDecorationAdapterFactory = new HeaderItemDecorationAdapterFactory(c1fvw2);
        }
        InterfaceC212568180l interfaceC212568180lLIZ = headerItemDecorationAdapterFactory.LIZ(c212569180m);
        if ((interfaceC212568180lLIZ instanceof InterfaceC212570180n) && (interfaceC212570180n = (InterfaceC212570180n) interfaceC212568180lLIZ) != null) {
            interfaceC212570180n.LIZ(this.LJIJJLI);
        }
        LJI().addItemDecoration(interfaceC212568180lLIZ.LIZJ());
        if (c1fvw2.LJIIZILJ != 0.0f) {
            ViewCompat.setPaddingRelative(LJI(), (int) UIUtils.dip2Px(this.LIZ, c1fvw2.LJIIZILJ), 0, (int) UIUtils.dip2Px(this.LIZ, c1fvw2.LJIIZILJ), 0);
        }
        RecyclerView.RecycledViewPool recycledViewPool = c1fvw2.LJIILIIL;
        if (recycledViewPool != null) {
            LJI().setRecycledViewPool(recycledViewPool);
        }
        LJI().setItemAnimator(c1fvw2.LJIJ);
        if (c1fvw2.LJ) {
            final InterfaceC2312011FVc interfaceC2312011FVc = (InterfaceC2312011FVc) this.LJIL.getValue();
            LJI().addOnScrollListener(new RecyclerView.OnScrollListener(interfaceC2312011FVc) { // from class: X.1FVb
                public final InterfaceC2312011FVc a;

                {
                    Intrinsics.checkNotNullParameter(interfaceC2312011FVc, "imageLoadingSwitcher");
                    this.a = interfaceC2312011FVc;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    if (i != 0 && i != 1) {
                        if (i == 2) {
                            this.a.LIZIZ();
                            return;
                        }
                        return;
                    }
                    this.a.LIZ();
                }
            });
        }
        if (this.LJIILJJIL.LJIIJ) {
            View viewLJ = LJ();
            Intrinsics.checkNotNull(viewLJ, "null cannot be cast to non-null type android.view.ViewGroup");
            ViewGroup content = (ViewGroup) viewLJ;
            RecyclerView recyclerView = LJI();
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
            C2312631FXm c2312631FXm = new C2312631FXm(content, recyclerView, new C557390Lmo(recyclerView, new ALambdaS897S0100000_13(this, (BaseMediaSelectListView<Object>) 39)), (InterfaceC2312011FVc) this.LJIL.getValue(), this.LJIILJJIL.LJIIL);
            c2312631FXm.LIZJ();
            Observable<T> observableHide = c2312631FXm.LJ.hide();
            Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
            observableHide.subscribe(new AConsumerS137S0100000_50(this, 15), C567970M9g.LIZ);
        }
        LifecycleOwner lifecycleOwner = this.LIZIZ;
        InterfaceC568420MAz<DATA> interfaceC568420MAz = this.LJIIJJI;
        if (interfaceC568420MAz != null) {
            interfaceC568420MAz.ps0(this.LJIIJ).observe(lifecycleOwner, new AObjectS185S0100000_50(this, 9));
            interfaceC568420MAz.JO(this.LJIIJ).observe(lifecycleOwner, new AObjectS151S0100000_13(this, 7));
            interfaceC568420MAz.o50().observe(lifecycleOwner, new AObjectS151S0100000_13(this, 8));
        }
        if (this.LJIILJJIL.LJIIIZ != 0) {
            LJ().setBackgroundResource(this.LJIILJJIL.LJIIIZ);
        }
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final int LIZLLL(int i) {
        C1FVY c1fvy;
        if (this.LJIILJJIL.LJJ && (c1fvy = this.LJIILLIIL) != null) {
            return i + c1fvy.LLLLJI();
        }
        return i;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final int LJIIIIZZ(int i) {
        C1FVY c1fvy;
        if (this.LJIILJJIL.LJJ && (c1fvy = this.LJIILLIIL) != null) {
            i -= c1fvy.LLLLJI();
        }
        return super.LJIIIIZZ(i);
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final RecyclerView.LayoutManager LJIILIIL(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.LIZ, this.LJIILJJIL.LIZ, 1, false);
        gridLayoutManager.setRecycleChildrenOnDetach(true);
        recyclerView.setItemViewCacheSize(this.LJIILJJIL.LIZIZ);
        return gridLayoutManager;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final InterfaceC21119517e2<CommonUiState> LJIILLIIL(View content) {
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC21119517e2<CommonUiState> interfaceC21119517e2LJIILLIIL = super.LJIILLIIL(content);
        ((C703340Rbd) interfaceC21119517e2LJIILLIIL).LIZ(CommonUiState.EMPTY, new ALambdaS934S0100000_50(this, 60));
        return interfaceC21119517e2LJIILLIIL;
    }

    public final void LJIJJ(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        C1FVW<DATA> c1fvw = this.LJIILJJIL;
        int i = this.LJIILL;
        int i2 = (int) (i * c1fvw.LJIILL);
        if (layoutParams != null) {
            if (layoutParams.width != i && layoutParams.height != i2) {
                layoutParams.width = i;
                layoutParams.height = i2;
                return;
            }
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(this.LJIILL, i2));
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMediaCoreListView
    public final ListUpdateCallback LJIILJJIL(AbstractC1359480lN9<DATA> adapter, RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(adapter, "adapter");
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        final AdapterListUpdateCallback adapterListUpdateCallback = (AdapterListUpdateCallback) super.LJIILJJIL(adapter, recyclerView);
        return new ListUpdateCallback(adapterListUpdateCallback, this) { // from class: X.1FVZ
            public final /* synthetic */ ListUpdateCallback a;
            public final /* synthetic */ ListUpdateCallback b;
            public final /* synthetic */ BaseMediaSelectListView<DATA> c;

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onChanged(int i, int i2, Object obj) {
                this.a.onChanged(i, i2, obj);
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onMoved(int i, int i2) {
                this.a.onMoved(i, i2);
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onRemoved(int i, int i2) {
                this.a.onRemoved(i, i2);
            }

            {
                this.b = adapterListUpdateCallback;
                this.c = this;
                this.a = adapterListUpdateCallback;
            }

            @Override // androidx.recyclerview.widget.ListUpdateCallback
            public final void onInserted(int i, int i2) {
                this.b.onInserted(i, i2);
                if (i == 0) {
                    BaseMediaSelectListView<DATA> baseMediaSelectListView = this.c;
                    if (baseMediaSelectListView.LJIILJJIL.LIZJ) {
                        baseMediaSelectListView.LJIIZILJ(0);
                    }
                }
            }
        };
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.1FVa] */
    public BaseMediaSelectListView(Context context, LifecycleOwner lifecycle, BuiltInMaterialType categoryType, InterfaceC568420MAz interfaceC568420MAz, InterfaceC567960M9f interfaceC567960M9f, InterfaceC568440MBb interfaceC568440MBb, ViewGroup viewGroup, boolean z, Function1 function1) {
        super(context, lifecycle, interfaceC567960M9f, viewGroup, z);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(categoryType, "categoryType");
        this.LJIIJ = categoryType;
        this.LJIIJJI = interfaceC568420MAz;
        this.LJIIL = interfaceC567960M9f;
        this.LJIILIIL = interfaceC568440MBb;
        C1FVW<DATA> c1fvw = new C1FVW<>(null);
        this.LJIILJJIL = c1fvw;
        this.LJIIZILJ = new ALambdaS1032S0100000_50(this, (BaseMediaSelectListView<Object>) 3);
        this.LJIJ = new ALambdaS1032S0100000_50(this, (BaseMediaSelectListView<Object>) 4);
        this.LJIJI = new ALambdaS1032S0100000_50(this, (BaseMediaSelectListView<Object>) 5);
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIJJ = publishSubjectCreate;
        if (function1 != null) {
            function1.invoke(c1fvw);
        }
        this.LJIJJLI = new InterfaceC212571180o(this) { // from class: X.1FVa
            public final /* synthetic */ BaseMediaSelectListView<Object> LIZ;

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC212571180o
            public final int LIZ(int i) {
                BaseMediaSelectListView<Object> baseMediaSelectListView = this.LIZ;
                C1FVW<Object> c1fvw2 = baseMediaSelectListView.LJIILJJIL;
                if (c1fvw2.LJJ && c1fvw2.LJJIFFI) {
                    return baseMediaSelectListView.LJIIIIZZ(i);
                }
                return i;
            }
        };
        this.LJIL = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, (BaseMediaSelectListView<Object>) 73));
    }
}
