package com.ss.android.ugc.aweme.lego.component;

import android.content.Context;
import com.ss.android.ugc.aweme.lego.business.dynamic.DynamicConfig;
import com.ss.android.ugc.aweme.lego.business.dynamic.UrgencyProvider;
import com.ss.android.ugc.aweme.lego.landing.LandingPageChecker;
import com.ss.android.ugc.aweme.lego.landing.LandingPageFinder;
import com.ss.android.ugc.aweme.lego.process.ProcessProvider;
import com.ss.android.ugc.nimbleworker.scheduler.helper.LockHelper;
import java.util.List;
import java.util.concurrent.Executor;

/* loaded from: classes21.dex */
public interface LegoConfig {
    public static final Companion Companion = Companion.$$INSTANCE;

    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
    }

    Context context();

    DynamicConfig dynamicConfig();

    ExceptionLogger exceptionLogger();

    int getPendingThreadCount();

    int getRunningThreadCount();

    Executor getThreadHighExecutor();

    Executor getThreadLowExecutor();

    Executor getThreadNormalExecutor();

    Executor getThreadRealtimeExecutor();

    LockHelper.IThreadScheduler getThreadScheduler();

    UrgencyProvider getUrgencyProvider();

    List<Runnable> ladingPageCheckFinishCallbacks();

    List<LandingPageFinder> landingPageFinders();

    LandingPageChecker.LandingPageUpdateListener landingPageUpdateListener();

    void notifyTimeout(int i);

    ProcessProvider processProvider();

    StageObserver stageObserver();
}
