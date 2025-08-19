package com.bytedance.frameworks.baselib.netx.cache;

import X.C03S9;
import X.C1291480jbT;
import X.C1292150jcY;
import X.C1292180jcb;
import X.C1292200jcd;
import X.C1292210jce;
import X.C894903Uy;
import X.InterfaceC1115790f26;
import X.InterfaceC1292240jch;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableRequest;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class NetXCacheHandler implements InterfaceC1292240jch, InterfaceC1115790f26 {
    public static final NetXCacheHandler LIZ = new NetXCacheHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1292240jch
    public final void LIZ(MutableRequest request, NetworkChain chain) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
    }

    @Override // X.InterfaceC1115790f26
    public final void LIZJ(C1291480jbT<?> response, NetworkChain chain) {
        C1292180jcb c1292180jcb;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(chain, "chain");
        Object objLIZ = chain.LIZ(this);
        if (!(objLIZ instanceof MutableRequest)) {
            objLIZ = null;
        }
        MutableRequest mutableRequest = (MutableRequest) objLIZ;
        if (mutableRequest != null && (c1292180jcb = C1292150jcY.LIZ) != null) {
            SsResponse<?> ssResponseLIZ = response.LIZ();
            String strLIZJ = c1292180jcb.LIZJ(mutableRequest);
            if (!Intrinsics.areEqual(strLIZJ, c1292180jcb.LIZIZ)) {
                if (Intrinsics.areEqual(strLIZJ, c1292180jcb.LIZJ)) {
                    c1292180jcb.LJ(mutableRequest, ssResponseLIZ);
                } else {
                    c1292180jcb.LJ(mutableRequest, ssResponseLIZ);
                    c1292180jcb.LIZ(strLIZJ);
                }
            }
        }
    }

    @Override // X.InterfaceC1292240jch
    public final SsResponse<?> LJFF(MutableRequest request, NetworkChain chain) {
        C1292180jcb c1292180jcb;
        Map<String, Object> map;
        Map<String, Object> map2;
        Map<String, Object> map3;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(chain, "chain");
        if ((C03S9.LIZIZ(request) || C03S9.LIZJ(request)) && (c1292180jcb = C1292150jcY.LIZ) != null) {
            try {
                if ((C03S9.LIZIZ(request) || C03S9.LIZJ(request)) && C1292210jce.LIZIZ(request, 1)) {
                    RetrofitMetrics retrofitMetrics = chain.LIZIZ;
                    if (retrofitMetrics != null && (map3 = retrofitMetrics.bizExtraInfo) != null) {
                        map3.put("biz_cache_enable", 1);
                    }
                    SsResponse<?> ssResponseLJIIJ = LJIIJ(c1292180jcb, request, chain);
                    if (ssResponseLJIIJ != null) {
                        RetrofitMetrics retrofitMetrics2 = chain.LIZIZ;
                        if (retrofitMetrics2 != null && (map2 = retrofitMetrics2.bizExtraInfo) != null) {
                            map2.put("biz_cache_type", 1);
                            return ssResponseLJIIJ;
                        }
                    } else {
                        RetrofitMetrics retrofitMetrics3 = chain.LIZIZ;
                        if (retrofitMetrics3 != null && (map = retrofitMetrics3.bizExtraInfo) != null) {
                            map.put("biz_cache_type", 0);
                        }
                    }
                    return ssResponseLJIIJ;
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.ca.NetXCacheHandler", "blockBeforeHandleRequest", "java/lang/Exception", ProfileManager.VERSION);
                c1292180jcb.LIZ(c1292180jcb.LIZJ(request));
                return null;
            }
        }
        return null;
    }

    public final SsResponse<?> LJIIJ(C1292180jcb c1292180jcb, MutableRequest cacheRefresh, NetworkChain putData) {
        boolean zAwait;
        Intrinsics.checkNotNullParameter(cacheRefresh, "$this$cacheRefresh");
        SsResponse<?> ssResponseLIZLLL = null;
        if (C1292210jce.LIZIZ(cacheRefresh, 8)) {
            Intrinsics.checkNotNullParameter(putData, "$this$putData");
            putData.LIZIZ(this, cacheRefresh);
            return null;
        }
        String strLIZJ = c1292180jcb.LIZJ(cacheRefresh);
        if (!Intrinsics.areEqual(strLIZJ, c1292180jcb.LIZIZ)) {
            if (Intrinsics.areEqual(strLIZJ, c1292180jcb.LIZJ)) {
                ssResponseLIZLLL = c1292180jcb.LIZLLL(cacheRefresh);
            } else {
                C1292200jcd c1292200jcd = c1292180jcb.LIZ.get(strLIZJ);
                if (c1292200jcd != null) {
                    ReentrantLock reentrantLock = c1292200jcd.LIZ;
                    reentrantLock.lock();
                    try {
                        try {
                            zAwait = c1292200jcd.LIZIZ.await(5000L, TimeUnit.MILLISECONDS);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.fr.bas.netx.ca.str.PendingCacheStrategy$CacheLock", "doWait", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            zAwait = false;
                        }
                        if (!zAwait) {
                            c1292180jcb.LIZ.remove(strLIZJ);
                        }
                    } finally {
                        reentrantLock.unlock();
                    }
                }
                ssResponseLIZLLL = c1292180jcb.LIZLLL(cacheRefresh);
                if (ssResponseLIZLLL == null) {
                    c1292180jcb.LIZ.put(strLIZJ, new C1292200jcd());
                }
            }
        }
        if (!C1292210jce.LIZIZ(cacheRefresh, 4) && ssResponseLIZLLL == null) {
            Intrinsics.checkNotNullParameter(putData, "$this$putData");
            putData.LIZIZ(this, cacheRefresh);
        }
        return ssResponseLIZLLL;
    }
}
