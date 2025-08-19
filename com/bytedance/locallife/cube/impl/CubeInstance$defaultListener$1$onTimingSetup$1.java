package com.bytedance.locallife.cube.impl;

import X.C1007840cDz;
import X.C2333051GEa;
import X.C2333071GEc;
import X.C2333271GEw;
import X.C5850029t;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.locallife.cube.api.config.CubeContext;
import com.bytedance.locallife.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.locallife.cube.mob.PoiLynxKitMonitor;
import com.bytedance.locallife.cube.mob.PoiLynxKitReportInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.locallife.cube.impl.CubeInstance$defaultListener$1$onTimingSetup$1", f = "CubeInstance.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes47.dex */
public final class CubeInstance$defaultListener$1$onTimingSetup$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Map<String, Object> $timingInfo;
    public int label;
    public final /* synthetic */ CubeInstance this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CubeInstance$defaultListener$1$onTimingSetup$1(CubeInstance cubeInstance, Map<String, Object> map, Continuation<? super CubeInstance$defaultListener$1$onTimingSetup$1> continuation) {
        super(2, continuation);
        this.this$0 = cubeInstance;
        this.$timingInfo = map;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CubeInstance$defaultListener$1$onTimingSetup$1(this.this$0, this.$timingInfo, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object objCreateFailure;
        HashMap map;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2333071GEc c2333071GEc = this.this$0.LJFF;
            Map<String, Object> map2 = this.$timingInfo;
            c2333071GEc.getClass();
            String schema = null;
            if (map2 != null) {
                Object obj2 = map2.get("extra_timing");
                if (obj2 == null) {
                    obj2 = null;
                }
                if ((obj2 instanceof HashMap) && (map = (HashMap) obj2) != null) {
                    Object obj3 = map.get("container_init_start");
                    if (obj3 == null) {
                        obj3 = 0L;
                    }
                    if (((Number) obj3).longValue() == 0) {
                        Long l = C2333051GEa.LIZIZ.get(c2333071GEc.LIZ.LJIILL);
                        if (l == null) {
                            l = 0L;
                        }
                        map.put("container_init_start", l);
                    }
                    Object obj4 = map.get("container_init_end");
                    if (obj4 == null) {
                        obj4 = 0L;
                    }
                    if (((Number) obj4).longValue() == 0) {
                        Long l2 = C2333051GEa.LIZJ.get(c2333071GEc.LIZ.LJIILL);
                        if (l2 == null) {
                            l2 = 0L;
                        }
                        map.put("container_init_end", l2);
                    }
                    Object obj5 = map.get("open_time");
                    if (obj5 == null) {
                        obj5 = 0L;
                    }
                    if (((Number) obj5).longValue() == 0) {
                        Long l3 = C2333051GEa.LIZLLL.get(c2333071GEc.LIZ.LJIILL);
                        if (l3 == null) {
                            l3 = 0L;
                        }
                        map.put("open_time", l3);
                    }
                }
            }
            CubeContext cubeContext = c2333071GEc.LIZ;
            String str = cubeContext.LJIIJJI;
            CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = cubeContext.LIZJ();
            if (cubeInternalSchemaModelLIZJ != null) {
                schema = cubeInternalSchemaModelLIZJ.getSchema();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("instance_create_cost", C2333051GEa.LIZ.get(c2333071GEc.LIZ.LJIILL));
            jSONObject.put("native_module_cost", 0L);
            Long l4 = C2333051GEa.LIZLLL.get(c2333071GEc.LIZ.LJIILL);
            if (l4 == null) {
                l4 = 0L;
            }
            Intrinsics.checkNotNullExpressionValue(l4, "CubeInstanceCreateDurati…beContext.sessionId] ?: 0");
            jSONObject.put("get_to_load_cost", c2333071GEc.LIZJ - l4.longValue());
            jSONObject.put("init_to_start_render_cost", c2333071GEc.LJI - c2333071GEc.LIZJ);
            jSONObject.put("lynx_render_cost", c2333071GEc.LJII - c2333071GEc.LJI);
            jSONObject.put("resource_load_cost", c2333071GEc.LJFF);
            jSONObject.put("render_template_main_cost", c2333071GEc.LJIIJJI);
            jSONObject.put("read_template_cost", c2333071GEc.LJIIL);
            jSONObject.put("create_view_component_cost", c2333071GEc.LJIILIIL);
            jSONObject.put("prepare_init_data_cost", c2333071GEc.LIZLLL - c2333071GEc.LIZJ);
            jSONObject.put("load_to_prepare_template", c2333071GEc.LJIIIIZZ - c2333071GEc.LIZJ);
            if (map2 != null) {
                try {
                    JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(C1007840cDz.LIZIZ(), map2);
                    JSONObject extraTiming = JSONObjectProtectorUtils.getJSONObject(jSONObjectAnyToJSONObject, "extra_timing");
                    JSONObject setupTiming = JSONObjectProtectorUtils.getJSONObject(jSONObjectAnyToJSONObject, "setup_timing");
                    long j = JSONObjectProtectorUtils.getLong(extraTiming, "open_time");
                    long j2 = JSONObjectProtectorUtils.getLong(setupTiming, "draw_end");
                    if (j2 > 0 && j > 0) {
                        jSONObject.put("total_fmp", j2 - j);
                    }
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    Intrinsics.checkNotNullExpressionValue(extraTiming, "extraTiming");
                    linkedHashMap.putAll(C5850029t.LIZ(extraTiming));
                    Intrinsics.checkNotNullExpressionValue(setupTiming, "setupTiming");
                    linkedHashMap.putAll(C5850029t.LIZ(setupTiming));
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObjectAnyToJSONObject, "metrics");
                    Intrinsics.checkNotNullExpressionValue(jSONObject2, "timingJson.getJSONObject(\"metrics\")");
                    linkedHashMap.putAll(C5850029t.LIZ(jSONObject2));
                    for (Map.Entry entry : linkedHashMap.entrySet()) {
                        if (((Map) entry.getValue()).containsKey("start") && ((Map) entry.getValue()).containsKey("end")) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append((String) entry.getKey());
                            sb.append("_cost");
                            String strRelease = StringBuilderCache.release(sb);
                            Object obj6 = ((Map) entry.getValue()).get("end");
                            if (obj6 == null) {
                                obj6 = 0L;
                            }
                            long jLongValue = ((Number) obj6).longValue();
                            Object obj7 = ((Map) entry.getValue()).get("start");
                            if (obj7 == null) {
                                obj7 = 0L;
                            }
                            jSONObject.put(strRelease, jLongValue - ((Number) obj7).longValue());
                        } else {
                            for (Map.Entry entry2 : ((Map) entry.getValue()).entrySet()) {
                                if (!Intrinsics.areEqual(entry2.getKey(), "start") && !Intrinsics.areEqual(entry2.getKey(), "end")) {
                                    jSONObject.put((String) entry2.getKey(), ((Number) entry2.getValue()).longValue());
                                } else {
                                    StringBuilder sb2 = StringBuilderCache.get();
                                    sb2.append((String) entry.getKey());
                                    sb2.append('_');
                                    sb2.append((String) entry2.getKey());
                                    jSONObject.put(StringBuilderCache.release(sb2), ((Number) entry2.getValue()).longValue());
                                }
                            }
                        }
                    }
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.lo.cu.im.cub4", "cal3timi", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C2333271GEw.LIZJ("calTimingInfo error", thM1869exceptionOrNullimpl);
                }
            }
            JSONObject jSONObjectLIZ = c2333071GEc.LIZ();
            jSONObjectLIZ.put("timing_version", "V1");
            PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, schema, jSONObject, jSONObjectLIZ, str);
            poiLynxKitReportInfo.setEventName("cube_instance_timeline");
            PoiLynxKitMonitor.LIZIZ(poiLynxKitReportInfo);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
