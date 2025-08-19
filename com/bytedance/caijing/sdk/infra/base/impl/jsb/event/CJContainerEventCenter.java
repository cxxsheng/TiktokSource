package com.bytedance.caijing.sdk.infra.base.impl.jsb.event;

import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.container.IEventHelper;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJEvent;
import com.bytedance.caijing.sdk.infra.base.api.container.event.CJJs2NativeEvent;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class CJContainerEventCenter implements IEventHelper {
    public static final CJContainerEventCenter LIZ = new CJContainerEventCenter();
    public static final Map<Function1<CJJs2NativeEvent, Unit>, HashMap<String, JsEventSubscriber>> LIZIZ = new LinkedHashMap();

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IEventHelper
    public final void publishEvent(CJEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        try {
            if (event.getParams().opt("cj_publish_timestamp") == null) {
                KtSafeMethodExtensionKt.safePut(event.getParams(), "cj_publish_timestamp", Long.valueOf(event.getTimestamp()));
            }
            ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
            if (aLogService != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("publishEvent: eventName: ");
                sb.append(event.getEventName());
                sb.append(" \n params: ");
                sb.append(event.getParams());
                aLogService.i("CJContainerEventCenter", StringBuilderCache.release(sb));
            }
            EventCenter.enqueueEvent(new Event(event.getEventName(), event.getTimestamp(), new DefaultXReadableMapImpl(event.getParams())));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cai.sd.inf1.ba.im.js.ev.CJContainerEventCenter", "pube", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IEventHelper
    public final void registerEventSubscriber(String event, final Function1<? super CJJs2NativeEvent, Unit> onReceiveJsEvent) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(onReceiveJsEvent, "onReceiveJsEvent");
        ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
        if (aLogService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerEventSubscriber: eventName: ");
            sb.append(event);
            aLogService.i("CJContainerEventCenter", StringBuilderCache.release(sb));
        }
        JsEventSubscriber jsEventSubscriber = new JsEventSubscriber() { // from class: com.bytedance.caijing.sdk.infra.base.impl.jsb.event.CJContainerEventCenter$registerEventSubscriber$subscriber$1
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                JSONObject jSONObjectSafeToJson;
                Map<String, Object> map;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                Function1<CJJs2NativeEvent, Unit> function1 = onReceiveJsEvent;
                String eventName = jsEvent.getEventName();
                XReadableMap params = jsEvent.getParams();
                if (params != null && (map = params.toMap()) != null) {
                    jSONObjectSafeToJson = KtSafeMethodExtensionKt.safeToJson(map);
                } else {
                    jSONObjectSafeToJson = null;
                }
                function1.invoke(new CJJs2NativeEvent(eventName, jSONObjectSafeToJson));
            }
        };
        Map<Function1<CJJs2NativeEvent, Unit>, HashMap<String, JsEventSubscriber>> map = LIZIZ;
        if (((LinkedHashMap) map).get(onReceiveJsEvent) == null) {
            map.put(onReceiveJsEvent, new HashMap<>());
        }
        HashMap map2 = (HashMap) ((LinkedHashMap) map).get(onReceiveJsEvent);
        if (map2 != null) {
            map2.put(event, jsEventSubscriber);
        }
        EventCenter.registerJsEventSubscriber(event, jsEventSubscriber);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.IEventHelper
    public final void unregisterEventSubscriber(String event, Function1<? super CJJs2NativeEvent, Unit> onReceiveJsEvent) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(onReceiveJsEvent, "onReceiveJsEvent");
        ALogService aLogService = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);
        if (aLogService != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unregisterEventSubscriber: eventName: ");
            sb.append(event);
            aLogService.i("CJContainerEventCenter", StringBuilderCache.release(sb));
        }
        HashMap<String, JsEventSubscriber> mapRemove = LIZIZ.remove(onReceiveJsEvent);
        if (mapRemove != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, JsEventSubscriber> entry : mapRemove.entrySet()) {
                if (Intrinsics.areEqual(entry.getKey(), event)) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                EventCenter.unregisterJsEventSubscriber(event, (JsEventSubscriber) ((Map.Entry) it.next()).getValue());
            }
        }
    }
}
