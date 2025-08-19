package com.bytedance.im.core.internal.link.handler.conversation;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.conversation.CreateConversationHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.SecurityUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.CreateConversationBean;
import com.bytedance.im.core.model.CreateConversationMemberBean;
import com.bytedance.im.core.model.CreateConversationMetrics;
import com.bytedance.im.core.proto.ConversationOperationStatus;
import com.bytedance.im.core.proto.CreateConversationV2RequestBody;
import com.bytedance.im.core.proto.CreateConversationV2ResponseBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.ParticipantWithProperty;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.jvm.functions.Function1;

/* loaded from: classes37.dex */
public final class CreateConversationHandler extends IMBaseHandler<Conversation> {
    public final CreateConversationMetrics d;
    public int e;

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
        if (useHandlerExecutor(32)) {
            return ExecutorType.DEFAULT;
        }
        return null;
    }

    public CreateConversationHandler(IMSdkContext iMSdkContext) {
        super(IMCMD.CREATE_CONVERSATION_V2.getValue(), iMSdkContext);
        this.d = new CreateConversationMetrics();
        this.e = -1;
    }

    public final long F3(final CreateConversationBean createConversationBean) {
        final String str = createConversationBean.uniqueId;
        if (getIMClient().getOptions().enableMergePiegonIMCloudSdk) {
            if (getIMClient().getOptions().getConvFromDatabaseBeforeCreate) {
                execute("CreateConversationHandler_create", new ITaskRunnable<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.CreateConversationHandler.1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Conversation LJLJLLL() {
                        if (!TextUtils.isEmpty(str)) {
                            CreateConversationHandler createConversationHandler = CreateConversationHandler.this;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("create#getConvFromDatabaseBeforeCreate#onRun uniqueId is");
                            sb.append(str);
                            createConversationHandler.logi(StringBuilderCache.release(sb));
                            return CreateConversationHandler.this.getIMConversationDaoDelegate().getConversation(str);
                        }
                        return null;
                    }
                }, new ITaskCallback<Conversation>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.CreateConversationHandler.2
                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                    public final void LLIIJI(Conversation conversation) {
                        Conversation conversation2 = conversation;
                        if (conversation2 == null) {
                            CreateConversationHandler.this.logi("create#getConvFromDatabaseBeforeCreate#onCallback fail to getByMessage result");
                            CreateConversationHandler.this.J3(createConversationBean);
                        } else {
                            CreateConversationHandler.this.logi("create#getConvFromDatabaseBeforeCreate#onCallback result got");
                            CreateConversationHandler.this.getConversationListModel().onCreateConversation(conversation2);
                            CreateConversationHandler.this.p3(conversation2, null);
                        }
                    }
                });
                return -1L;
            }
            return J3(createConversationBean);
        }
        return J3(createConversationBean);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.create_conversation_v2_body != null && requestItem.e.body.create_conversation_v2_body.status != null && requestItem.e.body.create_conversation_v2_body.status.intValue() == ConversationOperationStatus.OP_SUCCEED.getValue() && requestItem.e.body.create_conversation_v2_body.conversation != null) {
            return true;
        }
        return false;
    }

    public final long J3(CreateConversationBean createConversationBean) {
        CreateConversationV2RequestBody createConversationV2RequestBodyBuild;
        int i = createConversationBean.inbox;
        int i2 = createConversationBean.conversationType;
        List<Long> list = createConversationBean.ids;
        String string = createConversationBean.uniqueId;
        Map<String, String> map = createConversationBean.map;
        String str = createConversationBean.name;
        String str2 = createConversationBean.avatarUrl;
        String str3 = createConversationBean.description;
        List<CreateConversationMemberBean> list2 = createConversationBean.memberBeanList;
        this.e = i2;
        this.d.LIZ = SystemClock.uptimeMillis();
        if (list.contains(-1L)) {
            k3(RequestItem.g3(this.imSdkContext, -1015));
            return -1L;
        }
        CreateConversationV2RequestBody.Builder builder = new CreateConversationV2RequestBody.Builder();
        builder.conversation_type(Integer.valueOf(i2));
        builder.participants(list);
        builder.member_param(getGroupMemberHelper().j3(i2, "CreateConversationHandler"));
        if (map != null) {
            builder.biz_ext(map);
        }
        if (!TextUtils.isEmpty(str)) {
            builder.name(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            builder.avatar_url(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            builder.description(str3);
        }
        if (i2 == IMEnum.ConversationType.SINGLE_CHAT) {
            createConversationV2RequestBodyBuild = builder.build();
        } else {
            boolean z = !TextUtils.isEmpty(string);
            ArrayList arrayList = new ArrayList();
            if (list2 != null && !list2.isEmpty()) {
                for (CreateConversationMemberBean createConversationMemberBean : list2) {
                    if (createConversationMemberBean.LIZ > 0) {
                        ParticipantWithProperty.Builder builder2 = new ParticipantWithProperty.Builder();
                        builder2.user_id(Long.valueOf(createConversationMemberBean.LIZ));
                        if (!TextUtils.isEmpty(createConversationMemberBean.LIZIZ)) {
                            builder2.biz_role(createConversationMemberBean.LIZIZ);
                        }
                        if (!TextUtils.isEmpty(createConversationMemberBean.LIZJ)) {
                            builder2.group_symbol(createConversationMemberBean.LIZJ);
                        }
                        arrayList.add(builder2.build());
                    }
                }
            }
            if (getIMClient().getOptions().enableMergePiegonIMCloudSdk) {
                builder.persistent(Boolean.valueOf(z));
                if (!z) {
                    string = UUID.randomUUID().toString();
                }
                builder.idempotent_id(string);
                builder.participants_obj(arrayList);
                createConversationV2RequestBodyBuild = builder.build();
            } else {
                builder.persistent(Boolean.valueOf(z));
                if (!z) {
                    string = UUID.randomUUID().toString();
                }
                builder.idempotent_id(string);
                createConversationV2RequestBodyBuild = builder.build();
            }
        }
        RequestBody.Builder builder3 = new RequestBody.Builder();
        builder3.create_conversation_v2_body(createConversationV2RequestBodyBuild);
        RequestBody requestBodyBuild = builder3.build();
        this.d.LIZIZ = SystemClock.uptimeMillis();
        return B3(i, requestBodyBuild, new Object[0]);
    }

    public CreateConversationHandler(IMSdkContext iMSdkContext, IRequestListener<Conversation> iRequestListener) {
        super(IMCMD.CREATE_CONVERSATION_V2.getValue(), iMSdkContext, iRequestListener);
        this.d = new CreateConversationMetrics();
        this.e = -1;
    }

    public final long H3(int i, long j) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(getUid()));
        arrayList.add(Long.valueOf(j));
        CreateConversationBean createConversationBean = new CreateConversationBean();
        createConversationBean.inbox = i;
        createConversationBean.conversationType = IMEnum.ConversationType.SINGLE_CHAT;
        createConversationBean.ids = arrayList;
        createConversationBean.uniqueId = null;
        createConversationBean.map = null;
        return F3(createConversationBean);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:67:0x01b6  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01e1  */
    /* JADX WARN: Type inference failed for: r2v6, types: [long] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(final com.bytedance.im.core.internal.queue.RequestItem r25, final java.lang.Runnable r26) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 513
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.conversation.CreateConversationHandler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }

    public final void I3(final RequestItem requestItem, CreateConversationV2ResponseBody createConversationV2ResponseBody, Runnable runnable) {
        String str;
        k3(requestItem);
        runnable.run();
        IMMonitor.LJI(requestItem, false).LIZ();
        if (createConversationV2ResponseBody != null && (str = createConversationV2ResponseBody.check_message) != null) {
            SecurityUtils.LIZ(this.imSdkContext, str, new Function1() { // from class: X.14eK
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    CreateConversationHandler createConversationHandler = this.a;
                    RequestItem requestItem2 = requestItem;
                    createConversationHandler.getClass();
                    if (((Boolean) obj).booleanValue()) {
                        createConversationHandler.B3(requestItem2.d.inbox_type.intValue(), requestItem2.d.body, requestItem2.c);
                        return null;
                    }
                    return null;
                }
            });
        }
    }

    public final long G3(String str, int i, List list, Map map) {
        if (list == null) {
            return -1L;
        }
        if (!list.contains(Long.valueOf(getUid()))) {
            list.add(0, Long.valueOf(getUid()));
        }
        CreateConversationBean createConversationBean = new CreateConversationBean();
        createConversationBean.inbox = i;
        createConversationBean.conversationType = IMEnum.ConversationType.GROUP_CHAT;
        createConversationBean.ids = list;
        createConversationBean.uniqueId = str;
        createConversationBean.map = map;
        return F3(createConversationBean);
    }
}
