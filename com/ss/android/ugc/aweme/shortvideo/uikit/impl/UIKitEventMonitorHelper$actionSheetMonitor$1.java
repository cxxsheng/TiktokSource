package com.ss.android.ugc.aweme.shortvideo.uikit.impl;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes10.dex */
public final class UIKitEventMonitorHelper$actionSheetMonitor$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ int $action;
    public final /* synthetic */ int $itemCount;
    public final /* synthetic */ int $scene;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitEventMonitorHelper$actionSheetMonitor$1(int i, int i2, int i3) {
        super(1);
        this.$itemCount = i;
        this.$scene = i2;
        this.$action = i3;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("item_count", this.$itemCount);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, this.$scene);
        creativeMobEvent.appendParam("action", this.$action);
        creativeMobEvent.appendParam("type", 3);
        int i = this.$action;
        if (1 == i) {
            UIKitEventMonitorHelper.LIZ = System.currentTimeMillis();
        } else if (2 == i) {
            creativeMobEvent.appendParam("cost_time", System.currentTimeMillis() - UIKitEventMonitorHelper.LIZ);
        }
        return Unit.INSTANCE;
    }
}
