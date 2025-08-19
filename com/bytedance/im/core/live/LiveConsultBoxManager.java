package com.bytedance.im.core.live;

import X.C1858210yLY;
import X.C1858500yM1;
import X.C1858520yM3;
import X.InterfaceC1858440yLv;
import X.InterfaceC1858510yM2;
import X.InterfaceC1858570yM8;
import X.InterfaceC20391414jt;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.model.Consumer;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkHighFreqSqlOpt1AB;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class LiveConsultBoxManager extends BoxManager implements InterfaceC1858440yLv {
    public final LruCache<String, Conversation> b;
    public final Map<String, Conversation> c;
    public LiveConsultBox d;
    public boolean e;
    public boolean f;
    public long g;
    public boolean h;
    public ConcurrentHashMap<String, Long> i;
    public long j;
    public final CopyOnWriteArraySet<InterfaceC1858570yM8> k;
    public final CopyOnWriteArraySet<InterfaceC1858510yM2> l;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    @Override // X.InterfaceC1858440yLv
    public final void loadMore() {
        if (!this.e && this.f && !this.c.isEmpty()) {
            this.e = true;
            if (!this.h) {
                logi("no more");
            }
            logi("LiveConsultBox.loadMore start");
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.live.LiveConsultBoxManager$loadMore$task$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    long jMin;
                    LiveConsultBoxManager liveConsultBoxManager = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LiveConsultBox.loadMore onRun:");
                    sb.append(this.a.g);
                    liveConsultBoxManager.logi(StringBuilderCache.release(sb));
                    List<Conversation> consultBoxConversation = this.a.getIMConversationDaoDelegate().getConsultBoxConversation(20, this.a.g);
                    LiveConsultBoxManager liveConsultBoxManager2 = this.a;
                    for (Conversation conversation : consultBoxConversation) {
                        long j = liveConsultBoxManager2.g;
                        if (j < 0) {
                            jMin = conversation.getUpdatedTime();
                        } else {
                            jMin = Math.min(j, conversation.getUpdatedTime());
                        }
                        liveConsultBoxManager2.g = jMin;
                    }
                    return consultBoxConversation;
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.live.LiveConsultBoxManager$loadMore$callback$1
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    List<? extends Conversation> list = (List) obj;
                    LiveConsultBoxManager liveConsultBoxManager = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LiveConsultBox.loadMore onResult:");
                    sb.append(list.size());
                    sb.append(", ");
                    sb.append(this.a.g);
                    liveConsultBoxManager.logi(StringBuilderCache.release(sb));
                    LiveConsultBoxManager liveConsultBoxManager2 = this.a;
                    liveConsultBoxManager2.e = false;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onLoadMoreConversation:");
                    sb2.append(Integer.valueOf(list.size()));
                    liveConsultBoxManager2.logi(StringBuilderCache.release(sb2));
                    liveConsultBoxManager2.k3(list);
                    CopyOnWriteArraySet<InterfaceC1858510yM2> copyOnWriteArraySet = liveConsultBoxManager2.l;
                    if (copyOnWriteArraySet != null && !copyOnWriteArraySet.isEmpty()) {
                        CopyOnWriteArraySet<InterfaceC1858510yM2> copyOnWriteArraySet2 = liveConsultBoxManager2.l;
                        Intrinsics.checkNotNull(copyOnWriteArraySet2);
                        Iterator<InterfaceC1858510yM2> it = copyOnWriteArraySet2.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            it.next().V1(list, liveConsultBoxManager2.h);
                        }
                    }
                    if (list.size() < 20) {
                        this.a.h = false;
                    }
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("LiveConsultBoxManager_loadMore", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadMore blocked by ");
        sb.append(this.e);
        sb.append(", ");
        sb.append(false);
        sb.append(", ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.c.size());
        loge(StringBuilderCache.release(sb));
    }

    @Override // X.InterfaceC1858440yLv
    public final void refresh() {
        if (this.e || (ImSdkHighFreqSqlOpt1AB.LIZ(this.imSdkContext) && getSPUtils().m3(2) <= 0)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refresh blocked by loading now:");
            sb.append(this.e);
            sb.append(", ");
            sb.append(false);
            sb.append(", version=");
            sb.append(getSPUtils().m3(2));
            loge(StringBuilderCache.release(sb));
            return;
        }
        this.e = true;
        this.g = -1L;
        logi("LiveConsultBox.refresh start");
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.live.LiveConsultBoxManager$refresh$task$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                long jMin;
                this.a.logi("LiveConsultBox.refresh onRun");
                List<Conversation> consultBoxConversation = this.a.getIMConversationDaoDelegate().getConsultBoxConversation(20, -1L);
                LiveConsultBoxManager liveConsultBoxManager = this.a;
                for (Conversation conversation : consultBoxConversation) {
                    long j = liveConsultBoxManager.g;
                    if (j < 0) {
                        jMin = conversation.getUpdatedTime();
                    } else {
                        jMin = Math.min(j, conversation.getUpdatedTime());
                    }
                    liveConsultBoxManager.g = jMin;
                }
                return consultBoxConversation;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.live.LiveConsultBoxManager$refresh$callback$1
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                List<? extends Conversation> list = (List) obj;
                LiveConsultBoxManager liveConsultBoxManager = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onResult:");
                sb2.append(list.size());
                liveConsultBoxManager.logi(StringBuilderCache.release(sb2));
                LiveConsultBoxManager liveConsultBoxManager2 = this.a;
                liveConsultBoxManager2.e = false;
                liveConsultBoxManager2.f = true;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onRefreshConversation:");
                sb3.append(Integer.valueOf(list.size()));
                liveConsultBoxManager2.logi(StringBuilderCache.release(sb3));
                liveConsultBoxManager2.c.clear();
                liveConsultBoxManager2.k3(list);
                CopyOnWriteArraySet<InterfaceC1858510yM2> copyOnWriteArraySet = liveConsultBoxManager2.l;
                if (copyOnWriteArraySet != null && !copyOnWriteArraySet.isEmpty()) {
                    CopyOnWriteArraySet<InterfaceC1858510yM2> copyOnWriteArraySet2 = liveConsultBoxManager2.l;
                    Intrinsics.checkNotNull(copyOnWriteArraySet2);
                    Iterator<InterfaceC1858510yM2> it = copyOnWriteArraySet2.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().y1(list, liveConsultBoxManager2.h);
                    }
                }
                if (list.size() < 20) {
                    this.a.h = false;
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("LiveConsultBoxManager_refresh", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // X.InterfaceC1858440yLv
    public final void a(C1858500yM1 c1858500yM1) {
        CopyOnWriteArraySet<InterfaceC1858510yM2> copyOnWriteArraySet;
        if (h3() && (copyOnWriteArraySet = this.l) != null) {
            copyOnWriteArraySet.add(c1858500yM1);
        }
    }

    @Override // com.bytedance.im.core.live.BoxManager
    public final Conversation i3(Map<String, ? extends Conversation> map) {
        Conversation conversationI3 = super.i3(map);
        if (conversationI3 == null) {
            return getIMConversationDaoDelegate().getLatestConsultBoxConversation();
        }
        return conversationI3;
    }

    @Override // X.InterfaceC1858440yLv
    public final void l2(C1858500yM1 c1858500yM1) {
        CopyOnWriteArraySet<InterfaceC1858510yM2> copyOnWriteArraySet;
        if (h3() && (copyOnWriteArraySet = this.l) != null) {
            copyOnWriteArraySet.remove(c1858500yM1);
        }
    }

    @Override // X.InterfaceC1858440yLv
    public final void n1(C1858520yM3 c1858520yM3) {
        CopyOnWriteArraySet<InterfaceC1858570yM8> copyOnWriteArraySet;
        if (h3() && (copyOnWriteArraySet = this.k) != null) {
            copyOnWriteArraySet.add(c1858520yM3);
        }
    }

    @Override // X.InterfaceC1858440yLv
    public final void q(C1858520yM3 c1858520yM3) {
        CopyOnWriteArraySet<InterfaceC1858570yM8> copyOnWriteArraySet;
        if (h3() && (copyOnWriteArraySet = this.k) != null) {
            copyOnWriteArraySet.remove(c1858520yM3);
        }
    }

    public final void Jh(Conversation conversation) {
        if (h3() && conversation != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("conversation is in box, conversation id: ");
            sb.append(conversation.getConversationId());
            logi(StringBuilderCache.release(sb));
            Map<String, Conversation> map = this.c;
            if (map != null) {
                map.put(conversation.getConversationId(), conversation);
            }
            this.b.put(conversation.getConversationId(), conversation);
        }
    }

    @Override // X.InterfaceC1858440yLv
    public final void LLJJIJIL(final IRequestListener<LiveConsultBox> iRequestListener) {
        if (h3()) {
            logi("getConsultBox");
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.live.LiveConsultBoxManager$getConsultBox$task$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    IMConversationBuildParams iMConversationBuildParams = new IMConversationBuildParams();
                    iMConversationBuildParams.LIZ();
                    this.a.i = new ConcurrentHashMap<>();
                    InterfaceC20391414jt iMConversationDaoDelegate = this.a.getIMConversationDaoDelegate();
                    final LiveConsultBoxManager liveConsultBoxManager = this.a;
                    iMConversationDaoDelegate.LJJIFFI(iMConversationBuildParams, true, new Consumer() { // from class: com.bytedance.im.core.live.LiveConsultBoxManager$getConsultBox$task$1.1
                        @Override // com.bytedance.im.core.db.model.Consumer
                        public final void accept(Object obj) {
                            LiveConsultBoxManager liveConsultBoxManager2 = liveConsultBoxManager;
                            liveConsultBoxManager2.g3((Conversation) obj, liveConsultBoxManager2.i);
                        }
                    });
                    LiveConsultBoxManager liveConsultBoxManager2 = this.a;
                    liveConsultBoxManager2.j = BoxManager.j3(liveConsultBoxManager2.i);
                    LiveConsultBoxManager liveConsultBoxManager3 = this.a;
                    return liveConsultBoxManager3.i3(liveConsultBoxManager3.c);
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.live.LiveConsultBoxManager$getConsultBox$taskCallback$1
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    Conversation conversation = (Conversation) obj;
                    if (conversation == null) {
                        IRequestListener<LiveConsultBox> iRequestListener2 = iRequestListener;
                        if (iRequestListener2 != null) {
                            iRequestListener2.onSuccess(null);
                            return;
                        }
                        return;
                    }
                    LiveConsultBoxManager liveConsultBoxManager = this;
                    liveConsultBoxManager.d = new LiveConsultBox(liveConsultBoxManager.j, conversation);
                    IRequestListener<LiveConsultBox> iRequestListener3 = iRequestListener;
                    if (iRequestListener3 == null) {
                        return;
                    }
                    iRequestListener3.onSuccess(this.d);
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("LiveConsultBoxManager_getConsultBox", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
            return;
        }
        IMError iMError = IMError.LIZIZ().LIZ;
        iMError.LIZJ = "consult box exp close";
        iRequestListener.onFailure(iMError);
    }

    public final Conversation getConversation(String conversationId) {
        Map<String, Conversation> map;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (h3() && !TextUtils.isEmpty(conversationId)) {
            Conversation conversation = this.b.get(conversationId);
            if (conversation == null && (map = this.c) != null && !map.isEmpty() && (conversation = this.c.get(conversationId)) != null) {
                this.b.put(conversationId, conversation);
            }
            return conversation;
        }
        return null;
    }

    public final void k3(List<? extends Conversation> list) {
        if (list != null) {
            for (Conversation conversation : list) {
                Map<String, Conversation> mConversationMap = this.c;
                Intrinsics.checkNotNullExpressionValue(mConversationMap, "mConversationMap");
                mConversationMap.put(conversation.getConversationId(), conversation);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveConsultBoxManager(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.b = new LruCache<>(getIMClient().getOptions().ConsultConversationLruSize);
        this.c = Collections.synchronizedMap(new LinkedHashMap());
        this.g = -1L;
        this.h = true;
        this.i = new ConcurrentHashMap<>();
        this.d = null;
        this.k = new CopyOnWriteArraySet<>();
        this.l = new CopyOnWriteArraySet<>();
    }

    @Override // X.InterfaceC1858440yLv
    public final Conversation w(String uid) {
        Map<String, Conversation> map;
        Intrinsics.checkNotNullParameter(uid, "uid");
        Conversation conversation = null;
        if (h3() && !TextUtils.isEmpty(uid)) {
            for (Conversation conversation2 : this.b.snapshot().values()) {
                if (Intrinsics.areEqual(conversation2.getCoreInfo().getExt().get("a:s_service_provider_uid"), uid)) {
                    conversation = conversation2;
                }
            }
            if (conversation == null && (map = this.c) != null && !map.isEmpty()) {
                Map<String, Conversation> map2 = this.c;
                Intrinsics.checkNotNull(map2);
                for (Conversation conversation3 : map2.values()) {
                    if (Intrinsics.areEqual(conversation3.getCoreInfo().getExt().get("a:s_service_provider_uid"), uid)) {
                        this.b.put(conversation3.getConversationId(), conversation3);
                        conversation = conversation3;
                    }
                }
            }
            return conversation;
        }
        loge("getConsultConversation", "disable exp or uid is empty");
        return null;
    }

    @Override // X.InterfaceC1858440yLv
    public final void LJJIIJZLJL(String conversationId, boolean z, IRequestListener<Conversation> iRequestListener) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (getConversation(conversationId) == null) {
            return;
        }
        getIMHandlerCenter().changeStickTop(conversationId, z, iRequestListener);
    }

    @Override // X.InterfaceC1858440yLv
    public final void LJJJJLL(String conversationId, boolean z, C1858210yLY c1858210yLY) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (getConversation(conversationId) == null) {
            return;
        }
        getIMHandlerCenter().changeMute(conversationId, z, c1858210yLY);
    }
}
