package com.ss.android.ugc.aweme.im.innerstream.impl.feed;

import X.C1724660us9;
import X.C529980Kjh;
import X.InterfaceC530100Kjt;
import X.InterfaceC534120KqN;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes5.dex */
public final class DiggObserver implements InterfaceC534120KqN {
    public WeakReference<InterfaceC530100Kjt> a;
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(260));

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void addObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LIZ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
        C529980Kjh.LIZIZ(this, str, str2, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onAddMessage(int i, Message message) {
        C529980Kjh.LIZJ(this, i, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onClearMessage(String str, boolean z) {
        C529980Kjh.LIZLLL(this, str, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onDelMessage(Message message) {
        C529980Kjh.LJ(this, message);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetFirstStrangerMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        IMessageObserver.CC.$default$onGetFirstStrangerMessage(this, list, i, receiveMsgExtra);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onGetMessage(List list, int i, ReceiveMsgExtra receiveMsgExtra) {
        C529980Kjh.LJFF(this, list, i, receiveMsgExtra);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
        IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadNewer(List list, boolean z) {
        C529980Kjh.LJII(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoadOlder(List list) {
        C529980Kjh.LJIIIIZZ(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadOlder(List list, boolean z) {
        C529980Kjh.LJIIIZ(this, list, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoading() {
        C529980Kjh.LJIIJ(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onPreSendMessage(String str, List list, boolean z, C1724660us9 c1724660us9) {
        C529980Kjh.LJIIJJI(this, str, list, z, c1724660us9);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onQueryMessage(List list, int i, String str) {
        C529980Kjh.LJIIL(this, list, i, str);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRecallMessage(Message message) {
        C529980Kjh.LJIILIIL(this, message);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRegisterStickObserver(List list) {
        C529980Kjh.LJIILJJIL(this, list);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        C529980Kjh.LJIILL(this, i, message, sendMsgMetrics);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final /* synthetic */ void onSendMessageAsyncResp(Message message, boolean z) {
        C529980Kjh.LJIILLIIL(this, message, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onUpdateMessage(List list, int i) {
        C529980Kjh.LJIJ(this, list, i);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
        C529980Kjh.LJIJI(this, str, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void removeObserver(InterfaceC534120KqN interfaceC534120KqN) {
        C529980Kjh.LJIJJ(this, interfaceC534120KqN);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
        C529980Kjh.LJIJJLI(this, str, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        Long lValueOf;
        if (modifyMsgPropertyMsg != null && (lValueOf = Long.valueOf(modifyMsgPropertyMsg.getServerMessageId())) != null) {
            lValueOf.longValue();
            ((Set) this.b.getValue()).add(lValueOf);
        }
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
        WeakReference<InterfaceC530100Kjt> weakReference;
        InterfaceC530100Kjt interfaceC530100Kjt;
        if (message != null && (weakReference = this.a) != null && (interfaceC530100Kjt = weakReference.get()) != null && ((Set) this.b.getValue()).contains(Long.valueOf(message.getMsgId()))) {
            interfaceC530100Kjt.LIZ(message);
        }
    }
}
