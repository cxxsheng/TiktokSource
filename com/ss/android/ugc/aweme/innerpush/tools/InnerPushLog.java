package com.ss.android.ugc.aweme.innerpush.tools;

import android.text.TextUtils;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

@Deprecated(message = "弃用，建议使用InnerPushLog2", replaceWith = @ReplaceWith(expression = "InnerPushLog2", imports = {}))
/* loaded from: classes44.dex */
public final class InnerPushLog {
    public static final InnerPushLog INSTANCE = new InnerPushLog();

    @JvmStatic
    public static final void d(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @JvmStatic
    public static final void v(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @JvmStatic
    public static final void e(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        e(msg, null);
    }

    @JvmStatic
    public static final void e(Throwable t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        CrashlyticsWrapper.log(6, "InnerPush", Log.getStackTraceString(t2));
    }

    @JvmStatic
    public static final void e(String msg, Throwable th) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(msg);
            sb.append(": ");
            sb.append(Log.getStackTraceString(th));
            CrashlyticsWrapper.log(6, "InnerPush", StringBuilderCache.release(sb));
            return;
        }
        CrashlyticsWrapper.log(6, "InnerPush", msg);
    }

    @JvmStatic
    public static final void i(String msg, String milestone) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(milestone, "milestone");
        if (!TextUtils.isEmpty(milestone)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[milestone-");
            sb.append(milestone);
            sb.append("] ");
            sb.append(msg);
            msg = StringBuilderCache.release(sb);
        }
        CrashlyticsWrapper.log(4, "InnerPush", msg);
    }

    @JvmStatic
    public static final String getPushSimpleInfo(InnerPushMessage innerPushMessage, InnerPushRequest innerPushRequest) {
        if (innerPushMessage == null) {
            if (innerPushRequest != null) {
                innerPushMessage = innerPushRequest.getInnerPushMessage();
                if (innerPushMessage == null) {
                    if (innerPushRequest != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[ttag=");
                        sb.append(innerPushRequest.getImcTemplateTag());
                        sb.append(", group=");
                        sb.append(innerPushRequest.getImcGroup());
                        sb.append(", type=");
                        sb.append(innerPushRequest.getImcType());
                        sb.append(", tid=");
                        sb.append(innerPushRequest.getImcTemplateID());
                        sb.append(", business=");
                        sb.append(innerPushRequest.getBannerType());
                        sb.append(",id=");
                        sb.append(innerPushRequest.getId());
                        sb.append(']');
                        return StringBuilderCache.release(sb);
                    }
                    return "";
                }
            } else {
                return "";
            }
        }
        return innerPushMessage.getSimplePushInfo();
    }
}
