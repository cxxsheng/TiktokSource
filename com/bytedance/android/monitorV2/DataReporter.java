package com.bytedance.android.monitorV2;

import X.C14UH;
import X.C1563800qgh;
import X.C1GX5;
import X.C1GX6;
import X.C2337961GWx;
import X.C2337971GWy;
import X.InterfaceC2214281Beh;
import android.text.TextUtils;
import com.bytedance.android.monitorV2.DataReporter;
import com.bytedance.android.monitorV2.dataprocessor.TypedDataDispatcher;
import com.bytedance.android.monitorV2.event.CommonEvent;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.Switches;
import com.bytedance.android.monitorV2.hybridSetting.entity.BidInfo;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.util.ConvertUtil;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.android.monitorV2.util.ReportDataUtils;
import com.bytedance.android.monitorV2.webview.IHybridMonitor;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.coremedia.iso.boxes.UserBox;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class DataReporter {
    public static final TypedDataDispatcher LIZ;
    public static final C2337971GWy LIZIZ;
    public static final ConcurrentHashMap<String, AtomicLong> LIZJ;

    static {
        TypedDataDispatcher typedDataDispatcher = new TypedDataDispatcher();
        LIZ = typedDataDispatcher;
        LIZIZ = new C2337971GWy();
        LIZJ = new ConcurrentHashMap<>();
        TypedDataDispatcher.DataType dataType = TypedDataDispatcher.DataType.REPORT_DATA;
        InterfaceC2214281Beh interfaceC2214281Beh = new InterfaceC2214281Beh() { // from class: X.1GWz
            @Override // X.InterfaceC2214281Beh
            public final void LIZ(Object data) {
                Object objCreateFailure;
                IHybridMonitor iHybridMonitor;
                Intrinsics.checkNotNullParameter(data, "data");
                try {
                    if (data instanceof Pair) {
                        Object first = ((Pair) data).getFirst();
                        if (first instanceof CommonEvent) {
                            TypedDataDispatcher typedDataDispatcher2 = DataReporter.LIZ;
                            Object first2 = ((Pair) data).getFirst();
                            Intrinsics.checkNotNull(first2, "null cannot be cast to non-null type com.bytedance.android.monitorV2.event.CommonEvent");
                            CommonEvent commonEvent = (CommonEvent) first2;
                            Object second = ((Pair) data).getSecond();
                            if (second instanceof IHybridMonitor) {
                                iHybridMonitor = (IHybridMonitor) second;
                            } else {
                                iHybridMonitor = null;
                            }
                            DataReporter.LJFF(commonEvent, iHybridMonitor);
                        } else if (first instanceof CustomEvent) {
                            TypedDataDispatcher typedDataDispatcher3 = DataReporter.LIZ;
                            Object first3 = ((Pair) data).getFirst();
                            Intrinsics.checkNotNull(first3, "null cannot be cast to non-null type com.bytedance.android.monitorV2.event.CustomEvent");
                            DataReporter.LJII((CustomEvent) first3);
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.mon1.dat53", "oddis2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    ExceptionUtil.handleException(thM1869exceptionOrNullimpl);
                }
            }
        };
        Intrinsics.checkNotNullParameter(dataType, "dataType");
        typedDataDispatcher.LIZJ.put(dataType, interfaceC2214281Beh);
    }

    public static boolean LIZ(CustomEvent customEvent) {
        Intrinsics.checkNotNullParameter(customEvent, "customEvent");
        String str = customEvent.LJIIJJI;
        String eventName = customEvent.getCustomInfo().getEventName();
        if (TextUtils.isEmpty(eventName)) {
            return false;
        }
        if (ConvertUtil.isSampleForEventName(str, eventName) == 1) {
            String str2 = String.format("bid: %s, event: %s, sample hit", Arrays.copyOf(new Object[]{str, eventName}, 2));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            MonitorLog.i("DataReporter", str2);
        } else {
            if (ConvertUtil.isSampleForEventName(str, eventName) == 0) {
                String str3 = String.format("bid: %s, event: %s, sample not hit", Arrays.copyOf(new Object[]{str, eventName}, 2));
                Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                MonitorLog.i("DataReporter", str3);
                return false;
            }
            String str4 = String.format("bid: %s, event: %s, sample not found, checking all...", Arrays.copyOf(new Object[]{str, eventName}, 2));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            MonitorLog.i("DataReporter", str4);
            String eventName2 = customEvent.getCustomInfo().getEventName();
            if (TextUtils.isEmpty(eventName2)) {
                return false;
            }
            if (ConvertUtil.isSampleForAllEventName(eventName2) == 1) {
                String str5 = String.format("event: %s, sample hit", Arrays.copyOf(new Object[]{eventName2}, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                MonitorLog.i("DataReporter", str5);
            } else {
                if (ConvertUtil.isSampleForAllEventName(eventName2) == 0) {
                    String str6 = String.format("event: %s, sample not hit", Arrays.copyOf(new Object[]{eventName2}, 1));
                    Intrinsics.checkNotNullExpressionValue(str6, "format(...)");
                    MonitorLog.i("DataReporter", str6);
                    return false;
                }
                String str7 = String.format("event: %s, sample not found, checking canSample level...", Arrays.copyOf(new Object[]{eventName2}, 1));
                Intrinsics.checkNotNullExpressionValue(str7, "format(...)");
                MonitorLog.i("DataReporter", str7);
                BidInfo bidInfo = HybridMultiMonitor.getInstance().getHybridSettingManager().getBidInfo();
                Intrinsics.checkNotNullExpressionValue(bidInfo, "getInstance().hybridSettingManager.bidInfo");
                BidInfo.BidConfig bidConfig = bidInfo.get(customEvent.LJIIJJI);
                if (bidConfig == null) {
                    return false;
                }
                return ConvertUtil.isSampleForCustom(bidConfig, customEvent.getCustomInfo().getCanSample());
            }
        }
        return true;
    }

    public static void LJII(CustomEvent customEvent) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("monitorCustom: ");
            sb.append(customEvent.getCustomInfo());
            MonitorLog.i("DataReporter", StringBuilderCache.release(sb));
            if (C1563800qgh.LIZJ && customEvent.LJIIJ) {
                ReportDataUtils reportDataUtils = ReportDataUtils.INSTANCE;
                reportDataUtils.getClass();
                ReportDataUtils.LIZLLL(customEvent);
                LIZIZ(customEvent.getCustomInfo().getMonitor(), reportDataUtils.customEventToJsonObj(customEvent), "custom", "", customEvent);
                return;
            }
            ReportDataUtils reportDataUtils2 = ReportDataUtils.INSTANCE;
            reportDataUtils2.getClass();
            ReportDataUtils.LIZJ(customEvent);
            String strDetermineBid = reportDataUtils2.determineBid(customEvent);
            JSONObject jSONObjectCustomEventToJsonObj = reportDataUtils2.customEventToJsonObj(customEvent);
            customEvent.getCustomInfo().setBid(strDetermineBid);
            customEvent.LJI(strDetermineBid);
            BidInfo.BidConfig bidConfigDetermineBidConfig = reportDataUtils2.determineBidConfig(strDetermineBid);
            Method method = C2337961GWx.LIZ;
            String str = bidConfigDetermineBidConfig.bid;
            Intrinsics.checkNotNullExpressionValue(str, "bidConfig.bid");
            C2337961GWx.LIZ(str);
            if (!LIZJ(customEvent, bidConfigDetermineBidConfig)) {
                customEvent.LIZJ();
                return;
            }
            String str2 = bidConfigDetermineBidConfig.bid;
            Intrinsics.checkNotNullExpressionValue(str2, "bidConfig.bid");
            C2337961GWx.LIZLLL("custom", str2);
            String str3 = String.format("do report bid: %s, event: %s", Arrays.copyOf(new Object[]{customEvent.getCustomInfo().getBid(), customEvent.getCustomInfo().getEventName()}, 2));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            MonitorLog.i("DataReporter", str3);
            ConcurrentHashMap<String, AtomicLong> concurrentHashMap = LIZJ;
            AtomicLong atomicLong = concurrentHashMap.get(strDetermineBid);
            if (atomicLong == null) {
                atomicLong = new AtomicLong();
                concurrentHashMap.put(strDetermineBid, atomicLong);
            }
            JSONObject jSONObject = new JSONObject();
            JsonUtils.safePut(jSONObject, UserBox.TYPE, UUID.randomUUID().toString());
            JsonUtils.safePut(jSONObject, "inc_id", atomicLong.incrementAndGet());
            JsonUtils.safePut(jSONObject, "trace_id", customEvent.getEventId());
            JsonUtils.safePut(jSONObjectCustomEventToJsonObj, "debugLog", jSONObject);
            LIZIZ(customEvent.getCustomInfo().getMonitor(), jSONObjectCustomEventToJsonObj, "custom", "", customEvent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.dat12", "rcuseinn", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("monitorCustom error: ");
            sb2.append(th.getMessage());
            MonitorLog.e("DataReporter", StringBuilderCache.release(sb2));
        }
    }

    public static void LJI(CustomEvent customEvent, Boolean bool) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(customEvent, "customEvent");
        if (C1563800qgh.LIZJ && !customEvent.LJIIIZ) {
            if (customEvent.getCustomInfo().getEventName() == null) {
                return;
            }
            C14UH c14uh = C14UH.LIZLLL;
            ALambdaS935S0100000_51 aLambdaS935S0100000_51 = new ALambdaS935S0100000_51(customEvent, 130);
            c14uh.getClass();
            C14UH.LIZJ(customEvent, aLambdaS935S0100000_51);
            return;
        }
        TypedDataDispatcher typedDataDispatcher = LIZ;
        TypedDataDispatcher.DataType dataType = TypedDataDispatcher.DataType.REPORT_DATA;
        Pair pair = new Pair(customEvent, null);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        typedDataDispatcher.LIZ(dataType, pair, zBooleanValue);
    }

    public static boolean LIZJ(Object obj, BidInfo.BidConfig bidConfig) {
        if (obj instanceof CommonEvent) {
            HybridEvent hybridEvent = (HybridEvent) obj;
            String str = hybridEvent.getNativeBase().containerType;
            if (Intrinsics.areEqual(str, "web")) {
                return ConvertUtil.isReportForWebSample(hybridEvent.getEventType(), bidConfig);
            }
            if (Intrinsics.areEqual(str, "lynx")) {
                return ConvertUtil.isSampleForLynx(hybridEvent.getEventType(), bidConfig);
            }
            return ConvertUtil.isSampleForContainer(hybridEvent.getEventType(), bidConfig);
        }
        if (obj instanceof CustomEvent) {
            return LIZ((CustomEvent) obj);
        }
        return false;
    }

    public static void LJFF(CommonEvent commonEvent, IHybridMonitor iHybridMonitor) {
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportCommonEventInner: ");
            sb.append(commonEvent.getNativeBase().containerType);
            sb.append(", ");
            sb.append(commonEvent.getEventType());
            MonitorLog.i("DataReporter", StringBuilderCache.release(sb));
            String str = "";
            if (C1563800qgh.LIZJ && commonEvent.LJIIJ) {
                ReportDataUtils reportDataUtils = ReportDataUtils.INSTANCE;
                reportDataUtils.getClass();
                ReportDataUtils.LIZLLL(commonEvent);
                JSONObject jSONObjectCommonEventToJsonObj = reportDataUtils.commonEventToJsonObj(commonEvent);
                String str2 = commonEvent.getNativeBase().containerType;
                if (str2 != null) {
                    str = str2;
                }
                LIZIZ(iHybridMonitor, jSONObjectCommonEventToJsonObj, commonEvent.getEventType(), str, commonEvent);
                return;
            }
            ReportDataUtils reportDataUtils2 = ReportDataUtils.INSTANCE;
            reportDataUtils2.getClass();
            ReportDataUtils.LIZJ(commonEvent);
            String strDetermineBid = reportDataUtils2.determineBid(commonEvent);
            BidInfo.BidConfig bidConfigDetermineBidConfig = reportDataUtils2.determineBidConfig(strDetermineBid);
            if (Intrinsics.areEqual(commonEvent.getEventType(), "jsbPv")) {
                Method method = C2337961GWx.LIZ;
                String str3 = bidConfigDetermineBidConfig.bid;
                Intrinsics.checkNotNullExpressionValue(str3, "bidConfig.bid");
                C2337961GWx.LIZIZ(commonEvent, str3);
                return;
            }
            boolean zLIZJ = LIZJ(commonEvent, bidConfigDetermineBidConfig);
            Method method2 = C2337961GWx.LIZ;
            String str4 = bidConfigDetermineBidConfig.bid;
            Intrinsics.checkNotNullExpressionValue(str4, "bidConfig.bid");
            C2337961GWx.LIZ(str4);
            C2337961GWx.LIZJ(commonEvent, strDetermineBid, zLIZJ);
            if (!zLIZJ) {
                commonEvent.LIZJ();
                return;
            }
            String eventType = commonEvent.getEventType();
            String str5 = bidConfigDetermineBidConfig.bid;
            Intrinsics.checkNotNullExpressionValue(str5, "bidConfig.bid");
            C2337961GWx.LIZLLL(eventType, str5);
            JSONObject jSONObjectCommonEventToJsonObj2 = reportDataUtils2.commonEventToJsonObj(commonEvent);
            ConcurrentHashMap<String, AtomicLong> concurrentHashMap = LIZJ;
            AtomicLong atomicLong = concurrentHashMap.get(strDetermineBid);
            if (atomicLong == null) {
                atomicLong = new AtomicLong();
                concurrentHashMap.put(strDetermineBid, atomicLong);
            }
            JSONObject jSONObject = new JSONObject();
            JsonUtils.safePut(jSONObject, UserBox.TYPE, UUID.randomUUID().toString());
            JsonUtils.safePut(jSONObject, "inc_id", atomicLong.incrementAndGet());
            JsonUtils.safePut(jSONObject, "trace_id", commonEvent.getEventId());
            JsonUtils.safePut(jSONObjectCommonEventToJsonObj2, "debugLog", jSONObject);
            String str6 = commonEvent.getNativeBase().containerType;
            if (str6 != null) {
                str = str6;
            }
            LIZIZ(iHybridMonitor, jSONObjectCommonEventToJsonObj2, commonEvent.getEventType(), str, commonEvent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.dat12", "rcomeinn", "java/lang/Throwable", ProfileManager.VERSION);
            commonEvent.onEventTerminated(HybridEvent.TerminateType.CATCH_EXCEPTION);
            ExceptionUtil.handleException(th);
        }
    }

    public static void LJ(CommonEvent commonEvent, IHybridMonitor iHybridMonitor, Boolean bool) {
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(commonEvent, "commonEvent");
        if (C1563800qgh.LIZJ && !commonEvent.LJIIIZ) {
            C14UH c14uh = C14UH.LIZLLL;
            ALambdaS935S0100000_51 aLambdaS935S0100000_51 = new ALambdaS935S0100000_51(commonEvent, 129);
            c14uh.getClass();
            C14UH.LIZJ(commonEvent, aLambdaS935S0100000_51);
            return;
        }
        TypedDataDispatcher typedDataDispatcher = LIZ;
        TypedDataDispatcher.DataType dataType = TypedDataDispatcher.DataType.REPORT_DATA;
        Pair pair = new Pair(commonEvent, iHybridMonitor);
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = true;
        }
        typedDataDispatcher.LIZ(dataType, pair, zBooleanValue);
    }

    public static String LJIIIIZZ(String eventType, String containerType, JSONObject result) {
        boolean z = C1GX6.LIZ;
        String str = "bd_hybrid_monitor_service_all_in_one";
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        Intrinsics.checkNotNullParameter(result, "result");
        if (Switches.logType.isEnabled()) {
            if (C1GX6.LIZIZ.contains(eventType)) {
                str = "bd_hybrid_monitor_p_zero";
            } else if (C1GX6.LIZJ.contains(eventType)) {
                str = "bd_hybrid_monitor_p_one";
            } else {
                str = "bd_hybrid_monitor_normal";
            }
            if (!C1GX6.LIZ) {
                ApmAgent.monitorCommonLog(str, result);
            }
        } else if (!C1GX6.LIZ) {
            ApmAgent.monitorEvent("bd_hybrid_monitor_service_all_in_one", null, null, result);
            return "bd_hybrid_monitor_service_all_in_one";
        }
        return str;
    }

    public static void LIZIZ(IHybridMonitor iHybridMonitor, JSONObject jsonObj, String eventType, String containerType, HybridEvent hybridEvent) throws JSONException {
        C2337971GWy c2337971GWy = LIZIZ;
        c2337971GWy.getClass();
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(containerType, "containerType");
        String strRelease = "custom";
        if (!TextUtils.equals("custom", eventType)) {
            String strSafeOptStr = JsonUtils.safeOptStr(JsonUtils.safeOptJsonObj(jsonObj, "nativeBase"), "navigation_id");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(containerType);
            sb.append('_');
            sb.append(eventType);
            sb.append('_');
            sb.append(strSafeOptStr);
            strRelease = StringBuilderCache.release(sb);
        }
        if (c2337971GWy.LIZ.containsKey(eventType) && TextUtils.equals(strRelease, null)) {
            C1GX5 c1gx5 = c2337971GWy.LIZ.get(eventType);
            if (c1gx5 != null) {
                if (c1gx5.LIZ(c2337971GWy.LIZIZ, jsonObj)) {
                    c2337971GWy.LIZJ++;
                    if (hybridEvent != null) {
                        hybridEvent.onEventTerminated(HybridEvent.TerminateType.EVENT_REPEATED);
                    }
                } else {
                    c2337971GWy.LIZ();
                    LIZLLL(iHybridMonitor, jsonObj, eventType, containerType, hybridEvent);
                }
            }
        } else {
            c2337971GWy.LIZ();
            LIZLLL(iHybridMonitor, jsonObj, eventType, containerType, hybridEvent);
        }
        c2337971GWy.LJFF = iHybridMonitor;
        c2337971GWy.LIZIZ = jsonObj;
        c2337971GWy.LIZLLL = eventType;
        c2337971GWy.LJ = containerType;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00a8 A[Catch: all -> 0x00b2, TryCatch #0 {all -> 0x00b2, blocks: (B:24:0x008c, B:26:0x0090, B:29:0x00ae, B:27:0x00a8), top: B:58:0x008c }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d0 A[Catch: all -> 0x0127, TryCatch #2 {all -> 0x0127, blocks: (B:35:0x00c0, B:37:0x00d0, B:39:0x00d8, B:41:0x00de, B:43:0x00e5, B:46:0x00eb, B:48:0x0103, B:49:0x010c, B:50:0x011f), top: B:62:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0103 A[Catch: all -> 0x0127, TryCatch #2 {all -> 0x0127, blocks: (B:35:0x00c0, B:37:0x00d0, B:39:0x00d8, B:41:0x00de, B:43:0x00e5, B:46:0x00eb, B:48:0x0103, B:49:0x010c, B:50:0x011f), top: B:62:0x00c0 }] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x008c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.bytedance.android.monitorV2.webview.IHybridMonitor r15, org.json.JSONObject r16, java.lang.String r17, java.lang.String r18, com.bytedance.android.monitorV2.event.HybridEvent r19) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.monitorV2.DataReporter.LIZLLL(com.bytedance.android.monitorV2.webview.IHybridMonitor, org.json.JSONObject, java.lang.String, java.lang.String, com.bytedance.android.monitorV2.event.HybridEvent):void");
    }
}
