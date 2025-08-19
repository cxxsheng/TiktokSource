package com.bytedance.ies.ugc.aweme.cube.impl;

import X.C02A5;
import X.C1GEU;
import X.C2333081GEd;
import X.C2333101GEf;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.mob.PoiLynxKitReportInfo;
import java.util.HashMap;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.cube.impl.CubeInstance$defaultListener$1$onTimingSetup$1", f = "CubeInstance.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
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
        HashMap map;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2333081GEd c2333081GEd = this.this$0.LJFF;
            Map<String, Object> map2 = this.$timingInfo;
            c2333081GEd.getClass();
            long jLongValue = 0;
            Long l = 0L;
            String schema = null;
            if (map2 != null) {
                Object obj2 = map2.get("extra_timing");
                if (obj2 == null) {
                    obj2 = null;
                }
                if ((obj2 instanceof HashMap) && (map = (HashMap) obj2) != null) {
                    Object obj3 = map.get("container_init_start");
                    if (obj3 == null) {
                        obj3 = l;
                    }
                    if (((Number) obj3).longValue() == 0) {
                        Long l2 = C2333101GEf.LIZIZ.get(c2333081GEd.LIZ.LJIILL);
                        if (l2 == null) {
                            l2 = l;
                        }
                        map.put("container_init_start", l2);
                    }
                    Object obj4 = map.get("container_init_end");
                    if (obj4 == null) {
                        obj4 = l;
                    }
                    if (((Number) obj4).longValue() == 0) {
                        Long l3 = C2333101GEf.LIZJ.get(c2333081GEd.LIZ.LJIILL);
                        if (l3 == null) {
                            l3 = l;
                        }
                        map.put("container_init_end", l3);
                    }
                    Object obj5 = map.get("open_time");
                    if (obj5 == null) {
                        obj5 = l;
                    }
                    if (((Number) obj5).longValue() == 0) {
                        Long l4 = C2333101GEf.LIZLLL.get(c2333081GEd.LIZ.LJIILL);
                        if (l4 != null) {
                            l = l4;
                        }
                        map.put("open_time", l);
                    }
                }
            }
            CubeContext cubeContext = c2333081GEd.LIZ;
            String str = cubeContext.LJIIJJI;
            CubeInternalSchemaModel cubeInternalSchemaModelLIZJ = cubeContext.LIZJ();
            if (cubeInternalSchemaModelLIZJ != null) {
                schema = cubeInternalSchemaModelLIZJ.getSchema();
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("instance_create_cost", C2333101GEf.LIZ.get(c2333081GEd.LIZ.LJIILL));
            jSONObject.put("native_module_cost", 0L);
            Long l5 = C2333101GEf.LIZLLL.get(c2333081GEd.LIZ.LJIILL);
            if (l5 != null) {
                jLongValue = l5.longValue();
            }
            jSONObject.put("get_to_load_cost", c2333081GEd.LIZJ - jLongValue);
            jSONObject.put("init_to_start_render_cost", c2333081GEd.LJI - c2333081GEd.LIZJ);
            jSONObject.put("lynx_render_cost", c2333081GEd.LJII - c2333081GEd.LJI);
            jSONObject.put("resource_load_cost", c2333081GEd.LJFF);
            jSONObject.put("render_template_main_cost", c2333081GEd.LJIIJJI);
            jSONObject.put("read_template_cost", c2333081GEd.LJIIL);
            jSONObject.put("create_view_component_cost", c2333081GEd.LJIILIIL);
            jSONObject.put("prepare_init_data_cost", c2333081GEd.LIZLLL - c2333081GEd.LIZJ);
            jSONObject.put("load_to_prepare_template", c2333081GEd.LJIIIIZZ - c2333081GEd.LIZJ);
            if (map2 != null) {
                C02A5.LIZ(map2, jSONObject);
            }
            JSONObject jSONObjectLIZ = c2333081GEd.LIZ();
            jSONObjectLIZ.put("timing_version", "V1");
            PoiLynxKitReportInfo poiLynxKitReportInfo = new PoiLynxKitReportInfo(null, schema, jSONObject, jSONObjectLIZ, str);
            poiLynxKitReportInfo.setEventName("cube_instance_timeline");
            C1GEU.LIZIZ(poiLynxKitReportInfo);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
