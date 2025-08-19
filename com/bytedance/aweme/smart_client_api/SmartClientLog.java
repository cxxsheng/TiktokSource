package com.bytedance.aweme.smart_client_api;

import com.bytedance.aweme.smart_client_api.experiment.SmartClientExperiment;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SmartClientLog {
    public static final SmartClientLog INSTANCE = new SmartClientLog();

    public final void e(String subTag, String msg) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (SmartClientExperiment.isOpenLogSetting()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(subTag);
            sb.append(" - ");
            sb.append(msg);
            CrashlyticsWrapper.log(6, "SmartClientALog", StringBuilderCache.release(sb));
        }
    }

    public final void i(String subTag, String msg) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (SmartClientExperiment.isOpenLogSetting()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(subTag);
            sb.append(" - ");
            sb.append(msg);
            CrashlyticsWrapper.log(4, "SmartClientALog", StringBuilderCache.release(sb));
        }
    }

    public final void w(String subTag, String msg) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (SmartClientExperiment.isOpenLogSetting()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(subTag);
            sb.append(" - ");
            sb.append(msg);
            CrashlyticsWrapper.log(5, "SmartClientALog", StringBuilderCache.release(sb));
        }
    }

    public final void e(String subTag, String msg, Throwable t2) {
        Intrinsics.checkNotNullParameter(subTag, "subTag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(t2, "t");
        if (SmartClientExperiment.isOpenLogSetting()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(subTag);
            sb.append(" - ");
            sb.append(msg);
            CrashlyticsWrapper.log(6, "SmartClientALog", StringBuilderCache.release(sb));
        }
    }
}
