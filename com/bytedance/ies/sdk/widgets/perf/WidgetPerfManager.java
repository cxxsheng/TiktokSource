package com.bytedance.ies.sdk.widgets.perf;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.api.WidgetService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class WidgetPerfManager {
    public int coldFirst;
    public final List<String> duplicateWidget;
    public boolean isAnchor;
    public long load_duration;
    public long other_duration;
    public long p0_duration;
    public long p1_duration;
    public long p2_duration;
    public boolean reported;
    public long startRoomTime;
    public int widgetLoadLevel;
    public final Map<String, WidgetCostModule> widgetMap;

    public static class WidgetPerfManagerHolder {
        public static final WidgetPerfManager instance = new WidgetPerfManager();
    }

    public void onStopRoom(Map<String, Object> map) {
    }

    public static WidgetPerfManager getInstance() {
        return WidgetPerfManagerHolder.instance;
    }

    public Map<String, WidgetCostModule> getWidgetMap() {
        return this.widgetMap;
    }

    public WidgetPerfManager() {
        this.widgetLoadLevel = -1;
        this.startRoomTime = -1L;
        this.widgetMap = new LinkedHashMap();
        this.duplicateWidget = new ArrayList();
    }

    public void report() throws JSONException {
        if (this.widgetMap.isEmpty()) {
            return;
        }
        try {
            Map<String, String> logCommonParams = WidgetService.getInstance().getLogCommonParams(this.widgetMap);
            JSONArray jSONArray = new JSONArray();
            int i = 0;
            int i2 = 0;
            int i3 = 0;
            int i4 = 0;
            for (Map.Entry<String, WidgetCostModule> entry : this.widgetMap.entrySet()) {
                String key = entry.getKey();
                WidgetCostModule value = entry.getValue();
                int i5 = value.level;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 != 2) {
                            if (i5 == 3) {
                                i4++;
                            }
                        } else {
                            i3++;
                        }
                    } else {
                        i2++;
                    }
                } else {
                    i++;
                }
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("widget_name", key);
                jSONObject.put("index", value.index);
                jSONObject.put("load_offset", value.getLoadOffset(this.startRoomTime));
                jSONObject.put("load_time", value.getLoadDuration());
                jSONObject.put("inflate_time", value.getInflateDuration());
                jSONObject.put("continue_load_time", value.getContinueLoadDuration());
                jSONObject.put("total", value.getTotal());
                jSONObject.put("is_async", value.isAsync);
                jSONObject.put("is_recycle", value.isRecycle);
                jSONObject.put("has_ui", value.hasUI);
                jSONObject.put("level", value.level);
                jSONArray.put(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            }
            HashMap map = new HashMap();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("");
            map.put("p0_count", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.p0_duration);
            sb2.append("");
            map.put("p0_duration", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(i2);
            sb3.append("");
            map.put("p1_count", StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(this.p1_duration);
            sb4.append("");
            map.put("p1_duration", StringBuilderCache.release(sb4));
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append(i3);
            sb5.append("");
            map.put("p2_count", StringBuilderCache.release(sb5));
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append(this.p2_duration);
            sb6.append("");
            map.put("p2_duration", StringBuilderCache.release(sb6));
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append(i4);
            sb7.append("");
            map.put("other_count", StringBuilderCache.release(sb7));
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append(this.other_duration);
            sb8.append("");
            map.put("other_duration", StringBuilderCache.release(sb8));
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append(this.widgetMap.size());
            sb9.append("");
            map.put("load_count", StringBuilderCache.release(sb9));
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append(this.load_duration);
            sb10.append("");
            map.put("load_duration", StringBuilderCache.release(sb10));
            map.put("widget_list", jSONArray.toString());
            map.put("is_cold_first", String.valueOf(this.coldFirst));
            map.put("widget_load_level", String.valueOf(this.widgetLoadLevel));
            map.put("user_type", WidgetService.getInstance().getUserType(this.isAnchor));
            if (logCommonParams != null && logCommonParams.containsKey("action_type")) {
                map.put("action_type", logCommonParams.get("action_type"));
            }
            WidgetService.getInstance().sendLog("livesdk_widget_performance", map, new Object[0]);
            this.widgetMap.clear();
            this.reported = true;
            this.coldFirst = 0;
            this.widgetLoadLevel = -1;
            this.p0_duration = 0L;
            this.p1_duration = 0L;
            this.p2_duration = 0L;
            this.other_duration = 0L;
            this.load_duration = 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.sd.wid.per1.WidgetPerfManager", "r", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public void setIsAnchor(boolean z) {
        this.isAnchor = z;
    }

    public WidgetCostModule getWidgetCostModule(Widget widget) {
        if (widget == null) {
            return null;
        }
        return this.widgetMap.get(widget.getClass().getSimpleName());
    }

    public float getWidgetLoadOffset(Widget widget) {
        WidgetCostModule widgetCostModule;
        if (widget == null || (widgetCostModule = this.widgetMap.get(widget.getClass().getSimpleName())) == null) {
            return -1.0f;
        }
        return widgetCostModule.onLoadStart - this.startRoomTime;
    }

    public Map<String, WidgetCostModule> getWidgetLoadTrace(Widget widget) {
        if (widget == null) {
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, WidgetCostModule> entry : this.widgetMap.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue());
            if (TextUtils.equals(entry.getKey(), widget.getClass().getSimpleName())) {
                break;
            }
        }
        return linkedHashMap;
    }

    public void onStartRoom(Map<String, Object> map) throws JSONException {
        LinkedHashMap linkedHashMap;
        if (this.startRoomTime == -1) {
            linkedHashMap = new LinkedHashMap(this.widgetMap);
            this.widgetMap.clear();
            this.coldFirst = 1;
        } else {
            linkedHashMap = null;
        }
        this.startRoomTime = System.currentTimeMillis();
        if (!this.reported) {
            report();
        }
        if (linkedHashMap != null) {
            this.widgetMap.putAll(linkedHashMap);
        }
        this.reported = false;
        this.widgetLoadLevel = -1;
    }

    public void onWidgetLoaded(int i) throws JSONException {
        this.widgetLoadLevel = i;
        if (i == 0) {
            this.p0_duration = System.currentTimeMillis() - this.startRoomTime;
            return;
        }
        if (i == 1) {
            this.p1_duration = (System.currentTimeMillis() - this.startRoomTime) - this.p0_duration;
            return;
        }
        if (i == 2) {
            this.p2_duration = ((System.currentTimeMillis() - this.startRoomTime) - this.p0_duration) - this.p1_duration;
            return;
        }
        if (i != 3) {
            return;
        }
        this.other_duration = (((System.currentTimeMillis() - this.startRoomTime) - this.p0_duration) - this.p1_duration) - this.p2_duration;
        this.load_duration = System.currentTimeMillis() - this.startRoomTime;
        if (this.reported) {
            return;
        }
        report();
    }

    public void onPerfEnd(Widget widget, String str) {
        if (this.reported) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String simpleName = widget.getClass().getSimpleName();
        WidgetCostModule widgetCostModule = this.widgetMap.get(simpleName);
        if (this.duplicateWidget.contains(simpleName)) {
            return;
        }
        if (widgetCostModule == null) {
            widgetCostModule = new WidgetCostModule();
            this.widgetMap.put(simpleName, widgetCostModule);
        }
        if (TextUtils.equals(str, "onLoad")) {
            widgetCostModule.onLoadEnd = jCurrentTimeMillis;
            return;
        }
        if (TextUtils.equals(str, "inflate")) {
            widgetCostModule.onInflateEnd = jCurrentTimeMillis;
            return;
        }
        if (TextUtils.equals(str, "onContinueLoad")) {
            widgetCostModule.onContinueLoadEnd = jCurrentTimeMillis;
            return;
        }
        if (TextUtils.equals(str, "onCreate")) {
            widgetCostModule.onCreateEnd = jCurrentTimeMillis;
        } else if (TextUtils.equals(str, "onStart")) {
            widgetCostModule.onStartEnd = jCurrentTimeMillis;
        } else {
            if (!TextUtils.equals(str, "onResume")) {
                return;
            }
            widgetCostModule.onResumeEnd = jCurrentTimeMillis;
        }
    }

    public void onPerfStart(Widget widget, String str) {
        if (this.reported) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        String simpleName = widget.getClass().getSimpleName();
        WidgetCostModule widgetCostModule = this.widgetMap.get(simpleName);
        if (TextUtils.equals(str, "onLoad") && widgetCostModule != null) {
            this.duplicateWidget.add(simpleName);
            return;
        }
        if (this.duplicateWidget.contains(simpleName)) {
            return;
        }
        if (widgetCostModule == null) {
            widgetCostModule = new WidgetCostModule();
            widgetCostModule.onLoadStart = jCurrentTimeMillis;
            widgetCostModule.index = this.widgetMap.size();
            widgetCostModule.isAsync = widget.getStatusAsync();
            widgetCostModule.isRecycle = widget.getStatusRecycle();
            widgetCostModule.hasUI = widget.getStatusHasUI();
            this.widgetMap.put(simpleName, widgetCostModule);
        }
        if (TextUtils.equals(str, "onLoad")) {
            widgetCostModule.onLoadStart = jCurrentTimeMillis;
            return;
        }
        if (TextUtils.equals(str, "inflate")) {
            widgetCostModule.onInflateStart = jCurrentTimeMillis;
            return;
        }
        if (TextUtils.equals(str, "onContinueLoad")) {
            widgetCostModule.onContinueLoadStart = jCurrentTimeMillis;
            widgetCostModule.level = this.widgetLoadLevel + 1;
        } else if (TextUtils.equals(str, "onCreate")) {
            widgetCostModule.onCreateStart = jCurrentTimeMillis;
        } else if (TextUtils.equals(str, "onStart")) {
            widgetCostModule.onStartStart = jCurrentTimeMillis;
        } else {
            if (!TextUtils.equals(str, "onResume")) {
                return;
            }
            widgetCostModule.onResumeStart = jCurrentTimeMillis;
        }
    }
}
