package com.ss.android.ugc.aweme.lego.experiment;

import X.C02EM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

@ABKey("task_schedule_dynamic_config")
/* loaded from: classes21.dex */
public final class TaskScheduleDynamicConfig {
    public static final TaskScheduleDynamicConfig INSTANCE = new TaskScheduleDynamicConfig();

    @Group(isDefault = true, value = "默认值")
    public static final TaskDynamicConfig DEFAULT = new TaskDynamicConfig();

    public final ScheduleConfig config$lego_release() throws NumberFormatException {
        TaskDynamicConfig taskDynamicConfig;
        TaskDynamicConfig taskDynamicConfig2;
        Gson gson;
        try {
            ABManager aBManager = ABManager.getInstance();
            taskDynamicConfig = DEFAULT;
            taskDynamicConfig2 = (TaskDynamicConfig) aBManager.getValueSafely(true, "task_schedule_dynamic_config", 31744, TaskDynamicConfig.class, taskDynamicConfig);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.ex.tas3", "config$lego_release", "java/lang/Exception", ProfileManager.VERSION);
            taskDynamicConfig = DEFAULT;
        }
        if (taskDynamicConfig2 == null) {
            taskDynamicConfig2 = taskDynamicConfig;
        }
        if (taskDynamicConfig2.getGroups() == null && taskDynamicConfig2.getTasks() == null) {
            gson = null;
        } else {
            gson = new Gson();
        }
        ArrayList arrayList = new ArrayList();
        List<String> groups = taskDynamicConfig2.getGroups();
        if (groups != null) {
            Iterator<T> it = groups.iterator();
            while (it.hasNext()) {
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it.next(), new String[]{"|"}, false, 0, 6, (Object) null);
                TaskScheduleDynamicConfig taskScheduleDynamicConfig = INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("nbw_t_g_");
                sb.append(CollectionsKt___CollectionsKt.joinToString$default(listSplit$default, "_", null, null, 0, null, null, 62, null));
                Object unregisteredPreciseValue = taskScheduleDynamicConfig.getUnregisteredPreciseValue(StringBuilderCache.release(sb));
                if (unregisteredPreciseValue == null) {
                    C02EM c02em = C02EM.LJ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("nbw_t_g_");
                    sb2.append(CollectionsKt___CollectionsKt.joinToString$default(listSplit$default, "_", null, null, 0, null, null, 62, null));
                    unregisteredPreciseValue = c02em.LJ(StringBuilderCache.release(sb2));
                }
                if ((unregisteredPreciseValue instanceof JsonElement) && gson != null) {
                    try {
                        ScheduleInfoGroup scheduleInfoGroup = (ScheduleInfoGroup) gson.fromJson((JsonElement) unregisteredPreciseValue, ScheduleInfoGroup.class);
                        if (scheduleInfoGroup != null) {
                            try {
                                ScheduleInfo info = scheduleInfoGroup.getInfo();
                                if (info != null) {
                                    ArrayList arrayList2 = new ArrayList();
                                    int size = listSplit$default.size() - 2;
                                    if (size >= 0) {
                                        int i = 0;
                                        while (true) {
                                            int i2 = Integer.parseInt((String) listSplit$default.get(i));
                                            if (i2 < 0) {
                                                i2 = 0;
                                            }
                                            arrayList2.add(Integer.valueOf(i2));
                                            if (i == size) {
                                                break;
                                            }
                                            i++;
                                        }
                                    }
                                    info.setCodes(arrayList2);
                                    List<String> tasks = scheduleInfoGroup.getTasks();
                                    if (tasks != null) {
                                        for (String str : tasks) {
                                            ScheduleInfo scheduleInfo = new ScheduleInfo(info);
                                            scheduleInfo.setName(str);
                                            arrayList.add(scheduleInfo);
                                        }
                                    }
                                }
                            } catch (Exception e2) {
                                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.leg1.ex.tas3", "config$lego_release", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    } catch (Exception e3) {
                        CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.leg1.ex.tas3", "config$lego_release", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        List<String> tasks2 = taskDynamicConfig2.getTasks();
        if (tasks2 != null) {
            Iterator<T> it2 = tasks2.iterator();
            while (it2.hasNext()) {
                List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) it2.next(), new String[]{"|"}, false, 0, 6, (Object) null);
                TaskScheduleDynamicConfig taskScheduleDynamicConfig2 = INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("nbw_t_");
                sb3.append(CollectionsKt___CollectionsKt.joinToString$default(listSplit$default2, "_", null, null, 0, null, null, 62, null));
                Object unregisteredPreciseValue2 = taskScheduleDynamicConfig2.getUnregisteredPreciseValue(StringBuilderCache.release(sb3));
                if (unregisteredPreciseValue2 == null) {
                    C02EM c02em2 = C02EM.LJ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("nbw_t_");
                    sb4.append(CollectionsKt___CollectionsKt.joinToString$default(listSplit$default2, "_", null, null, 0, null, null, 62, null));
                    unregisteredPreciseValue2 = c02em2.LJ(StringBuilderCache.release(sb4));
                }
                if ((unregisteredPreciseValue2 instanceof JsonElement) && gson != null) {
                    try {
                        ScheduleInfo scheduleInfo2 = (ScheduleInfo) gson.fromJson((JsonElement) unregisteredPreciseValue2, ScheduleInfo.class);
                        if (scheduleInfo2 != null) {
                            try {
                                ArrayList arrayList3 = new ArrayList();
                                int size2 = listSplit$default2.size() - 2;
                                if (size2 >= 0) {
                                    int i3 = 0;
                                    while (true) {
                                        int i4 = Integer.parseInt((String) listSplit$default2.get(i3));
                                        if (i4 < 0) {
                                            i4 = 0;
                                        }
                                        arrayList3.add(Integer.valueOf(i4));
                                        if (i3 == size2) {
                                            break;
                                        }
                                        i3++;
                                    }
                                }
                                scheduleInfo2.setCodes(arrayList3);
                                scheduleInfo2.setName((String) listSplit$default2.get(listSplit$default2.size() - 1));
                                arrayList.add(scheduleInfo2);
                            } catch (Exception e4) {
                                CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.leg1.ex.tas3", "config$lego_release", "java/lang/Exception", ProfileManager.VERSION);
                            }
                        }
                    } catch (Exception e5) {
                        CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.leg1.ex.tas3", "config$lego_release", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        }
        ScheduleConfig scheduleConfig = new ScheduleConfig();
        scheduleConfig.setScheduleInfoList(arrayList);
        return scheduleConfig;
    }

    private final Object getUnregisteredPreciseValue(String str) {
        JsonObject asJsonObject;
        JsonObject jsonObjectLIZJ = C02EM.LJ.LIZJ();
        if (jsonObjectLIZJ != null && (asJsonObject = jsonObjectLIZJ.getAsJsonObject(str)) != null) {
            return asJsonObject.get("val");
        }
        return null;
    }
}
