package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImGroupMemberVersionExp;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt2AB;
import com.bytedance.im.core.internal.link.handler.BuildConversationParams$Builder;
import com.bytedance.im.core.internal.link.handler.BuildConversationParams$Builder$build$1;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.metric.IMEventMonitorBuilder;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.SaveConvResult;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConvUnreadUnion;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.GetConversationInfoV2RequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.StatusCode;
import com.bytedance.im.core.proto.ThreadBadgeCountInfo;
import com.bytedance.im.core.proto.ThreadBubbleMessageDirection;
import com.bytedance.im.core.utils.aggregation.AggregationTrigger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public class GetConversationInfoHandler extends IMBaseHandler<Conversation> {
    public int d;
    public String e;
    public long f;
    public int g;
    public int h;
    public boolean i;
    public long j;
    public Map<String, String> k;
    public ConvUnreadUnion l;

    /* renamed from: m, reason: collision with root package name */
    public Conversation f7849m;
    public ThreadBadgeCountInfo n;
    public ThreadBubbleMessageDirection o;

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.CONV);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        if (getCommonUtil().useHandlerExecutor(256)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    public GetConversationInfoHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.GET_CONVERSATION_INFO_V2.getValue(), iMSdkContext);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_conversation_info_v2_body != null && requestItem.e.body.get_conversation_info_v2_body.conversation_info != null) {
            return true;
        }
        return false;
    }

    public final synchronized void F3(Conversation conversation) {
        this.d = conversation.getInboxType();
        this.e = conversation.getConversationId();
        this.f = conversation.getConversationShortId();
        this.g = conversation.getConversationType();
        this.h = conversation.getBadgeCount();
        this.i = false;
        this.j = conversation.getUpdatedTime();
        J3(null, null);
    }

    public final void I3(GetConversationInfoParams$Builder$build$1 getConversationInfoParams$Builder$build$1) {
        Message message = getConversationInfoParams$Builder$build$1.LIZIZ;
        this.d = getConversationInfoParams$Builder$build$1.LIZ;
        this.e = message.getConversationId();
        this.f = message.getConversationShortId();
        this.g = message.getConversationType();
        this.h = getConversationInfoParams$Builder$build$1.LIZJ;
        this.i = false;
        this.j = message.getCreatedAt();
        this.n = getConversationInfoParams$Builder$build$1.LJFF;
        this.o = getConversationInfoParams$Builder$build$1.LJI;
        J3(getConversationInfoParams$Builder$build$1.LIZLLL, getConversationInfoParams$Builder$build$1.LJ);
    }

    public GetConversationInfoHandler(IMSdkContext iMSdkContext, IRequestListener<Conversation> iRequestListener) {
        super(IMCMD.GET_CONVERSATION_INFO_V2.getValue(), iMSdkContext, iRequestListener);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x002c A[PHI: r2
      0x002c: PHI (r2v1 com.bytedance.im.core.model.Conversation) = (r2v0 com.bytedance.im.core.model.Conversation), (r2v2 com.bytedance.im.core.model.Conversation) binds: [B:3:0x0008, B:9:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G3(java.lang.String r4, boolean r5) {
        /*
            r3 = this;
            com.bytedance.im.core.model.ConversationListModel r0 = r3.getConversationListModel()
            com.bytedance.im.core.model.Conversation r2 = r0.getConversation(r4)
            if (r2 != 0) goto L2c
            if (r5 == 0) goto L63
            X.14jt r0 = r3.getIMConversationDaoDelegate()
            com.bytedance.im.core.model.Conversation r2 = r0.getConversation(r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get conversation from db success "
            r1.append(r0)
            if (r2 == 0) goto L5d
            r0 = 1
        L20:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.logi(r0)
            if (r2 == 0) goto L63
        L2c:
            boolean r0 = r2.isTemp()
            if (r0 != 0) goto L63
            com.bytedance.im.core.internal.task_manage.task_checker.TaskCheckerManager r0 = r3.getTaskCheckerManager()
            com.bytedance.im.core.internal.task_manage.task_checker.StringIdTaskExistChecker r0 = r0.b
            boolean r0 = r0.LJFF(r4)
            if (r0 == 0) goto L5f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "hasGettingConversation: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r3.logw(r0)
            com.bytedance.im.core.mi.IMSdkContext r1 = r3.imSdkContext
            r0 = -1018(0xfffffffffffffc06, float:NaN)
            com.bytedance.im.core.internal.queue.RequestItem r0 = com.bytedance.im.core.internal.queue.RequestItem.g3(r1, r0)
            r3.k3(r0)
            return
        L5d:
            r0 = 0
            goto L20
        L5f:
            r3.F3(r2)
            return
        L63:
            com.bytedance.im.core.mi.IMSdkContext r1 = r3.imSdkContext
            r0 = -1017(0xfffffffffffffc07, float:NaN)
            com.bytedance.im.core.internal.queue.RequestItem r0 = com.bytedance.im.core.internal.queue.RequestItem.g3(r1, r0)
            r3.k3(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandler.G3(java.lang.String, boolean):void");
    }

    public final synchronized void J3(Map<String, String> map, ConvUnreadUnion convUnreadUnion) {
        if (!this.i && getTaskCheckerManager().b.LJFF(this.e)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hasGettingConversation: ");
            sb.append(this.e);
            logw(StringBuilderCache.release(sb));
            k3(RequestItem.g3(this.imSdkContext, -1018));
            return;
        }
        this.k = map;
        this.l = convUnreadUnion;
        getTaskCheckerManager().b.LJ(this.e);
        executeDB(new DbTaskParams("GetConversationInfoHandler.getInternal", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14jj
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                GetConversationInfoHandler getConversationInfoHandler = this.a;
                getConversationInfoHandler.getClass();
                BuildConversationParams$Builder buildConversationParams$Builder = new BuildConversationParams$Builder();
                buildConversationParams$Builder.LIZ = getConversationInfoHandler.d;
                String conversationId = getConversationInfoHandler.e;
                Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                buildConversationParams$Builder.LIZIZ = conversationId;
                buildConversationParams$Builder.LIZJ = getConversationInfoHandler.f;
                buildConversationParams$Builder.LIZLLL = getConversationInfoHandler.g;
                buildConversationParams$Builder.LJFF = getConversationInfoHandler.h;
                buildConversationParams$Builder.LJIIJ = getConversationInfoHandler.l;
                buildConversationParams$Builder.LJIIIZ = getConversationInfoHandler.k;
                buildConversationParams$Builder.LJ = getConversationInfoHandler.j;
                buildConversationParams$Builder.LJI = null;
                buildConversationParams$Builder.LJII = false;
                buildConversationParams$Builder.LJIIJJI = getConversationInfoHandler.n;
                buildConversationParams$Builder.LJIIL = getConversationInfoHandler.o;
                getConversationInfoHandler.f7849m = getConversationInfoHandler.getGetConversationInfoHandlerMultiInstanceExt().l3(new BuildConversationParams$Builder$build$1(buildConversationParams$Builder));
                GetConversationInfoV2RequestBody.Builder builder = new GetConversationInfoV2RequestBody.Builder();
                builder.conversation_id(getConversationInfoHandler.e);
                builder.conversation_short_id(Long.valueOf(getConversationInfoHandler.f));
                builder.conversation_type(Integer.valueOf(getConversationInfoHandler.g));
                builder.member_param(getConversationInfoHandler.getGroupMemberHelper().k3(getConversationInfoHandler.g, getConversationInfoHandler.e, "GetConversationInfoHandler"));
                GetConversationInfoV2RequestBody getConversationInfoV2RequestBodyBuild = builder.build();
                RequestBody.Builder builder2 = new RequestBody.Builder();
                builder2.get_conversation_info_v2_body(getConversationInfoV2RequestBodyBuild);
                getConversationInfoHandler.B3(getConversationInfoHandler.d, builder2.build(), new Object[0]);
                return null;
            }
        }));
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, final Runnable runnable) {
        boolean z;
        final ConversationInfoV2 conversationInfoV2;
        final int iIntValue = requestItem.d.inbox_type.intValue();
        getTaskCheckerManager().b.LJI(this.e);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Get Conversation Info finish: ");
        sb.append(this.e);
        logw(StringBuilderCache.release(sb));
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        getIMPerfMonitor().u3(requestItem.LJLLI(), "conv_info_v1", z);
        if (z) {
            conversationInfoV2 = requestItem.e.body.get_conversation_info_v2_body.conversation_info;
        } else {
            conversationInfoV2 = null;
        }
        long jLIZ = KtUtils.LIZ(requestItem);
        if (z) {
            final SaveConvResult saveConvResultI3 = getGetConversationInfoHandlerMultiInstanceExt().i3(iIntValue, this.j, conversationInfoV2, jLIZ);
            if (ImGroupMemberVersionExp.LIZ(this.imSdkContext)) {
                getAggregationManager().h3(AggregationTrigger.MANUAL_TRIGGER_GET_CONV_MEMBER_LIST);
            }
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14g9
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:24:0x00aa  */
                /* JADX WARN: Removed duplicated region for block: B:27:0x00b5  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r16 = this;
                        r0 = r16
                        com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoHandler r10 = r0.a
                        com.bytedance.im.core.internal.queue.RequestItem r6 = r2
                        java.lang.Runnable r2 = r3
                        int r3 = r4
                        com.bytedance.im.core.proto.ConversationInfoV2 r1 = r5
                        com.bytedance.im.core.model.SaveConvResult r7 = r6
                        java.lang.String r5 = r10.e
                        if (r7 == 0) goto Lda
                        com.bytedance.im.core.model.Conversation r4 = r7.LIZIZ
                        if (r4 == 0) goto Ldb
                        boolean r0 = r4.isStranger()
                        if (r0 != 0) goto L29
                        boolean r0 = r4.isInStrangerBox()
                        if (r0 != 0) goto L29
                        com.bytedance.im.core.stranger.StrangerManager r0 = r10.getStrangerManager()
                        r0.LJJJLL(r4)
                    L29:
                        com.bytedance.im.core.proto.ParticipantsPage r0 = r1.first_page_participants
                        if (r0 == 0) goto Lcb
                        java.lang.Boolean r0 = r0.has_more
                        if (r0 == 0) goto Lcb
                        boolean r0 = r0.booleanValue()
                        if (r0 == 0) goto Lcb
                        com.bytedance.im.core.internal.link.handler.conversation.member.LoadMemberHandler r1 = new com.bytedance.im.core.internal.link.handler.conversation.member.LoadMemberHandler
                        com.bytedance.im.core.mi.IMSdkContext r0 = r10.imSdkContext
                        r1.<init>(r0)
                        java.lang.String r0 = r4.getConversationId()
                        r1.G3(r0)
                    L45:
                        com.bytedance.im.core.model.ConversationListModel r8 = r10.getConversationListModel()
                        com.bytedance.im.core.model.UpdateConversationInfo$Builder r9 = new com.bytedance.im.core.model.UpdateConversationInfo$Builder
                        r9.<init>()
                        r9.withConversation(r4)
                        com.bytedance.im.core.internal.utils.CommonUtil r0 = r10.getCommonUtil()
                        boolean r0 = r0.h3()
                        r1 = 1
                        r7 = r0 ^ 1
                        com.bytedance.im.core.model.UpdateConversationInfo r0 = r9.LIZ
                        r0.LIZJ = r7
                        r0 = 5
                        r9.withOldReason(r0)
                        com.bytedance.im.core.client.IMEnum$ConversationChangeReason r0 = com.bytedance.im.core.client.IMEnum.ConversationChangeReason.REFRESH_ALL
                        r9.withNewReason(r0)
                        java.lang.String r0 = "GetConversationInfoHandler onResponseResult"
                        r9.from(r0)
                        com.bytedance.im.core.model.UpdateConversationInfo r0 = r9.build()
                        r8.k1(r0)
                        r10.n3(r4)
                        com.bytedance.im.core.mi.IMSdkContext r0 = r10.imSdkContext
                        boolean r0 = com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB.LIZ(r0)
                        if (r0 == 0) goto Lc3
                        com.bytedance.im.core.internal.task_manage.delay_task.DelayTaskWrapperManager r0 = r10.getDelayTaskWrapperManager()
                        com.bytedance.im.core.internal.task_manage.delay_task.tasks.GetConvInfoDelayTaskWrapper r0 = r0.a
                        r0.r3(r3, r5)
                    L89:
                        com.bytedance.im.core.metric.IMEventMonitorBuilder r3 = com.bytedance.im.core.metric.IMMonitor.LJI(r6, r1)
                        java.util.HashMap<java.lang.String, java.lang.Object> r1 = r3.LIZJ
                        java.lang.String r0 = "conversation_id"
                        r1.put(r0, r5)
                        r3.LIZ()
                    L97:
                        java.lang.String r11 = "reportExtTask"
                        X.14h3 r12 = new X.14h3
                        r12.<init>()
                        r13 = 0
                        com.bytedance.im.core.mi.IMSdkContext r1 = r10.imSdkContext
                        java.lang.String r0 = "context"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                        com.bytedance.im.core.abtest.ConversationExtOpConfig r0 = com.bytedance.im.core.exp.ImSdkConversationExtOpAB.LIZIZ
                        if (r0 == 0) goto Lb5
                        long r14 = r0.LIZJ()
                    Lae:
                        r10.executeDelay(r11, r12, r13, r14)
                        r2.run()
                        return
                    Lb5:
                        com.bytedance.im.core.exp.ImSdkConversationExtOpAB r0 = com.bytedance.im.core.exp.ImSdkConversationExtOpAB.LIZ
                        r0.getClass()
                        com.bytedance.im.core.abtest.ConversationExtOpConfig r0 = com.bytedance.im.core.exp.ImSdkConversationExtOpAB.LIZJ(r1)
                        long r14 = r0.LIZJ()
                        goto Lae
                    Lc3:
                        com.bytedance.im.core.internal.link.mi.WaitChecker r0 = r10.getWaitChecker()
                        r0.s3(r3, r5)
                        goto L89
                    Lcb:
                        java.util.List<? extends com.bytedance.im.core.model.Member> r0 = r7.LJ
                        if (r0 == 0) goto L45
                        com.bytedance.im.core.model.ConversationListModel r1 = r10.getConversationListModel()
                        java.util.List<? extends com.bytedance.im.core.model.Member> r0 = r7.LJ
                        r1.onLoadMember2(r5, r0)
                        goto L45
                    Lda:
                        r4 = 0
                    Ldb:
                        com.bytedance.im.core.mi.IMSdkContext r1 = r10.imSdkContext
                        r0 = -3001(0xfffffffffffff447, float:NaN)
                        com.bytedance.im.core.internal.queue.RequestItem r0 = com.bytedance.im.core.internal.queue.RequestItem.g3(r1, r0)
                        r10.k3(r0)
                        goto L97
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC20368214g9.run():void");
                }
            });
            return;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: X.14fv
            @Override // java.lang.Runnable
            public final void run() {
                GetConversationInfoHandler getConversationInfoHandler = this.a;
                RequestItem requestItem2 = requestItem;
                Runnable runnable2 = runnable;
                String str = getConversationInfoHandler.e;
                getConversationInfoHandler.k3(requestItem2);
                runnable2.run();
                IMEventMonitorBuilder iMEventMonitorBuilderLJI = IMMonitor.LJI(requestItem2, false);
                iMEventMonitorBuilderLJI.LIZJ.put("conversation_id", str);
                iMEventMonitorBuilderLJI.LIZ();
                if (requestItem2.h == StatusCode.CONV_DISSOLVE_DISABLE_VIEW.getValue()) {
                    HashMap map = new HashMap(getConversationInfoHandler.f7849m.getCoreInfo().getExt());
                    map.put("a:dissolve_history_invisible", ProfileManager.VERSION);
                    getConversationInfoHandler.f7849m.getCoreInfo().setExt(map);
                    if (ImSdkHighFreqSqlOpt2AB.LIZ(getConversationInfoHandler.imSdkContext)) {
                        getConversationInfoHandler.getIMConversationCoreDaoDelegate().LJJJJJL(getConversationInfoHandler.f7849m.getConversationId(), getConversationInfoHandler.f7849m.getCoreInfo());
                    } else {
                        getConversationInfoHandler.getIMConversationDaoDelegate().updateConversation(getConversationInfoHandler.f7849m);
                    }
                }
                if (requestItem2.h == -1000) {
                    ConversationListModel conversationListModel = getConversationInfoHandler.getConversationListModel();
                    UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                    builder.withConversation(getConversationInfoHandler.f7849m);
                    builder.LIZ.LIZJ = true;
                    builder.withOldReason(6);
                    builder.withNewReason(IMEnum.ConversationChangeReason.CREATE_TEMP);
                    builder.from("GetConversationInfoHandler onResponseError");
                    conversationListModel.k1(builder.build());
                }
            }
        });
    }

    public final void H3(int i, Message message, int i2, Map<String, String> map, ConvUnreadUnion convUnreadUnion) {
        GetConversationInfoParams$Builder getConversationInfoParams$Builder = new GetConversationInfoParams$Builder();
        getConversationInfoParams$Builder.LIZ = i;
        getConversationInfoParams$Builder.LIZIZ = message;
        getConversationInfoParams$Builder.LIZJ = i2;
        getConversationInfoParams$Builder.LIZLLL = map;
        getConversationInfoParams$Builder.LJ = convUnreadUnion;
        getConversationInfoParams$Builder.LJFF = null;
        I3(new GetConversationInfoParams$Builder$build$1(getConversationInfoParams$Builder));
    }
}
