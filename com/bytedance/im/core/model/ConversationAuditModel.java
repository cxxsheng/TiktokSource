package com.bytedance.im.core.model;

import X.C399110Fe6;
import X.C399370FeW;
import X.C532270KnO;
import X.InterfaceC561960LuB;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.internal.link.handler.ACKConversationApplyHandler;
import com.bytedance.im.core.internal.link.handler.ClearUnReadConversationApplyHandler;
import com.bytedance.im.core.internal.link.handler.GetConversationAuditListHandler;
import com.bytedance.im.core.internal.link.handler.GetConversationAuditSwitchHandler;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.MultiAckConversationApplyHandler;
import com.bytedance.im.core.internal.link.handler.UpdateConversationAuditSwitchHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.ConversationAuditUnReadResult;
import com.bytedance.im.core.proto.AckConversationApplyRequestBody;
import com.bytedance.im.core.proto.ApplyStatusCode;
import com.bytedance.im.core.proto.BatchGetConversationAuditUnreadRequestBody;
import com.bytedance.im.core.proto.BatchGetConversationAuditUnreadResponseBody;
import com.bytedance.im.core.proto.ClearConversationAuditUnreadRequestBody;
import com.bytedance.im.core.proto.GetConversationAuditListRequestBody;
import com.bytedance.im.core.proto.GetConversationAuditSwitchRequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MultiAckConversationApplyRequestBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.UpdateConversationAuditSwitchRequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationAuditModel extends MultiInstanceBaseObject implements InterfaceC561960LuB {
    @Override // X.InterfaceC561960LuB
    public final void LLJLILLLLZIIL() {
        ClearUnReadConversationApplyHandler clearUnReadConversationApplyHandler = new ClearUnReadConversationApplyHandler(this.imSdkContext, null);
        ClearConversationAuditUnreadRequestBody clearConversationAuditUnreadRequestBody = new ClearConversationAuditUnreadRequestBody(null);
        RequestBody.Builder builder = new RequestBody.Builder();
        builder.clear_conversation_audit_unread_body(clearConversationAuditUnreadRequestBody);
        clearUnReadConversationApplyHandler.B3(0, builder.build(), new Object[0]);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConversationAuditModel(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
    }

    @Override // X.InterfaceC561960LuB
    public final void i1(Long l) {
        ClearUnReadConversationApplyHandler clearUnReadConversationApplyHandler = new ClearUnReadConversationApplyHandler(this.imSdkContext, null);
        ClearConversationAuditUnreadRequestBody clearConversationAuditUnreadRequestBody = new ClearConversationAuditUnreadRequestBody(l);
        RequestBody.Builder builder = new RequestBody.Builder();
        builder.clear_conversation_audit_unread_body(clearConversationAuditUnreadRequestBody);
        clearUnReadConversationApplyHandler.B3(0, builder.build(), new Object[0]);
    }

    @Override // X.InterfaceC561960LuB
    public final void LLZZLLIL(final C532270KnO c532270KnO, List conversationIdList) {
        Intrinsics.checkNotNullParameter(conversationIdList, "conversationIdList");
        final IMSdkContext iMSdkContext = this.imSdkContext;
        IMBaseHandler<ConversationAuditUnReadResult> iMBaseHandler = new IMBaseHandler<ConversationAuditUnReadResult>(iMSdkContext, c532270KnO) { // from class: X.14dz
            @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
            public final boolean z3(RequestItem item) {
                Intrinsics.checkNotNullParameter(item, "item");
                if (item.e != null && item.e.body != null && item.e.body.batch_get_conversation_audit_unread_body != null) {
                    return true;
                }
                return false;
            }

            {
                int value = IMCMD.BATCH_GET_CONVERSATION_AUDIT_UNREAD.getValue();
            }

            @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
            public final void x3(RequestItem item, Runnable doneCall) {
                Intrinsics.checkNotNullParameter(item, "item");
                Intrinsics.checkNotNullParameter(doneCall, "doneCall");
                String str = item.e.log_id;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handleResponse logId ");
                sb.append(str);
                logi(StringBuilderCache.release(sb));
                if (item.p3() && z3(item)) {
                    BatchGetConversationAuditUnreadResponseBody batchGetConversationAuditUnreadResponseBody = item.e.body.batch_get_conversation_audit_unread_body;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("handleResponse Success, unReadCount = ");
                    sb2.append(batchGetConversationAuditUnreadResponseBody.unread_count);
                    sb2.append(" &lastApply is null = ");
                    logi(StringBuilderCache.release(sb2));
                    n3(new ConversationAuditUnReadResult(batchGetConversationAuditUnreadResponseBody.unread_count));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("handleResponse Failed, code = ");
                sb3.append(item.h);
                sb3.append(" &status = ");
                sb3.append(item.getStatus());
                sb3.append(" &checkCode = ");
                sb3.append(item.getCheckCode());
                sb3.append(" &checkMsg = ");
                sb3.append(item.getCheckMsg());
                sb3.append(" &logId = ");
                sb3.append(item.LJLLI());
                logi(StringBuilderCache.release(sb3));
                IMMonitor.LJI(item, false).LIZ();
                k3(item);
            }
        };
        HashMap map = new HashMap();
        map.put("with_user_prompt_info", "0");
        BatchGetConversationAuditUnreadRequestBody.Builder builder = new BatchGetConversationAuditUnreadRequestBody.Builder();
        builder.biz_ext(map);
        builder.conv_short_id(conversationIdList);
        BatchGetConversationAuditUnreadRequestBody batchGetConversationAuditUnreadRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.batch_get_conversation_audit_unread(batchGetConversationAuditUnreadRequestBodyBuild);
        iMBaseHandler.B3(0, builder2.build(), new Object[0]);
    }

    @Override // X.InterfaceC561960LuB
    public final void N0(List applyList, IRequestListener2 iRequestListener2) {
        Intrinsics.checkNotNullParameter(applyList, "applyList");
        MultiAckConversationApplyHandler multiAckConversationApplyHandler = new MultiAckConversationApplyHandler(this.imSdkContext, iRequestListener2);
        MultiAckConversationApplyRequestBody.Builder builder = new MultiAckConversationApplyRequestBody.Builder();
        builder.apply_list(applyList);
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.multi_ack_conversation_apply_body(builder.build());
        multiAckConversationApplyHandler.B3(0, builder2.build(), new Object[0]);
    }

    @Override // X.InterfaceC561960LuB
    public final void LJLJL(long j, boolean z, IRequestListener iRequestListener) {
        ApplyStatusCode applyStatusCode;
        ACKConversationApplyHandler aCKConversationApplyHandler = new ACKConversationApplyHandler(this.imSdkContext, iRequestListener);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ACKConversationApplyHandler, applyId = ");
        sb.append(j);
        sb.append(" &status = ");
        sb.append(z);
        sb.append(" &bizExt = ");
        sb.append((String) null);
        aCKConversationApplyHandler.logd(StringBuilderCache.release(sb));
        AckConversationApplyRequestBody.Builder builder = new AckConversationApplyRequestBody.Builder();
        builder.apply_id(Long.valueOf(j));
        if (z) {
            applyStatusCode = ApplyStatusCode.AGREE;
        } else {
            applyStatusCode = ApplyStatusCode.DENY;
        }
        builder.apply_status(applyStatusCode);
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.ack_conversation_apply_body(builder.build());
        aCKConversationApplyHandler.B3(0, builder2.build(), new Object[0]);
    }

    @Override // X.InterfaceC561960LuB
    public final void v(int i, long j, C399110Fe6 c399110Fe6) {
        GetConversationAuditSwitchHandler getConversationAuditSwitchHandler = new GetConversationAuditSwitchHandler(this.imSdkContext, c399110Fe6);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetConversationAuditSwitchHandler, conversationShortId = ");
        sb.append(j);
        sb.append(" &conversationType = ");
        sb.append(i);
        getConversationAuditSwitchHandler.logd(StringBuilderCache.release(sb));
        GetConversationAuditSwitchRequestBody.Builder builder = new GetConversationAuditSwitchRequestBody.Builder();
        builder.conv_short_id(Long.valueOf(j));
        builder.conversation_type(Integer.valueOf(i));
        GetConversationAuditSwitchRequestBody getConversationAuditSwitchRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_conversation_audit_switch_body(getConversationAuditSwitchRequestBodyBuild);
        getConversationAuditSwitchHandler.B3(0, builder2.build(), new Object[0]);
    }

    @Override // X.InterfaceC561960LuB
    public final void LLLLLZL(long j, int i, long j2, IRequestListener<ConversationAuditListResult> iRequestListener) {
        GetConversationAuditListHandler getConversationAuditListHandler = new GetConversationAuditListHandler(this.imSdkContext, iRequestListener);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetConversationAuditListHandler, request cursor = ");
        sb.append(j);
        sb.append(" &limit = ");
        sb.append(i);
        sb.append(" conversationShortId ");
        sb.append(j2);
        getConversationAuditListHandler.logd(StringBuilderCache.release(sb));
        GetConversationAuditListRequestBody.Builder builder = new GetConversationAuditListRequestBody.Builder();
        builder.cursor(Long.valueOf(j));
        builder.limit(Integer.valueOf(i));
        builder.conv_short_id(Long.valueOf(j2));
        GetConversationAuditListRequestBody getConversationAuditListRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_conversation_audit_list_body(getConversationAuditListRequestBodyBuild);
        getConversationAuditListHandler.B3(0, builder2.build(), new Object[0]);
    }

    @Override // X.InterfaceC561960LuB
    public final void n(long j, int i, boolean z, C399370FeW c399370FeW) {
        UpdateConversationAuditSwitchHandler updateConversationAuditSwitchHandler = new UpdateConversationAuditSwitchHandler(this.imSdkContext, c399370FeW);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateConversationAuditSwitchHandler, conversationShortId = ");
        sb.append(j);
        sb.append(" &conversationType = ");
        sb.append(i);
        sb.append(" &openAuditSwitch = ");
        sb.append(z);
        updateConversationAuditSwitchHandler.logd(StringBuilderCache.release(sb));
        UpdateConversationAuditSwitchRequestBody.Builder builder = new UpdateConversationAuditSwitchRequestBody.Builder();
        builder.conv_short_id(Long.valueOf(j));
        builder.conversation_type(Integer.valueOf(i));
        builder.switch_status(Boolean.valueOf(z));
        UpdateConversationAuditSwitchRequestBody updateConversationAuditSwitchRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.update_conversation_audit_switch_body(updateConversationAuditSwitchRequestBodyBuild);
        updateConversationAuditSwitchHandler.B3(0, builder2.build(), new Object[0]);
    }
}
