package com.ss.android.ugc.aweme.innerpush.manager.backoff.util;

import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushSetIdPreloadSettings;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushSetIdSettings;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushSetRuleExperiment;
import com.ss.android.ugc.aweme.innerpush.ab.InnerPushSetRuleSettings;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushDimensionEnum;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushExitInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.SetIdInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.SetIdStrategyType;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class SetIdAndRuleProcessor {
    public static final SetIdAndRuleProcessor INSTANCE = new SetIdAndRuleProcessor();
    public static final AtomicBoolean preloadDone = new AtomicBoolean(false);
    public static final AtomicBoolean preloading = new AtomicBoolean(false);
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<String>> setIdBatchMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<String>> setIdShareMap = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, CopyOnWriteArrayList<InnerPushExitInfo>> setRuleMap = new ConcurrentHashMap<>();

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[InnerPushDimensionEnum.values().length];
            try {
                iArr[InnerPushDimensionEnum.GROUP.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.man.bac32.uti.SetIdAndRuleProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[InnerPushDimensionEnum.TYPE.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.inn.man.bac32.uti.SetIdAndRuleProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[InnerPushDimensionEnum.TEMPLATE_ID.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.inn.man.bac32.uti.SetIdAndRuleProcessor$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final Pair<List<SetIdInfo>, List<InnerPushExitInfo>> getAllSetIdAndRules() {
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(InnerPushSetRuleSettings.INSTANCE.getConfig());
        arrayList.addAll(InnerPushSetRuleExperiment.INSTANCE.getConfig());
        return new Pair<>(InnerPushSetIdSettings.INSTANCE.getConfig(), arrayList);
    }

    public final void preloadSetMap() {
        AtomicBoolean atomicBoolean = preloading;
        if (!atomicBoolean.get() && !preloadDone.get() && InnerPushSetIdPreloadSettings.INSTANCE.isOpen()) {
            atomicBoolean.set(true);
            Task.callInBackground(new Callable() { // from class: com.ss.android.ugc.aweme.innerpush.manager.backoff.util.SetIdAndRuleProcessor.preloadSetMap.1
                @Override // java.util.concurrent.Callable
                public /* bridge */ /* synthetic */ Object call() {
                    call();
                    return Unit.INSTANCE;
                }

                @Override // java.util.concurrent.Callable
                public final void call() {
                    Pair<List<SetIdInfo>, List<InnerPushExitInfo>> allSetIdAndRules = SetIdAndRuleProcessor.INSTANCE.getAllSetIdAndRules();
                    for (SetIdInfo setIdInfo : allSetIdAndRules.getFirst()) {
                        List<String> groupList = setIdInfo.getGroupList();
                        if (groupList != null) {
                            for (String str : groupList) {
                                SetIdAndRuleProcessor setIdAndRuleProcessor = SetIdAndRuleProcessor.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("group_");
                                sb.append(str);
                                setIdAndRuleProcessor.addItemToSetIdMap(StringBuilderCache.release(sb), setIdInfo.getName(), setIdInfo.getStrategyType());
                            }
                        }
                        List<String> typeList = setIdInfo.getTypeList();
                        if (typeList != null) {
                            for (String str2 : typeList) {
                                SetIdAndRuleProcessor setIdAndRuleProcessor2 = SetIdAndRuleProcessor.INSTANCE;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("type_");
                                sb2.append(str2);
                                setIdAndRuleProcessor2.addItemToSetIdMap(StringBuilderCache.release(sb2), setIdInfo.getName(), setIdInfo.getStrategyType());
                            }
                        }
                        List<String> templateIdList = setIdInfo.getTemplateIdList();
                        if (templateIdList != null) {
                            for (String str3 : templateIdList) {
                                SetIdAndRuleProcessor setIdAndRuleProcessor3 = SetIdAndRuleProcessor.INSTANCE;
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("template_id_");
                                sb3.append(str3);
                                setIdAndRuleProcessor3.addItemToSetIdMap(StringBuilderCache.release(sb3), setIdInfo.getName(), setIdInfo.getStrategyType());
                            }
                        }
                    }
                    for (InnerPushExitInfo innerPushExitInfo : allSetIdAndRules.getSecond()) {
                        String value = innerPushExitInfo.getValue();
                        if (value != null) {
                            ConcurrentHashMap<String, CopyOnWriteArrayList<InnerPushExitInfo>> concurrentHashMap = SetIdAndRuleProcessor.setRuleMap;
                            if (concurrentHashMap.get(value) != null) {
                                CopyOnWriteArrayList<InnerPushExitInfo> copyOnWriteArrayList = concurrentHashMap.get(value);
                                if (copyOnWriteArrayList != null) {
                                    copyOnWriteArrayList.add(innerPushExitInfo);
                                }
                            } else {
                                CopyOnWriteArrayList<InnerPushExitInfo> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                                copyOnWriteArrayList2.add(innerPushExitInfo);
                                concurrentHashMap.put(value, copyOnWriteArrayList2);
                            }
                        }
                    }
                    SetIdAndRuleProcessor.preloading.set(false);
                    SetIdAndRuleProcessor.preloadDone.set(true);
                }
            });
        }
    }

    private final String generateKeyByDimension(String str, InnerPushDimensionEnum innerPushDimensionEnum) {
        int i = WhenMappings.$EnumSwitchMapping$0[innerPushDimensionEnum.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return null;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("template_id_");
                sb.append(str);
                return StringBuilderCache.release(sb);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("type_");
            sb2.append(str);
            return StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("group_");
        sb3.append(str);
        return StringBuilderCache.release(sb3);
    }

    public final List<InnerPushExitInfo> getBatchExitInfo(String str, InnerPushDimensionEnum type) {
        Intrinsics.checkNotNullParameter(type, "type");
        if (str == null || TextUtils.isEmpty(str)) {
            return null;
        }
        if (preloadDone.get()) {
            ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap = setIdBatchMap;
            if (!concurrentHashMap.isEmpty() && !setRuleMap.isEmpty()) {
                String strGenerateKeyByDimension = generateKeyByDimension(str, type);
                if (StringExtKt.isNotNullOrEmpty(strGenerateKeyByDimension)) {
                    ArrayList arrayList = new ArrayList();
                    CopyOnWriteArrayList<String> copyOnWriteArrayList = concurrentHashMap.get(strGenerateKeyByDimension);
                    if (copyOnWriteArrayList != null) {
                        Iterator<String> it = copyOnWriteArrayList.iterator();
                        while (it.hasNext()) {
                            CopyOnWriteArrayList<InnerPushExitInfo> copyOnWriteArrayList2 = setRuleMap.get(it.next());
                            if (copyOnWriteArrayList2 != null) {
                                arrayList.addAll(copyOnWriteArrayList2);
                            }
                        }
                    }
                    return arrayList;
                }
            }
            return null;
        }
        return getBatchExitInfoDirectly(str, type);
    }

    private final List<InnerPushExitInfo> getBatchExitInfoDirectly(String str, InnerPushDimensionEnum innerPushDimensionEnum) {
        List<String> templateIdList;
        String name;
        String name2;
        String name3;
        Pair<List<SetIdInfo>, List<InnerPushExitInfo>> allSetIdAndRules = getAllSetIdAndRules();
        ArrayList arrayList = new ArrayList();
        for (SetIdInfo setIdInfo : allSetIdAndRules.getFirst()) {
            Integer strategyType = setIdInfo.getStrategyType();
            int value = SetIdStrategyType.BATCH.getValue();
            if (strategyType != null && strategyType.intValue() == value) {
                int i = WhenMappings.$EnumSwitchMapping$0[innerPushDimensionEnum.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3 && (templateIdList = setIdInfo.getTemplateIdList()) != null && templateIdList.contains(str) && (name = setIdInfo.getName()) != null) {
                            arrayList.add(name);
                        }
                    } else {
                        List<String> typeList = setIdInfo.getTypeList();
                        if (typeList != null && typeList.contains(str) && (name2 = setIdInfo.getName()) != null) {
                            arrayList.add(name2);
                        }
                    }
                } else {
                    List<String> groupList = setIdInfo.getGroupList();
                    if (groupList != null && groupList.contains(str) && (name3 = setIdInfo.getName()) != null) {
                        arrayList.add(name3);
                    }
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            List<InnerPushExitInfo> second = allSetIdAndRules.getSecond();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : second) {
                if (Intrinsics.areEqual(((InnerPushExitInfo) obj).getValue(), next)) {
                    arrayList3.add(obj);
                }
            }
            arrayList2.addAll(arrayList3);
        }
        return arrayList2;
    }

    public final void addItemToSetIdMap(String str, String str2, Integer num) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap;
        if (str2 != null && str2.length() != 0 && num != null) {
            if (num.intValue() == SetIdStrategyType.SHARE.getValue()) {
                concurrentHashMap = setIdShareMap;
            } else {
                if (num.intValue() == SetIdStrategyType.BATCH.getValue()) {
                    concurrentHashMap = setIdBatchMap;
                } else {
                    return;
                }
            }
            if (concurrentHashMap != null) {
                if (concurrentHashMap.get(str) != null) {
                    CopyOnWriteArrayList<String> copyOnWriteArrayList = concurrentHashMap.get(str);
                    if (copyOnWriteArrayList != null) {
                        copyOnWriteArrayList.add(str2);
                        return;
                    }
                    return;
                }
                CopyOnWriteArrayList<String> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
                copyOnWriteArrayList2.add(str2);
                concurrentHashMap.put(str, copyOnWriteArrayList2);
            }
        }
    }

    private final List<InnerPushExitInfo> getShareExitInfoDirectly(String str, String str2, String str3) {
        List<String> groupList;
        List<String> typeList;
        List<String> templateIdList;
        Pair<List<SetIdInfo>, List<InnerPushExitInfo>> allSetIdAndRules = getAllSetIdAndRules();
        ArrayList arrayList = new ArrayList();
        for (SetIdInfo setIdInfo : allSetIdAndRules.getFirst()) {
            Integer strategyType = setIdInfo.getStrategyType();
            int value = SetIdStrategyType.SHARE.getValue();
            if (strategyType != null && strategyType.intValue() == value && (((groupList = setIdInfo.getGroupList()) != null && groupList.contains(str)) || (((typeList = setIdInfo.getTypeList()) != null && typeList.contains(str2)) || ((templateIdList = setIdInfo.getTemplateIdList()) != null && templateIdList.contains(str3))))) {
                String name = setIdInfo.getName();
                if (name != null) {
                    arrayList.add(name);
                }
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        ArrayList arrayList2 = new ArrayList();
        Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) arrayList);
        if (objFirstOrNull != null) {
            List<InnerPushExitInfo> second = allSetIdAndRules.getSecond();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : second) {
                if (Intrinsics.areEqual(((InnerPushExitInfo) obj).getValue(), objFirstOrNull)) {
                    arrayList3.add(obj);
                }
            }
            arrayList2.addAll(arrayList3);
        }
        return arrayList2;
    }

    public final List<InnerPushExitInfo> getShareExitInfo(String groupTag, String typeTag, String templateId) {
        CopyOnWriteArrayList<InnerPushExitInfo> copyOnWriteArrayList;
        Intrinsics.checkNotNullParameter(groupTag, "groupTag");
        Intrinsics.checkNotNullParameter(typeTag, "typeTag");
        Intrinsics.checkNotNullParameter(templateId, "templateId");
        if (preloadDone.get()) {
            ConcurrentHashMap<String, CopyOnWriteArrayList<String>> concurrentHashMap = setIdShareMap;
            if (!concurrentHashMap.isEmpty()) {
                ConcurrentHashMap<String, CopyOnWriteArrayList<InnerPushExitInfo>> concurrentHashMap2 = setRuleMap;
                if (!concurrentHashMap2.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("group_");
                    sb.append(groupTag);
                    CopyOnWriteArrayList<String> copyOnWriteArrayList2 = concurrentHashMap.get(StringBuilderCache.release(sb));
                    if (copyOnWriteArrayList2 != null) {
                        arrayList.addAll(copyOnWriteArrayList2);
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("type_");
                    sb2.append(typeTag);
                    CopyOnWriteArrayList<String> copyOnWriteArrayList3 = concurrentHashMap.get(StringBuilderCache.release(sb2));
                    if (copyOnWriteArrayList3 != null) {
                        arrayList.addAll(copyOnWriteArrayList3);
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("template_id_");
                    sb3.append(templateId);
                    CopyOnWriteArrayList<String> copyOnWriteArrayList4 = concurrentHashMap.get(StringBuilderCache.release(sb3));
                    if (copyOnWriteArrayList4 != null) {
                        arrayList.addAll(copyOnWriteArrayList4);
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Object objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) arrayList);
                    if (objFirstOrNull != null && (copyOnWriteArrayList = concurrentHashMap2.get(objFirstOrNull)) != null) {
                        arrayList2.addAll(copyOnWriteArrayList);
                    }
                    return arrayList2;
                }
            }
            return null;
        }
        return getShareExitInfoDirectly(groupTag, typeTag, templateId);
    }
}
