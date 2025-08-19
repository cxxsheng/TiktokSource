package com.ss.android.ugc.aweme.lego.business.dynamic;

import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.nimbleworker.Condition;
import com.ss.android.ugc.nimbleworker.ResourceType;
import com.ss.android.ugc.nimbleworker.ScheduleType;
import com.ss.android.ugc.nimbleworker.scheduler.ScheduleInfo;
import com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class TaskScheduleConfig implements ScheduleTaskHelper.Provider {
    public static volatile UrgencyProvider urgencyProvider;
    public static final TaskScheduleConfig INSTANCE = new TaskScheduleConfig();
    public static final Lazy repoNameForR$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(986));
    public static final Lazy repoNameForW$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(987));
    public static final Lazy currentRepo$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(985));
    public static final CodeScheduleInfo UNKNOWN_INFO = new CodeScheduleInfo() { // from class: com.ss.android.ugc.aweme.lego.business.dynamic.TaskScheduleConfig$UNKNOWN_INFO$1
        @Override // com.ss.android.ugc.aweme.lego.business.dynamic.CodeScheduleInfo
        public CodeScheduleInfo codeInfo(int i, int[] currentCodes) {
            Intrinsics.checkNotNullParameter(currentCodes, "currentCodes");
            return null;
        }

        @Override // com.ss.android.ugc.nimbleworker.scheduler.ScheduleInfo
        public Condition condition() {
            return null;
        }

        @Override // com.ss.android.ugc.nimbleworker.scheduler.ScheduleInfo
        public int priorityOffset() {
            return 0;
        }

        @Override // com.ss.android.ugc.nimbleworker.scheduler.ScheduleInfo
        public ResourceType resourceType() {
            return null;
        }

        @Override // com.ss.android.ugc.nimbleworker.scheduler.ScheduleInfo
        public ScheduleType scheduleType() {
            return null;
        }

        @Override // com.ss.android.ugc.nimbleworker.scheduler.ScheduleInfo
        public boolean sessionStart() {
            return false;
        }

        @Override // com.ss.android.ugc.nimbleworker.scheduler.ScheduleInfo
        public SessionStrategy sessionStrategy() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.lego.business.dynamic.CodeScheduleInfo
        public boolean valid() {
            return false;
        }
    };
    public static final Lazy configMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(984));

    public final CodeScheduleInfo getUNKNOWN_INFO() {
        return UNKNOWN_INFO;
    }

    public final void init() {
        getConfigMap();
    }

    private final ConcurrentHashMap<String, ScheduleInfo> getConfigMap() {
        return (ConcurrentHashMap) configMap$delegate.getValue();
    }

    public final int getCurrentRepo() {
        return ((Number) currentRepo$delegate.getValue()).intValue();
    }

    public final Keva getRepoNameForR() {
        Object value = repoNameForR$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public final Keva getRepoNameForW() {
        Object value = repoNameForW$delegate.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Keva) value;
    }

    public final void syncRepoResult() {
        Keva kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
        if (INSTANCE.getCurrentRepo() > 0) {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("task_schedule_config_tag", kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("task_schedule_config_tag_2", 0L) + 1);
        } else {
            kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.storeLong("task_schedule_config_tag_2", kevaCom_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo.getLong("task_schedule_config_tag", 0L) + 1);
        }
    }

    public final void setUrgencyProvider(UrgencyProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        urgencyProvider = provider;
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper.Provider
    public Condition getCondition(String str) {
        ScheduleInfo scheduleInfo;
        if (str == null || (scheduleInfo = INSTANCE.getScheduleInfo(str)) == null) {
            return null;
        }
        return scheduleInfo.condition();
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper.Provider
    public ResourceType getResourceType(String str) {
        ScheduleInfo scheduleInfo;
        if (str == null || (scheduleInfo = INSTANCE.getScheduleInfo(str)) == null) {
            return null;
        }
        return scheduleInfo.resourceType();
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper.Provider
    public ScheduleType getScheduleType(String str) {
        ScheduleInfo scheduleInfo;
        if (str == null || (scheduleInfo = INSTANCE.getScheduleInfo(str)) == null) {
            return null;
        }
        return scheduleInfo.scheduleType();
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper.Provider
    public SessionStrategy getSessionStrategy(String str) {
        ScheduleInfo scheduleInfo;
        if (str == null || (scheduleInfo = INSTANCE.getScheduleInfo(str)) == null) {
            return null;
        }
        return scheduleInfo.sessionStrategy();
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper.Provider
    public boolean hasConfig(String str) {
        if (str == null || INSTANCE.getScheduleInfo(str) == null) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper.Provider
    public boolean isSessionStart(String str) {
        ScheduleInfo scheduleInfo;
        if (str == null || (scheduleInfo = INSTANCE.getScheduleInfo(str)) == null) {
            return false;
        }
        return scheduleInfo.sessionStart();
    }

    @Override // com.ss.android.ugc.nimbleworker.scheduler.helper.ScheduleTaskHelper.Provider
    public int getPriorityOffset(String str) {
        ScheduleInfo scheduleInfo;
        Integer numValueOf;
        if (str != null && (scheduleInfo = INSTANCE.getScheduleInfo(str)) != null && (numValueOf = Integer.valueOf(scheduleInfo.priorityOffset())) != null) {
            return numValueOf.intValue();
        }
        return 0;
    }

    private final ScheduleInfo getScheduleInfo(String str) {
        ScheduleInfo scheduleInfo = getConfigMap().get(str);
        if (Intrinsics.areEqual(scheduleInfo, UNKNOWN_INFO)) {
            ScheduleInfoImpl scheduleInfoImpl = new ScheduleInfoImpl(str, null, urgencyProvider);
            getConfigMap().put(str, scheduleInfoImpl);
            return scheduleInfoImpl;
        }
        return scheduleInfo;
    }
}
