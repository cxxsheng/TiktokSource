package com.ss.android.ugc.aweme.tools.infini.aienhance.utils;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class AIEnhancePerfHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String msg, Map map) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (map == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("========== ");
            sb.append(msg);
            sb.append(" ==========");
            StringBuilderCache.release(sb);
            return;
        }
        String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(map.entrySet(), null, null, null, 0, null, (AIEnhancePerfHelper$markPerf$perfInfoMsg$1) new Function1<Map.Entry<String, Object>, CharSequence>() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper$markPerf$perfInfoMsg$1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CharSequence invoke(Map.Entry<String, Object> entry) {
                Map.Entry<String, Object> it = entry;
                Intrinsics.checkNotNullParameter(it, "it");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(it.getKey());
                sb2.append(": ");
                sb2.append(it.getValue());
                sb2.append('\n');
                return StringBuilderCache.release(sb2);
            }
        }, 31, null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("msg: ");
        sb2.append(msg);
        sb2.append(", perfInfo: ");
        sb2.append(strJoinToString$default);
        StringBuilderCache.release(sb2);
    }

    public static void LIZJ(long j, String creationId, Map extra) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LIZIZ(creationId, j, "success", "ai_enhance_apply", extra);
    }

    public static void LIZLLL(int i, String creationId, String str, Map extra) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LJ(i, creationId, "ai_enhance_compile", "compileError", str, extra);
    }

    public static void LJFF(long j, String creationId, String eventType, Map extra) {
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LIZIZ(creationId, j, eventType, "ai_enhance_panel", extra);
    }

    public static void LIZIZ(final String str, final long j, final String str2, final String str3, final Map map) {
        CreativeMonitorExperiment.LJII("tool_performance_aigc_metric", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper$mobAiEnhance$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
                }
                creativeMobEvent.appendParam("creation_id", str);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "ai_enhance");
                creativeMobEvent.appendParam("event_type", str2);
                creativeMobEvent.appendParam("action_type", str3);
                creativeMobEvent.appendParam("total_cost", j);
                return Unit.INSTANCE;
            }
        });
    }

    public static void LJ(final int i, final String creationId, final String actionType, final String errorMsg, final String str, final Map extra) {
        final String str2 = "failed";
        Intrinsics.checkNotNullParameter(creationId, "creationId");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(extra, "extra");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        CreativeMonitorExperiment.LJII("tool_performance_aigc_metric", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.aienhance.utils.AIEnhancePerfHelper$mobAiEnhanceFail$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                for (Map.Entry<String, Object> entry : extra.entrySet()) {
                    creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
                }
                creativeMobEvent.appendParam("creation_id", creationId);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "ai_enhance");
                creativeMobEvent.appendParam("event_type", str2);
                creativeMobEvent.appendParam("action_type", actionType);
                creativeMobEvent.appendParam("error_code", i);
                creativeMobEvent.appendParam("error_msg", errorMsg);
                creativeMobEvent.appendParam("rawErrorMsg", str);
                return Unit.INSTANCE;
            }
        });
    }
}
