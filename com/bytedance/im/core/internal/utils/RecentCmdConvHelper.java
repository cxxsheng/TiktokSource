package com.bytedance.im.core.internal.utils;

import android.util.Log;
import com.bytedance.im.core.exp.IMSdkCmdV2ArchOpAB;
import com.bytedance.im.core.internal.link.handler.GetRecentCmdConvHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.proto.GetUserMessageResponseBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RecentCmdConvHelper extends MultiInstanceBaseObject {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentCmdConvHelper(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final long g3(int i) {
        Long l = (Long) getSPUtils().Q3(i, -1L, "recent_cmd_conv_version");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRecentCmdConvVersion inboxType ");
        sb.append(i);
        sb.append(" => ");
        sb.append(l);
        logi("RecentCmdConvHelper", StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    public final void h3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        GetUserMessageResponseBody getUserMessageResponseBody;
        Long l;
        Integer num;
        if (IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext) && requestItem != null && (response = requestItem.e) != null && (responseBody = response.body) != null && (getUserMessageResponseBody = responseBody.get_user_message) != null && (l = getUserMessageResponseBody.max_cmd_message_conv_version) != null) {
            long jLongValue = l.longValue();
            Response response2 = requestItem.e;
            if (response2 != null && (num = response2.inbox_type) != null) {
                int iIntValue = num.intValue();
                long jG3 = g3(iIntValue);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("local version ");
                sb.append(jG3);
                sb.append(" server version ");
                sb.append(jLongValue);
                logi("RecentCmdConvHelper", StringBuilderCache.release(sb));
                if (jG3 == -1) {
                    logi("RecentCmdConvHelper", "in v1 upgrade to v2 processing, wait to upgrade finish");
                } else if (jLongValue > jG3) {
                    ((GetRecentCmdConvHandler) getInstance(GetRecentCmdConvHandler.class)).F3(iIntValue, jG3);
                }
            }
        }
    }

    public final void i3(int i, long j) {
        String stackTraceString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRecentCmdConvVersion inboxType ");
        sb.append(i);
        sb.append(" => ");
        sb.append(j);
        sb.append(' ');
        if (j == -1) {
            stackTraceString = Log.getStackTraceString(new Exception());
        } else {
            stackTraceString = "";
        }
        sb.append(stackTraceString);
        logi("RecentCmdConvHelper", StringBuilderCache.release(sb));
        getSPUtils().X4(i, Long.valueOf(j), "recent_cmd_conv_version");
    }
}
