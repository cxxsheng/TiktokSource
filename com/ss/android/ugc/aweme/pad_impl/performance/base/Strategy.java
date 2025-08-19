package com.ss.android.ugc.aweme.pad_impl.performance.base;

import X.AbstractC786750Ums;
import X.C109X;
import X.InterfaceC789930Us0;
import android.util.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class Strategy {
    public final Function1<List<? extends AbstractC786750Ums>, Boolean> LIZ;
    public final List<InterfaceC789930Us0<? extends Object>> LIZIZ;
    public final boolean LIZJ;
    public boolean LIZLLL;

    public static final class Builder {
        public Function1<? super List<? extends AbstractC786750Ums>, Boolean> LIZ = AFLambdaS375S0000000_18.get$arr$(30);
        public final List<InterfaceC789930Us0<? extends Object>> LIZIZ = new LinkedList();
        public boolean LIZJ;

        public final Strategy LIZIZ() {
            return new Strategy(this.LIZ, this.LIZIZ, this.LIZJ);
        }

        public final void LIZ(InterfaceC789930Us0 ability) {
            Intrinsics.checkNotNullParameter(ability, "ability");
            ((LinkedList) this.LIZIZ).add(ability);
        }
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(this.LIZIZ, null, null, null, 0, null, null, 63, null));
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final void LIZ(List<? extends AbstractC786750Ums> condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        if (this.LIZ.invoke(condition).booleanValue()) {
            if (this.LIZLLL) {
                return;
            }
            this.LIZLLL = true;
            try {
                Iterator<T> it = this.LIZIZ.iterator();
                while (it.hasNext()) {
                    ((InterfaceC789930Us0) it.next()).invoke();
                }
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pad.pe.ba.Strategy", "onCondition", "java/lang/Throwable", ProfileManager.VERSION);
                C109X.LIZIZ("Strategy", "invoke " + this + " failed, " + Log.getStackTraceString(th));
                return;
            }
        }
        if (!this.LIZLLL) {
            return;
        }
        this.LIZLLL = false;
        if (this.LIZJ) {
            try {
                Iterator<T> it2 = this.LIZIZ.iterator();
                while (it2.hasNext()) {
                    ((InterfaceC789930Us0) it2.next()).LIZ();
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.pad.pe.ba.Strategy", "onCondition", "java/lang/Throwable", ProfileManager.VERSION);
                C109X.LIZIZ("Strategy", "interrupt " + this + " failed, " + Log.getStackTraceString(th2));
            }
        }
    }

    public Strategy(Function1 function1, List list, boolean z) {
        this.LIZ = function1;
        this.LIZIZ = list;
        this.LIZJ = z;
    }
}
