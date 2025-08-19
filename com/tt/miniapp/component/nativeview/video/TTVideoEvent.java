package com.tt.miniapp.component.nativeview.video;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.video.utils.VideoLogger;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class TTVideoEvent {
    public static final TTVideoEvent INSTANCE = new TTVideoEvent();
    public static final Lazy enable$delegate = LazyKt__LazyJVMKt.lazy((TTVideoEvent$enable$2) new Function0<Boolean>() { // from class: com.tt.miniapp.component.nativeview.video.TTVideoEvent$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_tma_host_experiment_5");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("config = ");
            sb.append(settingJson);
            String strRelease = StringBuilderCache.release(sb);
            boolean zOptBoolean = false;
            BdpLogger.i("TTVideoEvent", strRelease);
            if (settingJson != null) {
                zOptBoolean = settingJson.optBoolean("rollbackVideoEventFix", false);
            }
            return Boolean.valueOf(!zOptBoolean);
        }
    });
    public static final Lazy rollbackPauseEvent$delegate = LazyKt__LazyJVMKt.lazy((TTVideoEvent$rollbackPauseEvent$2) new Function0<Boolean>() { // from class: com.tt.miniapp.component.nativeview.video.TTVideoEvent$rollbackPauseEvent$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_tma_host_experiment_5");
            boolean zOptBoolean = false;
            if (settingJson != null) {
                zOptBoolean = settingJson.optBoolean("rollbackPauseEventEventFix", false);
            }
            return Boolean.valueOf(!zOptBoolean);
        }
    });
    public static final ConcurrentHashMap<String, EventReadyState> map = new ConcurrentHashMap<>();

    public static final class EventData {
        public final String eventArgs;
        public final String eventName;
        public final int webViewId;

        private Object[] getObjects() {
            return new Object[]{this.eventName, this.eventArgs, Integer.valueOf(this.webViewId)};
        }

        public final EventData copy(String eventName, String eventArgs, int i) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventArgs, "eventArgs");
            return new EventData(eventName, eventArgs, i);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof EventData) {
                return CheckNpe.checkEqual(((EventData) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("TTVideoEvent$EventData:%s,%s,%s", getObjects());
        }

        public final String getEventArgs() {
            return this.eventArgs;
        }

        public final String getEventName() {
            return this.eventName;
        }

        public final int getWebViewId() {
            return this.webViewId;
        }

        public EventData(String eventName, String eventArgs, int i) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventArgs, "eventArgs");
            this.eventName = eventName;
            this.eventArgs = eventArgs;
            this.webViewId = i;
        }
    }

    public static final class EventReadyState {
        public final LinkedList<EventData> coreEventDataCacheQueue;
        public final Map<String, LinkedList<EventData>> extraEventDataCacheQueueMap;
        public final Map<String, Boolean> extraEventListenerReadyMap;
        public boolean isCoreEventListenerReady;

        private Object[] getObjects() {
            return new Object[]{Boolean.valueOf(this.isCoreEventListenerReady), this.coreEventDataCacheQueue, this.extraEventListenerReadyMap, this.extraEventDataCacheQueueMap};
        }

        public final EventReadyState copy(boolean z, LinkedList<EventData> coreEventDataCacheQueue, Map<String, Boolean> extraEventListenerReadyMap, Map<String, LinkedList<EventData>> extraEventDataCacheQueueMap) {
            Intrinsics.checkNotNullParameter(coreEventDataCacheQueue, "coreEventDataCacheQueue");
            Intrinsics.checkNotNullParameter(extraEventListenerReadyMap, "extraEventListenerReadyMap");
            Intrinsics.checkNotNullParameter(extraEventDataCacheQueueMap, "extraEventDataCacheQueueMap");
            return new EventReadyState(z, coreEventDataCacheQueue, extraEventListenerReadyMap, extraEventDataCacheQueueMap);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof EventReadyState) {
                return CheckNpe.checkEqual(((EventReadyState) obj).getObjects(), getObjects());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(getObjects());
        }

        public String toString() {
            return CheckNpe.toStringFormat("TTVideoEvent$EventReadyState:%s,%s,%s,%s", getObjects());
        }

        public final LinkedList<EventData> getCoreEventDataCacheQueue() {
            return this.coreEventDataCacheQueue;
        }

        public final Map<String, LinkedList<EventData>> getExtraEventDataCacheQueueMap() {
            return this.extraEventDataCacheQueueMap;
        }

        public final Map<String, Boolean> getExtraEventListenerReadyMap() {
            return this.extraEventListenerReadyMap;
        }

        public final boolean isCoreEventListenerReady() {
            return this.isCoreEventListenerReady;
        }

        public EventReadyState() {
            this(false, new LinkedList(), new LinkedHashMap(), new LinkedHashMap());
        }

        public final void setCoreEventListenerReady(boolean z) {
            this.isCoreEventListenerReady = z;
        }

        public EventReadyState(boolean z, LinkedList<EventData> coreEventDataCacheQueue, Map<String, Boolean> extraEventListenerReadyMap, Map<String, LinkedList<EventData>> extraEventDataCacheQueueMap) {
            Intrinsics.checkNotNullParameter(coreEventDataCacheQueue, "coreEventDataCacheQueue");
            Intrinsics.checkNotNullParameter(extraEventListenerReadyMap, "extraEventListenerReadyMap");
            Intrinsics.checkNotNullParameter(extraEventDataCacheQueueMap, "extraEventDataCacheQueueMap");
            this.isCoreEventListenerReady = z;
            this.coreEventDataCacheQueue = coreEventDataCacheQueue;
            this.extraEventListenerReadyMap = extraEventListenerReadyMap;
            this.extraEventDataCacheQueueMap = extraEventDataCacheQueueMap;
        }
    }

    public final boolean getEnable() {
        return ((Boolean) enable$delegate.getValue()).booleanValue();
    }

    public final boolean getRollbackPauseEvent() {
        return ((Boolean) rollbackPauseEvent$delegate.getValue()).booleanValue();
    }

    public final synchronized void onVideoDestroy(String str) {
        if (str == null) {
            return;
        }
        map.remove(str);
    }

    private final String toClientEventName(String str) {
        if (Intrinsics.areEqual(str, "playbackratelistchange")) {
            return "onVideoPlaybackRateListChange";
        }
        if (Intrinsics.areEqual(str, "definitionitemchange")) {
            return "onVideoDefinitionItemChange";
        }
        return "";
    }

    private final void tryNotifyCoreEvent(BdpAppContext bdpAppContext, String str) {
        EventReadyState eventReadyState = map.get(str);
        if (eventReadyState != null && eventReadyState.isCoreEventListenerReady() && eventReadyState.getCoreEventDataCacheQueue().size() > 0) {
            Iterator<EventData> it = eventReadyState.getCoreEventDataCacheQueue().iterator();
            Intrinsics.checkNotNullExpressionValue(it, "it.coreEventDataCacheQueue.iterator()");
            while (it.hasNext()) {
                EventData next = it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Event] tryNotifyCoreEvent, webViewId: ");
                sb.append(next.getWebViewId());
                sb.append(", videoId: ");
                sb.append(str);
                sb.append(", event: ");
                sb.append(next.getEventName());
                sb.append(", args: ");
                sb.append(next.getEventArgs());
                VideoLogger.i("TTVideoEvent", StringBuilderCache.release(sb));
                ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).sendMsgToJsCore(next.getEventName(), next.getEventArgs(), next.getWebViewId());
            }
            eventReadyState.getCoreEventDataCacheQueue().clear();
        }
    }

    private final void onVideoExtraEventListenerReady(BdpAppContext bdpAppContext, String str, String str2) {
        ConcurrentHashMap<String, EventReadyState> concurrentHashMap = map;
        EventReadyState eventReadyState = concurrentHashMap.get(str);
        if (eventReadyState == null) {
            eventReadyState = new EventReadyState(false, new LinkedList(), new LinkedHashMap(), new LinkedHashMap());
            concurrentHashMap.put(str, eventReadyState);
        }
        eventReadyState.getExtraEventListenerReadyMap().put(str2, Boolean.TRUE);
        tryNotifyExtraEvent(bdpAppContext, str, str2);
    }

    public final synchronized void onVideoEventListenerReady(BdpAppContext appContext, String str, String str2) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[Event] onVideoEventListenerReady, video id: ");
        sb.append(str);
        sb.append(", event: ");
        sb.append(str2);
        VideoLogger.i("TTVideoEvent", StringBuilderCache.release(sb));
        if (str == null) {
            return;
        }
        if (str2 == null) {
            return;
        }
        if (!Intrinsics.areEqual(str2, "playbackratelistchange") && !Intrinsics.areEqual(str2, "definitionitemchange")) {
            ConcurrentHashMap<String, EventReadyState> concurrentHashMap = map;
            EventReadyState eventReadyState = concurrentHashMap.get(str);
            if (eventReadyState == null) {
                eventReadyState = new EventReadyState(false, new LinkedList(), new LinkedHashMap(), new LinkedHashMap());
                concurrentHashMap.put(str, eventReadyState);
            }
            eventReadyState.setCoreEventListenerReady(true);
            tryNotifyCoreEvent(appContext, str);
            return;
        }
        onVideoExtraEventListenerReady(appContext, str, toClientEventName(str2));
    }

    private final void tryNotifyExtraEvent(BdpAppContext bdpAppContext, String str, String str2) {
        EventReadyState eventReadyState = map.get(str);
        if (eventReadyState != null) {
            boolean zAreEqual = Intrinsics.areEqual(eventReadyState.getExtraEventListenerReadyMap().get(str2), Boolean.TRUE);
            LinkedList<EventData> linkedList = eventReadyState.getExtraEventDataCacheQueueMap().get(str2);
            if (zAreEqual && linkedList != null && (!linkedList.isEmpty())) {
                Iterator<EventData> it = linkedList.iterator();
                Intrinsics.checkNotNullExpressionValue(it, "eventDataCacheQueue.iterator()");
                while (it.hasNext()) {
                    EventData next = it.next();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[Event] tryNotifyExtraEvent, webViewId: ");
                    sb.append(next.getWebViewId());
                    sb.append(", videoId: ");
                    sb.append(str);
                    sb.append(", event: ");
                    sb.append(next.getEventName());
                    sb.append(", args: ");
                    sb.append(next.getEventArgs());
                    VideoLogger.i("TTVideoEvent", StringBuilderCache.release(sb));
                    ((JsRuntimeService) bdpAppContext.getService(JsRuntimeService.class)).sendMsgToJsCore(next.getEventName(), next.getEventArgs(), next.getWebViewId());
                }
                linkedList.clear();
            }
        }
    }

    private final boolean onVideoExtraEventOccurs(BdpAppContext bdpAppContext, String str, String str2, String str3, int i) {
        ConcurrentHashMap<String, EventReadyState> concurrentHashMap = map;
        EventReadyState eventReadyState = concurrentHashMap.get(str);
        if (eventReadyState == null) {
            eventReadyState = new EventReadyState(false, new LinkedList(), new LinkedHashMap(), new LinkedHashMap());
            concurrentHashMap.put(str, eventReadyState);
        }
        Map<String, LinkedList<EventData>> extraEventDataCacheQueueMap = eventReadyState.getExtraEventDataCacheQueueMap();
        LinkedList<EventData> linkedList = extraEventDataCacheQueueMap.get(str2);
        if (linkedList == null) {
            linkedList = new LinkedList<>();
            extraEventDataCacheQueueMap.put(str2, linkedList);
        }
        linkedList.offer(new EventData(str2, str3, i));
        tryNotifyExtraEvent(bdpAppContext, str, str2);
        return true;
    }

    public final synchronized boolean onVideoEventOccurs(BdpAppContext appContext, String str, String event, String args, int i) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        if (str == null) {
            return false;
        }
        if (!Intrinsics.areEqual(event, "onVideoPlaybackRateListChange") && !Intrinsics.areEqual(event, "onVideoDefinitionItemChange")) {
            if (!Intrinsics.areEqual(event, "onVideoLoadedMetaData") && !Intrinsics.areEqual(event, "onVideoBufferProgress") && !Intrinsics.areEqual(event, "onVideoPause") && !Intrinsics.areEqual(event, "onVideoPrepared")) {
                return false;
            }
            if (getRollbackPauseEvent() && Intrinsics.areEqual(event, "onVideoPause")) {
                return false;
            }
            ConcurrentHashMap<String, EventReadyState> concurrentHashMap = map;
            EventReadyState eventReadyState = concurrentHashMap.get(str);
            if (eventReadyState == null) {
                eventReadyState = new EventReadyState(false, new LinkedList(), new LinkedHashMap(), new LinkedHashMap());
                concurrentHashMap.put(str, eventReadyState);
            }
            eventReadyState.getCoreEventDataCacheQueue().offer(new EventData(event, args, i));
            tryNotifyCoreEvent(appContext, str);
            return true;
        }
        return onVideoExtraEventOccurs(appContext, str, event, args, i);
    }
}
