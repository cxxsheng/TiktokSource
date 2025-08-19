package com.bytedance.caijing.sdk.infra.base.impl.container.event;

import com.bytedance.caijing.sdk.infra.base.api.container.ContainerService;
import com.bytedance.caijing.sdk.infra.base.api.container.IEventHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJJs2NativeEvent;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManagerKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJContainerEventCenter implements IEventHelper {
    public static final CJContainerEventCenter LIZ = new CJContainerEventCenter();

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IEventHelper
    public final void publishEvent(CJEvent event) {
        IEventHelper eventHelper;
        Intrinsics.checkNotNullParameter(event, "event");
        ContainerService containerService = (ContainerService) CJServiceManagerKt.getCJService(ContainerService.class);
        if (containerService != null && (eventHelper = containerService.getEventHelper()) != null) {
            eventHelper.publishEvent(event);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IEventHelper
    public final void registerEventSubscriber(String event, Function1<? super CJJs2NativeEvent, Unit> onReceiveJsEvent) {
        IEventHelper eventHelper;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(onReceiveJsEvent, "onReceiveJsEvent");
        ContainerService containerService = (ContainerService) CJServiceManagerKt.getCJService(ContainerService.class);
        if (containerService != null && (eventHelper = containerService.getEventHelper()) != null) {
            eventHelper.registerEventSubscriber(event, onReceiveJsEvent);
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IEventHelper
    public final void unregisterEventSubscriber(String event, Function1<? super CJJs2NativeEvent, Unit> onReceiveJsEvent) {
        IEventHelper eventHelper;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(onReceiveJsEvent, "onReceiveJsEvent");
        ContainerService containerService = (ContainerService) CJServiceManagerKt.getCJService(ContainerService.class);
        if (containerService != null && (eventHelper = containerService.getEventHelper()) != null) {
            eventHelper.unregisterEventSubscriber(event, onReceiveJsEvent);
        }
    }
}
