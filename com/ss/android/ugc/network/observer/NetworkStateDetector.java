package com.ss.android.ugc.network.observer;

import X.C980340bVd;
import X.C980350bVe;
import X.C980360bVf;
import X.C980390bVi;
import X.RunnableC980330bVc;
import com.bytedance.librarian.Librarian;
import com.bytedance.netecho.NetechoConfig;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS5S0400100_23;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KDeclarationContainer;

/* loaded from: classes17.dex */
public final class NetworkStateDetector {
    public static final ConcurrentHashMap<Long, C980360bVf> LIZ = new ConcurrentHashMap<>();
    public static volatile AtomicLong LIZIZ = new AtomicLong(10);

    static {
        NetechoConfig.INSTANCE.setLoadLibrary(AnonymousClass1.INSTANCE);
    }

    /* renamed from: com.ss.android.ugc.network.observer.NetworkStateDetector$1, reason: invalid class name */
    public static final class AnonymousClass1 extends FunctionReference implements Function1<String, Unit> {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "loadLibrary";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.getOrCreateKotlinClass(Librarian.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadLibrary(Ljava/lang/String;)V";
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(String str) {
            Librarian.LIZLLL(str);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(String str) {
            invoke2(str);
            return Unit.INSTANCE;
        }
    }

    public static void LIZIZ(long j) {
        TransmitThread transmitThread;
        ConcurrentHashMap<Long, C980360bVf> concurrentHashMap = LIZ;
        C980360bVf c980360bVf = concurrentHashMap.get(Long.valueOf(j));
        if (c980360bVf != null) {
            c980360bVf.LIZ();
            concurrentHashMap.remove(Long.valueOf(j));
        }
        RunnableC980330bVc runnableC980330bVc = C980340bVd.LJFF;
        if (runnableC980330bVc != null && runnableC980330bVc.c.contains(Long.valueOf(j)) && (transmitThread = C980340bVd.LJ) != null) {
            transmitThread.interrupt();
        }
    }

    public static long LIZ(C980350bVe c980350bVe, C980390bVi c980390bVi, Function2 function2, Function1 function1) {
        long jIncrementAndGet = LIZIZ.incrementAndGet();
        ConcurrentHashMap<Long, C980360bVf> concurrentHashMap = LIZ;
        Long lValueOf = Long.valueOf(jIncrementAndGet);
        C980360bVf c980360bVf = new C980360bVf();
        c980360bVf.LIZIZ(c980350bVe.LJ(), new ALambdaS5S0400100_23(jIncrementAndGet, c980350bVe, c980390bVi, function2, function1, 1));
        concurrentHashMap.put(lValueOf, c980360bVf);
        return jIncrementAndGet;
    }
}
