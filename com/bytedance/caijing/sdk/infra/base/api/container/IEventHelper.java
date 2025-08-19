package com.bytedance.caijing.sdk.infra.base.api.container;

import com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJJs2NativeEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes26.dex */
public interface IEventHelper {
    void publishEvent(CJEvent cJEvent);

    void registerEventSubscriber(String str, Function1<? super CJJs2NativeEvent, Unit> function1);

    void unregisterEventSubscriber(String str, Function1<? super CJJs2NativeEvent, Unit> function1);
}
