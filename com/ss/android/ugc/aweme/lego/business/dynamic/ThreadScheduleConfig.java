package com.ss.android.ugc.aweme.lego.business.dynamic;

import com.ss.android.ugc.aweme.lego.experiment.CpuScheduleInfo;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ThreadScheduleConfig {
    public static final ThreadScheduleConfig INSTANCE = new ThreadScheduleConfig();
    public static final ThreadScheduleConfig$UNKNOWN_INFO$1 UNKNOWN_INFO = new ThreadScheduleInfo() { // from class: com.ss.android.ugc.aweme.lego.business.dynamic.ThreadScheduleConfig$UNKNOWN_INFO$1
        @Override // com.ss.android.ugc.aweme.lego.business.dynamic.ThreadScheduleInfo
        public CpuScheduleInfo cpuInfo() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.lego.business.dynamic.ThreadScheduleInfo
        public CpuScheduleInfo cpuInfoAfter() {
            return null;
        }

        @Override // com.ss.android.ugc.aweme.lego.business.dynamic.ThreadScheduleInfo
        public boolean sessionStart() {
            return false;
        }

        @Override // com.ss.android.ugc.aweme.lego.business.dynamic.ThreadScheduleInfo
        public SessionStrategy sessionStrategy() {
            return null;
        }
    };
    public static final Lazy configMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(988));

    public final void init() {
        getConfigMap();
    }

    private final ConcurrentHashMap<String, ThreadScheduleInfo> getConfigMap() {
        return (ConcurrentHashMap) configMap$delegate.getValue();
    }

    public final CpuScheduleInfo getCpuInfo(String str) {
        ThreadScheduleInfo scheduleInfo;
        if (str == null || (scheduleInfo = INSTANCE.getScheduleInfo(str)) == null) {
            return null;
        }
        return scheduleInfo.cpuInfo();
    }

    public final CpuScheduleInfo getCpuInfoAfter(String str) {
        ThreadScheduleInfo scheduleInfo;
        if (str == null || (scheduleInfo = INSTANCE.getScheduleInfo(str)) == null) {
            return null;
        }
        return scheduleInfo.cpuInfoAfter();
    }

    public final SessionStrategy getSessionStrategy(String str) {
        ThreadScheduleInfo scheduleInfo;
        if (str == null || (scheduleInfo = INSTANCE.getScheduleInfo(str)) == null) {
            return null;
        }
        return scheduleInfo.sessionStrategy();
    }

    public final boolean hasConfig(String str) {
        if (str == null || INSTANCE.getScheduleInfo(str) == null) {
            return false;
        }
        return true;
    }

    public final boolean isSessionStart(String str) {
        ThreadScheduleInfo scheduleInfo;
        if (str == null || (scheduleInfo = INSTANCE.getScheduleInfo(str)) == null) {
            return false;
        }
        return scheduleInfo.sessionStart();
    }

    private final ThreadScheduleInfo getScheduleInfo(String str) {
        ThreadScheduleInfo threadScheduleInfo = getConfigMap().get(str);
        if (Intrinsics.areEqual(threadScheduleInfo, UNKNOWN_INFO)) {
            ThreadScheduleInfoImpl threadScheduleInfoImpl = new ThreadScheduleInfoImpl(str);
            getConfigMap().put(str, threadScheduleInfoImpl);
            return threadScheduleInfoImpl;
        }
        return threadScheduleInfo;
    }
}
