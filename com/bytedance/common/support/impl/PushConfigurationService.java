package com.bytedance.common.support.impl;

import X.C0HAY;
import X.C0HKM;
import X.C0HZA;
import X.C441590HDe;
import android.app.Application;
import android.util.Log;
import com.bytedance.common.model.PushCommonConfiguration;
import com.bytedance.common.push.interfaze.IPushCommonInitConfigProvider;
import com.bytedance.common.support.service.IPushConfigurationService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.message.util.ToolUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class PushConfigurationService implements IPushConfigurationService {
    public volatile PushCommonConfiguration mPushCommonConfiguration;
    public PushCommonConfiguration mDefaultPushCommonConfiguration = new PushCommonConfiguration();
    public final List<Runnable> mRunAfterInitTask = new ArrayList();
    public long mProcessStartTimeStamp = System.currentTimeMillis();

    @Override // com.bytedance.common.support.service.IPushConfigurationService
    public long getCurProcessStartTimeStamp() {
        return this.mProcessStartTimeStamp;
    }

    @Override // com.bytedance.common.support.service.IPushConfigurationService
    public boolean hasInjectedConfiguration() {
        if (getConfiguration() != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.common.support.service.IPushConfigurationService
    public boolean keepOldInitTimeCost() {
        if (!ToolUtils.LJJIFFI(getConfiguration().mApplication)) {
            return true;
        }
        return !getConfiguration().mIPushCommonConfiguration.optMainProcessInitTimeCost();
    }

    @Override // com.bytedance.common.support.service.IPushConfigurationService
    public boolean keepOldInitTimeCostV2() {
        if (!ToolUtils.LJJIFFI(getConfiguration().mApplication)) {
            return true;
        }
        return !getConfiguration().mIPushCommonConfiguration.optMainProcessInitTimeCostV2();
    }

    private PushCommonConfiguration getConfiguration() {
        IPushCommonInitConfigProvider iPushCommonInitConfigProvider;
        if (this.mPushCommonConfiguration == null) {
            synchronized (this) {
                if (this.mPushCommonConfiguration == null && (iPushCommonInitConfigProvider = (IPushCommonInitConfigProvider) C0HKM.LIZ(IPushCommonInitConfigProvider.class)) != null) {
                    this.mPushCommonConfiguration = iPushCommonInitConfigProvider.getConfiguration();
                }
            }
        }
        return this.mPushCommonConfiguration;
    }

    @Override // com.bytedance.common.support.service.IPushConfigurationService
    public PushCommonConfiguration getPushCommonConfiguration() {
        Application application;
        if (getConfiguration() == null) {
            if (this.mDefaultPushCommonConfiguration.mApplication == null && (application = C0HAY.LIZ) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[getPushCommonConfiguration]use mDefaultPushCommonConfiguration because mPushCommonConfiguration is null and app is not null,stack is ");
                sb.append(Log.getStackTraceString(new Throwable()));
                C0HZA.LJIIIZ("PushConfigurationService", StringBuilderCache.release(sb));
                this.mDefaultPushCommonConfiguration.mApplication = application;
            }
            C441590HDe.LIZ(new Throwable(), "error when getPushCommonConfiguration,mPushCommonConfiguration is null");
            return this.mDefaultPushCommonConfiguration;
        }
        return getConfiguration();
    }

    @Override // com.bytedance.common.support.service.IPushConfigurationService
    public void runAfterInit(Runnable runnable) {
        if (hasInjectedConfiguration()) {
            C0HZA.LIZ("runAfterInit: has initEd,execute task");
            runnable.run();
        } else {
            synchronized (this.mRunAfterInitTask) {
                C0HZA.LIZ("runAfterInit: not initEd,add task to list");
                this.mRunAfterInitTask.add(runnable);
            }
        }
    }

    @Override // com.bytedance.common.support.service.IPushConfigurationService
    public void injectConfiguration(PushCommonConfiguration pushCommonConfiguration) {
        this.mPushCommonConfiguration = pushCommonConfiguration;
        C0HZA.LIZ("on init,try execute AfterInitTask");
        synchronized (this.mRunAfterInitTask) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sRunAfterSmpInitTask.size is ");
            sb.append(this.mRunAfterInitTask.size());
            C0HZA.LIZ(StringBuilderCache.release(sb));
            Iterator<Runnable> it = this.mRunAfterInitTask.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            this.mRunAfterInitTask.clear();
        }
    }
}
