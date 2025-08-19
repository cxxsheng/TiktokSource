package com.ss.android.ugc.aweme.im.sdk.core.task2;

import X.AbstractC20457614uZ;
import X.C20457814ub;
import X.C20458014ud;
import X.C20458114ue;
import X.InterfaceC1860580yPN;
import Y.AConsumerS128S0100000_41;
import com.aweme.im.platform.host.basic.performance.log.IMTaskLog;
import com.bytedance.ies.im.core.api.exp.IMServiceInitOptAB;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import io.reactivex.Observable;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMTaskHelper {
    public static volatile boolean LIZIZ;
    public static final Object LIZ = new Object();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(403));

    public static final ExecutorService LIZLLL() {
        Object value = LIZJ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ExecutorService) value;
    }

    public static final class InsertSorter {
        public static final Lazy<C20458014ud> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(402));
        public final int[] LIZ;
        public final int LIZIZ;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("InsertSorter(): tasks=");
            sb.append(this.LIZ);
            sb.append(", index=");
            sb.append(this.LIZIZ);
            return StringBuilderCache.release(sb);
        }

        public InsertSorter(int[] taskIndexes, int i) {
            Intrinsics.checkNotNullParameter(taskIndexes, "taskIndexes");
            this.LIZ = taskIndexes;
            this.LIZIZ = i;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ee, code lost:
    
        r3.set(r6, r1);
        r7 = r7 + 1;
        r6 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0241, code lost:
    
        r3.set(r4, com.ss.android.ugc.aweme.im.sdk.core.task2.IMTaskHelper.InsertSorter.LIZJ.getValue());
        r5[r15] = r1;
        r10 = r10 + 1;
        r15 = r15 + 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<X.AbstractC20457614uZ> LJ() {
        /*
            Method dump skipped, instructions count: 667
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.core.task2.IMTaskHelper.LJ():java.util.List");
    }

    /* JADX WARN: Finally extract failed */
    @JvmStatic
    public static final void LIZJ(Function0<Unit> function0) {
        if (!LIZIZ) {
            synchronized (LIZ) {
                if (!LIZIZ) {
                    try {
                        for (AbstractC20457614uZ abstractC20457614uZ : LJ()) {
                            if (IMServiceInitOptAB.LIZIZ().LJFF()) {
                                InterfaceC1860580yPN lego = PlatformAbility.LIZIZ.getLego();
                                abstractC20457614uZ.targetProcess();
                                if (lego.LJFF(233832311)) {
                                }
                            }
                            abstractC20457614uZ.run();
                        }
                        LIZIZ = true;
                        if (IMTaskLog.LIZ) {
                            IMTaskLog.LIZ("executeBaseTask(): done");
                        }
                    } catch (Throwable th) {
                        LIZIZ = true;
                        if (IMTaskLog.LIZ) {
                            IMTaskLog.LIZ("executeBaseTask(): done");
                        }
                        throw th;
                    }
                }
            }
        }
        if (function0 != null) {
            function0.invoke();
        }
    }

    @JvmStatic
    public static final void LIZ(long j, Function0<Unit> call) {
        Intrinsics.checkNotNullParameter(call, "call");
        Observable.just(1).delay(j, TimeUnit.MILLISECONDS).observeOn(Schedulers.io()).subscribe(new AConsumerS128S0100000_41((Function1) new ALambdaS888S0100000_4(call, (Function0<Unit>) 294), 26));
    }

    public static void LIZIZ(Integer num, int i) {
        if ((i & 1) == 0 && num != null) {
            if (!C20458114ue.LIZIZ(num.intValue())) {
                AbstractC20457614uZ abstractC20457614uZLIZ = C20457814ub.LIZ(num.intValue());
                if (abstractC20457614uZLIZ.LIZIZ()) {
                    LIZJ(null);
                    return;
                }
                if (IMServiceInitOptAB.LIZIZ().LJFF()) {
                    InterfaceC1860580yPN lego = PlatformAbility.LIZIZ.getLego();
                    abstractC20457614uZLIZ.targetProcess();
                    if (!lego.LJFF(233832311)) {
                        return;
                    }
                }
                synchronized (abstractC20457614uZLIZ) {
                    abstractC20457614uZLIZ.run();
                }
                return;
            }
            return;
        }
        LIZJ(null);
    }

    @JvmStatic
    public static final void LJFF(String str, List list) {
        if (IMTaskLog.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("task sort info(");
            sb.append(str);
            sb.append("): ");
            StringBuilder sb2 = new StringBuilder(StringBuilderCache.release(sb));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC20457614uZ abstractC20457614uZ = (AbstractC20457614uZ) it.next();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(abstractC20457614uZ.LIZ());
                sb3.append(',');
                sb2.append(StringBuilderCache.release(sb3));
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            IMTaskLog.LIZ(string);
        }
    }
}
