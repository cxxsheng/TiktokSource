package com.bytedance.locallife.tempo2.host;

import X.C639130OvM;
import X.InterfaceC1871350ygk;
import X.InterfaceC1871360ygl;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Subscriber;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class XEventCenter implements InterfaceC1871360ygl {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS335S0000000_37.get$arr$(276));

    @Override // X.InterfaceC1871360ygl
    public final void LIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Subscriber subscriber = (Subscriber) ((Map) this.LIZ.getValue()).remove(eventName);
        if (subscriber != null) {
            EventCenter.unregisterSubscriber(subscriber, eventName);
        }
    }

    @Override // X.InterfaceC1871360ygl
    public final void LIZIZ(C639130OvM event, Boolean bool) {
        Intrinsics.checkNotNullParameter(event, "event");
        Event event2 = new Event(event.LIZ, System.currentTimeMillis(), null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Map<String, Object> map = event.LIZIZ;
        if (map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                Object value = entry.getValue();
                if (value != null) {
                    linkedHashMap.put(entry.getKey(), value);
                }
            }
        }
        event2.setMapParams(linkedHashMap);
        if (bool != null) {
            event2.setBroadcast(bool.booleanValue());
        }
        EventCenter.enqueueEvent(event2);
    }

    @Override // X.InterfaceC1871360ygl
    public final void LIZJ(String eventName, String containerID, final InterfaceC1871350ygk eventCenter) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        Intrinsics.checkNotNullParameter(eventCenter, "eventCenter");
        Subscriber subscriber = new Subscriber(containerID, System.currentTimeMillis(), null, null);
        subscriber.setIdlJsEventDelegate(new IDLXBridgeMethod.JSEventDelegate(eventCenter) { // from class: X.0ygU
            public final InterfaceC1871350ygk LIZ;

            {
                Intrinsics.checkNotNullParameter(eventCenter, "eventCenter");
                this.LIZ = eventCenter;
            }

            @Override // com.bytedance.ies.xbridge.IDLXBridgeMethod.JSEventDelegate
            public final void sendJSEvent(String eventName2, Map<String, ? extends Object> map) {
                Intrinsics.checkNotNullParameter(eventName2, "eventName");
                this.LIZ.LIZJ(new C639130OvM(map, eventName2, false, false));
            }
        });
        ((Map) this.LIZ.getValue()).put(eventName, subscriber);
        EventCenter.registerSubscriber(subscriber, eventName);
    }
}
