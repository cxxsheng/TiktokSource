package com.ss.ugc.live.sdk.msg.unify.business;

import X.C1611610rvo;
import X.C1618190s6Q;
import X.C18C7;
import X.C1DHH;
import X.C1DHK;
import X.C1DHO;
import X.C1DHV;
import X.C1DHW;
import X.C1DHY;
import X.C1DI2;
import X.C2257331DGu;
import X.C2257821DIr;
import X.InterfaceC2257391DHa;
import X.InterfaceC2257441DHf;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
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
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.OnInterceptListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class UnifyLiveMessageDispatcher implements C1DHW, InterfaceC2257391DHa, OnMessageDuplicateListener, InterfaceC2257441DHf {
    public final List<IMessage> a;
    public final List<IInterceptor> b;
    public final List<OnInterceptListener> c;
    public final SparseArray<Set<OnMessageListener>> d;
    public final HashMap<String, Set<OnMessageListener>> e;
    public final DeduplicateInterceptorWithType f;
    public final OnMessageDuplicateListener g;
    public int h;
    public final List<C18C7> i;
    public final Set<String> j;
    public final long k;
    public final long l;

    /* renamed from: m, reason: collision with root package name */
    public final C1DHO f14182m;
    public final C1DHY n;
    public final C1611610rvo o;
    public final C1DHH p;
    public final HashMap<String, C1DHV> q;
    public final long r;
    public final C2257331DGu s;

    /* renamed from: t, reason: collision with root package name */
    public final ILogger f14183t;

    public final void LJII() {
        this.d.clear();
        this.e.clear();
        ((CopyOnWriteArrayList) this.c).clear();
        ((CopyOnWriteArrayList) this.b).clear();
        ((ArrayList) this.a).clear();
        ((HashMap) this.o.b).clear();
    }

    public final void LIZJ(IInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        ((CopyOnWriteArrayList) this.b).add(interceptor);
    }

    @Override // X.InterfaceC2257441DHf
    public final void LIZIZ(C2257821DIr decodePacket) {
        List<IMessage> list;
        Intrinsics.checkNotNullParameter(decodePacket, "decodePacket");
        Object obj = decodePacket.LIZIZ;
        if (!(obj instanceof C1DI2)) {
            obj = null;
        }
        C1DI2 c1di2 = (C1DI2) obj;
        if (c1di2 != null && (list = c1di2.LIZIZ) != null) {
            LIZ(list);
        }
    }

    public final void LJFF(IMessage iMessage) {
        ALambdaS505S0200000_32 aLambdaS505S0200000_32 = new ALambdaS505S0200000_32(this, iMessage, 267);
        Set<OnMessageListener> set = this.d.get(iMessage.getIntType());
        if (set != null && !set.isEmpty()) {
            Iterator<OnMessageListener> it = set.iterator();
            while (it.hasNext()) {
                aLambdaS505S0200000_32.invoke$1(it.next());
            }
        }
        Set<OnMessageListener> set2 = this.e.get(iMessage.getMessageMethod());
        if (set2 != null && !set2.isEmpty()) {
            Iterator<OnMessageListener> it2 = set2.iterator();
            while (it2.hasNext()) {
                aLambdaS505S0200000_32.invoke$1(it2.next());
            }
        }
    }

    public final void LJIIIZ(OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        int size = this.d.size();
        for (int i = 0; i < size; i++) {
            Set<OnMessageListener> setValueAt = this.d.valueAt(i);
            if (setValueAt != null) {
                setValueAt.remove(listener);
            }
        }
        if (!this.e.isEmpty()) {
            Iterator<Map.Entry<String, Set<OnMessageListener>>> it = this.e.entrySet().iterator();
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
        this.n.LIZIZ++;
        message.setConsumeTime(System.currentTimeMillis());
        if (!message.isFromFirstRequest()) {
            Iterator it = ((CopyOnWriteArrayList) this.b).iterator();
            while (it.hasNext()) {
                IInterceptor iInterceptor2 = (IInterceptor) it.next();
                if (iInterceptor2.onMessage(message)) {
                    Iterator it2 = ((CopyOnWriteArrayList) this.c).iterator();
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
            this.o.LIZLLL(message);
        }
        LJFF(message);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r7v2, types: [java.util.ArrayList] */
    @Override // X.C1DHW
    public final void LIZ(List<? extends IMessage> list) {
        ?? EmptyList;
        if (list != null && !list.isEmpty()) {
            ILogger iLogger = this.f14183t;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatch unify message: [service: ");
            sb.append(this.s.LJFF);
            sb.append(", method: ");
            sb.append(this.s.LJI);
            sb.append(", roomId: ");
            sb.append(this.r);
            sb.append("], messages: [");
            if (list != null) {
                EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                for (IMessage iMessage : list) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(iMessage.getMessageMethod());
                    sb2.append(':');
                    sb2.append(iMessage.getGeneralMessageType());
                    sb2.append(':');
                    sb2.append(iMessage.getMessageId());
                    EmptyList.add(StringBuilderCache.release(sb2));
                }
            } else {
                EmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            String strJoin = TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, (Iterable) EmptyList);
            Intrinsics.checkNotNullExpressionValue(strJoin, "TextUtils.join(\",\", mess…} ?: emptyList<String>())");
            sb.append(strJoin);
            sb.append(']');
            C1618190s6Q.LIZJ(iLogger, StringBuilderCache.release(sb));
            if (list != null && !list.isEmpty()) {
                obtainMessage(201, list).sendToTarget();
            }
        }
    }

    public final IMessage getNewestWRDSMessage(int i, String str) {
        return this.o.LIZJ(i, str);
    }

    public final void LJI(IMessage iMessage, boolean z) {
        if (iMessage == null) {
            return;
        }
        iMessage.setIsInsert(true);
        iMessage.setReceiveTime(System.currentTimeMillis());
        iMessage.setEnqueueDispatchTime(System.currentTimeMillis());
        if (z) {
            LJFF(iMessage);
        } else {
            onMessage(iMessage);
        }
    }

    public final void LJIIIIZZ(int i, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Set<OnMessageListener> set = this.d.get(i);
        if (set != null && !set.isEmpty()) {
            set.remove(listener);
        }
    }

    public final void LJIIJ(String messageMethod, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Set<OnMessageListener> set = this.e.get(messageMethod);
        if (set != null && !set.isEmpty()) {
            set.remove(listener);
        }
    }

    public final IMessage getNewestWRDSMessage(String str, String str2) {
        C1611610rvo c1611610rvo = this.o;
        Object obj = null;
        if (str != null) {
            Object obj2 = ((HashMap) c1611610rvo.b).get(C1611610rvo.LIZIZ(str, str2));
            if (obj2 instanceof IMessage) {
                obj = obj2;
            }
            return (IMessage) obj;
        }
        c1611610rvo.getClass();
        return null;
    }

    public final void LIZLLL(String messageMethod, OnMessageListener listener) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Set<OnMessageListener> copyOnWriteArraySet = this.e.get(messageMethod);
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            this.e.put(messageMethod, copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(listener);
    }

    public final void LJIIJJI(int i, boolean z) {
        if (QmiHandler.hasMessages2(this.p, 202)) {
            return;
        }
        Message messageObtainMessage = obtainMessage(202, Integer.valueOf(i));
        if (!z) {
            sendMessage(messageObtainMessage);
        } else {
            sendMessageDelayed(messageObtainMessage, this.k);
        }
    }

    public final void addMessageListener(String str, OnMessageListener listener, boolean z, String str2) {
        IMessage newestWRDSMessage;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (str != null) {
            Set<OnMessageListener> copyOnWriteArraySet = this.e.get(str);
            if (copyOnWriteArraySet == null) {
                copyOnWriteArraySet = new CopyOnWriteArraySet<>();
                this.e.put(str, copyOnWriteArraySet);
            }
            copyOnWriteArraySet.add(listener);
            if (z && (newestWRDSMessage = getNewestWRDSMessage(str, str2)) != null) {
                listener.onMessage(newestWRDSMessage);
            }
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageDuplicateListener
    public final void onMessageDuplicated(long j, int i, int i2, long j2) {
        ILogger iLogger = this.f14183t;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMessageDuplicated, id: ");
        sb.append(j);
        sb.append(", first from ");
        sb.append(i);
        sb.append(", this from ");
        sb.append(i2);
        sb.append(", delay: ");
        sb.append(j2);
        C1618190s6Q.LIZJ(iLogger, StringBuilderCache.release(sb));
        OnMessageDuplicateListener onMessageDuplicateListener = this.g;
        if (onMessageDuplicateListener != null) {
            onMessageDuplicateListener.onMessageDuplicated(j, i, i2, j2);
        }
    }

    public final void addMessageListener(int i, OnMessageListener listener, boolean z, String str) {
        IMessage newestWRDSMessage;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Set<OnMessageListener> copyOnWriteArraySet = this.d.get(i);
        if (copyOnWriteArraySet == null) {
            copyOnWriteArraySet = new CopyOnWriteArraySet<>();
            this.d.put(i, copyOnWriteArraySet);
        }
        copyOnWriteArraySet.add(listener);
        if (z && (newestWRDSMessage = getNewestWRDSMessage(i, str)) != null) {
            listener.onMessage(newestWRDSMessage);
        }
    }

    public UnifyLiveMessageDispatcher(long j, C2257331DGu unifyBusinessConfig, C1DHK config, ILogger unifyLogger, List<? extends C1DHV> plugins) {
        C1DHO c1dho;
        Intrinsics.checkNotNullParameter(unifyBusinessConfig, "unifyBusinessConfig");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(unifyLogger, "unifyLogger");
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        this.r = j;
        this.s = unifyBusinessConfig;
        this.f14183t = unifyLogger;
        this.a = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.b = copyOnWriteArrayList;
        CopyOnWriteArrayList copyOnWriteArrayList2 = new CopyOnWriteArrayList();
        this.c = copyOnWriteArrayList2;
        this.d = new SparseArray<>();
        this.e = new HashMap<>();
        DeduplicateInterceptorWithType deduplicateInterceptorWithType = new DeduplicateInterceptorWithType(this, config.LJI());
        this.f = deduplicateInterceptorWithType;
        this.h = 1;
        List<C18C7> listLIZ = config.LIZ();
        this.i = listLIZ == null ? CollectionsKt__CollectionsKt.emptyList() : listLIZ;
        Set<String> setLJFF = config.LJFF();
        this.j = setLJFF == null ? SetsKt__SetsKt.emptySet() : setLJFF;
        this.k = config.LJII();
        this.l = config.LIZJ();
        C1DHO c1dhoLJIIIIZZ = config.LJIIIIZZ();
        if (c1dhoLJIIIIZZ != null) {
            c1dho = c1dhoLJIIIIZZ;
        } else {
            c1dho = new C1DHO() { // from class: X.1DHN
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
        this.f14182m = c1dho;
        this.n = new C1DHY(c1dhoLJIIIIZZ != null);
        C1611610rvo c1611610rvo = new C1611610rvo(j, unifyLogger);
        this.o = c1611610rvo;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1DHH
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:101:0x01a4 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:105:0x011f A[SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.os.Message r14) {
                /*
                    Method dump skipped, instructions count: 906
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1DHH.LJI(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "UnifyLiveMessageDispatcher_<init>");
        this.p = (C1DHH) transmitHandler;
        this.q = new HashMap<>();
        config.LIZIZ();
        copyOnWriteArrayList.add(deduplicateInterceptorWithType);
        copyOnWriteArrayList.add(c1611610rvo);
        List<IInterceptor> interceptors = config.getInterceptors();
        copyOnWriteArrayList.addAll(interceptors == null ? CollectionsKt__CollectionsKt.emptyList() : interceptors);
        List<OnInterceptListener> listLJIIIZ = config.LJIIIZ();
        copyOnWriteArrayList2.addAll(listLJIIIZ == null ? CollectionsKt__CollectionsKt.emptyList() : listLJIIIZ);
        this.g = config.LJ();
        for (C1DHV c1dhv : plugins) {
            addMessageListener(c1dhv.pluginMessageIntType(), (OnMessageListener) c1dhv, false, (String) null);
            this.q.put(c1dhv.pluginMessageMethod(), c1dhv);
        }
    }
}
