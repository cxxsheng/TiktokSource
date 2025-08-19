package com.bytedance.frameworks.baselib.netx.partner;

import X.C1291480jbT;
import X.C1292250jci;
import X.C1292330jcq;
import X.InterfaceC1115790f26;
import X.InterfaceC1291470jbS;
import X.InterfaceC1291490jbU;
import X.InterfaceC1292220jcf;
import X.InterfaceC1292240jch;
import X.InterfaceC1292290jcm;
import X.RunnableC1292280jcl;
import android.os.Handler;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.monitor.PartnerMonitor;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes21.dex */
public final class NetworkPartnerGroup {
    public final List<InterfaceC1292240jch> LIZ = new ArrayList();
    public final List<InterfaceC1291470jbS> LIZIZ = new ArrayList();
    public final List<InterfaceC1115790f26> LIZJ = new ArrayList();
    public final List<InterfaceC1291490jbU> LIZLLL = new ArrayList();
    public final List<InterfaceC1292290jcm> LJ = new ArrayList();

    public static final class PartnerInterceptor implements Interceptor {
        public static final Lazy f = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(17));
        public final List<InterfaceC1292240jch> a;
        public final List<InterfaceC1291470jbS> b;
        public final List<InterfaceC1115790f26> c;
        public final List<InterfaceC1291490jbU> d;
        public final List<InterfaceC1292290jcm> e;

        public PartnerInterceptor(NetworkPartnerGroup partnerGroup) {
            Intrinsics.checkNotNullParameter(partnerGroup, "partnerGroup");
            this.a = new ArrayList(partnerGroup.LIZ);
            this.b = new ArrayList(partnerGroup.LIZIZ);
            this.c = new ArrayList(partnerGroup.LIZJ);
            this.d = new ArrayList(partnerGroup.LIZLLL);
            this.e = new ArrayList(partnerGroup.LJ);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // com.bytedance.retrofit2.intercept.Interceptor
        public final SsResponse<?> intercept(Interceptor.Chain chain) {
            SsResponse<?> ssResponseLIZ;
            Handler handlerLIZ;
            Runnable runnable;
            Object objCreateFailure;
            Intrinsics.checkNotNullParameter(chain, "chain");
            long jUptimeMillis = SystemClock.uptimeMillis();
            final Request request = chain.request();
            Intrinsics.checkNotNullExpressionValue(request, "chain.request()");
            MutableRequest mutableRequest = new MutableRequest(request);
            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
            objectRef.element = "";
            NetworkChain networkChain = new NetworkChain(chain);
            final C1292250jci c1292250jci = networkChain.LIZJ;
            int i = 0;
            do {
                try {
                    SsResponse<?> ssResponseLIZIZ = LIZIZ(mutableRequest, networkChain);
                    if (ssResponseLIZIZ != null) {
                        LJFF(request, ssResponseLIZIZ, null);
                        return ssResponseLIZIZ;
                    }
                    C1292330jcq.LIZ().post(new Runnable() { // from class: X.0jcn
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Iterator it = ((ArrayList) this.a.e).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1292290jcm) it.next()).LJII(request);
                            }
                        }
                    });
                    request = LIZLLL(mutableRequest, networkChain);
                    ssResponseLIZ = LIZ(mutableRequest, networkChain);
                    if (ssResponseLIZ != null) {
                        LJFF(request, ssResponseLIZ, null);
                        final String path = request.getPath();
                        c1292250jci.LIZIZ = SystemClock.uptimeMillis() - jUptimeMillis;
                        handlerLIZ = C1292330jcq.LIZ();
                        runnable = new Runnable() { // from class: X.0jcj
                            public CallbackRunnable _d_p;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // java.lang.Runnable
                            public final void run() {
                                PartnerMonitor partnerMonitor = PartnerMonitor.LIZ;
                                String path2 = path;
                                Intrinsics.checkNotNullExpressionValue(path2, "path");
                                String traceCode = (String) objectRef.element;
                                C1292250jci metrics = c1292250jci;
                                partnerMonitor.getClass();
                                Intrinsics.checkNotNullParameter(traceCode, "traceCode");
                                Intrinsics.checkNotNullParameter(metrics, "metrics");
                                try {
                                    PartnerMonitor.LJIIJ(metrics, path2, traceCode);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.fr.bas.netx.par7.mon.PartnerMonitor", "mo", "java/lang/Throwable", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                                }
                            }
                        };
                        break;
                    }
                    C1292330jcq.LIZ().post(new Runnable() { // from class: X.0jco
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Iterator it = ((ArrayList) this.a.e).iterator();
                            while (it.hasNext()) {
                                ((InterfaceC1292290jcm) it.next()).LJIIIZ(request);
                            }
                        }
                    });
                    long jUptimeMillis2 = SystemClock.uptimeMillis();
                    try {
                        objCreateFailure = chain.proceed(request);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.fr.bas.netx.par7.NetworkPartnerGroup$PartnerInterceptor", "int", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    c1292250jci.LIZ = SystemClock.uptimeMillis() - jUptimeMillis2;
                    Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                    if (thM1869exceptionOrNullimpl == null) {
                        break;
                    }
                    C1292330jcq.LIZ().post(new RunnableC1292280jcl(this, thM1869exceptionOrNullimpl));
                    mutableRequest = new MutableRequest(request);
                    if (LIZJ(mutableRequest, networkChain, thM1869exceptionOrNullimpl, i)) {
                        i++;
                    } else {
                        LJFF(request, null, thM1869exceptionOrNullimpl);
                        throw thM1869exceptionOrNullimpl;
                    }
                } finally {
                    final String path2 = request.getPath();
                    c1292250jci.LIZIZ = SystemClock.uptimeMillis() - jUptimeMillis;
                    C1292330jcq.LIZ().post(new Runnable() { // from class: X.0jcj
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.lang.Runnable
                        public final void run() {
                            PartnerMonitor partnerMonitor = PartnerMonitor.LIZ;
                            String path22 = path2;
                            Intrinsics.checkNotNullExpressionValue(path22, "path");
                            String traceCode = (String) objectRef.element;
                            C1292250jci metrics = c1292250jci;
                            partnerMonitor.getClass();
                            Intrinsics.checkNotNullParameter(traceCode, "traceCode");
                            Intrinsics.checkNotNullParameter(metrics, "metrics");
                            try {
                                PartnerMonitor.LJIIJ(metrics, path22, traceCode);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.fr.bas.netx.par7.mon.PartnerMonitor", "mo", "java/lang/Throwable", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                            }
                        }
                    });
                }
            } while (i < 10);
            ResultKt.throwOnFailure(objCreateFailure);
            final SsResponse ssResponse = (SsResponse) objCreateFailure;
            C1292330jcq.LIZ().post(new Runnable() { // from class: X.0jcp
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = ((ArrayList) this.a.e).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1292290jcm) it.next()).LIZIZ(ssResponse);
                    }
                }
            });
            C1291480jbT<?> c1291480jbT = new C1291480jbT<>(ssResponse);
            String strLIZJ = c1291480jbT.LIZLLL.LIZJ("x-tt-logid");
            T t2 = strLIZJ;
            if (strLIZJ == null) {
                t2 = "";
            }
            objectRef.element = t2;
            ssResponseLIZ = LJ(c1291480jbT, networkChain);
            LJFF(request, ssResponseLIZ, null);
            Request request2 = chain.request();
            Intrinsics.checkNotNullExpressionValue(request2, "chain.request()");
            request2.getMetrics().bizExtraInfo.put("network_parter_requestduration", c1292250jci.LIZJ);
            Request request3 = chain.request();
            Intrinsics.checkNotNullExpressionValue(request3, "chain.request()");
            request3.getMetrics().bizExtraInfo.put("network_parter_responseduration", c1292250jci.LIZLLL);
            final String path3 = request.getPath();
            c1292250jci.LIZIZ = SystemClock.uptimeMillis() - jUptimeMillis;
            handlerLIZ = C1292330jcq.LIZ();
            runnable = new Runnable() { // from class: X.0jcj
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    PartnerMonitor partnerMonitor = PartnerMonitor.LIZ;
                    String path22 = path3;
                    Intrinsics.checkNotNullExpressionValue(path22, "path");
                    String traceCode = (String) objectRef.element;
                    C1292250jci metrics = c1292250jci;
                    partnerMonitor.getClass();
                    Intrinsics.checkNotNullParameter(traceCode, "traceCode");
                    Intrinsics.checkNotNullParameter(metrics, "metrics");
                    try {
                        PartnerMonitor.LJIIJ(metrics, path22, traceCode);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.fr.bas.netx.par7.mon.PartnerMonitor", "mo", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    }
                }
            };
            handlerLIZ.post(runnable);
            return ssResponseLIZ;
        }

        public final SsResponse<?> LIZ(MutableRequest mutableRequest, NetworkChain networkChain) throws Throwable {
            C1292250jci c1292250jci = networkChain.LIZJ;
            try {
                Iterator it = ((ArrayList) this.a).iterator();
                while (it.hasNext()) {
                    InterfaceC1292240jch interfaceC1292240jch = (InterfaceC1292240jch) it.next();
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    interfaceC1292240jch.LIZ(mutableRequest, networkChain);
                    String name = interfaceC1292240jch.LJIIIIZZ();
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                    c1292250jci.getClass();
                    Intrinsics.checkNotNullParameter(name, "name");
                    HashMap<String, Long> map = c1292250jci.LJFF;
                    map.put(name, Long.valueOf(C1292250jci.LIZ(jUptimeMillis2, map.get(name))));
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.netx.par7.NetworkPartnerGroup$PartnerInterceptor", "blockAfterRequestReady", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl == null) {
                    return (SsResponse) objCreateFailure;
                }
                C1292330jcq.LIZ().post(new RunnableC1292280jcl(this, thM1869exceptionOrNullimpl));
                throw thM1869exceptionOrNullimpl;
            }
        }

        public final SsResponse<?> LIZIZ(MutableRequest mutableRequest, NetworkChain networkChain) throws Throwable {
            C1292250jci c1292250jci = networkChain.LIZJ;
            try {
                Iterator it = ((ArrayList) this.a).iterator();
                while (it.hasNext()) {
                    InterfaceC1292240jch interfaceC1292240jch = (InterfaceC1292240jch) it.next();
                    long jUptimeMillis = SystemClock.uptimeMillis();
                    SsResponse<?> ssResponseLJFF = interfaceC1292240jch.LJFF(mutableRequest, networkChain);
                    String name = interfaceC1292240jch.LJIIIIZZ();
                    long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                    c1292250jci.getClass();
                    Intrinsics.checkNotNullParameter(name, "name");
                    HashMap<String, Long> map = c1292250jci.LJFF;
                    map.put(name, Long.valueOf(C1292250jci.LIZ(jUptimeMillis2, map.get(name))));
                    if (ssResponseLJFF != null) {
                        return ssResponseLJFF;
                    }
                }
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.fr.bas.netx.par7.NetworkPartnerGroup$PartnerInterceptor", "blockBeforeHandleRequest", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl == null) {
                    return (SsResponse) objCreateFailure;
                }
                C1292330jcq.LIZ().post(new RunnableC1292280jcl(this, thM1869exceptionOrNullimpl));
                throw thM1869exceptionOrNullimpl;
            }
        }

        public final Request LIZLLL(MutableRequest mutableRequest, NetworkChain networkChain) {
            C1292250jci c1292250jci = networkChain.LIZJ;
            Iterator it = ((ArrayList) this.b).iterator();
            while (it.hasNext()) {
                InterfaceC1291470jbS interfaceC1291470jbS = (InterfaceC1291470jbS) it.next();
                long jUptimeMillis = SystemClock.uptimeMillis();
                interfaceC1291470jbS.LJI(mutableRequest, networkChain);
                String name = interfaceC1291470jbS.LJIIIIZZ();
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                c1292250jci.getClass();
                Intrinsics.checkNotNullParameter(name, "name");
                HashMap<String, Long> map = c1292250jci.LIZJ;
                map.put(name, Long.valueOf(C1292250jci.LIZ(jUptimeMillis2, map.get(name))));
            }
            return mutableRequest.LIZ();
        }

        public final SsResponse<?> LJ(C1291480jbT<?> c1291480jbT, NetworkChain networkChain) {
            C1292250jci c1292250jci = networkChain.LIZJ;
            Iterator it = ((ArrayList) this.c).iterator();
            while (it.hasNext()) {
                InterfaceC1115790f26 interfaceC1115790f26 = (InterfaceC1115790f26) it.next();
                long jUptimeMillis = SystemClock.uptimeMillis();
                interfaceC1115790f26.LIZJ(c1291480jbT, networkChain);
                String name = interfaceC1115790f26.LJIIIIZZ();
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                c1292250jci.getClass();
                Intrinsics.checkNotNullParameter(name, "name");
                HashMap<String, Long> map = c1292250jci.LIZLLL;
                map.put(name, Long.valueOf(C1292250jci.LIZ(jUptimeMillis2, map.get(name))));
            }
            return c1291480jbT.LIZ();
        }

        public final void LJFF(final Request request, final SsResponse<?> ssResponse, final Throwable th) {
            C1292330jcq.LIZ().post(new Runnable() { // from class: X.0jck
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator it = ((ArrayList) this.a.e).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1292290jcm) it.next()).LIZLLL(request, ssResponse, th);
                    }
                }
            });
        }

        public final boolean LIZJ(MutableRequest mutableRequest, NetworkChain networkChain, Throwable th, int i) {
            C1292250jci c1292250jci = networkChain.LIZJ;
            Iterator it = ((ArrayList) this.d).iterator();
            boolean z = false;
            while (it.hasNext()) {
                InterfaceC1291490jbU interfaceC1291490jbU = (InterfaceC1291490jbU) it.next();
                long jUptimeMillis = SystemClock.uptimeMillis();
                if (!z && !interfaceC1291490jbU.LJ(mutableRequest, networkChain, th, i, z)) {
                    z = false;
                } else {
                    z = true;
                }
                String name = interfaceC1291490jbU.LJIIIIZZ();
                long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
                c1292250jci.getClass();
                Intrinsics.checkNotNullParameter(name, "name");
                HashMap<String, Long> map = c1292250jci.LJ;
                map.put(name, Long.valueOf(C1292250jci.LIZ(jUptimeMillis2, map.get(name))));
            }
            return z;
        }
    }

    public final void LIZ(InterfaceC1292220jcf partner) {
        Intrinsics.checkNotNullParameter(partner, "partner");
        if (partner instanceof InterfaceC1292290jcm) {
            ((ArrayList) this.LJ).add(partner);
            return;
        }
        if (partner instanceof InterfaceC1292240jch) {
            ((ArrayList) this.LIZ).add(partner);
        }
        if (partner instanceof InterfaceC1291490jbU) {
            ((ArrayList) this.LIZLLL).add(partner);
        }
        if (partner instanceof InterfaceC1115790f26) {
            ((ArrayList) this.LIZJ).add(partner);
        }
        if (partner instanceof InterfaceC1291470jbS) {
            ((ArrayList) this.LIZIZ).add(partner);
        }
    }

    public final void LIZIZ(NetworkPartnerGroup superGroup) {
        Intrinsics.checkNotNullParameter(superGroup, "superGroup");
        ((ArrayList) this.LIZ).addAll(superGroup.LIZ);
        ((ArrayList) this.LIZIZ).addAll(superGroup.LIZIZ);
        ((ArrayList) this.LIZJ).addAll(superGroup.LIZJ);
        ((ArrayList) this.LIZLLL).addAll(superGroup.LIZLLL);
        ((ArrayList) this.LJ).addAll(superGroup.LJ);
    }
}
