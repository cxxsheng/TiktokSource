package com.bytedance.im.core.model;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.link.handler.LoadMsgByIndexV2RangeHandler;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS566S0200000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes37.dex */
public final class TrustWorthyManager extends MultiInstanceBaseObject {
    public final Object a;
    public final Map<String, Long> b;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    public final boolean h3() {
        if (!getIMClient().getOptions().recentLinkConfig.pullFromNetIfNoIndexV2) {
            return false;
        }
        if (this.imSdkContext.LJIIZILJ().i3() != 1 && this.imSdkContext.LJIIZILJ().getOptions().recentLinkConfig.enable != 1) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrustWorthyManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new Object();
        this.b = new LinkedHashMap();
    }

    public final long g3(final String str) {
        String str2;
        Long longOrNull;
        if (enableKVSplit()) {
            str2 = (String) queryKvDBSync("getTrustWorthyIndexFromKV", DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: com.bytedance.im.core.model.TrustWorthyManager$getTrustWorthyIndexFromKV$trustworthyIndexStr$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return this.a.getIMConversationKvDaoDelegate().get(str, "trustworhty_msg_index_v1");
                }
            });
        } else {
            str2 = (String) executeReadBlock("getTrustWorthyIndexFromKV", DbType.CONV, DbExePriority.NORMAL, null, new ITaskRunnable() { // from class: com.bytedance.im.core.model.TrustWorthyManager$getTrustWorthyIndexFromKV$trustworthyIndexStr$2
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    return this.a.getIMConversationKvDaoDelegate().get(str, "trustworhty_msg_index_v1");
                }
            });
        }
        if (str2 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
            return longOrNull.longValue();
        }
        return -1L;
    }

    public final void j3(Conversation conversation) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrustWorthyManager onSaveConversation: from ");
        sb.append("saveSingleConversation");
        sb.append(", cid:");
        sb.append(conversation.getConversationId());
        logi(StringBuilderCache.release(sb));
        if (Intrinsics.areEqual("saveSingleConversation", "trust_worthy_manager")) {
            return;
        }
        k3(conversation, "saveSingleConversation", null);
    }

    public final void i3(final String conversationId, final List<Message> list) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (!h3()) {
            logi("TrustWorthyManager onLoadHistory: not enabled!");
        } else if (!((ArrayList) list).isEmpty()) {
            final String str = "TrustWorthyManager_onLoadHistory";
            execute("TrustWorthyManager_onLoadHistory", new ITaskRunnable() { // from class: com.bytedance.im.core.model.TrustWorthyManager$onLoadHistory$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    T next;
                    final long index;
                    final TrustWorthyManager trustWorthyManager = this.a;
                    Object obj = trustWorthyManager.a;
                    final String str2 = conversationId;
                    List<Message> list2 = list;
                    String str3 = str;
                    synchronized (obj) {
                        final long jG3 = trustWorthyManager.g3(str2);
                        Iterator<T> it = list2.iterator();
                        if (!it.hasNext()) {
                            next = (T) null;
                        } else {
                            next = it.next();
                            if (it.hasNext()) {
                                long index2 = ((Message) next).getIndex();
                                do {
                                    T next2 = it.next();
                                    long index3 = ((Message) next2).getIndex();
                                    if (index2 > index3) {
                                        next = next2;
                                        index2 = index3;
                                    }
                                } while (it.hasNext());
                            }
                        }
                        Message message = next;
                        if (message != null) {
                            index = message.getIndex();
                        } else {
                            index = 0;
                        }
                        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.bytedance.im.core.model.TrustWorthyManager$onLoadHistory$1$1$task$1
                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(0);
                            }

                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                long j = index;
                                if ((1 <= j && j < jG3) || jG3 < 0) {
                                    trustWorthyManager.getIMConversationKvDaoDelegate().insertOrUpdate(str2, "trustworhty_msg_index_v1", String.valueOf(index));
                                }
                                return Unit.INSTANCE;
                            }
                        };
                        if (trustWorthyManager.enableKVSplit()) {
                            trustWorthyManager.writeKvDB(str3, DbExePriority.LOW, new TrustWorthyManager$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(function0));
                        } else {
                            DbType dbType = DbType.CONV;
                            if (trustWorthyManager.controlDbWrite(dbType)) {
                                trustWorthyManager.executeWrite(str3, dbType, DbExePriority.LOW, new TrustWorthyManager$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(function0));
                            } else {
                                function0.invoke();
                            }
                        }
                        trustWorthyManager.logi("TrustWorthyManager onLoadHistory, cid:" + str2 + " twIndex: " + jG3 + ", minIndexFromNet: " + index);
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }

    public final void k3(final Conversation conversation, String str, final TrustWorthyManager$onModelInitMsg$1$onSuccess$1 trustWorthyManager$onModelInitMsg$1$onSuccess$1) {
        String conversationId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrustWorthyManager onSaveConversationInternal: from ");
        sb.append(str);
        sb.append(", cid:");
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        sb.append(conversationId);
        logi(StringBuilderCache.release(sb));
        if (conversation == null) {
            if (trustWorthyManager$onModelInitMsg$1$onSuccess$1 != null) {
                trustWorthyManager$onModelInitMsg$1$onSuccess$1.onFailure(IMError.LIZIZ().LIZ);
                return;
            }
            return;
        }
        if (h3() && getIMClient().getOptions().recentLinkConfig.loadNewerOnFetchConversationInfo) {
            final long maxIndexV2FromServer = conversation.getMaxIndexV2FromServer();
            if (maxIndexV2FromServer <= 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("TrustWorthyManager onSaveConversation:  ");
                sb2.append(conversation.getConversationId());
                sb2.append(" server maxIndexV2 is ");
                sb2.append(maxIndexV2FromServer);
                sb2.append('!');
                logi(StringBuilderCache.release(sb2));
                if (trustWorthyManager$onModelInitMsg$1$onSuccess$1 != null) {
                    trustWorthyManager$onModelInitMsg$1$onSuccess$1.onSuccess(conversation);
                    return;
                }
                return;
            }
            execute("TrustWorthyManager_onSaveConversationInternal", new ITaskRunnable() { // from class: com.bytedance.im.core.model.TrustWorthyManager$onSaveConversationInternal$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    TrustWorthyManager trustWorthyManager = this.a;
                    DbType dbType = DbType.MSG;
                    DbExePriority dbExePriority = DbExePriority.NORMAL;
                    final TrustWorthyManager trustWorthyManager2 = this.a;
                    final Conversation conversation2 = conversation;
                    Object objExecuteReadBlock = trustWorthyManager.executeReadBlock("TrustWorthyManager.getMaxIndexV2", dbType, dbExePriority, -1L, new ITaskRunnable() { // from class: com.bytedance.im.core.model.TrustWorthyManager$onSaveConversationInternal$1$localMaxIndexV2$1
                        @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                        public final Object LJLJLLL() {
                            return Long.valueOf(trustWorthyManager2.getIMMsgDaoDelegate().getMaxIndexV2(conversation2.getConversationId()));
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(objExecuteReadBlock, "executeReadBlock(...)");
                    long jCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(((Number) objExecuteReadBlock).longValue(), this.a.getIMClient().getOptions().recentLinkConfig.baseIndexV2);
                    if (maxIndexV2FromServer > jCoerceAtLeast) {
                        TrustWorthyManager trustWorthyManager3 = this.a;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("TrustWorthyManager onSaveConversation: ");
                        sb3.append(conversation.getConversationId());
                        sb3.append(" localIndex:");
                        sb3.append(jCoerceAtLeast);
                        sb3.append(", serverIndex:");
                        sb3.append(maxIndexV2FromServer);
                        sb3.append(", pull missing msg.");
                        trustWorthyManager3.logi(StringBuilderCache.release(sb3));
                        int i = this.a.getIMClient().getOptions().recentLinkConfig.loadNewerOnFetchConversationInfoMaxMsgCount;
                        long j = maxIndexV2FromServer;
                        long j2 = i;
                        if (j - jCoerceAtLeast > j2) {
                            jCoerceAtLeast = j - j2;
                            TrustWorthyManager trustWorthyManager4 = this.a;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("TrustWorthyManager onSaveConversation: ");
                            sb4.append(conversation.getConversationId());
                            sb4.append(" localIndex:");
                            sb4.append(jCoerceAtLeast);
                            sb4.append(", serverIndex:");
                            sb4.append(maxIndexV2FromServer);
                            sb4.append(", adjust due to limit is ");
                            sb4.append(i);
                            trustWorthyManager4.logi(StringBuilderCache.release(sb4));
                        }
                        final TrustWorthyManager trustWorthyManager5 = this.a;
                        IMSdkContext iMSdkContext = trustWorthyManager5.imSdkContext;
                        final Conversation conversation3 = conversation;
                        final IRequestListener<Conversation> iRequestListener = trustWorthyManager$onModelInitMsg$1$onSuccess$1;
                        new LoadMsgByIndexV2RangeHandler(iMSdkContext, new IRequestListener<LoadMsgByIndexV2RangeResult>() { // from class: com.bytedance.im.core.model.TrustWorthyManager$onSaveConversationInternal$1.1
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                IRequestListener<Conversation> iRequestListener2 = iRequestListener;
                                if (iRequestListener2 != null) {
                                    iRequestListener2.onFailure(iMError);
                                }
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult) {
                                Integer numValueOf;
                                List<Message> list;
                                LoadMsgByIndexV2RangeResult loadMsgByIndexV2RangeResult2 = loadMsgByIndexV2RangeResult;
                                TrustWorthyManager trustWorthyManager6 = trustWorthyManager5;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("TrustWorthyManager onSaveConversation: ");
                                sb5.append(conversation3.getConversationId());
                                sb5.append(" , pull missing msg success, msgCount: ");
                                Boolean boolValueOf = null;
                                if (loadMsgByIndexV2RangeResult2 != null && (list = loadMsgByIndexV2RangeResult2.LJFF) != null) {
                                    numValueOf = Integer.valueOf(((ArrayList) list).size());
                                } else {
                                    numValueOf = null;
                                }
                                sb5.append(numValueOf);
                                sb5.append(", isFull: ");
                                if (loadMsgByIndexV2RangeResult2 != null) {
                                    boolValueOf = Boolean.valueOf(loadMsgByIndexV2RangeResult2.LIZIZ);
                                }
                                sb5.append(boolValueOf);
                                sb5.append("!.");
                                trustWorthyManager6.logi(StringBuilderCache.release(sb5));
                                IRequestListener<Conversation> iRequestListener2 = iRequestListener;
                                if (iRequestListener2 != null) {
                                    iRequestListener2.onSuccess(conversation3);
                                }
                                ALambdaS566S0200000_41 aLambdaS566S0200000_41 = new ALambdaS566S0200000_41(trustWorthyManager5, conversation3, 42);
                                final TrustWorthyManager trustWorthyManager7 = trustWorthyManager5;
                                ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.model.TrustWorthyManager$onSaveConversationInternal$1$1$onSuccess$callback$1
                                    @Override // com.bytedance.im.core.internal.task.ITaskCallback
                                    public final void LLIIJI(Object obj) {
                                        Conversation conversation4 = (Conversation) obj;
                                        if (conversation4 != null) {
                                            ConversationListModel conversationListModel = trustWorthyManager7.getConversationListModel();
                                            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
                                            builder.withOldReason(2);
                                            builder.withConversation(conversation4);
                                            builder.from("TrustWorthyManager_onSuccess");
                                            conversationListModel.k1(builder.build());
                                        }
                                    }
                                };
                                TrustWorthyManager trustWorthyManager8 = trustWorthyManager5;
                                DbTaskParams<T> dbTaskParams = new DbTaskParams<>("TrustWorthyManager_onSaveConversationInternal", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, new TrustWorthyManager$sam$com_bytedance_im_core_internal_task_ITaskRunnable$0(aLambdaS566S0200000_41));
                                dbTaskParams.LJFF = iTaskCallback;
                                trustWorthyManager8.executeDB(dbTaskParams);
                            }
                        }).H3(2, jCoerceAtLeast, maxIndexV2FromServer, conversation.getConversationId());
                        return Unit.INSTANCE;
                    }
                    IRequestListener<Conversation> iRequestListener2 = trustWorthyManager$onModelInitMsg$1$onSuccess$1;
                    if (iRequestListener2 != null) {
                        iRequestListener2.onSuccess(conversation);
                        return Unit.INSTANCE;
                    }
                    return null;
                }
            }, null);
            return;
        }
        logi("TrustWorthyManager onSaveConversation: not enabled!");
        if (trustWorthyManager$onModelInitMsg$1$onSuccess$1 != null) {
            trustWorthyManager$onModelInitMsg$1$onSuccess$1.onSuccess(conversation);
        }
    }
}
