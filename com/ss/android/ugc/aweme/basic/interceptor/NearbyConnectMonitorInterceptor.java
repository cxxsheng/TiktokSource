package com.ss.android.ugc.aweme.basic.interceptor;

import O.O;
import X.InterfaceC975820bOL;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class NearbyConnectMonitorInterceptor implements Interceptor {
    public final Map<String, String> a = new HashMap();
    public Map<String, String> b = new HashMap();
    public Map<String, Long> c = new HashMap();

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) {
        BaseHttpRequestInfo baseHttpRequestInfo;
        BaseHttpRequestInfo baseHttpRequestInfo2 = null;
        if (chain == null) {
            return null;
        }
        SsResponse<?> ssResponseProceed = chain.proceed(chain.request());
        try {
            RetrofitMetrics retrofitMetricsMetrics = chain.metrics();
            Object extraInfo = ssResponseProceed.raw().getExtraInfo();
            if (extraInfo instanceof BaseHttpRequestInfo) {
                baseHttpRequestInfo = (BaseHttpRequestInfo) extraInfo;
            } else {
                baseHttpRequestInfo = null;
            }
            Map mapLIZ = LIZ(baseHttpRequestInfo, retrofitMetricsMetrics);
            RetrofitMetrics retrofitMetricsMetrics2 = chain.metrics();
            Object extraInfo2 = ssResponseProceed.raw().getExtraInfo();
            if (extraInfo2 instanceof BaseHttpRequestInfo) {
                baseHttpRequestInfo2 = (BaseHttpRequestInfo) extraInfo2;
            }
            this.c = LIZIZ(baseHttpRequestInfo2, retrofitMetricsMetrics2);
            if (!mapLIZ.isEmpty()) {
                ((HashMap) this.a).putAll(mapLIZ);
                try {
                    ((HashMap) this.a).put("net_timestamp", GsonUtil.toJson(this.c));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.int2.nea7", "int", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            Object objBody = ssResponseProceed.body();
            if (objBody instanceof InterfaceC975820bOL) {
                ((InterfaceC975820bOL) objBody).setParameters(this.a);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLIZ.size()));
            for (Object obj : ((LinkedHashMap) mapLIZ).entrySet()) {
                new StringBuilder();
                linkedHashMap.put(O.C("net_", (String) ((Map.Entry) obj).getKey()), ((Map.Entry) obj).getValue());
            }
            this.b = MapsKt__MapsKt.toMutableMap(linkedHashMap);
            return ssResponseProceed;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bas1.int2.nea7", "int", "java/lang/Throwable", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(th2);
            return ssResponseProceed;
        }
    }

    public static long LIZJ(long j, long j2) {
        if (j <= 0 || j2 <= 0 || j > j2) {
            return 0L;
        }
        return RangesKt___RangesKt.coerceAtLeast(j2 - j, 0L);
    }

    public static Map LIZIZ(BaseHttpRequestInfo baseHttpRequestInfo, RetrofitMetrics retrofitMetrics) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (retrofitMetrics != null) {
            linkedHashMap.put("net_app_request_start_time", Long.valueOf(retrofitMetrics.appLevelRequestStart));
            linkedHashMap.put("net_to_request_start_uptime", Long.valueOf(retrofitMetrics.toRequestStartTime));
            linkedHashMap.put("net_to_request_end_uptime", Long.valueOf(retrofitMetrics.toRequestEndTime));
            linkedHashMap.put("net_response_chain_uptime", Long.valueOf(retrofitMetrics.responseChainTime));
            linkedHashMap.put("net_before_all_intercept_time", Long.valueOf(retrofitMetrics.beforeAllInterceptors));
            linkedHashMap.put("net_call_server_intercept_time", Long.valueOf(retrofitMetrics.callServerInterceptorTime));
            linkedHashMap.put("net_execute_call_start_uptime", Long.valueOf(retrofitMetrics.executeCallStartTime));
            linkedHashMap.put("net_call_execute_start_time", Long.valueOf(retrofitMetrics.callExecuteStartTime));
            linkedHashMap.put("net_execute_call_end_uptime", Long.valueOf(retrofitMetrics.executeCallEndTime));
            linkedHashMap.put("net_monitor_intercept_response_uptime", Long.valueOf(SystemClock.uptimeMillis()));
            long j = retrofitMetrics.executeTime;
            if (j > 0) {
                linkedHashMap.put("net_execute_uptime", Long.valueOf(j));
            }
            long j2 = retrofitMetrics.enqueueTime;
            if (j2 > 0) {
                linkedHashMap.put("net_enqueue_uptime", Long.valueOf(j2));
            }
        }
        if (baseHttpRequestInfo != null) {
            linkedHashMap.put("net_request_start_time", Long.valueOf(baseHttpRequestInfo.requestStart));
            linkedHashMap.put("net_native_request_start_time", Long.valueOf(baseHttpRequestInfo.nativeRequestStartTime));
            linkedHashMap.put("net_response_back_time", Long.valueOf(baseHttpRequestInfo.responseBack));
            linkedHashMap.put("net_complete_read_response_time", Long.valueOf(baseHttpRequestInfo.completeReadResponse));
            linkedHashMap.put("net_request_end_time", Long.valueOf(baseHttpRequestInfo.requestEnd));
        }
        return linkedHashMap;
    }

    public static Map LIZ(BaseHttpRequestInfo baseHttpRequestInfo, RetrofitMetrics retrofitMetrics) {
        String str;
        int iRoundToInt;
        Object next;
        long jLongValue;
        Object next2;
        long jLongValue2;
        Unit unit;
        List listSplit$default;
        Object objCreateFailure;
        List listSplit$default2;
        Object objCreateFailure2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = 0L;
        if (retrofitMetrics != null) {
            long j = retrofitMetrics.enqueueTime;
            if (j > 0) {
                linkedHashMap.put("enqueue_wait_time", String.valueOf(LIZJ(j, retrofitMetrics.responseChainTime)));
                linkedHashMap.put("enqueue_time", String.valueOf(LIZJ(retrofitMetrics.enqueueTime, SystemClock.uptimeMillis())));
            }
            long j2 = retrofitMetrics.executeTime;
            if (j2 > 0) {
                linkedHashMap.put("execute_wait_time", String.valueOf(LIZJ(j2, retrofitMetrics.responseChainTime)));
                linkedHashMap.put("execute_time", String.valueOf(LIZJ(retrofitMetrics.executeTime, SystemClock.uptimeMillis())));
            }
            linkedHashMap.put("request_parse", String.valueOf(LIZJ(retrofitMetrics.toRequestStartTime, retrofitMetrics.toRequestEndTime)));
            linkedHashMap.put("other_intercept_request_time", String.valueOf(LIZJ(retrofitMetrics.beforeAllInterceptors, retrofitMetrics.callServerInterceptorTime)));
            linkedHashMap.put("execute_call_time", String.valueOf(LIZJ(retrofitMetrics.executeCallStartTime, retrofitMetrics.executeCallEndTime)));
            long jLIZJ = LIZJ(retrofitMetrics.executeCallEndTime, SystemClock.uptimeMillis());
            long jLIZJ2 = LIZJ(retrofitMetrics.toResponseStartTime, retrofitMetrics.toResponseEndTime);
            linkedHashMap.put("json_to_model_time", String.valueOf(jLIZJ2));
            if (jLIZJ > 0 && jLIZJ2 > 0 && jLIZJ > jLIZJ2) {
                linkedHashMap.put("other_after_monitor_intercept_response_time", String.valueOf(jLIZJ - jLIZJ2));
            }
            linkedHashMap.put("compress_type", retrofitMetrics.responseCompressType);
        }
        if (baseHttpRequestInfo != null) {
            try {
                if (baseHttpRequestInfo.isSocketReused) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("is_socket_reused", str);
                linkedHashMap.put("dns_time", String.valueOf(RangesKt___RangesKt.coerceAtLeast(baseHttpRequestInfo.dnsTime, 0L)));
                linkedHashMap.put("tcp_time", String.valueOf(RangesKt___RangesKt.coerceAtLeast(baseHttpRequestInfo.connectTime, 0L) - RangesKt___RangesKt.coerceAtLeast(baseHttpRequestInfo.sslTime, 0L)));
                linkedHashMap.put("connect_time", String.valueOf(RangesKt___RangesKt.coerceAtLeast(baseHttpRequestInfo.connectTime, 0L)));
                linkedHashMap.put("ssl_time", String.valueOf(RangesKt___RangesKt.coerceAtLeast(baseHttpRequestInfo.sslTime, 0L)));
                linkedHashMap.put("send_time", String.valueOf(baseHttpRequestInfo.sendTime));
                linkedHashMap.put("ttfb_time", String.valueOf(baseHttpRequestInfo.ttfbMs));
                linkedHashMap.put("receive_time", String.valueOf(baseHttpRequestInfo.receiveTime));
                linkedHashMap.put("total_time", String.valueOf(baseHttpRequestInfo.totalTime));
                linkedHashMap.put("request_time", String.valueOf(baseHttpRequestInfo.sendTime));
                linkedHashMap.put("wait_rsp_time", String.valueOf(baseHttpRequestInfo.ttfbMs));
                linkedHashMap.put("response_time", String.valueOf(baseHttpRequestInfo.receiveTime));
                linkedHashMap.put("pure_req_total_time", String.valueOf(baseHttpRequestInfo.totalTime));
                long j3 = baseHttpRequestInfo.receivedByteCount;
                if (j3 <= 0) {
                    iRoundToInt = 0;
                } else if (j3 < 1000) {
                    iRoundToInt = 1;
                } else {
                    iRoundToInt = MathKt__MathJVMKt.roundToInt(j3 / 1000.0f);
                }
                linkedHashMap.put("total_received_bytes", String.valueOf(iRoundToInt));
                String string = JSONObjectProtectorUtils.getString(new JSONObject(baseHttpRequestInfo.responseHeaders), "server-timing");
                Intrinsics.checkNotNull(string);
                Iterator it = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (StringsKt__StringsJVMKt.startsWith$default(StringsKt__StringsKt.trim((CharSequence) next).toString(), "inner;", false, 2, null)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                String str2 = (String) next;
                if (str2 != null && (listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, (Object) null)) != null && listSplit$default2.size() > 1) {
                    try {
                        objCreateFailure2 = Long.valueOf(Long.parseLong(StringsKt__StringsKt.trim((CharSequence) listSplit$default2.get(1)).toString()));
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bas1.int2.nea7", "bucomnet1p", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure2)) {
                        objCreateFailure2 = obj;
                    }
                    jLongValue = ((Number) objCreateFailure2).longValue();
                } else {
                    jLongValue = 0;
                }
                Iterator it2 = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null).iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (StringsKt__StringsJVMKt.startsWith$default(StringsKt__StringsKt.trim((CharSequence) next2).toString(), "origin;", false, 2, null)) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                String str3 = (String) next2;
                if (str3 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str3, new String[]{"="}, false, 0, 6, (Object) null)) != null && listSplit$default.size() > 1) {
                    try {
                        objCreateFailure = Long.valueOf(Long.parseLong(StringsKt__StringsKt.trim((CharSequence) listSplit$default.get(1)).toString()));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.bas1.int2.nea7", "bucomnet1p", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj = objCreateFailure;
                    }
                    jLongValue2 = ((Number) obj).longValue();
                } else {
                    jLongValue2 = 0;
                }
                linkedHashMap.put("inner_time", String.valueOf(jLongValue));
                linkedHashMap.put("origin_time", String.valueOf(jLongValue2));
                unit = Unit.INSTANCE;
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.bas1.int2.nea7", "bucomnet1p", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th3));
                return linkedHashMap;
            }
        } else {
            unit = null;
        }
        Result.m1866constructorimpl(unit);
        return linkedHashMap;
    }
}
