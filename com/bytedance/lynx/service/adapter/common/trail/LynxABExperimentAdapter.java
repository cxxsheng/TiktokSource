package com.bytedance.lynx.service.adapter.common.trail;

import X.InterfaceC1561600qd9;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.base.LLog;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LynxABExperimentAdapter implements InterfaceC1561600qd9 {
    public final String TAG = "LynxABExperimentAdapter";

    @Override // X.InterfaceC1561600qd9
    public String stringValueForTrailKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            return (String) new ExperimentKey(key, String.class, "").LIZ(true);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ly.se.ada.com.trail.LynxABExperimentAdapter", "stringValueForTrailKey", "java/lang/Throwable", ProfileManager.VERSION);
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("experiment may not be initialized,failed to get experimentValue: ");
            sb.append(th);
            LLog.e(str, StringBuilderCache.release(sb));
            return null;
        }
    }
}
