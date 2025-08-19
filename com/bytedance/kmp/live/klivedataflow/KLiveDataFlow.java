package com.bytedance.kmp.live.klivedataflow;

import X.AbstractC969160bDb;
import X.C969060bDR;
import X.C969090bDU;
import X.InterfaceC374330EfE;
import X.InterfaceC969050bDQ;
import com.bytedance.kmp.live.klivedataflow.KLiveDataFlow;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes17.dex */
public final class KLiveDataFlow<T> {
    public final MutableSharedFlow<T> LIZ;
    public final List<C969090bDU<T>> LIZIZ;
    public final Function1<? super T, String> LIZJ;
    public final Function1<? super String, ? extends T> LIZLLL;
    public final CoroutineScope LJ;

    public KLiveDataFlow() {
        throw null;
    }

    public final T LIZ() {
        System.out.println((Object) "xjm_bugremoveObservers removeObserver getValue ");
        return (T) CollectionsKt___CollectionsKt.last((List) this.LIZ.getReplayCache());
    }

    public final void LIZLLL(T t2) {
        System.out.println((Object) "xjm_bugremoveObservers removeObserver setValue ");
        BuildersKt.runBlocking(Dispatchers.getMain().getImmediate(), new KLiveDataFlow$setValue$1(this, t2, null));
    }

    public final void LIZJ(InterfaceC374330EfE<? super T> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        System.out.println((Object) "xjm_bugremoveObservers removeObserver removeObserver ");
        int size = this.LIZIZ.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            C969090bDU c969090bDU = (C969090bDU) ((ArrayList) this.LIZIZ).get(size);
            if (Intrinsics.areEqual(c969090bDU.LIZJ, observer)) {
                c969090bDU.LIZ();
                ((ArrayList) this.LIZIZ).remove(size);
            }
            if (i >= 0) {
                size = i;
            } else {
                return;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C969090bDU<T> LIZIZ(C969060bDR owner, final InterfaceC374330EfE<T> kmpLiveObserver, Boolean bool) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(kmpLiveObserver, "kmpLiveObserver");
        System.out.println((Object) "xjm_bugobserve inner ");
        LIZJ(kmpLiveObserver);
        C969090bDU<T> c969090bDU = new C969090bDU<>();
        Job jobLaunch$default = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.MainScope(), Dispatchers.getMain().getImmediate(), null, new KLiveDataFlow$observe$job$1(this, bool, c969090bDU, kmpLiveObserver, null), 2, null);
        InterfaceC969050bDQ interfaceC969050bDQ = new InterfaceC969050bDQ(this) { // from class: X.0bDS
            public final /* synthetic */ KLiveDataFlow<T> LIZ;

            @Override // X.InterfaceC969050bDQ
            public final void LIZJ() {
            }

            @Override // X.InterfaceC969050bDQ
            public final void onDestroy() {
                this.LIZ.LIZJ(kmpLiveObserver);
            }

            {
                this.LIZ = this;
            }
        };
        owner.getClass();
        owner.LIZIZ.put(String.valueOf(interfaceC969050bDQ.hashCode()), interfaceC969050bDQ);
        List<C969090bDU<T>> list = this.LIZIZ;
        c969090bDU.LIZJ = kmpLiveObserver;
        c969090bDU.LIZIZ = owner;
        c969090bDU.LIZLLL = jobLaunch$default;
        c969090bDU.LJFF = interfaceC969050bDQ;
        c969090bDU.LIZ = String.valueOf(kmpLiveObserver.hashCode());
        ((ArrayList) list).add(c969090bDU);
        return c969090bDU;
    }

    public KLiveDataFlow(Object obj, String simpleName, Function1 function1, Function1 function12) {
        Intrinsics.checkNotNullParameter(simpleName, "simpleName");
        MutableSharedFlow<T> mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(1, 0, null, 6, null);
        this.LIZ = mutableSharedFlowMutableSharedFlow$default;
        this.LIZIZ = new ArrayList();
        this.LJ = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain());
        mutableSharedFlowMutableSharedFlow$default.tryEmit(obj);
        System.out.println((Object) "xjm_buginitFFIInstance initFFIInstance");
        if (simpleName.length() != 0) {
            if (Intrinsics.areEqual(simpleName, "Int")) {
                new AbstractC969160bDb<Integer, Integer, Object>() { // from class: X.0bDX
                };
            } else if (Intrinsics.areEqual(simpleName, "Long")) {
                new AbstractC969160bDb<Long, Long, Object>() { // from class: X.0bDY
                };
            } else if (Intrinsics.areEqual(simpleName, "String")) {
                new AbstractC969160bDb<String, String, Object>() { // from class: X.0bDa
                };
            } else if (Intrinsics.areEqual(simpleName, "Boolean")) {
                new AbstractC969160bDb<Boolean, Boolean, Object>() { // from class: X.0bDW
                };
            } else {
                new AbstractC969160bDb<Object, String, Object>() { // from class: X.0bDZ
                };
            }
        }
        this.LIZJ = function1;
        this.LIZLLL = function12;
    }
}
