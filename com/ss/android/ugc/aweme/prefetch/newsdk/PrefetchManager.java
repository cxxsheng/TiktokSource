package com.ss.android.ugc.aweme.prefetch.newsdk;

import X.AbstractC2321961Fnz;
import X.C02NN;
import X.C1908600zep;
import X.C19903812nR;
import X.C2321981Fo1;
import X.C409330Fua;
import X.InterfaceC2321971Fo0;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.locallife.service.LocalLifePoiMonitorService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.poi.settings.PoiSetting;
import com.ss.android.ugc.aweme.prefetch.newsdk.PrefetchManager;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS362S0000000_9;
import kotlin.jvm.internal.AFLambdaS401S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PrefetchManager {
    public static final C02NN<C2321981Fo1> LIZ = new C02NN<>(C19903812nR.LIZ().LIZJ(), AFLambdaS401S0000000_42.get$arr$(101));
    public static final Map<String, String> LIZIZ = new LinkedHashMap();
    public static final C02NN<C409330Fua<?>> LIZJ = new C02NN<>(C19903812nR.LIZ().LIZIZ(), AFLambdaS362S0000000_9.get$arr$(187));

    public static Object LIZJ(String str) {
        Object obj;
        Object obj2 = null;
        if (str == null) {
            return null;
        }
        C02NN<C409330Fua<?>> c02nn = LIZJ;
        C409330Fua<?> c409330Fua = c02nn.get(str);
        if (c409330Fua != null && (obj = c409330Fua.LIZIZ) != null) {
            obj2 = obj;
        }
        c02nn.remove(str);
        return obj2;
    }

    public static C409330Fua LIZIZ(Bundle bundle, Function0 method) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(method, "method");
        Object objInvoke = method.invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(System.currentTimeMillis());
        if (objInvoke != null) {
            iHashCode = objInvoke.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        C409330Fua c409330Fua = new C409330Fua(StringBuilderCache.release(sb), objInvoke);
        LIZJ.put(c409330Fua.LIZ, c409330Fua);
        String key = c409330Fua.LIZ;
        Intrinsics.checkNotNullParameter(key, "key");
        if (bundle != null) {
            FragmentBundleDataDelegateKt.put(bundle, "prefetch_request_data_key", key);
        }
        return c409330Fua;
    }

    public static C1908600zep LIZ(String baseUrl, boolean z, final InterfaceC2321971Fo0 config) {
        AbstractC2321961Fnz abstractC2321961Fnz;
        Intrinsics.checkNotNullParameter(baseUrl, "baseUrl");
        Intrinsics.checkNotNullParameter(config, "config");
        IBuilder iBuilderCreateBuilder = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(baseUrl);
        if (z) {
            abstractC2321961Fnz = new AbstractC2321961Fnz(config) { // from class: X.1Fnx
                public final boolean c;

                @Override // X.AbstractC2321961Fnz
                public final boolean LIZIZ() {
                    return this.c;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(config);
                    Intrinsics.checkNotNullParameter(config, "config");
                    this.c = true;
                }

                /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
                /* JADX WARN: Removed duplicated region for block: B:57:0x0209  */
                @Override // X.AbstractC2321961Fnz
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final com.bytedance.retrofit2.SsResponse<?> LJFF(com.bytedance.retrofit2.intercept.Interceptor.Chain r29, java.lang.String r30, long r31) {
                    /*
                        Method dump skipped, instructions count: 901
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C2321941Fnx.LJFF(com.bytedance.retrofit2.intercept.Interceptor$Chain, java.lang.String, long):com.bytedance.retrofit2.SsResponse");
                }
            };
        } else {
            abstractC2321961Fnz = new AbstractC2321961Fnz(config) { // from class: X.1Fny
                @Override // X.AbstractC2321961Fnz
                public final boolean LIZIZ() {
                    return false;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(config);
                    Intrinsics.checkNotNullParameter(config, "config");
                }

                @Override // X.AbstractC2321961Fnz
                public final SsResponse<?> LJFF(Interceptor.Chain chain, String key, long j) throws Throwable {
                    SsResponse<?> ssResponse;
                    CronetIOException cronetIOException;
                    int statusCode;
                    Intrinsics.checkNotNullParameter(chain, "chain");
                    Intrinsics.checkNotNullParameter(key, "key");
                    C02NN<C2321981Fo1> c02nn = PrefetchManager.LIZ;
                    C2321981Fo1 c2321981Fo1 = c02nn.get(key);
                    if (c2321981Fo1 != null) {
                        c02nn.remove(key);
                        C1016700cSH c1016700cSH = c2321981Fo1.LIZJ;
                        Integer numValueOf = null;
                        Long lValueOf = null;
                        if (!LIZ(c2321981Fo1)) {
                            Throwable th = c2321981Fo1.LIZLLL;
                            if ((th instanceof CronetIOException) && (cronetIOException = (CronetIOException) th) != null && ((statusCode = cronetIOException.getStatusCode()) == 503 || statusCode == 555 || statusCode == 556)) {
                                PoiSetting poiSettingLIZ = C16KL.LIZ();
                                if (poiSettingLIZ == null) {
                                    poiSettingLIZ = C16IF.LIZ;
                                }
                                if (poiSettingLIZ.LJJIJLIJ()) {
                                    throw cronetIOException;
                                }
                            }
                            return LJI(chain, j, "CACHE_VALID_TIME_OUT", "");
                        }
                        if (c1016700cSH != null && c1016700cSH.LIZ == 200) {
                            long jCurrentTimeMillis = System.currentTimeMillis() - j;
                            long j2 = j - c2321981Fo1.LJ;
                            Long l = c2321981Fo1.LJFF;
                            if (l != null) {
                                lValueOf = Long.valueOf(j - l.longValue());
                            }
                            LIZLLL(true, true, jCurrentTimeMillis, j2, lValueOf, c2321981Fo1.LIZIZ.LIZLLL(), c2321981Fo1.LIZIZ.LIZJ());
                            this.b = false;
                            return c1016700cSH.LIZIZ;
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("正式请求 ");
                        sb.append(this.a.getScene());
                        sb.append(" - 取值逻辑错误，或者CODE错误 ");
                        if (c1016700cSH != null) {
                            numValueOf = Integer.valueOf(c1016700cSH.LIZ);
                        }
                        sb.append(numValueOf);
                        StringBuilderCache.release(sb);
                        LIZLLL(false, true, -1L, -1L, null, null, null);
                        Throwable th2 = c2321981Fo1.LIZLLL;
                        if (th2 == null) {
                            if (c1016700cSH == null || (ssResponse = c1016700cSH.LIZIZ) == null) {
                                return LJI(chain, j, "CACHE_DATA_ERROR", "");
                            }
                            return ssResponse;
                        }
                        throw th2;
                    }
                    return LJI(chain, j, "REQUEST_NOT_FOCUS", "预请求未命中");
                }

                public final SsResponse<?> LJI(Interceptor.Chain chain, long j, String str, String str2) {
                    Long lLJI;
                    LIZJ(str, str2);
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (C1489230okQ.LIZ()) {
                        LocalLifePoiMonitorService.LJIIIIZZ().LJII(jElapsedRealtime);
                    } else if (C1903350zWM.LJII == null) {
                        C1903350zWM.LJII = Long.valueOf(jElapsedRealtime);
                        System.currentTimeMillis();
                    }
                    C1903350zWM.LIZIZ();
                    try {
                        SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
                        if (C1489230okQ.LIZ()) {
                            lLJI = LocalLifePoiMonitorService.LJIIIIZZ().LJI();
                        } else {
                            lLJI = C1903350zWM.LJII;
                        }
                        if (lLJI != null) {
                            long jElapsedRealtime2 = SystemClock.elapsedRealtime() - lLJI.longValue();
                            if (C1489230okQ.LIZ()) {
                                LocalLifePoiMonitorService.LJIIIIZZ().LIZ(jElapsedRealtime2);
                            } else {
                                System.currentTimeMillis();
                            }
                            C1903350zWM.LIZIZ();
                            if (C1489230okQ.LIZ()) {
                                LocalLifePoiMonitorService.LJIIIIZZ().LJ();
                            } else {
                                C1903350zWM.LJII = null;
                            }
                        }
                        LIZLLL(true, false, System.currentTimeMillis() - j, -1L, null, null, null);
                        if (ssResponseProceed.code() == 200) {
                            C16WT.LJ = 0;
                        }
                        this.b = false;
                        Intrinsics.checkNotNull(ssResponseProceed);
                        return ssResponseProceed;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pre3.new41.fet14", "off2re", "java/lang/Exception", ProfileManager.VERSION);
                        C16WT.LJ++;
                        LIZLLL(false, false, -1L, -1L, null, null, null);
                        throw e;
                    }
                }
            };
        }
        IBuilder iBuilderAddInterceptor = iBuilderCreateBuilder.addInterceptor(abstractC2321961Fnz);
        Intrinsics.checkNotNull(iBuilderAddInterceptor);
        return new C1908600zep(iBuilderAddInterceptor);
    }
}
