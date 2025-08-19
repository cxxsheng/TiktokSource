package com.ss.android.ugc.aweme.innerpush.tools;

import android.util.Log;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class InnerPushLog2 {
    public static final InnerPushLog2 INSTANCE = new InnerPushLog2();

    @JvmStatic
    public static final void discard(String msg, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.MILESTONE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[discard] ");
        sb.append(msg);
        i(innerPushModuleTag, StringBuilderCache.release(sb), map);
    }

    public final Map<String, Object> getPushSimpleInfo(InnerPushMessage innerPushMessage, InnerPushRequest innerPushRequest) {
        TraceLog traceLog = null;
        Long lValueOf = null;
        if (innerPushMessage == null) {
            if (innerPushRequest != null) {
                innerPushMessage = innerPushRequest.getInnerPushMessage();
                if (innerPushMessage == null) {
                    if (innerPushRequest != null) {
                        Pair[] pairArr = new Pair[7];
                        TraceLog traceLog2 = innerPushRequest.getTraceLog();
                        if (traceLog2 != null) {
                            lValueOf = Long.valueOf(traceLog2.LIZ);
                        }
                        pairArr[0] = TuplesKt.to("opID", lValueOf);
                        pairArr[1] = TuplesKt.to("ttag", innerPushRequest.getImcTemplateTag());
                        pairArr[2] = TuplesKt.to("group", innerPushRequest.getImcGroup());
                        pairArr[3] = TuplesKt.to("type", innerPushRequest.getImcType());
                        pairArr[4] = TuplesKt.to("tid", Long.valueOf(innerPushRequest.getImcTemplateID()));
                        pairArr[5] = TuplesKt.to("business", innerPushRequest.getBannerType());
                        pairArr[6] = TuplesKt.to("id", innerPushRequest.getId());
                        return MapsKt__MapsKt.mapOf(pairArr);
                    }
                }
            }
            return null;
        }
        if (innerPushMessage.getTraceLog() == null) {
            if (innerPushRequest != null) {
                traceLog = innerPushRequest.getTraceLog();
            }
            innerPushMessage.setTraceLog(traceLog);
        }
        return innerPushMessage.getSimplePushInfoMap();
    }

    @JvmStatic
    public static final void d(InnerPushModuleTag tag, String msg, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @JvmStatic
    public static final void i(InnerPushModuleTag tag, String msg, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        IMLog2.LJIIJ(tag, msg, map);
    }

    @JvmStatic
    public static final void v(InnerPushModuleTag tag, String msg, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
    }

    @JvmStatic
    public static final void e(InnerPushModuleTag tag, String msg, Map<String, ? extends Object> map, Throwable th) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (th != null) {
            if (msg.length() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Trace: ");
                sb.append(Log.getStackTraceString(th));
                msg = StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(msg);
                sb2.append(", Trace: ");
                sb2.append(Log.getStackTraceString(th));
                msg = StringBuilderCache.release(sb2);
            }
        }
        if (map == null) {
            IMLog2.LIZJ(tag, msg);
        } else {
            IMLog2.LJ(tag, msg, map);
        }
    }
}
