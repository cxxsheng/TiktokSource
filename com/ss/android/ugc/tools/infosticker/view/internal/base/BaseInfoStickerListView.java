package com.ss.android.ugc.tools.infosticker.view.internal.base;

import X.AbstractC1359230lMk;
import X.AbstractC1359480lN9;
import X.AnonymousClass0436;
import X.C1359190lMg;
import X.C1359240lMl;
import X.C1359270lMo;
import X.C1359460lN7;
import X.C1365130lWG;
import X.C1476405jT;
import X.C703340Rbd;
import X.InterfaceC1354430lF0;
import X.InterfaceC1359130lMa;
import X.InterfaceC1359640lNP;
import X.InterfaceC21119517e2;
import Y.AConsumerS116S0100000_29;
import Y.AObjectS165S0100000_28;
import Y.AObjectS166S0100000_29;
import Y.ASListenerS19S0100000_29;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.jedi.arch.Tuple3;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.infosticker.view.internal.base.BaseInfoStickerListView;
import com.ss.android.ugc.tools.net.AutoRetryManager;
import com.ss.android.ugc.tools.net.NetworkState;
import com.ss.android.ugc.tools.repository.api.CommonDataState;
import com.ss.android.ugc.tools.view.widget.state.CommonUiState;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS387S0000000_29;
import kotlin.jvm.internal.ALambdaS1014S0100000_29;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.GlobalScope;
import t.TimonTransmit;

/* loaded from: classes24.dex */
public abstract class BaseInfoStickerListView<DATA> implements InterfaceC1359640lNP<DATA> {
    public final Context LIZ;
    public final LifecycleOwner LIZIZ;
    public final InterfaceC1354430lF0<DATA> LIZJ;
    public final InterfaceC1359130lMa<DATA> LIZLLL;
    public final ViewGroup LJ;
    public final int LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;
    public final C1359240lMl LJIIJ;
    public View LJIIJJI;
    public RecyclerView LJIIL;
    public InterfaceC21119517e2<CommonUiState> LJIILIIL;
    public AbstractC1359480lN9<Tuple3<DATA, CommonDataState, Integer>> LJIILJJIL;
    public C1359190lMg LJIILL;
    public Map<DATA, ? extends Pair<? extends CommonDataState, Integer>> LJIILLIIL;
    public final PublishSubject LJIIZILJ;
    public final PublishSubject LJIJ;
    public final PublishSubject LJIJI;
    public final PublishSubject LJIJJ;
    public final PublishSubject LJIJJLI;
    public final PublishSubject LJIL;
    public final PublishSubject LJJ;
    public final PublishSubject LJJI;
    public final PublishSubject LJJIFFI;
    public final PublishSubject LJJII;
    public int LJJIII;
    public String LJJIIJ;
    public final CompositeDisposable LJJIIJZLJL;
    public final Function3<DATA, Integer, CommonDataState, Unit> LJJIIZ;
    public final Lazy LJJIIZI;

    public abstract void LJ(RecyclerView.ViewHolder viewHolder, int i, DATA data, CommonDataState commonDataState, Integer num);

    public abstract RecyclerView.ViewHolder LJI(ViewGroup viewGroup, int i, Function3<? super DATA, ? super Integer, ? super CommonDataState, Unit> function3);

    public RecyclerView.ItemDecoration LJJII() {
        return null;
    }

    public LifecycleOwner LJIIIZ() {
        return this.LIZIZ;
    }

    public int LJIIJ() {
        return this.LJFF;
    }

    @Override // X.InterfaceC1359640lNP
    public final View LIZJ() {
        return LJII();
    }

    public final View LJII() {
        View view = this.LJIIJJI;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("contentView");
        return null;
    }

    public final AbstractC1359480lN9<Tuple3<DATA, CommonDataState, Integer>> LJIIIIZZ() {
        AbstractC1359480lN9<Tuple3<DATA, CommonDataState, Integer>> abstractC1359480lN9 = this.LJIILJJIL;
        if (abstractC1359480lN9 != null) {
            return abstractC1359480lN9;
        }
        Intrinsics.throwUninitializedPropertyAccessException("dataAdapter");
        return null;
    }

    public final RecyclerView LJIIJJI() {
        RecyclerView recyclerView = this.LJIIL;
        if (recyclerView != null) {
            return recyclerView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
        return null;
    }

    public final void LJIIL() {
        LJIILJJIL();
        if (!this.LJIIIZ) {
            LJIILIIL(LJIIIZ());
        }
    }

    public final Observable<Pair<List<DATA>, Integer>> LJIILLIIL() {
        Observable<Pair<List<DATA>, Integer>> observable = (Observable<Pair<List<DATA>, Integer>>) this.LJJ.hide();
        Intrinsics.checkNotNullExpressionValue(observable, "hide(...)");
        return observable;
    }

    public final Observable<Tuple3<DATA, Integer, CommonDataState>> LJIJ() {
        Observable<Tuple3<DATA, Integer, CommonDataState>> observable = (Observable<Tuple3<DATA, Integer, CommonDataState>>) this.LJIIZILJ.hide();
        Intrinsics.checkNotNullExpressionValue(observable, "hide(...)");
        return observable;
    }

    public final Observable<Pair<DATA, Integer>> LJIJI() {
        Observable<Pair<DATA, Integer>> observable = (Observable<Pair<DATA, Integer>>) this.LJIJJLI.hide();
        Intrinsics.checkNotNullExpressionValue(observable, "hide(...)");
        return observable;
    }

    public final Observable<DATA> LJIJJ() {
        Observable<DATA> observable = (Observable<DATA>) this.LJIJI.hide();
        Intrinsics.checkNotNullExpressionValue(observable, "hide(...)");
        return observable;
    }

    public final Observable<DATA> LJIJJLI() {
        Observable<DATA> observable = (Observable<DATA>) this.LJIJ.hide();
        Intrinsics.checkNotNullExpressionValue(observable, "hide(...)");
        return observable;
    }

    public final void LJIL() {
        InterfaceC1354430lF0<DATA> interfaceC1354430lF0 = this.LIZJ;
        if (interfaceC1354430lF0 != null) {
            interfaceC1354430lF0.Z81();
        }
        this.LJJIFFI.onNext(Long.valueOf(System.currentTimeMillis()));
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0lMg, androidx.recyclerview.widget.RecyclerView$Adapter<androidx.recyclerview.widget.RecyclerView$ViewHolder>] */
    public RecyclerView.Adapter<RecyclerView.ViewHolder> LJJI() {
        if (this.LJII) {
            final AbstractC1359480lN9<Tuple3<DATA, CommonDataState, Integer>> abstractC1359480lN9LJIIIIZZ = LJIIIIZZ();
            ?? r1 = new AbstractC1359230lMk(this, abstractC1359480lN9LJIIIIZZ) { // from class: X.0lMg
                public final /* synthetic */ BaseInfoStickerListView<DATA> f;

                @Override // X.AbstractC1359230lMk
                public final RecyclerView.ViewHolder LLLLL(ViewGroup parent) {
                    Intrinsics.checkNotNullParameter(parent, "parent");
                    return this.f.LJFF(parent);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(abstractC1359480lN9LJIIIIZZ);
                    Intrinsics.checkNotNullParameter(abstractC1359480lN9LJIIIIZZ, "delegate");
                    this.f = this;
                }

                @Override // X.AbstractC1359230lMk
                public final void LLLLJI(RecyclerView.ViewHolder holder, CommonUiState loadMoreState) {
                    Intrinsics.checkNotNullParameter(holder, "holder");
                    Intrinsics.checkNotNullParameter(loadMoreState, "loadMoreState");
                    this.f.LIZLLL(holder, loadMoreState);
                }
            };
            this.LJIILL = r1;
            return r1;
        }
        return LJIIIIZZ();
    }

    @Override // X.InterfaceC1359640lNP
    public final void loadData() {
        InterfaceC1354430lF0<DATA> interfaceC1354430lF0 = this.LIZJ;
        if (interfaceC1354430lF0 != null) {
            interfaceC1354430lF0.LJLIL();
        }
        this.LJJIFFI.onNext(Long.valueOf(System.currentTimeMillis()));
    }

    public final Observable<List<Pair<DATA, Integer>>> LJIIZILJ() {
        Observable<List<T>> observableBuffer = this.LJJI.buffer(500L, TimeUnit.MILLISECONDS);
        final AFLambdaS353S0000000_1 aFLambdaS353S0000000_1 = AFLambdaS353S0000000_1.get$arr$(493);
        Observable<List<Pair<DATA, Integer>>> observableHide = observableBuffer.filter(new Predicate(aFLambdaS353S0000000_1) { // from class: X.0Ugx
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS353S0000000_1, "function");
                this.a = aFLambdaS353S0000000_1;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    public void LJIILJJIL() {
        View viewLJJIFFI = LJJIFFI(this.LJ);
        Intrinsics.checkNotNullParameter(viewLJJIFFI, "<set-?>");
        this.LJIIJJI = viewLJJIFFI;
        RecyclerView recyclerViewLJJIIJ = LJJIIJ(LJII());
        Function1<? super RecyclerView, Unit> function1 = this.LJIIJ.LIZJ;
        if (function1 != null) {
            function1.invoke(recyclerViewLJJIIJ);
        }
        Intrinsics.checkNotNullParameter(recyclerViewLJJIIJ, "<set-?>");
        this.LJIIL = recyclerViewLJJIIJ;
        C703340Rbd c703340RbdLJJIII = LJJIII(LJII());
        Function2<? super InterfaceC21119517e2<CommonUiState>, ? super Function0<Unit>, Unit> function2 = this.LJIIJ.LIZIZ;
        if (function2 != null) {
            function2.invoke(c703340RbdLJJIII, new ALambdaS860S0100000_29((BaseInfoStickerListView) this, 1267));
        }
        Intrinsics.checkNotNullParameter(c703340RbdLJJIII, "<set-?>");
        this.LJIILIIL = c703340RbdLJJIII;
        this.LJIILJJIL = new AbstractC1359480lN9<Tuple3<DATA, CommonDataState, Integer>>() { // from class: X.0lMj
            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final void onBindViewHolder(RecyclerView.ViewHolder holder, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Tuple3<DATA, CommonDataState, Integer> tuple3LJFF = LJFF(i);
                this.b.LJ(holder, i, tuple3LJFF.LIZ, tuple3LJFF.LIZIZ, tuple3LJFF.LIZJ);
            }

            @Override // androidx.recyclerview.widget.RecyclerView.Adapter
            public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int i) {
                Intrinsics.checkNotNullParameter(parent, "parent");
                BaseInfoStickerListView<DATA> baseInfoStickerListView = this.b;
                RecyclerView.ViewHolder viewHolderLJI = baseInfoStickerListView.LJI(parent, i, baseInfoStickerListView.LJJIIZ);
                Function1<? super RecyclerView.ViewHolder, Unit> function12 = this.b.LJIIJ.LIZLLL;
                if (function12 != null) {
                    function12.invoke(viewHolderLJI);
                }
                return viewHolderLJI;
            }
        };
        LJIIJJI().setAdapter(LJJI());
        RecyclerView.ItemDecoration itemDecorationLJJII = LJJII();
        if (itemDecorationLJJII != null) {
            LJIIJJI().addItemDecoration(itemDecorationLJJII);
        }
    }

    public final void LJJ() {
        LinearLayoutManager linearLayoutManager;
        if (this.LJIIIIZZ) {
            RecyclerView.LayoutManager layoutManager = LJIIJJI().getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                ArrayList arrayList = new ArrayList();
                int iLJIILL = LJIILL(linearLayoutManager.findFirstVisibleItemPosition());
                int iLJIILL2 = LJIILL(linearLayoutManager.findLastVisibleItemPosition());
                if (iLJIILL < iLJIILL2 && iLJIILL <= iLJIILL2) {
                    int i = iLJIILL;
                    while (true) {
                        Tuple3 tuple3 = (Tuple3) CollectionsKt___CollectionsKt.getOrNull(LJIIIIZZ().getData(), i);
                        if (tuple3 != null) {
                            arrayList.add(tuple3.LIZ);
                        }
                        if (i == iLJIILL2) {
                            break;
                        } else {
                            i++;
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    this.LJJ.onNext(TuplesKt.to(arrayList, Integer.valueOf(iLJIILL)));
                }
            }
        }
    }

    @Override // X.InterfaceC1359640lNP
    public void destroy() {
        InterfaceC1354430lF0<DATA> interfaceC1354430lF0 = this.LIZJ;
        if (interfaceC1354430lF0 != null) {
            interfaceC1354430lF0.getListData().removeObservers(LJIIIZ());
            interfaceC1354430lF0.LJIILIIL().removeObservers(LJIIIZ());
            interfaceC1354430lF0.c31().removeObservers(LJIIIZ());
        }
        InterfaceC1359130lMa<DATA> interfaceC1359130lMa = this.LIZLLL;
        if (interfaceC1359130lMa != null) {
            interfaceC1359130lMa.p11().removeObservers(LJIIIZ());
            interfaceC1359130lMa.WZ0().removeObservers(LJIIIZ());
            interfaceC1359130lMa.Iu().removeObservers(LJIIIZ());
        }
        AutoRetryManager autoRetryManager = (AutoRetryManager) this.LJJIIZI.getValue();
        autoRetryManager.LIZJ = false;
        Function2<NetworkState, NetworkState, Unit> observer = autoRetryManager.LIZLLL;
        Intrinsics.checkNotNullParameter(observer, "observer");
        C1476405jT.LIZIZ.getClass();
        if (!this.LJJIIJZLJL.isDisposed()) {
            this.LJJIIJZLJL.dispose();
        }
    }

    public RecyclerView.ViewHolder LJFF(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return new C1359270lMo(AnonymousClass0436.LIZ(context, new ALambdaS886S0100000_2(this, 432)));
    }

    public View LJJIFFI(ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this.LIZ), R.layout.__res_0x7f0d3733, viewGroup, this.LJI);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public int LJIILL(int i) {
        if (i >= LJIIIIZZ().getItemCount()) {
            if (LJIIIIZZ().getItemCount() == 0) {
                return 0;
            }
            return LJIIIIZZ().getItemCount() - 1;
        }
        return i;
    }

    public RecyclerView LJJIIJ(View content) {
        Intrinsics.checkNotNullParameter(content, "content");
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(content, R.id.y4r);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this.LIZ, LJIIJ(), 1, false);
        recyclerView.setItemViewCacheSize(LJIIJ());
        recyclerView.setLayoutManager(gridLayoutManager);
        Intrinsics.checkNotNull(recyclerView);
        return recyclerView;
    }

    public void LJJIIJZLJL(CommonUiState pageState) {
        Intrinsics.checkNotNullParameter(pageState, "pageState");
        InterfaceC21119517e2<CommonUiState> interfaceC21119517e2 = this.LJIILIIL;
        if (interfaceC21119517e2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pageStateView");
            interfaceC21119517e2 = null;
        }
        interfaceC21119517e2.setState(pageState);
        C1476405jT.LIZ.LIZ();
        if (pageState != CommonUiState.EMPTY && pageState != CommonUiState.ERROR) {
            if (pageState == CommonUiState.NONE) {
                C1359460lN7.LIZ.LIZ("prop_category", this.LJJIIJ, "");
                return;
            }
            return;
        }
        C1359460lN7.LIZ.LIZ("sticker", this.LJJIIJ, "");
    }

    public C703340Rbd LJJIII(View content) {
        Intrinsics.checkNotNullParameter(content, "content");
        Map mapMapOf = MapsKt__MapsKt.mapOf(TuplesKt.to(CommonUiState.LOADING, AFLambdaS387S0000000_29.get$arr$(442)), TuplesKt.to(CommonUiState.EMPTY, AFLambdaS353S0000000_1.get$arr$(494)), TuplesKt.to(CommonUiState.ERROR, new ALambdaS886S0100000_2(this, 433)));
        Context context = content.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C703340Rbd c703340Rbd = new C703340Rbd(context, mapMapOf, CommonUiState.NONE);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c703340Rbd, new FrameLayout.LayoutParams(-1, -1));
        View viewLJII = LJII();
        Intrinsics.checkNotNull(viewLJII, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) viewLJII).addView(c703340Rbd);
        return c703340Rbd;
    }

    public void LJIILIIL(LifecycleOwner lifecycleOwner) {
        MutableLiveData mutableLiveDataIu;
        MutableLiveData mutableLiveDataWZ0;
        MutableLiveData mutableLiveDataP11;
        InterfaceC1354430lF0<DATA> interfaceC1354430lF0;
        LiveData<CommonUiState> liveDataC31;
        LiveData<CommonUiState> liveDataLJIILIIL;
        LiveData<List<DATA>> listData;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        InterfaceC1354430lF0<DATA> interfaceC1354430lF02 = this.LIZJ;
        if (interfaceC1354430lF02 != null && (listData = interfaceC1354430lF02.getListData()) != null) {
            listData.observe(lifecycleOwner, new AObjectS166S0100000_29(this, 254));
        }
        InterfaceC1354430lF0<DATA> interfaceC1354430lF03 = this.LIZJ;
        if (interfaceC1354430lF03 != null && (liveDataLJIILIIL = interfaceC1354430lF03.LJIILIIL()) != null) {
            C1365130lWG.LIZ(liveDataLJIILIIL, GlobalScope.INSTANCE, AFLambdaS387S0000000_29.get$arr$(440), AFLambdaS387S0000000_29.get$arr$(441));
            liveDataLJIILIIL.observe(lifecycleOwner, new AObjectS166S0100000_29(this, 255));
        }
        if (this.LJII && (interfaceC1354430lF0 = this.LIZJ) != null && (liveDataC31 = interfaceC1354430lF0.c31()) != null) {
            liveDataC31.observe(lifecycleOwner, new AObjectS166S0100000_29(this, 256));
        }
        InterfaceC1359130lMa<DATA> interfaceC1359130lMa = this.LIZLLL;
        if (interfaceC1359130lMa != null && (mutableLiveDataP11 = interfaceC1359130lMa.p11()) != null) {
            mutableLiveDataP11.observe(lifecycleOwner, new AObjectS166S0100000_29(this, 257));
        }
        InterfaceC1359130lMa<DATA> interfaceC1359130lMa2 = this.LIZLLL;
        if (interfaceC1359130lMa2 != null && (mutableLiveDataWZ0 = interfaceC1359130lMa2.WZ0()) != null) {
            mutableLiveDataWZ0.observe(lifecycleOwner, new AObjectS165S0100000_28(this, ReportExperiment.MASK_REPORT));
        }
        InterfaceC1359130lMa<DATA> interfaceC1359130lMa3 = this.LIZLLL;
        if (interfaceC1359130lMa3 != null && (mutableLiveDataIu = interfaceC1359130lMa3.Iu()) != null) {
            mutableLiveDataIu.observe(lifecycleOwner, new AObjectS165S0100000_28(this, 241));
        }
        C1359190lMg c1359190lMg = this.LJIILL;
        if (c1359190lMg != null) {
            c1359190lMg.e = new BaseInfoStickerListView$initObserver$9(this);
        }
        LJIIJJI().addOnScrollListener(new ASListenerS19S0100000_29(this, 29));
        LJIIJJI().addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener(this) { // from class: X.0lMc
            public final /* synthetic */ BaseInfoStickerListView<DATA> a;

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
            }

            {
                this.a = this;
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                int childAdapterPosition = this.a.LJIIJJI().getChildAdapterPosition(view);
                Tuple3 tuple3 = (Tuple3) CollectionsKt___CollectionsKt.getOrNull(this.a.LJIIIIZZ().getData(), this.a.LJIILL(childAdapterPosition));
                if (tuple3 != null) {
                    this.a.LJJI.onNext(TuplesKt.to(tuple3.LIZ, Integer.valueOf(childAdapterPosition + 1)));
                }
            }
        });
    }

    public void LJJIIZ(List<? extends DATA> dataList) {
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(dataList, 10));
        for (Object obj : dataList) {
            Pair<? extends CommonDataState, Integer> pair = this.LJIILLIIL.get(obj);
            if (pair == null) {
                pair = TuplesKt.to(CommonDataState.UNKNOWN, 0);
            }
            arrayList.add(new Tuple3(obj, pair.getFirst(), pair.getSecond()));
        }
        List<Tuple3<DATA, CommonDataState, Integer>> data = LJIIIIZZ().getData();
        if (arrayList.size() >= data.size() && (!data.isEmpty())) {
            List<Pair> listZip = CollectionsKt___CollectionsKt.zip(data, arrayList.subList(0, data.size()));
            if (!(listZip instanceof Collection) || !listZip.isEmpty()) {
                for (Pair pair2 : listZip) {
                    if (!Intrinsics.areEqual(((Tuple3) pair2.getFirst()).LIZ, ((Tuple3) pair2.getSecond()).LIZ)) {
                        LJIIIIZZ().setData(arrayList);
                        break;
                    }
                }
            }
            AbstractC1359480lN9<Tuple3<DATA, CommonDataState, Integer>> abstractC1359480lN9LJIIIIZZ = LJIIIIZZ();
            List listSubList = arrayList.subList(data.size(), arrayList.size());
            if (listSubList != null) {
                int size = ((ArrayList) abstractC1359480lN9LJIIIIZZ.a).size();
                ((ArrayList) abstractC1359480lN9LJIIIIZZ.a).addAll(listSubList);
                abstractC1359480lN9LJIIIIZZ.notifyItemRangeInserted(size, listSubList.size());
            } else {
                abstractC1359480lN9LJIIIIZZ.getClass();
            }
        } else {
            LJIIIIZZ().setData(arrayList);
            break;
        }
        TimonTransmit.android_view_View_post(LJIIJJI(), new Runnable(this) { // from class: X.0lMn
            public CallbackRunnable _d_p;
            public final /* synthetic */ BaseInfoStickerListView<DATA> a;

            {
                this.a = this;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJ();
            }
        });
    }

    public void LIZLLL(RecyclerView.ViewHolder holder, CommonUiState loadMoreState) {
        C703340Rbd c703340Rbd;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(loadMoreState, "loadMoreState");
        View view = holder.itemView;
        if ((view instanceof C703340Rbd) && (c703340Rbd = (C703340Rbd) view) != null) {
            c703340Rbd.setState(loadMoreState);
        }
    }

    public /* synthetic */ BaseInfoStickerListView(Context context, LifecycleOwner lifecycleOwner, InterfaceC1354430lF0 interfaceC1354430lF0, InterfaceC1359130lMa interfaceC1359130lMa, ViewGroup viewGroup, int i, boolean z, boolean z2, boolean z3, Function1 function1) {
        this(context, lifecycleOwner, interfaceC1354430lF0, interfaceC1359130lMa, viewGroup, i, z, z2, z3, false, function1);
    }

    public BaseInfoStickerListView(Context context, LifecycleOwner lifecycle, InterfaceC1354430lF0<DATA> interfaceC1354430lF0, InterfaceC1359130lMa<DATA> interfaceC1359130lMa, ViewGroup viewGroup, int i, boolean z, boolean z2, boolean z3, boolean z4, Function1<? super C1359240lMl, Unit> function1) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LIZ = context;
        this.LIZIZ = lifecycle;
        this.LIZJ = interfaceC1354430lF0;
        this.LIZLLL = interfaceC1359130lMa;
        this.LJ = viewGroup;
        this.LJFF = i;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = z4;
        C1359240lMl c1359240lMl = new C1359240lMl(0);
        this.LJIIJ = c1359240lMl;
        this.LJIILLIIL = MapsKt__MapsKt.emptyMap();
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJIIZILJ = publishSubjectCreate;
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJIJ = publishSubjectCreate2;
        PublishSubject publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJIJI = publishSubjectCreate3;
        PublishSubject publishSubjectCreate4 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate4, "create(...)");
        this.LJIJJ = publishSubjectCreate4;
        PublishSubject publishSubjectCreate5 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate5, "create(...)");
        this.LJIJJLI = publishSubjectCreate5;
        PublishSubject publishSubjectCreate6 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate6, "create(...)");
        this.LJIL = publishSubjectCreate6;
        PublishSubject publishSubjectCreate7 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate7, "create(...)");
        this.LJJ = publishSubjectCreate7;
        PublishSubject publishSubjectCreate8 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate8, "create(...)");
        this.LJJI = publishSubjectCreate8;
        PublishSubject publishSubjectCreate9 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate9, "create(...)");
        this.LJJIFFI = publishSubjectCreate9;
        PublishSubject publishSubjectCreate10 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate10, "create(...)");
        this.LJJII = publishSubjectCreate10;
        this.LJJIII = -1;
        this.LJJIIJ = "";
        this.LJJIIJZLJL = new CompositeDisposable();
        this.LJJIIZ = new ALambdaS1014S0100000_29(this, 10);
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS860S0100000_29((BaseInfoStickerListView) this, 1266));
        if (function1 != null) {
            function1.invoke(c1359240lMl);
        }
        publishSubjectCreate.throttleFirst(800L, TimeUnit.MILLISECONDS).subscribe(new AConsumerS116S0100000_29((Function1) new ALambdaS913S0100000_29((BaseInfoStickerListView) this, 1200), 157));
    }
}
