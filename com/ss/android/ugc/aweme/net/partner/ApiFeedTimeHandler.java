package com.ss.android.ugc.aweme.net.partner;

import X.C1241500iIr;
import X.C1259950imc;
import X.C1290670jaA;
import X.C1291480jbT;
import X.C1292560jdD;
import X.C1292570jdE;
import X.C894903Uy;
import X.C997103oM;
import X.InterfaceC1115790f26;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.netx.partner.NetworkChain;
import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableUrl;
import com.bytedance.retrofit2.RetrofitMetrics;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class ApiFeedTimeHandler implements InterfaceC1115790f26 {
    public static final ApiFeedTimeHandler LIZ = new ApiFeedTimeHandler();

    @Override // X.InterfaceC1292220jcf
    public final String LJIIIIZZ() {
        return C894903Uy.LIZ(this);
    }

    @Override // X.InterfaceC1115790f26
    public final void LIZJ(C1291480jbT<?> response, NetworkChain chain) {
        Object obj;
        long j;
        long j2;
        Intrinsics.checkNotNullParameter(response, "response");
        Intrinsics.checkNotNullParameter(chain, "chain");
        MutableUrl mutableUrl = response.LIZ;
        if (mutableUrl != null) {
            if ((StringsKt__StringsKt.contains$default((CharSequence) mutableUrl.LJFF.LIZ(), (CharSequence) "/aweme/v2/feed/", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) response.LIZ.LJFF.LIZ(), (CharSequence) "/aweme/v1/feed/", false, 2, (Object) null)) && (obj = response.LJFF) != null && (obj instanceof BaseHttpRequestInfo)) {
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo<*>");
                BaseHttpRequestInfo baseHttpRequestInfo = (BaseHttpRequestInfo) obj;
                if (baseHttpRequestInfo.requestEnd > 0) {
                    C1292560jdD c1292560jdD = C1292570jdE.LIZ;
                    String strLIZ = response.LIZ.LJFF.LIZ();
                    RetrofitMetrics retrofitMetrics = baseHttpRequestInfo.metrics;
                    c1292560jdD.getClass();
                    if (strLIZ != null && retrofitMetrics != null) {
                        C1259950imc c1259950imc = C997103oM.LIZ;
                        if ((c1259950imc.LJ || (!C1241500iIr.LIZ)) && C1290670jaA.LIZIZ(strLIZ)) {
                            long j3 = baseHttpRequestInfo.beforeAllInterceptors;
                            long j4 = j3 - baseHttpRequestInfo.appLevelRequestStart;
                            long j5 = baseHttpRequestInfo.requestStart;
                            long j6 = j5 - j3;
                            long j7 = baseHttpRequestInfo.responseBack;
                            long j8 = j7 - j5;
                            long j9 = baseHttpRequestInfo.requestEnd - j7;
                            int size = retrofitMetrics.interceptorResponseInfos.size();
                            if (size > 0) {
                                long j10 = retrofitMetrics.interceptorResponseInfos.get(size - 1).end;
                                j2 = j10 - retrofitMetrics.toResponseEndTime;
                                long j11 = retrofitMetrics.executeTime;
                                if (j11 <= 0) {
                                    j11 = retrofitMetrics.enqueueTime;
                                }
                                j = j10 - j11;
                            } else {
                                j = 0;
                                j2 = 0;
                            }
                            if (c1259950imc.LJ) {
                                c1259950imc.LJFF("feed_api_to_net_api", baseHttpRequestInfo.appLevelRequestStart, false);
                                c1259950imc.LJ(j4, "feed_net_api_to_interceptors");
                                c1259950imc.LJ(j6, "feed_interceptors_pre_duration");
                                c1259950imc.LJ(j8, "feed_network_to_response");
                                c1259950imc.LJ(j9, "feed_read_response_duration");
                                c1259950imc.LJ(j2, "feed_interceptors_post_duration");
                                c1259950imc.LJ(j, "feed_net_api_total");
                                C1292560jdD.LIZJ(retrofitMetrics);
                                C1292560jdD.LIZ(baseHttpRequestInfo);
                            }
                            if (!C1241500iIr.LIZ) {
                                C1241500iIr.LIZLLL(baseHttpRequestInfo.appLevelRequestStart, "feed_api_to_net_api");
                                C1241500iIr.LIZJ(j4, "feed_net_api_to_interceptors");
                                C1241500iIr.LIZJ(j6, "feed_interceptors_pre_duration");
                                C1241500iIr.LIZJ(j2, "feed_interceptors_post_duration");
                            }
                        }
                    }
                }
            }
        }
    }
}
