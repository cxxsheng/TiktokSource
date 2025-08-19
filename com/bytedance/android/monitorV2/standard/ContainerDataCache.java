package com.bytedance.android.monitorV2.standard;

import X.InterfaceC1563840qgl;
import android.app.Application;
import android.content.SharedPreferences;
import android.view.View;
import com.bytedance.android.monitorV2.constant.MonitorGlobalSp;
import com.bytedance.android.monitorV2.entity.ContainerBase;
import com.bytedance.android.monitorV2.entity.ContainerInfo;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.apm.ApmContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class ContainerDataCache {
    public static final ContainerDataCache INSTANCE = new ContainerDataCache();
    public static final Map<String, ConcurrentHashMap<String, Object>> containerBaseMap;
    public static final Map<String, JSONObject> containerContextMap;
    public static final Map<String, ContainerType> containerIdViewMap;
    public static final Map<String, ConcurrentHashMap<String, Object>> containerInfoMap;
    public static final WeakHashMap<View, InterfaceC1563840qgl> pendingIdQueries;

    static {
        Map<String, ConcurrentHashMap<String, Object>> mapSynchronizedMap = Collections.synchronizedMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap, "synchronizedMap(ConcurrentHashMap())");
        containerBaseMap = mapSynchronizedMap;
        Map<String, ConcurrentHashMap<String, Object>> mapSynchronizedMap2 = Collections.synchronizedMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap2, "synchronizedMap(ConcurrentHashMap())");
        containerInfoMap = mapSynchronizedMap2;
        Map<String, JSONObject> mapSynchronizedMap3 = Collections.synchronizedMap(new ConcurrentHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap3, "synchronizedMap(ConcurrentHashMap())");
        containerContextMap = mapSynchronizedMap3;
        Map<String, ContainerType> mapSynchronizedMap4 = Collections.synchronizedMap(new LinkedHashMap());
        Intrinsics.checkNotNullExpressionValue(mapSynchronizedMap4, "synchronizedMap(LinkedHashMap())");
        containerIdViewMap = mapSynchronizedMap4;
        pendingIdQueries = new WeakHashMap<>();
    }

    public final ContainerType getAttachedView(String monitorId) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        return containerIdViewMap.get(monitorId);
    }

    public final Map<String, Object> getContainerBase(String monitorId) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        return ensureContainerBase(monitorId);
    }

    public final Map<String, Object> getContainerInfo(String monitorId) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        return ensureContainerInfo(monitorId);
    }

    public final void clearDataById(String monitorId) {
        View container;
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        containerBaseMap.remove(monitorId);
        containerInfoMap.remove(monitorId);
        WeakHashMap<View, InterfaceC1563840qgl> weakHashMap = pendingIdQueries;
        ContainerType containerType = containerIdViewMap.get(monitorId);
        if (containerType != null) {
            container = containerType.getContainer();
        } else {
            container = null;
        }
        weakHashMap.remove(container);
        containerContextMap.remove(monitorId);
    }

    public final ConcurrentHashMap<String, Object> ensureContainerBase(String monitorId) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Map<String, ConcurrentHashMap<String, Object>> map = containerBaseMap;
        if (map.get(monitorId) == null) {
            ConcurrentHashMap<String, Object> concurrentHashMap = new ConcurrentHashMap<>();
            concurrentHashMap.put("context", INSTANCE.ensureContainerContext(monitorId));
            concurrentHashMap.put("version", "9.2.0");
            map.put(monitorId, concurrentHashMap);
        }
        ConcurrentHashMap<String, Object> concurrentHashMap2 = map.get(monitorId);
        if (concurrentHashMap2 == null) {
            return new ConcurrentHashMap<>();
        }
        return concurrentHashMap2;
    }

    public final ConcurrentHashMap<String, Object> ensureContainerInfo(String monitorId) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Map<String, ConcurrentHashMap<String, Object>> map = containerInfoMap;
        if (map.get(monitorId) == null) {
            map.put(monitorId, new ConcurrentHashMap<>());
        }
        ConcurrentHashMap<String, Object> concurrentHashMap = map.get(monitorId);
        if (concurrentHashMap == null) {
            return new ConcurrentHashMap<>();
        }
        return concurrentHashMap;
    }

    public final ContainerBase getContainerBaseByView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        Iterator<T> it = getAttachedMonitorId(view).iterator();
        while (it.hasNext()) {
            copyOnWriteArrayList.add(INSTANCE.getContainerBase((String) it.next()));
        }
        return new ContainerBase((CopyOnWriteArrayList<Map<String, Object>>) copyOnWriteArrayList);
    }

    public final ContainerInfo getContainerInfoByView(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        Iterator<T> it = getAttachedMonitorId(view).iterator();
        while (it.hasNext()) {
            copyOnWriteArrayList.add(INSTANCE.getContainerInfo((String) it.next()));
        }
        return new ContainerInfo((CopyOnWriteArrayList<Map<String, Object>>) copyOnWriteArrayList);
    }

    public final List<String> getAttachedMonitorId(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        ArrayList arrayList = new ArrayList();
        Map<String, ContainerType> map = containerIdViewMap;
        synchronized (map) {
            for (Map.Entry<String, ContainerType> entry : map.entrySet()) {
                View container = entry.getValue().getContainer();
                boolean z = false;
                if (container != null && container.equals(view)) {
                    z = true;
                }
                if (z) {
                    arrayList.add(entry.getKey());
                }
            }
        }
        return arrayList;
    }

    private final JSONObject ensureContainerContext(String str) throws JSONException {
        boolean z;
        String str2;
        SharedPreferences sharedPreferencesLIZJ;
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutBoolean;
        SharedPreferences sharedPreferencesLIZJ2;
        Map<String, JSONObject> map = containerContextMap;
        if (map.get(str) == null) {
            JSONObject jSONObject = new JSONObject();
            Lazy lazy = MonitorGlobalSp.LIZ;
            Application application = MonitorGlobalSp.LIZJ;
            if (application != null && (sharedPreferencesLIZJ2 = MonitorGlobalSp.LIZJ()) != null) {
                z = sharedPreferencesLIZJ2.getBoolean("monitor_is_reinstall", false);
            } else {
                z = false;
            }
            if (!z && application != null && (sharedPreferencesLIZJ = MonitorGlobalSp.LIZJ()) != null && (editorEdit = sharedPreferencesLIZJ.edit()) != null && (editorPutBoolean = editorEdit.putBoolean("monitor_is_reinstall", true)) != null) {
                editorPutBoolean.apply();
            }
            jSONObject.put("is_reinstall", !z);
            long seconds = TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis() - ApmContext.getInitTimeStamp());
            if (0 <= seconds && seconds < 3) {
                str2 = "0";
            } else if (3 <= seconds && seconds < 5) {
                str2 = ProfileManager.VERSION;
            } else if (5 <= seconds && seconds < 10) {
                str2 = "2";
            } else if (10 <= seconds && seconds < 30) {
                str2 = "3";
            } else if (30 <= seconds && seconds < 60) {
                str2 = "4";
            } else {
                str2 = "5";
            }
            jSONObject.put("app_runtime", str2);
            map.put(str, jSONObject);
        }
        JSONObject jSONObject2 = map.get(str);
        if (jSONObject2 == null) {
            return new JSONObject();
        }
        return jSONObject2;
    }

    public final void attach(String monitorId, ContainerType ct) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(ct, "ct");
        containerIdViewMap.put(monitorId, ct);
        try {
            WeakHashMap<View, InterfaceC1563840qgl> weakHashMap = pendingIdQueries;
            InterfaceC1563840qgl interfaceC1563840qgl = weakHashMap.get(ct.getContainer());
            if (interfaceC1563840qgl != null) {
                interfaceC1563840qgl.LIZ(monitorId);
            }
            weakHashMap.remove(ct.getContainer());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.mon1.sta7.con93", "att", "java/lang/Throwable", ProfileManager.VERSION);
            ExceptionUtil.handleException(th);
        }
    }

    public final void getAttachedMonitorIdAsync(View view, InterfaceC1563840qgl callback) {
        boolean z;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(callback, "callback");
        Map<String, ContainerType> map = containerIdViewMap;
        synchronized (map) {
            z = false;
            for (Map.Entry<String, ContainerType> entry : map.entrySet()) {
                String key = entry.getKey();
                View container = entry.getValue().getContainer();
                if (container != null && container.equals(view)) {
                    callback.LIZ(key);
                    z = true;
                }
            }
        }
        if (!z) {
            pendingIdQueries.put(view, callback);
        }
    }

    public final void putContainerBase(String monitorId, String field, Object value) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        ensureContainerBase(monitorId).put(field, value);
    }

    public final void putContainerContext(String monitorId, String field, Object value) throws JSONException {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        JsonUtils.safePut(ensureContainerContext(monitorId), field, value);
    }

    public final void putContainerInfo(String monitorId, String field, Object value) {
        Intrinsics.checkNotNullParameter(monitorId, "monitorId");
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(value, "value");
        ensureContainerInfo(monitorId).put(field, value);
    }

    public final String getInfoField(String str, View view, String field) {
        boolean z;
        Intrinsics.checkNotNullParameter(field, "field");
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Object obj = getContainerInfo(str).get(field);
            if (!(obj instanceof String)) {
                return null;
            }
            return (String) obj;
        }
        if (view == null) {
            return null;
        }
        Object obj2 = INSTANCE.getContainerInfoByView(view).toSingleMap().get(field);
        if (!(obj2 instanceof String)) {
            return null;
        }
        return (String) obj2;
    }
}
