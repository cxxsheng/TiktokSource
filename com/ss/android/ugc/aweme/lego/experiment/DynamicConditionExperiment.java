package com.ss.android.ugc.aweme.lego.experiment;

import X.C02EM;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.lego.business.dynamic.TaskScheduleConfig;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

@ABKey("task_condition_dynamic_config")
/* loaded from: classes21.dex */
public final class DynamicConditionExperiment {
    public static final DynamicConditionExperiment INSTANCE = new DynamicConditionExperiment();

    @Group(isDefault = true, value = "默认值")
    public static final TaskConditionDynamicConfig DEFAULT = new TaskConditionDynamicConfig();

    public final void updateConfig$lego_release() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        updateConfig(config(), linkedHashMap);
        TaskScheduleConfig.INSTANCE.getRepoNameForW().storeStringArray("task_dynamic_condition_config_tasks", (String[]) linkedHashMap.keySet().toArray(new String[0]));
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x00f1 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00c3 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.util.List<com.ss.android.ugc.aweme.lego.experiment.TaskConditionInfo> config() {
        /*
            Method dump skipped, instructions count: 249
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lego.experiment.DynamicConditionExperiment.config():java.util.List");
    }

    private final Object getUnregisteredPreciseValue(String str) {
        JsonObject asJsonObject;
        JsonObject jsonObjectLIZJ = C02EM.LJ.LIZJ();
        if (jsonObjectLIZJ != null && (asJsonObject = jsonObjectLIZJ.getAsJsonObject(str)) != null) {
            return asJsonObject.get("val");
        }
        return null;
    }

    private final void updateConfig(List<TaskConditionInfo> list, Map<String, Set<String>> map) {
        List<Integer> conditions;
        for (TaskConditionInfo taskConditionInfo : list) {
            String name = taskConditionInfo.getName();
            if (name != null) {
                Set<String> linkedHashSet = map.get(name);
                if (linkedHashSet == null) {
                    linkedHashSet = new LinkedHashSet<>();
                    map.put(name, linkedHashSet);
                }
                List<TaskCondition> groups = taskConditionInfo.getGroups();
                if (groups != null) {
                    for (TaskCondition taskCondition : groups) {
                        if (taskCondition.getType() == 0 && (conditions = taskCondition.getConditions()) != null) {
                            Iterator<T> it = conditions.iterator();
                            while (it.hasNext()) {
                                linkedHashSet.add(String.valueOf(((Number) it.next()).intValue()));
                            }
                        }
                    }
                }
            }
        }
        Keva repoNameForW = TaskScheduleConfig.INSTANCE.getRepoNameForW();
        for (Map.Entry<String, Set<String>> entry : map.entrySet()) {
            if (!entry.getValue().isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(entry.getKey());
                sb.append("_dynamic_conditions");
                repoNameForW.storeStringArray(StringBuilderCache.release(sb), (String[]) entry.getValue().toArray(new String[0]));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(entry.getKey());
                sb2.append("_dynamic_conditions");
                repoNameForW.storeStringArray(StringBuilderCache.release(sb2), new String[0]);
            }
        }
    }
}
