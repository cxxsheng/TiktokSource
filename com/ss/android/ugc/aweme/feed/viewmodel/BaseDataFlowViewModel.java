package com.ss.android.ugc.aweme.feed.viewmodel;

import X.AbstractC554380Lhx;
import X.C03HX;
import X.C554320Lhr;
import X.C554370Lhw;
import X.C554390Lhy;
import X.C554400Lhz;
import X.C554420Li1;
import X.C554440Li3;
import X.C619802Nd;
import android.os.Looper;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsJvmKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS513S0200000_40;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public abstract class BaseDataFlowViewModel<T, K extends C554370Lhw<T>> extends ViewModel {
    public final C554320Lhr a;
    public final Lazy b;
    public final MutableLiveData<Boolean> c;
    public final MutableLiveData<Boolean> d;
    public final MutableLiveData<Boolean> e;
    public final MutableLiveData<Boolean> f;
    public final MutableLiveData<Boolean> g;
    public final MutableLiveData<Boolean> h;
    public final NextLiveData<Boolean> i;
    public final NextLiveData<Boolean> j;
    public final NextLiveData<Boolean> k;
    public final NextLiveData<Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final NextLiveData<Boolean> f10125m;
    public final NextLiveData<Boolean> n;
    public final NextLiveData<Boolean> o;
    public final NextLiveData<Boolean> p;
    public boolean q;
    public boolean r;
    public final MutableLiveData<Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final BaseDataFlowViewModel<T, K>.a f10126t;

    public boolean el1(HashMap<String, Object> map) {
        return true;
    }

    public void fl1() {
    }

    public void gl1() {
    }

    public void hl1() {
    }

    public void il1() {
    }

    public void jl1() {
    }

    public abstract void kl1(HashMap<String, Object> map);

    public abstract void ll1(HashMap<String, Object> map);

    public abstract void ml1(HashMap<String, Object> map);

    public abstract K ql1();

    public class a {
        public boolean LIZ() {
            return BaseDataFlowViewModel.this.q;
        }

        public a() {
        }
    }

    public final void Al1() {
        C619802Nd.LIZ(this.p, Boolean.TRUE);
        C619802Nd.LIZ(this.f, Boolean.FALSE);
    }

    public void bC0() {
        C619802Nd.LIZ(this.i, Boolean.TRUE);
        C619802Nd.LIZ(this.c, Boolean.FALSE);
    }

    public final List<T> nl1() {
        K value = ol1().getValue();
        Intrinsics.checkNotNull(value);
        return (List<T>) value.LIZIZ;
    }

    public final MutableLiveData<K> ol1() {
        return (MutableLiveData) this.b.getValue();
    }

    public void xl1() {
        C619802Nd.LIZ(this.f10125m, Boolean.TRUE);
        C619802Nd.LIZ(this.e, Boolean.FALSE);
    }

    /* loaded from: classes36.dex */
    public final class EnableReserveStatusSet extends BaseDataFlowViewModel<T, K>.a {
        public final MutableLiveData<Boolean> LIZIZ;
        public final MutableLiveData<Boolean> LIZJ;
        public final NextLiveData<Boolean> LIZLLL;
        public final NextLiveData<Boolean> LJ;
        public final NextLiveData<Boolean> LJFF;
        public final NextLiveData<Boolean> LJI;

        @Override // com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel.a
        public final boolean LIZ() {
            if (Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.TRUE)) {
                return BaseDataFlowViewModel.this.r;
            }
            return BaseDataFlowViewModel.this.q;
        }

        public final boolean LIZIZ() {
            if (Intrinsics.areEqual(BaseDataFlowViewModel.this.s.getValue(), Boolean.TRUE)) {
                return BaseDataFlowViewModel.this.q;
            }
            return BaseDataFlowViewModel.this.r;
        }

        public EnableReserveStatusSet() {
            super();
            Boolean bool = Boolean.FALSE;
            this.LIZIZ = new MutableLiveData<>(bool);
            this.LIZJ = new MutableLiveData<>(bool);
            this.LIZLLL = new NextLiveData<>();
            this.LJ = new NextLiveData<>();
            this.LJFF = new NextLiveData<>();
            this.LJI = new NextLiveData<>();
            BaseDataFlowViewModel.this.f.observeForever(new C03HX(new ALambdaS924S0100000_40(this, 130)));
            BaseDataFlowViewModel.this.e.observeForever(new C03HX(new ALambdaS924S0100000_40(this, 131)));
            BaseDataFlowViewModel.this.f10125m.observeForever(new C03HX(new ALambdaS924S0100000_40(this, 132)), false);
            BaseDataFlowViewModel.this.p.observeForever(new C03HX(new ALambdaS924S0100000_40(this, 133)), false);
            BaseDataFlowViewModel.this.n.observeForever(new C03HX(new ALambdaS924S0100000_40(this, 134)), false);
            BaseDataFlowViewModel.this.o.observeForever(new C03HX(new ALambdaS924S0100000_40(this, 135)), false);
            BaseDataFlowViewModel.this.s.observeForever(new C03HX(new ALambdaS513S0200000_40(this, BaseDataFlowViewModel.this, 25)));
        }
    }

    public final void al1() {
        if (Intrinsics.areEqual(this.e.getValue(), Boolean.TRUE)) {
            fl1();
            C619802Nd.LIZ(this.e, Boolean.FALSE);
        }
    }

    public final void bl1() {
        if (Intrinsics.areEqual(this.f.getValue(), Boolean.TRUE)) {
            il1();
            C619802Nd.LIZ(this.f, Boolean.FALSE);
        }
    }

    public final void cl1() {
        if (Intrinsics.areEqual(this.c.getValue(), Boolean.TRUE)) {
            jl1();
            C619802Nd.LIZ(this.c, Boolean.FALSE);
        }
    }

    public boolean Yk1() {
        if (this.a.LIZIZ) {
            Boolean value = this.e.getValue();
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.areEqual(value, bool) && this.q && Intrinsics.areEqual(this.c.getValue(), bool)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean Zk1() {
        if (this.a.LIZJ) {
            Boolean value = this.f.getValue();
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.areEqual(value, bool) && this.r && Intrinsics.areEqual(this.c.getValue(), bool)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void reset() {
        dl1();
        C554320Lhr c554320Lhr = this.a;
        this.r = c554320Lhr.LIZJ;
        this.q = c554320Lhr.LIZIZ;
        K value = ol1().getValue();
        if (value != null) {
            value.LIZIZ(new C554440Li3(), "flow_reset");
        }
    }

    public final void tl1() {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            ol1().setValue(ol1().getValue());
        } else {
            ol1().postValue(ol1().getValue());
        }
    }

    public final void dl1() {
        cl1();
        Boolean value = this.d.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool)) {
            C619802Nd.LIZ(this.d, Boolean.FALSE);
        }
        al1();
        bl1();
        if (Intrinsics.areEqual(this.e.getValue(), bool)) {
            gl1();
            C619802Nd.LIZ(this.e, Boolean.FALSE);
        }
        if (Intrinsics.areEqual(this.f.getValue(), bool)) {
            hl1();
            C619802Nd.LIZ(this.f, Boolean.FALSE);
        }
    }

    public final void wl1() {
        Collection collection;
        List mutableList;
        K value = ol1().getValue();
        Boolean boolValueOf = null;
        if (value != null && (collection = value.LIZIZ) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList(collection)) != null) {
            CollectionsKt___CollectionsJvmKt.reverse(mutableList);
            K value2 = ol1().getValue();
            if (value2 != null) {
                value2.LIZIZ(new C554420Li1(mutableList), "flow_reset");
            }
            tl1();
            MutableLiveData<Boolean> mutableLiveData = this.s;
            if (mutableLiveData.getValue() != null) {
                boolValueOf = Boolean.valueOf(!r0.booleanValue());
            }
            mutableLiveData.setValue(boolValueOf);
        }
    }

    public void rl1(HashMap<String, Object> map) {
        if (Yk1()) {
            C619802Nd.LIZ(this.e, Boolean.TRUE);
            kl1(map);
        }
    }

    public void sl1(HashMap<String, Object> map) {
        if (Zk1()) {
            C619802Nd.LIZ(this.f, Boolean.TRUE);
            ll1(map);
        }
    }

    public void Cl1(List<T> list) {
        if (list != null && !list.isEmpty()) {
            K value = ol1().getValue();
            if (value != null) {
                value.LIZIZ(new C554400Lhz(0, list), "flow_load_more_downwards");
            }
            tl1();
        }
    }

    public final void qU(HashMap<String, Object> map) {
        if (this.a.LIZ) {
            Boolean value = this.c.getValue();
            Boolean bool = Boolean.TRUE;
            if (!Intrinsics.areEqual(value, bool)) {
                if (el1(map)) {
                    dl1();
                }
                C619802Nd.LIZ(this.c, bool);
                ml1(map);
            }
        }
    }

    public void zl1(List<T> list) {
        K value;
        if (list != null && !list.isEmpty() && (value = ol1().getValue()) != null) {
            value.LIZIZ(new C554400Lhz(((ArrayList) nl1()).size(), list), "flow_load_more_downwards");
        }
        tl1();
    }

    public BaseDataFlowViewModel(C554320Lhr config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
        this.b = LazyKt__LazyJVMKt.lazy(new Function0<MutableLiveData<K>>(this) { // from class: com.ss.android.ugc.aweme.feed.viewmodel.BaseDataFlowViewModel$_dataObservable$2
            public final /* synthetic */ BaseDataFlowViewModel<T, K> this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
                this.this$0 = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Object invoke() {
                MutableLiveData mutableLiveData = new MutableLiveData();
                mutableLiveData.setValue(this.this$0.ql1());
                return mutableLiveData;
            }
        });
        Boolean bool = Boolean.FALSE;
        this.c = new MutableLiveData<>(bool);
        this.d = new MutableLiveData<>(bool);
        this.e = new MutableLiveData<>(bool);
        this.f = new MutableLiveData<>(bool);
        this.g = new MutableLiveData<>(bool);
        this.h = new MutableLiveData<>();
        this.i = new NextLiveData<>();
        this.j = new NextLiveData<>();
        this.k = new NextLiveData<>();
        this.l = new NextLiveData<>();
        this.f10125m = new NextLiveData<>();
        this.n = new NextLiveData<>();
        this.o = new NextLiveData<>();
        this.p = new NextLiveData<>();
        this.q = config.LIZIZ;
        this.r = config.LIZJ;
        this.s = new MutableLiveData<>(bool);
        this.f10126t = new a();
    }

    public static void El1(BaseDataFlowViewModel baseDataFlowViewModel, AbstractC554380Lhx operation) {
        baseDataFlowViewModel.getClass();
        Intrinsics.checkNotNullParameter(operation, "operation");
        K value = baseDataFlowViewModel.ol1().getValue();
        if (value != null) {
            value.LIZIZ(operation, "flow_unknown");
        }
    }

    public void Bl1(List<T> list, boolean z) {
        this.r = z;
        Cl1(list);
        C619802Nd.LIZ(this.o, Boolean.TRUE);
        C619802Nd.LIZ(this.f, Boolean.FALSE);
    }

    public void yl1(List<T> list, boolean z) {
        this.q = z;
        zl1(list);
        C619802Nd.LIZ(this.n, Boolean.TRUE);
        C619802Nd.LIZ(this.e, Boolean.FALSE);
    }

    public final void ul1(int i, List item) {
        Collection collection;
        List mutableList;
        Intrinsics.checkNotNullParameter(item, "item");
        K value = ol1().getValue();
        if (value != null && (collection = value.LIZIZ) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList(collection)) != null && i >= 0 && i <= mutableList.size()) {
            K value2 = ol1().getValue();
            if (value2 != null) {
                value2.LIZIZ(new C554400Lhz(i, item), "flow_reset");
            }
            tl1();
        }
    }

    public final void vl1(int i, int i2) {
        Collection collection;
        List mutableList;
        K value = ol1().getValue();
        if (value != null && (collection = value.LIZIZ) != null && (mutableList = CollectionsKt___CollectionsKt.toMutableList(collection)) != null && (!mutableList.isEmpty()) && i >= 0 && i <= CollectionsKt__CollectionsKt.getLastIndex(mutableList) && i2 >= 0 && i2 <= CollectionsKt__CollectionsKt.getLastIndex(mutableList)) {
            mutableList.add(i2, mutableList.remove(i));
            K value2 = ol1().getValue();
            if (value2 != null) {
                value2.LIZIZ(new C554420Li1(mutableList), "flow_reset");
            }
            tl1();
        }
    }

    public void pl1(final List<T> list, boolean z, boolean z2) {
        this.q = z;
        this.r = z2;
        if ((list == null || list.isEmpty()) && !z && !z2) {
            C619802Nd.LIZ(this.g, Boolean.TRUE);
        }
        K value = ol1().getValue();
        if (value != null) {
            if (list == null) {
                list = new ArrayList<>();
            }
            value.LIZIZ(new C554390Lhy<T>(list) { // from class: X.0Li0
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(list);
                    Intrinsics.checkNotNullParameter(list, "list");
                }
            }, "flow_init");
        }
        tl1();
        C619802Nd.LIZ(this.h, Boolean.TRUE);
    }

    public void Dl1(List<T> list, boolean z, boolean z2) {
        this.q = z;
        this.r = z2;
        if (list == null || list.isEmpty()) {
            C619802Nd.LIZ(this.g, Boolean.TRUE);
        }
        K value = ol1().getValue();
        if (value != null) {
            if (list == null) {
                list = new ArrayList<>();
            }
            value.LIZIZ(new C554420Li1(list), "flow_refresh");
        }
        if (((ArrayList) nl1()).isEmpty() && list != null && !list.isEmpty()) {
            C619802Nd.LIZ(this.g, Boolean.TRUE);
        }
        tl1();
        C619802Nd.LIZ(this.j, Boolean.TRUE);
        C619802Nd.LIZ(this.c, Boolean.FALSE);
    }
}
