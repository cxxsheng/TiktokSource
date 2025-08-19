package com.bytedance.im.core.stranger.handler;

import android.util.Pair;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkMaxStrangerCountPerRefreshSettings;
import com.bytedance.im.core.exp.ImSdkWaitCheckerOptAB;
import com.bytedance.im.core.exp.ImStrangeGarbageListAB;
import com.bytedance.im.core.internal.db.IMConversationDaoReadDelegate;
import com.bytedance.im.core.internal.db.wrapper.ISQLiteDatabase;
import com.bytedance.im.core.internal.link.handler.IMBaseHandler;
import com.bytedance.im.core.internal.link.handler.IMHandlerDBConfig;
import com.bytedance.im.core.internal.queue.RequestItem;
import com.bytedance.im.core.internal.task.ExecutorType;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.CollectionUtils;
import com.bytedance.im.core.internal.utils.KtUtils;
import com.bytedance.im.core.internal.utils.ThreadUtils;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationListModel;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IStrangerListModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SaveMsgResult;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.proto.ConversationRecentMessage;
import com.bytedance.im.core.proto.GetRecentStrangerMessageReqBody;
import com.bytedance.im.core.proto.GetRecentStrangerMessageRespBody;
import com.bytedance.im.core.proto.IMCMD;
import com.bytedance.im.core.proto.MessageBody;
import com.bytedance.im.core.proto.RequestBody;
import com.bytedance.im.core.proto.Response;
import com.bytedance.im.core.proto.ResponseBody;
import com.bytedance.im.core.stranger.StrangerManager;
import com.bytedance.im.core.stranger.StrangerUtil;
import com.bytedance.im.core.stranger.handler.GetRecentStrangerHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes37.dex */
public final class GetRecentStrangerHandler extends IMBaseHandler<List<? extends Conversation>> {
    public final String d;
    public final int e;
    public final LoadMode f;
    public final long g;
    public long h;
    public int i;
    public int j;

    public static final class Companion {
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean s3() {
        return true;
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final ExecutorType u3() {
        return ExecutorType.RECEIVE_MESSAGE_DB;
    }

    static {
        new Companion();
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class LoadMode {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadMode[] $VALUES;
        public static final LoadMode LOAD_MORE;
        public static final LoadMode REFRESH;

        public static EnumEntries<LoadMode> getEntries() {
            return $ENTRIES;
        }

        public static LoadMode[] values() {
            return (LoadMode[]) $VALUES.clone();
        }

        static {
            LoadMode loadMode = new LoadMode("REFRESH", 0);
            REFRESH = loadMode;
            LoadMode loadMode2 = new LoadMode("LOAD_MORE", 1);
            LOAD_MORE = loadMode2;
            LoadMode[] loadModeArr = {loadMode, loadMode2};
            $VALUES = loadModeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadModeArr);
        }

        public static LoadMode valueOf(String str) {
            return (LoadMode) Enum.valueOf(LoadMode.class, str);
        }

        public LoadMode(String str, int i) {
        }
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final IMHandlerDBConfig t3() {
        return new IMHandlerDBConfig(DbAction.WRITE, DbExePriority.NORMAL, DbType.MSG);
    }

    public static final class Result {
        public final GetRecentStrangerMessageRespBody LIZ;
        public final List<Conversation> LIZIZ;
        public long LIZJ;
        public long LIZLLL;
        public final long LJ;
        public final boolean LJFF;
        public boolean LJI;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Result)) {
                return false;
            }
            Result result = (Result) obj;
            return Intrinsics.areEqual(this.LIZ, result.LIZ) && Intrinsics.areEqual(this.LIZIZ, result.LIZIZ) && this.LIZJ == result.LIZJ && this.LIZLLL == result.LIZLLL && this.LJ == result.LJ && this.LJFF == result.LJFF && this.LJI == result.LJI;
        }

        public final int hashCode() {
            int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
            long j = this.LIZJ;
            int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
            long j2 = this.LIZLLL;
            int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
            long j3 = this.LJ;
            return ((((i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + (this.LJI ? 1231 : 1237);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Result{cons:");
            sb.append(this.LIZIZ.size());
            sb.append(", pageMaxVersion:");
            sb.append(this.LIZJ);
            sb.append(", pageMinVersion:");
            sb.append(this.LIZLLL);
            sb.append(", nextVersion:");
            sb.append(this.LJ);
            sb.append(", hasMore:");
            sb.append(this.LIZ.has_more);
            sb.append(", shouldLoadMore:");
            sb.append(this.LJI);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public Result(GetRecentStrangerMessageRespBody body, List<Conversation> conversations, long j, long j2, long j3, boolean z, boolean z2) {
            Intrinsics.checkNotNullParameter(body, "body");
            Intrinsics.checkNotNullParameter(conversations, "conversations");
            this.LIZ = body;
            this.LIZIZ = conversations;
            this.LIZJ = j;
            this.LIZLLL = j2;
            this.LJ = j3;
            this.LJFF = z;
            this.LJI = z2;
        }
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final boolean z3(RequestItem item) {
        ResponseBody responseBody;
        Intrinsics.checkNotNullParameter(item, "item");
        Response response = item.e;
        if (response != null && (responseBody = response.body) != null && responseBody.get_recent_stranger_message != null) {
            return true;
        }
        return false;
    }

    public final void H3(Result result) {
        if (this.f == LoadMode.REFRESH) {
            if (!result.LJFF) {
                getSPUtils().R4(this.g);
            } else if (result.LJ > 0) {
                getSPUtils().R4(result.LJ);
            }
            if (this.j == 1 && result.LIZJ > 0) {
                getSPUtils().S4(result.LIZJ);
                return;
            }
            return;
        }
        if (result.LJ < 0) {
            return;
        }
        long jN3 = getSPUtils().N3();
        if (this.g == jN3) {
            getSPUtils().R4(result.LJ);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateVersion loadMoreVersion changed:");
        sb.append(this.g);
        sb.append(", ");
        sb.append(jN3);
        loge(StringBuilderCache.release(sb));
    }

    public final void G3(long j, long j2) {
        if (j <= j2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("request invalid version, source:");
            sb.append(this.d);
            sb.append(", loadMode:");
            sb.append(this.f);
            sb.append(", maxVersion:");
            sb.append(j);
            sb.append(", minVersion:");
            sb.append(j2);
            loge(StringBuilderCache.release(sb));
            return;
        }
        if (!getIMClient().getBridge().enableStranger()) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("source:");
        sb2.append(this.d);
        sb2.append(", loadMode:");
        sb2.append(this.f);
        sb2.append(", maxVersion:");
        sb2.append(j);
        sb2.append(", minVersion:");
        sb2.append(j2);
        logi(StringBuilderCache.release(sb2));
        GetRecentStrangerMessageReqBody.Builder builder = new GetRecentStrangerMessageReqBody.Builder();
        builder.latest_stranger_version(Long.valueOf(j));
        builder.earliest_stranger_version(Long.valueOf(j2));
        builder.source(this.d);
        builder.new_user(Integer.valueOf(getIMClient().getBridge().isNewUser() ? 1 : 0));
        String bizInfo = getBridge().getBizInfo();
        if (bizInfo != null) {
            builder.biz_info(bizInfo);
        }
        RequestBody.Builder builder2 = new RequestBody.Builder();
        builder2.get_recent_stranger_message(builder.build());
        C3(builder2.build(), new Object[0]);
    }

    @Override // com.bytedance.im.core.internal.link.handler.IMBaseHandler
    public final void x3(final RequestItem item, Runnable runnable) {
        boolean z;
        boolean zBooleanValue;
        Intrinsics.checkNotNullParameter(item, "item");
        boolean z2 = true;
        if (item.p3() && z3(item)) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seqId:");
        sb.append(item.a);
        sb.append(", success:");
        sb.append(z);
        logi(StringBuilderCache.release(sb));
        if (z) {
            GetRecentStrangerMessageRespBody get_recent_stranger_message = item.e.body.get_recent_stranger_message;
            Intrinsics.checkNotNullExpressionValue(get_recent_stranger_message, "get_recent_stranger_message");
            long jLIZ = KtUtils.LIZ(item);
            ArrayList arrayList = new ArrayList();
            long jLongValue = 0;
            Long l = get_recent_stranger_message.next_stranger_version;
            if (l != null) {
                jLongValue = l.longValue();
            }
            Boolean bool = get_recent_stranger_message.has_more;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            final Result result = new Result(get_recent_stranger_message, arrayList, 0L, 0L, jLongValue, zBooleanValue, false);
            this.j++;
            ISQLiteDatabase iSQLiteDatabaseG3 = null;
            try {
                iSQLiteDatabaseG3 = getTransactionDelegate().g3("GetRecentStrangerHandler ");
                F3(get_recent_stranger_message, result, jLIZ);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("loadMode:");
                sb2.append(this.f);
                sb2.append(", pageCount:");
                sb2.append(this.j);
                sb2.append(", result:");
                sb2.append(result);
                logi(StringBuilderCache.release(sb2));
                H3(result);
            } finally {
                try {
                    getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetRecentStrangerHandler ", z2);
                    ThreadUtils.LIZJ(new Runnable() { // from class: com.bytedance.im.core.stranger.handler.GetRecentStrangerHandler$handleResponse$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            GetRecentStrangerHandler getRecentStrangerHandler = this.a;
                            GetRecentStrangerHandler.Result result2 = result;
                            getRecentStrangerHandler.logi("onResponseResult");
                            if (getRecentStrangerHandler.f == GetRecentStrangerHandler.LoadMode.REFRESH) {
                                if (result2.LJI) {
                                    getRecentStrangerHandler.G3(result2.LJ, getRecentStrangerHandler.h);
                                    return;
                                }
                                getRecentStrangerHandler.getGetRecentStrangerHandlerMultiInstanceExt().c = false;
                                if (!ImStrangeGarbageListAB.enable(getRecentStrangerHandler.imSdkContext)) {
                                    getRecentStrangerHandler.getStrangerManager().LLJLL();
                                } else if (!ImSdkWaitCheckerOptAB.LIZ(getRecentStrangerHandler.imSdkContext)) {
                                    getRecentStrangerHandler.getWaitChecker().n3(Intrinsics.areEqual(getRecentStrangerHandler.d, "code_up"));
                                } else {
                                    getRecentStrangerHandler.getWaitChecker().o3();
                                }
                                getRecentStrangerHandler.getGetRecentStrangerHandlerMultiInstanceExt().i3();
                                return;
                            }
                            getRecentStrangerHandler.getGetRecentStrangerHandlerMultiInstanceExt().b = false;
                            if (!ImSdkWaitCheckerOptAB.LIZ(getRecentStrangerHandler.imSdkContext)) {
                                getRecentStrangerHandler.getWaitChecker().n3(Intrinsics.areEqual(getRecentStrangerHandler.d, "code_up"));
                            } else {
                                getRecentStrangerHandler.getWaitChecker().o3();
                            }
                            getRecentStrangerHandler.o3(result2.LIZIZ, result2.LJ, result2.LJFF);
                        }
                    });
                    return;
                } catch (Throwable th) {
                }
            }
            getTransactionDelegate().h3(iSQLiteDatabaseG3, "GetRecentStrangerHandler ", z2);
            ThreadUtils.LIZJ(new Runnable() { // from class: com.bytedance.im.core.stranger.handler.GetRecentStrangerHandler$handleResponse$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GetRecentStrangerHandler getRecentStrangerHandler = this.a;
                    GetRecentStrangerHandler.Result result2 = result;
                    getRecentStrangerHandler.logi("onResponseResult");
                    if (getRecentStrangerHandler.f == GetRecentStrangerHandler.LoadMode.REFRESH) {
                        if (result2.LJI) {
                            getRecentStrangerHandler.G3(result2.LJ, getRecentStrangerHandler.h);
                            return;
                        }
                        getRecentStrangerHandler.getGetRecentStrangerHandlerMultiInstanceExt().c = false;
                        if (!ImStrangeGarbageListAB.enable(getRecentStrangerHandler.imSdkContext)) {
                            getRecentStrangerHandler.getStrangerManager().LLJLL();
                        } else if (!ImSdkWaitCheckerOptAB.LIZ(getRecentStrangerHandler.imSdkContext)) {
                            getRecentStrangerHandler.getWaitChecker().n3(Intrinsics.areEqual(getRecentStrangerHandler.d, "code_up"));
                        } else {
                            getRecentStrangerHandler.getWaitChecker().o3();
                        }
                        getRecentStrangerHandler.getGetRecentStrangerHandlerMultiInstanceExt().i3();
                        return;
                    }
                    getRecentStrangerHandler.getGetRecentStrangerHandlerMultiInstanceExt().b = false;
                    if (!ImSdkWaitCheckerOptAB.LIZ(getRecentStrangerHandler.imSdkContext)) {
                        getRecentStrangerHandler.getWaitChecker().n3(Intrinsics.areEqual(getRecentStrangerHandler.d, "code_up"));
                    } else {
                        getRecentStrangerHandler.getWaitChecker().o3();
                    }
                    getRecentStrangerHandler.o3(result2.LIZIZ, result2.LJ, result2.LJFF);
                }
            });
            return;
        }
        ThreadUtils.LIZJ(new Runnable() { // from class: com.bytedance.im.core.stranger.handler.GetRecentStrangerHandler$handleResponse$2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GetRecentStrangerHandler getRecentStrangerHandler = this.a;
                RequestItem requestItem = item;
                getRecentStrangerHandler.logi("onResponseError");
                if (getRecentStrangerHandler.f == GetRecentStrangerHandler.LoadMode.REFRESH) {
                    getRecentStrangerHandler.getGetRecentStrangerHandlerMultiInstanceExt().c = false;
                    getRecentStrangerHandler.getStrangerManager().LLJLL();
                    getRecentStrangerHandler.getGetRecentStrangerHandlerMultiInstanceExt().i3();
                } else {
                    getRecentStrangerHandler.getGetRecentStrangerHandlerMultiInstanceExt().b = false;
                    getRecentStrangerHandler.l3(IMError.LIZ(requestItem));
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v1, types: [T, com.bytedance.im.core.model.Conversation] */
    /* JADX WARN: Type inference failed for: r10v26 */
    /* JADX WARN: Type inference failed for: r10v27 */
    public final void F3(GetRecentStrangerMessageRespBody getRecentStrangerMessageRespBody, Result result, long j) {
        ?? G3;
        T t2;
        List<ConversationRecentMessage> list = getRecentStrangerMessageRespBody.messages;
        if (CollectionUtils.LIZ(list)) {
            return;
        }
        long jMax = Long.MIN_VALUE;
        long jMin = Long.MAX_VALUE;
        for (ConversationRecentMessage conversationRecentMessage : list) {
            if (conversationRecentMessage != null && conversationRecentMessage.conversation_id != null && conversationRecentMessage.conversation_short_id != null) {
                if (conversationRecentMessage.version.longValue() > 0) {
                    Long version = conversationRecentMessage.version;
                    Intrinsics.checkNotNullExpressionValue(version, "version");
                    jMax = Math.max(jMax, version.longValue());
                    Long version2 = conversationRecentMessage.version;
                    Intrinsics.checkNotNullExpressionValue(version2, "version");
                    jMin = Math.min(jMin, version2.longValue());
                }
                String str = conversationRecentMessage.conversation_id;
                if (str != null && conversationRecentMessage.conversation_short_id != null) {
                    final ArrayList arrayList = new ArrayList();
                    List<MessageBody> list2 = conversationRecentMessage.ext_messages;
                    if (list2 != null) {
                        for (MessageBody messageBody : list2) {
                            try {
                                try {
                                } catch (Throwable th) {
                                    th = th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                            }
                            try {
                                getNewMsgNotifyHandlerMultiInstanceExt().p3(this.e, messageBody, false, new Pair<>("s:msg_get_by_pull", String.valueOf(System.currentTimeMillis())), 7);
                                if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                                    getDelayTaskWrapperManager().a.k3(0, 500L, null, messageBody);
                                } else {
                                    getWaitChecker().j3(0, messageBody, null);
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                CatcherTrace.reportThrowable(th, "c.b.i.co.str3.ha.get6", "prext1me", "java/lang/Throwable", ProfileManager.VERSION);
                                loge("processResponseInternal saveExt error", th);
                            }
                        }
                    }
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    List<MessageBody> list3 = conversationRecentMessage.messages;
                    if (list3 != null) {
                        Message lastMsg = null;
                        for (MessageBody messageBody2 : list3) {
                            try {
                                try {
                                    try {
                                        SaveMsgResult saveMsgResultP3 = getNewMsgNotifyHandlerMultiInstanceExt().p3(this.e, messageBody2, false, new Pair<>("s:msg_get_by_pull", String.valueOf(System.currentTimeMillis())), 7);
                                        if (saveMsgResultP3 != null && saveMsgResultP3.message != null && !saveMsgResultP3.message.isDeleted() && saveMsgResultP3.message.getSvrStatus() == 0) {
                                            if (saveMsgResultP3.LIZ) {
                                                Message message = saveMsgResultP3.message;
                                                Intrinsics.checkNotNullExpressionValue(message, "message");
                                                arrayList.add(message);
                                            }
                                            lastMsg = saveMsgResultP3.message;
                                            try {
                                                Intrinsics.checkNotNullExpressionValue(lastMsg, "message");
                                                getAspectWrapper().I1(lastMsg, linkedHashMap);
                                                if (ImSdkWaitCheckerOptAB.LIZ(this.imSdkContext)) {
                                                    getDelayTaskWrapperManager().a.k3(0, 500L, null, messageBody2);
                                                } else {
                                                    try {
                                                        getWaitChecker().j3(0, messageBody2, null);
                                                    } catch (Throwable th4) {
                                                        th = th4;
                                                        CatcherTrace.reportThrowable(th, "c.b.i.co.str3.ha.get6", "prme", "java/lang/Throwable", ProfileManager.VERSION);
                                                        loge("processResponseInternal saveMessage error", th);
                                                    }
                                                }
                                            } catch (Throwable th5) {
                                                th = th5;
                                            }
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                }
                            } catch (Throwable th8) {
                                th = th8;
                            }
                        }
                        if (lastMsg != null) {
                            final Ref.ObjectRef objectRef = new Ref.ObjectRef();
                            if (conversationRecentMessage.messages.get(0) != null) {
                                IMConversationDaoReadDelegate iMConversationDaoReadDelegate = getIMConversationDaoReadDelegate();
                                Integer conversation_type = conversationRecentMessage.messages.get(0).conversation_type;
                                Intrinsics.checkNotNullExpressionValue(conversation_type, "conversation_type");
                                conversation_type.intValue();
                                G3 = iMConversationDaoReadDelegate.h3(str, "GetRecentStranger", true);
                            } else {
                                G3 = getIMConversationDaoReadDelegate().g3(str, "GetRecentStranger");
                            }
                            objectRef.element = G3;
                            if (G3 == 0) {
                                StrangerUtil strangerUtil = getStrangerUtil();
                                Intrinsics.checkNotNull(lastMsg);
                                strangerUtil.getClass();
                                Intrinsics.checkNotNullParameter(lastMsg, "lastMsg");
                                Conversation conversation = new Conversation(strangerUtil.getModuleDepend());
                                conversation.setConversationId(conversationRecentMessage.conversation_id);
                                Long conversation_short_id = conversationRecentMessage.conversation_short_id;
                                Intrinsics.checkNotNullExpressionValue(conversation_short_id, "conversation_short_id");
                                conversation.setConversationShortId(conversation_short_id.longValue());
                                conversation.setConversationType(lastMsg.getConversationType());
                                conversation.setMemberCount(2);
                                ArrayList arrayList2 = new ArrayList();
                                arrayList2.add(Long.valueOf(strangerUtil.getUid()));
                                arrayList2.add(Long.valueOf(strangerUtil.getConversationModelMultiInstanceExt().getUidFromConversationId(conversation.getConversationId())));
                                conversation.setMemberIds(arrayList2);
                                conversation.setIsMember(true);
                                conversation.setInboxType(0);
                                conversation.setStranger(true);
                                strangerUtil.h3(conversation, conversationRecentMessage, lastMsg);
                                conversation.setLegalUid(j);
                                if (getDebugConfigUtils().isDebug()) {
                                    conversation.setLegalFrom("GetRecentStrangerHandler");
                                }
                                getIMConversationDaoDelegate().insertConversation(conversation);
                                t2 = conversation;
                            } else {
                                if (G3.isDeleted()) {
                                    G3.setDeleted(0);
                                    G3.setDeleteTime(0L);
                                }
                                StrangerUtil strangerUtil2 = getStrangerUtil();
                                Intrinsics.checkNotNull(lastMsg);
                                strangerUtil2.h3(G3, conversationRecentMessage, lastMsg);
                                getIMConversationDaoDelegate().updateConversation(G3, true);
                                t2 = G3;
                            }
                            objectRef.element = t2;
                            if (!linkedHashMap.isEmpty()) {
                                ((Conversation) objectRef.element).addLocalKV(linkedHashMap);
                                writeKvDB("GetRecentStranger", DbExePriority.NORMAL, new ITaskRunnable() { // from class: com.bytedance.im.core.stranger.handler.GetRecentStrangerHandler$processRecentMessages$1
                                    @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                                    public final Object LJLJLLL() {
                                        return Integer.valueOf(this.a.getIMConversationKvDaoDelegate().insertOrUpdateKV(objectRef.element.getConversationId(), MapsKt__MapsKt.toMap(linkedHashMap)));
                                    }
                                });
                            }
                            this.i++;
                            T t3 = objectRef.element;
                            if (t3 == 0) {
                                loge("GetRecentStrangerHandler  saveStrangerConversation faild");
                            } else {
                                result.LIZIZ.add(t3);
                                final Conversation conversation2 = (Conversation) objectRef.element;
                                Intrinsics.checkNotNull(str);
                                if (getConversationListModel().getConversation(str) != null) {
                                    ThreadUtils.LIZJ(new Runnable() { // from class: com.bytedance.im.core.stranger.handler.GetRecentStrangerHandler$notifyConversationUpdate$1
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            if (!arrayList.isEmpty()) {
                                                this.getObserverUtils().onGetMessage(arrayList, 7, new ReceiveMsgExtra());
                                            }
                                            ConversationListModel conversationListModel = this.getConversationListModel();
                                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                            builder.withConversation(conversation2);
                                            builder.withOldReason(2);
                                            builder.withNewReason(IMEnum.ConversationChangeReason.MSG_UPDATE);
                                            builder.from("GetRecentStrangerHandler");
                                            builder.LIZ.LIZJ = true;
                                            conversationListModel.k1(builder.build());
                                        }
                                    });
                                } else {
                                    getIMConversationDaoDelegate().updateConversationSortOrder(conversation2);
                                    ThreadUtils.LIZJ(new Runnable() { // from class: com.bytedance.im.core.stranger.handler.GetRecentStrangerHandler$notifyConversationUpdate$2
                                        public CallbackRunnable _d_p;

                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            StrangerManager strangerManager = this.a.getStrangerManager();
                                            Conversation conversation3 = conversation2;
                                            strangerManager.getClass();
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("onGetConversation:");
                                            sb.append(conversation3.getConversationId());
                                            strangerManager.logi(StringBuilderCache.release(sb));
                                            if (strangerManager.getIMClient().getOptions().enableStranger) {
                                                if (strangerManager.d.get(conversation3.getConversationId()) != null) {
                                                    strangerManager.d.put(conversation3.getConversationId(), conversation3);
                                                }
                                                if (strangerManager.a != null) {
                                                    for (int i = 0; i < ((ArrayList) strangerManager.a).size(); i++) {
                                                        ((IStrangerListModel) ((ArrayList) strangerManager.a).get(i)).Ih(conversation3);
                                                    }
                                                }
                                            }
                                            if (!arrayList.isEmpty()) {
                                                this.a.getObserverUtils().onGetMessage(arrayList, 10, new ReceiveMsgExtra());
                                            }
                                        }
                                    });
                                }
                            }
                        }
                    }
                    loge("processResponseInternal lastMessage invalid!!!");
                }
            }
        }
        result.LIZJ = jMax;
        result.LIZLLL = jMin;
        if (this.f == LoadMode.REFRESH && result.LJFF && result.LJ > this.h && this.i < ImSdkMaxStrangerCountPerRefreshSettings.getValue(this.imSdkContext)) {
            result.LJI = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GetRecentStrangerHandler(IMSdkContext iMSdkContext, IPageRequestListener<List<Conversation>> iPageRequestListener, String source, int i, LoadMode loadMode) {
        super(IMCMD.GET_RECENT_STRANGER_MESSAGE.getValue(), iMSdkContext, iPageRequestListener);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(loadMode, "loadMode");
        this.d = source;
        this.e = i;
        this.f = loadMode;
        this.g = getSPUtils().N3();
    }
}
