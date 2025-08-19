package com.bytedance.android.livesdk.viewmodel;

import X.C1441240nV1;
import X.C1606420rnR;
import X.C1627510sLS;
import X.C951570alE;
import X.InterfaceC1162704Zy;
import X.InterfaceC1441250nV2;
import X.InterfaceC1702506eq;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.live.datacontext.ConstantKt;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes25.dex */
public class ListViewModel<T> extends C1627510sLS {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final C951570alE b = ConstantKt.LIZ(this, new CompositeDisposable(), AFLambdaS390S0000000_32.get$arr$(320));
    public final C951570alE c = C1606420rnR.LIZIZ(this, AFLambdaS390S0000000_32.get$arr$(331));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30((ListViewModel) this, 699));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30((ListViewModel) this, 697));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30((ListViewModel) this, 698));

    public final InterfaceC1162704Zy<List<T>> al1() {
        return (InterfaceC1162704Zy) this.c.LIZ(this, g[1]);
    }

    public final C1441240nV1<T> bl1() {
        return (C1441240nV1) this.f.getValue();
    }

    public final C1441240nV1<T> cl1() {
        return (C1441240nV1) this.d.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ListViewModel.class, "compositeDisposable", "getCompositeDisposable()Lcom/bytedance/live/datacontext/IConstantNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ListViewModel.class, "data", "getData()Lcom/bytedance/live/datacontext/IMutableNullable;", 0);
        Reflection.property1(propertyReference1Impl2);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public final boolean Zk1(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        return ((CompositeDisposable) ((InterfaceC1702506eq) this.b.LIZ(this, g[0])).getValue()).add(disposable);
    }

    public final void fl1(Throwable th) {
        al1().setValue(new ArrayList());
        C1441240nV1<T> c1441240nV1Cl1 = cl1();
        c1441240nV1Cl1.d = th;
        c1441240nV1Cl1.LIZIZ(false);
        c1441240nV1Cl1.setValue(2);
    }

    public final void el1(List<T> list, boolean z) {
        List<T> mutableList;
        InterfaceC1162704Zy<List<T>> interfaceC1162704ZyAl1 = al1();
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        interfaceC1162704ZyAl1.setValue(mutableList);
        bl1().b = z;
        C1441240nV1<T> c1441240nV1Bl1 = bl1();
        c1441240nV1Bl1.LIZIZ(false);
        c1441240nV1Bl1.setValue(3);
    }

    public final void gl1(List<T> list, boolean z) {
        List<T> mutableList;
        InterfaceC1162704Zy<List<T>> interfaceC1162704ZyAl1 = al1();
        if (list != null) {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
        } else {
            mutableList = null;
        }
        interfaceC1162704ZyAl1.setValue(mutableList);
        cl1().b = z;
        C1441240nV1<T> c1441240nV1Cl1 = cl1();
        c1441240nV1Cl1.LIZIZ(false);
        c1441240nV1Cl1.setValue(3);
    }

    public static void dl1(ListViewModel listViewModel, LifecycleOwner lifecycleOwner, InterfaceC1441250nV2 interfaceC1441250nV2, InterfaceC1441250nV2 interfaceC1441250nV22) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        if (interfaceC1441250nV2 != null) {
            listViewModel.cl1().LIZ(lifecycleOwner, interfaceC1441250nV2);
        }
        if (interfaceC1441250nV22 != null) {
            listViewModel.bl1().LIZ(lifecycleOwner, interfaceC1441250nV22);
        }
    }
}
