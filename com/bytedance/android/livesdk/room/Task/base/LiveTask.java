package com.bytedance.android.livesdk.room.Task.base;

import X.C1984207jB;
import X.InterfaceC2270401Dn1;
import X.InterfaceC2270431Dn4;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class LiveTask implements InterfaceC2270431Dn4, InterfaceC2270401Dn1 {
    public CountDownLatch LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(23));
    public final List<String> LIZJ = new ArrayList();
    public final long LIZLLL;

    public List<String> LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2270401Dn1
    public final void LIZ() {
        C1984207jB.LIZ(new Runnable() { // from class: X.1Dn3
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ.getValue()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2270401Dn1) it.next()).LIZ();
                }
            }
        });
    }

    @Override // X.InterfaceC2270401Dn1
    public final void LIZIZ() {
        C1984207jB.LIZ(new Runnable() { // from class: X.1Dn0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ.getValue()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2270401Dn1) it.next()).LIZIZ();
                }
            }
        });
    }

    @Override // X.InterfaceC2270401Dn1
    public final void LJFF() {
        C1984207jB.LIZ(new Runnable() { // from class: X.1Dn2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Iterator it = ((CopyOnWriteArrayList) this.a.LIZIZ.getValue()).iterator();
                while (it.hasNext()) {
                    ((InterfaceC2270401Dn1) it.next()).LJFF();
                }
            }
        });
    }

    public final int hashCode() {
        return taskID().hashCode();
    }

    public LiveTask() {
        new LinkedHashMap();
        this.LIZLLL = -1L;
    }

    public final String toString() {
        String strJoinToString$default;
        List<String> list = this.LIZJ;
        if (list != null) {
            strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, " | ", null, null, 0, null, null, 62, null);
        } else {
            strJoinToString$default = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveTask(name ");
        sb.append(taskID());
        sb.append(", dependList is ");
        sb.append(strJoinToString$default);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC2270401Dn1
    public final void LIZJ(final Exception e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C1984207jB.LIZ(new Runnable() { // from class: X.1Dmz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) this.a.LIZIZ.getValue();
                Exception exc = e;
                Iterator it = copyOnWriteArrayList.iterator();
                while (it.hasNext()) {
                    ((InterfaceC2270401Dn1) it.next()).LIZJ(exc);
                }
            }
        });
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveTask)) {
            return false;
        }
        return Intrinsics.areEqual(taskID(), ((LiveTask) obj).taskID());
    }
}
