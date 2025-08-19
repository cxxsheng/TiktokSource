package com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.monitor;

import X.C835710Wje;
import Y.ACallableS11S1100000_20;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.basicmodule.shark.impl.dsl.DslExtKt;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class SharkMobHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(177));
    public static String LIZIZ = "";
    public static final JSONObject LIZJ = new JSONObject();

    @JvmStatic
    public static final void LJ(final String event, final Map<String, String> map) {
        Intrinsics.checkNotNullParameter(event, "event");
        Callable callable = new Callable() { // from class: X.01gr
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String str = event;
                Map<String, String> mapEmptyMap = map;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                C1002310c54.LIZJ(str, mapEmptyMap);
                return Unit.INSTANCE;
            }
        };
        Lazy lazy = DslExtKt.LIZ;
        Task.callInBackground(callable);
    }

    @JvmStatic
    public static final void LJFF(String event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        ACallableS11S1100000_20 aCallableS11S1100000_20 = new ACallableS11S1100000_20(jSONObject, event, 0);
        Lazy lazy = DslExtKt.LIZ;
        Task.callInBackground(aCallableS11S1100000_20);
    }

    @JvmStatic
    public static final void LIZIZ(String id, String type) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(type, "type");
        LJ("create_view", MapsKt__MapsKt.mapOf(TuplesKt.to("id", id), TuplesKt.to("sdk_version", "0.0.3"), TuplesKt.to("type", type)));
    }

    public static String LIZ(String id, String load, String str) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(load, "load");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(id);
        sb.append('_');
        sb.append(load);
        sb.append('_');
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    @JvmStatic
    public static final void LIZJ(String errorName, String errorSubName, String errorMsg, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(errorName, "errorName");
        Intrinsics.checkNotNullParameter(errorSubName, "errorSubName");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("log_id", LIZIZ);
        eventMapBuilderNewBuilder.appendParam("error_name", errorName);
        eventMapBuilderNewBuilder.appendParam("error_sub_name", errorSubName);
        eventMapBuilderNewBuilder.appendParam("error_msg", errorMsg);
        eventMapBuilderNewBuilder.appendParam("sdk_version", "0.0.3");
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
            }
        }
        LJ("dsl_error", eventMapBuilderNewBuilder.builder());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobError: ");
        sb.append(errorName);
        sb.append('|');
        sb.append(errorSubName);
        sb.append('|');
        sb.append(errorMsg);
        sb.append('|');
        sb.append(LIZIZ);
        C835710Wje.LIZ(StringBuilderCache.release(sb));
    }
}
