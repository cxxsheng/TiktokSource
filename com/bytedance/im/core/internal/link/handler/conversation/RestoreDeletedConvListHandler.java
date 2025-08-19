package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoListForRestoreHandler;
import com.bytedance.im.core.internal.link.handler.msg.GetRestoredMessageListByIdHandler;
import com.bytedance.im.core.internal.link.handler.msg.LoadHistoryMsgHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.MarkMessageListModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ActionType;
import com.bytedance.im.core.proto.DeletedConversationBasicInfo;
import com.bytedance.im.core.proto.GetConversationInfoV2RequestBody;
import com.bytedance.im.core.proto.GetMessagesByIdListRequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.proto.RestoreDeletedConversationRequestBody;
import com.bytedance.im.core.proto.RestoreDeletedConversationRequestInfo;
import com.bytedance.im.core.utils.ImsdkModuleTag;
import com.bytedance.im.core.utils.recycle.DeletedConvBean;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentSkipListMap;
import java.util.concurrent.ConcurrentSkipListSet;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS514S0200000_41;
import kotlin.jvm.internal.ALambdaS68S1300000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RestoreDeletedConvListHandler extends BatchHandler<List<? extends String>> {
    public static final Companion i = new Companion();
    public static final String j = ImsdkModuleTag.Recover_Msg.getTag();
    public static final ConcurrentSkipListMap<String, Integer> k = new ConcurrentSkipListMap<>();
    public final ConcurrentSkipListMap<String, DeletedConvBean> e;
    public final ConcurrentSkipListSet<String> f;
    public long g;
    public Function1<? super Boolean, Unit> h;

    /* loaded from: classes5.dex */
    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean r3() {
        return false;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        Response response;
        ResponseBody responseBody;
        if (requestItem != null && (response = requestItem.e) != null && (responseBody = response.body) != null && responseBody.restore_deleted_conversation_body != null) {
            return true;
        }
        return false;
    }

    public RestoreDeletedConvListHandler(IMSdkContext iMSdkContext, IRequestListener<List<String>> iRequestListener) {
        super(IMCMD.RESTORE_DELETED_CONVERSATION.getValue(), iMSdkContext, iRequestListener);
        this.e = new ConcurrentSkipListMap<>();
        this.f = new ConcurrentSkipListSet<>();
    }

    public final void M3(long j2, String str) {
        if (j2 < 0) {
            return;
        }
        getSPUtils().K4(j2, str);
        Conversation conversation = getConversationListModel().getConversation(str);
        if (conversation != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append("_updateMinIndex");
            conversation.setMinIndexWithOutCheck(j2, StringBuilderCache.release(sb));
        }
    }

    public final void H3(final String str, final Function1<? super Boolean, Unit> function1) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append("_开始_直接删除会话的场景_需要拉单链_cid=");
        sb.append(str);
        sb.append("_cmd=");
        StringBuilder sb2 = new StringBuilder(this.a);
        sb2.append("_cursor=");
        sb2.append(this.g);
        sb.append((Object) sb2);
        logi(StringBuilderCache.release(sb));
        final LoadHistoryMsgHandler loadHistoryMsgHandler = new LoadHistoryMsgHandler(this.imSdkContext, new IRequestListener<List<? extends Message>>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler$restoreConvMsg$1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                String string;
                RestoreDeletedConvListHandler restoreDeletedConvListHandler = this.a;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(RestoreDeletedConvListHandler.j);
                sb3.append("_直接删除会话的场景_恢复失败_cid=");
                sb3.append(str);
                sb3.append("_cmd=");
                StringBuilder sb4 = new StringBuilder(this.a.a);
                sb4.append("_cursor=");
                sb4.append(this.a.g);
                sb3.append((Object) sb4);
                sb3.append("_error=");
                if (iMError != null) {
                    string = iMError.toString();
                } else {
                    string = null;
                }
                sb3.append(string);
                restoreDeletedConvListHandler.loge(StringBuilderCache.release(sb3));
                RestoreDeletedConvListHandler restoreDeletedConvListHandler2 = this.a;
                final Function1<Boolean, Unit> function12 = function1;
                restoreDeletedConvListHandler2.execute("restoreConvMsgFailedAndNotify", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler$restoreConvMsg$1$onFailure$1
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        Function1<Boolean, Unit> function13 = function12;
                        if (function13 != null) {
                            function13.invoke(Boolean.FALSE);
                            return Unit.INSTANCE;
                        }
                        return null;
                    }
                });
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(List<? extends Message> list) {
                Integer numValueOf;
                List<? extends Message> list2 = list;
                RestoreDeletedConvListHandler restoreDeletedConvListHandler = this.a;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(RestoreDeletedConvListHandler.j);
                sb3.append("_直接删除会话的场景_恢复消息数=");
                if (list2 != null) {
                    numValueOf = Integer.valueOf(list2.size());
                } else {
                    numValueOf = null;
                }
                sb3.append(numValueOf);
                sb3.append("_cid=");
                sb3.append(str);
                sb3.append("_cmd=");
                StringBuilder sb4 = new StringBuilder(this.a.a);
                sb4.append("_cursor=");
                sb4.append(this.a.g);
                sb3.append((Object) sb4);
                restoreDeletedConvListHandler.logi(StringBuilderCache.release(sb3));
                RestoreDeletedConvListHandler.i.getClass();
                ConcurrentSkipListMap<String, Integer> concurrentSkipListMap = RestoreDeletedConvListHandler.k;
                Integer num = concurrentSkipListMap.get(str);
                int size = 0;
                if (num == null) {
                    num = 0;
                }
                int iIntValue = num.intValue();
                if (list2 != null) {
                    size = list2.size();
                }
                concurrentSkipListMap.put(str, Integer.valueOf(iIntValue + size));
                RestoreDeletedConvListHandler restoreDeletedConvListHandler2 = this.a;
                final Function1<Boolean, Unit> function12 = function1;
                restoreDeletedConvListHandler2.execute("restoreConvMsgDoneAndNotify", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler$restoreConvMsg$1$onSuccess$3
                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                    public final Object LJLJLLL() {
                        Function1<Boolean, Unit> function13 = function12;
                        if (function13 != null) {
                            function13.invoke(Boolean.TRUE);
                            return Unit.INSTANCE;
                        }
                        return null;
                    }
                });
            }
        });
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: X.14dr
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                LoadHistoryMsgHandler loadHistoryMsgHandler2 = loadHistoryMsgHandler;
                return loadHistoryMsgHandler2.getConversationListModel().LJLILLLLZI(str, true);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: X.14dq
            public final /* synthetic */ int b = 30;

            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                final LoadHistoryMsgHandler loadHistoryMsgHandler2 = loadHistoryMsgHandler;
                final int i2 = this.b;
                final String str2 = str;
                Conversation conversation = (Conversation) obj;
                if (conversation != null) {
                    loadHistoryMsgHandler2.F3(conversation, Long.MAX_VALUE, i2, null);
                } else {
                    loadHistoryMsgHandler2.getClass();
                    new GetConversationInfoListForRestoreHandler(loadHistoryMsgHandler2.imSdkContext, new IRequestListener<Map<String, Conversation>>() { // from class: com.bytedance.im.core.internal.link.handler.msg.LoadHistoryMsgHandler.1
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            LoadHistoryMsgHandler.this.l3(iMError);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Map<String, Conversation> map) {
                            Conversation conversation2;
                            Map<String, Conversation> map2 = map;
                            if (map2 != null && (conversation2 = map2.get(str2)) != null) {
                                LoadHistoryMsgHandler.this.F3(conversation2, Long.MAX_VALUE, i2, null);
                            }
                        }
                    });
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("LoadHistoryMsgHandler_pullAfterConvRestore", DbType.MSG, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        loadHistoryMsgHandler.executeDB(dbTaskParams);
    }

    public static void I3(RestoreDeletedConvListHandler restoreDeletedConvListHandler, List list) {
        final RestoreDeletedConvListHandler restoreDeletedConvListHandler2 = restoreDeletedConvListHandler;
        restoreDeletedConvListHandler2.g = 0L;
        if (list.isEmpty()) {
            restoreDeletedConvListHandler2.n3(Collections.emptyList());
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append("_cmd=");
        StringBuilder sb2 = new StringBuilder(restoreDeletedConvListHandler2.a);
        sb2.append("_cursor=");
        sb2.append(0L);
        sb.append((Object) sb2);
        sb.append("_startRestoreDeletedConvList_会话ids=");
        sb.append(CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 6, null, AFLambdaS365S0000000_12.get$arr$(107), 23, null));
        restoreDeletedConvListHandler2.logi(StringBuilderCache.release(sb));
        final ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DeletedConvBean deletedConvBean = (DeletedConvBean) it.next();
            restoreDeletedConvListHandler2.e.put(deletedConvBean.LIZ, deletedConvBean);
            Conversation conversation = restoreDeletedConvListHandler2.getConversationListModel().getConversation(deletedConvBean.LIZ);
            if (conversation != null) {
                conversation.isRestoring = true;
            } else {
                arrayList.add(deletedConvBean.LIZ);
            }
        }
        if (!arrayList.isEmpty()) {
            DbType dbType = DbType.CONV;
            DbExePriority dbExePriority = DbExePriority.NORMAL;
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler$restoreDeletedConvList$needFetchRemoteCidList$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    List<String> list2 = arrayList;
                    RestoreDeletedConvListHandler restoreDeletedConvListHandler3 = restoreDeletedConvListHandler2;
                    ArrayList arrayList2 = new ArrayList();
                    for (String str : list2) {
                        Conversation conversationLJLILLLLZI = restoreDeletedConvListHandler3.getConversationListModel().LJLILLLLZI(str, true);
                        if (conversationLJLILLLLZI == null) {
                            if (str != null) {
                                arrayList2.add(str);
                            }
                        } else {
                            conversationLJLILLLLZI.isRestoring = true;
                        }
                    }
                    return arrayList2;
                }
            };
            restoreDeletedConvListHandler2 = restoreDeletedConvListHandler2;
            List list2 = (List) restoreDeletedConvListHandler2.executeReadBlock("getConversation(String,int,bool,String)", dbType, dbExePriority, null, iTaskRunnable);
            if (list2 != null && !list2.isEmpty()) {
                GetConversationInfoListForRestoreHandler getConversationInfoListForRestoreHandler = new GetConversationInfoListForRestoreHandler(restoreDeletedConvListHandler2.imSdkContext, null);
                ArrayList arrayList2 = new ArrayList();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    DeletedConvBean deletedConvBean2 = restoreDeletedConvListHandler2.e.get(it2.next());
                    if (deletedConvBean2 != null) {
                        GetConversationInfoV2RequestBody.Builder builder = new GetConversationInfoV2RequestBody.Builder();
                        builder.conversation_id(deletedConvBean2.LIZ);
                        builder.conversation_short_id(Long.valueOf(deletedConvBean2.LIZIZ));
                        builder.conversation_type(Integer.valueOf(deletedConvBean2.LIZJ));
                        builder.member_param(restoreDeletedConvListHandler2.getGroupMemberHelper().k3(deletedConvBean2.LIZJ, deletedConvBean2.LIZ, "LoadDeletedConvListHandler"));
                        GetConversationInfoV2RequestBody getConversationInfoV2RequestBodyBuild = builder.build();
                        if (getConversationInfoV2RequestBodyBuild != null) {
                            arrayList2.add(getConversationInfoV2RequestBodyBuild);
                        }
                    }
                }
                getConversationInfoListForRestoreHandler.G3(arrayList2);
            }
        }
        restoreDeletedConvListHandler2.G3(0L, list, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x008b A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0065 A[SYNTHETIC] */
    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void x3(com.bytedance.im.core.internal.queue.RequestItem r29, java.lang.Runnable r30) {
        /*
            Method dump skipped, instructions count: 332
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler.x3(com.bytedance.im.core.internal.queue.RequestItem, java.lang.Runnable):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:57:0x02b4  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x02cc  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x02f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean L3(final long r28, final java.lang.String r30) {
        /*
            Method dump skipped, instructions count: 910
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler.L3(long, java.lang.String):boolean");
    }

    public final void G3(final long j2, List list, Function1 function1) {
        this.g = j2;
        this.h = function1;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            DeletedConvBean deletedConvBean = (DeletedConvBean) it.next();
            if (!this.e.containsKey(deletedConvBean.LIZ)) {
                this.e.put(deletedConvBean.LIZ, deletedConvBean);
            }
            RestoreDeletedConversationRequestInfo.Builder builder = new RestoreDeletedConversationRequestInfo.Builder();
            builder.cursor(Long.valueOf(j2));
            DeletedConversationBasicInfo.Builder builder2 = new DeletedConversationBasicInfo.Builder();
            builder2.conversation_id(deletedConvBean.LIZ);
            builder2.conversation_short_id(Long.valueOf(deletedConvBean.LIZIZ));
            builder2.conversation_type(Integer.valueOf(deletedConvBean.LIZJ));
            builder.conversation(builder2.build());
            RestoreDeletedConversationRequestInfo restoreDeletedConversationRequestInfoBuild = builder.build();
            if (restoreDeletedConversationRequestInfoBuild != null) {
                arrayList.add(restoreDeletedConversationRequestInfoBuild);
            }
        }
        final int i2 = 0;
        for (Object obj : CollectionsKt___CollectionsKt.chunked(arrayList, 20)) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            final List list2 = (List) obj;
            F3(new Function0<Unit>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler$doRestoreConvByPage$2$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    String str;
                    String str2;
                    RestoreDeletedConvListHandler restoreDeletedConvListHandler = this.this$0;
                    StringBuilder sb = new StringBuilder();
                    sb.append(RestoreDeletedConvListHandler.j);
                    sb.append("_cmd=");
                    StringBuilder sb2 = new StringBuilder(this.this$0.a);
                    sb2.append("_cursor=");
                    sb2.append(j2);
                    sb.append((Object) sb2);
                    sb.append("_开始发出第");
                    sb.append(i2);
                    sb.append("次请求_会话size=");
                    sb.append(list2.size());
                    sb.append("_会话ids=");
                    List<RestoreDeletedConversationRequestInfo> list3 = list2;
                    ArrayList arrayList2 = new ArrayList();
                    Iterator<T> it2 = list3.iterator();
                    while (it2.hasNext()) {
                        DeletedConversationBasicInfo deletedConversationBasicInfo = ((RestoreDeletedConversationRequestInfo) it2.next()).conversation;
                        if (deletedConversationBasicInfo != null && (str2 = deletedConversationBasicInfo.conversation_id) != null) {
                            arrayList2.add(str2);
                        }
                    }
                    sb.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, 6, null, null, 55, null));
                    restoreDeletedConvListHandler.logi(sb.toString());
                    RestoreDeletedConvListHandler restoreDeletedConvListHandler2 = this.this$0;
                    List<RestoreDeletedConversationRequestInfo> list4 = list2;
                    long j3 = j2;
                    restoreDeletedConvListHandler2.getClass();
                    RequestBody.Builder builder3 = new RequestBody.Builder();
                    RestoreDeletedConversationRequestBody.Builder builder4 = new RestoreDeletedConversationRequestBody.Builder();
                    builder4.conversations(list4);
                    builder3.restore_deleted_conversation_body(builder4.build());
                    RequestBody requestBodyBuild = builder3.build();
                    Object[] objArr = new Object[2];
                    ArrayList arrayList3 = new ArrayList();
                    Iterator<T> it3 = list4.iterator();
                    while (it3.hasNext()) {
                        DeletedConversationBasicInfo deletedConversationBasicInfo2 = ((RestoreDeletedConversationRequestInfo) it3.next()).conversation;
                        if (deletedConversationBasicInfo2 != null && (str = deletedConversationBasicInfo2.conversation_id) != null) {
                            arrayList3.add(str);
                        }
                    }
                    objArr[0] = arrayList3;
                    objArr[1] = Long.valueOf(j3);
                    restoreDeletedConvListHandler2.B3(1, requestBodyBuild, objArr);
                    return Unit.INSTANCE;
                }
            });
            i2 = i3;
        }
    }

    public final void K3(final int i2, final long j2, final long j3, final String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append("_开始拉置顶消息_cid=");
        sb.append(str);
        sb.append("_cmd=");
        StringBuilder sb2 = new StringBuilder(this.a);
        sb2.append("_cursor=");
        sb2.append(j3);
        sb.append((Object) sb2);
        logi(StringBuilderCache.release(sb));
        getIMHandlerCenter().pullMarkMessage(str, j2, i2, j3, 20L, false, ActionType.CONV_TOP_MSG, new IRequestListener<MarkMessageListModel>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler$restoreTopMsg$1
            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onFailure(IMError iMError) {
                RestoreDeletedConvListHandler restoreDeletedConvListHandler = this.a;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(RestoreDeletedConvListHandler.j);
                sb3.append("_结束_拉取置顶消息_cid=");
                sb3.append(str);
                sb3.append("_result=失败");
                restoreDeletedConvListHandler.logi(StringBuilderCache.release(sb3));
            }

            @Override // com.bytedance.im.core.client.callback.IRequestListener
            public final void onSuccess(MarkMessageListModel markMessageListModel) {
                Integer numValueOf;
                Boolean boolValueOf;
                List<Message> list;
                MarkMessageListModel markMessageListModel2 = markMessageListModel;
                RestoreDeletedConvListHandler restoreDeletedConvListHandler = this.a;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(RestoreDeletedConvListHandler.j);
                sb3.append("_结束_拉取置顶消息_cid=");
                sb3.append(str);
                sb3.append("_result=");
                Long lValueOf = null;
                if (markMessageListModel2 != null && (list = markMessageListModel2.LIZJ) != null) {
                    numValueOf = Integer.valueOf(((ArrayList) list).size());
                } else {
                    numValueOf = null;
                }
                sb3.append(numValueOf);
                sb3.append("_hasMore=");
                if (markMessageListModel2 != null) {
                    boolValueOf = Boolean.valueOf(markMessageListModel2.LIZ);
                } else {
                    boolValueOf = null;
                }
                sb3.append(boolValueOf);
                sb3.append("_nextC=");
                if (markMessageListModel2 != null) {
                    lValueOf = Long.valueOf(markMessageListModel2.LIZIZ);
                }
                sb3.append(lValueOf);
                sb3.append("_cmd=");
                sb3.append(this.a.a);
                sb3.append("_cursor=");
                sb3.append(j3);
                restoreDeletedConvListHandler.logi(StringBuilderCache.release(sb3));
                if (markMessageListModel2 != null && markMessageListModel2.LIZ) {
                    long j4 = markMessageListModel2.LIZIZ;
                    if (j4 > j3) {
                        this.a.K3(i2, j2, j4, str);
                    }
                }
            }
        });
    }

    public final void J3(final String cid, long j2, int i2, final long j3, final boolean z, List<Long> list, final Function1<? super Boolean, Unit> allDoneCallback) {
        Integer numValueOf;
        String strJoinToString$default;
        Intrinsics.checkNotNullParameter(cid, "cid");
        Intrinsics.checkNotNullParameter(allDoneCallback, "allDoneCallback");
        StringBuilder sb = StringBuilderCache.get();
        String str = j;
        sb.append(str);
        sb.append("_cmd=");
        StringBuilder sb2 = new StringBuilder(this.a);
        sb2.append("_cursor=");
        sb2.append(this.g);
        sb.append((Object) sb2);
        sb.append("_开始恢复单个会话_cid=");
        sb.append(cid);
        sb.append("_minIndex=");
        sb.append(j3);
        sb.append("_mLen=");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("_msgIds=");
        if (list == null || (strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 6, null, null, 55, null)) == null) {
            strJoinToString$default = "null";
        }
        sb.append(strJoinToString$default);
        logi(StringBuilderCache.release(sb));
        M3(j3, cid);
        final Runnable runnable = new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler$restoreSingleConvWithCallback$resultOfProcessBlock$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (z) {
                    boolean zL3 = this.L3(j3, cid);
                    RestoreDeletedConvListHandler restoreDeletedConvListHandler = this;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(RestoreDeletedConvListHandler.j);
                    sb3.append("_恢复结果_cid=");
                    sb3.append(cid);
                    sb3.append("_result=");
                    sb3.append(zL3);
                    restoreDeletedConvListHandler.logi(StringBuilderCache.release(sb3));
                    allDoneCallback.invoke(Boolean.valueOf(zL3));
                    return;
                }
                allDoneCallback.invoke(Boolean.TRUE);
            }
        };
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler$restoreSingleConvWithCallback$afterRestoredHandleBlock$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                Boolean bool;
                Conversation conversationLJLILLLLZI = this.a.getConversationListModel().LJLILLLLZI(cid, true);
                if (conversationLJLILLLLZI != null && conversationLJLILLLLZI.getLastMessage() != null) {
                    final RestoreDeletedConvListHandler restoreDeletedConvListHandler = this.a;
                    DbType dbType = DbType.MSG;
                    DbExePriority dbExePriority = DbExePriority.NORMAL;
                    Boolean bool2 = Boolean.FALSE;
                    final String str2 = cid;
                    bool = (Boolean) restoreDeletedConvListHandler.executeReadBlock("restoreSingleConv.hasMsgByConversation", dbType, dbExePriority, bool2, new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler$restoreSingleConvWithCallback$afterRestoredHandleBlock$1$hasMsg$1
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            return Boolean.valueOf(restoreDeletedConvListHandler.getIMMsgDaoDelegate().hasMsgByConversation(str2));
                        }
                    });
                } else {
                    bool = Boolean.FALSE;
                }
                if (!bool.booleanValue()) {
                    RestoreDeletedConvListHandler restoreDeletedConvListHandler2 = this.a;
                    String str3 = cid;
                    restoreDeletedConvListHandler2.H3(str3, new ALambdaS68S1300000_41(restoreDeletedConvListHandler2, (RestoreDeletedConvListHandler) str3, (String) allDoneCallback, (Function1<? super Boolean, Unit>) runnable, (Runnable) 0));
                } else {
                    runnable.run();
                }
                return Unit.INSTANCE;
            }
        };
        if (list != null && !list.isEmpty()) {
            final ALambdaS514S0200000_41 aLambdaS514S0200000_41 = new ALambdaS514S0200000_41(iTaskRunnable, (ITaskRunnable<Unit>) allDoneCallback, (Function1<? super Boolean, Unit>) 2);
            List listChunked = CollectionsKt___CollectionsKt.chunked(list, 50);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("_开始_func=fetchSelectedMsg_cid=");
            sb3.append(cid);
            sb3.append("_patchSize=");
            sb3.append(listChunked.size());
            sb3.append("_msgIdsLen=");
            sb3.append(list.size());
            sb3.append("_cmd=");
            StringBuilder sb4 = new StringBuilder(this.a);
            sb4.append("_cursor=");
            sb4.append(this.g);
            sb3.append((Object) sb4);
            logi(StringBuilderCache.release(sb3));
            final AtomicInteger atomicInteger = new AtomicInteger(listChunked.size());
            Iterator it = listChunked.iterator();
            while (it.hasNext()) {
                it.next();
                GetRestoredMessageListByIdHandler getRestoredMessageListByIdHandler = new GetRestoredMessageListByIdHandler(this.imSdkContext, new IRequestListener<List<? extends Message>>() { // from class: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler$fetchSelectedMsgWithCallback$1
                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onFailure(IMError iMError) {
                        String string;
                        RestoreDeletedConvListHandler restoreDeletedConvListHandler = this.a;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(RestoreDeletedConvListHandler.j);
                        sb5.append("_cmd=");
                        StringBuilder sb6 = new StringBuilder(this.a.a);
                        sb6.append("_cursor=");
                        sb6.append(this.a.g);
                        sb5.append((Object) sb6);
                        sb5.append("_从Server接口拉取恢复失败_cid=");
                        sb5.append(cid);
                        sb5.append("_error=");
                        if (iMError != null) {
                            string = iMError.toString();
                        } else {
                            string = null;
                        }
                        sb5.append(string);
                        restoreDeletedConvListHandler.loge(StringBuilderCache.release(sb5));
                        if (atomicInteger.decrementAndGet() == 0) {
                            RestoreDeletedConvListHandler restoreDeletedConvListHandler2 = this.a;
                            final Function1<Boolean, Unit> function1 = aLambdaS514S0200000_41;
                            restoreDeletedConvListHandler2.execute("fetchSelectedMsgFailedAndNotify", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler$fetchSelectedMsgWithCallback$1$onFailure$1
                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                public final Object LJLJLLL() {
                                    function1.invoke(Boolean.FALSE);
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    }

                    @Override // com.bytedance.im.core.client.callback.IRequestListener
                    public final void onSuccess(List<? extends Message> list2) {
                        Integer numValueOf2;
                        List<? extends Message> list3 = list2;
                        RestoreDeletedConvListHandler restoreDeletedConvListHandler = this.a;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append(RestoreDeletedConvListHandler.j);
                        sb5.append("_cmd=");
                        StringBuilder sb6 = new StringBuilder(this.a.a);
                        sb6.append("_cursor=");
                        sb6.append(this.a.g);
                        sb5.append((Object) sb6);
                        sb5.append("_从Server接口拉取恢复成功=");
                        if (list3 != null) {
                            numValueOf2 = Integer.valueOf(list3.size());
                        } else {
                            numValueOf2 = null;
                        }
                        sb5.append(numValueOf2);
                        sb5.append("_cid=");
                        sb5.append(cid);
                        restoreDeletedConvListHandler.logi(StringBuilderCache.release(sb5));
                        RestoreDeletedConvListHandler.i.getClass();
                        ConcurrentSkipListMap<String, Integer> concurrentSkipListMap = RestoreDeletedConvListHandler.k;
                        Integer num = concurrentSkipListMap.get(cid);
                        int size = 0;
                        if (num == null) {
                            num = 0;
                        }
                        int iIntValue = num.intValue();
                        if (list3 != null) {
                            size = list3.size();
                        }
                        concurrentSkipListMap.put(cid, Integer.valueOf(iIntValue + size));
                        if (atomicInteger.decrementAndGet() == 0) {
                            RestoreDeletedConvListHandler restoreDeletedConvListHandler2 = this.a;
                            final Function1<Boolean, Unit> function1 = aLambdaS514S0200000_41;
                            restoreDeletedConvListHandler2.execute("fetchSelectedMsgDoneAndNotify", new ITaskRunnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.RestoreDeletedConvListHandler$fetchSelectedMsgWithCallback$1$onSuccess$3
                                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                public final Object LJLJLLL() {
                                    function1.invoke(Boolean.TRUE);
                                    return Unit.INSTANCE;
                                }
                            });
                        }
                    }
                });
                if (list.isEmpty()) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(GetRestoredMessageListByIdHandler.f);
                    sb5.append("_恢复会话内指定消息_fastFailed_msg=idList is empty_conversationId=");
                    sb5.append(cid);
                    getRestoredMessageListByIdHandler.loge(StringBuilderCache.release(sb5));
                } else {
                    getRestoredMessageListByIdHandler.d = cid;
                    getRestoredMessageListByIdHandler.e = 1;
                    GetMessagesByIdListRequestBody.Builder builder = new GetMessagesByIdListRequestBody.Builder();
                    builder.conversation_id(getRestoredMessageListByIdHandler.d);
                    builder.conversation_short_id(Long.valueOf(j2));
                    builder.conversation_type(Integer.valueOf(i2));
                    builder.server_message_id_list(list);
                    GetMessagesByIdListRequestBody getMessagesByIdListRequestBodyBuild = builder.build();
                    RequestBody.Builder builder2 = new RequestBody.Builder();
                    builder2.get_messages_by_server_id_list_body(getMessagesByIdListRequestBodyBuild);
                    getRestoredMessageListByIdHandler.B3(getRestoredMessageListByIdHandler.e, builder2.build(), new Object[0]);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(GetRestoredMessageListByIdHandler.f);
                    sb6.append("_恢复会话内指定消息_请求发出_cid=");
                    sb6.append(cid);
                    getRestoredMessageListByIdHandler.logi(StringBuilderCache.release(sb6));
                }
            }
            return;
        }
        iTaskRunnable.LJLJLLL();
    }
}
