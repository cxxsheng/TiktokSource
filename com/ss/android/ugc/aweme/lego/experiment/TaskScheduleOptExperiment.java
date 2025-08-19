package com.ss.android.ugc.aweme.lego.experiment;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.business.dynamic.TaskScheduleConfig;
import com.ss.android.ugc.aweme.lego.business.execution.BalanceExecutionHelper;
import com.ss.android.ugc.aweme.lego.process.ProcessRuntime;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("task_schedule_opt_experiment")
/* loaded from: classes21.dex */
public final class TaskScheduleOptExperiment {
    public static final TaskScheduleOptExperiment INSTANCE = new TaskScheduleOptExperiment();

    @Group(isDefault = true, value = "默认值")
    public static final ScheduleConfig DEFAULT = new ScheduleConfig();

    private final ScheduleConfig config() {
        try {
            ABManager aBManager = ABManager.getInstance();
            ScheduleConfig scheduleConfig = DEFAULT;
            ScheduleConfig scheduleConfig2 = (ScheduleConfig) aBManager.getValueSafely(true, "task_schedule_opt_experiment", 31744, ScheduleConfig.class, scheduleConfig);
            if (scheduleConfig2 != null) {
                return scheduleConfig2;
            }
            return scheduleConfig;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.leg1.ex.tas52", "con", "java/lang/Exception", ProfileManager.VERSION);
            return DEFAULT;
        }
    }

    public final void updateConfig() {
        if (!ProcessRuntime.INSTANCE.checkProcess(1)) {
            return;
        }
        if (TaskScheduleExperiment.INSTANCE.getConfigEraseAll()) {
            TaskScheduleConfig.INSTANCE.getRepoNameForW().clear();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Map<String, Set<Integer>> linkedHashMap = new LinkedHashMap<>();
        Set<String> linkedHashSet2 = new LinkedHashSet<>();
        updateConfig(config(), linkedHashSet, linkedHashMap, linkedHashSet2);
        updateConfig(TaskScheduleOptExperimentV2680.INSTANCE.config$lego_release(), linkedHashSet, linkedHashMap, linkedHashSet2);
        updateConfig(TaskScheduleOptExperimentV2720.INSTANCE.config$lego_release(), linkedHashSet, linkedHashMap, linkedHashSet2);
        updateConfig(TaskScheduleDynamicConfig.INSTANCE.config$lego_release(), linkedHashSet, linkedHashMap, linkedHashSet2);
        updateCode(linkedHashMap, linkedHashSet2);
        TaskScheduleConfig taskScheduleConfig = TaskScheduleConfig.INSTANCE;
        taskScheduleConfig.getRepoNameForW().storeStringArray("task_schedule_config_tasks", (String[]) linkedHashSet.toArray(new String[0]));
        DynamicConditionExperiment.INSTANCE.updateConfig$lego_release();
        BalanceExecutionHelper.INSTANCE.updateConfig();
        taskScheduleConfig.syncRepoResult();
    }

    private final void eraseConfig(String str) {
        Keva repoNameForW = TaskScheduleConfig.INSTANCE.getRepoNameForW();
        repoNameForW.erase(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_resource");
        repoNameForW.erase(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("_priority");
        repoNameForW.erase(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("_urgency_labels");
        repoNameForW.erase(StringBuilderCache.release(sb3));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append("_condition");
        repoNameForW.erase(StringBuilderCache.release(sb4));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(str);
        sb5.append("_session_start");
        repoNameForW.erase(StringBuilderCache.release(sb5));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(str);
        sb6.append("_session_strategy");
        repoNameForW.erase(StringBuilderCache.release(sb6));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(str);
        sb7.append("_session_strategy_type");
        repoNameForW.erase(StringBuilderCache.release(sb7));
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(str);
        sb8.append("_session_strategy_items");
        repoNameForW.erase(StringBuilderCache.release(sb8));
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(str);
        sb9.append("_valid");
        repoNameForW.erase(StringBuilderCache.release(sb9));
    }

    private final void updateConfig(String str, ScheduleInfo scheduleInfo) {
        Keva repoNameForW = TaskScheduleConfig.INSTANCE.getRepoNameForW();
        repoNameForW.storeInt(str, scheduleInfo.getScheduleType());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_resource");
        repoNameForW.storeInt(StringBuilderCache.release(sb), scheduleInfo.getResourceType());
        TaskScheduleOptExperiment taskScheduleOptExperiment = INSTANCE;
        taskScheduleOptExperiment.updatePriorityInfo(repoNameForW, str, scheduleInfo.getPriorityInfo());
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("_condition");
        repoNameForW.storeInt(StringBuilderCache.release(sb2), scheduleInfo.getCondition());
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("_session_start");
        repoNameForW.storeBoolean(StringBuilderCache.release(sb3), scheduleInfo.getSessionStart());
        taskScheduleOptExperiment.updateSessionStrategy(repoNameForW, str, scheduleInfo.getSessionStrategy());
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(str);
        sb4.append("_valid");
        repoNameForW.storeBoolean(StringBuilderCache.release(sb4), true);
    }

    private final void updateCode(Map<String, Set<Integer>> map, Set<String> set) {
        String[] strArr;
        for (Map.Entry<String, Set<Integer>> entry : map.entrySet()) {
            if (entry.getValue().isEmpty()) {
                strArr = new String[0];
            } else {
                Set<Integer> value = entry.getValue();
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(value, 10));
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    arrayList.add(String.valueOf(((Number) it.next()).intValue()));
                }
                strArr = (String[]) arrayList.toArray(new String[0]);
            }
            Keva repoNameForW = TaskScheduleConfig.INSTANCE.getRepoNameForW();
            new StringBuilder();
            repoNameForW.storeStringArray(O.C(entry.getKey(), "_codes"), strArr);
            if (!TaskScheduleExperiment.INSTANCE.getConfigEraseAll() && !set.contains(entry.getKey())) {
                INSTANCE.eraseConfig(entry.getKey());
            }
        }
    }

    private final void updatePriorityInfo(Keva keva, String str, PriorityInfo priorityInfo) {
        int priorityOffset;
        List<Integer> priorityOffsetList;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (priorityInfo != null) {
            priorityOffset = priorityInfo.getPriorityOffset();
            List<UrgencyInfo> urgencyInfoList = priorityInfo.getUrgencyInfoList();
            if (urgencyInfoList != null) {
                for (UrgencyInfo urgencyInfo : urgencyInfoList) {
                    String label = urgencyInfo.getLabel();
                    if (label != null && (priorityOffsetList = urgencyInfo.getPriorityOffsetList()) != null && (!priorityOffsetList.isEmpty()) && priorityOffsetList.size() % 2 == 0) {
                        linkedHashSet.add(label);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str);
                        sb.append("_urgency_info_");
                        sb.append(label);
                        String strRelease = StringBuilderCache.release(sb);
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(priorityOffsetList, 10));
                        Iterator<T> it = priorityOffsetList.iterator();
                        while (it.hasNext()) {
                            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
                        }
                        keva.storeStringArray(strRelease, (String[]) arrayList.toArray(new String[0]));
                    }
                }
            }
        } else {
            priorityOffset = 0;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append("_priority");
        keva.storeInt(StringBuilderCache.release(sb2), priorityOffset);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(str);
        sb3.append("_urgency_labels");
        keva.storeStringArray(StringBuilderCache.release(sb3), (String[]) linkedHashSet.toArray(new String[0]));
    }

    public final void updateSessionStrategy(Keva repo, String name, SessionStrategy sessionStrategy) {
        Intrinsics.checkNotNullParameter(repo, "repo");
        Intrinsics.checkNotNullParameter(name, "name");
        if (sessionStrategy != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(name);
            sb.append("_session_strategy");
            repo.storeInt(StringBuilderCache.release(sb), 1);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(name);
            sb2.append("_session_strategy_type");
            repo.storeInt(StringBuilderCache.release(sb2), sessionStrategy.getType());
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(name);
            sb3.append("_session_strategy_items");
            repo.storeStringArray(StringBuilderCache.release(sb3), sessionStrategy.joinToStringArray());
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(name);
        sb4.append("_session_strategy");
        repo.storeInt(StringBuilderCache.release(sb4), 0);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(name);
        sb5.append("_session_strategy_type");
        repo.storeInt(StringBuilderCache.release(sb5), 0);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append(name);
        sb6.append("_session_strategy_items");
        repo.storeStringArray(StringBuilderCache.release(sb6), new String[0]);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void updateConfig(com.ss.android.ugc.aweme.lego.experiment.ScheduleConfig r19, java.util.Set<java.lang.String> r20, java.util.Map<java.lang.String, java.util.Set<java.lang.Integer>> r21, java.util.Set<java.lang.String> r22) {
        /*
            r18 = this;
            java.util.List r0 = r19.getScheduleInfoList()
            if (r0 == 0) goto Leb
            java.util.Iterator r8 = r0.iterator()
        La:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto Leb
            java.lang.Object r2 = r8.next()
            com.ss.android.ugc.aweme.lego.experiment.ScheduleInfo r2 = (com.ss.android.ugc.aweme.lego.experiment.ScheduleInfo) r2
            java.lang.String r1 = r2.getName()
            if (r1 == 0) goto La
            r0 = r20
            r0.add(r1)
            java.util.List r9 = r2.getCodes()
            r3 = r21
            if (r9 == 0) goto Lc0
            boolean r0 = r9.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto Lda
            int r5 = r9.size()
            r13 = 0
        L36:
            r0 = 95
            if (r13 >= r5) goto L90
            if (r13 <= 0) goto L8d
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            r4.append(r1)
            r4.append(r0)
            java.lang.String r10 = "_"
            r11 = 0
            java.lang.String r14 = ""
            r16 = 38
            r6 = r13
            r12 = r11
            r15 = r11
            r17 = r11
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r4.append(r0)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            int r0 = r7.length()
            int r4 = r0 + (-1)
            r0 = 0
            java.lang.String r4 = r7.substring(r0, r4)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
        L6d:
            boolean r0 = r3.containsKey(r4)
            if (r0 != 0) goto L7b
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r3.put(r4, r0)
        L7b:
            java.lang.Object r4 = r3.get(r4)
            java.util.Set r4 = (java.util.Set) r4
            if (r4 == 0) goto L8a
            java.lang.Object r0 = r9.get(r6)
            r4.add(r0)
        L8a:
            int r13 = r6 + 1
            goto L36
        L8d:
            r6 = r13
            r4 = r1
            goto L6d
        L90:
            java.lang.StringBuilder r4 = com.bytedance.memoryx.StringBuilderCache.get()
            r4.append(r1)
            r4.append(r0)
            java.lang.String r10 = "_"
            r11 = 0
            r13 = 0
            r16 = 62
            r12 = r11
            r14 = r11
            r15 = r11
            r17 = r11
            java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r9, r10, r11, r12, r13, r14, r15, r16, r17)
            r4.append(r0)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r4)
            boolean r0 = r3.containsKey(r4)
            if (r0 != 0) goto Lbe
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r3.put(r4, r0)
        Lbe:
            if (r4 != 0) goto Le9
        Lc0:
            boolean r0 = r3.containsKey(r1)
            if (r0 != 0) goto Lce
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r3.put(r1, r0)
        Lce:
            r0 = r22
            r0.add(r1)
            com.ss.android.ugc.aweme.lego.experiment.TaskScheduleOptExperiment r0 = com.ss.android.ugc.aweme.lego.experiment.TaskScheduleOptExperiment.INSTANCE
            r0.updateConfig(r1, r2)
            goto La
        Lda:
            boolean r0 = r3.containsKey(r1)
            if (r0 != 0) goto Le8
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r3.put(r1, r0)
        Le8:
            r4 = r1
        Le9:
            r1 = r4
            goto Lce
        Leb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.lego.experiment.TaskScheduleOptExperiment.updateConfig(com.ss.android.ugc.aweme.lego.experiment.ScheduleConfig, java.util.Set, java.util.Map, java.util.Set):void");
    }
}
