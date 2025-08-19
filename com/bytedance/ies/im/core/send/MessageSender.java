package com.bytedance.ies.im.core.send;

import X.C1724660us9;
import X.C20433614qh;
import android.os.Message;
import android.os.SystemClock;
import android.util.LruCache;
import com.bytedance.ies.im.core.core.GlobalMsgObserver;
import com.bytedance.ies.im.core.sdk.SDKManager;
import com.bytedance.ies.im.core.send.ConversationQueue;
import com.bytedance.ies.im.core.send.MessageQueue;
import com.bytedance.ies.im.core.send.MessageSender;
import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MessageSender {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(8));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(6));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(7));

    public static void LIZIZ(final MessageTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Executor executorH0 = C20433614qh.LJII().h0();
        SDKManager.o.getIIMUtilService().getTaskManager().LIZ("MessageSender_sendMessage", new ITaskRunnable() { // from class: X.0veI
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                List<C1733220v5x> mutableList;
                boolean zIsThreadChat;
                Lazy lazy = MessageSender.LIZ;
                MessageTask messageTask = task;
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO = C20437914rO.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendMessage: ");
                sb.append(messageTask);
                c20437914rO.LIZJ("MsgSender", StringBuilderCache.release(sb));
                boolean z = true;
                if (C1748690vUu.LIZ(messageTask.LIZIZ) && C1748690vUu.LIZIZ(messageTask.LIZJ)) {
                    GlobalMsgObserver globalMsgObserver = GlobalMsgObserver.a;
                    String str = messageTask.LIZIZ;
                    List<? extends C1733220v5x> list = messageTask.LIZJ;
                    Integer numValueOf = null;
                    if (list != null) {
                        mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                    } else {
                        mutableList = null;
                    }
                    globalMsgObserver.onPreSendMessage(str, mutableList, messageTask.LJIIL, messageTask.LJIIIIZZ);
                    if (messageTask.LJIIIIZZ == null) {
                        messageTask.LJIIIIZZ = new C1724660us9();
                    }
                    messageTask.LJIILLIIL = SystemClock.uptimeMillis();
                    C20433414qf c20433414qf = C20433414qf.LIZIZ;
                    String str2 = messageTask.LIZIZ;
                    Intrinsics.checkNotNull(str2);
                    Conversation conversationLJII = c20433414qf.LJII(str2);
                    if (conversationLJII != null) {
                        zIsThreadChat = conversationLJII.isThreadChat();
                    } else {
                        zIsThreadChat = false;
                    }
                    if (conversationLJII == null) {
                        MessageQueue messageQueue = (MessageQueue) MessageSender.LIZ.getValue();
                        messageQueue.getClass();
                        C20437814rN.LIZLLL();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("enqueue[");
                        sb2.append(messageTask.LIZIZ);
                        sb2.append("]: ");
                        sb2.append(messageTask);
                        sb2.append(", ");
                        sb2.append((Object) null);
                        c20437914rO.LIZJ("MsgSender_MQ", StringBuilderCache.release(sb2));
                        Map map = (Map) messageQueue.r.getValue();
                        String str3 = messageTask.LIZIZ;
                        Intrinsics.checkNotNull(str3);
                        synchronized (messageQueue) {
                            Set set = (Set) map.get(str3);
                            C20437814rN.LIZLLL();
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("putPayload[");
                            sb3.append(str3);
                            sb3.append("]: ");
                            if (set != null) {
                                numValueOf = Integer.valueOf(set.size());
                            }
                            sb3.append(numValueOf);
                            c20437914rO.LIZ("MsgSender_MQ", StringBuilderCache.release(sb3));
                            if (set == null) {
                                LinkedHashSet linkedHashSet = new LinkedHashSet();
                                linkedHashSet.add(messageTask);
                                map.put(str3, linkedHashSet);
                            } else {
                                set.add(messageTask);
                            }
                        }
                        C20437814rN.LIZLLL();
                        C20437914rO c20437914rO2 = C20437914rO.LIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("bookTimeOut[");
                        sb4.append(messageTask.LIZIZ);
                        sb4.append("]: ");
                        sb4.append(messageTask);
                        c20437914rO2.LIZ("MsgSender_MQ", StringBuilderCache.release(sb4));
                        Message message = new Message();
                        message.what = messageTask.LIZ;
                        message.obj = messageTask.LIZIZ;
                        messageQueue.sendMessageDelayed(message, 15000L);
                        String str4 = messageTask.LIZIZ;
                        Intrinsics.checkNotNull(str4);
                        if (C1754620veT.LJ(str4) > 0) {
                            z = false;
                        }
                        ConversationQueue conversationQueue = (ConversationQueue) MessageSender.LIZIZ.getValue();
                        String str5 = messageTask.LIZIZ;
                        Intrinsics.checkNotNull(str5);
                        conversationQueue.LIZLLL(str5, z);
                    } else if (!zIsThreadChat && conversationLJII.isTemp()) {
                        messageTask.LJ(conversationLJII, false);
                        String str6 = messageTask.LIZIZ;
                        Intrinsics.checkNotNull(str6);
                        if (C1754620veT.LJ(str6) > 0) {
                            z = false;
                        }
                        ConversationQueue conversationQueue2 = (ConversationQueue) MessageSender.LIZIZ.getValue();
                        String str7 = messageTask.LIZIZ;
                        Intrinsics.checkNotNull(str7);
                        conversationQueue2.LIZLLL(str7, z);
                    } else {
                        messageTask.LJ(conversationLJII, false);
                    }
                }
                return Unit.INSTANCE;
            }
        }, null, executorH0);
    }

    public static void LIZ(com.bytedance.im.core.model.Message msg, C1724660us9 params) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(params, "params");
        ((LruCache) LIZJ.getValue()).put(msg.getUuid(), params);
    }
}
