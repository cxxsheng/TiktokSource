package com.bytedance.im.core.internal.link.handler.conversation;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.ab_settings.ABSettingsManager;
import com.bytedance.im.core.abtest.ConversationExtOpConfig;
import com.bytedance.im.core.abtest.GroupMemberConfig;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImGroupMemberVersionExp;
import com.bytedance.im.core.exp.ImSdkConversationExtOpAB;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.link.handler.ReportCoreExtHandler;
import com.bytedance.im.core.internal.link.handler.ReportSettingExtHandler;
import com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoListHandler;
import com.bytedance.im.core.internal.link.handler.conversation.member.LoadMemberHandler;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ExecutorFactory;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.metric.IMMonitor;
import com.bytedance.im.core.metric.TeaEventMonitorBuilder;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.SaveConvResult;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConversationInfoV2;
import com.bytedance.im.core.proto.GetConversationInfoListV2RequestBody;
import com.bytedance.im.core.proto.GetConversationInfoV2RequestBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.ParticipantsPage;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.utils.aggregation.AggregationTrigger;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class GetConversationInfoListHandler extends IMBaseHandler<List<SaveConvResult>> {
    public final boolean d;
    public List<Conversation> e;
    public final Map<Long, String> f;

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
        if (this.d) {
            if (!useHandlerExecutor(512)) {
                return null;
            }
            return ExecutorType.NORM_PRIORITY_SINGLE;
        }
        if (!useHandlerExecutor(512)) {
            return null;
        }
        return ExecutorType.DEFAULT;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem requestItem) {
        if (requestItem.e.body != null && requestItem.e.body.get_conversation_info_list_v2_body != null && requestItem.e.body.get_conversation_info_list_v2_body.conversation_info_list != null) {
            return true;
        }
        return false;
    }

    public final void I3(int i, Collection<String> collection) {
        if (collection != null && !collection.isEmpty()) {
            List list = (List) ((ConcurrentHashMap) getTaskCheckerManager().i.LIZ).get(Integer.valueOf(i));
            if (list == null) {
                return;
            }
            list.removeAll(collection);
            if (list.isEmpty() && getTaskCheckerManager().j.LIZJ(Integer.valueOf(i))) {
                getObserverUtils().m3(i);
            }
        }
    }

    public final void F3(final int i, final Map<String, MessageBody> map) {
        Executor executorLLIIIZ;
        Set<String> setKeySet;
        if (map != null && !map.isEmpty()) {
            if (this.d && (setKeySet = map.keySet()) != null && !setKeySet.isEmpty()) {
                ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) getTaskCheckerManager().i.LIZ;
                if (concurrentHashMap.get(Integer.valueOf(i)) == null) {
                    concurrentHashMap.put(Integer.valueOf(i), new ArrayList(setKeySet));
                } else {
                    ((List) concurrentHashMap.get(Integer.valueOf(i))).addAll(setKeySet);
                }
            }
            if (this.d) {
                executorLLIIIZ = getExecutorFactory().LLIILII();
            } else {
                executorLLIIIZ = getExecutorFactory().LLIIIZ();
            }
            DbTaskParams dbTaskParams = new DbTaskParams("GetConversationInfoListHandler.getInner", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, new ITaskRunnable() { // from class: X.14du
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    GetConversationInfoListHandler getConversationInfoListHandler = this.a;
                    Map map2 = map;
                    int i2 = i;
                    getConversationInfoListHandler.getClass();
                    getConversationInfoListHandler.e = new ArrayList();
                    Iterator it = map2.values().iterator();
                    while (it.hasNext()) {
                        Conversation conversationK3 = getConversationInfoListHandler.getGetConversationInfoHandlerMultiInstanceExt().k3(i2, (MessageBody) it.next());
                        if (conversationK3 != null) {
                            ((ArrayList) getConversationInfoListHandler.e).add(conversationK3);
                        }
                    }
                    ArrayList arrayList = new ArrayList();
                    for (MessageBody messageBody : map2.values()) {
                        GetConversationInfoV2RequestBody.Builder builder = new GetConversationInfoV2RequestBody.Builder();
                        builder.conversation_id(messageBody.conversation_id);
                        builder.conversation_short_id(messageBody.conversation_short_id);
                        builder.conversation_type(messageBody.conversation_type);
                        builder.member_param(getConversationInfoListHandler.getGroupMemberHelper().k3(messageBody.conversation_type.intValue(), messageBody.conversation_id, "GetConversationInfoListHandler"));
                        GetConversationInfoV2RequestBody getConversationInfoV2RequestBodyBuild = builder.build();
                        ((HashMap) getConversationInfoListHandler.f).put(messageBody.conversation_short_id, messageBody.conversation_id);
                        arrayList.add(getConversationInfoV2RequestBodyBuild);
                    }
                    RequestBody.Builder builder2 = new RequestBody.Builder();
                    builder2.get_conversation_info_list_v2_body(new GetConversationInfoListV2RequestBody(arrayList));
                    getConversationInfoListHandler.B3(i2, builder2.build(), map2);
                    return null;
                }
            });
            dbTaskParams.LJI = executorLLIIIZ;
            executeDB(dbTaskParams);
        }
    }

    public final void H3(RequestItem requestItem, List<SaveConvResult> list) {
        List<Long> list2;
        if (requestItem.e.body != null && requestItem.e.body.get_conversation_info_list_v2_body != null && requestItem.e.body.get_conversation_info_list_v2_body.failed_conversation_short_ids != null && !requestItem.e.body.get_conversation_info_list_v2_body.failed_conversation_short_ids.isEmpty()) {
            list2 = requestItem.e.body.get_conversation_info_list_v2_body.failed_conversation_short_ids;
        } else {
            list2 = null;
        }
        ArrayList arrayList = new ArrayList();
        if (list != null) {
            arrayList.addAll(list);
        }
        if (list2 != null && !list2.isEmpty()) {
            Iterator<Long> it = list2.iterator();
            while (it.hasNext()) {
                String str = (String) ((HashMap) this.f).get(it.next());
                if (str != null) {
                    arrayList.add(new SaveConvResult(str, null, false, false, null, false));
                }
            }
        }
        if (arrayList.isEmpty()) {
            k3(requestItem);
            G3(requestItem, "result_callback_false", arrayList, false);
        } else {
            n3(arrayList);
            G3(requestItem, "result_callback_true", arrayList, true);
        }
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem requestItem, Runnable runnable) {
        boolean z;
        final ArrayList arrayList;
        long jCurrentTimeMillis;
        GroupMemberConfig groupMemberConfig;
        Boolean bool;
        List<? extends Member> listP3;
        MessageBody messageBody;
        final int iIntValue = requestItem.d.inbox_type.intValue();
        final Map map = (Map) requestItem.k3(0);
        if (requestItem.p3() && z3(requestItem)) {
            z = true;
        } else {
            z = false;
        }
        getIMPerfMonitor().u3(requestItem.LJLLI(), "conv_info_list", z);
        final HashSet hashSet = new HashSet();
        if (!z) {
            getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoListHandler.1
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:25:0x0087  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        Method dump skipped, instructions count: 264
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoListHandler.AnonymousClass1.run():void");
                }
            });
            return;
        }
        List<ConversationInfoV2> list = requestItem.e.body.get_conversation_info_list_v2_body.conversation_info_list;
        if (list != null && !list.isEmpty()) {
            arrayList = new ArrayList();
            for (ConversationInfoV2 conversationInfoV2 : list) {
                if (map != null && (messageBody = (MessageBody) map.get(conversationInfoV2.conversation_id)) != null) {
                    jCurrentTimeMillis = messageBody.create_time.longValue();
                } else {
                    jCurrentTimeMillis = System.currentTimeMillis();
                }
                SaveConvResult saveConvResultI3 = getGetConversationInfoHandlerMultiInstanceExt().i3(iIntValue, jCurrentTimeMillis, conversationInfoV2, KtUtils.LIZ(requestItem));
                arrayList.add(saveConvResultI3);
                if (saveConvResultI3 != null && saveConvResultI3.LIZIZ != null) {
                    IMSdkContext context = this.imSdkContext;
                    Intrinsics.checkNotNullParameter(context, "context");
                    if (context.isPigeon()) {
                        groupMemberConfig = new GroupMemberConfig(0, LivePhotoEditExperiments.DEFAULT, 100, 50, 10);
                    } else {
                        groupMemberConfig = new GroupMemberConfig(2, LivePhotoEditExperiments.DEFAULT, 100, 50, 10);
                    }
                    ABSettingsManager.LIZ.getClass();
                    if (((GroupMemberConfig) ABSettingsManager.LIZLLL(context, "im_group_member_opt", groupMemberConfig, false)).LIZ() == 0) {
                        if (conversationInfoV2.first_page_participants != null) {
                            listP3 = getConvertUtils().p3(saveConvResultI3.LIZIZ.getConversationId(), conversationInfoV2.first_page_participants.participants, null);
                        } else {
                            listP3 = null;
                        }
                        saveConvResultI3.LJ = listP3;
                    }
                    ParticipantsPage participantsPage = conversationInfoV2.first_page_participants;
                    if (participantsPage != null && (bool = participantsPage.has_more) != null && bool.booleanValue()) {
                        hashSet.add(conversationInfoV2.conversation_id);
                    }
                }
            }
            if (ImGroupMemberVersionExp.LIZ(this.imSdkContext)) {
                getAggregationManager().h3(AggregationTrigger.MANUAL_TRIGGER_GET_CONV_MEMBER_LIST);
            }
        } else {
            arrayList = null;
        }
        getIMHandlerCenter().postRunnable(new Runnable() { // from class: com.bytedance.im.core.internal.link.handler.conversation.GetConversationInfoListHandler.2
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                long jLJFF;
                final GetConversationInfoListHandler getConversationInfoListHandler = GetConversationInfoListHandler.this;
                RequestItem requestItem2 = requestItem;
                int i = iIntValue;
                Map map2 = map;
                Set set = hashSet;
                List<SaveConvResult> list2 = arrayList;
                getConversationInfoListHandler.getClass();
                HashSet hashSet2 = new HashSet();
                if (list2 != null && !list2.isEmpty()) {
                    final ArrayList arrayList2 = new ArrayList();
                    for (SaveConvResult saveConvResult : list2) {
                        Conversation conversation = saveConvResult.LIZIZ;
                        if (conversation != null) {
                            arrayList2.add(conversation);
                            hashSet2.add(conversation.getConversationId());
                            if (!conversation.isStranger() && !conversation.isInStrangerBox()) {
                                getConversationInfoListHandler.getStrangerManager().LJJJLL(conversation);
                            }
                            if (set.contains(conversation.getConversationId())) {
                                new LoadMemberHandler(getConversationInfoListHandler.imSdkContext).G3(conversation.getConversationId());
                            } else if (saveConvResult.LJ != null) {
                                getConversationInfoListHandler.getConversationListModel().onLoadMember2(conversation.getConversationId(), saveConvResult.LJ);
                            }
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        ConversationListModel conversationListModel = getConversationInfoListHandler.getConversationListModel();
                        UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                        builder.LIZ.conversations = (Conversation[]) arrayList2.toArray(new Conversation[arrayList2.size()]);
                        builder.withOldReason(5);
                        builder.withNewReason(IMEnum.ConversationChangeReason.REFRESH_ALL);
                        boolean z2 = !getConversationInfoListHandler.getCommonUtil().h3();
                        UpdateConversationInfo updateConversationInfo = builder.LIZ;
                        updateConversationInfo.LIZJ = z2;
                        updateConversationInfo.LIZLLL = true;
                        builder.from("GetConversationInfoListHandler_onResponseResult");
                        conversationListModel.k1(builder.build());
                    }
                    getConversationInfoListHandler.H3(requestItem2, list2);
                    ExecutorFactory executorFactory = getConversationInfoListHandler.getExecutorFactory();
                    IMSdkContext context2 = getConversationInfoListHandler.imSdkContext;
                    Intrinsics.checkNotNullParameter(context2, "context");
                    ConversationExtOpConfig conversationExtOpConfig = ImSdkConversationExtOpAB.LIZIZ;
                    if (conversationExtOpConfig != null) {
                        jLJFF = conversationExtOpConfig.LJFF();
                    } else {
                        ImSdkConversationExtOpAB.LIZ.getClass();
                        jLJFF = ImSdkConversationExtOpAB.LIZJ(context2).LJFF();
                    }
                    executorFactory.a.postDelayed(new Runnable() { // from class: X.14h2
                        @Override // java.lang.Runnable
                        public final void run() {
                            GetConversationInfoListHandler getConversationInfoListHandler2 = getConversationInfoListHandler;
                            List<Conversation> list3 = arrayList2;
                            getConversationInfoListHandler2.getClass();
                            for (Conversation conversation2 : list3) {
                                new ReportCoreExtHandler(getConversationInfoListHandler2.imSdkContext).I3(conversation2);
                                new ReportSettingExtHandler(getConversationInfoListHandler2.imSdkContext).I3(conversation2);
                            }
                        }
                    }, Long.valueOf(jLJFF).longValue());
                } else {
                    getConversationInfoListHandler.H3(requestItem2, list2);
                }
                IMMonitor.LJI(requestItem2, true).LIZ();
                getConversationInfoListHandler.E3(i, 1);
                if (getConversationInfoListHandler.d) {
                    if (map2 != null) {
                        getConversationInfoListHandler.I3(i, map2.keySet());
                    } else {
                        return;
                    }
                } else if (map2 == null) {
                    return;
                }
                if (hashSet2.isEmpty()) {
                    getConversationInfoListHandler.getIMPerfMonitor().g3(2, -3001, map2, getConversationInfoListHandler.d);
                    return;
                }
                for (String str : map2.keySet()) {
                    MessageBody messageBody2 = (MessageBody) map2.get(str);
                    if (messageBody2 != null) {
                        if (hashSet2.contains(str)) {
                            getConversationInfoListHandler.getIMPerfMonitor().t3(str, 3, 0, messageBody2, getConversationInfoListHandler.d);
                        } else {
                            getConversationInfoListHandler.getIMPerfMonitor().t3(str, 2, -3001, messageBody2, getConversationInfoListHandler.d);
                        }
                    }
                }
            }
        });
    }

    public GetConversationInfoListHandler(IMSdkContext iMSdkContext, boolean z, IRequestListener<List<SaveConvResult>> iRequestListener) {
        super(IMCMD.GET_CONVERSATION_INFO_LIST_V2.getValue(), iMSdkContext, iRequestListener);
        this.f = new HashMap();
        this.d = z;
    }

    public final void G3(final RequestItem requestItem, final String str, final List list, final boolean z) {
        execute("mobRequestResult", new ITaskRunnable() { // from class: X.14fu
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                int i;
                int i2;
                String str2;
                GetConversationInfoListHandler getConversationInfoListHandler = this.a;
                boolean z2 = z;
                List<SaveConvResult> list2 = list;
                RequestItem requestItem2 = requestItem;
                String str3 = str;
                getConversationInfoListHandler.getClass();
                ArrayList arrayList = new ArrayList();
                if (z2 && list2 != null) {
                    i = 1;
                    if (((HashMap) getConversationInfoListHandler.f).size() != list2.size()) {
                        HashSet hashSet = new HashSet();
                        for (SaveConvResult saveConvResult : list2) {
                            if (saveConvResult != null && (str2 = saveConvResult.LIZ) != null && !saveConvResult.LJFF) {
                                hashSet.add(str2);
                            }
                        }
                        for (Object obj : ((HashMap) getConversationInfoListHandler.f).values()) {
                            if (!hashSet.contains(obj)) {
                                arrayList.add(obj);
                            }
                        }
                        i2 = -1;
                    } else {
                        i2 = 1;
                    }
                } else {
                    i = 0;
                    if (list2 != null) {
                        arrayList.addAll(((HashMap) getConversationInfoListHandler.f).values());
                        i2 = -2;
                    } else {
                        i2 = -3;
                    }
                }
                try {
                    TeaEventMonitorBuilder teaEventMonitorBuilder = new TeaEventMonitorBuilder(getConversationInfoListHandler.imSdkContext);
                    teaEventMonitorBuilder.LIZ = "get_conversation_info_list_api_result";
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(i), "result");
                    teaEventMonitorBuilder.LIZ(IMError.LIZ(requestItem2).toString(), "error_msg");
                    teaEventMonitorBuilder.LIZ(Integer.valueOf(i2), "sub_code");
                    StringBuilder sb = new StringBuilder();
                    Iterator it = arrayList.iterator();
                    if (it.hasNext()) {
                        while (true) {
                            sb.append((CharSequence) it.next());
                            if (!it.hasNext()) {
                                break;
                            }
                            sb.append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                    teaEventMonitorBuilder.LIZ(sb.toString(), "leak_conv_id_list");
                    teaEventMonitorBuilder.LIZ(str3, "from");
                    teaEventMonitorBuilder.LJ(1.0E-4f);
                    return null;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.i.co.in.lin.ha.con3.get61", "lambda$mobRequestResult$2", "java/lang/Throwable", ProfileManager.VERSION);
                    return null;
                }
            }
        }, null);
    }
}
