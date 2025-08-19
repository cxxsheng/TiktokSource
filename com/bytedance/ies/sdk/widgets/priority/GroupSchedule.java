package com.bytedance.ies.sdk.widgets.priority;

import android.text.TextUtils;
import android.view.Choreographer;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.api.IWidgetLoader;
import com.bytedance.ies.sdk.widgets.api.WidgetService;
import com.bytedance.ies.sdk.widgets.priority.PriorityModule;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes46.dex */
public class GroupSchedule {
    public List<String> continueLoadList;
    public int currentLoadLevel;
    public PriorityModule.WidgetScene currentScene;
    public Choreographer.FrameCallback frameCallback;
    public long lastFrameTimeStamp;
    public Map<String, String> loadedTetrisList;
    public Map<String, Object> loadedWidgetList;
    public Map<String, ILoadTask<?>> pendingFrameList;
    public Map<Integer, Map<String, ILoadTask<?>>> pendingLoadList;
    public boolean splitFrame;

    public static class GroupScheduleHolder {
        public static final GroupSchedule instance = new GroupSchedule();
    }

    public void onStartRoom() {
    }

    public static GroupSchedule getInstance() {
        return GroupScheduleHolder.instance;
    }

    private boolean enableFrameLoad() {
        return WidgetService.getInstance().enableFrameLoad();
    }

    private boolean usePriority() {
        if (WidgetService.getInstance().isNewPriority() && this.currentScene != null) {
            return true;
        }
        return false;
    }

    public GroupSchedule() {
        this.loadedWidgetList = new LinkedHashMap();
        this.loadedTetrisList = new LinkedHashMap();
        this.pendingLoadList = new LinkedHashMap();
        this.pendingFrameList = new LinkedHashMap();
        this.continueLoadList = new ArrayList();
    }

    private void clearData() {
        this.loadedWidgetList.clear();
        this.loadedTetrisList.clear();
        this.pendingLoadList.clear();
        this.pendingFrameList.clear();
        this.continueLoadList.clear();
        this.frameCallback = null;
        this.lastFrameTimeStamp = 0L;
    }

    private void initFrameCallback() {
        if (usePriority() && enableFrameLoad()) {
            aLogI("【widget】", "initFrameCallback");
            this.frameCallback = new Choreographer.FrameCallback() { // from class: com.bytedance.ies.sdk.widgets.priority.GroupSchedule.1
                @Override // android.view.Choreographer.FrameCallback
                public void doFrame(long j) {
                    GroupSchedule groupSchedule = GroupSchedule.this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("FrameCallback doFrame: ");
                    sb.append((System.nanoTime() - GroupSchedule.this.lastFrameTimeStamp) / 1000000.0f);
                    sb.append("ms size:");
                    sb.append(GroupSchedule.this.pendingFrameList.size());
                    groupSchedule.aLogI("【widget】", StringBuilderCache.release(sb));
                    GroupSchedule.this.lastFrameTimeStamp = System.nanoTime();
                    if (GroupSchedule.this.pendingFrameList.size() != 0) {
                        ArrayList arrayList = new ArrayList();
                        for (Map.Entry<String, ILoadTask<?>> entry : GroupSchedule.this.pendingFrameList.entrySet()) {
                            String key = entry.getKey();
                            ILoadTask<?> value = entry.getValue();
                            GroupSchedule groupSchedule2 = GroupSchedule.this;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("load pendingFrameList widgetTag:");
                            sb2.append(key);
                            groupSchedule2.aLogI("【widget】", StringBuilderCache.release(sb2));
                            GroupSchedule.this.loadedWidgetList.put(key, value.run());
                            arrayList.add(key);
                            if (GroupSchedule.this.isDropFrame()) {
                                break;
                            }
                        }
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            GroupSchedule.this.pendingFrameList.remove(it.next());
                        }
                    }
                    GroupSchedule groupSchedule3 = GroupSchedule.this;
                    if (groupSchedule3.currentLoadLevel != 4 && groupSchedule3.frameCallback != null) {
                        Choreographer.getInstance().postFrameCallback(GroupSchedule.this.frameCallback);
                    }
                }
            };
            Choreographer.getInstance().postFrameCallback(this.frameCallback);
            return;
        }
        aLogI("【widget】", "enableFrameLoad not enable");
    }

    public boolean isDropFrame() {
        boolean z = false;
        if (this.currentLoadLevel == 4) {
            return false;
        }
        if (this.lastFrameTimeStamp <= 0) {
            this.lastFrameTimeStamp = System.nanoTime();
            aLogI("【widget】", "isDropFrame skip: false first frame");
            return false;
        }
        long jNanoTime = System.nanoTime();
        float f = (jNanoTime - this.lastFrameTimeStamp) / 1000000.0f;
        if (f > WidgetService.getInstance().getFrameRatio() * 16.6f) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isDropFrame skip: ");
        sb.append(z);
        sb.append(" frameGap:");
        sb.append(f);
        sb.append(" currentLoadTimeStamp:");
        sb.append(jNanoTime);
        sb.append(" lastFrameTimeStamp:");
        sb.append(this.lastFrameTimeStamp);
        aLogI("【widget】", StringBuilderCache.release(sb));
        return z;
    }

    public void onRoomEnter(String str) {
        initScene(str);
    }

    public void onRoomExit(String str) {
        exitRoom(str);
    }

    public void onRoomPreload(String str) {
        initScene(str);
    }

    public boolean isLayerLoaded(String str) {
        return this.loadedTetrisList.containsKey(str);
    }

    private void exitRoom(String str) {
        if (this.frameCallback != null) {
            Choreographer.getInstance().removeFrameCallback(this.frameCallback);
        }
        clearData();
        this.splitFrame = false;
        this.currentScene = null;
        this.currentLoadLevel = -1;
    }

    public String getWidgetTagName(String str) {
        if (str == null) {
            return null;
        }
        String[] strArrSplit = str.split("@");
        if (strArrSplit.length != 2) {
            return null;
        }
        return strArrSplit[0];
    }

    private void initScene(String str) {
        PriorityModule priorityModule;
        String str2;
        if (TextUtils.isEmpty(str) || (priorityModule = PriorityManager.getInstance().getPriorityModule()) == null) {
            return;
        }
        this.splitFrame = priorityModule.splitFrame;
        this.currentScene = priorityModule.getScene(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initScene currentScene:");
        PriorityModule.WidgetScene widgetScene = this.currentScene;
        if (widgetScene == null) {
            str2 = "";
        } else {
            str2 = widgetScene.sceneName;
        }
        sb.append(str2);
        aLogI("【widget】", StringBuilderCache.release(sb));
    }

    private boolean isPendingFrameLoad(String str) {
        Iterator<String> it = this.pendingFrameList.keySet().iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(getWidgetTagName(it.next()), str)) {
                return true;
            }
        }
        return false;
    }

    private boolean isWidgetLoaded(String str) {
        Iterator<String> it = this.loadedWidgetList.keySet().iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(getWidgetTagName(it.next()), str)) {
                return true;
            }
        }
        return false;
    }

    public void onWidgetLoadEnd(int i) {
        if (i == 3) {
            this.currentLoadLevel = 4;
            if (this.frameCallback != null) {
                if (this.pendingFrameList.size() == 0) {
                    Choreographer.getInstance().removeFrameCallback(this.frameCallback);
                }
            } else {
                aLogI("【widget】", "onWidgetLoadEnd frameCallback == null");
            }
            this.frameCallback = null;
        }
    }

    public void onWidgetLoadStart(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onWidgetLoadStart level: ");
        sb.append(i);
        aLogI("【widget】", StringBuilderCache.release(sb));
        this.currentLoadLevel = i;
        if (!usePriority()) {
            return;
        }
        if (i == 0) {
            clearData();
            loadWidgets("p0");
            initFrameCallback();
        } else if (i == 1) {
            loadWidgets("p1");
        } else if (i == 2) {
            loadWidgets("p2");
        } else {
            if (i != 3) {
                return;
            }
            loadWidgets("other");
        }
    }

    private void loadWidgets(String str) {
        List<PriorityModule.WidgetInfo> allWidgets;
        if (usePriority() && this.currentLoadLevel != 4) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("loadWidgets start opName: ");
            sb.append(str);
            aLogI("【widget】", StringBuilderCache.release(sb));
            Map<String, ILoadTask<?>> map = this.pendingLoadList.get(Integer.valueOf(PriorityModule.opNameToLevel(str)));
            if (map != null && !map.isEmpty()) {
                for (Map.Entry<String, ILoadTask<?>> entry : map.entrySet()) {
                    String key = entry.getKey();
                    if (this.loadedWidgetList.containsKey(key)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("load pendingLoadList containsKey: ");
                        sb2.append(key);
                        aLogI("【widget】", StringBuilderCache.release(sb2));
                    } else if (this.frameCallback != null && enableFrameLoad() && isDropFrame()) {
                        this.pendingFrameList.put(key, entry.getValue());
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("enqueueLoad pendingFrameList widgetTag:");
                        sb3.append(key);
                        aLogI("【widget】", StringBuilderCache.release(sb3));
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("enqueueLoad run widgetTag:");
                        sb4.append(key);
                        sb4.append(" level:");
                        sb4.append(this.currentLoadLevel);
                        aLogI("【widget】", StringBuilderCache.release(sb4));
                        this.loadedWidgetList.put(key, entry.getValue().run());
                    }
                }
            }
            PriorityModule.Opportunity opportunity = this.currentScene.getOpportunity(str);
            if (opportunity != null && (allWidgets = opportunity.getAllWidgets()) != null) {
                for (final PriorityModule.WidgetInfo widgetInfo : allWidgets) {
                    if (!isWidgetLoaded(widgetInfo.widget) && !isPendingFrameLoad(widgetInfo.widget)) {
                        final IWidgetLoader widgetLoader = WidgetService.getInstance().getWidgetLoader(widgetInfo.widget);
                        if (widgetLoader == null) {
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("skip load widget(widgetLoader null): ");
                            sb5.append(widgetInfo.widget);
                            aLogI("【widget】", StringBuilderCache.release(sb5));
                        } else if (this.frameCallback != null && enableFrameLoad() && isDropFrame()) {
                            this.pendingFrameList.put(widgetInfo.widget, new ILoadTask<Widget>() { // from class: com.bytedance.ies.sdk.widgets.priority.GroupSchedule.2
                                /* JADX WARN: Can't rename method to resolve collision */
                                @Override // com.bytedance.ies.sdk.widgets.priority.ILoadTask
                                public Widget run() {
                                    return widgetLoader.load(widgetInfo.widget, GroupSchedule.this.loadedTetrisList);
                                }
                            });
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("enqueueLoad pendingFrameList widgetTag:");
                            sb6.append(widgetInfo.widget);
                            aLogI("【widget】", StringBuilderCache.release(sb6));
                        } else {
                            StringBuilder sb7 = StringBuilderCache.get();
                            sb7.append("start load config widget: ");
                            sb7.append(widgetInfo.widget);
                            aLogI("【widget】", StringBuilderCache.release(sb7));
                            this.loadedWidgetList.put(widgetInfo.widget, widgetLoader.load(widgetInfo.widget, this.loadedTetrisList));
                        }
                    } else {
                        StringBuilder sb8 = StringBuilderCache.get();
                        sb8.append("skip load widget(containsKey): ");
                        sb8.append(widgetInfo.widget);
                        aLogI("【widget】", StringBuilderCache.release(sb8));
                    }
                }
                return;
            }
            return;
        }
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("loadWidgets skip opName: ");
        sb9.append(str);
        aLogI("【widget】", StringBuilderCache.release(sb9));
    }

    public void aLogI(String str, String str2) {
        WidgetService.getInstance().aLogI(str, str2);
    }

    public void enqueueContinueLoad(Widget widget, Runnable runnable) {
        if (usePriority() && this.currentLoadLevel != 4) {
            if (this.continueLoadList.contains(widget.getWidgetTag())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enqueueContinueLoad containsKey: ");
                sb.append(widget.getWidgetTag());
                aLogI("【widget】", StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("enqueueContinueLoad run widgetTag:");
            sb2.append(widget.getWidgetTag());
            sb2.append(" level:");
            sb2.append(this.currentLoadLevel);
            aLogI("【widget】", StringBuilderCache.release(sb2));
            runnable.run();
            this.continueLoadList.add(widget.getWidgetTag());
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("enqueueContinueLoad skip widgetTag:");
        sb3.append(widget.getWidgetTag());
        sb3.append(" level:");
        sb3.append(this.currentLoadLevel);
        aLogI("【widget】", StringBuilderCache.release(sb3));
        runnable.run();
    }

    public <T> T enqueueLoad(Widget widget, ILoadTask<T> iLoadTask) {
        if (widget == null) {
            return null;
        }
        String widgetTag = widget.getWidgetTag();
        if (usePriority() && this.currentLoadLevel != 4) {
            String widgetTagName = getWidgetTagName(widgetTag);
            int widgetLevel = this.currentScene.getWidgetLevel(widgetTagName);
            if (widgetLevel != -1 && this.currentLoadLevel < widgetLevel) {
                Map<String, ILoadTask<?>> linkedHashMap = this.pendingLoadList.get(Integer.valueOf(widgetLevel));
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap<>();
                    this.pendingLoadList.put(Integer.valueOf(widgetLevel), linkedHashMap);
                }
                linkedHashMap.put(widgetTag, iLoadTask);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("enqueueLoad pendingLoad: ");
                sb.append(widgetTag);
                aLogI("【widget】", StringBuilderCache.release(sb));
                return null;
            }
            if (this.loadedWidgetList.containsKey(widgetTag)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("enqueueLoad containsKey: ");
                sb2.append(widgetTag);
                aLogI("【widget】", StringBuilderCache.release(sb2));
                return (T) this.loadedWidgetList.get(widgetTag);
            }
            if (this.frameCallback != null && enableFrameLoad() && canFrameLoad(widget, widgetTagName, this.currentScene) && isDropFrame()) {
                this.pendingFrameList.put(widgetTag, iLoadTask);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("enqueueLoad pendingFrameList widgetTag:");
                sb3.append(widgetTag);
                aLogI("【widget】", StringBuilderCache.release(sb3));
                return null;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("enqueueLoad run widgetTag:");
            sb4.append(widgetTag);
            sb4.append(" level:");
            sb4.append(this.currentLoadLevel);
            aLogI("【widget】", StringBuilderCache.release(sb4));
            T tRun = iLoadTask.run();
            this.loadedWidgetList.put(widgetTag, tRun);
            return tRun;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("enqueueLoad skip widgetTag:");
        sb5.append(widgetTag);
        sb5.append(" level:");
        sb5.append(this.currentLoadLevel);
        aLogI("【widget】", StringBuilderCache.release(sb5));
        return iLoadTask.run();
    }

    private boolean canFrameLoad(Widget widget, String str, PriorityModule.WidgetScene widgetScene) {
        List<String> list;
        if (widgetScene != null && (list = widgetScene.frameLoadList) != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(it.next(), str)) {
                    return true;
                }
            }
        }
        if (widget.containerView != null) {
            DataCenter dataCenter = widget.dataCenter;
            if (dataCenter == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("canFrameLoad widget.dataCenter == null");
                sb.append(widget.getWidgetTag());
                sb.append(" level:");
                sb.append(this.currentLoadLevel);
                aLogI("【widget】", StringBuilderCache.release(sb));
                return false;
            }
            if (dataCenter.isCleared()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("canFrameLoad dataCenter.isCleared");
                sb2.append(widget.getWidgetTag());
                sb2.append(" level:");
                sb2.append(this.currentLoadLevel);
                aLogI("【widget】", StringBuilderCache.release(sb2));
                return false;
            }
            if (widget.getLayoutId() != 0 && widget.getLayoutView() == null && widget.getStatusAsync()) {
                return true;
            }
        } else if (widget.getStatusAsync()) {
            return true;
        }
        return false;
    }
}
