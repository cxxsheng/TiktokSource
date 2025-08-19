package com.bytedance.im.core.report;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.exp.ImPullUserMsgSamplingSettings;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ConsultGetConversationListResponseBody;
import com.bytedance.im.core.proto.ConversationReadInfo;
import com.bytedance.im.core.proto.ConversationReadInfoRespBody;
import com.bytedance.im.core.proto.ConversationRecentMessage;
import com.bytedance.im.core.proto.GetCmdMessageRespBody;
import com.bytedance.im.core.proto.GetRecentMessageRespBody;
import com.bytedance.im.core.proto.GetUserMessageResponseBody;
import com.bytedance.im.core.proto.MessageBody;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;

/* loaded from: classes37.dex */
public final class GetUserMsgV2Monitor extends MultiInstanceBaseObject {
    public static long p;
    public static long q;
    public static final double r;
    public String a;
    public String b;
    public Long c;
    public Long d;
    public Long e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Long f7869m;
    public boolean n;
    public boolean o;

    public static final class Companion {
    }

    static {
        new Companion();
        r = Math.random();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetUserMsgV2Monitor(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void h3(Message message, final String from) {
        final String str;
        Intrinsics.checkNotNullParameter(from, "from");
        if (message != null && !Intrinsics.areEqual(from, "afterIMInit")) {
            Map<String, String> ext = message.getExt();
            if (ext == null || (str = ext.get("im_client_send_msg_time")) == null) {
                Map<String, String> ext2 = message.getExt();
                if (ext2 != null) {
                    str = ext2.get("a:im_client_send_msg_time");
                } else {
                    str = null;
                }
            }
            execute("mob_pull_user_msg_cost_time", new ITaskRunnable() { // from class: com.bytedance.im.core.report.GetUserMsgV2Monitor$onSaveUserMsgEnd$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    Double doubleOrNull;
                    String str2 = str;
                    if (str2 != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str2)) != null) {
                        long jDoubleValue = (long) doubleOrNull.doubleValue();
                        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
                        teaEventMonitorBuilder.LIZ = "mob_pull_user_msg_cost_time";
                        teaEventMonitorBuilder.LIZ(Long.valueOf(System.currentTimeMillis() - jDoubleValue), "cost");
                        teaEventMonitorBuilder.LIZ(from, "from");
                        teaEventMonitorBuilder.LJ(0.01f);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void g3(boolean z, GetUserMessageResponseBody getUserMessageResponseBody) {
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Object obj6;
        Object obj7;
        Object obj8;
        Object obj9;
        int size;
        int size2;
        int iAreEqual;
        int size3;
        int size4;
        int size5;
        ConversationReadInfoRespBody conversationReadInfoRespBody;
        List<ConversationReadInfo> list;
        GetRecentMessageRespBody getRecentMessageRespBody;
        List<ConversationRecentMessage> list2;
        ConsultGetConversationListResponseBody consultGetConversationListResponseBody;
        List<ConversationRecentMessage> list3;
        ConversationReadInfoRespBody conversationReadInfoRespBody2;
        List<ConversationReadInfo> list4;
        GetCmdMessageRespBody getCmdMessageRespBody;
        List<MessageBody> list5;
        GetRecentMessageRespBody getRecentMessageRespBody2;
        List<ConversationRecentMessage> list6;
        if (r >= ImPullUserMsgSamplingSettings.LIZ(this.imSdkContext)) {
            return;
        }
        TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(this.imSdkContext);
        teaEventMonitorBuilder.LIZ = "pull_user_msg";
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj, "is_success");
        teaEventMonitorBuilder.LIZ(this.a, "pull_reason");
        teaEventMonitorBuilder.LIZ(this.b, "from");
        teaEventMonitorBuilder.LIZ(this.c, "first_cold_time");
        teaEventMonitorBuilder.LIZ(this.f7869m, "last_not_connect");
        teaEventMonitorBuilder.LIZ(this.d, "first_time");
        teaEventMonitorBuilder.LIZ(this.e, "last_time");
        if (!this.f) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj2, "req_recent");
        if (!this.g) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj3, "req_recent_left");
        if (!this.h) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj4, "req_recent_right");
        if (!this.i) {
            obj5 = "0";
        } else {
            obj5 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj5, "req_strange");
        if (!this.j) {
            obj6 = "0";
        } else {
            obj6 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj6, "req_markread");
        if (!this.k) {
            obj7 = "0";
        } else {
            obj7 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj7, "req_cmd");
        if (!this.l) {
            obj8 = "0";
        } else {
            obj8 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj8, "req_consult");
        if (!this.n) {
            obj9 = "0";
        } else {
            obj9 = ProfileManager.VERSION;
        }
        teaEventMonitorBuilder.LIZ(obj9, "req_thread");
        if (!this.o) {
            str = "0";
        }
        teaEventMonitorBuilder.LIZ(str, "req_thread_read");
        if (z) {
            int size6 = 0;
            if (getUserMessageResponseBody != null && (getRecentMessageRespBody2 = getUserMessageResponseBody.messages) != null && (list6 = getRecentMessageRespBody2.messages) != null) {
                size = list6.size();
            } else {
                size = 0;
            }
            teaEventMonitorBuilder.LIZ(Integer.valueOf(size), "recent_count");
            if (getUserMessageResponseBody != null && (getCmdMessageRespBody = getUserMessageResponseBody.cmd_messages) != null && (list5 = getCmdMessageRespBody.messages) != null) {
                size2 = list5.size();
            } else {
                size2 = 0;
            }
            teaEventMonitorBuilder.LIZ(Integer.valueOf(size2), "cmd_count");
            if (getUserMessageResponseBody != null) {
                iAreEqual = Intrinsics.areEqual(getUserMessageResponseBody.has_stranger_message, Boolean.TRUE);
            } else {
                iAreEqual = 0;
            }
            teaEventMonitorBuilder.LIZ(Integer.valueOf(iAreEqual), "strange_count");
            if (getUserMessageResponseBody != null && (conversationReadInfoRespBody2 = getUserMessageResponseBody.read_info) != null && (list4 = conversationReadInfoRespBody2.read_info) != null) {
                size3 = list4.size();
            } else {
                size3 = 0;
            }
            teaEventMonitorBuilder.LIZ(Integer.valueOf(size3), "markread_count");
            if (getUserMessageResponseBody != null && (consultGetConversationListResponseBody = getUserMessageResponseBody.consult_messages) != null && (list3 = consultGetConversationListResponseBody.messages) != null) {
                size4 = list3.size();
            } else {
                size4 = 0;
            }
            teaEventMonitorBuilder.LIZ(Integer.valueOf(size4), "consult_count");
            if (getUserMessageResponseBody != null && (getRecentMessageRespBody = getUserMessageResponseBody.thread_messages) != null && (list2 = getRecentMessageRespBody.messages) != null) {
                size5 = list2.size();
            } else {
                size5 = 0;
            }
            teaEventMonitorBuilder.LIZ(Integer.valueOf(size5), "thread_count");
            if (getUserMessageResponseBody != null && (conversationReadInfoRespBody = getUserMessageResponseBody.thread_read_info) != null && (list = conversationReadInfoRespBody.read_info) != null) {
                size6 = list.size();
            }
            teaEventMonitorBuilder.LIZ(Integer.valueOf(size6), "thread_read_count");
        }
        teaEventMonitorBuilder.LJFF();
    }
}
