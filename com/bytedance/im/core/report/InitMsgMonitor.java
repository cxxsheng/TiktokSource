package com.bytedance.im.core.report;

import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.IMLogInternal;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.proto.ConsultGetConversationListResponseBody;
import com.bytedance.im.core.proto.ConversationReadInfo;
import com.bytedance.im.core.proto.ConversationReadInfoRespBody;
import com.bytedance.im.core.proto.ConversationRecentMessage;
import com.bytedance.im.core.proto.GetCmdMessageRespBody;
import com.bytedance.im.core.proto.GetRecentMessageRespBody;
import com.bytedance.im.core.proto.GetUserMessageResponseBody;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes37.dex */
public final class InitMsgMonitor {
    public static InitMsgMonitor LJIILIIL;
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZLLL;
    public boolean LJFF;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public static final Companion LJIIL = new Companion();
    public static boolean LJIILJJIL = true;
    public long LIZJ = -1;
    public long LJ = -1;
    public long LJI = -1;
    public int LJII = -1;
    public long LJIIIIZZ = -1;
    public long LJIIIZ = -1;

    public static final class Companion {
    }

    public InitMsgMonitor(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZLLL = -1L;
        this.LIZLLL = System.currentTimeMillis();
    }

    public static void LIZ(final IMSdkContext imSdkContext, final RequestItem requestItem, final String str) {
        boolean z;
        boolean z2;
        boolean zIsEmpty;
        boolean zIsEmpty2;
        boolean zIsEmpty3;
        boolean zIsEmpty4;
        boolean z3;
        boolean z4;
        ResponseBody responseBody;
        GetUserMessageResponseBody getUserMessageResponseBody;
        ConversationReadInfoRespBody conversationReadInfoRespBody;
        List<ConversationReadInfo> list;
        ResponseBody responseBody2;
        GetUserMessageResponseBody getUserMessageResponseBody2;
        GetRecentMessageRespBody getRecentMessageRespBody;
        List<ConversationRecentMessage> list2;
        ResponseBody responseBody3;
        GetUserMessageResponseBody getUserMessageResponseBody3;
        GetCmdMessageRespBody getCmdMessageRespBody;
        List<MessageBody> list3;
        ResponseBody responseBody4;
        GetUserMessageResponseBody getUserMessageResponseBody4;
        ConversationReadInfoRespBody conversationReadInfoRespBody2;
        List<ConversationReadInfo> list4;
        ResponseBody responseBody5;
        GetUserMessageResponseBody getUserMessageResponseBody5;
        GetRecentMessageRespBody getRecentMessageRespBody2;
        List<ConversationRecentMessage> list5;
        ResponseBody responseBody6;
        GetUserMessageResponseBody getUserMessageResponseBody6;
        ConsultGetConversationListResponseBody consultGetConversationListResponseBody;
        List<ConversationRecentMessage> list6;
        ResponseBody responseBody7;
        GetUserMessageResponseBody getUserMessageResponseBody7;
        Boolean bool;
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        boolean z5 = false;
        if (requestItem == null) {
            z = true;
        } else {
            z = false;
        }
        booleanRef.element = z;
        final Ref.IntRef intRef = new Ref.IntRef();
        if (requestItem != null) {
            Response response = requestItem.e;
            if (response != null && (responseBody7 = response.body) != null && (getUserMessageResponseBody7 = responseBody7.get_user_message) != null && (bool = getUserMessageResponseBody7.has_stranger_message) != null) {
                z2 = !bool.booleanValue();
            } else {
                z2 = true;
            }
            Response response2 = requestItem.e;
            if (response2 != null && (responseBody6 = response2.body) != null && (getUserMessageResponseBody6 = responseBody6.get_user_message) != null && (consultGetConversationListResponseBody = getUserMessageResponseBody6.consult_messages) != null && (list6 = consultGetConversationListResponseBody.messages) != null) {
                zIsEmpty = list6.isEmpty();
            } else {
                zIsEmpty = true;
            }
            Response response3 = requestItem.e;
            if (response3 != null && (responseBody5 = response3.body) != null && (getUserMessageResponseBody5 = responseBody5.get_user_message) != null && (getRecentMessageRespBody2 = getUserMessageResponseBody5.messages) != null && (list5 = getRecentMessageRespBody2.messages) != null) {
                zIsEmpty2 = list5.isEmpty();
            } else {
                zIsEmpty2 = true;
            }
            Response response4 = requestItem.e;
            if (response4 != null && (responseBody4 = response4.body) != null && (getUserMessageResponseBody4 = responseBody4.get_user_message) != null && (conversationReadInfoRespBody2 = getUserMessageResponseBody4.read_info) != null && (list4 = conversationReadInfoRespBody2.read_info) != null) {
                zIsEmpty3 = list4.isEmpty();
            } else {
                zIsEmpty3 = true;
            }
            Response response5 = requestItem.e;
            if (response5 != null && (responseBody3 = response5.body) != null && (getUserMessageResponseBody3 = responseBody3.get_user_message) != null && (getCmdMessageRespBody = getUserMessageResponseBody3.cmd_messages) != null && (list3 = getCmdMessageRespBody.messages) != null) {
                zIsEmpty4 = list3.isEmpty();
            } else {
                zIsEmpty4 = true;
            }
            Response response6 = requestItem.e;
            if (response6 != null && (responseBody2 = response6.body) != null && (getUserMessageResponseBody2 = responseBody2.get_user_message) != null && (getRecentMessageRespBody = getUserMessageResponseBody2.thread_messages) != null && (list2 = getRecentMessageRespBody.messages) != null && !list2.isEmpty()) {
                z3 = false;
            } else {
                z3 = true;
            }
            Response response7 = requestItem.e;
            if (response7 != null && (responseBody = response7.body) != null && (getUserMessageResponseBody = responseBody.get_user_message) != null && (conversationReadInfoRespBody = getUserMessageResponseBody.thread_read_info) != null && (list = conversationReadInfoRespBody.read_info) != null && !list.isEmpty()) {
                z4 = false;
            } else {
                z4 = true;
            }
            if (!zIsEmpty2) {
                intRef.element |= 1;
            }
            if (!zIsEmpty4) {
                intRef.element |= 2;
            }
            if (!z2) {
                intRef.element |= 4;
            }
            if (!zIsEmpty3) {
                intRef.element |= 8;
            }
            if (!zIsEmpty) {
                intRef.element |= 16;
            }
            if (!z3) {
                intRef.element |= 32;
            }
            if (!z4) {
                intRef.element |= 64;
            }
            if (z2 && zIsEmpty && zIsEmpty2 && zIsEmpty3 && zIsEmpty4) {
                z5 = true;
            }
            booleanRef.element = z5;
        }
        imSdkContext.LJIL().execute("reportMixChainUsageRate", new ITaskRunnable() { // from class: com.bytedance.im.core.report.InitMsgMonitor$reportApiUsageRate$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                String str2;
                Response response8;
                IMLogInternal iMLogInternal = imSdkContext.getIMLogInternal();
                ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.IMSDK_GENERAL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("get_user_msg_api_usage_rate, isBodyEmpty: ");
                sb.append(booleanRef.element);
                sb.append(' ');
                RequestItem requestItem2 = requestItem;
                if (requestItem2 != null && (response8 = requestItem2.e) != null) {
                    str2 = response8.log_id;
                } else {
                    str2 = null;
                }
                sb.append(str2);
                sb.append(' ');
                sb.append(intRef.element);
                iMLogInternal.logI(imsdkModuleTag, StringBuilderCache.release(sb), null);
                TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(imSdkContext);
                teaEventMonitorBuilder.LIZ = "get_user_msg_api_usage_rate";
                teaEventMonitorBuilder.LIZ(Integer.valueOf(!booleanRef.element ? 1 : 0), "usage");
                String str3 = str;
                if (str3 == null) {
                    str3 = "";
                }
                teaEventMonitorBuilder.LIZ(str3, "from");
                teaEventMonitorBuilder.LIZ(Integer.valueOf(intRef.element), "not_empty_bit");
                teaEventMonitorBuilder.LJ(0.01f);
                return Unit.INSTANCE;
            }
        }, null);
    }

    public final synchronized void LIZIZ(IMSdkContext imSdkContext, float f, boolean z, boolean z2, String landingFrom) {
        int i;
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        Intrinsics.checkNotNullParameter(landingFrom, "landingFrom");
        long j = this.LJ;
        long j2 = this.LIZ;
        long j3 = j - j2;
        long j4 = this.LIZIZ;
        long j5 = j4 - j2;
        long j6 = j - j4;
        long j7 = this.LIZLLL;
        long j8 = j - j7;
        long j9 = j - this.LJIIIZ;
        long j10 = j8 - this.LJIIIIZZ;
        long j11 = j7 - j4;
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(imSdkContext);
        teaEventMonitorBuilder.LIZ = "init_msg_event";
        teaEventMonitorBuilder.LIZ(Long.valueOf(j3), "cost_time_app_start_to_end");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j5), "cost_time_app_start_to_login");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j11), "cost_time_login_to_pull_start");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j6), "cost_time_login_to_pull_end");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j10), "cost_time_deal_resp");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j9), "cost_time_real_end_to_pull_end");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.LJIIIIZZ), "cost_time_response");
        teaEventMonitorBuilder.LIZ(Long.valueOf(j8), "cost_time_pull_to_end");
        teaEventMonitorBuilder.LIZ(Long.valueOf(this.LJI), "page_count");
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(z), "auto_report");
        teaEventMonitorBuilder.LIZ(landingFrom, "landing_from");
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(z2), "launch_login_status");
        if (this.LJFF) {
            i = 1;
        } else {
            i = 0;
        }
        teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "status");
        teaEventMonitorBuilder.LIZ(Integer.valueOf(this.LJII), "inbox_type");
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(this.LJIIJ), "is_new");
        teaEventMonitorBuilder.LIZ(Boolean.valueOf(this.LJIIJJI), "is_finish");
        teaEventMonitorBuilder.LJ(f);
    }
}
