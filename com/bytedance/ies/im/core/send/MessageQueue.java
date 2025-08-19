package com.bytedance.ies.im.core.send;

import X.C20433414qf;
import X.C20433614qh;
import X.C20437814rN;
import X.C20437914rO;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.ies.im.core.send.MessageQueue;
import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.im.core.internal.task.ITaskCallback;
import com.bytedance.im.core.internal.task.ITaskRunnable;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class MessageQueue extends TransmitHandler {
    public static final /* synthetic */ int s = 0;
    public final Lazy r;

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        try {
            StackCarrier.replay(message);
            LJII(message);
        } finally {
            StackCarrier.restore();
        }
    }

    public MessageQueue() {
        super(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(5));
    }

    public final void LJI(MessageTask messageTask) {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelTimeOut[");
        sb.append(messageTask.LIZIZ);
        sb.append("]: ");
        sb.append(messageTask);
        c20437914rO.LIZ("MsgSender_MQ", StringBuilderCache.release(sb));
        QmiHandler.removeMessages2(this, messageTask.LIZ);
    }

    public final void LJII(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMessage[");
        sb.append(msg.obj);
        sb.append(']');
        c20437914rO.LIZJ("MsgSender_MQ", StringBuilderCache.release(sb));
        Object obj = msg.obj;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        IMError iMError = IMError.LIZIZ().LIZ;
        iMError.LIZJ = "MQ timeout";
        LJIIIIZZ((String) obj, true, iMError);
    }

    public final void LJIIIIZZ(final String conversationId, final boolean z, final IMError iMError) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C20433614qh.LIZ("MessageQueue_dequeue", new ITaskRunnable() { // from class: X.0veJ
            @Override // com.bytedance.im.core.internal.task.ITaskRunnable
            public final Object LJLJLLL() {
                return C20433614qh.LJ().LLJJIJIIJIL(conversationId, "dequeue");
            }
        }, new ITaskCallback() { // from class: X.0veH
            @Override // com.bytedance.im.core.internal.task.ITaskCallback
            public final void LLIIJI(Object obj) {
                Boolean boolValueOf;
                Object objRemove;
                Conversation conversation = (Conversation) obj;
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO = C20437914rO.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("dequeue[");
                sb.append(conversationId);
                sb.append("], ");
                Integer numValueOf = null;
                if (conversation != null) {
                    boolValueOf = Boolean.valueOf(conversation.isTemp());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                sb.append(", ");
                sb.append(z);
                c20437914rO.LIZJ("MsgSender_MQ", StringBuilderCache.release(sb));
                if (conversation == null) {
                    MessageQueue messageQueue = this;
                    messageQueue.LJIIIZ((Map) messageQueue.r.getValue(), conversationId, iMError);
                    return;
                }
                MessageQueue messageQueue2 = this;
                Map map = (Map) messageQueue2.r.getValue();
                synchronized (messageQueue2) {
                    objRemove = map.remove(conversation.getConversationId());
                }
                C20437814rN.LIZLLL();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("notifySend[");
                sb2.append(conversation.getConversationId());
                sb2.append("]: ");
                Set<MessageTask> set = (Set) objRemove;
                if (set != null) {
                    numValueOf = Integer.valueOf(set.size());
                }
                sb2.append(numValueOf);
                c20437914rO.LIZJ("MsgSender_MQ", StringBuilderCache.release(sb2));
                if (set == null) {
                    return;
                }
                for (MessageTask messageTask : set) {
                    messageQueue2.LJI(messageTask);
                    messageTask.LJ(conversation, true);
                }
            }
        });
    }

    public final void LJIIIZ(Map<String, Set<MessageTask>> map, String str, IMError iMError) {
        Set<MessageTask> setRemove;
        Integer numValueOf;
        final IMError iMError2;
        String strLJFF;
        synchronized (this) {
            setRemove = map.remove(str);
        }
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyError[");
        sb.append(str);
        sb.append("]: ");
        Set<MessageTask> set = setRemove;
        if (set != null) {
            numValueOf = Integer.valueOf(set.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", ");
        sb.append(iMError);
        c20437914rO.LIZJ("MsgSender_MQ", StringBuilderCache.release(sb));
        if (set != null) {
            for (final MessageTask messageTask : set) {
                LJI(messageTask);
                if (iMError == null) {
                    iMError2 = IMError.LIZIZ().LIZ;
                    iMError2.LIZJ = "UnKnown error";
                } else {
                    iMError2 = iMError;
                }
                Intrinsics.checkNotNull(iMError2);
                C20433414qf c20433414qf = C20433414qf.LIZIZ;
                String str2 = messageTask.LIZIZ;
                Intrinsics.checkNotNull(str2);
                final Conversation conversationLJII = c20433414qf.LJII(str2);
                C20437814rN.LIZLLL();
                C20437914rO c20437914rO2 = C20437914rO.LIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onConversationError: ");
                if (conversationLJII != null) {
                    strLJFF = MessageTask.LJFF(conversationLJII);
                } else {
                    strLJFF = null;
                }
                sb2.append(strLJFF);
                sb2.append(", ");
                sb2.append(iMError2);
                c20437914rO2.LIZIZ("MsgSender_Task", StringBuilderCache.release(sb2));
                if (messageTask.LJIIL) {
                    if (messageTask.LJIILJJIL == -1) {
                        C20433614qh.LJIIL().runInMainThread(new Runnable() { // from class: X.0veG
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                InterfaceC1754480veF interfaceC1754480veF = messageTask.LJIIJ;
                                if (interfaceC1754480veF != null) {
                                    interfaceC1754480veF.LIZLLL(conversationLJII, null);
                                }
                            }
                        });
                    }
                    messageTask.LJIILJJIL = 3;
                } else {
                    List<com.bytedance.im.core.model.Message> list = messageTask.LJIILL;
                    final LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (messageTask.LJIILJJIL == 0 && list != null && !list.isEmpty()) {
                        for (final com.bytedance.im.core.model.Message message : list) {
                            message.setMsgStatus(3);
                            message.addLocalExt("s:err_code", "-100001");
                            message.addLocalExt("s:log_id", iMError2.toString());
                            linkedHashMap.put(message, iMError2);
                            C20433614qh.LJIIL().runInMainThread(new Runnable() { // from class: X.0veD
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    InterfaceC1709990uUU interfaceC1709990uUULIZLLL = messageTask.LIZLLL();
                                    if (interfaceC1709990uUULIZLLL != null) {
                                        interfaceC1709990uUULIZLLL.LIZIZ(conversationLJII, message, iMError2);
                                    }
                                }
                            });
                            MessageOperatorImpl messageOperatorImpl = MessageOperatorImpl.LIZIZ;
                            Map<String, String> map2 = messageTask.LJIILIIL;
                            messageOperatorImpl.getClass();
                            MessageOperatorImpl.LJIIJJI(message, map2, null, -100001, iMError2);
                        }
                    }
                    messageTask.LJIILJJIL = 3;
                    C20433614qh.LJIIL().runInMainThread(new Runnable() { // from class: X.0veA
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC1709990uUU interfaceC1709990uUULIZLLL = messageTask.LIZLLL();
                            if (interfaceC1709990uUULIZLLL != null) {
                                interfaceC1709990uUULIZLLL.LJ(conversationLJII, null, linkedHashMap);
                            }
                        }
                    });
                }
            }
        }
    }
}
