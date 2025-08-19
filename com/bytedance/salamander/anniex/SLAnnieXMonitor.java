package com.bytedance.salamander.anniex;

import X.C0IVM;
import X.C1518840pWB;
import X.C1518850pWC;
import X.C1527810pke;
import X.C1F6A;
import X.C1F6G;
import X.C1GLY;
import X.C2305631F6o;
import X.C2305641F6p;
import X.C2305651F6q;
import X.C2305661F6r;
import X.C2377351Hv8;
import X.C2377401HvD;
import X.C2377411HvE;
import X.C2377421HvF;
import X.C2377451HvI;
import X.C2377481HvL;
import X.C2377511HvO;
import X.C2377541HvR;
import X.C2377571HvU;
import X.C2377581HvV;
import X.C2377591HvW;
import X.C2377601HvX;
import X.C2377611HvY;
import X.C2377621HvZ;
import X.C2377641Hvb;
import X.C2377661Hvd;
import X.C492201p7;
import X.C950360ajH;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.rts.foundation.RTSStringKt;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS132S1200000_52;
import kotlin.jvm.internal.ALambdaS174S1100000_50;
import kotlin.jvm.internal.ALambdaS176S1100000_52;
import kotlin.jvm.internal.ALambdaS272S0300000_50;
import kotlin.jvm.internal.ALambdaS274S0300000_52;
import kotlin.jvm.internal.ALambdaS524S0200000_52;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class SLAnnieXMonitor {
    public final C2377541HvR LIZ;
    public C2377421HvF LIZIZ;
    public final C2377661Hvd LIZJ;
    public ContainerType LIZLLL;
    public boolean LJ;
    public boolean LJFF;
    public boolean LJI;
    public final C2377591HvW LJII;
    public final C2377641Hvb LJIIIIZZ;

    public final void LJIILIIL() {
        if (this.LJIIIIZZ.LIZIZ) {
            return;
        }
        C2377621HvZ c2377621HvZ = new C2377621HvZ();
        C1GLY c1gly = this.LJIIIIZZ.LIZ;
        Intrinsics.checkNotNullParameter(c1gly, "<set-?>");
        c2377621HvZ.LIZJ = c1gly;
        this.LJIIIIZZ.LIZIZ = true;
        LIZ(c2377621HvZ, new ALambdaS883S0100000_52(c2377621HvZ, 49));
    }

    public static void LJIIIIZZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALog.d("SLAnnieXMonitor", msg);
    }

    public final void LJFF(String jsSdkData) {
        Intrinsics.checkNotNullParameter(jsSdkData, "jsSdkData");
        C0IVM c0ivm = C0IVM.LIZIZ;
        C0IVM.LIZIZ.LIZ(new ALambdaS176S1100000_52(this, jsSdkData, 6));
    }

    public final void LJI(Map<String, Object> lynxData) {
        Intrinsics.checkNotNullParameter(lynxData, "lynxData");
        C0IVM c0ivm = C0IVM.LIZIZ;
        C0IVM.LIZIZ.LIZ(new ALambdaS524S0200000_52(this, (SLAnnieXMonitor) lynxData, (Map<String, Object>) 5));
    }

    public final void LJIILJJIL(C1518840pWB jsbErrorEventInfo) {
        Intrinsics.checkNotNullParameter(jsbErrorEventInfo, "jsbErrorEventInfo");
        C0IVM.LIZIZ.LIZ(new ALambdaS524S0200000_52(this, jsbErrorEventInfo, 6));
    }

    public final void LJIILL(C1518850pWC jsbPerfEventInfo) {
        Intrinsics.checkNotNullParameter(jsbPerfEventInfo, "jsbPerfEventInfo");
        C0IVM.LIZIZ.LIZ(new ALambdaS524S0200000_52(this, jsbPerfEventInfo, 7));
    }

    public final void LJIIZILJ(C1527810pke pvEventInfo) {
        Intrinsics.checkNotNullParameter(pvEventInfo, "pvEventInfo");
        C0IVM.LIZIZ.LIZ(new ALambdaS524S0200000_52(this, pvEventInfo, 8));
    }

    public final void LJIJI(String errorMsgJsonString) {
        Intrinsics.checkNotNullParameter(errorMsgJsonString, "errorMsgJsonString");
        C0IVM c0ivm = C0IVM.LIZIZ;
        C0IVM.LIZIZ.LIZ(new ALambdaS174S1100000_50(errorMsgJsonString, this, 13));
    }

    public SLAnnieXMonitor(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C2377541HvR c2377541HvR = new C2377541HvR();
        this.LIZ = c2377541HvR;
        this.LIZIZ = new C2377421HvF();
        this.LIZJ = new C2377661Hvd();
        this.LIZLLL = ContainerType.Lynx;
        this.LJI = true;
        this.LJII = new C2377591HvW();
        this.LJIIIIZZ = new C2377641Hvb();
        c2377541HvR.LJ = sessionId;
    }

    public final void LJIIJJI(C2377481HvL c2377481HvL) {
        JSONObject jSONObject;
        Long lLIZ;
        Long lLIZ2;
        JSONObject jSONObject2 = c2377481HvL.LIZIZ;
        if (jSONObject2 != null) {
            C1GLY c1gly = this.LJIIIIZZ.LIZ;
            Intrinsics.checkNotNull(jSONObject2);
            c1gly.LIZJ = jSONObject2;
        }
        JSONObject jSONObject3 = c2377481HvL.LIZJ;
        if (jSONObject3 != null) {
            C1GLY c1gly2 = this.LJIIIIZZ.LIZ;
            Intrinsics.checkNotNull(jSONObject3);
            c1gly2.LIZLLL = jSONObject3;
        }
        Map<String, Object> map = c2377481HvL.LIZ;
        if (map != null) {
            C1GLY c1gly3 = this.LJIIIIZZ.LIZ;
            try {
                jSONObject = new JSONObject(MapsKt__MapsKt.toMap(map));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.sal1.bdfoundation.JSONImpl", "cjsonob", "java/lang/Exception", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
            c1gly3.LIZIZ = jSONObject;
            if (map.containsKey("fcp") && map.containsKey("tti") && map.containsKey("actual_fmp")) {
                if (map.containsKey("actual_fmp")) {
                    LJIILIIL();
                    C2377641Hvb performanceData = this.LJIIIIZZ;
                    Intrinsics.checkNotNullParameter(performanceData, "performanceData");
                    Long l = (Long) ((LinkedHashMap) performanceData.LIZ.LIZ).get("open_time");
                    JSONObject jSONObject4 = performanceData.LIZ.LIZJ;
                    Long lValueOf = null;
                    if (jSONObject4 != null) {
                        Intrinsics.checkNotNull(jSONObject4);
                        lLIZ = C492201p7.LIZ("navigationStart", jSONObject4);
                    } else {
                        lLIZ = null;
                    }
                    JSONObject jSONObject5 = performanceData.LIZ.LIZIZ;
                    if (jSONObject5 != null) {
                        Intrinsics.checkNotNull(jSONObject5);
                        lLIZ2 = C492201p7.LIZ("actual_fmp", jSONObject5);
                    } else {
                        lLIZ2 = null;
                    }
                    if (l != null && lLIZ != null && lLIZ2 != null) {
                        lValueOf = Long.valueOf((lLIZ2.longValue() + lLIZ.longValue()) - l.longValue());
                    }
                    LJIIIZ(SLEndToEndStage.DataUpdate, SLEndToEndStatus.Success, null, null, lValueOf);
                }
            } else {
                C1F6G c1f6g = C1F6A.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("collect performance but one of fcp, tti, actual_fmp is missing, session_id:");
                sb.append(this.LIZ.LJ);
                c1f6g.LIZIZ("SLAnnieXMonitor", StringBuilderCache.release(sb));
                return;
            }
        }
        Boolean bool = c2377481HvL.LIZLLL;
        if (bool != null && bool.booleanValue()) {
            LJIILIIL();
            LJIIIZ(SLEndToEndStage.DataUpdate, SLEndToEndStatus.Success, null, null, null);
        }
    }

    public final void LIZIZ(AccessLayerStringField field, String value) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        ALambdaS132S1200000_52 aLambdaS132S1200000_52 = new ALambdaS132S1200000_52(this, field, value, 0);
        C0IVM c0ivm = C0IVM.LIZIZ;
        C0IVM.LIZIZ.LIZ(aLambdaS132S1200000_52);
    }

    public final void LIZJ(SLEndToEndStage stage, SLEndToEndStatus status) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(status, "status");
        C0IVM c0ivm = C0IVM.LIZIZ;
        C0IVM.LIZIZ.LIZ(new ALambdaS274S0300000_52(this, stage, status, 3));
    }

    public final void LJ(Map<String, Object> config, Function1<? super Map<String, Object>, Unit> function1) {
        Intrinsics.checkNotNullParameter(config, "config");
        C0IVM.LIZIZ.LIZ(new ALambdaS274S0300000_52(this, (SLAnnieXMonitor) config, (Map<String, Object>) function1, (Function1<? super Map<String, Object>, Unit>) 4));
    }

    public final void LJII(final SLContainerTiming key, final long j) {
        Intrinsics.checkNotNullParameter(key, "key");
        C0IVM c0ivm = C0IVM.LIZIZ;
        C0IVM.LIZIZ.LIZ(new Function1<Boolean, Object>() { // from class: com.bytedance.salamander.anniex.SLAnnieXMonitor$collectPerformanceKV$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool) {
                String str;
                bool.booleanValue();
                if (!C2377451HvI.LIZIZ()) {
                    SLAnnieXMonitor sLAnnieXMonitor = this.this$0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("collectPerformanceKV: performanceAndE2ESwitch is disabled. session_id:");
                    sb.append(this.this$0.LIZ.LJ);
                    String strRelease = StringBuilderCache.release(sb);
                    sLAnnieXMonitor.getClass();
                    SLAnnieXMonitor.LJIIIIZZ(strRelease);
                } else {
                    SLEventType sLEventType = SLEventType.PERFORMANCE;
                    if (!C2377451HvI.LIZ(sLEventType, this.this$0.LIZLLL)) {
                        SLAnnieXMonitor sLAnnieXMonitor2 = this.this$0;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("collectPerformanceKV: monitor is disabled. session_id:");
                        sb2.append(this.this$0.LIZ.LJ);
                        String strRelease2 = StringBuilderCache.release(sb2);
                        sLAnnieXMonitor2.getClass();
                        SLAnnieXMonitor.LJIIIIZZ(strRelease2);
                        return null;
                    }
                    SLAnnieXMonitor sLAnnieXMonitor3 = this.this$0;
                    SLContainerTiming containerTiming = key;
                    long j2 = j;
                    sLAnnieXMonitor3.getClass();
                    if (!C2377451HvI.LIZ(sLEventType, sLAnnieXMonitor3.LIZLLL)) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("reportPerformanceEvent: monitor is disabled. session_id:");
                        sb3.append(sLAnnieXMonitor3.LIZ.LJ);
                        SLAnnieXMonitor.LJIIIIZZ(StringBuilderCache.release(sb3));
                        return null;
                    }
                    Intrinsics.checkNotNullParameter(containerTiming, "containerTiming");
                    switch (C2377511HvO.LJIIJJI[containerTiming.ordinal()]) {
                        case 1:
                            str = "open_time";
                            break;
                        case 2:
                            str = "container_init_start";
                            break;
                        case 3:
                            str = "container_init_end";
                            break;
                        case 4:
                            str = "prepare_template_start";
                            break;
                        case 5:
                            str = "prepare_template_end";
                            break;
                        case 6:
                            str = "prepare_engine_start";
                            break;
                        case 7:
                            str = "prepare_engine_end";
                            break;
                        case 8:
                            str = "prepare_global_props_start";
                            break;
                        case 9:
                            str = "prepare_global_props_end";
                            break;
                        case 10:
                            str = "engineview_load_start";
                            break;
                        case 11:
                            str = "engineview_load_end";
                            break;
                        case 12:
                            str = "render_ssr_start";
                            break;
                        case 13:
                            str = "render_ssr_end";
                            break;
                        case 14:
                            str = "request_hydrate_url_start";
                            break;
                        case 15:
                            str = "request_hydrate_url_end";
                            break;
                        case 16:
                            str = "request_ssr_url_start";
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            str = "request_ssr_url_end";
                            break;
                        case 18:
                            str = "ssr_hydrate_start";
                            break;
                        case 19:
                            str = "ssr_hydrate_end";
                            break;
                        default:
                            throw new NoWhenBranchMatchedException();
                    }
                    Map<String, Long> timing = sLAnnieXMonitor3.LJIIIIZZ.LIZ.LIZ;
                    Intrinsics.checkNotNullParameter(timing, "timing");
                    if (timing.containsKey(str) && (Intrinsics.areEqual(str, "container_init_start") || Intrinsics.areEqual(str, "container_init_end") || Intrinsics.areEqual(str, "prepare_engine_start") || Intrinsics.areEqual(str, "prepare_engine_end"))) {
                        return null;
                    }
                    C950360ajH.LJ(sLAnnieXMonitor3.LJIIIIZZ.LIZ.LIZ, str, Long.valueOf(j2));
                    return null;
                }
                return null;
            }
        });
    }

    public final void LJIILLIIL(C2305641F6p errorParams, Function1<? super Map<String, Object>, Unit> function1) {
        Intrinsics.checkNotNullParameter(errorParams, "errorParams");
        C0IVM.LIZIZ.LIZ(new ALambdaS272S0300000_50(errorParams, (C2305641F6p) this, (SLAnnieXMonitor) function1, (Function1<? super Map<String, Object>, Unit>) 3));
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x029c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C2377561HvT r11, kotlin.jvm.functions.Function0<kotlin.Unit> r12) {
        /*
            Method dump skipped, instructions count: 934
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.salamander.anniex.SLAnnieXMonitor.LIZ(X.1HvT, kotlin.jvm.functions.Function0):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIIL(C2305631F6o c2305631F6o, Function1<? super Map<String, Object>, Unit> function1) {
        C2305661F6r c2305661F6r;
        C2305651F6q c2305651F6q;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("errorCode", -1);
        linkedHashMap.put("errorMessage", "failed");
        if (!C2377451HvI.LIZ(SLEventType.JS_EXCEPTION, this.LIZLLL)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportJSException: monitor is disabled. session_id: ");
            sb.append(this.LIZ.LJ);
            LJIIIIZZ(StringBuilderCache.release(sb));
            linkedHashMap.put("errorMessage", "monitor is disabled");
            if (function1 != null) {
                function1.invoke(linkedHashMap);
                return;
            }
            return;
        }
        String str = null;
        if (this.LIZLLL.getValue() == ContainerType.Lynx.getValue() && ((c2305651F6q = c2305631F6o.LIZ) == null || c2305651F6q.LIZIZ == null)) {
            linkedHashMap.put("errorCode", -3);
            linkedHashMap.put("errorMessage", "data can not be empty");
            if (function1 != null) {
                function1.invoke(linkedHashMap);
                return;
            }
            return;
        }
        if (this.LIZLLL.getValue() == ContainerType.Web.getValue() && ((c2305661F6r = c2305631F6o.LIZIZ) == null || c2305661F6r.LIZ == null)) {
            linkedHashMap.put("errorCode", -3);
            linkedHashMap.put("errorMessage", "rawMessage can not be empty");
            if (function1 != null) {
                function1.invoke(linkedHashMap);
                return;
            }
            return;
        }
        C2305661F6r c2305661F6r2 = c2305631F6o.LIZIZ;
        if (c2305661F6r2 != null) {
            str = c2305661F6r2.LIZ;
        }
        if (str != null) {
            Intrinsics.checkNotNull(c2305661F6r2);
            String str2 = c2305661F6r2.LIZ;
            Intrinsics.checkNotNull(str2);
            C2377351Hv8 c2377351Hv8LIZ = C2377411HvE.LIZ.LIZ(str2, "js_exception_js_info_exception");
            if (c2377351Hv8LIZ.LIZJ()) {
                linkedHashMap.put("errorCode", Long.valueOf(c2377351Hv8LIZ.LIZ()));
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("JSON.string(rawMessage) length must <= ");
                sb2.append(c2377351Hv8LIZ.LIZJ);
                linkedHashMap.put("errorMessage", StringBuilderCache.release(sb2));
                if (function1 != null) {
                    function1.invoke(linkedHashMap);
                    return;
                }
                if (c2377351Hv8LIZ.LIZLLL != 0) {
                    C2305661F6r c2305661F6r3 = c2305631F6o.LIZIZ;
                    Intrinsics.checkNotNull(c2305661F6r3);
                    VALUE value = c2377351Hv8LIZ.LIZLLL;
                    Intrinsics.checkNotNull(value);
                    String str3 = (String) value;
                    c2305661F6r3.getClass();
                    Intrinsics.checkNotNullParameter(str3, "<set-?>");
                    c2305661F6r3.LIZ = str3;
                }
            }
        }
        C2305651F6q c2305651F6q2 = c2305631F6o.LIZ;
        if (c2305651F6q2 != null && c2305651F6q2.LIZIZ != null) {
            Intrinsics.checkNotNull(c2305651F6q2);
            String str4 = c2305651F6q2.LIZIZ;
            Intrinsics.checkNotNull(str4);
            C2377351Hv8 c2377351Hv8LIZ2 = C2377411HvE.LIZ.LIZ(str4, "js_exception_native_info_error_msg");
            if (c2377351Hv8LIZ2.LIZJ()) {
                linkedHashMap.put("errorCode", Long.valueOf(c2377351Hv8LIZ2.LIZ()));
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("JSON.stringify(data).length must <= ");
                sb3.append(c2377351Hv8LIZ2.LIZJ);
                linkedHashMap.put("errorMessage", StringBuilderCache.release(sb3));
                if (function1 != null) {
                    function1.invoke(linkedHashMap);
                    return;
                } else if (c2377351Hv8LIZ2.LIZLLL != 0) {
                    C2305651F6q c2305651F6q3 = c2305631F6o.LIZ;
                    Intrinsics.checkNotNull(c2305651F6q3);
                    VALUE value2 = c2377351Hv8LIZ2.LIZLLL;
                    Intrinsics.checkNotNull(value2);
                    c2305651F6q3.LIZIZ = (String) value2;
                }
            }
        }
        String str5 = c2305631F6o.LIZLLL;
        if (str5 != null) {
            C2377401HvD c2377401HvD = C2377411HvE.LIZ;
            Intrinsics.checkNotNull(str5);
            C2377351Hv8 c2377351Hv8LIZ3 = c2377401HvD.LIZ(str5, "js_exception_root_cause");
            if (c2377351Hv8LIZ3.LIZJ()) {
                linkedHashMap.put("errorCode", Long.valueOf(c2377351Hv8LIZ3.LIZ()));
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("root_cause.length must < ");
                sb4.append(c2377351Hv8LIZ3.LIZJ);
                linkedHashMap.put("errorMessage", StringBuilderCache.release(sb4));
                if (function1 != null) {
                    function1.invoke(linkedHashMap);
                    return;
                }
                VALUE value3 = c2377351Hv8LIZ3.LIZLLL;
                if (value3 != 0) {
                    Intrinsics.checkNotNull(value3);
                    c2305631F6o.LIZLLL = (String) value3;
                }
            }
        }
        Map<String, String> map = c2305631F6o.LJ;
        if (map != null) {
            Intrinsics.checkNotNull(map);
            Intrinsics.checkNotNull(map);
            ArrayList arrayListLIZLLL = C950360ajH.LIZLLL(map);
            Intrinsics.checkNotNullParameter(arrayListLIZLLL, "<this>");
            if (arrayListLIZLLL.size() > 20) {
                linkedHashMap.put("errorCode", -3);
                linkedHashMap.put("errorMessage", "size of property in context must <= 20");
                if (function1 != null) {
                    function1.invoke(linkedHashMap);
                    return;
                }
            }
            ArrayList arrayListLIZLLL2 = C950360ajH.LIZLLL(map);
            int i = 0;
            while (true) {
                Intrinsics.checkNotNullParameter(arrayListLIZLLL2, "<this>");
                if (i >= arrayListLIZLLL2.size()) {
                    break;
                }
                Object obj = arrayListLIZLLL2.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "keys[i]");
                String str6 = map.get(obj);
                C2377401HvD c2377401HvD2 = C2377411HvE.LIZ;
                C2377351Hv8 c2377351Hv8LIZ4 = c2377401HvD2.LIZ(obj, "js_base_context_key");
                if (c2377351Hv8LIZ4.LIZJ()) {
                    linkedHashMap.put("errorCode", Long.valueOf(c2377351Hv8LIZ4.LIZ()));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("property with the longest key in the context must <= ");
                    sb5.append(c2377351Hv8LIZ4.LIZJ);
                    linkedHashMap.put("errorMessage", StringBuilderCache.release(sb5));
                    if (function1 != null) {
                        function1.invoke(linkedHashMap);
                        return;
                    }
                }
                Intrinsics.checkNotNull(str6);
                C2377351Hv8 c2377351Hv8LIZ5 = c2377401HvD2.LIZ(str6, "js_base_context_value");
                if (c2377351Hv8LIZ5.LIZJ()) {
                    linkedHashMap.put("errorCode", Long.valueOf(c2377351Hv8LIZ5.LIZ()));
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("property with the longest value in the context must <= ");
                    sb6.append(c2377351Hv8LIZ5.LIZJ);
                    linkedHashMap.put("errorMessage", StringBuilderCache.release(sb6));
                    if (function1 != null) {
                        function1.invoke(linkedHashMap);
                        return;
                    }
                }
                i++;
            }
        }
        C2377601HvX c2377601HvX = new C2377601HvX();
        c2377601HvX.LIZJ = c2305631F6o;
        LIZ(c2377601HvX, new ALambdaS883S0100000_52(c2377601HvX, 47));
        linkedHashMap.put("errorCode", 1);
        linkedHashMap.put("errorMessage", "Success");
        if (function1 != null) {
            function1.invoke(linkedHashMap);
        }
    }

    public final void LJIJ(final C1527810pke pvEventInfo, final String str, final String str2) {
        Intrinsics.checkNotNullParameter(pvEventInfo, "pvEventInfo");
        C0IVM.LIZIZ.LIZ(new Function1<Boolean, Object>() { // from class: com.bytedance.salamander.anniex.SLAnnieXMonitor$reportReusePV$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool) {
                String string;
                bool.booleanValue();
                SLAnnieXMonitor sLAnnieXMonitor = this.this$0;
                C1527810pke c1527810pke = pvEventInfo;
                String str3 = str;
                String str4 = str2;
                sLAnnieXMonitor.getClass();
                if (!C2377451HvI.LIZ(SLEventType.PV, sLAnnieXMonitor.LIZLLL)) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("reportReusePV: monitor is disabled. session_id: ");
                    sb.append(sLAnnieXMonitor.LIZ.LJ);
                    SLAnnieXMonitor.LJIIIIZZ(StringBuilderCache.release(sb));
                    return null;
                }
                if (str3 != null && RTSStringKt.startsWith(null, str3, "about:blank")) {
                    return null;
                }
                if (sLAnnieXMonitor.LJ && sLAnnieXMonitor.LJI) {
                    sLAnnieXMonitor.LJI = false;
                    return null;
                }
                sLAnnieXMonitor.LJ = true;
                sLAnnieXMonitor.LJI = false;
                sLAnnieXMonitor.LIZIZ = new C2377421HvF();
                C2377541HvR c2377541HvR = sLAnnieXMonitor.LIZ;
                UUID uuidRandomUUID = UUID.randomUUID();
                if (uuidRandomUUID == null || (string = uuidRandomUUID.toString()) == null) {
                    string = "";
                }
                c2377541HvR.getClass();
                c2377541HvR.LJ = string;
                C2377541HvR c2377541HvR2 = sLAnnieXMonitor.LIZ;
                c2377541HvR2.LJII = true;
                sLAnnieXMonitor.LJIIIIZZ.LIZIZ = false;
                sLAnnieXMonitor.LJII.LIZJ = false;
                if (str3 != null) {
                    c2377541HvR2.LJIILIIL = str3;
                }
                if (str4 != null) {
                    c2377541HvR2.LIZIZ = str4;
                }
                C2377611HvY c2377611HvY = new C2377611HvY();
                Intrinsics.checkNotNullParameter(c1527810pke, "<set-?>");
                c2377611HvY.LIZJ = c1527810pke;
                sLAnnieXMonitor.LIZ(c2377611HvY, new ALambdaS883S0100000_52(c2377611HvY, 50));
                return null;
            }
        });
    }

    public final void LIZLLL(final SLEndToEndStage stage, final SLEndToEndStatus status, final SLEndToEndErrorCode errorCode, final String errorMsg) {
        Intrinsics.checkNotNullParameter(stage, "stage");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        C0IVM c0ivm = C0IVM.LIZIZ;
        C0IVM.LIZIZ.LIZ(new Function1<Boolean, Object>() { // from class: com.bytedance.salamander.anniex.SLAnnieXMonitor$collectEndToEndInfoWithErrorFields$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Boolean bool) {
                bool.booleanValue();
                if (!C2377451HvI.LIZIZ()) {
                    SLAnnieXMonitor sLAnnieXMonitor = this.this$0;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("collectEndToEndInfoWithErrorFields: performanceAndE2ESwitch is disabled. session_id:");
                    sb.append(this.this$0.LIZ.LJ);
                    String strRelease = StringBuilderCache.release(sb);
                    sLAnnieXMonitor.getClass();
                    SLAnnieXMonitor.LJIIIIZZ(strRelease);
                    return null;
                }
                if (!C2377451HvI.LIZ(SLEventType.END_TO_END, this.this$0.LIZLLL)) {
                    SLAnnieXMonitor sLAnnieXMonitor2 = this.this$0;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("collectEndToEndInfoWithErrorFields: monitor is disabled. session_id:");
                    sb2.append(this.this$0.LIZ.LJ);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    sLAnnieXMonitor2.getClass();
                    SLAnnieXMonitor.LJIIIIZZ(strRelease2);
                    return null;
                }
                this.this$0.LJIIIZ(stage, status, errorCode, errorMsg, null);
                return null;
            }
        });
    }

    public final void LJIIIZ(SLEndToEndStage sLEndToEndStage, SLEndToEndStatus sLEndToEndStatus, SLEndToEndErrorCode sLEndToEndErrorCode, String str, Long l) {
        int i;
        String str2;
        String str3;
        C2377591HvW c2377591HvW = this.LJII;
        if (c2377591HvW.LIZJ) {
            return;
        }
        if (sLEndToEndStage != null) {
            C2377571HvU c2377571HvU = c2377591HvW.LIZ;
            switch (C2377511HvO.LJIIIIZZ[sLEndToEndStage.ordinal()]) {
                case 1:
                    str3 = "begin";
                    break;
                case 2:
                    str3 = "load_container_fail";
                    break;
                case 3:
                    str3 = "load_template_start";
                    break;
                case 4:
                    str3 = "load_template_fail";
                    break;
                case 5:
                    str3 = "load_template_end";
                    break;
                case 6:
                    str3 = "load_engine_fail";
                    break;
                case 7:
                    str3 = "load_fail";
                    break;
                case 8:
                    str3 = "load_success";
                    break;
                case 9:
                    str3 = "data_update";
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            c2377571HvU.getClass();
            c2377571HvU.LIZ = str3;
        }
        if (sLEndToEndStatus != null) {
            C2377571HvU c2377571HvU2 = this.LJII.LIZ;
            int i2 = C2377511HvO.LJIIIZ[sLEndToEndStatus.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 == 3) {
                        str2 = "fail";
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    str2 = "success";
                }
            } else {
                str2 = "cancel";
            }
            c2377571HvU2.getClass();
            c2377571HvU2.LIZIZ = str2;
        }
        if (l != null) {
            this.LJII.LIZ.LIZJ = l.longValue();
        }
        if (sLEndToEndErrorCode != null) {
            C2377571HvU c2377571HvU3 = this.LJII.LIZ;
            int i3 = C2377511HvO.LJIIJ[sLEndToEndErrorCode.ordinal()];
            if (i3 != 1) {
                if (i3 != 2) {
                    if (i3 != 3) {
                        if (i3 == 4) {
                            i = 400;
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        i = 300;
                    }
                } else {
                    i = CameraPositionSearchWaitTime.DEFAULT;
                }
            } else {
                i = 100;
            }
            c2377571HvU3.LIZLLL = Integer.valueOf(i);
        }
        if (str != null) {
            this.LJII.LIZ.LJ = str;
        }
        if (sLEndToEndStatus != null) {
            if (sLEndToEndStatus.getValue() == SLEndToEndStatus.Success.getValue() || sLEndToEndStatus.getValue() == SLEndToEndStatus.Fail.getValue() || sLEndToEndStatus.getValue() == SLEndToEndStatus.Cancel.getValue()) {
                C2377591HvW c2377591HvW2 = this.LJII;
                if (!c2377591HvW2.LIZJ) {
                    C2377571HvU c2377571HvU4 = c2377591HvW2.LIZ;
                    if (c2377571HvU4.LIZJ <= 0) {
                        c2377571HvU4.LIZJ = System.currentTimeMillis() - this.LJII.LIZIZ;
                    }
                    C2377571HvU c2377571HvU5 = this.LJII.LIZ;
                    String str4 = c2377571HvU5.LJ;
                    if (str4 != null) {
                        c2377571HvU5.LJ = (String) C2377411HvE.LIZ.LIZJ(str4, "end_to_end_error_msg");
                    }
                    C2377581HvV c2377581HvV = new C2377581HvV();
                    C2377571HvU c2377571HvU6 = this.LJII.LIZ;
                    Intrinsics.checkNotNullParameter(c2377571HvU6, "<set-?>");
                    c2377581HvV.LIZJ = c2377571HvU6;
                    this.LJII.LIZJ = true;
                    LIZ(c2377581HvV, new ALambdaS883S0100000_52(c2377581HvV, 45));
                }
            }
        }
    }
}
