package com.ss.ugc.live.sdk.msg.dispatch;

import X.C1605260rlZ;
import X.C1611610rvo;
import X.C1615880s2h;
import X.C1618190s6Q;
import X.C18C7;
import X.C1DHD;
import X.C1DHI;
import X.C1DHK;
import X.C1DHO;
import X.C1DHQ;
import X.C1DHV;
import X.C1DHW;
import X.C1DHY;
import X.C1DI4;
import X.InterfaceC2257391DHa;
import android.os.Message;
import android.util.SparseArray;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interceptor.DeduplicateInterceptorWithType;
import com.ss.ugc.live.sdk.message.interceptor.IInterceptorWithName;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.ss.ugc.live.sdk.message.interfaces.OnFirstRequestMessageListener;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class Dispatcher implements C1DHW, InterfaceC2257391DHa, OnMessageDuplicateListener, C1DHD {
    public static final /* synthetic */ int B = 0;
    public final /* synthetic */ C1DHD A;
    public final List<IMessage> a;
    public final List<IInterceptor> b;
    public final List<OnFirstRequestMessageListener> c;
    public final List<OnInterceptListener> d;
    public final SparseArray<Set<OnMessageListener>> e;
    public final ConcurrentHashMap<String, Set<OnMessageListener>> f;
    public final DeduplicateInterceptorWithType g;
    public final OnMessageDuplicateListener h;
    public final long[] i;
    public int j;
    public int k;
    public final List<C18C7> l;

    /* renamed from: m, reason: collision with root package name */
    public final Set<String> f14180m;
    public final long n;
    public final long o;
    public final C1DHO p;
    public final C1DHY q;
    public final C1611610rvo r;
    public final C1615880s2h s;

    /* renamed from: t, reason: collision with root package name */
    public final C1DHI f14181t;
    public final HashMap<String, C1DHV> u;
    public boolean v;
    public int w;
    public final LinkedList<IMessage> x;
    public final List<IMessage> y;
    public final C1DHQ z;

    @Override // X.C1DHD
    public final long LIZIZ() {
        return this.A.LIZIZ();
    }

    @Override // X.C1DHD
    public final long LIZLLL() {
        return this.A.LIZLLL();
    }

    public final boolean LJIIIZ() {
        return this.z.isRunning();
    }

    public final void LJI(List<? extends IMessage> list) {
        if (list != null && !list.isEmpty()) {
            obtainMessage(201, list).sendToTarget();
        }
    }

    public final void LJIIJ(OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        int size = this.e.size();
        for (int i = 0; i < size; i++) {
            Set<OnMessageListener> setValueAt = this.e.valueAt(i);
            if (setValueAt != null) {
                setValueAt.remove(listener);
            }
        }
        if (!this.f.isEmpty()) {
            Iterator<Map.Entry<String, Set<OnMessageListener>>> it = this.f.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().remove(listener);
            }
        }
    }

    @Override // X.InterfaceC2257391DHa
    public final void onMessage(IMessage message) {
        IInterceptor iInterceptor;
        String simpleName;
        Intrinsics.checkNotNullParameter(message, "message");
        this.q.LIZIZ++;
        message.setConsumeTime(System.currentTimeMillis());
        if (!message.isFromFirstRequest()) {
            Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
            while (it.hasNext()) {
                IInterceptor iInterceptor2 = (IInterceptor) it.next();
                if (iInterceptor2.onMessage(message)) {
                    Iterator it2 = ((CopyOnWriteArrayList) this.d).iterator();
                    while (it2.hasNext()) {
                        OnInterceptListener onInterceptListener = (OnInterceptListener) it2.next();
                        if (!(iInterceptor2 instanceof IInterceptorWithName)) {
                            iInterceptor = null;
                        } else {
                            iInterceptor = iInterceptor2;
                        }
                        IInterceptorWithName iInterceptorWithName = (IInterceptorWithName) iInterceptor;
                        if (iInterceptorWithName == null || (simpleName = iInterceptorWithName.getName()) == null) {
                            simpleName = iInterceptor2.getClass().getSimpleName();
                        }
                        onInterceptListener.onIntercept(message, simpleName);
                    }
                    return;
                }
            }
        }
        if (C1618190s6Q.LIZIZ(message)) {
            this.r.LIZLLL(message);
        }
        LJII(message);
    }

    @Override // X.C1DHW
    public final void LIZ(List<? extends IMessage> list) {
        int size;
        int i = 0;
        if (list != null && !list.isEmpty()) {
            if (this.v) {
                LJI(list);
                return;
            }
            IMessage iMessage = (IMessage) CollectionsKt___CollectionsKt.firstOrNull((List) list);
            if (iMessage != null && iMessage.isFromFirstRequest()) {
                C1DHQ c1dhq = this.z;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive first request messages before can dispatch, size: ");
                sb.append(list.size());
                C1618190s6Q.LIZJ(c1dhq, StringBuilderCache.release(sb));
                ((ArrayList) this.y).addAll(list);
                return;
            }
            C1DHQ c1dhq2 = this.z;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("receive not first request messages before can dispatch, size: ");
            sb2.append(list.size());
            C1618190s6Q.LIZJ(c1dhq2, StringBuilderCache.release(sb2));
            this.x.addAll(list);
            if (this.w <= 0 || (size = this.x.size() - this.w) <= 0) {
                return;
            }
            do {
                if (!this.x.isEmpty()) {
                    this.x.removeFirst();
                }
                i++;
            } while (i < size);
            C1DHQ c1dhq3 = this.z;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("buffer queue over size: ");
            sb3.append(this.w);
            sb3.append(", remove ");
            sb3.append(size);
            sb3.append(" older messages");
            C1618190s6Q.LIZJ(c1dhq3, StringBuilderCache.release(sb3));
        }
    }

    public final void LJII(IMessage iMessage) {
        C1605260rlZ c1605260rlZ;
        Set<OnMessageListener> set;
        ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(this, iMessage, 266);
        Set<OnMessageListener> set2 = this.e.get(iMessage.getIntType());
        if (set2 != null && !set2.isEmpty()) {
            Iterator<OnMessageListener> it = set2.iterator();
            while (it.hasNext()) {
                aLambdaS505S0200000_32.invoke$0(it.next());
            }
        }
        String messageMethod = iMessage.getMessageMethod();
        if (messageMethod != null && (set = this.f.get(messageMethod)) != null && !set.isEmpty()) {
            Iterator<OnMessageListener> it2 = set.iterator();
            while (it2.hasNext()) {
                aLambdaS505S0200000_32.invoke$0(it2.next());
            }
        }
        C1615880s2h c1615880s2h = this.s;
        c1615880s2h.getClass();
        if (c1615880s2h.a && (c1605260rlZ = c1615880s2h.b) != null) {
            c1605260rlZ.LIZ.addLast(iMessage);
            LinkedList<IMessage> linkedList = c1605260rlZ.LIZIZ.get(Integer.valueOf(iMessage.getIntType()));
            if (linkedList == null) {
                linkedList = new LinkedList<>();
                c1605260rlZ.LIZIZ.put(Integer.valueOf(iMessage.getIntType()), linkedList);
            }
            linkedList.addLast(iMessage);
            LinkedList<IMessage> linkedList2 = c1605260rlZ.LIZJ.get(iMessage.getMessageMethod());
            if (linkedList2 == null) {
                linkedList2 = new LinkedList<>();
                HashMap<String, LinkedList<IMessage>> map = c1605260rlZ.LIZJ;
                String messageMethod2 = iMessage.getMessageMethod();
                Intrinsics.checkNotNullExpressionValue(messageMethod2, "message.messageMethod");
                map.put(messageMethod2, linkedList2);
            }
            linkedList2.addLast(iMessage);
            c1605260rlZ.LIZ();
        }
    }

    public final void LJIIIIZZ(IMessage iMessage, boolean z) {
        if (iMessage == null) {
            return;
        }
        iMessage.setIsInsert(true);
        iMessage.setReceiveTime(System.currentTimeMillis());
        iMessage.setEnqueueDispatchTime(System.currentTimeMillis());
        if (z) {
            LJII(iMessage);
        } else {
            onMessage(iMessage);
        }
    }

    public final void LJ(String messageMethod, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Set<OnMessageListener> copyOnWriteArraySet = this.f.get(messageMethod);
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            this.f.put(messageMethod, copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(listener);
    }

    public final void LJIIJJI(int i, boolean z) {
        if (this.v && LJIIIZ() && !QmiHandler.hasMessages2(this.f14181t, 202)) {
            Message messageObtainMessage = obtainMessage(202, Integer.valueOf(i));
            if (!z) {
                QmiHandler.removeMessages2(this.f14181t, 202);
                sendMessage(messageObtainMessage);
            } else {
                sendMessageDelayed(messageObtainMessage, this.n);
            }
        }
    }

    public final void LIZJ(int i, OnMessageListener listener, boolean z, String str) {
        IMessage iMessageLIZJ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Set<OnMessageListener> copyOnWriteArraySet = this.e.get(i);
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            this.e.put(i, copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(listener);
        if (z && (iMessageLIZJ = this.r.LIZJ(i, str)) != null) {
            listener.onMessage(iMessageLIZJ);
        }
    }

    public final void LJFF(String str, OnMessageListener listener, boolean z, String str2) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (str != null) {
            Set<OnMessageListener> copyOnWriteArraySet = this.f.get(str);
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                this.f.put(str, copyOnWriteArraySet);
            }
            copyOnWriteArraySet.add(listener);
            Object obj = ((HashMap) this.r.b).get(C1611610rvo.LIZIZ(str, str2));
            if (!(obj instanceof IMessage)) {
                obj = null;
            }
            IMessage iMessage = (IMessage) obj;
            if (iMessage != null) {
                listener.onMessage(iMessage);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener
    public final void onMessageDuplicated(long j, int i, int i2, long j2) {
        C1DHQ c1dhq = this.z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessageDuplicated, id: ");
        sb.append(j);
        sb.append(", first from ");
        sb.append(i);
        sb.append(", this from ");
        sb.append(i2);
        sb.append(", delay: ");
        sb.append(j2);
        C1618190s6Q.LIZJ(c1dhq, StringBuilderCache.release(sb));
        OnMessageDuplicateListener onMessageDuplicateListener = this.h;
        if (onMessageDuplicateListener != null) {
            onMessageDuplicateListener.onMessageDuplicated(j, i, i2, j2);
        }
    }

    public Dispatcher(long j, C1DHQ messageContext, C1DHK config, C1DI4 dispatcherInfo, List plugins) {
        C1DHO c1dho;
        boolean z;
        Intrinsics.checkNotNullParameter(messageContext, "messageContext");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(dispatcherInfo, "dispatcherInfo");
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        this.A = dispatcherInfo;
        this.z = messageContext;
        this.a = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.b = copyOnWriteArrayList;
        this.c = new CopyOnWriteArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        this.d = copyOnWriteArrayList2;
        this.e = new SparseArray<>();
        this.f = new ConcurrentHashMap<>();
        DeduplicateInterceptorWithType deduplicateInterceptorWithType = new DeduplicateInterceptorWithType(this, config.LJI());
        this.g = deduplicateInterceptorWithType;
        this.i = new long[5];
        this.k = 1;
        List<C18C7> listLIZ = config.LIZ();
        this.l = listLIZ == null ? CollectionsKt__CollectionsKt.emptyList() : listLIZ;
        Set<String> setLJFF = config.LJFF();
        this.f14180m = setLJFF == null ? SetsKt__SetsKt.emptySet() : setLJFF;
        this.n = config.LJII();
        this.o = config.LIZJ();
        C1DHO c1dhoLJIIIIZZ = config.LJIIIIZZ();
        if (c1dhoLJIIIIZZ != null) {
            c1dho = c1dhoLJIIIIZZ;
        } else {
            c1dho = new C1DHO() { // from class: X.1DHM
                @Override // X.C1DHO
                public final int LIZ(List<? extends IMessage> messages, InterfaceC2257391DHa dispatcher) {
                    Intrinsics.checkNotNullParameter(messages, "messages");
                    Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
                    ArrayList arrayList = (ArrayList) messages;
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        dispatcher.onMessage((IMessage) it.next());
                    }
                    return arrayList.size();
                }
            };
        }
        this.p = c1dho;
        if (c1dhoLJIIIIZZ != null) {
            z = true;
        } else {
            z = false;
        }
        this.q = new C1DHY(z);
        C1611610rvo c1611610rvo = new C1611610rvo(j, messageContext);
        this.r = c1611610rvo;
        this.s = new C1615880s2h(messageContext);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) { // from class: X.1DHI
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:299:0x03e2 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:303:0x035d A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:81:0x01a4  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.os.Message r16) {
                /*
                    Method dump skipped, instructions count: 1706
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1DHI.LJI(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "Dispatcher_<init>");
        this.f14181t = (C1DHI) transmitHandler;
        this.u = new HashMap<>();
        this.v = true;
        this.x = new LinkedList<>();
        this.y = new ArrayList();
        config.LIZIZ();
        copyOnWriteArrayList.add(deduplicateInterceptorWithType);
        copyOnWriteArrayList.add(c1611610rvo);
        List<IInterceptor> interceptors = config.getInterceptors();
        copyOnWriteArrayList.addAll(interceptors == null ? CollectionsKt__CollectionsKt.emptyList() : interceptors);
        List<OnInterceptListener> listLJIIIZ = config.LJIIIZ();
        copyOnWriteArrayList2.addAll(listLJIIIZ == null ? CollectionsKt__CollectionsKt.emptyList() : listLJIIIZ);
        this.h = config.LJ();
        Iterator it = plugins.iterator();
        while (it.hasNext()) {
            C1DHV c1dhv = (C1DHV) it.next();
            LIZJ(c1dhv.pluginMessageIntType(), c1dhv, false, null);
            this.u.put(c1dhv.pluginMessageMethod(), c1dhv);
        }
    }
}
