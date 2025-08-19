package com.ss.android.ugc.aweme.usercenter.internal.storage.db;

import X.AbstractC380560EpH;
import X.C378450Els;
import X.C378650EmC;
import X.C379760Enz;
import X.C379800Eo3;
import X.InterfaceC379220En7;
import X.InterfaceC379770Eo0;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.usercenter.internal.model.UCTable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS129S0400000_8;
import kotlin.jvm.internal.ALambdaS282S0300000_8;
import kotlin.jvm.internal.ALambdaS533S0200000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class MemoryAndDbWriteOperate<M extends InterfaceC379220En7, E extends AbstractC380560EpH> implements InterfaceC379770Eo0<E> {
    public final String LIZ;
    public final UCTable LIZIZ;
    public final C379800Eo3<M> LIZJ;
    public final InterfaceC379770Eo0<E> LIZLLL;
    public final Function1<E, M> LJ;

    @Override // X.InterfaceC379770Eo0
    public final boolean LIZ(List<? extends E> list) {
        return C379760Enz.LIZJ(this, list);
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJIIIIZZ(Function1<? super List<? extends E>, Unit> function1) {
        C379800Eo3<M> c379800Eo3 = this.LIZJ;
        if (c379800Eo3 != null) {
            c379800Eo3.LJIILJJIL();
        }
        Boolean bool = (Boolean) LIZLLL(new ALambdaS533S0200000_8(this, function1, 73));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public static Object LIZLLL(Function0 function0) {
        Object objCreateFailure;
        try {
            objCreateFailure = function0.invoke();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.use.in.sto1.db.mem36", "ruwloc2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJI(List<String> list, Function1<? super List<? extends E>, Unit> function1) {
        return C379760Enz.LIZ(this, list, function1);
    }

    public final C378450Els<Object> LIZIZ(List<? extends E> list, C378650EmC c378650EmC) {
        List<? extends E> list2 = c378650EmC.LIZJ;
        if (list2 == null || !(!list2.isEmpty())) {
            list2 = list;
        }
        return new C378450Els<>(this.LIZ, c378650EmC.LIZIZ, c378650EmC.LIZ, list2, CollectionsKt__CollectionsKt.emptyList());
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LIZJ(List<? extends E> items, C378650EmC param) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(param, "param");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            Object objInvoke = this.LJ.invoke(it.next());
            if (objInvoke != null) {
                arrayList.add(objInvoke);
            }
        }
        C379800Eo3<M> c379800Eo3 = this.LIZJ;
        if (c379800Eo3 != null) {
            C379760Enz.LIZJ(c379800Eo3, arrayList);
        }
        Boolean bool = (Boolean) LIZLLL(new ALambdaS282S0300000_8((MemoryAndDbWriteOperate) this, (List) items, param, (C378650EmC) 50));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJFF(List<? extends E> items, C378650EmC param) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(param, "param");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = items.iterator();
        while (it.hasNext()) {
            Object objInvoke = this.LJ.invoke(it.next());
            if (objInvoke != null) {
                arrayList.add(objInvoke);
            }
        }
        C379800Eo3<M> c379800Eo3 = this.LIZJ;
        if (c379800Eo3 != null) {
            C379760Enz.LIZJ(c379800Eo3, arrayList);
        }
        Boolean bool = (Boolean) LIZLLL(new ALambdaS282S0300000_8((MemoryAndDbWriteOperate) this, (List) items, param, (C378650EmC) 48));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC379770Eo0
    public final boolean LJIIIZ(List<String> primaryKeys, C378650EmC param, Function1<? super List<? extends E>, Unit> function1) {
        Intrinsics.checkNotNullParameter(primaryKeys, "primaryKeys");
        Intrinsics.checkNotNullParameter(param, "param");
        C379800Eo3<M> c379800Eo3 = this.LIZJ;
        if (c379800Eo3 != null) {
            int size = c379800Eo3.LIZIZ.size();
            Iterator<T> it = primaryKeys.iterator();
            while (it.hasNext()) {
                c379800Eo3.LIZIZ.remove(it.next());
            }
            if (size != c379800Eo3.LIZIZ.size()) {
                c379800Eo3.LJIILIIL();
            }
        }
        Boolean bool = (Boolean) LIZLLL(new ALambdaS129S0400000_8((MemoryAndDbWriteOperate) this, (List) primaryKeys, (List<String>) function1, param, (C378650EmC) 11));
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public MemoryAndDbWriteOperate(String uid, UCTable table, C379800Eo3<M> c379800Eo3, InterfaceC379770Eo0<E> dbWriteOperate, Function1<? super E, ? extends M> entityToModel) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(table, "table");
        Intrinsics.checkNotNullParameter(dbWriteOperate, "dbWriteOperate");
        Intrinsics.checkNotNullParameter(entityToModel, "entityToModel");
        this.LIZ = uid;
        this.LIZIZ = table;
        this.LIZJ = c379800Eo3;
        this.LIZLLL = dbWriteOperate;
        this.LJ = entityToModel;
    }
}
