package com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils;

import X.C385001Uv;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("enable_applog_event_observer_exec_async")
/* loaded from: classes.dex */
public final class AppLogEventObserverExecAsyncOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((AppLogEventObserverExecAsyncOpt$isEnable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.feed.plato.business.experience.statistics.utils.AppLogEventObserverExecAsyncOpt$isEnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            C385001Uv c385001UvLJ = C385001Uv.LJ("ab_repo_cold_boot");
            Lazy lazy = AppLogEventObserverExecAsyncOpt.LIZ;
            return Boolean.valueOf(c385001UvLJ.LIZ("enable_applog_event_observer_exec_async", "com/ss/android/ugc/aweme/feed/plato/business/experience/statistics/utils/AppLogEventObserverExecAsyncOpt", "default", false));
        }
    });
}
