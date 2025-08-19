package com.bytedance.im.core.internal.utils;

import android.util.Log;
import com.bytedance.im.core.exp.IMSdkCmdV2ArchOpAB;
import com.bytedance.im.core.internal.link.handler.GetUserMsgHandlerV2;
import com.bytedance.im.core.internal.link.handler.notify.processor.user.cmd.CmdMsgProcessUtils;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.proto.GetCmdMessageChainV2RespBody;
import com.bytedance.im.core.proto.GetCmdMessageRespBody;
import com.bytedance.im.core.proto.GetUserMessageRequestBody;
import com.bytedance.im.core.proto.GetUserMessageResponseBody;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.NewMessageNotify;
import com.bytedance.im.core.proto.Request;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CmdMessageChainV2Helper extends MultiInstanceBaseObject {

    public static final class Companion {
    }

    static {
        new Companion();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CmdMessageChainV2Helper(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final long g3(int i) {
        Long l = (Long) getSPUtils().Q3(i, -1L, "cmd_message_chain_v2_index");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecentCmdConvHelper getCmdMessageChainV2Index inboxType ");
        sb.append(i);
        sb.append(" => ");
        sb.append(l);
        logi(StringBuilderCache.release(sb));
        Intrinsics.checkNotNull(l);
        return l.longValue();
    }

    public final void i3(int i, NewMessageNotify notify) {
        Intrinsics.checkNotNullParameter(notify, "notify");
        MessageBody messageBody = notify.message;
        if (messageBody == null || !getCommandMessageHandler().z3(messageBody)) {
            return;
        }
        getCmdPerformanceManager().h3(0, messageBody);
        if (notify.cmd_message_chain_v2_index != null) {
            long jG3 = g3(i);
            Long l = notify.cmd_message_chain_v2_index;
            if (l != null && l.longValue() == jG3) {
                getCmdMsgChainV2ReceivedVersionRangeManager().u3(i, messageBody);
            }
        }
    }

    public final void j3(int i, long j) {
        String stackTraceString;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecentCmdConvHelper setCmdMessageChainV2Index ");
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
        logi(StringBuilderCache.release(sb));
        getSPUtils().X4(i, Long.valueOf(j), "cmd_message_chain_v2_index");
    }

    public final void h3(RequestItem item, GetUserMsgHandlerV2.FetchResult fetchResult) {
        Request request;
        RequestBody requestBody;
        GetUserMessageRequestBody getUserMessageRequestBody;
        Long l;
        Integer num;
        ResponseBody responseBody;
        GetUserMessageResponseBody getUserMessageResponseBody;
        GetCmdMessageChainV2RespBody getCmdMessageChainV2RespBody;
        Integer numValueOf;
        boolean z;
        ResponseBody responseBody2;
        GetUserMessageResponseBody getUserMessageResponseBody2;
        GetCmdMessageRespBody getCmdMessageRespBody;
        Long l2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(fetchResult, "fetchResult");
        if (IMSdkCmdV2ArchOpAB.LIZ(this.imSdkContext) && (request = item.d) != null && (requestBody = request.body) != null && (getUserMessageRequestBody = requestBody.get_user_message) != null && (l = getUserMessageRequestBody.cmd_message_chain_v2_index) != null) {
            l.longValue();
            Response response = item.e;
            if (response != null && (num = response.inbox_type) != null) {
                int iIntValue = num.intValue();
                Response response2 = item.e;
                if (response2 != null && (responseBody = response2.body) != null && (getUserMessageResponseBody = responseBody.get_user_message) != null && (getCmdMessageChainV2RespBody = getUserMessageResponseBody.cmd_message_chain_v2) != null) {
                    long jG3 = g3(iIntValue);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("local cmd chain v2 index ");
                    sb.append(jG3);
                    sb.append(" cmd msg list size ");
                    List<MessageBody> list = getCmdMessageChainV2RespBody.messages;
                    if (list != null) {
                        numValueOf = Integer.valueOf(list.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(" next cmd chain v2 index ");
                    sb.append(getCmdMessageChainV2RespBody.next_cmd_message_chain_v2_index);
                    logi("RecentCmdConvHelper", StringBuilderCache.release(sb));
                    if (jG3 == -1) {
                        logi("RecentCmdConvHelper", "in v1 upgrade to v2 processing, wait to upgrade finish");
                        return;
                    }
                    List<MessageBody> list2 = getCmdMessageChainV2RespBody.messages;
                    if (list2 != null && !list2.isEmpty()) {
                        z = false;
                    } else {
                        z = true;
                    }
                    if (!z) {
                        for (MessageBody messageBody : list2) {
                            getCmdPerformanceManager().h3(5, messageBody);
                            getCmdMsgChainV2ReceivedVersionRangeManager().u3(iIntValue, messageBody);
                        }
                    }
                    HashSet<String> hashSet = new HashSet<>();
                    CmdMsgProcessUtils cmdMsgProcessUtils = getCmdMsgProcessUtils();
                    List<MessageBody> messages = getCmdMessageChainV2RespBody.messages;
                    Intrinsics.checkNotNullExpressionValue(messages, "messages");
                    cmdMsgProcessUtils.h3(iIntValue, messages, 5, hashSet);
                    Long l3 = getCmdMessageChainV2RespBody.next_cmd_message_chain_v2_index;
                    if (l3 != null) {
                        l3.longValue();
                        if (l3.longValue() > jG3) {
                            j3(iIntValue, l3.longValue());
                        }
                    }
                    Boolean bool = getCmdMessageChainV2RespBody.has_more;
                    if (bool != null && bool.booleanValue()) {
                        fetchResult.LJI = getCmdMessageChainV2RespBody.next_cmd_message_chain_v2_index;
                    } else {
                        fetchResult.LJI = null;
                        CmdChainV1MigrateV2Helper cmdChainV1MigrateV2Helper = getCmdChainV1MigrateV2Helper();
                        cmdChainV1MigrateV2Helper.getClass();
                        Response response3 = item.e;
                        if (response3 != null && (responseBody2 = response3.body) != null && (getUserMessageResponseBody2 = responseBody2.get_user_message) != null && (getCmdMessageRespBody = getUserMessageResponseBody2.cmd_messages) != null && (l2 = getCmdMessageRespBody.next_cmd_index) != null) {
                            cmdChainV1MigrateV2Helper.l3(iIntValue, l2.longValue());
                        }
                    }
                    getCmdChainV1MigrateV2Helper().k3(iIntValue, getCmdMessageChainV2RespBody.messages, true);
                }
            }
        }
    }
}
