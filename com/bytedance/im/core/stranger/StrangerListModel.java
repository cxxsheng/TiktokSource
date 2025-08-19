package com.bytedance.im.core.stranger;

import X.AbstractC20455714uG;
import X.C0UOF;
import X.C1860280yOt;
import X.InterfaceC20406414mJ;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IPageRequestListener;
import com.bytedance.im.core.client.mi.StrangerQueryType;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.IStrangerListModel;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.stranger.handler.mi.GetRecentStrangerHandlerMultiInstanceExt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class StrangerListModel extends MultiInstanceBaseObject implements IStrangerListModel {
    public final int a;
    public final StrangerQueryType b;
    public final Lazy c;
    public InterfaceC20406414mJ d;
    public long e;
    public long f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final void reset() {
        h3().clear();
    }

    public final Map<String, Conversation> h3() {
        return (Map) this.c.getValue();
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final boolean isLoading() {
        if (!this.g && !this.h) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final void Y3() {
        logi("StrangerListModel ", "onDeleteAllConversation");
        h3().clear();
        InterfaceC20406414mJ interfaceC20406414mJ = this.d;
        if (interfaceC20406414mJ != null) {
            interfaceC20406414mJ.Y3();
        }
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final void unregister() {
        this.d = null;
        List<IStrangerListModel> list = getStrangerManager().a;
        if (list != null) {
            ((ArrayList) list).remove(this);
        }
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final int LJJJLZIJ() {
        Object objExecuteReadBlock = executeReadBlock("getGarbageStrangerCount", DbType.CONV, DbExePriority.NORMAL, 0, new ITaskRunnable() { // from class: com.bytedance.im.core.stranger.StrangerListModel$getGarbageStrangerCount$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return Integer.valueOf(this.a.getIMConversationDaoDelegate().LLJIJIL());
            }
        });
        Intrinsics.checkNotNullExpressionValue(objExecuteReadBlock, "executeReadBlock(...)");
        return ((Number) objExecuteReadBlock).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.im.core.stranger.StrangerListModel$requestMore$1] */
    public final void i3() {
        if (this.h) {
            loge("StrangerListModel ", "requestMore blocked by loading now");
            return;
        }
        if (!this.j) {
            this.f = 0L;
            loge("StrangerListModel ", "requestMore no more, reset loadMoreVersion");
        } else {
            this.h = true;
            GetRecentStrangerHandlerMultiInstanceExt getRecentStrangerHandlerMultiInstanceExt = getGetRecentStrangerHandlerMultiInstanceExt();
            getStrangerManager().getClass();
            getRecentStrangerHandlerMultiInstanceExt.g3(Long.valueOf(this.f), new IPageRequestListener<List<? extends Conversation>>() { // from class: com.bytedance.im.core.stranger.StrangerListModel$requestMore$1
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    StrangerListModel strangerListModel = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onFailure: ");
                    sb.append(iMError);
                    strangerListModel.logi("StrangerListModel ", StringBuilderCache.release(sb));
                    this.a.h = false;
                }

                @Override // com.bytedance.im.core.client.callback.IPageRequestListener
                public final void onResult(List<? extends Conversation> list, long j, boolean z) {
                    Integer numValueOf;
                    List<? extends Conversation> list2 = list;
                    StrangerListModel strangerListModel = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onResult:");
                    if (list2 != null) {
                        numValueOf = Integer.valueOf(list2.size());
                    } else {
                        numValueOf = null;
                    }
                    sb.append(numValueOf);
                    sb.append(", ");
                    sb.append(j);
                    sb.append(", ");
                    sb.append(z);
                    strangerListModel.logi("StrangerListModel ", StringBuilderCache.release(sb));
                    StrangerListModel strangerListModel2 = this.a;
                    strangerListModel2.j = z;
                    strangerListModel2.f = j;
                    strangerListModel2.h = false;
                    if (strangerListModel2.getIMClient().getOptions().strangerModelRequestMoreOpt) {
                        this.a.logi("StrangerListModel ", "the strangerModelRequestMoreOpt true");
                        this.a.Lh(1, null);
                    } else {
                        this.a.Lh(0, null);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final void xb() {
        long maxIndexV2;
        logi("StrangerListModel ", "onMarkAllRead");
        for (Conversation conversation : h3().values()) {
            conversation.setUnreadCount(0L);
            conversation.setReadIndex(conversation.getLastMessageIndex());
            Message lastMessage = conversation.getLastMessage();
            if (lastMessage != null) {
                maxIndexV2 = lastMessage.getIndexInConversationV2();
            } else {
                maxIndexV2 = conversation.getMaxIndexV2();
            }
            conversation.setReadIndexV2(maxIndexV2);
            conversation.setReadBadgeCount(conversation.getBadgeCount());
            conversation.setUnreadSelfMentionedMessages(null);
            conversation.setB2cInfoMessage(null);
        }
        InterfaceC20406414mJ interfaceC20406414mJ = this.d;
        if (interfaceC20406414mJ != null) {
            interfaceC20406414mJ.xb();
        }
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final void Kh(AbstractC20455714uG observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.d = observer;
        StrangerManager strangerManager = getStrangerManager();
        if (strangerManager.a == null) {
            strangerManager.a = new ArrayList();
        }
        ((ArrayList) strangerManager.a).add(this);
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final Conversation getConversation(String str) {
        if (str != null && str.length() != 0) {
            return h3().get(str);
        }
        return null;
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final void Jh(Conversation conversation) {
        String conversationId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMemoryConversation:");
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        sb.append(conversationId);
        logi("StrangerListModel ", StringBuilderCache.release(sb));
        if (conversation != null) {
            Map<String, Conversation> mapH3 = h3();
            Intrinsics.checkNotNullExpressionValue(mapH3, "<get-conversationCache>(...)");
            mapH3.put(conversation.getConversationId(), conversation);
        }
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final void LJJJLL(Conversation conversation) {
        String conversationId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDeleteConversation:");
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        sb.append(conversationId);
        logi("StrangerListModel ", StringBuilderCache.release(sb));
        if (conversation != null) {
            h3().remove(conversation.getConversationId());
        }
        InterfaceC20406414mJ interfaceC20406414mJ = this.d;
        if (interfaceC20406414mJ != null) {
            interfaceC20406414mJ.LJJJLL(conversation);
        }
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final void Mh(final C1860280yOt observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getStrangerConversationListAsync updateTime:");
        final long j = Long.MAX_VALUE;
        sb.append(Long.MAX_VALUE);
        logi("StrangerListModel ", StringBuilderCache.release(sb));
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.stranger.StrangerListModel$getStrangerUnReadConvListAsync$task$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                StrangerListModel strangerListModel = this.a;
                strangerListModel.getStrangerManager().getClass();
                return strangerListModel.getStrangerConversations(0, this.a.a, j, 0L, true, -1L);
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.stranger.StrangerListModel$getStrangerUnReadConvListAsync$callback$1
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                List list = (List) obj;
                Intrinsics.checkNotNull(list);
                Iterator<T> it = list.iterator();
                long jMin = Long.MAX_VALUE;
                while (it.hasNext()) {
                    jMin = Math.min(jMin, ((Conversation) it.next()).getUpdatedTime());
                }
                StrangerListModel strangerListModel = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getStrangerConversationListAsync result nextMaxUpdateTime:");
                sb2.append(jMin);
                sb2.append(" size:");
                sb2.append(list.size());
                strangerListModel.logi("StrangerListModel ", StringBuilderCache.release(sb2));
                observer.LIZ(list);
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("StrangerListModel_getStrangerUnReadConvListAsync", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final void Nh(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStrangerTransfer: ");
        sb.append(conversationId);
        logi("StrangerListModel ", StringBuilderCache.release(sb));
        h3().remove(conversationId);
    }

    public final void g3(List<? extends Conversation> list) {
        if (list != null) {
            for (Conversation conversation : list) {
                Map<String, Conversation> mapH3 = h3();
                Intrinsics.checkNotNullExpressionValue(mapH3, "<get-conversationCache>(...)");
                mapH3.put(conversation.getConversationId(), conversation);
            }
        }
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final Conversation getConversation(long j) {
        Conversation conversation = null;
        if (j < 0) {
            return null;
        }
        for (Conversation conversation2 : h3().values()) {
            if (conversation2.getConversationShortId() == j) {
                conversation = conversation2;
            }
        }
        return conversation;
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final void Ih(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGetConversation:");
        sb.append(conversation.getConversationId());
        logi("StrangerListModel ", StringBuilderCache.release(sb));
        if (h3().containsKey(conversation.getConversationId())) {
            UpdateConversationInfo.Builder builder = new UpdateConversationInfo.Builder();
            builder.withConversation(conversation);
            builder.from("onGetConversation");
            builder.withNewReason(IMEnum.ConversationChangeReason.REFRESH_ALL);
            builder.withOldReason(2);
            UpdateConversationInfo updateConversationInfoBuild = builder.build();
            Intrinsics.checkNotNullExpressionValue(updateConversationInfoBuild, "build(...)");
            if (!onUpdateConversation(conversation, updateConversationInfoBuild)) {
                onUpdateConversation(conversation, updateConversationInfoBuild.getOldReason());
                return;
            }
            return;
        }
        Map<String, Conversation> mapH3 = h3();
        Intrinsics.checkNotNullExpressionValue(mapH3, "<get-conversationCache>(...)");
        mapH3.put(conversation.getConversationId(), conversation);
        InterfaceC20406414mJ interfaceC20406414mJ = this.d;
        if (interfaceC20406414mJ == null) {
            return;
        }
        interfaceC20406414mJ.Ih(conversation);
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final boolean yb(final String str) {
        if (isLoading()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refresh blocked by loading now:");
            sb.append(this.g);
            sb.append(", ");
            sb.append(this.h);
            loge("StrangerListModel ", StringBuilderCache.release(sb));
            return false;
        }
        this.g = true;
        logi("StrangerListModel ", "start");
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.stranger.StrangerListModel$refresh$task$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                long jMin;
                StrangerListModel strangerListModel = this.a;
                strangerListModel.f = strangerListModel.getSPUtils().N3();
                StrangerListModel strangerListModel2 = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onRun:");
                sb2.append(this.a.f);
                strangerListModel2.logi("StrangerListModel ", StringBuilderCache.release(sb2));
                StrangerListModel strangerListModel3 = this.a;
                strangerListModel3.getStrangerManager().getClass();
                StrangerListModel strangerListModel4 = this.a;
                List<Conversation> strangerConversations = strangerListModel3.getStrangerConversations(0, strangerListModel4.a, -1L, strangerListModel4.f, false, -1L);
                StrangerListModel strangerListModel5 = this.a;
                for (Conversation conversation : strangerConversations) {
                    long j = strangerListModel5.e;
                    if (j < 0) {
                        jMin = conversation.getUpdatedTime();
                    } else {
                        jMin = Math.min(j, conversation.getUpdatedTime());
                    }
                    strangerListModel5.e = jMin;
                }
                return strangerConversations;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback(str) { // from class: com.bytedance.im.core.stranger.StrangerListModel$refresh$callback$1
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                List<Conversation> list = (List) obj;
                StrangerListModel strangerListModel = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onResult:");
                sb2.append(list.size());
                strangerListModel.logi("StrangerListModel ", StringBuilderCache.release(sb2));
                StrangerListModel strangerListModel2 = this.a;
                strangerListModel2.g = false;
                strangerListModel2.i = true;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onQueryConversation:");
                sb3.append(list);
                strangerListModel2.logi("StrangerListModel ", StringBuilderCache.release(sb3));
                strangerListModel2.h3().clear();
                strangerListModel2.g3(list);
                InterfaceC20406414mJ interfaceC20406414mJ = strangerListModel2.d;
                if (interfaceC20406414mJ != null) {
                    interfaceC20406414mJ.y1(list, strangerListModel2.j);
                }
                int size = list.size();
                StrangerListModel strangerListModel3 = this.a;
                if (size < strangerListModel3.a) {
                    strangerListModel3.i3();
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("StrangerListModel_refresh", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
        return true;
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final boolean Lh(final int i, final String str) {
        if (!isLoading() && this.i && !h3().isEmpty()) {
            this.g = true;
            if (!this.j) {
                this.f = 0L;
                logi("StrangerListModel ", "no more, reset loadMoreVersion");
            }
            logi("StrangerListModel ", "start");
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.stranger.StrangerListModel$loadMore$task$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    long jMin;
                    StrangerListModel strangerListModel = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onRun:");
                    sb.append(this.a.e);
                    sb.append(", ");
                    sb.append(this.a.f);
                    strangerListModel.logi("StrangerListModel ", StringBuilderCache.release(sb));
                    StrangerListModel strangerListModel2 = this.a;
                    strangerListModel2.getStrangerManager().getClass();
                    StrangerListModel strangerListModel3 = this.a;
                    List<Conversation> strangerConversations = strangerListModel2.getStrangerConversations(0, 20, strangerListModel3.e, strangerListModel3.f, false, -1L);
                    StrangerListModel strangerListModel4 = this.a;
                    for (Conversation conversation : strangerConversations) {
                        long j = strangerListModel4.e;
                        if (j < 0) {
                            jMin = conversation.getUpdatedTime();
                        } else {
                            jMin = Math.min(j, conversation.getUpdatedTime());
                        }
                        strangerListModel4.e = jMin;
                    }
                    return strangerConversations;
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback(i, str) { // from class: com.bytedance.im.core.stranger.StrangerListModel$loadMore$callback$1
                public final /* synthetic */ int b;

                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    List<Conversation> list = (List) obj;
                    StrangerListModel strangerListModel = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onResult:");
                    sb.append(list.size());
                    sb.append(", ");
                    sb.append(this.a.e);
                    sb.append(" from ");
                    sb.append(this.b);
                    strangerListModel.logi("StrangerListModel ", StringBuilderCache.release(sb));
                    StrangerListModel strangerListModel2 = this.a;
                    strangerListModel2.g = false;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onLoadMoreConversation:");
                    sb2.append(Integer.valueOf(list.size()));
                    strangerListModel2.logi("StrangerListModel ", StringBuilderCache.release(sb2));
                    strangerListModel2.g3(list);
                    InterfaceC20406414mJ interfaceC20406414mJ = strangerListModel2.d;
                    if (interfaceC20406414mJ != null) {
                        interfaceC20406414mJ.V1(list, strangerListModel2.j);
                    }
                    if (list.size() < 20 && this.b != 1) {
                        this.a.i3();
                    }
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("StrangerListModel_loadMore", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore blocked by ");
        sb.append(this.g);
        sb.append(", ");
        sb.append(this.h);
        sb.append(", ");
        sb.append(this.i);
        sb.append(", ");
        sb.append(h3().size());
        loge("StrangerListModel ", StringBuilderCache.release(sb));
        return false;
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final void onUpdateConversation(Conversation conversation, int i) {
        String conversationId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateConversation:");
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        sb.append(conversationId);
        sb.append(", reason:");
        sb.append(i);
        logi("StrangerListModel ", StringBuilderCache.release(sb));
        if (conversation != null && h3().containsKey(conversation.getConversationId())) {
            Map<String, Conversation> mapH3 = h3();
            Intrinsics.checkNotNullExpressionValue(mapH3, "<get-conversationCache>(...)");
            mapH3.put(conversation.getConversationId(), conversation);
        }
        InterfaceC20406414mJ interfaceC20406414mJ = this.d;
        if (interfaceC20406414mJ != null) {
            interfaceC20406414mJ.onUpdateConversation(conversation, i);
        }
    }

    @Override // com.bytedance.im.core.model.IStrangerListModel
    public final boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        String conversationId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onUpdateConversation:");
        if (conversation != null) {
            conversationId = conversation.getConversationId();
        } else {
            conversationId = null;
        }
        sb.append(conversationId);
        sb.append(", info:");
        sb.append(updateConversationInfo);
        logi("StrangerListModel ", StringBuilderCache.release(sb));
        if (conversation != null && h3().containsKey(conversation.getConversationId())) {
            Map<String, Conversation> mapH3 = h3();
            Intrinsics.checkNotNullExpressionValue(mapH3, "<get-conversationCache>(...)");
            mapH3.put(conversation.getConversationId(), conversation);
        }
        InterfaceC20406414mJ interfaceC20406414mJ = this.d;
        if (interfaceC20406414mJ != null) {
            return interfaceC20406414mJ.onUpdateConversation(conversation, updateConversationInfo);
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StrangerListModel(int i, IMSdkContext temImSdkContext, StrangerQueryType strangerQueryType) {
        super(temImSdkContext);
        Intrinsics.checkNotNullParameter(temImSdkContext, "temImSdkContext");
        Intrinsics.checkNotNullParameter(strangerQueryType, "strangerQueryType");
        this.a = i;
        this.b = strangerQueryType;
        this.c = LazyKt__LazyJVMKt.lazy((StrangerListModel$conversationCache$2) new Function0<Map<String, Conversation>>() { // from class: com.bytedance.im.core.stranger.StrangerListModel$conversationCache$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, Conversation> invoke() {
                return Collections.synchronizedMap(new LinkedHashMap());
            }
        });
        this.e = -1L;
        this.j = true;
    }

    public final List<Conversation> getStrangerConversations(int i, int i2, long j, long j2, boolean z, long j3) {
        int i3 = C0UOF.LIZ[this.b.ordinal()];
        if (i3 != 1) {
            if (i3 != 2) {
                if (i3 == 3) {
                    return getIMConversationDaoDelegate().S(i2, j, j2, j3, z);
                }
                throw new NoWhenBranchMatchedException();
            }
            return getIMConversationDaoDelegate().LJIIJJI(i2, j, j2, j3, z);
        }
        return getIMConversationDaoDelegate().getStrangerConversations(0, i2, j, j2, z, j3);
    }
}
