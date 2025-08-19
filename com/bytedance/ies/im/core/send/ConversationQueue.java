package com.bytedance.ies.im.core.send;

import X.C20433414qf;
import X.C20433614qh;
import X.C20437814rN;
import X.C20437914rO;
import X.InterfaceC1710080uUd;
import android.os.Handler;
import android.os.Message;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.send.ConversationQueue;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ConversationQueue implements InterfaceC1710080uUd {
    public final MessageQueue a;
    public final Lazy b;
    public volatile int c;
    public final Lazy d;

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
    public final /* synthetic */ void onQueryConversationPage(List list, boolean z, long j, String str, TraceLog traceLog) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onRemoveMembers(List list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateConversation(Conversation conversation, int i) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ boolean onUpdateConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        return IConversationObserver.CC.$default$onUpdateConversation(this, conversation, updateConversationInfo);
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

    public final Map<String, Integer> LJ() {
        return (Map) this.d.getValue();
    }

    public ConversationQueue(MessageQueue msgQueue) {
        Intrinsics.checkNotNullParameter(msgQueue, "msgQueue");
        this.a = msgQueue;
        C20433414qf.LIZIZ.LIZ(this);
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 5));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(43));
    }

    public final void LIZJ(String str) {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dequeue before[");
        sb.append(str);
        sb.append("]: ");
        sb.append(LJ().size());
        c20437914rO.LIZJ("MsgSender_CQ", StringBuilderCache.release(sb));
        synchronized (LJ()) {
            if (LJ().containsKey(str)) {
                Integer numRemove = LJ().remove(str);
                Intrinsics.checkNotNull(numRemove);
                LIZIZ(numRemove.intValue(), str);
            }
        }
        C20437814rN.LIZLLL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("dequeue after[");
        sb2.append(str);
        sb2.append("]: ");
        sb2.append(LJ().size());
        c20437914rO.LIZJ("MsgSender_CQ", StringBuilderCache.release(sb2));
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onCreateConversation(Conversation conversation) {
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateConversation[");
        sb.append(conversation.getConversationId());
        sb.append("]: ");
        sb.append(conversation.isTemp());
        c20437914rO.LIZJ("MsgSender_CQ", StringBuilderCache.release(sb));
        if (!conversation.isTemp()) {
            String conversationId = conversation.getConversationId();
            Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
            LIZJ(conversationId);
        }
        MessageQueue messageQueue = this.a;
        String conversationId2 = conversation.getConversationId();
        Intrinsics.checkNotNullExpressionValue(conversationId2, "getConversationId(...)");
        messageQueue.LJIIIIZZ(conversationId2, false, null);
    }

    public final void LIZ(int i, String str) {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("bookTimeOut[");
        sb.append(str);
        sb.append("]: ");
        sb.append(i);
        c20437914rO.LIZ("MsgSender_CQ", StringBuilderCache.release(sb));
        Message message = new Message();
        message.what = i;
        message.obj = str;
        Handler handler = (Handler) this.b.getValue();
        Lazy lazy = MessageSender.LIZ;
        handler.sendMessageDelayed(message, 15000L);
    }

    public final void LIZIZ(int i, String str) {
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancelTimeOut[");
        sb.append(str);
        sb.append("]: ");
        sb.append(i);
        c20437914rO.LIZ("MsgSender_CQ", StringBuilderCache.release(sb));
        QmiHandler.removeMessages2((Handler) this.b.getValue(), i);
    }

    public final void LIZLLL(final String conversationId, final boolean z) {
        boolean z2;
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enqueue before[");
        sb.append(conversationId);
        sb.append("]: ");
        sb.append(LJ().size());
        c20437914rO.LIZJ("MsgSender_CQ", StringBuilderCache.release(sb));
        synchronized (LJ()) {
            if (!LJ().containsKey(conversationId)) {
                z2 = true;
                this.c++;
                int i = this.c;
                LJ().put(conversationId, Integer.valueOf(i));
                LIZ(i, conversationId);
            } else {
                z2 = false;
            }
        }
        C20437814rN.LIZLLL();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enqueue after[");
        sb2.append(conversationId);
        sb2.append("]: ");
        sb2.append(LJ().size());
        sb2.append(", ");
        sb2.append(z2);
        c20437914rO.LIZJ("MsgSender_CQ", StringBuilderCache.release(sb2));
        if (z2) {
            C20433614qh.LJ().getConversation(conversationId, new IRequestListener<Conversation>() { // from class: X.0veP
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Conversation conversation) {
                    long j;
                    Conversation conversation2 = conversation;
                    if (conversation2 != null && !conversation2.isTemp()) {
                        C20437814rN.LIZLLL();
                        C20437914rO c20437914rO2 = C20437914rO.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("db has conversation onSuccess[");
                        sb3.append(conversationId);
                        sb3.append(']');
                        c20437914rO2.LIZJ("MsgSender_CQ", StringBuilderCache.release(sb3));
                        this.LIZJ(conversationId);
                        this.a.LJIIIIZZ(conversationId, false, null);
                        return;
                    }
                    if (z) {
                        final ConversationQueue conversationQueue = this;
                        final String str = conversationId;
                        conversationQueue.getClass();
                        try {
                            j = Long.parseLong(str);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.ie.i.co.sen4.con83", "pulgrcov7andsen", "java/lang/Throwable", ProfileManager.VERSION);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("pullGroupCovAndSend exception: ");
                            sb4.append(th.getMessage());
                            C20437714rM.LJII("MsgSender_CQ", StringBuilderCache.release(sb4), null);
                            j = 0;
                        }
                        C20433614qh.LJIIL().getConversationInfoByConvIdAndShortId(1, str, j, IMEnum.ConversationType.GROUP_CHAT, new IRequestListener<Conversation>() { // from class: X.0veQ
                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onFailure(IMError iMError) {
                                C20437814rN.LIZLLL();
                                C20437914rO c20437914rO3 = C20437914rO.LIZ;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("pull conversation[");
                                sb5.append(str);
                                sb5.append("]: ");
                                sb5.append(iMError);
                                c20437914rO3.LIZIZ("MsgSender_CQ", StringBuilderCache.release(sb5));
                                conversationQueue.LIZJ(str);
                                conversationQueue.a.LJIIIIZZ(str, true, iMError);
                            }

                            @Override // com.bytedance.im.core.client.callback.IRequestListener
                            public final void onSuccess(Conversation conversation3) {
                                C20437814rN.LIZLLL();
                                C20437914rO c20437914rO3 = C20437914rO.LIZ;
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("pull conversation onSuccess[");
                                sb5.append(str);
                                sb5.append(']');
                                c20437914rO3.LIZJ("MsgSender_CQ", StringBuilderCache.release(sb5));
                                conversationQueue.LIZJ(str);
                                conversationQueue.a.LJIIIIZZ(str, false, null);
                            }
                        });
                        return;
                    }
                    final ConversationQueue conversationQueue2 = this;
                    final String str2 = conversationId;
                    conversationQueue2.getClass();
                    C20437814rN.LIZLLL();
                    C20437914rO c20437914rO3 = C20437914rO.LIZ;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("create[");
                    sb5.append(str2);
                    sb5.append(']');
                    c20437914rO3.LIZ("MsgSender_CQ", StringBuilderCache.release(sb5));
                    C20433414qf.LIZIZ.LIZJ(String.valueOf(C20433614qh.LJFF().getUidFromConversationId(str2)), new IRequestListener<Conversation>() { // from class: X.0veO
                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onFailure(IMError iMError) {
                            C20437814rN.LIZLLL();
                            C20437914rO c20437914rO4 = C20437914rO.LIZ;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("create onFailure[");
                            sb6.append(str2);
                            sb6.append("]: ");
                            sb6.append(iMError);
                            c20437914rO4.LIZIZ("MsgSender_CQ", StringBuilderCache.release(sb6));
                            conversationQueue2.LIZJ(str2);
                            conversationQueue2.a.LJIIIIZZ(str2, true, iMError);
                        }

                        @Override // com.bytedance.im.core.client.callback.IRequestListener
                        public final void onSuccess(Conversation conversation3) {
                            C20437814rN.LIZLLL();
                            C20437914rO c20437914rO4 = C20437914rO.LIZ;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("create onSuccess[");
                            sb6.append(str2);
                            sb6.append(']');
                            c20437914rO4.LIZJ("MsgSender_CQ", StringBuilderCache.release(sb6));
                            C20433614qh.LJ().LLLJIL(str2);
                        }
                    });
                }
            });
        }
    }
}
