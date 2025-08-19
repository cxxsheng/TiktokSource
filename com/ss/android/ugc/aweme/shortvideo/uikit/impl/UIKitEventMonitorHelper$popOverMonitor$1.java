package com.ss.android.ugc.aweme.shortvideo.uikit.impl;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes10.dex */
public final class UIKitEventMonitorHelper$popOverMonitor$1 extends Lambda implements Function1<EventMapBuilder, Unit> {
    public final /* synthetic */ int $action;
    public final /* synthetic */ long $durationTime;
    public final /* synthetic */ int $scene;
    public final /* synthetic */ String $text;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UIKitEventMonitorHelper$popOverMonitor$1(String str, int i, long j, int i2) {
        super(1);
        this.$text = str;
        this.$scene = i;
        this.$durationTime = j;
        this.$action = i2;
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
        EventMapBuilder creativeMobEvent = eventMapBuilder;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = this.$text;
        if (str == null) {
            str = "";
        }
        creativeMobEvent.appendParam(MiPushMessage.KEY_TITLE, str);
        creativeMobEvent.appendParam(Scene.SCENE_SERVICE, this.$scene);
        creativeMobEvent.appendParam("duration_time", this.$durationTime);
        creativeMobEvent.appendParam("action", this.$action);
        creativeMobEvent.appendParam("type", 2);
        int i = this.$action;
        if (1 == i) {
            UIKitEventMonitorHelper.LIZ = System.currentTimeMillis();
        } else if (2 == i) {
            creativeMobEvent.appendParam("cost_time", System.currentTimeMillis() - UIKitEventMonitorHelper.LIZ);
        }
        return Unit.INSTANCE;
    }
}
