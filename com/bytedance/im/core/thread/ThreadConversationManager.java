package com.bytedance.im.core.thread;

import X.InterfaceC20405414m9;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.db.thread.DbAction;
import com.bytedance.im.core.db.thread.DbExePriority;
import com.bytedance.im.core.db.thread.DbType;
import com.bytedance.im.core.exp.ImSdkThreadBubbleMsgLoadOrderAB;
import com.bytedance.im.core.internal.task.DbTaskParams;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.internal.utils.ConversationExtUtilKt;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ThreadConversationManager extends MultiInstanceBaseObject implements InterfaceC20405414m9 {
    public final ConcurrentHashMap<String, Conversation> a;
    public final Lazy b;
    public final Lazy c;

    public static final class Companion {
    }

    static {
        new Companion();
    }

    @Override // X.InterfaceC20405414m9
    public final void reset() {
        this.a.clear();
    }

    public final CopyOnWriteArraySet<IConversationListObserver> g3() {
        return (CopyOnWriteArraySet) this.c.getValue();
    }

    @Override // X.InterfaceC20405414m9
    public final void addObserver(IConversationListObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        g3().add(observer);
    }

    @Override // X.InterfaceC20405414m9
    public final Conversation getConversation(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        return this.a.get(conversationId);
    }

    @Override // X.InterfaceC20405414m9
    public final void removeObserver(IConversationListObserver observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        g3().remove(observer);
    }

    @Override // X.InterfaceC20405414m9
    public final boolean Jh(Conversation conversation) {
        if (conversation != null && conversation.isThreadChat()) {
            this.a.put(conversation.getConversationId(), conversation);
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20405414m9
    public final void LLFZ(List<? extends Conversation> list) {
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                Jh((Conversation) it.next());
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ThreadConversationManager(IMSdkContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ConcurrentHashMap<>();
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(69));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(70));
    }

    @Override // X.InterfaceC20405414m9
    public final Conversation getConversation(long j) {
        Object next;
        Collection<Conversation> collectionValues = this.a.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Conversation) next).getConversationShortId() == j) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (Conversation) next;
    }

    @Override // X.InterfaceC20405414m9
    public final void LJJJLL(Conversation conversation) {
        if (conversation != null) {
            DeleteConversationInfo deleteConversationInfo = new DeleteConversationInfo(0);
            this.a.remove(conversation.getConversationId());
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) this.b.getValue()).get(conversationId);
            if (copyOnWriteArraySet != null) {
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    ((IConversationObserver) it.next()).onDeleteConversation(conversation, deleteConversationInfo);
                }
            }
            Iterator<IConversationListObserver> it2 = g3().iterator();
            while (it2.hasNext()) {
                it2.next().onDeleteConversation(conversation, deleteConversationInfo);
            }
        }
    }

    @Override // X.InterfaceC20405414m9
    public final void Z(Conversation conversation) {
        if (conversation != null && conversation.isThreadChat()) {
            this.a.put(conversation.getConversationId(), conversation);
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) this.b.getValue()).get(conversationId);
            if (copyOnWriteArraySet != null) {
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    ((IConversationObserver) it.next()).onCreateConversation(conversation);
                }
            }
            Iterator<IConversationListObserver> it2 = g3().iterator();
            while (it2.hasNext()) {
                it2.next().onCreateConversation(conversation);
            }
        }
    }

    @Override // X.InterfaceC20405414m9
    public final void i(Conversation conversation) {
        if (conversation != null && conversation.isThreadChat()) {
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) this.b.getValue()).get(conversationId);
            if (copyOnWriteArraySet != null) {
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    ((IConversationObserver) it.next()).onDissolveConversation(conversation);
                }
            }
            Iterator<IConversationListObserver> it2 = g3().iterator();
            while (it2.hasNext()) {
                it2.next().onDissolveConversation(conversation);
            }
        }
    }

    @Override // X.InterfaceC20405414m9
    public final void LJJLIIIJILLIZJL(String threadId, IConversationObserver observer) {
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(observer, "observer");
        CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) this.b.getValue()).get(threadId);
        if (copyOnWriteArraySet != null) {
            copyOnWriteArraySet.remove(observer);
        }
    }

    @Override // X.InterfaceC20405414m9
    public final void LJJLIL(String threadId, IConversationObserver observer) {
        Intrinsics.checkNotNullParameter(threadId, "threadId");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (((ConcurrentHashMap) this.b.getValue()).contains(threadId)) {
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) this.b.getValue()).get(threadId);
            if (copyOnWriteArraySet != null) {
                copyOnWriteArraySet.add(observer);
                return;
            }
            return;
        }
        CopyOnWriteArraySet copyOnWriteArraySet2 = new CopyOnWriteArraySet();
        copyOnWriteArraySet2.add(observer);
        ((ConcurrentHashMap) this.b.getValue()).put(threadId, copyOnWriteArraySet2);
    }

    @Override // X.InterfaceC20405414m9
    public final void onUpdateConversation(Conversation conversation, UpdateConversationInfo updateInfo) {
        Intrinsics.checkNotNullParameter(updateInfo, "updateInfo");
        if (conversation != null && conversation.isThreadChat()) {
            this.a.put(conversation.getConversationId(), conversation);
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            CopyOnWriteArraySet copyOnWriteArraySet = (CopyOnWriteArraySet) ((ConcurrentHashMap) this.b.getValue()).get(conversationId);
            if (copyOnWriteArraySet != null) {
                Iterator it = copyOnWriteArraySet.iterator();
                while (it.hasNext()) {
                    IConversationObserver iConversationObserver = (IConversationObserver) it.next();
                    if (!iConversationObserver.onUpdateConversation(conversation, updateInfo)) {
                        iConversationObserver.onUpdateConversation(conversation, updateInfo.LJ);
                    }
                }
            }
            Iterator<IConversationListObserver> it2 = g3().iterator();
            while (it2.hasNext()) {
                IConversationListObserver next = it2.next();
                if (!next.onUpdateConversation(conversation, updateInfo)) {
                    next.onUpdateConversation(conversation, updateInfo.LJ);
                }
            }
        }
    }

    @Override // X.InterfaceC20405414m9
    public final Conversation LJIILJJIL(long j, long j2, String rootMessageClientId) {
        Intrinsics.checkNotNullParameter(rootMessageClientId, "rootMessageClientId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(j);
        sb.append(':');
        sb.append(rootMessageClientId);
        sb.append(':');
        sb.append(j2);
        String strRelease = StringBuilderCache.release(sb);
        Conversation conversation = this.a.get(strRelease);
        if (conversation != null) {
            return conversation;
        }
        final Conversation conversation2 = new Conversation(getModuleDepend());
        conversation2.setInboxType(1);
        conversation2.setConversationId(strRelease);
        conversation2.setConversationType(IMEnum.ConversationType.THREAD_CHAT);
        conversation2.setUpdatedTime(System.currentTimeMillis());
        conversation2.setRootConversationShortId(j2);
        conversation2.setRootMessageClientId(rootMessageClientId);
        conversation2.setRootMessageId(j);
        this.a.put(strRelease, conversation2);
        ConversationExtUtilKt.LJJIFFI(conversation2, this.imSdkContext, ImSdkThreadBubbleMsgLoadOrderAB.LIZ(this.imSdkContext));
        getIMHandlerCenter().runInMainThread(new Runnable() { // from class: com.bytedance.im.core.thread.ThreadConversationManager$getOrCreateTempThread$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.Z(conversation2);
            }
        });
        ITaskRunnable iTaskRunnable = new ITaskRunnable() { // from class: com.bytedance.im.core.thread.ThreadConversationManager$getOrCreateTempThread$task$1
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return Boolean.valueOf(this.a.getIMConversationDaoDelegate().insertConversation(conversation2));
            }
        };
        ITaskCallback<T> iTaskCallback = new ITaskCallback() { // from class: com.bytedance.im.core.thread.ThreadConversationManager$getOrCreateTempThread$callback$1
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                IMSdkContext iMSdkContext;
                if (!((Boolean) obj).booleanValue() && (iMSdkContext = this.a.imSdkContext) != null) {
                    iMSdkContext.getIMLogInternal().e("insert conversation failed");
                }
            }
        };
        DbTaskParams dbTaskParams = new DbTaskParams("insert_thread_temp_conversation", DbType.CONV, DbAction.WRITE, DbExePriority.NORMAL, iTaskRunnable);
        dbTaskParams.LJFF = iTaskCallback;
        executeDB(dbTaskParams);
        return conversation2;
    }
}
