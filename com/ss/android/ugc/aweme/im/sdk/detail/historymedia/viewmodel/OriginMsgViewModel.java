package com.ss.android.ugc.aweme.im.sdk.detail.historymedia.viewmodel;

import X.AbstractC1714740uc9;
import X.C1724660us9;
import X.C529980Kjh;
import X.InterfaceC1731510v3C;
import X.InterfaceC534120KqN;
import X.RunnableC1731520v3D;
import X.RunnableC1731530v3E;
import android.os.Looper;
import androidx.lifecycle.ViewModel;
import com.bytedance.im.core.model.IMessageObserver;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.ModifyMsgPropertyMsg;
import com.bytedance.im.core.model.ReceiveMsgExtra;
import com.bytedance.im.core.model.SendMsgMetrics;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS865S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class OriginMsgViewModel extends ViewModel implements InterfaceC534120KqN {
    public static final /* synthetic */ int o = 0;
    public final ReentrantLock a;
    public final Condition b;
    public String c;
    public boolean d;
    public final Lazy e;
    public final int f;
    public final Lazy g;
    public String h;
    public final PthreadHandlerThreadV2 i;
    public final ImHandler j;
    public final List<InterfaceC1731510v3C> k;
    public Long l;

    /* renamed from: m, reason: collision with root package name */
    public final RunnableC1731520v3D f10681m;
    public final RunnableC1731530v3E n;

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

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final /* synthetic */ void onGetModifyPropertyMsg(Message message, Map map, Map map2) {
        C529980Kjh.LJI(this, message, map, map2);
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
    public final /* synthetic */ void onSendModifyPropertyMsg(int i, ModifyMsgPropertyMsg modifyMsgPropertyMsg) {
        C529980Kjh.LJIIZILJ(this, i, modifyMsgPropertyMsg);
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

    public final AbstractC1714740uc9 Yk1() {
        return (AbstractC1714740uc9) this.e.getValue();
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        ((ArrayList) this.k).clear();
        this.j.removeCallbacks(this.f10681m);
        this.i.quitSafely();
        Yk1().LJJIIJZLJL();
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [X.0v3D] */
    /* JADX WARN: Type inference failed for: r0v11, types: [X.0v3E] */
    public OriginMsgViewModel() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.a = reentrantLock;
        this.b = reentrantLock.newCondition();
        this.c = "";
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 905));
        this.f = 20;
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS865S0100000_34(this, 904));
        this.h = "";
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("OriginMsgViewModel");
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        this.i = pthreadHandlerThreadV2;
        Looper looper = pthreadHandlerThreadV2.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        this.j = new ImHandler(looper);
        this.k = new ArrayList();
        this.f10681m = new Runnable() { // from class: X.0v3D
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                IMLog.i("signalAll run");
                this.a.a.lock();
                try {
                    this.a.b.signalAll();
                } finally {
                    this.a.a.unlock();
                }
            }
        };
        this.n = new Runnable() { // from class: X.0v3E
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.onLoadOlder(null, true);
            }
        };
    }

    @Override // com.bytedance.im.core.model.IMessageObserver
    public final void onLoadFrom(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        IMessageObserver.CC.$default$onLoadFrom(this, from);
        this.h = from;
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onUpdateMessage(List<Message> list, int i) {
        C529980Kjh.LJIJ(this, list, i);
        Iterator<InterfaceC1731510v3C> it = this.k.iterator();
        while (it.hasNext()) {
            it.next().onUpdateMessage(list, i);
        }
    }

    public static List al1(List list, Message message) {
        Long lValueOf;
        int iIndexOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last:");
        Message message2 = (Message) CollectionsKt___CollectionsKt.lastOrNull(list);
        Long lValueOf2 = null;
        if (message2 != null) {
            lValueOf = Long.valueOf(message2.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(" from:");
        if (message != null) {
            lValueOf2 = Long.valueOf(message.getMsgId());
        }
        sb.append(lValueOf2);
        IMLog.i(StringBuilderCache.release(sb));
        if (!list.isEmpty() && !Intrinsics.areEqual(CollectionsKt___CollectionsKt.last(list), message)) {
            if (message == null) {
                iIndexOf = 0;
            } else {
                iIndexOf = list.indexOf(message) + 1;
            }
            return list.subList(iIndexOf, Math.min(iIndexOf + 50, list.size()));
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final void Zk1(List<Message> list, boolean z) {
        long j;
        this.j.removeCallbacks(this.f10681m);
        ImHandler imHandler = this.j;
        RunnableC1731520v3D runnableC1731520v3D = this.f10681m;
        int size = 0;
        if (!z) {
            if (list != null && list.size() >= 20) {
                IMLog.i("query getWaitTime 20");
                j = 20;
            } else {
                IMLog.i("query getWaitTime 1500");
                j = 1500;
            }
        } else {
            if (Intrinsics.areEqual(this.h, "from_local")) {
                if (list != null) {
                    size = list.size();
                }
                if (size < Yk1().LJFF()) {
                    IMLog.i("getWaitTime 1500");
                    j = 1500;
                }
            }
            IMLog.i("getWaitTime 20");
            j = 20;
        }
        imHandler.postDelayed(runnableC1731520v3D, j);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onLoadOlder(List<Message> list, boolean z) {
        Integer numValueOf;
        Long lValueOf;
        long msgId;
        Message message;
        Message message2;
        Message message3;
        C529980Kjh.LJIIIZ(this, list, z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadOlder ");
        Long lValueOf2 = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(z);
        sb.append(' ');
        if (list != null && (message3 = (Message) CollectionsKt___CollectionsKt.firstOrNull((List) list)) != null) {
            lValueOf = Long.valueOf(message3.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        sb.append(' ');
        if (list != null && (message2 = (Message) CollectionsKt___CollectionsKt.lastOrNull((List) list)) != null) {
            lValueOf2 = Long.valueOf(message2.getMsgId());
        }
        sb.append(lValueOf2);
        sb.append(' ');
        sb.append(z);
        IMLog.i(StringBuilderCache.release(sb));
        if (z && (list == null || list.isEmpty())) {
            List<Message> listLIZJ = Yk1().LIZJ();
            if (listLIZJ != null && (message = (Message) CollectionsKt___CollectionsKt.lastOrNull((List) listLIZJ)) != null) {
                msgId = message.getMsgId();
            } else {
                msgId = 0;
            }
            this.l = Long.valueOf(msgId);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("last msgid ");
            sb2.append(this.l);
            IMLog.i(StringBuilderCache.release(sb2));
        }
        Zk1(list, true);
    }

    @Override // X.InterfaceC534120KqN, com.bytedance.im.core.model.IMessageObserver
    public final void onQueryMessage(List<Message> list, int i, String str) {
        Integer numValueOf;
        C529980Kjh.LJIIL(this, list, i, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onQueryMessage ");
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog.i(StringBuilderCache.release(sb));
        Zk1(list, false);
    }
}
