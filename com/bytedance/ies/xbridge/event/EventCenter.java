package com.bytedance.ies.xbridge.event;

import X.C1499270p0c;
import X.C1551350qMc;
import X.C600502Fs;
import com.bytedance.ies.xbridge.IDLXBridgeMethod;
import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.depend.IHostEventDepend;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class EventCenter {
    public static final EventCenter INSTANCE = new EventCenter();
    public static long EVENT_EFFECTIVE_DURATION = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public static final Lazy eventQueue$delegate = LazyKt__LazyJVMKt.lazy((EventCenter$eventQueue$2) new Function0<CopyOnWriteArrayList<Event>>() { // from class: com.bytedance.ies.xbridge.event.EventCenter$eventQueue$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ CopyOnWriteArrayList<Event> invoke() {
            return new CopyOnWriteArrayList<>();
        }
    });
    public static final Lazy eventSubscribers$delegate = LazyKt__LazyJVMKt.lazy((EventCenter$eventSubscribers$2) new Function0<ConcurrentHashMap<String, CopyOnWriteArrayList<Subscriber>>>() { // from class: com.bytedance.ies.xbridge.event.EventCenter$eventSubscribers$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ConcurrentHashMap<String, CopyOnWriteArrayList<Subscriber>> invoke() {
            return new ConcurrentHashMap<>();
        }
    });
    public static final Lazy nativeSubscribers$delegate = LazyKt__LazyJVMKt.lazy((EventCenter$nativeSubscribers$2) new Function0<ConcurrentHashMap<JsEventSubscriber, ConcurrentHashMap<String, Subscriber>>>() { // from class: com.bytedance.ies.xbridge.event.EventCenter$nativeSubscribers$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ ConcurrentHashMap<JsEventSubscriber, ConcurrentHashMap<String, Subscriber>> invoke() {
            return new ConcurrentHashMap<>();
        }
    });

    private final CopyOnWriteArrayList<Event> getEventQueue() {
        return (CopyOnWriteArrayList) eventQueue$delegate.getValue();
    }

    private final ConcurrentHashMap<String, CopyOnWriteArrayList<Subscriber>> getEventSubscribers() {
        return (ConcurrentHashMap) eventSubscribers$delegate.getValue();
    }

    private final ConcurrentHashMap<JsEventSubscriber, ConcurrentHashMap<String, Subscriber>> getNativeSubscribers() {
        return (ConcurrentHashMap) nativeSubscribers$delegate.getValue();
    }

    @JvmStatic
    public static final void setEventTTL(long j) {
        if (j <= 0) {
            return;
        }
        EVENT_EFFECTIVE_DURATION = j;
    }

    @JvmStatic
    public static final void release(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        for (Map.Entry<String, CopyOnWriteArrayList<Subscriber>> entry : INSTANCE.getEventSubscribers().entrySet()) {
            for (Subscriber subscriber : entry.getValue()) {
                if (Intrinsics.areEqual(subscriber.getContainerID(), containerId)) {
                    entry.getValue().remove(subscriber);
                }
            }
        }
    }

    private final void compatBroadcastEvent(Event event) {
        IHostEventDepend iHostEventDepend;
        IHostEventDepend iHostEventDepend2;
        IHostEventDepend iHostEventDepend3;
        if (event.isBroadcast()) {
            if (event.getMapParams() == null && event.getParams() == null) {
                C1551350qMc c1551350qMc = C1551350qMc.LIZIZ;
                if (c1551350qMc != null && (iHostEventDepend3 = c1551350qMc.LIZ) != null) {
                    iHostEventDepend3.broadcastEvent(event.getEventName(), new LinkedHashMap());
                    return;
                }
                return;
            }
            if (event.getMapParams() != null) {
                C1551350qMc c1551350qMc2 = C1551350qMc.LIZIZ;
                if (c1551350qMc2 == null || (iHostEventDepend2 = c1551350qMc2.LIZ) == null) {
                    return;
                }
                String eventName = event.getEventName();
                Map<String, ? extends Object> mapParams = event.getMapParams();
                Intrinsics.checkNotNull(mapParams);
                iHostEventDepend2.broadcastEvent(eventName, mapParams);
                return;
            }
            if (event.getParams() == null) {
                return;
            }
            Map<String, Object> map = event.getParams().toMap();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            C1551350qMc c1551350qMc3 = C1551350qMc.LIZIZ;
            if (c1551350qMc3 == null || (iHostEventDepend = c1551350qMc3.LIZ) == null) {
                return;
            }
            iHostEventDepend.broadcastEvent(event.getEventName(), linkedHashMap);
        }
    }

    @JvmStatic
    public static final void enqueueEvent(Event event) {
        if (event != null && event.getEventName() != null) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            ConcurrentSkipListSet concurrentSkipListSet = new ConcurrentSkipListSet();
            Iterator<Event> it = INSTANCE.getEventQueue().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "eventQueue.iterator()");
            while (it.hasNext()) {
                Event next = it.next();
                if (Math.abs(jCurrentTimeMillis - next.getTimestamp()) > EVENT_EFFECTIVE_DURATION) {
                    concurrentSkipListSet.add(next);
                }
            }
            Iterator it2 = concurrentSkipListSet.iterator();
            while (it2.hasNext()) {
                INSTANCE.getEventQueue().remove(it2.next());
            }
            EventCenter eventCenter = INSTANCE;
            eventCenter.getEventQueue().add(event);
            eventCenter.compatBroadcastEvent(event);
            CopyOnWriteArrayList<Subscriber> copyOnWriteArrayList = eventCenter.getEventSubscribers().get(event.getEventName());
            if (copyOnWriteArrayList != null) {
                Iterator<Subscriber> it3 = copyOnWriteArrayList.iterator();
                while (it3.hasNext()) {
                    Subscriber it4 = it3.next();
                    EventCenter eventCenter2 = INSTANCE;
                    Intrinsics.checkNotNullExpressionValue(it4, "it");
                    eventCenter2.compatSendEvent(event, it4);
                }
            }
        }
    }

    @JvmStatic
    public static final void unregisterSubscriber(Subscriber subscriber, String str) {
        CopyOnWriteArrayList<Subscriber> copyOnWriteArrayList;
        if (subscriber != null && str != null && (copyOnWriteArrayList = INSTANCE.getEventSubscribers().get(str)) != null) {
            copyOnWriteArrayList.remove(subscriber);
        }
    }

    @JvmStatic
    public static final void unregisterJsEventSubscriber(String eventName, JsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        EventCenter eventCenter = INSTANCE;
        ConcurrentHashMap<String, Subscriber> concurrentHashMap = eventCenter.getNativeSubscribers().get(subscriber);
        if (concurrentHashMap != null) {
            Subscriber subscriber2 = concurrentHashMap.get(eventName);
            if (subscriber2 != null) {
                unregisterSubscriber(subscriber2, eventName);
                concurrentHashMap.remove(eventName);
            }
            if (concurrentHashMap.isEmpty()) {
                eventCenter.getNativeSubscribers().remove(subscriber);
            }
        }
    }

    @JvmStatic
    public static final void registerSubscriber(Subscriber subscriber, String str) {
        if (subscriber == null || str == null) {
            return;
        }
        EventCenter eventCenter = INSTANCE;
        CopyOnWriteArrayList<Subscriber> copyOnWriteArrayList = eventCenter.getEventSubscribers().get(str);
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            eventCenter.getEventSubscribers().put(str, copyOnWriteArrayList);
        }
        if (copyOnWriteArrayList.contains(subscriber)) {
            copyOnWriteArrayList.set(copyOnWriteArrayList.indexOf(subscriber), subscriber);
        } else {
            copyOnWriteArrayList.add(subscriber);
        }
        eventCenter.getEventSubscribers().put(str, copyOnWriteArrayList);
        Iterator<Event> it = eventCenter.getEventQueue().iterator();
        while (it.hasNext()) {
            Event next = it.next();
            if (Intrinsics.areEqual(next.getEventName(), str) && subscriber.getTimestamp() <= next.getTimestamp()) {
                INSTANCE.compatSendEvent(next, subscriber);
            }
        }
    }

    @JvmStatic
    public static final void registerJsEventSubscriber(String eventName, JsEventSubscriber subscriber) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        registerJsEventSubscriber(eventName, subscriber, jCurrentTimeMillis, string);
    }

    private final void compatSendEvent(Event event, Subscriber subscriber) {
        if (event.getTargetContainerID() != null && !Intrinsics.areEqual(event.getTargetContainerID(), subscriber.getContainerID())) {
            return;
        }
        if (event.getMapParams() == null && event.getParams() == null) {
            XBridgeMethod.JsEventDelegate jsEventDelegate = subscriber.getJsEventDelegate();
            if (jsEventDelegate != null) {
                jsEventDelegate.sendJsEvent(event.getEventName(), event.getParams());
            }
            IDLXBridgeMethod.JSEventDelegate idlJsEventDelegate = subscriber.getIdlJsEventDelegate();
            if (idlJsEventDelegate != null) {
                idlJsEventDelegate.sendJSEvent(event.getEventName(), event.getMapParams());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Publish Event:");
            sb.append(event.getEventName());
            sb.append(" no params");
            C1499270p0c.LIZIZ(StringBuilderCache.release(sb));
            return;
        }
        if (event.getMapParams() != null) {
            XBridgeMethod.JsEventDelegate jsEventDelegate2 = subscriber.getJsEventDelegate();
            if (jsEventDelegate2 != null) {
                String eventName = event.getEventName();
                Map<String, Object> mapParams = event.getMapParams();
                Intrinsics.checkNotNull(mapParams);
                jsEventDelegate2.sendJsEvent(eventName, new DefaultXReadableMapImpl(C600502Fs.LIZLLL(mapParams)));
            }
            IDLXBridgeMethod.JSEventDelegate idlJsEventDelegate2 = subscriber.getIdlJsEventDelegate();
            if (idlJsEventDelegate2 != null) {
                idlJsEventDelegate2.sendJSEvent(event.getEventName(), event.getMapParams());
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Publish Event:");
            sb2.append(event.getEventName());
            sb2.append(" mapParams != null");
            C1499270p0c.LIZIZ(StringBuilderCache.release(sb2));
            return;
        }
        if (event.getParams() == null) {
            return;
        }
        XBridgeMethod.JsEventDelegate jsEventDelegate3 = subscriber.getJsEventDelegate();
        if (jsEventDelegate3 != null) {
            jsEventDelegate3.sendJsEvent(event.getEventName(), event.getParams());
        }
        Map<String, Object> map = event.getParams().toMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            if (entry.getValue() != null) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        IDLXBridgeMethod.JSEventDelegate idlJsEventDelegate3 = subscriber.getIdlJsEventDelegate();
        if (idlJsEventDelegate3 != null) {
            idlJsEventDelegate3.sendJSEvent(event.getEventName(), linkedHashMap);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("Publish Event:");
        sb3.append(event.getEventName());
        sb3.append(" params != null");
        C1499270p0c.LIZIZ(StringBuilderCache.release(sb3));
    }

    @JvmStatic
    public static final void registerJsEventSubscriber(String eventName, JsEventSubscriber subscriber, String containerId) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        registerJsEventSubscriber(eventName, subscriber, System.currentTimeMillis(), containerId);
    }

    @JvmStatic
    public static final void registerJsEventSubscriber(String eventName, JsEventSubscriber subscriber, long j) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        registerJsEventSubscriber(eventName, subscriber, j, string);
    }

    @JvmStatic
    public static final void registerJsEventSubscriber(String eventName, final JsEventSubscriber subscriber, long j, String containerId) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        Subscriber subscriber2 = new Subscriber(containerId, j, new XBridgeMethod.JsEventDelegate() { // from class: X.0zHd
            @Override // com.bytedance.ies.xbridge.XBridgeMethod.JsEventDelegate
            public final void sendJsEvent(String eventName2, XReadableMap xReadableMap) {
                Intrinsics.checkNotNullParameter(eventName2, "eventName");
                subscriber.onReceiveJsEvent(new Js2NativeEvent(eventName2, xReadableMap));
            }
        }, null);
        EventCenter eventCenter = INSTANCE;
        if (eventCenter.getNativeSubscribers().get(subscriber) == null) {
            eventCenter.getNativeSubscribers().put(subscriber, new ConcurrentHashMap<>());
        }
        ConcurrentHashMap<String, Subscriber> concurrentHashMap = eventCenter.getNativeSubscribers().get(subscriber);
        if (concurrentHashMap != null) {
            concurrentHashMap.put(eventName, subscriber2);
        }
        registerSubscriber(subscriber2, eventName);
    }
}
