package com.ss.android.ugc.aweme.recuser.core.adapter;

import X.AbstractC1334170kiK;
import X.AbstractC192292104p;
import X.AbstractC192319105q;
import X.C0FFU;
import X.C100I;
import X.C100K;
import X.C104S;
import X.C192285104i;
import X.C192288104l;
import X.C192290104n;
import X.C192301104y;
import X.C192315105m;
import X.C19251510De;
import X.InterfaceC1512505pI;
import Y.ACallableS399S0100000_12;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.recyclerview.widget.DiffUtil;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.recuser.config.RelationAdapterConfig;
import com.ss.android.ugc.aweme.recuser.core.adapter.RecUserAdapter;
import com.ss.android.ugc.aweme.recuser.core.item.bean.RecUserUser;
import com.ss.android.ugc.aweme.recuser.core.item.view.AbsRecUserItemView;
import com.ss.android.ugc.aweme.recuser.decoupling.GridLayoutInfoGroup;
import com.ss.android.ugc.aweme.recuser.exp.RecRegisterCellDowngrade;
import io.reactivex.Single;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Field;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecUserAdapter extends AbstractC1334170kiK implements C0FFU {
    public static final Lazy<Field> L = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(538));
    public List<? extends C100K> A;
    public Disposable B;
    public boolean C;
    public final C104S D;
    public RecyclerView E;
    public final String F;
    public final Lazy G;
    public final Lazy H;
    public final Lazy I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f11944J;
    public final Lazy K;
    public final C192285104i v;
    public final Function2<RecyclerView.ViewHolder, ViewGroup, Unit> w;
    public final C192301104y x;
    public final boolean y;
    public final int z;

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemCount() {
        return this.A.size();
    }

    @Override // X.C0FFU
    public final GridLayoutManager.SpanSizeLookup LJJJLZIJ() {
        return ((GridLayoutInfoGroup) this.G.getValue()).LJJJLZIJ();
    }

    @Override // X.C0FFU
    public final AbstractC192319105q LLJILLL() {
        return ((GridLayoutInfoGroup) this.G.getValue()).LLJILLL();
    }

    @Override // X.C0FFU
    public final int getSpanCount() {
        return ((GridLayoutInfoGroup) this.G.getValue()).getSpanCount();
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter, androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        if (Intrinsics.areEqual(this.v.b.LIZIZ, C192290104n.LIZ)) {
            return super.getItemCount();
        }
        if (this.mShowFooter) {
            return getBasicItemCount() + 1;
        }
        return getBasicItemCount();
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.E = recyclerView;
    }

    @Override // X.AbstractC1334170kiK, com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup viewGroup) {
        RecyclerView.ViewHolder viewHolderOnCreateFooterViewHolder = super.onCreateFooterViewHolder(viewGroup);
        Function2<RecyclerView.ViewHolder, ViewGroup, Unit> function2 = this.w;
        Intrinsics.checkNotNull(viewHolderOnCreateFooterViewHolder);
        function2.invoke(viewHolderOnCreateFooterViewHolder, viewGroup);
        return viewHolderOnCreateFooterViewHolder;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C192315105m.LIZIZ(this.v.b.LIZLLL.LJJ, "onDetachedFromRecyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        this.E = null;
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewAttachedToWindow(RecyclerView.ViewHolder holder) {
        AbstractC192292104p abstractC192292104p;
        IV iv;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewAttachedToWindow(holder);
        if ((holder instanceof AbstractC192292104p) && (abstractC192292104p = (AbstractC192292104p) holder) != null && (iv = abstractC192292104p.a) != 0) {
            iv.LIZIZ();
        }
    }

    @Override // X.AbstractC1334170kiK, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewDetachedFromWindow(RecyclerView.ViewHolder holder) {
        AbstractC192292104p abstractC192292104p;
        IV iv;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewDetachedFromWindow(holder);
        if ((holder instanceof AbstractC192292104p) && (abstractC192292104p = (AbstractC192292104p) holder) != null && (iv = abstractC192292104p.a) != 0) {
            iv.LIZJ();
        }
    }

    public final void LLLLLZIL(Class<? extends AbstractC192292104p<?, ?>> cellType) {
        Intrinsics.checkNotNullParameter(cellType, "cellType");
        if (!((Boolean) RecRegisterCellDowngrade.LIZ.getValue()).booleanValue()) {
            try {
                this.x.LIZ(cellType);
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.ada.rec163", "registerCell", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                EnsureManager.ensureNotReachHere(e, "rec_user");
                return;
            }
        }
        this.x.LIZ(cellType);
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final int getBasicItemViewType(int i) {
        Class<?> itemType = this.A.get(i).getClass();
        C192301104y c192301104y = this.x;
        c192301104y.getClass();
        Intrinsics.checkNotNullParameter(itemType, "itemType");
        Integer num = (Integer) ((LinkedHashMap) c192301104y.LIZIZ).get(itemType);
        if (num != null) {
            return num.intValue();
        }
        return -1;
    }

    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        InterfaceC1512505pI interfaceC1512505pI;
        AbstractC192292104p abstractC192292104p;
        C100K data = this.A.get(i);
        if ((viewHolder instanceof AbstractC192292104p) && (abstractC192292104p = (AbstractC192292104p) viewHolder) != null) {
            Intrinsics.checkNotNullParameter(data, "data");
            IV iv = abstractC192292104p.a;
            if (iv != 0) {
                iv.LIZ(data);
            }
        }
        if (this.a == -1 && C192288104l.LIZ.LIZ(i, getBasicItemCount(), this.v.b.LIZLLL.LJJ)) {
            InterfaceC1512505pI interfaceC1512505pI2 = this.o;
            if (interfaceC1512505pI2 != null) {
                interfaceC1512505pI2.loadMore();
                return;
            }
            return;
        }
        if (this.a != 2 || (interfaceC1512505pI = this.o) == null) {
            return;
        }
        interfaceC1512505pI.loadMore();
    }

    public final void LLLLLZL(List<? extends C100K> list, final boolean z) {
        Disposable disposable;
        IExternalExperimentService experimentService;
        Intrinsics.checkNotNullParameter(list, "list");
        IIMService iIMServiceCreateIIMServicebyMonsterPlugin = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false);
        if (iIMServiceCreateIIMServicebyMonsterPlugin != null && (experimentService = iIMServiceCreateIIMServicebyMonsterPlugin.getExperimentService()) != null && experimentService.LJIL() && list.isEmpty() && this.A.isEmpty()) {
            return;
        }
        if (list.isEmpty()) {
            this.A = CollectionsKt__CollectionsKt.emptyList();
            try {
                notifyDataSetChanged();
                return;
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rec7.co.ada.rec163", "saf1nodsecha1", "java/lang/IllegalStateException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                return;
            }
        }
        if (this.A.isEmpty()) {
            List<? extends C100K> list2 = CollectionsKt___CollectionsKt.toList(list);
            this.A = list2;
            LLLLLZ(list2, z, false);
            try {
                notifyDataSetChanged();
                return;
            } catch (IllegalStateException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.rec7.co.ada.rec163", "saf1nodsecha1", "java/lang/IllegalStateException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e2);
                return;
            }
        }
        final List list3 = CollectionsKt___CollectionsKt.toList(this.A);
        final List list4 = CollectionsKt___CollectionsKt.toList(list);
        DiffUtil.Callback callback = new DiffUtil.Callback(list3, list4) { // from class: X.100L
            public final List<C100K> a;
            public final List<C100K> b;

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getNewListSize() {
                return this.b.size();
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final int getOldListSize() {
                return this.a.size();
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(list3, "oldItems");
                Intrinsics.checkNotNullParameter(list4, "newItems");
                this.a = list3;
                this.b = list4;
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areContentsTheSame(int i, int i2) {
                return this.a.get(i).areContentsTheSame(this.b.get(i2));
            }

            @Override // androidx.recyclerview.widget.DiffUtil.Callback
            public final boolean areItemsTheSame(int i, int i2) {
                return this.a.get(i).areItemTheSame(this.b.get(i2));
            }
        };
        Disposable disposable2 = this.B;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.B) != null) {
            disposable.dispose();
        }
        Single singleFromCallable = Single.fromCallable(new ACallableS399S0100000_12(callback, 34));
        if (!this.C) {
            singleFromCallable = singleFromCallable.subscribeOn(Schedulers.computation()).observeOn(AndroidSchedulers.mainThread());
        }
        singleFromCallable.subscribe(new SingleObserver<DiffUtil.DiffResult>() { // from class: X.104k
            public Disposable a;

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable e3) {
                Intrinsics.checkNotNullParameter(e3, "e");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
                EnsureManager.ensureNotReachHere(e3, "rec_user");
            }

            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                this.a = d;
                this.b.B = d;
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(DiffUtil.DiffResult diffResult) {
                DiffUtil.DiffResult it = diffResult;
                Intrinsics.checkNotNullParameter(it, "it");
                Disposable disposable3 = this.a;
                if (disposable3 != null && disposable3.isDisposed()) {
                    return;
                }
                RecUserAdapter recUserAdapter = this.b;
                recUserAdapter.A = list4;
                it.dispatchUpdatesTo(recUserAdapter);
                this.b.LLLLLZ(list4, z, true);
                if (!this.b.isShowFooter()) {
                    return;
                }
                RecUserAdapter recUserAdapter2 = this.b;
                recUserAdapter2.notifyItemChanged(recUserAdapter2.getBasicItemCount());
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.common.adapter.RecyclerViewWithFooterAdapter
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) throws IllegalAccessException, IllegalArgumentException {
        AbstractC192292104p abstractC192292104p;
        AbsRecUserItemView absRecUserItemViewLIZ;
        Intrinsics.checkNotNullParameter(parent, "parent");
        Class cls = (Class) ((LinkedHashMap) this.x.LIZ).get(Integer.valueOf(i));
        IV iv = 0;
        if (cls != null && (abstractC192292104p = (AbstractC192292104p) cls.newInstance()) != null) {
            Map<Type, Integer> map = this.x.LIZIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                if (((Number) entry.getValue()).intValue() == i) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            if (linkedHashMap.containsKey(RecUserUser.class)) {
                C104S c104s = this.D;
                if (((ArrayList) c104s.LIZLLL).isEmpty()) {
                    absRecUserItemViewLIZ = C19251510De.LIZ(c104s.LIZ, c104s.LIZIZ);
                } else {
                    absRecUserItemViewLIZ = (AbsRecUserItemView) ((ArrayList) c104s.LIZLLL).remove(0);
                }
            } else {
                C192301104y c192301104y = this.x;
                C192285104i recUserContext = this.v;
                c192301104y.getClass();
                Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
                Class cls2 = (Class) ((LinkedHashMap) c192301104y.LIZJ).get(Integer.valueOf(i));
                if (cls2 != null) {
                    absRecUserItemViewLIZ = C19251510De.LIZ(recUserContext, cls2);
                }
                return abstractC192292104p;
            }
            if (absRecUserItemViewLIZ != null) {
                absRecUserItemViewLIZ.setRevertListener(new ALambdaS922S0100000_38(this, 806));
                Field value = L.getValue();
                if (value != null) {
                    value.set(abstractC192292104p, absRecUserItemViewLIZ);
                }
                View view = abstractC192292104p.itemView;
                if (view instanceof AbsRecUserItemView) {
                    iv = (IV) view;
                }
                abstractC192292104p.a = iv;
            }
            return abstractC192292104p;
        }
        final Space space = new Space(parent.getContext());
        return new RecyclerView.ViewHolder(space) { // from class: X.104m
        };
    }

    public final void LLLLLZ(List list, boolean z, boolean z2) {
        if (!this.y) {
            return;
        }
        boolean zIsShowFooter = isShowFooter();
        boolean z3 = true;
        if ((list instanceof Collection) && list.isEmpty()) {
            if (!z) {
                z3 = false;
            }
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (it.next() instanceof C100I) {
                    break;
                }
            }
            if (!z && this.z > 0 && list.size() <= this.z && list.size() > 0) {
                z3 = false;
            }
        }
        setShowFooter(z3);
        if (z2 && zIsShowFooter != z3) {
            if (z3) {
                notifyItemInserted(getItemCount());
            } else {
                notifyItemRemoved(getItemCount());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public RecUserAdapter(C192285104i recUserContext, Class<? extends AbsRecUserItemView<RecUserUser>> userItemViewClass, Function2<? super RecyclerView.ViewHolder, ? super ViewGroup, Unit> doChangeFooterStyle) {
        Intrinsics.checkNotNullParameter(recUserContext, "recUserContext");
        Intrinsics.checkNotNullParameter(userItemViewClass, "userItemViewClass");
        Intrinsics.checkNotNullParameter(doChangeFooterStyle, "doChangeFooterStyle");
        this.v = recUserContext;
        this.w = doChangeFooterStyle;
        this.x = new C192301104y();
        RelationAdapterConfig relationAdapterConfig = recUserContext.b.LJ;
        boolean z = relationAdapterConfig.LJIIIZ;
        this.y = z;
        this.z = relationAdapterConfig.LJIIJ;
        this.A = CollectionsKt__CollectionsKt.emptyList();
        this.D = new C104S(recUserContext, userItemViewClass);
        this.F = recUserContext.b.LJ.LJIIJJI;
        setShowFooter(z);
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.G = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS839S0100000_8(this, 389));
        this.H = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 647));
        this.I = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS304S0000000_8.get$arr$(319));
        this.f11944J = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS304S0000000_8.get$arr$(318));
        this.K = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 646));
    }
}
