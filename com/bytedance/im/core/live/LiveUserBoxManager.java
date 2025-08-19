package com.bytedance.im.core.live;

import X.C1858210yLY;
import X.C1858540yM5;
import X.C1858550yM6;
import X.InterfaceC1858240yLb;
import X.InterfaceC1858560yM7;
import X.InterfaceC1858580yM9;
import X.InterfaceC20391414jt;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.db.model.Consumer;
import com.bytedance.im.core.db.model.IMConversationBuildParams;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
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
public final class LiveUserBoxManager extends BoxManager implements InterfaceC1858240yLb {
    public final LruCache<String, Conversation> b;
    public final Map<String, Conversation> c;
    public LiveUserBox d;
    public boolean e;
    public boolean f;
    public long g;
    public boolean h;
    public ConcurrentHashMap<String, Long> i;
    public long j;
    public final CopyOnWriteArraySet<InterfaceC1858580yM9> k;
    public final CopyOnWriteArraySet<InterfaceC1858560yM7> l;

    public static final class Companion {
    }

    @Override // X.InterfaceC1858240yLb
    public final long LLLZ() {
        return this.j;
    }

    static {
        new Companion();
    }

    @Override // X.InterfaceC1858240yLb
    public final void loadMore() {
        if (!this.e && this.f && !this.c.isEmpty()) {
            this.e = true;
            if (!this.h) {
                logi("no more");
            }
            logi("LiveUserBoxManager_loadMore start");
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.live.LiveUserBoxManager$loadMore$task$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    long jMin;
                    LiveUserBoxManager liveUserBoxManager = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LiveUserBoxManager_loadMore onRun:");
                    sb.append(this.a.g);
                    liveUserBoxManager.logi(StringBuilderCache.release(sb));
                    List<Conversation> userBoxConversation = this.a.getIMConversationDaoDelegate().getUserBoxConversation(20, this.a.g);
                    LiveUserBoxManager liveUserBoxManager2 = this.a;
                    for (Conversation conversation : userBoxConversation) {
                        long j = liveUserBoxManager2.g;
                        if (j < 0) {
                            jMin = conversation.getUpdatedTime();
                        } else {
                            jMin = Math.min(j, conversation.getUpdatedTime());
                        }
                        liveUserBoxManager2.g = jMin;
                    }
                    return userBoxConversation;
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.live.LiveUserBoxManager$loadMore$callback$1
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    List<? extends Conversation> list = (List) obj;
                    LiveUserBoxManager liveUserBoxManager = this.a;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LiveUserBoxManager_loadMore onResult:");
                    sb.append(list.size());
                    sb.append(", ");
                    sb.append(this.a.g);
                    liveUserBoxManager.logi(StringBuilderCache.release(sb));
                    LiveUserBoxManager liveUserBoxManager2 = this.a;
                    liveUserBoxManager2.e = false;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onLoadMoreConversation:");
                    sb2.append(Integer.valueOf(list.size()));
                    liveUserBoxManager2.logi(StringBuilderCache.release(sb2));
                    liveUserBoxManager2.k3(list);
                    CopyOnWriteArraySet<InterfaceC1858560yM7> copyOnWriteArraySet = liveUserBoxManager2.l;
                    if (copyOnWriteArraySet != null && !copyOnWriteArraySet.isEmpty()) {
                        CopyOnWriteArraySet<InterfaceC1858560yM7> copyOnWriteArraySet2 = liveUserBoxManager2.l;
                        Intrinsics.checkNotNull(copyOnWriteArraySet2);
                        Iterator<InterfaceC1858560yM7> it = copyOnWriteArraySet2.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            it.next().V1(list, liveUserBoxManager2.h);
                        }
                    }
                    if (list.size() < 20) {
                        this.a.h = false;
                    }
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("LiveUserBoxManager_loadMore", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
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

    @Override // X.InterfaceC1858240yLb
    public final void refresh() {
        if (this.e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("refresh blocked by loading now:");
            sb.append(this.e);
            sb.append(", ");
            sb.append(false);
            loge(StringBuilderCache.release(sb));
            return;
        }
        this.e = true;
        this.g = -1L;
        logi("LiveUserBoxManager_refresh start");
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.live.LiveUserBoxManager$refresh$task$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                long jMin;
                this.a.logi("LiveUserBoxManager_refresh onRun");
                List<Conversation> userBoxConversation = this.a.getIMConversationDaoDelegate().getUserBoxConversation(20, -1L);
                LiveUserBoxManager liveUserBoxManager = this.a;
                for (Conversation conversation : userBoxConversation) {
                    long j = liveUserBoxManager.g;
                    if (j < 0) {
                        jMin = conversation.getUpdatedTime();
                    } else {
                        jMin = Math.min(j, conversation.getUpdatedTime());
                    }
                    liveUserBoxManager.g = jMin;
                }
                return userBoxConversation;
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.live.LiveUserBoxManager$refresh$callback$1
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                List<? extends Conversation> list = (List) obj;
                LiveUserBoxManager liveUserBoxManager = this.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("LiveUserBoxManager_refresh onResult:");
                sb2.append(list.size());
                liveUserBoxManager.logi(StringBuilderCache.release(sb2));
                LiveUserBoxManager liveUserBoxManager2 = this.a;
                liveUserBoxManager2.e = false;
                liveUserBoxManager2.f = true;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onRefreshConversation:");
                sb3.append(Integer.valueOf(list.size()));
                liveUserBoxManager2.logi(StringBuilderCache.release(sb3));
                liveUserBoxManager2.c.clear();
                liveUserBoxManager2.k3(list);
                CopyOnWriteArraySet<InterfaceC1858560yM7> copyOnWriteArraySet = liveUserBoxManager2.l;
                if (copyOnWriteArraySet != null && !copyOnWriteArraySet.isEmpty()) {
                    CopyOnWriteArraySet<InterfaceC1858560yM7> copyOnWriteArraySet2 = liveUserBoxManager2.l;
                    Intrinsics.checkNotNull(copyOnWriteArraySet2);
                    Iterator<InterfaceC1858560yM7> it = copyOnWriteArraySet2.iterator();
                    Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                    while (it.hasNext()) {
                        it.next().y1(list, liveUserBoxManager2.h);
                    }
                }
                if (list.size() < 20) {
                    this.a.h = false;
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("LiveUserBoxManager_refresh", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
    }

    @Override // X.InterfaceC1858240yLb
    public final void LJLLLL(C1858540yM5 c1858540yM5) {
        CopyOnWriteArraySet<InterfaceC1858560yM7> copyOnWriteArraySet;
        if (h3() && (copyOnWriteArraySet = this.l) != null) {
            copyOnWriteArraySet.remove(c1858540yM5);
        }
    }

    @Override // X.InterfaceC1858240yLb
    public final void LLFFF(C1858550yM6 c1858550yM6) {
        CopyOnWriteArraySet<InterfaceC1858580yM9> copyOnWriteArraySet;
        if (h3() && (copyOnWriteArraySet = this.k) != null) {
            copyOnWriteArraySet.remove(c1858550yM6);
        }
    }

    @Override // X.InterfaceC1858240yLb
    public final void LLLFF(C1858550yM6 c1858550yM6) {
        CopyOnWriteArraySet<InterfaceC1858580yM9> copyOnWriteArraySet;
        if (h3() && (copyOnWriteArraySet = this.k) != null) {
            copyOnWriteArraySet.add(c1858550yM6);
        }
    }

    @Override // X.InterfaceC1858240yLb
    public final void P0(C1858540yM5 c1858540yM5) {
        CopyOnWriteArraySet<InterfaceC1858560yM7> copyOnWriteArraySet;
        if (h3() && (copyOnWriteArraySet = this.l) != null) {
            copyOnWriteArraySet.add(c1858540yM5);
        }
    }

    @Override // com.bytedance.im.core.live.BoxManager
    public final Conversation i3(Map<String, ? extends Conversation> map) {
        Conversation conversationI3 = super.i3(map);
        if (conversationI3 == null) {
            return getIMConversationDaoDelegate().getLatestUserBoxConversation();
        }
        return conversationI3;
    }

    @Override // X.InterfaceC1858240yLb
    public final void J1(final IRequestListener<LiveUserBox> iRequestListener) {
        if (h3()) {
            logi("getConsultBox");
            ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.live.LiveUserBoxManager$getUserBox$task$1
                @Override // com.bytedance.im.core.internal.task.ITaskRunnable
                public final Object LJLJLLL() {
                    this.a.i = new ConcurrentHashMap<>();
                    IMConversationBuildParams iMConversationBuildParams = new IMConversationBuildParams();
                    iMConversationBuildParams.LIZ();
                    InterfaceC20391414jt iMConversationDaoDelegate = this.a.getIMConversationDaoDelegate();
                    final LiveUserBoxManager liveUserBoxManager = this.a;
                    iMConversationDaoDelegate.LJJIFFI(iMConversationBuildParams, false, new Consumer() { // from class: com.bytedance.im.core.live.LiveUserBoxManager$getUserBox$task$1.1
                        @Override // com.bytedance.im.core.db.model.Consumer
                        public final void accept(Object obj) {
                            LiveUserBoxManager liveUserBoxManager2 = liveUserBoxManager;
                            liveUserBoxManager2.g3((Conversation) obj, liveUserBoxManager2.i);
                        }
                    });
                    LiveUserBoxManager liveUserBoxManager2 = this.a;
                    liveUserBoxManager2.j = BoxManager.j3(liveUserBoxManager2.i);
                    LiveUserBoxManager liveUserBoxManager3 = this.a;
                    return liveUserBoxManager3.i3(liveUserBoxManager3.c);
                }
            };
            ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.live.LiveUserBoxManager$getUserBox$taskCallback$1
                @Override // com.bytedance.im.core.internal.task.ITaskCallback
                public final void LLIIJI(Object obj) {
                    Conversation conversation = (Conversation) obj;
                    if (conversation == null) {
                        IRequestListener<LiveUserBox> iRequestListener2 = iRequestListener;
                        if (iRequestListener2 != null) {
                            iRequestListener2.onSuccess(null);
                            return;
                        }
                        return;
                    }
                    LiveUserBoxManager liveUserBoxManager = this;
                    liveUserBoxManager.d = new LiveUserBox(liveUserBoxManager.j, conversation);
                    IRequestListener<LiveUserBox> iRequestListener3 = iRequestListener;
                    if (iRequestListener3 == null) {
                        return;
                    }
                    iRequestListener3.onSuccess(this.d);
                }
            };
            DbTaskParams dbTaskParams = new DbTaskParams("LiveUserBoxManager_getUserBox", DbType.CONV, DbAction.READ, DbExePriority.NORMAL, iTaskRunnable);
            dbTaskParams.LJFF = iTaskCallback;
            executeDB(dbTaskParams);
            return;
        }
        IMError iMError = IMError.LIZIZ().LIZ;
        iMError.LIZJ = "consult box exp close";
        iRequestListener.onFailure(iMError);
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
    public LiveUserBoxManager(IMSdkContext imSdkContext) {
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

    @Override // X.InterfaceC1858240yLb
    public final void LJJIIJZLJL(String conversationId, boolean z, IRequestListener<Conversation> iRequestListener) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (getConversation(conversationId) == null) {
            return;
        }
        getIMHandlerCenter().changeStickTop(conversationId, z, iRequestListener);
    }

    @Override // X.InterfaceC1858240yLb
    public final void LJJJJLL(String conversationId, boolean z, C1858210yLY c1858210yLY) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        if (getConversation(conversationId) == null) {
            return;
        }
        getIMHandlerCenter().changeMute(conversationId, z, c1858210yLY);
    }
}
