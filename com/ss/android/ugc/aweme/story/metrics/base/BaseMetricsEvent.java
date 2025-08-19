package com.ss.android.ugc.aweme.story.metrics.base;

import X.InterfaceC411801c9;
import Y.ARunnableS364S0100000_28;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.story.api.model.LogPbBean;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes22.dex */
public abstract class BaseMetricsEvent {
    public final String event;
    public final Map<String, String> params = new HashMap();
    public boolean useJson = false;
    public Map<String, String> extraParams = new HashMap();

    public void buildCommonParams() {
    }

    public abstract void buildParams();

    public final void post() {
        buildCommonParams();
        buildParams();
        this.params.putAll(this.extraParams);
        ARunnableS364S0100000_28 aRunnableS364S0100000_28 = new ARunnableS364S0100000_28(this, 22);
        tryDelayAfterBootFinish(aRunnableS364S0100000_28, new ARunnableS364S0100000_28(aRunnableS364S0100000_28, 23));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$post$0() {
        try {
            if (!this.useJson) {
                TrackerAttributionWrapper.LIZJ(this.event, "com.ss.android.ugc.aweme.story.metrics.base.BaseMetricsEvent", "com.ss.android.ugc.aweme.story.metrics.base.BaseMetricsEvent", "lambda$post$0", "()V", "0", this.params);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sto2.met2.ba.BaseMetricsEvent", "lambda$post$0", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public void setUseJson(boolean z) {
        this.useJson = z;
    }

    public BaseMetricsEvent appendExtraParams(Map<String, String> map) {
        this.extraParams.putAll(map);
        return this;
    }

    public BaseMetricsEvent(String str) {
        this.event = str;
    }

    public void appendLogPbParam(LogPbBean logPbBean) {
        appendParam("log_pb", GsonProtectorUtils.toJson(new Gson(), logPbBean), InterfaceC411801c9.LIZ);
    }

    public static boolean tryDelayAfterBootFinish(Runnable runnable, Runnable runnable2) {
        if (runnable2 != null) {
            runnable2.run();
            return false;
        }
        return false;
    }

    public final void appendParam(String str, String str2, InterfaceC411801c9 interfaceC411801c9) {
        this.params.put(str, interfaceC411801c9.LIZ(str2));
    }
}
