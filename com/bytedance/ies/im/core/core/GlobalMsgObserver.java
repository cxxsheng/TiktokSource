package com.bytedance.ies.im.core.core;

import X.C1724660us9;
import X.C1733220v5x;
import X.C529980Kjh;
import X.InterfaceC534120KqN;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.LocalPropertyItem;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS10S1210000_12;
import kotlin.jvm.internal.ALambdaS116S0101000_12;
import kotlin.jvm.internal.ALambdaS16S1101000_12;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS64S0201000_12;
import kotlin.jvm.internal.ALambdaS6S1010000_12;
import kotlin.jvm.internal.ALambdaS82S0110000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class GlobalMsgObserver implements InterfaceC534120KqN {
    public static final GlobalMsgObserver a = new GlobalMsgObserver();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(23));

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void initMsgCallbackOnPush(String str, String str2, boolean z) {
        C529980Kjh.LIZIZ(this, str, str2, z);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadFrom(String str) {
        IMessageObserver.CC.$default$onLoadFrom(this, str);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onLoadMsgByIndexV2(List list) {
        IMessageObserver.CC.$default$onLoadMsgByIndexV2(this, list);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoadOlder(List list) {
        C529980Kjh.LJIIIIZZ(this, list);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void onLoading() {
        C529980Kjh.LJIIJ(this);
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onMinIndexUpdated() {
        IMessageObserver.CC.$default$onMinIndexUpdated(this);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onRegisterStickObserver(List list) {
        C529980Kjh.LJIILJJIL(this, list);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void registerCallbackOnPush(String str, boolean z) {
        C529980Kjh.LJIJI(this, str, z);
    }

    @Override // X.InterfaceC534120KqN
    public final /* synthetic */ void unRegisterOnPush(String str, boolean z) {
        C529980Kjh.LJIJJLI(this, str, z);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onDelMessage(Message message) {
        LIZ(new ALambdaS896S0100000_12(message, 62));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onRecallMessage(Message message) {
        LIZ(new ALambdaS896S0100000_12(message, 63));
    }

    public final void LIZ(Function1<? super InterfaceC534120KqN, Unit> function1) {
        Iterator it = ((CopyOnWriteArraySet) b.getValue()).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    @Override // X.InterfaceC534120KqN
    public final void addObserver(InterfaceC534120KqN observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((CopyOnWriteArraySet) b.getValue()).add(observer);
    }

    @Override // X.InterfaceC534120KqN
    public final void removeObserver(InterfaceC534120KqN observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        ((CopyOnWriteArraySet) b.getValue()).remove(observer);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onAddMessage(int i, Message message) {
        LIZ(new ALambdaS116S0101000_12(i, message, 1));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onClearMessage(String str, boolean z) {
        LIZ(new ALambdaS6S1010000_12(str, z, 0));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onLoadNewer(List<Message> list, boolean z) {
        LIZ(new ALambdaS82S0110000_12((List) list, (List<Message>) z, false));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
        LIZ(new ALambdaS82S0110000_12((List) list, (List<Message>) z, true));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessageAsyncResp(Message message, boolean z) {
        LIZ(new ALambdaS82S0110000_12(message, z, 2));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        LIZ(new ALambdaS116S0101000_12(i, modifyMsgPropertyMsg, 2));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(List<Message> list, int i) {
        LIZ(new ALambdaS116S0101000_12(list, (List<Message>) i, 3));
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onGetFirstStrangerMessage(List<Message> list, int i, ReceiveMsgExtra receiveMsgExtra) {
        LIZ(new ALambdaS64S0201000_12((List) list, (List<Message>) i, (int) receiveMsgExtra, (ReceiveMsgExtra) 1));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onGetModifyPropertyMsg(Message message, Map<String, List<LocalPropertyItem>> map, Map<String, List<LocalPropertyItem>> map2) {
        LIZ(new ALambdaS235S0300000_12(message, (Message) map, map2, (Map<String, List<LocalPropertyItem>>) 5));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onQueryMessage(List<Message> list, int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        LIZ(new ALambdaS16S1101000_12((List) list, (List<Message>) i, (int) from, (String) 0));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onSendMessage(int i, Message message, SendMsgMetrics sendMsgMetrics) {
        LIZ(new ALambdaS64S0201000_12(i, message, sendMsgMetrics, 3));
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.ISimpleMessageObserver
    public final void onGetMessage(List<Message> list, int i, ReceiveMsgExtra extra) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(extra, "extra");
        LIZ(new ALambdaS64S0201000_12((List) list, (List<Message>) i, (int) extra, (ReceiveMsgExtra) 2));
    }

    @Override // X.InterfaceC534120KqN
    public final void onPreSendMessage(String str, List<C1733220v5x> list, boolean z, C1724660us9 c1724660us9) {
        LIZ(new ALambdaS10S1210000_12(str, (String) list, (List<C1733220v5x>) z, (boolean) c1724660us9, (C1724660us9) 0));
    }
}
