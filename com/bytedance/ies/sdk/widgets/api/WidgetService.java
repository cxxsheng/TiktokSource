package com.bytedance.ies.sdk.widgets.api;

import android.text.TextUtils;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.perf.WidgetCostModule;
import com.bytedance.ies.sdk.widgets.perf.WidgetPerfManager;
import com.bytedance.ies.sdk.widgets.priority.GroupSchedule;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes46.dex */
public class WidgetService implements IWidgetService {
    public Map<String, IWidgetLoader> creatorMap = new HashMap();
    public Map<Integer, Long> levelTimestamp = new HashMap();
    public IWidgetService service;

    public static class WidgetReporterHolder {
        public static final WidgetService reporter = new WidgetService();
    }

    public void onOrientationChange(int i) {
    }

    public void onRoomBackground() {
    }

    public void onRoomPrepare() {
    }

    public static WidgetService getInstance() {
        return WidgetReporterHolder.reporter;
    }

    public IWidgetService getService() {
        return this.service;
    }

    @Override // com.bytedance.ies.sdk.widgets.api.IWidgetService
    public boolean enableFrameLoad() {
        if (getService() != null) {
            return getService().enableFrameLoad();
        }
        return false;
    }

    @Override // com.bytedance.ies.sdk.widgets.api.IWidgetService
    public float getFrameRatio() {
        if (getService() != null) {
            return getService().getFrameRatio();
        }
        return 1.0f;
    }

    @Override // com.bytedance.ies.sdk.widgets.api.IWidgetService
    public boolean isNewPriority() {
        if (getService() != null) {
            return getService().isNewPriority();
        }
        return false;
    }

    public void register(IWidgetService iWidgetService) {
        this.service = iWidgetService;
    }

    public void onStopRoom(Map<String, Object> map) {
        WidgetPerfManager.getInstance().onStopRoom(map);
    }

    public boolean isLayerLoaded(String str) {
        return GroupSchedule.getInstance().isLayerLoaded(str);
    }

    public void onRoomEnter(Map<String, Object> map) {
        GroupSchedule.getInstance().onRoomEnter(getRoomScene(map));
    }

    public void onRoomExit(Map<String, Object> map) {
        GroupSchedule.getInstance().onRoomExit(getRoomScene(map));
    }

    public void onRoomPreload(Map<String, Object> map) {
        GroupSchedule.getInstance().onRoomPreload(getRoomScene(map));
    }

    public void onStartRoom(Map<String, Object> map) {
        WidgetPerfManager.getInstance().onStartRoom(map);
        GroupSchedule.getInstance().onStartRoom();
    }

    @Override // com.bytedance.ies.sdk.widgets.api.IWidgetService
    public Map<String, String> getLogCommonParams(Map<String, WidgetCostModule> map) {
        if (getService() != null) {
            return getService().getLogCommonParams(map);
        }
        return null;
    }

    @Override // com.bytedance.ies.sdk.widgets.api.IWidgetService
    public String getUserType(boolean z) {
        if (getService() != null) {
            return getService().getUserType(z);
        }
        return null;
    }

    public IWidgetLoader getWidgetLoader(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return this.creatorMap.get(str);
    }

    @Override // com.bytedance.ies.sdk.widgets.api.IWidgetService
    public String getRoomScene(Widget widget) {
        if (getService() != null) {
            String roomScene = getService().getRoomScene(widget);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRoomScene by widget: ");
            sb.append(roomScene);
            aLogI("【widget】", StringBuilderCache.release(sb));
            return roomScene;
        }
        return null;
    }

    public void onWidgetLoadStart(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWidgetLoadStart: ");
        sb.append(i);
        aLogI("【widget】", StringBuilderCache.release(sb));
        this.levelTimestamp.put(Integer.valueOf(i), Long.valueOf(System.currentTimeMillis()));
        GroupSchedule.getInstance().onWidgetLoadStart(i);
    }

    @Override // com.bytedance.ies.sdk.widgets.api.IWidgetService
    public String getRoomScene(Map<String, Object> map) {
        if (getService() != null) {
            String roomScene = getService().getRoomScene(map);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getRoomScene by params: ");
            sb.append(roomScene);
            aLogI("【widget】", StringBuilderCache.release(sb));
            return roomScene;
        }
        return null;
    }

    public void onWidgetLoadEnd(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWidgetLoadEnd: ");
        sb.append(i);
        aLogI("【widget】", StringBuilderCache.release(sb));
        if (this.levelTimestamp.containsKey(Integer.valueOf(i))) {
            Long lRemove = this.levelTimestamp.remove(Integer.valueOf(i));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onWidgetLoadEnd cost: ");
            sb2.append(System.currentTimeMillis() - lRemove.longValue());
            aLogI("【widget】", StringBuilderCache.release(sb2));
        }
        WidgetPerfManager.getInstance().onWidgetLoaded(i);
        GroupSchedule.getInstance().onWidgetLoadEnd(i);
    }

    @Override // com.bytedance.ies.sdk.widgets.api.IWidgetService
    public void aLogI(String str, String str2) {
        if (getService() != null) {
            getService().aLogI(str, str2);
        }
    }

    public void registerWidgetLoader(String str, IWidgetLoader iWidgetLoader) {
        if (!TextUtils.isEmpty(str) && iWidgetLoader != null) {
            this.creatorMap.put(str, iWidgetLoader);
        }
    }

    public void registerWidgetLoader(Collection<String> collection, IWidgetLoader iWidgetLoader) {
        if (collection != null && !collection.isEmpty() && iWidgetLoader != null) {
            Iterator<String> it = collection.iterator();
            while (it.hasNext()) {
                this.creatorMap.put(it.next(), iWidgetLoader);
            }
        }
    }

    @Override // com.bytedance.ies.sdk.widgets.api.IWidgetService
    public void sendLog(String str, Map<String, String> map, Object... objArr) {
        if (getService() != null) {
            getService().sendLog(str, map, objArr);
        }
    }
}
