package com.bytedance.android.window.shop.home.tab;

import X.C02ZR;
import X.C605410Ni4;
import X.C606080Nj9;
import X.C607750Nlq;
import X.C608240Nmd;
import X.C611320Nrb;
import X.InterfaceC607260Nl3;
import com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel;
import com.bytedance.android.ec.core.async.DisposableScope;
import com.bytedance.android.ec.core.event.EventActionImpl;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public abstract class BaseTabViewModel extends BaseViewModel {
    public final C02ZR a;
    public final C606080Nj9 b;
    public final C611320Nrb c;
    public final C607750Nlq d;

    public abstract void al1();

    public final List<InterfaceC607260Nl3> Yk1() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC607260Nl3[]{this.c, this.d});
    }

    public BaseTabViewModel() {
        super(new DisposableScope(), new EventActionImpl(null, 1, null));
        this.a = new C02ZR();
        C606080Nj9 c606080Nj9 = new C606080Nj9();
        c606080Nj9.LIZLLL(C608240Nmd.LJI, new LinkedHashSet());
        this.b = c606080Nj9;
        this.c = new C611320Nrb(new ALambdaS845S0100000_14(this, 683));
        this.d = new C607750Nlq();
    }

    public final void bl1(Function0<Unit> runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        this.a.LIZ(runnable);
    }

    public final boolean cl1(C605410Ni4<Set<String>> key, String id) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(id, "id");
        return Zk1(key, id);
    }

    public final boolean Zk1(C605410Ni4<Set<String>> key, String id) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(id, "id");
        Set hashSet = (Set) this.b.LIZ(key);
        if (hashSet == null) {
            hashSet = new HashSet();
            this.b.LIZIZ(key, hashSet);
        }
        if (hashSet.contains(id)) {
            return false;
        }
        hashSet.add(id);
        return true;
    }
}
