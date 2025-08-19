package com.ss.android.ugc.aweme.kiwi.viewmodel;

import X.C0M4N;
import X.C1B7M;
import X.C374070Eeo;
import X.C374090Eeq;
import X.InterfaceC23453090u;
import X.InterfaceC23656098p;
import X.InterfaceC374080Eep;
import X.InterfaceC934040aIx;
import com.ss.android.ugc.aweme.kiwi.event.EventFunc;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ChannelResult;

/* loaded from: classes42.dex */
public abstract class QStateViewModel<S extends InterfaceC374080Eep> extends QViewModel implements C0M4N {
    public final Lazy a;
    public final C374070Eeo<S> b;
    public final List<InterfaceC934040aIx<S>> c;
    public final List<InterfaceC934040aIx<S>> d;

    public List<InterfaceC934040aIx<S>> Yk1() {
        return this.c;
    }

    public List<InterfaceC934040aIx<S>> Zk1() {
        return this.d;
    }

    public final S al1() {
        return this.b.LIZ.LJFF;
    }

    public final void setState(Function1<? super S, ? extends S> producer) {
        Intrinsics.checkNotNullParameter(producer, "producer");
        C374070Eeo<S> c374070Eeo = this.b;
        c374070Eeo.getClass();
        C374090Eeq<S> c374090Eeq = c374070Eeo.LIZ;
        c374090Eeq.getClass();
        ChannelResult.m3534isSuccessimpl(c374090Eeq.LIZJ.mo3514trySendJP2dKIU(producer));
    }

    @Override // X.C0M4N
    public final void wM(InterfaceC23656098p action) {
        Intrinsics.checkNotNullParameter(action, "action");
        setState(new ALambdaS495S0200000_22((QStateViewModel) this, action, (InterfaceC23656098p) 108));
        withState(new ALambdaS495S0200000_22((QStateViewModel) this, action, (InterfaceC23656098p) 109));
    }

    public final void withState(Function1<? super S, Unit> consumer) {
        Intrinsics.checkNotNullParameter(consumer, "consumer");
        C374070Eeo<S> c374070Eeo = this.b;
        c374070Eeo.getClass();
        C374090Eeq<S> c374090Eeq = c374070Eeo.LIZ;
        c374090Eeq.getClass();
        ChannelResult.m3534isSuccessimpl(c374090Eeq.LIZLLL.mo3514trySendJP2dKIU(consumer));
    }

    public QStateViewModel(S initializeState) {
        Intrinsics.checkNotNullParameter(initializeState, "initializeState");
        this.a = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(354));
        this.b = new C374070Eeo<>(initializeState, QViewModelKt.getViewModelScope(this));
        this.c = CollectionsKt__CollectionsKt.emptyList();
        this.d = CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.C0M4N
    public final void Ej0(InterfaceC23453090u event, boolean z) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (z) {
            Intrinsics.checkNotNullParameter(this, "<this>");
            EventFunc.LIZJ(this, event, true);
        } else {
            C1B7M.LIZJ(this, event);
        }
    }
}
