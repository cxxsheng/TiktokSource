package com.lynx.tasm.eventreport;

import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.tasm.LynxEnv;
import com.lynx.tasm.base.LLog;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.eventreport.LynxEventReporter;
import com.lynx.tasm.service.ILynxEventReporterService;
import com.lynx.tasm.service.LynxServiceCenter;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes46.dex */
public class LynxEventReporter {
    public HashMap<Integer, HashMap<String, Object>> mAllExtraParams;
    public HashMap<Integer, HashMap<String, Object>> mAllGenericInfos;
    public volatile boolean mIsNativeLibraryLoaded;
    public final CopyOnWriteArrayList<ILynxEventReportObserver> mObserverList;

    public static class LynxEventReporterSingletonHolder {
        public static final LynxEventReporter sInstance = new LynxEventReporter();
    }

    /* loaded from: classes26.dex */
    public interface PropsBuilder {
        Map<String, Object> build();
    }

    private native void nativeRunOnReportThread(Object obj);

    public static LynxEventReporter getInstance() {
        return LynxEventReporterSingletonHolder.sInstance;
    }

    public LynxEventReporter() {
        this.mObserverList = new CopyOnWriteArrayList<>();
        this.mIsNativeLibraryLoaded = false;
        this.mAllGenericInfos = new HashMap<>();
        this.mAllExtraParams = new HashMap<>();
        ILynxEventReportObserver iLynxEventReportObserver = (ILynxEventReportObserver) LynxServiceCenter.inst().getService(ILynxEventReporterService.class);
        if (iLynxEventReportObserver == null) {
            LLog.e("LynxEventReporter", "eventReporter service not found or event name is null.");
        } else {
            addObserverInternal(iLynxEventReportObserver);
        }
    }

    public static void addObserver(ILynxEventReportObserver iLynxEventReportObserver) {
        getInstance().addObserverInternal(iLynxEventReportObserver);
    }

    public static void removeObserver(ILynxEventReportObserver iLynxEventReportObserver) {
        getInstance().removeObserverInternal(iLynxEventReportObserver);
    }

    private void removeObserverInternal(ILynxEventReportObserver iLynxEventReportObserver) {
        if (iLynxEventReportObserver != null) {
            this.mObserverList.remove(iLynxEventReportObserver);
        }
    }

    private void addObserverInternal(ILynxEventReportObserver iLynxEventReportObserver) {
        if (iLynxEventReportObserver != null && !this.mObserverList.contains(iLynxEventReportObserver)) {
            this.mObserverList.add(iLynxEventReportObserver);
        }
    }

    public static void clearCache(final int i) {
        if (i < 0) {
            return;
        }
        runOnReportThread(new Runnable() { // from class: X.1Eid
            @Override // java.lang.Runnable
            public final void run() {
                LynxEventReporter.lambda$clearCache$7(i);
            }
        });
    }

    public static /* synthetic */ void lambda$clearCache$7(int i) {
        LynxEventReporter lynxEventReporter = getInstance();
        lynxEventReporter.mAllGenericInfos.remove(Integer.valueOf(i));
        lynxEventReporter.mAllExtraParams.remove(Integer.valueOf(i));
    }

    public static /* synthetic */ void lambda$removeGenericInfo$4(int i) {
        TraceEvent.beginSection("LynxEventReporter::removeGenericInfo");
        getInstance().mAllGenericInfos.remove(Integer.valueOf(i));
        TraceEvent.endSection("LynxEventReporter::removeGenericInfo");
    }

    public static void callRunnable(Object obj) {
        Object obj2;
        if (obj instanceof Runnable) {
            ((Runnable) obj).run();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("runnable[");
        if (obj == null) {
            obj2 = "null";
        } else {
            obj2 = obj.getClass();
        }
        sb.append(obj2);
        sb.append("] must be an instance of Runnable.");
        LLog.e("LynxEventReporter", StringBuilderCache.release(sb));
    }

    public static HashMap<String, Object> getGenericInfo(Integer num) {
        HashMap<String, Object> map = getInstance().mAllGenericInfos.get(num);
        if (map == null) {
            HashMap<String, Object> map2 = new HashMap<>();
            map2.put("lynx_sdk_version", LynxEnv.inst().getLynxVersion());
            getInstance().mAllGenericInfos.put(num, map2);
            return map2;
        }
        return map;
    }

    public static void removeGenericInfo(final int i) {
        if (i < 0) {
            return;
        }
        if (TraceEvent.isTracingStarted()) {
            HashMap map = new HashMap();
            map.put("instance_id", String.valueOf(i));
            TraceEvent.beginSection("LynxEventReporter::removeGenericInfo", map);
        }
        runOnReportThread(new Runnable() { // from class: X.1Eic
            @Override // java.lang.Runnable
            public final void run() {
                LynxEventReporter.lambda$removeGenericInfo$4(i);
            }
        });
        TraceEvent.endSection("LynxEventReporter::removeGenericInfo");
    }

    public static void runOnReportThread(Runnable runnable) {
        if (!getInstance().mIsNativeLibraryLoaded) {
            getInstance().mIsNativeLibraryLoaded = LynxEnv.inst().isNativeLibraryLoaded();
        }
        if (getInstance().mIsNativeLibraryLoaded) {
            getInstance().nativeRunOnReportThread(runnable);
        }
    }

    public static void moveExtraParams(final int i, final int i2) {
        if (i >= 0 && i2 >= 0) {
            runOnReportThread(new Runnable() { // from class: X.1Eie
                @Override // java.lang.Runnable
                public final void run() {
                    LynxEventReporter.lambda$moveExtraParams$6(i, i2);
                }
            });
        }
    }

    public static void putExtraParams(final Map<String, Object> map, final int i) {
        if (map != null && i >= 0) {
            runOnReportThread(new Runnable() { // from class: X.1EiY
                @Override // java.lang.Runnable
                public final void run() {
                    LynxEventReporter.lambda$putExtraParams$5(i, map);
                }
            });
        }
    }

    public static /* synthetic */ void lambda$updateGenericInfo$3(int i, Map map) {
        TraceEvent.beginSection("LynxEventReporter::updateGenericInfo");
        getGenericInfo(Integer.valueOf(i)).putAll(map);
        TraceEvent.endSection("LynxEventReporter::updateGenericInfo");
    }

    public static /* synthetic */ void lambda$moveExtraParams$6(int i, int i2) {
        LynxEventReporter lynxEventReporter = getInstance();
        HashMap<String, Object> map = lynxEventReporter.mAllExtraParams.get(Integer.valueOf(i));
        if (map != null) {
            HashMap<String, Object> map2 = lynxEventReporter.mAllExtraParams.get(Integer.valueOf(i2));
            if (map2 != null) {
                map2.putAll(map);
            } else {
                lynxEventReporter.mAllExtraParams.put(Integer.valueOf(i2), map);
            }
            lynxEventReporter.mAllExtraParams.remove(Integer.valueOf(i));
        }
    }

    public static /* synthetic */ void lambda$putExtraParams$5(int i, Map map) {
        LynxEventReporter lynxEventReporter = getInstance();
        HashMap<String, Object> map2 = lynxEventReporter.mAllExtraParams.get(Integer.valueOf(i));
        if (map2 == null) {
            lynxEventReporter.mAllExtraParams.put(Integer.valueOf(i), new HashMap<>(map));
        } else {
            map2.putAll(map);
        }
    }

    public static void updateGenericInfo(int i, ReadableMap readableMap) {
        if (TraceEvent.isTracingStarted()) {
            HashMap map = new HashMap();
            map.put("instance_id", String.valueOf(i));
            TraceEvent.beginSection("LynxEventReporter::updateGenericInfo", map);
        }
        getGenericInfo(Integer.valueOf(i)).putAll(readableMap.asHashMap());
        TraceEvent.endSection("LynxEventReporter::updateGenericInfo");
    }

    public static void updateGenericInfo(final Map<String, Object> map, final int i) {
        if (map != null && !map.isEmpty() && i >= 0) {
            if (TraceEvent.isTracingStarted()) {
                HashMap map2 = new HashMap();
                map2.put("instance_id", String.valueOf(i));
                for (Map.Entry<String, Object> entry : map.entrySet()) {
                    map2.put(entry.getKey(), entry.getValue().toString());
                }
                TraceEvent.beginSection("LynxEventReporter::updateGenericInfo", map2);
            }
            runOnReportThread(new Runnable() { // from class: X.1EiX
                @Override // java.lang.Runnable
                public final void run() {
                    LynxEventReporter.lambda$updateGenericInfo$3(i, map);
                }
            });
            TraceEvent.endSection("LynxEventReporter::updateGenericInfo");
        }
    }

    public static /* synthetic */ void lambda$onEvent$0(int i, String str, Map map) {
        getInstance().handleEvent(i, str, map);
    }

    public static /* synthetic */ void lambda$onEvent$1(PropsBuilder propsBuilder, int i, String str) {
        Map<String, Object> mapBuild;
        if (propsBuilder != null) {
            mapBuild = propsBuilder.build();
        } else {
            mapBuild = null;
        }
        if (i < 0 && mapBuild == null) {
            return;
        }
        getInstance().handleEvent(i, str, mapBuild);
    }

    public static /* synthetic */ void lambda$updateGenericInfo$2(int i, String str, Object obj) {
        TraceEvent.beginSection("LynxEventReporter::updateGenericInfo");
        getGenericInfo(Integer.valueOf(i)).put(str, obj);
        TraceEvent.endSection("LynxEventReporter::updateGenericInfo");
    }

    public static void onEvent(final String str, final Map<String, Object> map, final int i) {
        if (str != null) {
            if (i < 0 && map == null) {
                return;
            }
            if (TraceEvent.isTracingStarted()) {
                HashMap map2 = new HashMap();
                map2.put("event_name", str);
                map2.put("instance_id", String.valueOf(i));
                TraceEvent.beginSection("LynxEventReporter::OnEvent", map2);
            }
            runOnReportThread(new Runnable() { // from class: X.1Eia
                @Override // java.lang.Runnable
                public final void run() {
                    LynxEventReporter.lambda$onEvent$0(i, str, map);
                }
            });
            TraceEvent.endSection("LynxEventReporter::OnEvent");
        }
    }

    public static void updateGenericInfo(final String str, final Object obj, final int i) {
        if (str != null && obj != null && i >= 0) {
            if (TraceEvent.isTracingStarted()) {
                HashMap map = new HashMap();
                map.put("key", str);
                map.put("instance_id", String.valueOf(i));
                map.put("value", obj.toString());
                TraceEvent.beginSection("LynxEventReporter::updateGenericInfo", map);
            }
            runOnReportThread(new Runnable() { // from class: X.1Eib
                @Override // java.lang.Runnable
                public final void run() {
                    LynxEventReporter.lambda$updateGenericInfo$2(i, str, obj);
                }
            });
            TraceEvent.endSection("LynxEventReporter::updateGenericInfo");
        }
    }

    public static void onEvent(final String str, final int i, final PropsBuilder propsBuilder) {
        if (str != null) {
            if (i < 0 && propsBuilder == null) {
                return;
            }
            if (TraceEvent.isTracingStarted()) {
                HashMap map = new HashMap();
                map.put("event_name", str);
                map.put("instance_id", String.valueOf(i));
                TraceEvent.beginSection("LynxEventReporter::OnEvent", map);
            }
            runOnReportThread(new Runnable() { // from class: X.1EiZ
                @Override // java.lang.Runnable
                public final void run() {
                    LynxEventReporter.lambda$onEvent$1(propsBuilder, i, str);
                }
            });
            TraceEvent.endSection("LynxEventReporter::OnEvent");
        }
    }

    private void handleEvent(int i, String str, Map<String, Object> map) {
        Map<String, ? extends Object> mapUnmodifiableMap;
        if (TraceEvent.isTracingStarted()) {
            HashMap map2 = new HashMap();
            map2.put("instance_id", String.valueOf(i));
            map2.put("event_name", str);
            TraceEvent.beginSection("LynxEventReporter::handleEvent", map2);
        }
        LynxServiceCenter.inst().getService(ILynxEventReporterService.class);
        if (str == null) {
            LLog.e("LynxEventReporter", "event name is null.");
            TraceEvent.endSection("LynxEventReporter::handleEvent");
            return;
        }
        HashMap map3 = new HashMap();
        HashMap<String, Object> map4 = this.mAllGenericInfos.get(Integer.valueOf(i));
        if (map4 != null) {
            map3.putAll(map4);
        }
        if (map != null) {
            map3.putAll(map);
        }
        Map<String, ? extends Object> mapUnmodifiableMap2 = Collections.unmodifiableMap(map3);
        HashMap<String, Object> map5 = this.mAllExtraParams.get(Integer.valueOf(i));
        if (map5 != null) {
            mapUnmodifiableMap = Collections.unmodifiableMap(map5);
        } else {
            mapUnmodifiableMap = null;
        }
        Iterator<ILynxEventReportObserver> it = this.mObserverList.iterator();
        while (it.hasNext()) {
            it.next().onReportEvent(str, i, mapUnmodifiableMap2, mapUnmodifiableMap);
        }
        TraceEvent.endSection("LynxEventReporter::handleEvent");
    }

    public static void onEvent(int i, String str, ReadableMap readableMap) {
        if (TraceEvent.isTracingStarted()) {
            HashMap map = new HashMap();
            map.put("instance_id", String.valueOf(i));
            map.put("event_name", str);
            TraceEvent.beginSection("LynxEventReporter::OnEvent", map);
        }
        getInstance().handleEvent(i, str, readableMap.asHashMap());
        TraceEvent.endSection("LynxEventReporter::OnEvent");
    }
}
