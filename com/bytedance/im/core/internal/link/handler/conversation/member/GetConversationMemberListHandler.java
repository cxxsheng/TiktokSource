package com.bytedance.im.core.internal.link.handler.conversation.member;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.client.mi.AbstractMultiInstanceObject;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkGetConvMemberListLimitSettings;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.proto.GetConversationMemberListRequestBody;
import com.bytedance.im.core.proto.GetConversationMemberListResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.proto.SyncScene;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetConversationMemberListHandler extends BaseGetConversationMemberListHandler<GetConvMemberListResult> {
    public long d;
    public HashMap<Long, Member> e;
    public String f;
    public ProcessResult g;
    public Conversation h;

    @Override // com.bytedance.im.core.internal.link.handler.conversation.member.BaseGetConversationMemberListHandler
    public final String H3() {
        return "GetConvMemberList";
    }

    @Override // com.bytedance.im.core.internal.link.handler.conversation.member.BaseGetConversationMemberListHandler, com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.conversation.member.BaseGetConversationMemberListHandler
    public final HashMap<Long, Member> F3(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        return this.e;
    }

    @Override // com.bytedance.im.core.internal.link.handler.conversation.member.BaseGetConversationMemberListHandler
    public final long G3(String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        return this.d;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        GetConversationMemberListResponseBody getConversationMemberListResponseBody;
        if (requestItem != null && (response = requestItem.e) != null && (responseBody = response.body) != null && (getConversationMemberListResponseBody = responseBody.get_conversation_member_list_body) != null && getConversationMemberListResponseBody.member_list != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.conversation.member.BaseGetConversationMemberListHandler
    public final void L3(long j, String convId) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        this.d = j;
    }

    @Override // com.bytedance.im.core.internal.link.handler.conversation.member.BaseGetConversationMemberListHandler
    public final void K3(String convId, HashMap<Long, Member> convMemberMap) {
        Intrinsics.checkNotNullParameter(convId, "convId");
        Intrinsics.checkNotNullParameter(convMemberMap, "convMemberMap");
        this.e = convMemberMap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetConversationMemberListHandler(IMSdkContext imSdkContext, IRequestListener<GetConvMemberListResult> iRequestListener) {
        super(IMCMD.GET_CONVERSATION_MEMBER_LIST.getValue(), imSdkContext, iRequestListener);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.d = -1L;
        this.f = "";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:48:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:77:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v10, types: [boolean] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v8 */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(com.bytedance.im.core.internal.queue.RequestItem r29, java.lang.Runnable r30) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.conversation.member.GetConversationMemberListHandler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }

    public final void N3(Conversation conversation, SyncScene syncScene, long j, long j2, boolean z) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(syncScene, "syncScene");
        String conversationId = conversation.getConversationId();
        if (!z && getTaskCheckerManager().h.LJFF(conversationId)) {
            ImsdkModuleTag imsdkModuleTag = ImsdkModuleTag.Group_Member;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("GetConvMemberList");
            sb.append(" hasGettingConvMemberList conversationId=");
            sb.append(conversationId);
            AbstractMultiInstanceObject.logI$default(this, imsdkModuleTag, StringBuilderCache.release(sb), null, 4, null);
            k3(RequestItem.g3(this.imSdkContext, -1020));
            return;
        }
        Intrinsics.checkNotNull(conversationId);
        this.f = conversationId;
        getTaskCheckerManager().h.LJ(conversationId);
        this.h = conversation;
        GetConversationMemberListRequestBody.Builder builder = new GetConversationMemberListRequestBody.Builder();
        builder.conversation_id(conversationId);
        builder.conversation_short_id(Long.valueOf(conversation.getConversationShortId()));
        builder.conversation_type(Integer.valueOf(conversation.getConversationType()));
        builder.limit(Long.valueOf(ImSdkGetConvMemberListLimitSettings.LIZ(this.imSdkContext)));
        builder.sync_scene(syncScene);
        if (j > 0) {
            builder.local_member_version(Long.valueOf(j));
        }
        if (j2 > 0) {
            builder.cursor(Long.valueOf(j2));
        }
        GetConversationMemberListRequestBody getConversationMemberListRequestBodyBuild = builder.build();
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_conversation_member_list_body(getConversationMemberListRequestBodyBuild);
        B3(conversation.getInboxType(), builder2.build(), new Object[0]);
    }
}
