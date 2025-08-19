package com.bytedance.minigame.merge.app.miniapp.bdpservice.bullet;

import java.io.Serializable;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class BulletEventSubscriber implements Serializable {
    public final String eventName;
    public final Function3<String, String, String, Unit> onReceiveEvent;

    public final String getEventName() {
        return this.eventName;
    }

    public final Function3<String, String, String, Unit> getOnReceiveEvent() {
        return this.onReceiveEvent;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BulletEventSubscriber(String eventName, Function3<? super String, ? super String, ? super String, Unit> onReceiveEvent) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(onReceiveEvent, "onReceiveEvent");
        this.eventName = eventName;
        this.onReceiveEvent = onReceiveEvent;
    }
}
