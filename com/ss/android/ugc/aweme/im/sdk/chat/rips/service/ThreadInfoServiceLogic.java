package com.ss.android.ugc.aweme.im.sdk.chat.rips.service;

import X.AbstractViewOnClickListenerC1702500uIP;
import X.C0MXR;
import X.C1702170uHs;
import X.C1702830uIw;
import X.C1710570uVQ;
import X.C1723450uqC;
import X.C20433614qh;
import X.InterfaceC1710050uUa;
import X.InterfaceC1710060uUb;
import X.InterfaceC1710080uUd;
import X.InterfaceC1728110uxi;
import android.text.TextUtils;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes29.dex */
public final class ThreadInfoServiceLogic extends RipsServiceLogic implements InterfaceC1710080uUd {
    public static final /* synthetic */ KProperty<Object>[] j;
    public final SessionInfo c;
    public final ReadOnlyProperty d;
    public final ReadOnlyProperty e;
    public final HashMap<String, Set<InterfaceC1710050uUa>> f;
    public final HashMap<String, Integer> g;
    public final HashSet<InterfaceC1710060uUb> h;
    public boolean i;

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ int getSortSeq() {
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onAddMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onDissolveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLeaveConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onLoadMember2(String str, List list) {
        IConversationObserver.CC.$default$onLoadMember2(this, str, list);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.bytedance.im.core.model.IConversationListObserver
    public final /* synthetic */ void onQueryConversationPage(List list, boolean z, long j2, String str, TraceLog traceLog) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onRemoveMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationListObserver
    public final /* synthetic */ void onUpdateConversation2(UpdateConversationInfo updateConversationInfo) {
        IConversationListObserver.CC.$default$onUpdateConversation2(this, updateConversationInfo);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversationInternal(Conversation conversation, int i) {
        IConversationObserver.CC.$default$onUpdateConversationInternal(this, conversation, i);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    public final ListLogicApi LJIIZILJ() {
        return (ListLogicApi) this.d.getValue(this, j[0]);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        C1723450uqC.LIZ().getClass();
        C20433614qh.LJIL().addObserver(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onPause() {
        super.onPause();
        this.i = false;
        Iterator<InterfaceC1710060uUb> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onResume() {
        super.onResume();
        this.i = true;
        Iterator<InterfaceC1710060uUb> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ThreadInfoServiceLogic.class, "chatListApi", "getChatListApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListLogicApi;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(ThreadInfoServiceLogic.class, "listUIApi", "getListUIApi()Lcom/ss/android/ugc/aweme/im/business/chat/feature/chatlist/rips/ListApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        j = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        Iterator<Map.Entry<String, Set<InterfaceC1710050uUa>>> it = this.f.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().clear();
        }
        this.f.clear();
        this.g.clear();
        this.h.clear();
        C1723450uqC.LIZ().getClass();
        C20433614qh.LJIL().removeObserver(this);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onCreateConversation(Conversation conversation) {
        LJIJ(conversation);
    }

    public final void LJIJ(Conversation conversation) {
        if (conversation != null && conversation.isThreadChat()) {
            Set<InterfaceC1710050uUa> set = this.f.get(conversation.getConversationId());
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    ((InterfaceC1710050uUa) it.next()).LIZ(conversation);
                }
            }
            LJIJI(conversation.getConversationId());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadInfoServiceLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = (SessionInfo) getInjectionAware().get(SessionInfo.class, null);
        this.d = getInjectionAware().LJIIIZ(this, ListLogicApi.class, null);
        this.e = getInjectionAware().LJIIIZ(this, ListApi.class, null);
        this.f = new HashMap<>();
        this.g = new HashMap<>();
        this.h = new HashSet<>();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILLIIL(com.bytedance.im.core.model.Message r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 != 0) goto L4
            return r3
        L4:
            X.14qf r2 = X.C1723450uqC.LIZ()
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r1 = r4.c
            r0 = 0
            if (r1 == 0) goto L11
            java.lang.String r0 = r1.getConversationId()
        L11:
            com.bytedance.im.core.model.Conversation r1 = r2.LJII(r0)
            com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo r0 = r4.c
            boolean r0 = X.C1702850uIy.LIZ(r1, r5, r0)
            if (r0 != 0) goto L1e
            return r3
        L1e:
            java.lang.String r2 = r5.getThreadId()
            com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.rips.ListLogicApi r0 = r4.LJIIZILJ()
            X.0uc9 r1 = r0.getMessageModel()
            if (r1 == 0) goto L5f
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            com.bytedance.ies.im.core.client.MessageModelImpl r1 = (com.bytedance.ies.im.core.client.MessageModelImpl) r1
            java.lang.String r0 = "threadId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            X.0ucH r0 = r1.LJIIIIZZ
            if (r0 == 0) goto L5f
            java.util.concurrent.ConcurrentHashMap<java.lang.String, X.14q3> r0 = r0.LIZJ
            java.lang.Object r0 = r0.get(r2)
            X.14q3 r0 = (X.C20429614q3) r0
            if (r0 == 0) goto L5f
            java.util.ArrayList r1 = new java.util.ArrayList
            com.bytedance.im.core.internal.utils.CopyOnWriteMessageSortedList r0 = r0.h
            r1.<init>(r0)
        L4b:
            X.14qf r0 = X.C1723450uqC.LIZ()
            com.bytedance.im.core.model.Conversation r0 = r0.LJII(r2)
            if (r0 == 0) goto L5e
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L5e
            r3 = 1
        L5e:
            return r3
        L5f:
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.rips.service.ThreadInfoServiceLogic.LJIILLIIL(com.bytedance.im.core.model.Message):boolean");
    }

    public final void LJIJI(String str) {
        C1710570uVQ c1710570uVQ;
        BasicViewHolder basicViewHolder;
        C1702170uHs c1702170uHsLJII;
        C1710570uVQ c1710570uVQ2;
        BasicViewHolder basicViewHolder2;
        boolean z;
        C1702170uHs c1702170uHsLJII2;
        if (str == null) {
            return;
        }
        Iterator<T> it = LJIIZILJ().getAdapterList().iterator();
        boolean z2 = false;
        int i = 0;
        while (it.hasNext()) {
            String threadId = ((Message) it.next()).getThreadId();
            if (!TextUtils.isEmpty(threadId) && TextUtils.equals(threadId, str)) {
                ReadOnlyProperty readOnlyProperty = this.e;
                KProperty<?>[] kPropertyArr = j;
                RecyclerView.ViewHolder viewHolderFindViewHolderByPosition = ((ListApi) readOnlyProperty.getValue(this, kPropertyArr[1])).findViewHolderByPosition(i);
                if ((viewHolderFindViewHolderByPosition instanceof C1702830uIw) && (c1710570uVQ2 = (C1710570uVQ) viewHolderFindViewHolderByPosition) != null) {
                    AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> abstractViewOnClickListenerC1702500uIP = c1710570uVQ2.c;
                    if (abstractViewOnClickListenerC1702500uIP != null) {
                        if ((abstractViewOnClickListenerC1702500uIP instanceof BasicViewHolder) && (basicViewHolder2 = (BasicViewHolder) abstractViewOnClickListenerC1702500uIP) != null) {
                            T t2 = basicViewHolder2.v2;
                            if (t2 != 0 && (c1702170uHsLJII2 = t2.LJII()) != null) {
                                z = c1702170uHsLJII2.LIZLLL;
                            } else {
                                z = false;
                            }
                            basicViewHolder2.E3(z, basicViewHolder2.x1, basicViewHolder2.y1);
                        }
                    } else {
                        c1710570uVQ2.k2(c1710570uVQ2.getLayoutPosition());
                    }
                }
                if (i > 0) {
                    RecyclerView.ViewHolder viewHolderFindViewHolderByPosition2 = ((ListApi) this.e.getValue(this, kPropertyArr[1])).findViewHolderByPosition(i - 1);
                    if ((viewHolderFindViewHolderByPosition2 instanceof C1702830uIw) && (c1710570uVQ = (C1710570uVQ) viewHolderFindViewHolderByPosition2) != null) {
                        AbstractViewOnClickListenerC1702500uIP<C0MXR<?>> abstractViewOnClickListenerC1702500uIP2 = c1710570uVQ.c;
                        if (abstractViewOnClickListenerC1702500uIP2 != null) {
                            if ((abstractViewOnClickListenerC1702500uIP2 instanceof BasicViewHolder) && (basicViewHolder = (BasicViewHolder) abstractViewOnClickListenerC1702500uIP2) != null) {
                                T t3 = basicViewHolder.v2;
                                if (t3 != 0 && (c1702170uHsLJII = t3.LJII()) != null) {
                                    z2 = c1702170uHsLJII.LIZLLL;
                                }
                                basicViewHolder.E3(z2, basicViewHolder.x1, basicViewHolder.y1);
                                return;
                            }
                            return;
                        }
                        c1710570uVQ.k2(c1710570uVQ.getLayoutPosition());
                        return;
                    }
                    return;
                }
                return;
            }
            i++;
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) {
        LJIJ(conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
    }
}
