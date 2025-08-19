package com.ss.ugc.live.sdk.platform.bytelink;

import X.AbstractC1607270roo;
import X.AbstractC2257781DIn;
import X.AbstractC2258091DJs;
import X.C1603020rhx;
import X.C1607250rom;
import X.C1607260ron;
import X.C19867612hb;
import X.C19867812hd;
import X.C1DH2;
import X.C1DHC;
import X.C1DHD;
import X.C1DHG;
import X.C1DHR;
import X.C1DHS;
import X.C1DI1;
import X.C1DI6;
import X.C1DI7;
import X.C1DIW;
import X.C2257601DHv;
import X.C2257671DIc;
import X.C2257681DId;
import X.C2257691DIe;
import X.C938850aQi;
import X.HandlerC1774750wAw;
import X.InterfaceC2257401DHb;
import X.InterfaceC2257751DIk;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakContainer;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.data.PayloadItemType;
import com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener;
import com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage;
import com.ss.ugc.live.sdk.msg.data.HeartbeatPacket;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;
import com.ss.ugc.live.sdk.msg.data.SdkResponse;
import com.ss.ugc.live.sdk.msg.network.HttpException;
import com.ss.ugc.live.sdk.msg.network.WSState;
import com.ss.ugc.live.sdk.platform.MessagePlatform;
import com.ss.ugc.live.sdk.platform.bytelink.ByteLinkMessageProvider;
import com.ss.ugc.live.sdk.platform.bytelink.data.idl.UpdateTenantPublishersRequest;
import com.ss.ugc.live.sdk.platform.bytelink.utils.WSSubscribeRequestManager;
import com.ss.ugc.live.sdk.platform.utils.Supplier;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class ByteLinkMessageProvider implements InterfaceC2257401DHb, C1DHD {
    public final C19867612hb a;
    public final C938850aQi b;
    public final C1DH2 c;
    public final C1DI6 d;
    public final HandlerC1774750wAw e;
    public String f;
    public volatile String g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f14184m;
    public long n;
    public volatile boolean o;
    public int p;
    public int q;
    public final C1DHS r;
    public final AtomicLong s;

    /* renamed from: t, reason: collision with root package name */
    public final WeakContainer<OnWSPayloadListener> f14185t;
    public final WSSubscribeRequestManager u;
    public final String v;
    public final String w;
    public final C1DHR x;
    public final WSState y;

    @Override // X.C1DHD
    public final long LIZIZ() {
        return this.f14184m;
    }

    @Override // X.C1DHD
    public final long LIZLLL() {
        return this.h;
    }

    public final boolean LJIIIZ() {
        return this.x.isRunning();
    }

    public final void LIZ() {
        if (QmiHandler.hasMessages2(this.d, 4111)) {
            QmiHandler.removeMessages2(this.d, 4111);
        }
    }

    public final Map<String, String> LJII() {
        HashMap map = new HashMap();
        map.put("resp_content_type", "protobuf");
        long j = this.l;
        if (j > 0) {
            map.put("fetch_time", String.valueOf(j));
        }
        map.put("parse_cnt", String.valueOf(this.k));
        map.put("recv_cnt", String.valueOf(this.j));
        map.put("last_rtt", String.valueOf(this.i));
        return map;
    }

    public final void LJIILIIL() {
        if (!LJIIIZ()) {
            return;
        }
        this.x.LIZ("reset and trigger heartbeat timer");
        if (QmiHandler.hasMessages2(this.d, MessageConstant.MessageType.MESSAGE_REVOKE)) {
            QmiHandler.removeMessages2(this.d, MessageConstant.MessageType.MESSAGE_REVOKE);
        }
        Message messageObtainMessage = obtainMessage(MessageConstant.MessageType.MESSAGE_REVOKE);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "mainHandler.obtainMessage(MSG_WHAT_SEND_HEARTBEAT)");
        sendMessageDelayed(messageObtainMessage, this.n * 1000);
    }

    public static Map LJIIIIZZ() {
        Map map;
        HashMap map2 = new HashMap();
        MessagePlatform.LJIIJ.getClass();
        Iterator it = ((CopyOnWriteArrayList) MessagePlatform.LJFF).iterator();
        while (it.hasNext()) {
            Supplier supplier = (Supplier) it.next();
            if (supplier != null && (map = (Map) supplier.get()) != null && (true ^ map.isEmpty())) {
                map2.putAll(map);
            }
        }
        MessagePlatform.LJIIJ.getClass();
        map2.put("aid", String.valueOf(MessagePlatform.LIZLLL().LIZ()));
        map2.put("user_id", String.valueOf(MessagePlatform.LIZLLL().LIZLLL()));
        MessagePlatform.LIZLLL().LJII();
        map2.put("live_id", String.valueOf(1));
        return map2;
    }

    public final void LJ() {
        boolean z;
        if (!LJIIIZ()) {
            return;
        }
        String str = this.w;
        C1DHR c1dhr = this.x;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("direct connect ws, url: ");
        sb.append(str);
        c1dhr.LIZIZ(StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            this.x.LIZIZ("direct ws url is empty");
            this.x.LIZIZ("fallback to determine message fetch strategy");
            LJIIL(0L);
            return;
        }
        HashMap map = new HashMap();
        map.putAll(this.c.LIZIZ());
        map.putAll(LJII());
        map.putAll(LJIIIIZZ());
        HashMap map2 = new HashMap();
        map2.put("X-ByteLink-Cursor", this.g);
        if (this.f.length() > 0) {
            map2.put("X-ByteLink-InternalExt", this.f);
        }
        try {
            this.y.LJII(str, map, map2, new C1DI7(this), null);
            LJIILJJIL(5000L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.l.sd.pla.bytelink.ByteLinkMessageProvider", "directConnectWS", "java/lang/Exception", ProfileManager.VERSION);
            C1DHR c1dhr2 = this.x;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("connect ws failed, e: ");
            sb2.append(e.getMessage());
            c1dhr2.LIZIZ(StringBuilderCache.release(sb2));
            this.x.LIZIZ("fallback to determine message fetch strategy");
            LJIIL(0L);
        }
    }

    public final void LJFF(String str) {
        C1DHR c1dhr = this.x;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disconnect ws due to ");
        sb.append(str);
        c1dhr.LIZIZ(StringBuilderCache.release(sb));
        this.y.LJIIIIZZ(str);
    }

    public final void LJI(C1DI1 c1di1) {
        List<C1DHG> list = c1di1.LIZLLL;
        if (list.isEmpty()) {
            return;
        }
        C1DHC c1dhc = this.x.a;
        if (c1dhc == null) {
            Intrinsics.throwUninitializedPropertyAccessException("dispatcher");
        }
        c1dhc.getClass();
        if (!list.isEmpty() && !list.isEmpty()) {
            c1dhc.l.obtainMessage(5201, list).sendToTarget();
        }
    }

    public final void LJIILJJIL(long j) {
        if (!LJIIIZ()) {
            return;
        }
        this.x.LIZIZ("trigger ws fallback timer");
        LIZ();
        Message messageObtainMessage = obtainMessage(4111);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "mainHandler.obtainMessag…G_WHAT_WS_FALLBACK_TIMER)");
        sendMessageDelayed(messageObtainMessage, Math.max(1000L, 5000L));
    }

    public final void LJIIL(long j) {
        if (LJIIIZ() && !this.y.isWSConnected() && !QmiHandler.hasMessages2(this.d, MessageConstant.MessageType.MESSAGE_DATA) && !QmiHandler.hasMessages2(this.d, 4104)) {
            LIZ();
            C1DHR c1dhr = this.x;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("redetermineMessageFetchStrategy, delay: ");
            sb.append(j);
            c1dhr.LIZIZ(StringBuilderCache.release(sb));
            sendEmptyMessageDelayed(4104, j);
        }
    }

    public final void LJIILL(String str) {
        if (LJIIIZ() && !this.y.isWSConnected() && !QmiHandler.hasMessages2(this.d, MessageConstant.MessageType.MESSAGE_DATA) && !QmiHandler.hasMessages2(this.d, 4104)) {
            C1DHR c1dhr = this.x;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start next fetch with rule ");
            sb.append("2");
            c1dhr.LIZIZ(StringBuilderCache.release(sb));
            long jMin = this.h;
            if (jMin <= 0) {
                jMin = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
            }
            int i = this.q;
            if (i > 0) {
                long jPow = jMin * ((long) Math.pow(2.0d, i));
                this.x.g.invoke().getClass();
                jMin = Math.min(jPow, 80000L);
            }
            sendMessageDelayed(obtainMessage(MessageConstant.MessageType.MESSAGE_DATA, "2"), jMin);
        }
    }

    public final void LJIIJ(Throwable th) throws JSONException {
        long jMin;
        C1DHR c1dhr = this.x;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onApiError: ");
        sb.append(th.getMessage());
        c1dhr.LIZIZ(StringBuilderCache.release(sb));
        this.o = false;
        this.p++;
        if (th instanceof HttpException) {
            if (((HttpException) th).getCode() == 503) {
                this.q++;
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("server_limit_count", this.q);
                this.x.monitor("bytelink_server_limit_trigger", jSONObject, jSONObject2, new JSONObject());
            } else {
                this.q = 0;
            }
        }
        this.i = -1L;
        this.j = 0L;
        this.k = 0L;
        long j = this.h;
        if (j <= 0) {
            j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        }
        int i = this.q;
        if (i > 0) {
            long jPow = j * ((long) Math.pow(2.0d, i));
            this.x.g.invoke().getClass();
            jMin = Math.min(jPow, 80000L);
        } else {
            int i2 = this.p;
            if (i2 > 3) {
                i2 = 5;
            }
            jMin = i2 * j;
        }
        LJIIL(jMin);
    }

    public final void LJIIJJI(C1DI1 c1di1) {
        List<C1603020rhx> headers;
        long jLongValue;
        long jCurrentTimeMillis;
        long size;
        SdkResponse sdkResponse = c1di1.LIZJ;
        C19867812hd c19867812hd = c1di1.LIZ;
        List<C1603020rhx> headers2 = null;
        if (c19867812hd != null) {
            headers = c19867812hd.LIZJ;
        } else {
            PayloadItem payloadItem = c1di1.LIZIZ;
            if (payloadItem != null) {
                headers = payloadItem.getHeaders();
            } else {
                headers = null;
            }
        }
        String strLIZ = C2257601DHv.LIZ(headers);
        if (strLIZ == null) {
            strLIZ = c1di1.LIZJ.cursor;
        }
        String str = "";
        if (strLIZ == null) {
            strLIZ = "";
        }
        this.g = strLIZ;
        Long l = sdkResponse.fetch_interval;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 1000;
        }
        this.h = jLongValue;
        C19867812hd c19867812hd2 = c1di1.LIZ;
        if (c19867812hd2 != null) {
            headers2 = c19867812hd2.LIZJ;
        } else {
            PayloadItem payloadItem2 = c1di1.LIZIZ;
            if (payloadItem2 != null) {
                headers2 = payloadItem2.getHeaders();
            }
        }
        Long l2 = c1di1.LIZJ.now;
        if (l2 != null) {
            jCurrentTimeMillis = l2.longValue();
        } else {
            jCurrentTimeMillis = System.currentTimeMillis();
        }
        Long lLJII = C2257601DHv.LJII(headers2);
        if (lLJII != null) {
            jCurrentTimeMillis = lLJII.longValue();
        }
        this.l = jCurrentTimeMillis;
        String strLIZ2 = c1di1.LIZ();
        if (strLIZ2 != null) {
            str = strLIZ2;
        }
        this.f = str;
        List<SdkMessage> list = sdkResponse.messages;
        long jLongValue2 = 0;
        if (list != null) {
            size = list.size();
        } else {
            size = 0;
        }
        this.j = size;
        this.k = c1di1.LIZLLL.size();
        Long l3 = sdkResponse.heartbeat_duration;
        if (l3 != null) {
            jLongValue2 = l3.longValue();
        }
        this.n = Math.max(10L, jLongValue2);
        C1DHR c1dhr = this.x;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("process common response, cursor: ");
        sb.append(this.g);
        sb.append(", internal_ext: ");
        sb.append(this.f);
        c1dhr.LIZ(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC2257401DHb
    public final void LIZJ(C1DIW whatResult) throws JSONException {
        String payloadType;
        PayloadItem payloadItem;
        String str;
        Intrinsics.checkNotNullParameter(whatResult, "whatResult");
        AbstractC2257781DIn abstractC2257781DIn = whatResult.LIZ;
        boolean z = abstractC2257781DIn instanceof C2257671DIc;
        long j = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        if (z) {
            if (abstractC2257781DIn != null) {
                AbstractC1607270roo<?, Throwable> result = whatResult.LIZIZ;
                Intrinsics.checkNotNullParameter(result, "result");
                if (result instanceof C1607250rom) {
                    C1DI1 c1di1 = (C1DI1) ((C1607250rom) result).LIZIZ;
                    C1DHR c1dhr = this.x;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDetermineMessageFetchStrategy, logId: ");
                    sb.append(C2257601DHv.LJFF(c1di1.LIZ));
                    c1dhr.LIZ(StringBuilderCache.release(sb));
                    this.o = false;
                    this.p = 0;
                    this.q = 0;
                    LJIIJJI(c1di1);
                    SdkResponse sdkResponse = c1di1.LIZJ;
                    Integer num = sdkResponse.fetch_type;
                    if (num != null && num.intValue() == 1 && !TextUtils.isEmpty(sdkResponse.push_server) && !this.y.isWSConnected()) {
                        this.x.LIZ("onDetermineMessageFetchStrategy, use ws");
                        LJI(c1di1);
                        obtainMessage(MessageConstant.MessageType.MESSAGE_CALL_BACK, sdkResponse).sendToTarget();
                    } else {
                        this.x.LIZ("onDetermineMessageFetchStrategy, use http, redetermine");
                        LJI(c1di1);
                        long j2 = this.h;
                        if (j2 > 0) {
                            j = j2;
                        }
                        LJIIL(j);
                    }
                    this.x.LIZIZ("on messages fetch from http, determine strategy: " + sdkResponse.fetch_type + ", messages: " + C2257601DHv.LJI(sdkResponse));
                    return;
                }
                if (result instanceof C1607260ron) {
                    LJIIJ(((C1607260ron) result).LIZIZ);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.live.sdk.platform.bytelink.task.ByteLinkDetermineMessageStrategy");
        }
        if (abstractC2257781DIn instanceof C2257681DId) {
            if (abstractC2257781DIn != null) {
                AbstractC1607270roo<?, Throwable> result2 = whatResult.LIZIZ;
                Intrinsics.checkNotNullParameter(result2, "result");
                if (result2 instanceof C1607250rom) {
                    C1DI1 c1di12 = (C1DI1) ((C1607250rom) result2).LIZIZ;
                    C1DHR c1dhr2 = this.x;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onApiSuccess, logId: ");
                    sb2.append(C2257601DHv.LJFF(c1di12.LIZ));
                    c1dhr2.LIZ(StringBuilderCache.release(sb2));
                    this.o = false;
                    this.p = 0;
                    this.q = 0;
                    LJIIJJI(c1di12);
                    LJI(c1di12);
                    if (this.y.LJIIIZ()) {
                        if (this.x.g.invoke().LIZLLL()) {
                            LJIILL("2");
                        }
                    } else {
                        long j3 = this.h;
                        if (j3 > 0) {
                            j = j3;
                        }
                        LJIIL(j);
                    }
                    this.x.LIZIZ("on messages fetch from http, messages: " + C2257601DHv.LJI(c1di12.LIZJ));
                    return;
                }
                if (result2 instanceof C1607260ron) {
                    LJIIJ(((C1607260ron) result2).LIZIZ);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.live.sdk.platform.bytelink.task.ByteLinkHttpFetch");
        }
        if (!(abstractC2257781DIn instanceof C2257691DIe)) {
            return;
        }
        if (abstractC2257781DIn != null) {
            AbstractC1607270roo<?, Throwable> result3 = whatResult.LIZIZ;
            Intrinsics.checkNotNullParameter(result3, "result");
            if (result3 instanceof C1607250rom) {
                C1DI1 c1di13 = (C1DI1) ((C1607250rom) result3).LIZIZ;
                this.x.LIZ("onWSPayloadDecoded");
                PayloadItem payloadItem2 = c1di13.LIZIZ;
                if (payloadItem2 != null) {
                    payloadType = payloadItem2.getPayloadType();
                } else {
                    payloadType = null;
                }
                if (Intrinsics.areEqual(payloadType, PayloadItemType.PAYLOAD_TYPE_MSG.getType())) {
                    LJIIJJI(c1di13);
                    LJI(c1di13);
                    SdkResponse sdkResponse2 = c1di13.LIZJ;
                    Boolean bool = sdkResponse2.need_ack;
                    Intrinsics.checkNotNullExpressionValue(bool, "sdkResponse.need_ack");
                    if (bool.booleanValue()) {
                        C1DHR c1dhr3 = this.x;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("need send ack: ");
                        sb3.append(c1di13.LIZ());
                        c1dhr3.LIZ(StringBuilderCache.release(sb3));
                        if (LJIIIZ() && this.y.isWSConnected() && (payloadItem = c1di13.LIZIZ) != null) {
                            c1di13.LJ.LIZLLL = System.currentTimeMillis();
                            List<C1603020rhx> listLIZIZ = c1di13.LJ.LIZIZ(null);
                            ArrayList arrayList = (ArrayList) listLIZIZ;
                            arrayList.add(new C1603020rhx("X-ByteLink-InternalExt", this.f));
                            MessagePlatform.LJIIJ.getClass();
                            Boolean boolLJIJJ = MessagePlatform.LIZLLL().LJIJJ();
                            if (boolLJIJJ != null) {
                                if (boolLJIJJ.booleanValue()) {
                                    str = ProfileManager.VERSION;
                                } else {
                                    str = "0";
                                }
                                arrayList.add(new C1603020rhx("client_status", str));
                            }
                            C1DHR c1dhr4 = this.x;
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("send ack, payload type: ");
                            sb4.append("ack");
                            sb4.append(", internal_ext: ");
                            sb4.append(this.f);
                            c1dhr4.LIZIZ(StringBuilderCache.release(sb4));
                            this.y.LJIIJJI("ack", new byte[1], listLIZIZ, payloadItem.getLogId(), payloadItem.getSeqId());
                        }
                    }
                    C1DHR c1dhr5 = this.x;
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("on messages fetch from ws, messages: ");
                    sb5.append(C2257601DHv.LJI(sdkResponse2));
                    c1dhr5.LIZIZ(StringBuilderCache.release(sb5));
                    return;
                }
                if (Intrinsics.areEqual(payloadType, PayloadItemType.PAYLOAD_TYPE_RECONNECT.getType())) {
                    LJFF("server reconnect");
                    String str2 = this.w;
                    if (str2 != null && str2.length() != 0) {
                        C1DHR c1dhr6 = this.x;
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("receive reconnect command, disconnect ws then connect ws url: ");
                        sb6.append(str2);
                        c1dhr6.LIZIZ(StringBuilderCache.release(sb6));
                        QmiHandler.removeMessages2(this.d, MessageConstant.MessageType.MESSAGE_DATA);
                        QmiHandler.removeMessages2(this.d, 4104);
                        LJ();
                        return;
                    }
                    this.x.LIZIZ("receive reconnect command, disconnect ws then redetermine");
                    LJIIL(0L);
                    return;
                }
                C1DHR c1dhr7 = this.x;
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("can not process payload type: ");
                sb7.append(payloadType);
                c1dhr7.LIZIZ(StringBuilderCache.release(sb7));
                return;
            }
            if (result3 instanceof C1607260ron) {
                E e = ((C1607260ron) result3).LIZIZ;
                C1DHR c1dhr8 = this.x;
                StringBuilder sb8 = StringBuilderCache.get();
                sb8.append("ws payload decode failed due to ");
                sb8.append(e.getMessage());
                c1dhr8.LIZIZ(StringBuilderCache.release(sb8));
                return;
            }
            throw new NoWhenBranchMatchedException();
        }
        throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.live.sdk.platform.bytelink.task.ByteLinkWSDecode");
    }

    public final void LJIILLIIL(final String tenantId, final String operation, final InterfaceC2257751DIk interfaceC2257751DIk) {
        Intrinsics.checkNotNullParameter(tenantId, "tenantId");
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (!LJIIIZ()) {
            return;
        }
        if (!this.y.isWSConnected()) {
            if (this.x.g.invoke().LIZJ()) {
                if (this.y.LJIIIZ()) {
                    if (this.x.g.invoke().LIZLLL()) {
                        LJIILL("2");
                    }
                } else {
                    LJIIL(0L);
                }
                C1DHR c1dhr = this.x;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("update publisher: ");
                sb.append(tenantId);
                sb.append(", operation: ");
                sb.append(operation);
                sb.append(", ws not connected, use http");
                c1dhr.LIZIZ(StringBuilderCache.release(sb));
                if (interfaceC2257751DIk != null) {
                    interfaceC2257751DIk.LIZIZ(false);
                    return;
                }
                return;
            }
            if (interfaceC2257751DIk == null) {
                return;
            }
            interfaceC2257751DIk.LIZIZ(true);
            return;
        }
        if (this.x.f.LIZ.isEmpty()) {
            this.x.LIZIZ("update publisher: no publisher, ignore");
            return;
        }
        final WSState wSState = this.y;
        final C1DHR c1dhr2 = this.x;
        final WSSubscribeRequestManager wSSubscribeRequestManager = this.u;
        this.x.e.LIZIZ(new AbstractC2258091DJs<Unit, Unit>(wSState, c1dhr2, wSSubscribeRequestManager, tenantId, operation, interfaceC2257751DIk) { // from class: X.1DI9
            public static final AtomicLong LJIIIIZZ = new AtomicLong(0);
            public final WSState LIZJ;
            public final C1DHR LIZLLL;
            public final WSSubscribeRequestManager LJ;
            public final String LJFF;
            public final String LJI;
            public final InterfaceC2257751DIk LJII;

            @Override // X.AbstractC2258091DJs
            public final void LIZJ(Unit params) {
                Intrinsics.checkNotNullParameter(params, "params");
                long jIncrementAndGet = LJIIIIZZ.incrementAndGet();
                UpdateTenantPublishersRequest.Builder builder = new UpdateTenantPublishersRequest.Builder();
                builder.trigger_time_ms(Long.valueOf(System.currentTimeMillis()));
                builder.trigger_tenant_id(this.LJFF);
                builder.update_by_operation(this.LJI);
                C20352314da c20352314da = this.LIZLLL.f;
                String tenantId2 = this.LJFF;
                c20352314da.getClass();
                Intrinsics.checkNotNullParameter(tenantId2, "tenantId");
                builder.trigger_tenant_publishers(c20352314da.LIZ.get(tenantId2));
                UpdateTenantPublishersRequest updateTenantPublishersRequestBuild = builder.build();
                PayloadItem payloadItem = new PayloadItem(9999, 1, "subscribe", "pb", updateTenantPublishersRequestBuild.encode(), new ArrayList(), jIncrementAndGet, jIncrementAndGet);
                this.LIZJ.LJIIJ(payloadItem);
                this.LJ.LIZ(new C1DIK(payloadItem, this.LJII));
                C1DHR c1dhr3 = this.LIZLLL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("WSPublish:");
                sb2.append(this.LJI);
                String shortInfo = StringBuilderCache.release(sb2);
                c1dhr3.getClass();
                Intrinsics.checkNotNullParameter(shortInfo, "shortInfo");
                LIZIZ(new C1607250rom(Unit.INSTANCE));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(new C1DIX<Unit>() { // from class: X.1DIf
                });
                Intrinsics.checkNotNullParameter(wSState, "wsState");
                Intrinsics.checkNotNullParameter(c1dhr2, "bytelinkContext");
                Intrinsics.checkNotNullParameter(wSSubscribeRequestManager, "subscribeRequestManager");
                Intrinsics.checkNotNullParameter(tenantId, "tenantId");
                Intrinsics.checkNotNullParameter(operation, "operation");
                this.LIZJ = wSState;
                this.LIZLLL = c1dhr2;
                this.LJ = wSSubscribeRequestManager;
                this.LJFF = tenantId;
                this.LJI = operation;
                this.LJII = interfaceC2257751DIk;
            }
        }, Unit.INSTANCE, this.r);
        C1DHR c1dhr3 = this.x;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("update publisher: ");
        sb2.append(tenantId);
        sb2.append(", operation: ");
        sb2.append(operation);
        sb2.append(", ws connected, use ws");
        c1dhr3.LIZIZ(StringBuilderCache.release(sb2));
        LJIILIIL();
    }

    public ByteLinkMessageProvider(String defaultHttpUrl, String defaultWsUrl, C1DHR bytelinkContext, WSState wsState) {
        Intrinsics.checkNotNullParameter(defaultHttpUrl, "defaultHttpUrl");
        Intrinsics.checkNotNullParameter(defaultWsUrl, "defaultWsUrl");
        Intrinsics.checkNotNullParameter(bytelinkContext, "bytelinkContext");
        Intrinsics.checkNotNullParameter(wsState, "wsState");
        this.v = defaultHttpUrl;
        this.w = defaultWsUrl;
        this.x = bytelinkContext;
        this.y = wsState;
        this.a = new C19867612hb();
        this.b = new C938850aQi();
        this.c = new C1DH2(new ALambdaS932S0100000_48(this, 508));
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1DI6
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                final ByteLinkMessageProvider byteLinkMessageProvider = this.r;
                byteLinkMessageProvider.getClass();
                switch (msg.what) {
                    case MessageConstant.MessageType.MESSAGE_DATA /* 4103 */:
                        Object obj = msg.obj;
                        if (obj != null) {
                            String str = (String) obj;
                            if (!byteLinkMessageProvider.LJIIIZ() || byteLinkMessageProvider.o || byteLinkMessageProvider.y.isWSConnected()) {
                                return;
                            }
                            C1DHR c1dhr = byteLinkMessageProvider.x;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("fetch message with rule ");
                            sb.append(str);
                            sb.append(", cursor: ");
                            sb.append(byteLinkMessageProvider.g);
                            c1dhr.LIZIZ(StringBuilderCache.release(sb));
                            HashMap map = new HashMap();
                            map.putAll(ByteLinkMessageProvider.LJIIIIZZ());
                            map.put("fetch_rule", str);
                            map.putAll(byteLinkMessageProvider.LJII());
                            HashMap map2 = new HashMap();
                            map2.put("X-ByteLink-Cursor", byteLinkMessageProvider.g);
                            if (byteLinkMessageProvider.f.length() > 0) {
                                map2.put("X-ByteLink-InternalExt", byteLinkMessageProvider.f);
                            }
                            C12Z7 c12z7 = new C12Z7();
                            String str2 = byteLinkMessageProvider.v;
                            C12Z6 c12z6 = c12z7.LIZ;
                            c12z6.LIZIZ = str2;
                            c12z6.LIZLLL = map;
                            c12z6.LJI = "application/x-protobuf";
                            c12z6.LJFF = new C12Z8() { // from class: X.1DIG
                                @Override // X.C12Z8
                                public final byte[] encode() {
                                    return byteLinkMessageProvider.x.f.LIZ().encode();
                                }
                            };
                            c12z6.LIZJ = map2;
                            C12Z6 httpRequest = c12z7.LIZ();
                            byteLinkMessageProvider.f14184m = System.currentTimeMillis();
                            byteLinkMessageProvider.o = true;
                            AbstractC2258091DJs<C12Z6, C1DI1> abstractC2258091DJs = new AbstractC2258091DJs<C12Z6, C1DI1>(C2257681DId.LIZ, byteLinkMessageProvider.a, byteLinkMessageProvider.b, byteLinkMessageProvider.x) { // from class: X.1DHs
                                public final InterfaceC19868012hf LIZJ;
                                public final InterfaceC938860aQj LIZLLL;
                                public final C1DHR LJ;

                                /* JADX WARN: Multi-variable type inference failed */
                                @Override // X.AbstractC2258091DJs
                                public final void LIZJ(C12Z6 c12z62) throws Throwable {
                                    AbstractC1607270roo abstractC1607270rooLIZ;
                                    AbstractC1607270roo abstractC1607270rooLIZ2;
                                    long jCurrentTimeMillis;
                                    InterfaceC938860aQj interfaceC938860aQj;
                                    String str3;
                                    byte[] byteArray;
                                    Object objLIZ;
                                    C12Z6 params = c12z62;
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    AbstractC1607270roo<C19867812hd, Exception> abstractC1607270rooLIZ3 = this.LIZJ.LIZ(params);
                                    try {
                                        if (abstractC1607270rooLIZ3 instanceof C1607250rom) {
                                            C19867812hd c19867812hd = (C19867812hd) ((C1607250rom) abstractC1607270rooLIZ3).LIZIZ;
                                            if (c19867812hd.LIZ()) {
                                                abstractC1607270rooLIZ = new C1607250rom(TuplesKt.to(c19867812hd, SdkResponse.ADAPTER.decode(c19867812hd.LIZLLL)));
                                            } else {
                                                abstractC1607270rooLIZ = C19865812hJ.LIZ(new HttpException(c19867812hd.LIZ, C2257601DHv.LJFF(c19867812hd)));
                                            }
                                        } else if (abstractC1607270rooLIZ3 instanceof C1607260ron) {
                                            abstractC1607270rooLIZ = new C1607260ron(((C1607260ron) abstractC1607270rooLIZ3).LIZIZ);
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } catch (Throwable th) {
                                        CatcherTrace.reportThrowable(th, "c.s.u.l.sd.pla.bytelink.ta.ByteLinkHttpFetchTask", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                                        if (th instanceof Exception) {
                                            abstractC1607270rooLIZ = C19865812hJ.LIZ(th);
                                        } else {
                                            throw th;
                                        }
                                    }
                                    try {
                                    } catch (Throwable th2) {
                                        th = th2;
                                    }
                                    try {
                                        if (abstractC1607270rooLIZ instanceof C1607250rom) {
                                            Pair pair = (Pair) ((C1607250rom) abstractC1607270rooLIZ).LIZIZ;
                                            long jCurrentTimeMillis3 = System.currentTimeMillis();
                                            C19867812hd c19867812hd2 = (C19867812hd) pair.getFirst();
                                            SdkResponse sdkResponse = (SdkResponse) pair.getSecond();
                                            ArrayList arrayList = new ArrayList();
                                            List<SdkMessage> list = sdkResponse.messages;
                                            if (list != null && !list.isEmpty()) {
                                                long jCurrentTimeMillis4 = System.currentTimeMillis();
                                                List<SdkMessage> list2 = sdkResponse.messages;
                                                Intrinsics.checkNotNullExpressionValue(list2, "response.messages");
                                                for (SdkMessage sdkMessage : list2) {
                                                    Long l = sdkResponse.now;
                                                    if (l != null) {
                                                        jCurrentTimeMillis = l.longValue();
                                                    } else {
                                                        jCurrentTimeMillis = System.currentTimeMillis();
                                                    }
                                                    Long lLJII = C2257601DHv.LJII(c19867812hd2.LIZJ);
                                                    if (lLJII != null) {
                                                        jCurrentTimeMillis = lLJII.longValue();
                                                    }
                                                    sdkMessage.timestamp = jCurrentTimeMillis;
                                                    sdkMessage.fromHttp = true;
                                                    if (sdkMessage.payload != null) {
                                                        try {
                                                            interfaceC938860aQj = this.LIZLLL;
                                                            str3 = sdkMessage.method;
                                                            Intrinsics.checkNotNullExpressionValue(str3, "sdkMessage.method");
                                                            byteArray = sdkMessage.payload.toByteArray();
                                                        } catch (Exception e) {
                                                            e = e;
                                                        }
                                                        try {
                                                            Intrinsics.checkNotNullExpressionValue(byteArray, "sdkMessage.payload.toByteArray()");
                                                            objLIZ = interfaceC938860aQj.LIZ(str3, byteArray);
                                                        } catch (Exception e2) {
                                                            e = e2;
                                                            CatcherTrace.reportThrowable(e, "c.s.u.l.sd.pla.bytelink.ta.ByteLinkHttpFetchTask", "exe", "java/lang/Exception", ProfileManager.VERSION);
                                                            C1DHR c1dhr2 = this.LJ;
                                                            String.valueOf(sdkMessage.msg_id.longValue());
                                                            c1dhr2.getClass();
                                                        }
                                                        if (objLIZ != null) {
                                                            if (objLIZ instanceof IMessage) {
                                                                ((IMessage) objLIZ).setMessageMethod(sdkMessage.method);
                                                                ((IMessage) objLIZ).setHttpSendTime(jCurrentTimeMillis2);
                                                                ((IMessage) objLIZ).setReceiveTime(jCurrentTimeMillis3);
                                                            }
                                                            if (objLIZ instanceof IWRDSSupportMessage) {
                                                                Boolean bool = sdkMessage.need_wrds_store;
                                                                Intrinsics.checkNotNullExpressionValue(bool, "sdkMessage.need_wrds_store");
                                                                ((IWRDSSupportMessage) objLIZ).setWRDSMessage(bool.booleanValue());
                                                                Long l2 = sdkMessage.wrds_version;
                                                                Intrinsics.checkNotNullExpressionValue(l2, "sdkMessage.wrds_version");
                                                                ((IWRDSSupportMessage) objLIZ).setWRDSVersion(l2.longValue());
                                                                ((IWRDSSupportMessage) objLIZ).setWRDSSubKey(sdkMessage.wrds_sub_key);
                                                            }
                                                            arrayList.add(new C1DHG(sdkMessage, objLIZ));
                                                        } else {
                                                            C1DHR c1dhr22 = this.LJ;
                                                            String.valueOf(sdkMessage.msg_id.longValue());
                                                            c1dhr22.getClass();
                                                        }
                                                    }
                                                }
                                                long jCurrentTimeMillis5 = System.currentTimeMillis();
                                                Iterator it = arrayList.iterator();
                                                while (it.hasNext()) {
                                                    C1DHG c1dhg = (C1DHG) it.next();
                                                    Object obj2 = c1dhg.LIZIZ;
                                                    if (obj2 instanceof IMessage) {
                                                        ((IMessage) obj2).setDecodeStartTime(jCurrentTimeMillis4);
                                                        ((IMessage) c1dhg.LIZIZ).setDecodeEndTime(jCurrentTimeMillis5);
                                                    }
                                                }
                                            }
                                            C1DI1 c1di1 = new C1DI1(sdkResponse, arrayList, new C2257341DGv());
                                            c1di1.LIZ = c19867812hd2;
                                            abstractC1607270rooLIZ2 = new C1607250rom(c1di1);
                                        } else if (abstractC1607270rooLIZ instanceof C1607260ron) {
                                            abstractC1607270rooLIZ2 = new C1607260ron(((C1607260ron) abstractC1607270rooLIZ).LIZIZ);
                                        } else {
                                            throw new NoWhenBranchMatchedException();
                                        }
                                    } catch (Throwable th3) {
                                        th = th3;
                                        CatcherTrace.reportThrowable(th, "c.s.u.l.sd.pla.bytelink.ta.ByteLinkHttpFetchTask", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                                        if (th instanceof Exception) {
                                            abstractC1607270rooLIZ2 = C19865812hJ.LIZ(th);
                                            LIZIZ(abstractC1607270rooLIZ2);
                                        }
                                        throw th;
                                    }
                                    LIZIZ(abstractC1607270rooLIZ2);
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(id);
                                    Intrinsics.checkNotNullParameter(id, "id");
                                    Intrinsics.checkNotNullParameter(httpClient, "httpClient");
                                    Intrinsics.checkNotNullParameter(pbDecoder, "pbDecoder");
                                    Intrinsics.checkNotNullParameter(byteLinkContext, "byteLinkContext");
                                    this.LIZJ = httpClient;
                                    this.LIZLLL = pbDecoder;
                                    this.LJ = byteLinkContext;
                                }
                            };
                            C1DKW c1dkw = byteLinkMessageProvider.x.e;
                            Intrinsics.checkNotNullExpressionValue(httpRequest, "httpRequest");
                            c1dkw.LIZIZ(abstractC2258091DJs, httpRequest, byteLinkMessageProvider.r);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    case 4104:
                        if (!byteLinkMessageProvider.LJIIIZ() || byteLinkMessageProvider.o || byteLinkMessageProvider.y.isWSConnected()) {
                            return;
                        }
                        C1DHR c1dhr2 = byteLinkMessageProvider.x;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("determine message fetch strategy, cursor: ");
                        sb2.append(byteLinkMessageProvider.g);
                        c1dhr2.LIZIZ(StringBuilderCache.release(sb2));
                        HashMap map3 = new HashMap();
                        map3.putAll(ByteLinkMessageProvider.LJIIIIZZ());
                        map3.put("fetch_rule", ProfileManager.VERSION);
                        map3.putAll(byteLinkMessageProvider.LJII());
                        HashMap map4 = new HashMap();
                        map4.put("X-ByteLink-Cursor", byteLinkMessageProvider.g);
                        if (byteLinkMessageProvider.f.length() > 0) {
                            map4.put("X-ByteLink-InternalExt", byteLinkMessageProvider.f);
                        }
                        C12Z7 c12z72 = new C12Z7();
                        String str3 = byteLinkMessageProvider.v;
                        C12Z6 c12z62 = c12z72.LIZ;
                        c12z62.LIZIZ = str3;
                        c12z62.LIZLLL = map3;
                        c12z62.LJFF = new C12Z8() { // from class: X.1DIF
                            @Override // X.C12Z8
                            public final byte[] encode() {
                                return byteLinkMessageProvider.x.f.LIZ().encode();
                            }
                        };
                        c12z62.LJI = "application/x-protobuf";
                        c12z62.LIZJ = map4;
                        C12Z6 httpRequest2 = c12z72.LIZ();
                        byteLinkMessageProvider.f14184m = System.currentTimeMillis();
                        byteLinkMessageProvider.o = true;
                        AbstractC2258091DJs<C12Z6, C1DI1> abstractC2258091DJs2 = new AbstractC2258091DJs<C12Z6, C1DI1>(C2257671DIc.LIZ, byteLinkMessageProvider.a, byteLinkMessageProvider.b, byteLinkMessageProvider.x) { // from class: X.1DHs
                            public final InterfaceC19868012hf LIZJ;
                            public final InterfaceC938860aQj LIZLLL;
                            public final C1DHR LJ;

                            /* JADX WARN: Multi-variable type inference failed */
                            @Override // X.AbstractC2258091DJs
                            public final void LIZJ(C12Z6 c12z622) throws Throwable {
                                AbstractC1607270roo abstractC1607270rooLIZ;
                                AbstractC1607270roo abstractC1607270rooLIZ2;
                                long jCurrentTimeMillis;
                                InterfaceC938860aQj interfaceC938860aQj;
                                String str32;
                                byte[] byteArray;
                                Object objLIZ;
                                C12Z6 params = c12z622;
                                Intrinsics.checkNotNullParameter(params, "params");
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                AbstractC1607270roo<C19867812hd, Exception> abstractC1607270rooLIZ3 = this.LIZJ.LIZ(params);
                                try {
                                    if (abstractC1607270rooLIZ3 instanceof C1607250rom) {
                                        C19867812hd c19867812hd = (C19867812hd) ((C1607250rom) abstractC1607270rooLIZ3).LIZIZ;
                                        if (c19867812hd.LIZ()) {
                                            abstractC1607270rooLIZ = new C1607250rom(TuplesKt.to(c19867812hd, SdkResponse.ADAPTER.decode(c19867812hd.LIZLLL)));
                                        } else {
                                            abstractC1607270rooLIZ = C19865812hJ.LIZ(new HttpException(c19867812hd.LIZ, C2257601DHv.LJFF(c19867812hd)));
                                        }
                                    } else if (abstractC1607270rooLIZ3 instanceof C1607260ron) {
                                        abstractC1607270rooLIZ = new C1607260ron(((C1607260ron) abstractC1607270rooLIZ3).LIZIZ);
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.s.u.l.sd.pla.bytelink.ta.ByteLinkHttpFetchTask", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                                    if (th instanceof Exception) {
                                        abstractC1607270rooLIZ = C19865812hJ.LIZ(th);
                                    } else {
                                        throw th;
                                    }
                                }
                                try {
                                } catch (Throwable th2) {
                                    th = th2;
                                }
                                try {
                                    if (abstractC1607270rooLIZ instanceof C1607250rom) {
                                        Pair pair = (Pair) ((C1607250rom) abstractC1607270rooLIZ).LIZIZ;
                                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                                        C19867812hd c19867812hd2 = (C19867812hd) pair.getFirst();
                                        SdkResponse sdkResponse = (SdkResponse) pair.getSecond();
                                        ArrayList arrayList = new ArrayList();
                                        List<SdkMessage> list = sdkResponse.messages;
                                        if (list != null && !list.isEmpty()) {
                                            long jCurrentTimeMillis4 = System.currentTimeMillis();
                                            List<SdkMessage> list2 = sdkResponse.messages;
                                            Intrinsics.checkNotNullExpressionValue(list2, "response.messages");
                                            for (SdkMessage sdkMessage : list2) {
                                                Long l = sdkResponse.now;
                                                if (l != null) {
                                                    jCurrentTimeMillis = l.longValue();
                                                } else {
                                                    jCurrentTimeMillis = System.currentTimeMillis();
                                                }
                                                Long lLJII = C2257601DHv.LJII(c19867812hd2.LIZJ);
                                                if (lLJII != null) {
                                                    jCurrentTimeMillis = lLJII.longValue();
                                                }
                                                sdkMessage.timestamp = jCurrentTimeMillis;
                                                sdkMessage.fromHttp = true;
                                                if (sdkMessage.payload != null) {
                                                    try {
                                                        interfaceC938860aQj = this.LIZLLL;
                                                        str32 = sdkMessage.method;
                                                        Intrinsics.checkNotNullExpressionValue(str32, "sdkMessage.method");
                                                        byteArray = sdkMessage.payload.toByteArray();
                                                    } catch (Exception e) {
                                                        e = e;
                                                    }
                                                    try {
                                                        Intrinsics.checkNotNullExpressionValue(byteArray, "sdkMessage.payload.toByteArray()");
                                                        objLIZ = interfaceC938860aQj.LIZ(str32, byteArray);
                                                    } catch (Exception e2) {
                                                        e = e2;
                                                        CatcherTrace.reportThrowable(e, "c.s.u.l.sd.pla.bytelink.ta.ByteLinkHttpFetchTask", "exe", "java/lang/Exception", ProfileManager.VERSION);
                                                        C1DHR c1dhr22 = this.LJ;
                                                        String.valueOf(sdkMessage.msg_id.longValue());
                                                        c1dhr22.getClass();
                                                    }
                                                    if (objLIZ != null) {
                                                        if (objLIZ instanceof IMessage) {
                                                            ((IMessage) objLIZ).setMessageMethod(sdkMessage.method);
                                                            ((IMessage) objLIZ).setHttpSendTime(jCurrentTimeMillis2);
                                                            ((IMessage) objLIZ).setReceiveTime(jCurrentTimeMillis3);
                                                        }
                                                        if (objLIZ instanceof IWRDSSupportMessage) {
                                                            Boolean bool = sdkMessage.need_wrds_store;
                                                            Intrinsics.checkNotNullExpressionValue(bool, "sdkMessage.need_wrds_store");
                                                            ((IWRDSSupportMessage) objLIZ).setWRDSMessage(bool.booleanValue());
                                                            Long l2 = sdkMessage.wrds_version;
                                                            Intrinsics.checkNotNullExpressionValue(l2, "sdkMessage.wrds_version");
                                                            ((IWRDSSupportMessage) objLIZ).setWRDSVersion(l2.longValue());
                                                            ((IWRDSSupportMessage) objLIZ).setWRDSSubKey(sdkMessage.wrds_sub_key);
                                                        }
                                                        arrayList.add(new C1DHG(sdkMessage, objLIZ));
                                                    } else {
                                                        C1DHR c1dhr222 = this.LJ;
                                                        String.valueOf(sdkMessage.msg_id.longValue());
                                                        c1dhr222.getClass();
                                                    }
                                                }
                                            }
                                            long jCurrentTimeMillis5 = System.currentTimeMillis();
                                            Iterator it = arrayList.iterator();
                                            while (it.hasNext()) {
                                                C1DHG c1dhg = (C1DHG) it.next();
                                                Object obj2 = c1dhg.LIZIZ;
                                                if (obj2 instanceof IMessage) {
                                                    ((IMessage) obj2).setDecodeStartTime(jCurrentTimeMillis4);
                                                    ((IMessage) c1dhg.LIZIZ).setDecodeEndTime(jCurrentTimeMillis5);
                                                }
                                            }
                                        }
                                        C1DI1 c1di1 = new C1DI1(sdkResponse, arrayList, new C2257341DGv());
                                        c1di1.LIZ = c19867812hd2;
                                        abstractC1607270rooLIZ2 = new C1607250rom(c1di1);
                                    } else if (abstractC1607270rooLIZ instanceof C1607260ron) {
                                        abstractC1607270rooLIZ2 = new C1607260ron(((C1607260ron) abstractC1607270rooLIZ).LIZIZ);
                                    } else {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                } catch (Throwable th3) {
                                    th = th3;
                                    CatcherTrace.reportThrowable(th, "c.s.u.l.sd.pla.bytelink.ta.ByteLinkHttpFetchTask", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                                    if (th instanceof Exception) {
                                        abstractC1607270rooLIZ2 = C19865812hJ.LIZ(th);
                                        LIZIZ(abstractC1607270rooLIZ2);
                                    }
                                    throw th;
                                }
                                LIZIZ(abstractC1607270rooLIZ2);
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(id);
                                Intrinsics.checkNotNullParameter(id, "id");
                                Intrinsics.checkNotNullParameter(httpClient, "httpClient");
                                Intrinsics.checkNotNullParameter(pbDecoder, "pbDecoder");
                                Intrinsics.checkNotNullParameter(byteLinkContext, "byteLinkContext");
                                this.LIZJ = httpClient;
                                this.LIZLLL = pbDecoder;
                                this.LJ = byteLinkContext;
                            }
                        };
                        C1DKW c1dkw2 = byteLinkMessageProvider.x.e;
                        Intrinsics.checkNotNullExpressionValue(httpRequest2, "httpRequest");
                        c1dkw2.LIZIZ(abstractC2258091DJs2, httpRequest2, byteLinkMessageProvider.r);
                        return;
                    case MessageConstant.MessageType.MESSAGE_CALL_BACK /* 4105 */:
                        Object obj2 = msg.obj;
                        if (obj2 != null) {
                            SdkResponse sdkResponse = (SdkResponse) obj2;
                            String str4 = sdkResponse.push_server;
                            Intrinsics.checkNotNullExpressionValue(str4, "response.push_server");
                            String str5 = sdkResponse.push_server_v2;
                            if (!byteLinkMessageProvider.LJIIIZ()) {
                                return;
                            }
                            C1DHR c1dhr3 = byteLinkMessageProvider.x;
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("connect ws, url: ");
                            sb3.append(str4);
                            c1dhr3.LIZIZ(StringBuilderCache.release(sb3));
                            HashMap map5 = new HashMap();
                            map5.putAll(byteLinkMessageProvider.c.LIZIZ());
                            map5.putAll(byteLinkMessageProvider.LJII());
                            map5.putAll(ByteLinkMessageProvider.LJIIIIZZ());
                            HashMap map6 = new HashMap();
                            map6.put("X-ByteLink-Cursor", byteLinkMessageProvider.g);
                            if (byteLinkMessageProvider.f.length() > 0) {
                                map6.put("X-ByteLink-InternalExt", byteLinkMessageProvider.f);
                            }
                            try {
                                byteLinkMessageProvider.y.LJII(str4, map5, map6, new C1DI7(byteLinkMessageProvider), str5);
                                byteLinkMessageProvider.LJIILJJIL(5000L);
                                if (!byteLinkMessageProvider.x.g.invoke().LIZLLL()) {
                                    return;
                                }
                                byteLinkMessageProvider.LJIILL("2");
                                return;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.u.l.sd.pla.bytelink.ByteLinkMessageProvider", "connectWS", "java/lang/Exception", ProfileManager.VERSION);
                                C1DHR c1dhr4 = byteLinkMessageProvider.x;
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("connect ws failed, e: ");
                                sb4.append(e.getMessage());
                                c1dhr4.LIZIZ(StringBuilderCache.release(sb4));
                                byteLinkMessageProvider.x.LIZIZ("fallback to determine message fetch strategy");
                                byteLinkMessageProvider.LJIIL(0L);
                                return;
                            }
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.live.sdk.msg.data.SdkResponse");
                    case MessageConstant.MessageType.MESSAGE_SMS_DATA /* 4106 */:
                        Object obj3 = msg.obj;
                        if (obj3 != null) {
                            byteLinkMessageProvider.LJFF((String) obj3);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                    case 4107:
                        Object obj4 = msg.obj;
                        if (obj4 != null) {
                            byteLinkMessageProvider.x.e.LIZIZ(new AbstractC2258091DJs<PayloadItem, C1DI1>(byteLinkMessageProvider.b, byteLinkMessageProvider.c, byteLinkMessageProvider.x) { // from class: X.1DHq
                                public final InterfaceC938860aQj LIZJ;
                                public final C1DH4 LIZLLL;
                                public final C1DHR LJ;

                                @Override // X.AbstractC2258091DJs
                                public final void LIZJ(PayloadItem payloadItem) {
                                    long jCurrentTimeMillis;
                                    Object objLIZ;
                                    PayloadItem params = payloadItem;
                                    Intrinsics.checkNotNullParameter(params, "params");
                                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                                    SdkResponse sdkResponseDecode = SdkResponse.ADAPTER.decode(this.LIZLLL.LIZ(params));
                                    C2257341DGv c2257341DGv = new C2257341DGv();
                                    ArrayList arrayList = new ArrayList();
                                    List<SdkMessage> list = sdkResponseDecode.messages;
                                    boolean z = false;
                                    if (list != null && !list.isEmpty()) {
                                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                                        c2257341DGv.LJ = sdkResponseDecode.messages.size();
                                        List<SdkMessage> list2 = sdkResponseDecode.messages;
                                        Intrinsics.checkNotNullExpressionValue(list2, "response.messages");
                                        for (SdkMessage sdkMessage : list2) {
                                            Long l = sdkResponseDecode.now;
                                            if (l != null) {
                                                jCurrentTimeMillis = l.longValue();
                                            } else {
                                                jCurrentTimeMillis = System.currentTimeMillis();
                                            }
                                            Long lLJII = C2257601DHv.LJII(params.getHeaders());
                                            if (lLJII != null) {
                                                jCurrentTimeMillis = lLJII.longValue();
                                            }
                                            sdkMessage.timestamp = jCurrentTimeMillis;
                                            sdkMessage.fromHttp = z;
                                            try {
                                                InterfaceC938860aQj interfaceC938860aQj = this.LIZJ;
                                                String str6 = sdkMessage.method;
                                                Intrinsics.checkNotNullExpressionValue(str6, "sdkMessage.method");
                                                byte[] byteArray = sdkMessage.payload.toByteArray();
                                                Intrinsics.checkNotNullExpressionValue(byteArray, "sdkMessage.payload.toByteArray()");
                                                objLIZ = interfaceC938860aQj.LIZ(str6, byteArray);
                                            } catch (Throwable th) {
                                                CatcherTrace.reportThrowable(th, "c.s.u.l.sd.pla.bytelink.ta.ByteLinkWSPayloadItemDecodeTask", "exe", "java/lang/Throwable", ProfileManager.VERSION);
                                                objLIZ = null;
                                            }
                                            if (objLIZ == null) {
                                                c2257341DGv.LIZ(sdkMessage.msg_id);
                                                C1DHR c1dhr5 = this.LJ;
                                                String.valueOf(sdkMessage.msg_id.longValue());
                                                c1dhr5.getClass();
                                            } else {
                                                if (objLIZ instanceof IMessage) {
                                                    IMessage iMessage = (IMessage) objLIZ;
                                                    iMessage.setMessageMethod(sdkMessage.method);
                                                    iMessage.setReceiveTime(params.receiveTime);
                                                }
                                                if (objLIZ instanceof IWRDSSupportMessage) {
                                                    IWRDSSupportMessage iWRDSSupportMessage = (IWRDSSupportMessage) objLIZ;
                                                    Boolean bool = sdkMessage.need_wrds_store;
                                                    Intrinsics.checkNotNullExpressionValue(bool, "sdkMessage.need_wrds_store");
                                                    iWRDSSupportMessage.setWRDSMessage(bool.booleanValue());
                                                    Long l2 = sdkMessage.wrds_version;
                                                    Intrinsics.checkNotNullExpressionValue(l2, "sdkMessage.wrds_version");
                                                    iWRDSSupportMessage.setWRDSVersion(l2.longValue());
                                                    iWRDSSupportMessage.setWRDSSubKey(sdkMessage.wrds_sub_key);
                                                }
                                                arrayList.add(new C1DHG(sdkMessage, objLIZ));
                                            }
                                            this.LJ.LIZ("message[" + sdkMessage.method + "] decoded: " + objLIZ);
                                            z = false;
                                        }
                                        long jCurrentTimeMillis4 = System.currentTimeMillis();
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            C1DHG c1dhg = (C1DHG) it.next();
                                            Object obj5 = c1dhg.LIZIZ;
                                            if (obj5 instanceof IMessage) {
                                                ((IMessage) obj5).setDecodeStartTime(jCurrentTimeMillis3);
                                                ((IMessage) c1dhg.LIZIZ).setDecodeEndTime(jCurrentTimeMillis4);
                                            }
                                        }
                                    }
                                    c2257341DGv.LIZ = params.receiveTime;
                                    c2257341DGv.LIZIZ = jCurrentTimeMillis2;
                                    c2257341DGv.LIZJ = System.currentTimeMillis();
                                    C1DI1 c1di1 = new C1DI1(sdkResponseDecode, arrayList, c2257341DGv);
                                    c1di1.LIZIZ = params;
                                    LIZIZ(new C1607250rom(c1di1));
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(C2257691DIe.LIZ);
                                    Intrinsics.checkNotNullParameter(pbDecoder, "pbDecoder");
                                    Intrinsics.checkNotNullParameter(wsPayloadCompressStrategy, "wsPayloadCompressStrategy");
                                    Intrinsics.checkNotNullParameter(byteLinkContext, "byteLinkContext");
                                    this.LIZJ = pbDecoder;
                                    this.LIZLLL = wsPayloadCompressStrategy;
                                    this.LJ = byteLinkContext;
                                }
                            }, obj4, byteLinkMessageProvider.r);
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.live.sdk.message.data.PayloadItem");
                    case MessageConstant.MessageType.MESSAGE_REVOKE /* 4108 */:
                        if (!byteLinkMessageProvider.LJIIIZ() || !byteLinkMessageProvider.y.isWSConnected()) {
                            return;
                        }
                        HeartbeatPacket heartbeatPacketBuild = new HeartbeatPacket.Builder().build();
                        long jIncrementAndGet = byteLinkMessageProvider.s.incrementAndGet();
                        byteLinkMessageProvider.y.LJIIJ(new PayloadItem(9999, 1, PayloadItemType.PAYLOAD_TYPE_HEARTBEAT.getType(), "none", heartbeatPacketBuild.encode(), new ArrayList(), jIncrementAndGet, jIncrementAndGet));
                        C1DHR c1dhr5 = byteLinkMessageProvider.x;
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("send heartbeat packet, seqId: ");
                        sb5.append(jIncrementAndGet);
                        c1dhr5.LIZIZ(StringBuilderCache.release(sb5));
                        byteLinkMessageProvider.LJIILIIL();
                        return;
                    case 4109:
                    case 4110:
                    default:
                        return;
                    case 4111:
                        if (byteLinkMessageProvider.y.LJIIIZ()) {
                            byteLinkMessageProvider.LJFF("ws connect timeout");
                        }
                        byteLinkMessageProvider.LJIIL(0L);
                        return;
                    case 4112:
                        byteLinkMessageProvider.LJ();
                        return;
                    case 4113:
                        Object obj5 = msg.obj;
                        if (obj5 != null) {
                            PayloadItem payloadItem = (PayloadItem) obj5;
                            String strLIZ = C2257601DHv.LIZ(payloadItem.getHeaders());
                            if (strLIZ != null && strLIZ.length() > 0) {
                                byteLinkMessageProvider.g = strLIZ;
                            }
                            String strLIZIZ = C2257601DHv.LIZIZ(payloadItem.getHeaders());
                            if (strLIZIZ != null && strLIZIZ.length() > 0) {
                                byteLinkMessageProvider.f = strLIZIZ;
                            }
                            C1DHR c1dhr6 = byteLinkMessageProvider.x;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("update cursor and internal_ext from ws payload, cursor: ");
                            sb6.append(byteLinkMessageProvider.g);
                            sb6.append(", internal_ext: ");
                            sb6.append(byteLinkMessageProvider.f);
                            c1dhr6.LIZ(StringBuilderCache.release(sb6));
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type com.ss.ugc.live.sdk.message.data.PayloadItem");
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ByteLinkMessageProvider_<init>");
        this.d = (C1DI6) transmitHandler;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler2 = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper2) { // from class: X.0wAw
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                ByteLinkMessageProvider byteLinkMessageProvider = this.r;
                byteLinkMessageProvider.getClass();
                int i = msg.what;
                if (i != 4101) {
                    if (i == 4102) {
                        Object obj = msg.obj;
                        if (obj != null) {
                            if (((Boolean) obj).booleanValue()) {
                                byteLinkMessageProvider.g = "0";
                                byteLinkMessageProvider.f = "";
                            }
                            QmiHandler.removeCallbacksAndMessages2(byteLinkMessageProvider.d, null);
                            byteLinkMessageProvider.d.sendMessage(byteLinkMessageProvider.d.obtainMessage(MessageConstant.MessageType.MESSAGE_SMS_DATA, "pause"));
                            return;
                        }
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                    }
                    return;
                }
                System.currentTimeMillis();
                byteLinkMessageProvider.d.obtainMessage(4112).sendToTarget();
            }
        };
        QmiHandler.setName2(transmitHandler2, "ByteLinkMessageProvider_<init>");
        this.e = (HandlerC1774750wAw) transmitHandler2;
        this.f = "";
        this.g = "";
        this.h = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.n = 30L;
        this.r = new C1DHS(this);
        this.s = new AtomicLong(0L);
        this.f14185t = new WeakContainer<>();
        this.u = new WSSubscribeRequestManager();
    }
}
