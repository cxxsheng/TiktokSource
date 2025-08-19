package com.tt.miniapp.business.extra.launchapp.strategy;

import X.C1809170x4S;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.tt.miniapp.business.extra.launchapp.manager.LaunchAppStrategyManager;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public abstract class BaseStrategy {
    public final BdpAppContext appContext;
    public final boolean installed;
    public ConcurrentLinkedDeque<BaseStrategy> mStrategyDeque;
    public final C1809170x4S param;

    public abstract void action(LaunchAppStrategyManager.ResultCallback resultCallback);

    public final BdpAppContext getAppContext() {
        return this.appContext;
    }

    public final boolean getInstalled() {
        return this.installed;
    }

    public final C1809170x4S getParam() {
        return this.param;
    }

    public final BaseStrategy next() {
        ConcurrentLinkedDeque<BaseStrategy> concurrentLinkedDeque = this.mStrategyDeque;
        if (concurrentLinkedDeque != null) {
            return concurrentLinkedDeque.pollFirst();
        }
        return null;
    }

    public final void combine(BaseStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        if (this.mStrategyDeque == null) {
            this.mStrategyDeque = new ConcurrentLinkedDeque<>();
        }
        ConcurrentLinkedDeque<BaseStrategy> concurrentLinkedDeque = this.mStrategyDeque;
        if (concurrentLinkedDeque != null) {
            concurrentLinkedDeque.add(strategy);
        }
    }

    public BaseStrategy(BdpAppContext appContext, C1809170x4S param, boolean z) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(param, "param");
        this.appContext = appContext;
        this.param = param;
        this.installed = z;
    }
}
