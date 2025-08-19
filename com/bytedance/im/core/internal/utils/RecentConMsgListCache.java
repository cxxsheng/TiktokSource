package com.bytedance.im.core.internal.utils;

import X.InterfaceC20420414oZ;
import X.InterfaceC20422314os;
import X.InterfaceC20440414rn;
import android.os.Looper;
import android.util.LruCache;
import com.GlobalProxyLancet;
import com.bytedance.im.core.mi.IMSdkContext;
import com.bytedance.im.core.mi.MultiInstanceBaseObject;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.DeleteConversationInfo;
import com.bytedance.im.core.model.IConversationListObserver;
import com.bytedance.im.core.model.IConversationObserver;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Member;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.im.core.model.UpdateConversationInfo;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RecentConMsgListCache extends MultiInstanceBaseObject implements IMessageObserver, InterfaceC20422314os, IConversationListObserver, InterfaceC20440414rn {
    public final LruCache<String, ConMsgListData> a;
    public final RecentConMsgListCache$handler$1 b;

    public static final class Companion {
    }

    @Override // X.InterfaceC20422314os
    public final void LLLZLZ(String str, List<Message> list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final int getSortSeq() {
        return 0;
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onAddMembers(List<Member> list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onCreateConversation(Conversation conversation) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onLoadMember2(String str, List<Member> list) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
        IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onPreloadMember(Map map) {
        IConversationObserver.CC.$default$onPreloadMember(this, map);
    }

    @Override // com.bytedance.im.core.model.IConversationListObserver
    public final void onQueryConversationPage(List<Conversation> list, boolean z, long j, String str, TraceLog traceLog) {
        Intrinsics.checkNotNullParameter(traceLog, "traceLog");
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onQueryMessage(List<Message> list, int i, String str) {
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRegisterStickObserver(List<Message> list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onRemoveMembers(List<Member> list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onTopMessageUpdate(Conversation conversation) {
        IConversationObserver.CC.$default$onTopMessageUpdate(this, conversation);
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
    public final void onUpdateMembers(List<Member> list) {
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final /* synthetic */ void onUpdateStrangerConversation(Conversation conversation, UpdateConversationInfo updateConversationInfo) {
        IConversationObserver.CC.$default$onUpdateStrangerConversation(this, conversation, updateConversationInfo);
    }

    static {
        new Companion();
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onDissolveConversation(Conversation conversation) {
        String conversationId;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            this.a.remove(conversationId);
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onLeaveConversation(Conversation conversation) {
        String conversationId;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            this.a.remove(conversationId);
        }
    }

    @Override // X.InterfaceC20440414rn
    public final void LJJLJ(String str) {
        ConMsgListData conMsgListData;
        InterfaceC20420414oZ interfaceC20420414oZ;
        if (str != null && str.length() != 0 && (conMsgListData = this.a.get(str)) != null && (interfaceC20420414oZ = conMsgListData.LIZ) != null) {
            interfaceC20420414oZ.deleteExtra(21);
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onDelMessage(Message message) {
        String conversationId;
        ConMsgListData conMsgListData;
        InterfaceC20420414oZ interfaceC20420414oZ;
        if (message != null && (conversationId = message.getConversationId()) != null && (conMsgListData = this.a.get(conversationId)) != null && (interfaceC20420414oZ = conMsgListData.LIZ) != null) {
            interfaceC20420414oZ.delete(message);
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onRecallMessage(Message message) {
        String conversationId;
        ConMsgListData conMsgListData;
        InterfaceC20420414oZ interfaceC20420414oZ;
        if (message != null && (conversationId = message.getConversationId()) != null && (conMsgListData = this.a.get(conversationId)) != null && (interfaceC20420414oZ = conMsgListData.LIZ) != null) {
            interfaceC20420414oZ.insertOrUpdate(message);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecentConMsgListCache(IMSdkContext imSdkContext) {
        super(imSdkContext);
        Intrinsics.checkNotNullParameter(imSdkContext, "imSdkContext");
        this.a = new LruCache<>(5);
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: com.bytedance.im.core.internal.utils.RecentConMsgListCache$handler$1
            @Override // android.os.Handler
            public final void handleMessage(android.os.Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(android.os.Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 10) {
                    RecentConMsgListCache recentConMsgListCache = this.r;
                    recentConMsgListCache.getClass();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("clear ");
                    sb.append("msg_clear");
                    recentConMsgListCache.logd(StringBuilderCache.release(sb));
                    recentConMsgListCache.a.evictAll();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "RecentConMsgListCache_<init>_handler");
        this.b = (RecentConMsgListCache$handler$1) transmitHandler;
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onClearMessage(String str, boolean z) {
        if (str != null) {
            this.a.remove(str);
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        if (modifyMsgPropertyMsg != null) {
            modifyMsgPropertyMsg.getConversationId();
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onUpdateConversation(Conversation conversation, int i) {
        if (conversation != null) {
            conversation.getUnreadCount();
        }
    }

    @Override // com.bytedance.im.core.model.IConversationObserver
    public final void onDeleteConversation(Conversation conversation, DeleteConversationInfo deleteConversationInfo) {
        String conversationId;
        if (conversation != null && (conversationId = conversation.getConversationId()) != null) {
            this.a.remove(conversationId);
        }
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onAddMessage(int i, Message message) {
        String conversationId;
        ConMsgListData conMsgListData;
        InterfaceC20420414oZ interfaceC20420414oZ;
        if (message != null && (conversationId = message.getConversationId()) != null && (conMsgListData = this.a.get(conversationId)) != null && (interfaceC20420414oZ = conMsgListData.LIZ) != null) {
            interfaceC20420414oZ.insertOrUpdate(message);
        }
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessageAsyncResp(Message message, boolean z) {
        String conversationId;
        ConMsgListData conMsgListData;
        InterfaceC20420414oZ interfaceC20420414oZ;
        if (message != null && (conversationId = message.getConversationId()) != null && (conMsgListData = this.a.get(conversationId)) != null && (interfaceC20420414oZ = conMsgListData.LIZ) != null) {
            interfaceC20420414oZ.insertOrUpdate(message);
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadNewer(List<Message> list, boolean z) {
        InterfaceC20420414oZ interfaceC20420414oZ;
        if (list != null) {
            for (Message message : list) {
                ConMsgListData conMsgListData = this.a.get(message.getConversationId());
                if (conMsgListData != null && (interfaceC20420414oZ = conMsgListData.LIZ) != null) {
                    interfaceC20420414oZ.insertOrUpdate(message);
                }
            }
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
        InterfaceC20420414oZ interfaceC20420414oZ;
        if (list != null) {
            for (Message message : list) {
                ConMsgListData conMsgListData = this.a.get(message.getConversationId());
                if (conMsgListData != null && (interfaceC20420414oZ = conMsgListData.LIZ) != null) {
                    interfaceC20420414oZ.insertOrUpdate(message);
                }
            }
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(List<Message> list, int i) {
        InterfaceC20420414oZ interfaceC20420414oZ;
        if (list != null && (!list.isEmpty())) {
            for (Message message : list) {
                ConMsgListData conMsgListData = this.a.get(message.getConversationId());
                if (conMsgListData != null && (interfaceC20420414oZ = conMsgListData.LIZ) != null) {
                    interfaceC20420414oZ.insertOrUpdate(message);
                }
            }
        }
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
        if (message != null) {
            message.getConversationId();
        }
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        String conversationId;
        ConMsgListData conMsgListData;
        InterfaceC20420414oZ interfaceC20420414oZ;
        if (message != null && (conversationId = message.getConversationId()) != null && (conMsgListData = this.a.get(conversationId)) != null && (interfaceC20420414oZ = conMsgListData.LIZ) != null) {
            interfaceC20420414oZ.insertOrUpdate(message);
        }
    }

    @Override // com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
        InterfaceC20420414oZ interfaceC20420414oZ;
        if (list != null && (!list.isEmpty())) {
            for (Message message : list) {
                ConMsgListData conMsgListData = this.a.get(message.getConversationId());
                if (conMsgListData != null && (interfaceC20420414oZ = conMsgListData.LIZ) != null) {
                    interfaceC20420414oZ.insertOrUpdate(message);
                }
            }
        }
    }
}
