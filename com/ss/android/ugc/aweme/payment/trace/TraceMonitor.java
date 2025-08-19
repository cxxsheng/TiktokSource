package com.ss.android.ugc.aweme.payment.trace;

import X.C2236991CaE;
import X.C2237011CaG;
import X.C2237021CaH;
import X.C2237031CaI;
import X.C2237041CaJ;
import X.C2237141CaT;
import X.C2237321Cal;
import X.C2237341Can;
import X.C403101ak;
import X.InterfaceC2237001CaF;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.payment.PaymentService;
import com.ss.android.ugc.aweme.payment.api.IPaymentService;
import com.ss.android.ugc.aweme.payment.inject.IPaymentInjectSettingService;
import com.ss.android.ugc.aweme.payment.service.PaymentInjectSettingService;
import com.ss.android.ugc.aweme.payment.trace.TraceMonitor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class TraceMonitor {
    public static volatile boolean LIZ;
    public static volatile InterfaceC2237001CaF LIZIZ;
    public static volatile C2236991CaE LIZJ;
    public static int LJFF;
    public static volatile ExecutorService LJI;
    public static TransmitHandler LJII;
    public static volatile boolean LJIIJ;
    public static volatile long LJIIJJI;
    public static final Object LIZLLL = new Object();
    public static volatile List<C2237141CaT> LJ = new ArrayList();
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(552));
    public static final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(551));

    public static int LIZJ() {
        if (LIZLLL().LJIIIIZZ() == 1) {
            C2237041CaJ c2237041CaJLIZLLL = LIZLLL().LIZLLL();
            if (c2237041CaJLIZLLL != null) {
                return c2237041CaJLIZLLL.LIZ();
            }
            return -1;
        }
        C2237031CaI c2237031CaILIZJ = LIZLLL().LIZJ();
        if (c2237031CaILIZJ != null) {
            return c2237031CaILIZJ.LIZIZ();
        }
        return -1;
    }

    public static C2237021CaH LIZLLL() {
        C2237021CaH c2237021CaHLIZIZ;
        IPaymentInjectSettingService iPaymentInjectSettingServiceLIZLLL = PaymentInjectSettingService.LIZLLL();
        if (iPaymentInjectSettingServiceLIZLLL != null && (c2237021CaHLIZIZ = iPaymentInjectSettingServiceLIZLLL.LIZIZ()) != null) {
            return c2237021CaHLIZIZ;
        }
        return new C2237021CaH(true, new C2237031CaI(0, 0), new C2237041CaJ(3, 81920), 30, CollectionsKt__CollectionsKt.emptyList(), 1, 40960, true, true);
    }

    public static void LJFF() {
        C2237021CaH config;
        TraceEventSenderImpl traceEventSenderImplLIZIZ;
        synchronized (LIZLLL) {
            long jLIZJ = LIZJ();
            if (jLIZJ <= 0) {
                LJIIJ = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stop delay send. maxCacheTime=");
                sb.append(jLIZJ);
                ALog.i("DouyinTraceClientMonitor", StringBuilderCache.release(sb));
                return;
            }
            long j = jLIZJ * 1000;
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j2 = jCurrentTimeMillis - LJIIJJI;
            if (j2 >= j) {
                if (!LJ.isEmpty()) {
                    List<C2237141CaT> list = LJ;
                    LJ = new ArrayList();
                    InterfaceC2237001CaF interfaceC2237001CaF = LIZIZ;
                    if (interfaceC2237001CaF != null && (traceEventSenderImplLIZIZ = interfaceC2237001CaF.LIZIZ()) != null) {
                        traceEventSenderImplLIZIZ.LIZ(list);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("delay send ");
                    sb2.append(((ArrayList) list).size());
                    sb2.append(" events. gap=");
                    sb2.append(j2);
                    sb2.append("ms. maxCacheTime=");
                    sb2.append(j);
                    sb2.append("ms");
                    ALog.i("DouyinTraceClientMonitor", StringBuilderCache.release(sb2));
                }
                LJIIJJI = jCurrentTimeMillis;
            } else {
                j = (LJIIJJI + j) - jCurrentTimeMillis;
            }
            InterfaceC2237001CaF interfaceC2237001CaF2 = LIZIZ;
            if (interfaceC2237001CaF2 != null && (config = interfaceC2237001CaF2.getConfig()) != null && config.LJFF() && config.LIZ()) {
                ((Handler) LJIIIZ.getValue()).postDelayed(new Runnable() { // from class: X.1CaQ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        TraceMonitor.LJFF();
                    }
                }, j);
            } else {
                TransmitHandler transmitHandler = LJII;
                if (transmitHandler != null) {
                    transmitHandler.postDelayed(new Runnable() { // from class: X.1CaR
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            TraceMonitor.LJFF();
                        }
                    }, j);
                }
            }
        }
    }

    public static boolean LIZ(C2237141CaT c2237141CaT) {
        if (LIZLLL().LJII() <= 0) {
            return false;
        }
        synchronized (LIZLLL) {
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C2237321Cal.LIZ(CollectionsKt__CollectionsJVMKt.listOf(c2237141CaT)));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            byte[] bytes = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            int length = bytes.length;
            c2237141CaT.LJ = length;
            if (length > LIZLLL().LJII()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("trace size = ");
                sb.append(length);
                sb.append(" drop!!");
                ALog.i("TraceMonitor", StringBuilderCache.release(sb));
                return true;
            }
            LJFF += length;
            return false;
        }
    }

    @JvmStatic
    public static final void LJ(final C2237341Can traceMeta, final JSONObject jSONObject, final JSONObject jSONObject2) throws IOException {
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        if (!LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitor event before init. ");
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("productId=");
            sb2.append(traceMeta.LJ);
            sb2.append(" businessType=");
            sb2.append(traceMeta.LIZIZ);
            sb2.append(" eventType=");
            sb2.append(traceMeta.LIZ);
            sb2.append(" traceId=");
            sb2.append(traceMeta.LIZJ);
            sb2.append(" step=");
            sb2.append(traceMeta.LJFF);
            sb2.append(" logId=");
            sb2.append(traceMeta.LIZLLL);
            sb.append(StringBuilderCache.release(sb2));
            ALog.i("DouyinTraceClientMonitor", StringBuilderCache.release(sb));
            IPaymentService iPaymentServiceLJIILJJIL = PaymentService.LJIILJJIL();
            if (iPaymentServiceLJIILJJIL != null) {
                iPaymentServiceLJIILJJIL.LJ();
            }
            if (!LIZ) {
                return;
            }
        }
        InterfaceC2237001CaF interfaceC2237001CaF = LIZIZ;
        if (interfaceC2237001CaF == null) {
            return;
        }
        if (interfaceC2237001CaF.getConfig().LIZIZ()) {
            ((Handler) LJIIIZ.getValue()).post(new Runnable() { // from class: X.1CaM
                public CallbackRunnable _d_p;
                public final /* synthetic */ JSONObject c = null;

                @Override // java.lang.Runnable
                public final void run() throws IOException {
                    boolean z = TraceMonitor.LIZ;
                    TraceMonitor.LIZIZ(traceMeta, jSONObject, this.c, jSONObject2);
                }
            });
        } else {
            LIZIZ(traceMeta, jSONObject, null, jSONObject2);
        }
    }

    public static void LIZIZ(C2237341Can c2237341Can, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) throws IOException {
        List<C2237141CaT> list;
        int iLIZIZ;
        int iLIZ;
        InterfaceC2237001CaF interfaceC2237001CaF = LIZIZ;
        if (interfaceC2237001CaF == null) {
            return;
        }
        C2237021CaH config = interfaceC2237001CaF.getConfig();
        if (!config.LJFF()) {
            return;
        }
        C2237011CaG c2237011CaGLIZ = interfaceC2237001CaF.LIZ();
        if (c2237011CaGLIZ != null) {
            c2237011CaGLIZ.LIZ(c2237341Can);
        }
        if (jSONObject3 == null) {
            jSONObject3 = new JSONObject();
        }
        C403101ak.LIZ(jSONObject3, "timestamp", Long.valueOf(System.currentTimeMillis()));
        C2237141CaT c2237141CaT = new C2237141CaT(c2237341Can, jSONObject, jSONObject2, jSONObject3);
        C2236991CaE c2236991CaE = LIZJ;
        if (c2236991CaE != null && !c2236991CaE.LIZIZ(c2237141CaT, interfaceC2237001CaF)) {
            return;
        }
        interfaceC2237001CaF.LIZJ();
        if (LIZ(c2237141CaT)) {
            return;
        }
        C2237031CaI c2237031CaILIZJ = config.LIZJ();
        C2237041CaJ c2237041CaJLIZLLL = config.LIZLLL();
        if (!LJIIJ && LIZJ() > 0) {
            synchronized (LIZLLL) {
                if (!LJIIJ && LIZJ() > 0) {
                    ALog.i("DouyinTraceClientMonitor", "switch from REAL_TIME to BATCH");
                    int iLIZJ = LIZJ();
                    if (config.LIZ()) {
                        ((Handler) LJIIIZ.getValue()).postDelayed(new Runnable() { // from class: X.1CaO
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                TraceMonitor.LJFF();
                            }
                        }, iLIZJ * 1000);
                    } else {
                        TransmitHandler transmitHandler = LJII;
                        if (transmitHandler != null) {
                            transmitHandler.postDelayed(new Runnable() { // from class: X.1CaP
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    TraceMonitor.LJFF();
                                }
                            }, iLIZJ * 1000);
                        }
                    }
                    LJIIJ = true;
                }
            }
        }
        synchronized (LIZLLL) {
            ((ArrayList) LJ).add(c2237141CaT);
            list = null;
            if (LIZLLL().LJIIIIZZ() == 0) {
                int size = ((ArrayList) LJ).size();
                if (c2237031CaILIZJ != null) {
                    iLIZ = c2237031CaILIZJ.LIZ();
                } else {
                    iLIZ = 0;
                }
                if (size >= iLIZ) {
                    list = LJ;
                    LJ = new ArrayList();
                    LJIIJJI = System.currentTimeMillis();
                }
            } else {
                int i = LJFF;
                if (c2237041CaJLIZLLL != null) {
                    iLIZIZ = c2237041CaJLIZLLL.LIZIZ();
                } else {
                    iLIZIZ = 0;
                }
                if (i >= iLIZIZ) {
                    list = LJ;
                    LJ = new ArrayList();
                    LJIIJJI = System.currentTimeMillis();
                    ALog.i("DouyinTraceClientMonitor", "batch send trace data");
                }
            }
        }
        if (list != null && (true ^ list.isEmpty())) {
            LJFF = 0;
            interfaceC2237001CaF.LIZIZ().LIZ(list);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("batch send ");
            sb.append(list.size());
            sb.append(" events");
            ALog.i("DouyinTraceClientMonitor", StringBuilderCache.release(sb));
        }
    }
}
