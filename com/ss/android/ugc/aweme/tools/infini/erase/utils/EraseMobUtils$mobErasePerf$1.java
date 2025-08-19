package com.ss.android.ugc.aweme.tools.infini.erase.utils;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class EraseMobUtils$mobErasePerf$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ int $errorCode;
    public final /* synthetic */ String $errorMsg;
    public final /* synthetic */ String $eventType;
    public final /* synthetic */ Map<String, Object> $extra;
    public final /* synthetic */ int $tabType;
    public final /* synthetic */ long $totalCost;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EraseMobUtils$mobErasePerf$1(String str, String str2, long j, int i, Map<String, ? extends Object> map, int i2, String str3) {
        super(1);
        this.$creationId = str;
        this.$eventType = str2;
        this.$totalCost = j;
        this.$tabType = i;
        this.$extra = map;
        this.$errorCode = i2;
        this.$errorMsg = str3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        String str;
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("creation_id", this.$creationId);
        creativeMobEvent.appendParam("event_type", this.$eventType);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, "erase");
        creativeMobEvent.appendParam("total_cost", (int) this.$totalCost);
        int i = this.$tabType;
        if (i != 0) {
            if (i != 2) {
                str = "manual_erase";
            } else {
                str = "mosaic";
            }
        } else {
            str = "auto_erase";
        }
        creativeMobEvent.appendParam("action_type", str);
        for (Map.Entry<String, Object> entry : this.$extra.entrySet()) {
            creativeMobEvent.appendParam(entry.getKey(), entry.getValue());
        }
        creativeMobEvent.appendParam("error_code", this.$errorCode);
        creativeMobEvent.appendParam("error_msg", this.$errorMsg);
        return Unit.INSTANCE;
    }
}
