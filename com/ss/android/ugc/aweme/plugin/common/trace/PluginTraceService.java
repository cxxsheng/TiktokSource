package com.ss.android.ugc.aweme.plugin.common.trace;

import O.O;
import X.AbstractC2318991FjC;
import X.AbstractC2319011FjE;
import X.C01RJ;
import X.C2319161FjT;
import X.InterfaceC2318981FjB;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.ies.ugc.aweme.plugin.trace.IPluginTraceService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.Lego;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.ALambdaS575S0200000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class PluginTraceService implements IPluginTraceService {
    public static volatile PluginTraceService LIZJ;
    public final AtomicInteger LIZ = new AtomicInteger(0);
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1332));

    public static PluginTraceService LIZIZ() {
        if (LIZJ == null) {
            synchronized (PluginTraceService.class) {
                if (LIZJ == null) {
                    LIZJ = new PluginTraceService();
                }
            }
        }
        return LIZJ;
    }

    public final class TraceRecorder<S extends AbstractC2319011FjE> implements InterfaceC2318981FjB<S> {
        public final AbstractC2318991FjC<S> LIZ;
        public final String LIZIZ;
        public final TraceRecorder<?> LIZJ;
        public final Boolean LIZLLL;
        public Long LJ;
        public Long LJFF;
        public boolean LJI;
        public final Lazy LJII;
        public final Lazy LJIIIIZZ;
        public final Lazy LJIIIZ;
        public final /* synthetic */ PluginTraceService LJIIJ;

        @Override // X.InterfaceC2318981FjB
        public final void LIZ(JSONObject params) {
            Intrinsics.checkNotNullParameter(params, "params");
            if (this.LJI && Lego.INSTANCE.isBootFinish()) {
                Lazy lazy = PluginAppKillMonitor.LIZ;
                String key = String.valueOf(this.LIZ.hashCode());
                Intrinsics.checkNotNullParameter(key, "key");
                C01RJ.LIZ();
            }
        }

        @Override // X.InterfaceC2318981FjB
        public final TraceRecorder LIZJ(C2319161FjT newTrace, Boolean bool) {
            Intrinsics.checkNotNullParameter(newTrace, "newTrace");
            return new TraceRecorder(this.LJIIJ, newTrace, this.LIZIZ, this, bool);
        }

        public final void LJ(String str, JSONObject jSONObject) throws JSONException {
            String strLIZ;
            AbstractC2318991FjC<S> abstractC2318991FjC;
            try {
                jSONObject.put("source", this.LIZIZ);
                TraceRecorder<?> traceRecorder = this.LIZJ;
                Object value = null;
                if (traceRecorder != null && (abstractC2318991FjC = traceRecorder.LIZ) != null) {
                    strLIZ = abstractC2318991FjC.LIZ();
                } else {
                    strLIZ = null;
                }
                jSONObject.put("pre_chain_type", strLIZ);
                Object value2 = this.LJIIIIZZ.getValue();
                Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
                jSONObject.put("trace_id", value2);
                TraceRecorder<?> traceRecorder2 = this.LIZJ;
                if (traceRecorder2 != null) {
                    value = traceRecorder2.LJIIIIZZ.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                }
                jSONObject.put("pre_trace_id", value);
                TrackerAttributionWrapper.mobClickHelperOnEventV3(str, jSONObject, "com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService", "com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService$TraceRecorder", "reportTrace", "(Lorg/json/JSONObject;Ljava/lang/String;)V", "0");
                String strC = O.C("PLUGIN_FULL_TRACE: ", str);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                PluginLogger.LIZJ(strC, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.com.tra2.PluginTraceService$TraceRecorder", "rtra1", "org/json/JSONException", ProfileManager.VERSION);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x0081 A[Catch: JSONException -> 0x00b8, TRY_ENTER, TryCatch #0 {JSONException -> 0x00b8, blocks: (B:18:0x0046, B:20:0x0050, B:33:0x009a, B:34:0x00b5, B:29:0x0081, B:32:0x0087, B:21:0x0069, B:23:0x006f), top: B:40:0x0046 }] */
        @Override // X.InterfaceC2318981FjB
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void LIZIZ(S r19, boolean r20) {
            /*
                r18 = this;
                java.lang.String r0 = "state"
                r6 = r19
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                long r2 = java.lang.System.currentTimeMillis()
                r5 = r18
                java.lang.Long r0 = r5.LJ
                if (r0 != 0) goto L15
                java.lang.Long r0 = java.lang.Long.valueOf(r2)
            L15:
                r5.LJ = r0
                if (r0 == 0) goto L3b
                long r0 = r0.longValue()
                long r9 = r2 - r0
            L1f:
                java.lang.Long r0 = r5.LJFF
                if (r0 == 0) goto L38
                long r0 = r0.longValue()
                long r7 = r2 - r0
            L29:
                java.lang.Long r0 = java.lang.Long.valueOf(r2)
                r5.LJFF = r0
                com.ss.android.ugc.aweme.lego.Lego r0 = com.ss.android.ugc.aweme.lego.Lego.INSTANCE
                boolean r0 = r0.isBootFinish()
                if (r0 != 0) goto L3e
                return
            L38:
                r7 = 0
                goto L29
            L3b:
                r9 = 0
                goto L1f
            L3e:
                int r0 = X.C01RJ.LIZ()
                r0 = r0 & 1
                if (r0 != 0) goto Lc8
                java.lang.Boolean r1 = r5.LIZLLL     // Catch: org.json.JSONException -> Lb8
                java.lang.Boolean r0 = java.lang.Boolean.TRUE     // Catch: org.json.JSONException -> Lb8
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: org.json.JSONException -> Lb8
                if (r0 == 0) goto L69
                kotlin.Lazy r0 = r5.LJIIIZ     // Catch: org.json.JSONException -> Lb8
                java.lang.Object r12 = r0.getValue()     // Catch: org.json.JSONException -> Lb8
                kotlinx.coroutines.CoroutineScope r12 = (kotlinx.coroutines.CoroutineScope) r12     // Catch: org.json.JSONException -> Lb8
                r11 = 0
                com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService$TraceRecorder$buildAndReportTrace$1 r4 = new com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService$TraceRecorder$buildAndReportTrace$1     // Catch: org.json.JSONException -> Lb8
                r4.<init>(r5, r6, r7, r9, r11)     // Catch: org.json.JSONException -> Lb8
                r16 = 3
                r13 = r11
                r14 = r11
                r15 = r4
                r17 = r11
                kotlinx.coroutines.BuildersKt.launch$default(r12, r13, r14, r15, r16, r17)     // Catch: org.json.JSONException -> Lb8
                goto L77
            L69:
                org.json.JSONObject r1 = r5.LIZLLL(r6, r7, r9)     // Catch: org.json.JSONException -> Lb8
                if (r1 == 0) goto L77
                X.1FjC<S extends X.1FjE> r0 = r5.LIZ     // Catch: org.json.JSONException -> Lb8
                java.lang.String r0 = r0.LIZIZ     // Catch: org.json.JSONException -> Lb8
                r5.LJ(r0, r1)     // Catch: org.json.JSONException -> Lb8
                goto L78
            L77:
                r1 = 0
            L78:
                java.lang.String r3 = "key"
                r4 = r20
                if (r4 == 0) goto L81
                if (r1 == 0) goto L81
                goto L9a
            L81:
                boolean r0 = r5.LJI     // Catch: org.json.JSONException -> Lb8
                if (r0 == 0) goto Lb5
                if (r4 != 0) goto Lb5
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.plugin.common.trace.PluginAppKillMonitor.LIZ     // Catch: org.json.JSONException -> Lb8
                X.1FjC<S extends X.1FjE> r0 = r5.LIZ     // Catch: org.json.JSONException -> Lb8
                int r0 = r0.hashCode()     // Catch: org.json.JSONException -> Lb8
                java.lang.String r0 = java.lang.String.valueOf(r0)     // Catch: org.json.JSONException -> Lb8
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r0, r3)     // Catch: org.json.JSONException -> Lb8
                X.C01RJ.LIZ()     // Catch: org.json.JSONException -> Lb8
                goto Lb5
            L9a:
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.plugin.common.trace.PluginAppKillMonitor.LIZ     // Catch: org.json.JSONException -> Lb8
                X.1FjC<S extends X.1FjE> r0 = r5.LIZ     // Catch: org.json.JSONException -> Lb8
                int r0 = r0.hashCode()     // Catch: org.json.JSONException -> Lb8
                java.lang.String r2 = java.lang.String.valueOf(r0)     // Catch: org.json.JSONException -> Lb8
                X.1FjC<S extends X.1FjE> r0 = r5.LIZ     // Catch: org.json.JSONException -> Lb8
                java.lang.String r1 = r0.LIZIZ     // Catch: org.json.JSONException -> Lb8
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r3)     // Catch: org.json.JSONException -> Lb8
                java.lang.String r0 = "eventKey"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)     // Catch: org.json.JSONException -> Lb8
                X.C01RJ.LIZ()     // Catch: org.json.JSONException -> Lb8
            Lb5:
                r5.LJI = r4     // Catch: org.json.JSONException -> Lb8
                return
            Lb8:
                r4 = move-exception
                java.lang.String r3 = "c.s.a.u.aw.plu.com.tra2.PluginTraceService$TraceRecorder"
                java.lang.String r2 = "recordStateChange"
                java.lang.String r1 = "org/json/JSONException"
                java.lang.String r0 = "1"
                com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
                com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)
                return
            Lc8:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService.TraceRecorder.LIZIZ(X.1FjE, boolean):void");
        }

        public final JSONObject LIZLLL(S s, long j, long j2) throws JSONException {
            Iterator<String> itKeys;
            Object obj;
            try {
                JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject((Gson) this.LJIIJ.LIZIZ.getValue(), s);
                JSONObject jSONObject = (JSONObject) this.LJII.getValue();
                if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (next != null) {
                            JSONObject jSONObject2 = (JSONObject) this.LJII.getValue();
                            if (jSONObject2 != null) {
                                obj = jSONObject2.get(next);
                            } else {
                                obj = null;
                            }
                            jSONObjectAnyToJSONObject.put(next, obj);
                        }
                    }
                }
                jSONObjectAnyToJSONObject.put("cost", j);
                jSONObjectAnyToJSONObject.put("total_cost", j2);
                return jSONObjectAnyToJSONObject;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.com.tra2.PluginTraceService$TraceRecorder", "buildReportJson", "org/json/JSONException", ProfileManager.VERSION);
                return null;
            }
        }

        public TraceRecorder(PluginTraceService pluginTraceService, AbstractC2318991FjC<S> chain, String str, TraceRecorder<?> traceRecorder, Boolean bool) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            this.LJIIJ = pluginTraceService;
            this.LIZ = chain;
            this.LIZIZ = str;
            this.LIZJ = traceRecorder;
            this.LIZLLL = bool;
            this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS575S0200000_50(pluginTraceService, (PluginTraceService) this, 44));
            this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS575S0200000_50((TraceRecorder) this, pluginTraceService, (PluginTraceService) 45));
            this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS304S0000000_8.get$arr$(307));
        }
    }

    @Override // com.bytedance.ies.ugc.aweme.plugin.trace.IPluginTraceService
    public final TraceRecorder LIZ(AbstractC2318991FjC traceChain, String str, Boolean bool) {
        Intrinsics.checkNotNullParameter(traceChain, "traceChain");
        return new TraceRecorder(this, traceChain, str, null, bool);
    }
}
