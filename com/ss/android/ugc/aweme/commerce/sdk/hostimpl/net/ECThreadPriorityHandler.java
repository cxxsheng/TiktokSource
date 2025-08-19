package com.ss.android.ugc.aweme.commerce.sdk.hostimpl.net;

import X.C1291480jbT;
import X.C1292430jd0;
import X.C1292440jd1;
import X.C1292470jd4;
import X.C894903Uy;
import X.InterfaceC1115790f26;
import X.InterfaceC1291490jbU;
import X.InterfaceC1292240jch;
import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableUrl;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.commerce.sdk.ab.ECThreadPriorityExperiment;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class ECThreadPriorityHandler implements InterfaceC1292240jch, InterfaceC1115790f26, InterfaceC1291490jbU {
    public final ThreadLocal<C1292430jd0> LIZ = new ThreadLocal<>();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    public static void LJIIJ(C1292430jd0 c1292430jd0) {
        C1292440jd1 c1292440jd1;
        if (Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread()) || (c1292440jd1 = c1292430jd0.LIZ) == null) {
            return;
        }
        try {
            Process.setThreadPriority(c1292440jd1.LIZIZ, c1292440jd1.LIZ);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hos1.ne.ect6", "res7thpri2", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        c1292430jd0.LIZ = null;
    }

    @Override // X.InterfaceC1292240jch
    public final void LIZ(MutableRequest request, NetworkChain chain) {
        C1292470jd4 c1292470jd4;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1292430jd0 c1292430jd0 = this.LIZ.get();
        if (c1292430jd0 != null && (c1292470jd4 = c1292430jd0.LIZIZ) != null) {
            c1292470jd4.LJ = Long.valueOf(System.currentTimeMillis() - c1292430jd0.LIZJ);
        }
    }

    @Override // X.InterfaceC1115790f26
    public final void LIZJ(C1291480jbT<?> response, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1292430jd0 c1292430jd0 = this.LIZ.get();
        if (c1292430jd0 != null) {
            LJIIJ(c1292430jd0);
            C1292470jd4 c1292470jd4 = c1292430jd0.LIZIZ;
            if (c1292470jd4 != null) {
                c1292470jd4.LJFF = Long.valueOf(System.currentTimeMillis() - c1292430jd0.LIZJ);
                c1292470jd4.LJIIIZ = Integer.valueOf(Process.myTid());
                c1292470jd4.LJI();
            }
        }
        this.LIZ.remove();
    }

    @Override // X.InterfaceC1292240jch
    public final SsResponse<?> LJFF(MutableRequest request, NetworkChain chain) {
        List<String> whitelistHost;
        C1292470jd4 c1292470jd4;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        C1292430jd0 c1292430jd0 = new C1292430jd0(0);
        ECThreadPriorityExperiment.LIZ.getClass();
        if (ECThreadPriorityExperiment.LIZ().getEnable() != null) {
            MutableUrl mutableUrl = request.LIZIZ;
            String element = mutableUrl.LIZLLL;
            String url = mutableUrl.LJFF.LIZ();
            Intrinsics.checkNotNullExpressionValue(element, "element");
            if (!StringsKt__StringsKt.isBlank(element) && (whitelistHost = ECThreadPriorityExperiment.LIZ().getWhitelistHost()) != null) {
                Iterator<String> it = whitelistHost.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (StringsKt__StringsKt.contains$default((CharSequence) element, (CharSequence) it.next(), false, 2, (Object) null)) {
                        Intrinsics.checkNotNullParameter(url, "url");
                        if (!StringsKt__StringsKt.isBlank(url)) {
                            ECThreadPriorityExperiment.LIZ.getClass();
                            List<String> whitelistPath = ECThreadPriorityExperiment.LIZ().getWhitelistPath();
                            if (whitelistPath != null && whitelistPath.contains(url)) {
                                c1292430jd0.LIZJ = System.currentTimeMillis();
                                ECThreadPriorityExperiment.LIZ.getClass();
                                Integer enableEvent = ECThreadPriorityExperiment.LIZ().getEnableEvent();
                                if (enableEvent != null && enableEvent.intValue() == 1 && ECThreadPriorityExperiment.LIZ().getEnable() != null) {
                                    c1292470jd4 = new C1292470jd4();
                                    c1292470jd4.LJI = element;
                                    c1292470jd4.LJII = url;
                                    c1292470jd4.LJIIIIZZ = Integer.valueOf(Process.myTid());
                                } else {
                                    c1292470jd4 = null;
                                }
                                c1292430jd0.LIZIZ = c1292470jd4;
                                ECThreadPriorityExperiment.LIZ.getClass();
                                Integer enable = ECThreadPriorityExperiment.LIZ().getEnable();
                                if (enable != null && enable.intValue() == 1 && !Intrinsics.areEqual(ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), ThreadMethodProxy.currentThread())) {
                                    try {
                                        int iMyTid = Process.myTid();
                                        int threadPriority = Process.getThreadPriority(iMyTid);
                                        if (threadPriority > -1) {
                                            Process.setThreadPriority(iMyTid, -1);
                                            c1292430jd0.LIZ = new C1292440jd1(threadPriority, iMyTid);
                                        }
                                        Result.m1866constructorimpl(Unit.INSTANCE);
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.hos1.ne.ect6", "inc2thpri2", "java/lang/Throwable", ProfileManager.VERSION);
                                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                                    }
                                }
                                ECThreadPriorityExperiment.LIZ.getClass();
                                Integer enablePriorityLevel = ECThreadPriorityExperiment.LIZ().getEnablePriorityLevel();
                                if (enablePriorityLevel != null && enablePriorityLevel.intValue() == 1 && ECThreadPriorityExperiment.LIZ().getEnable() != null) {
                                    request.LJFF = 4;
                                }
                            }
                        }
                    }
                }
            }
        }
        this.LIZ.set(c1292430jd0);
        return null;
    }

    @Override // X.InterfaceC1291490jbU
    public final boolean LJ(MutableRequest request, NetworkChain chain, Throwable throwable, int i, boolean z) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        C1292430jd0 c1292430jd0 = this.LIZ.get();
        if (c1292430jd0 != null) {
            LJIIJ(c1292430jd0);
        }
        this.LIZ.remove();
        return false;
    }
}
