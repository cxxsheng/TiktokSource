package com.tt.miniapp.report.usability.model;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class ReportSection {
    public final Set<String> appendEvents;
    public final ConcurrentHashMap<String, ArrayList<ReportEvent>> eventMap;

    public final void clear() {
        this.eventMap.clear();
    }

    public final Map<String, List<JSONObject>> getEventMap() {
        try {
            ConcurrentHashMap<String, ArrayList<ReportEvent>> concurrentHashMap = this.eventMap;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(concurrentHashMap.size()));
            for (Object obj : concurrentHashMap.entrySet()) {
                Object key = ((Map.Entry) obj).getKey();
                Iterable iterable = (Iterable) ((Map.Entry) obj).getValue();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                Iterator it = iterable.iterator();
                while (it.hasNext()) {
                    arrayList.add(((ReportEvent) it.next()).toJSONObject());
                }
                linkedHashMap.put(key, arrayList);
            }
            return linkedHashMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.m.rep1.usa5.mo.rep92", "gema", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("ReportSection", th);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public ReportSection(Set<String> appendEvents) {
        Intrinsics.checkNotNullParameter(appendEvents, "appendEvents");
        this.appendEvents = appendEvents;
        this.eventMap = new ConcurrentHashMap<>();
    }

    public final void recordElement(ReportEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ArrayList<ReportEvent> arrayList = this.eventMap.get(event.getKey());
        if (arrayList == null) {
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Recording new event ");
                sb.append(event.getKey());
                sb.append(", value: ");
                sb.append(event.getParams());
                BdpLogger.d("ReportSection", StringBuilderCache.release(sb));
            }
            ConcurrentHashMap<String, ArrayList<ReportEvent>> concurrentHashMap = this.eventMap;
            String key = event.getKey();
            ArrayList<ReportEvent> arrayList2 = new ArrayList<>();
            arrayList2.add(event);
            concurrentHashMap.put(key, arrayList2);
            return;
        }
        if (!this.appendEvents.contains(event.getKey())) {
            if (arrayList.isEmpty()) {
                if (DebugUtil.DEBUGLOG) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Adding [");
                    sb2.append(event.getKey());
                    sb2.append("] , value: [");
                    sb2.append(event.getParams());
                    sb2.append(']');
                    BdpLogger.d("ReportSection", StringBuilderCache.release(sb2));
                }
                arrayList.add(event);
                return;
            }
            if (DebugUtil.DEBUGLOG) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Updating [");
                sb3.append(event.getKey());
                sb3.append("] (add / replace), value: [");
                sb3.append(event.getParams());
                sb3.append(']');
                BdpLogger.d("ReportSection", StringBuilderCache.release(sb3));
            }
            ReportEvent reportEvent = (ReportEvent) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
            if (reportEvent == null) {
                return;
            }
            reportEvent.withParams(event.getParams());
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("Appending [");
            sb4.append(event.getKey());
            sb4.append("], value: [");
            sb4.append(event.getParams());
            sb4.append(']');
            BdpLogger.d("ReportSection", StringBuilderCache.release(sb4));
        }
        arrayList.add(event);
    }
}
