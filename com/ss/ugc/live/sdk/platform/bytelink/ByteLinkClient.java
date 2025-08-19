package com.ss.ugc.live.sdk.platform.bytelink;

import X.C1DHC;
import X.C1DHR;
import X.C1DHU;
import X.C1DIQ;
import X.C1DKW;
import X.C20352314da;
import X.C2256921DFf;
import X.C2257131DGa;
import X.C2257491DHk;
import X.C2257511DHm;
import X.C2257521DHn;
import X.C2258161DJz;
import X.InterfaceC202425142i;
import X.InterfaceC2257751DIk;
import X.InterfaceC944980aab;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.interfaces.ILogger;
import com.ss.ugc.live.sdk.message.interfaces.IMonitor;
import com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener;
import com.ss.ugc.live.sdk.msg.MessageState;
import com.ss.ugc.live.sdk.msg.network.WSState;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.TenantPublishers;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ByteLinkClient implements InterfaceC202425142i, C1DHU {
    public C1DIQ a = new C1DIQ();
    public final ILogger b;
    public final IMonitor c;
    public final C1DKW d;
    public final MessageState e;
    public final C20352314da f;
    public final C1DHR g;
    public final WSState h;
    public final String i;
    public final String j;
    public final ByteLinkMessageProvider k;
    public final C1DHC l;

    @Override // X.C1DHU
    public final void onInit() {
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final boolean isWSConnected() {
        return this.h.isWSConnected();
    }

    @Override // X.C1DHU
    public final void onResume() {
        obtainMessage(MessageConstant.MessageType.MESSAGE_FIND_PHONE).sendToTarget();
    }

    @Override // X.C1DHU
    public final void onStart() {
        obtainMessage(MessageConstant.MessageType.MESSAGE_FIND_PHONE).sendToTarget();
    }

    @Override // X.C1DHU
    public final void onRelease() {
        ByteLinkMessageProvider byteLinkMessageProvider = this.k;
        QmiHandler.removeCallbacksAndMessages2(byteLinkMessageProvider.d, null);
        QmiHandler.removeCallbacksAndMessages2(byteLinkMessageProvider.e, null);
        byteLinkMessageProvider.d.sendMessage(byteLinkMessageProvider.d.obtainMessage(MessageConstant.MessageType.MESSAGE_SMS_DATA, BuildConfig.BUILD_TYPE));
        C1DHC c1dhc = this.l;
        c1dhc.d.clear();
        ((CopyOnWriteArrayList) c1dhc.c).clear();
        ((CopyOnWriteArrayList) c1dhc.b).clear();
        ((ArrayList) c1dhc.a).clear();
        this.d.LIZ();
    }

    @Override // X.InterfaceC202425142i
    public final void start() {
        if (Intrinsics.areEqual(this.e.a.LIZIZ(), C2258161DJz.LIZ)) {
            this.e.a.LIZLLL(C2257511DHm.LIZ);
        } else {
            this.e.a.LIZLLL(C2257521DHn.LIZ);
        }
    }

    public ByteLinkClient() {
        MessagePlatform.LJIIJ.getClass();
        ILogger iLoggerLJIIIIZZ = MessagePlatform.LIZLLL().LJIIIIZZ();
        this.b = iLoggerLJIIIIZZ;
        IMonitor iMonitorLJIIIZ = MessagePlatform.LIZLLL().LJIIIZ();
        this.c = iMonitorLJIIIZ;
        C1DKW c1dkw = new C1DKW(new C2257131DGa().get());
        this.d = c1dkw;
        MessageState messageState = new MessageState(this, iLoggerLJIIIIZZ);
        this.e = messageState;
        C20352314da c20352314da = new C20352314da();
        this.f = c20352314da;
        C1DHR c1dhr = new C1DHR(iLoggerLJIIIIZZ, iMonitorLJIIIZ, messageState, c1dkw, c20352314da, new ALambdaS879S0100000_48(this, 609));
        this.g = c1dhr;
        this.h = new WSState(new C2256921DFf(110119120, MessagePlatform.LIZLLL().LIZIZ()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        MessagePlatform.LIZLLL().LJFF();
        sb.append("webcast.amemv.com");
        sb.append("/bytelink/fetch/v1/");
        this.i = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("wss://");
        MessagePlatform.LIZLLL().LJIILLIIL();
        sb2.append("webcast100-ws-c.amemv.com");
        sb2.append("/bytelink/wss/v1/");
        this.j = StringBuilderCache.release(sb2);
        ByteLinkMessageProvider byteLinkMessageProvider = new ByteLinkMessageProvider(this.i, this.j, this.g, this.h);
        this.k = byteLinkMessageProvider;
        C1DHC c1dhc = new C1DHC(c1dhr, byteLinkMessageProvider);
        this.l = c1dhc;
        messageState.a.LIZLLL(C2257491DHk.LIZ);
        c1dhr.a = c1dhc;
    }

    @Override // X.InterfaceC202425142i
    public final void LIZIZ(C1DIQ config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.a = config;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final void setOnWSPayloadListener(OnWSPayloadListener onWSPayloadListener) {
        this.k.f14185t.add(onWSPayloadListener);
    }

    @Override // X.InterfaceC202425142i
    public final void LJFF(String tenantId) {
        Intrinsics.checkNotNullParameter(tenantId, "tenantId");
        C20352314da c20352314da = this.f;
        c20352314da.getClass();
        c20352314da.LIZ.remove(tenantId);
        this.k.LJIILLIIL(tenantId, "delete", null);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final boolean sendWSPayload(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        if (isWSConnected()) {
            this.h.LJIIJ(payloadItem);
            return true;
        }
        return false;
    }

    @Override // X.C1DHU
    public final void LIZ(boolean z) {
        obtainMessage(MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM, Boolean.valueOf(z)).sendToTarget();
        C1DHC c1dhc = this.l;
        QmiHandler.removeCallbacksAndMessages2(c1dhc.l, null);
        if (z) {
            c1dhc.e.LIZ.clear();
        }
    }

    @Override // X.InterfaceC202425142i
    public final void LIZJ(InterfaceC944980aab listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1DHC c1dhc = this.l;
        c1dhc.getClass();
        if (!c1dhc.d.isEmpty()) {
            Iterator<Map.Entry<String, WeakContainer<InterfaceC944980aab>>> it = c1dhc.d.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().remove(listener);
            }
        }
    }

    @Override // X.InterfaceC202425142i
    public final void LJII(String method, InterfaceC944980aab listener) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(listener, "listener");
        C1DHC c1dhc = this.l;
        c1dhc.getClass();
        WeakContainer<InterfaceC944980aab> weakContainer = c1dhc.d.get(method);
        if (weakContainer == null) {
            weakContainer = new WeakContainer<>();
            c1dhc.d.put(method, weakContainer);
        }
        weakContainer.add(listener);
    }

    @Override // X.InterfaceC202425142i
    public final void LIZLLL(String tenantId, TenantPublishers publishers, InterfaceC2257751DIk interfaceC2257751DIk) {
        Intrinsics.checkNotNullParameter(tenantId, "tenantId");
        Intrinsics.checkNotNullParameter(publishers, "publishers");
        C20352314da c20352314da = this.f;
        c20352314da.getClass();
        c20352314da.LIZ.put(tenantId, publishers);
        this.k.LJIILLIIL(tenantId, "update", interfaceC2257751DIk);
    }
}
