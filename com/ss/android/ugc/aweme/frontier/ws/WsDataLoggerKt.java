package com.ss.android.ugc.aweme.frontier.ws;

import X.C1DF5;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes44.dex */
public final class WsDataLoggerKt {
    public static final String toSimpleString(C1DF5 c1df5) {
        if (c1df5 == null) {
            return "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("service:");
        sb.append(c1df5.LIZJ);
        sb.append(",method:");
        sb.append(c1df5.LIZLLL);
        sb.append(",seqId:");
        sb.append(c1df5.LIZIZ);
        sb.append(",logId:");
        sb.append(0L);
        return StringBuilderCache.release(sb);
    }

    public static final String toSimpleString(WsChannelMsg wsChannelMsg) {
        if (wsChannelMsg == null) {
            return "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("service:");
        sb.append(wsChannelMsg.getService());
        sb.append(",method:");
        sb.append(wsChannelMsg.getMethod());
        sb.append(",seqId:");
        sb.append(wsChannelMsg.getSeqId());
        sb.append(",logId:");
        sb.append(wsChannelMsg.getLogId());
        return StringBuilderCache.release(sb);
    }
}
