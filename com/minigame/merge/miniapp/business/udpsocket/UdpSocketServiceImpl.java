package com.minigame.merge.miniapp.business.udpsocket;

import X.C21560619Jh;
import X.C21560719Ji;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeShareContextService;
import com.bytedance.minigame.merge.appbase.cpapi.contextservice.intercept.BridgeType;
import com.bytedance.minigame.merge.appbase.service.protocol.udpsocket.UdpSocketService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet6Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS103S1300000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;

/* loaded from: classes40.dex */
public final class UdpSocketServiceImpl extends UdpSocketService {
    public static final C21560719Ji Companion = new Object() { // from class: X.19Ji
    };
    public final Set<String> isConnectSet;
    public final Map<String, DatagramSocket> socketMap;

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.udpsocket.UdpSocketService
    public String create() {
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "randomUUID().toString()");
        return string;
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        BdpLogger.i("UdpSocketService", "clear socket because minigame exit");
        for (DatagramSocket datagramSocket : this.socketMap.values()) {
            datagramSocket.disconnect();
            datagramSocket.close();
        }
        this.socketMap.clear();
        this.isConnectSet.clear();
    }

    public final boolean isIPv6(InetAddress inetAddress) {
        return inetAddress instanceof Inet6Address;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UdpSocketServiceImpl(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.socketMap = new LinkedHashMap();
        this.isConnectSet = new LinkedHashSet();
    }

    public final void sendMsg2JsCore(BdpCpApiInvokeParam bdpCpApiInvokeParam) {
        ((BridgeShareContextService) getAppContext().getService(BridgeShareContextService.class)).nativeCallJs(BridgeType.API_BUFFER_ARRAY, "onUDPSocketTaskStateChange", bdpCpApiInvokeParam.getData().toJson());
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.udpsocket.UdpSocketService
    public void close(String socketId) {
        Intrinsics.checkNotNullParameter(socketId, "socketId");
        DatagramSocket datagramSocket = this.socketMap.get(socketId);
        if (datagramSocket == null) {
            C21560619Jh c21560619Jh = new C21560619Jh();
            c21560619Jh.LIZJ("close");
            c21560619Jh.LIZIZ(socketId);
            BdpCpApiInvokeParam bdpCpApiInvokeParamLIZ = c21560619Jh.LIZ();
            Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamLIZ, "create()\n               …                 .build()");
            sendMsg2JsCore(bdpCpApiInvokeParamLIZ);
            return;
        }
        this.isConnectSet.remove(socketId);
        BdpPool.postIOQuickly(new ALambdaS875S0100000_44(datagramSocket, 41));
        this.socketMap.remove(socketId);
    }

    public final void LIZ(String str, DatagramSocket datagramSocket) {
        DatagramPacket datagramPacket = new DatagramPacket(new byte[4096], 4096);
        C21560619Jh c21560619Jh = new C21560619Jh();
        c21560619Jh.LIZJ("listening");
        c21560619Jh.LIZIZ(str);
        BdpCpApiInvokeParam bdpCpApiInvokeParamLIZ = c21560619Jh.LIZ();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamLIZ, "create()\n               …\n                .build()");
        sendMsg2JsCore(bdpCpApiInvokeParamLIZ);
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS103S1300000_44(datagramSocket, datagramPacket, this, str, 1));
    }

    public final void sendErrorEvent2JsCore(UdpSocketErrorType udpSocketErrorType, String str) {
        C21560619Jh c21560619Jh = new C21560619Jh();
        c21560619Jh.LIZIZ(str);
        c21560619Jh.LIZJ("error");
        c21560619Jh.LIZ.put("errNo", Long.valueOf(udpSocketErrorType.getErrNo()));
        c21560619Jh.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, udpSocketErrorType.getErrMsg());
        BdpCpApiInvokeParam bdpCpApiInvokeParamLIZ = c21560619Jh.LIZ();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamLIZ, "create()\n            .so…errorType.errMsg).build()");
        sendMsg2JsCore(bdpCpApiInvokeParamLIZ);
    }

    public final void sendErrorEvent2JsCore(String str, String str2) {
        C21560619Jh c21560619Jh = new C21560619Jh();
        c21560619Jh.LIZIZ(str2);
        c21560619Jh.LIZJ("error");
        c21560619Jh.LIZ.put("errNo", Long.valueOf(UdpSocketErrorType.INTERNAL_ERROR.getErrNo()));
        c21560619Jh.LIZ.put(BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        BdpCpApiInvokeParam bdpCpApiInvokeParamLIZ = c21560619Jh.LIZ();
        Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamLIZ, "create()\n            .so…       .errMsg(e).build()");
        sendMsg2JsCore(bdpCpApiInvokeParamLIZ);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[Catch: SocketException -> 0x0047, BindException -> 0x006e, TryCatch #2 {BindException -> 0x006e, SocketException -> 0x0047, blocks: (B:8:0x0020, B:10:0x0026, B:12:0x0035, B:11:0x0030), top: B:25:0x0020 }] */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.udpsocket.UdpSocketService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int bind(java.lang.String r11, java.lang.Integer r12) throws java.net.SocketException {
        /*
            r10 = this;
            java.lang.String r0 = "socketId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.util.Map<java.lang.String, java.net.DatagramSocket> r0 = r10.socketMap
            java.lang.Object r0 = r0.get(r11)
            r9 = -1
            if (r0 == 0) goto L14
            com.minigame.merge.miniapp.business.udpsocket.UdpSocketErrorType r0 = com.minigame.merge.miniapp.business.udpsocket.UdpSocketErrorType.BIND_REPEATED
            r10.sendErrorEvent2JsCore(r0, r11)
            return r9
        L14:
            r8 = 0
            r7 = 1
            java.lang.String r5 = "UdpSocketService"
            java.lang.String r6 = "1"
            java.lang.String r4 = "bi"
            java.lang.String r3 = "c.mi.me.m.bu.ud.udp"
            if (r12 == 0) goto L30
            int r0 = r12.intValue()     // Catch: java.net.SocketException -> L47 java.net.BindException -> L6e
            if (r0 == 0) goto L30
            java.net.DatagramSocket r1 = new java.net.DatagramSocket     // Catch: java.net.SocketException -> L47 java.net.BindException -> L6e
            int r0 = r12.intValue()     // Catch: java.net.SocketException -> L47 java.net.BindException -> L6e
            r1.<init>(r0)     // Catch: java.net.SocketException -> L47 java.net.BindException -> L6e
            goto L35
        L30:
            java.net.DatagramSocket r1 = new java.net.DatagramSocket     // Catch: java.net.SocketException -> L47 java.net.BindException -> L6e
            r1.<init>()     // Catch: java.net.SocketException -> L47 java.net.BindException -> L6e
        L35:
            r0 = 1000(0x3e8, float:1.401E-42)
            r1.setSoTimeout(r0)     // Catch: java.net.SocketException -> L47 java.net.BindException -> L6e
            java.util.Map<java.lang.String, java.net.DatagramSocket> r0 = r10.socketMap     // Catch: java.net.SocketException -> L47 java.net.BindException -> L6e
            r0.put(r11, r1)     // Catch: java.net.SocketException -> L47 java.net.BindException -> L6e
            r10.LIZ(r11, r1)     // Catch: java.net.SocketException -> L47 java.net.BindException -> L6e
            int r0 = r1.getLocalPort()
            return r0
        L47:
            r2 = move-exception
            java.lang.String r0 = "java/net/SocketException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r2, r3, r4, r0, r6)
            java.lang.Object[] r0 = new java.lang.Object[r7]
            r0[r8] = r2
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r0)
            java.lang.String r1 = r2.getMessage()
            java.lang.String r0 = "already bound"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L66
            com.minigame.merge.miniapp.business.udpsocket.UdpSocketErrorType r0 = com.minigame.merge.miniapp.business.udpsocket.UdpSocketErrorType.BIND_OCCUPIED
            r10.sendErrorEvent2JsCore(r0, r11)
            return r9
        L66:
            java.lang.String r0 = r2.getMessage()
            r10.sendErrorEvent2JsCore(r0, r11)
            return r9
        L6e:
            r1 = move-exception
            java.lang.String r0 = "java/net/BindException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r6)
            java.lang.Object[] r0 = new java.lang.Object[r7]
            r0[r8] = r1
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r5, r0)
            com.minigame.merge.miniapp.business.udpsocket.UdpSocketErrorType r0 = com.minigame.merge.miniapp.business.udpsocket.UdpSocketErrorType.BIND_OCCUPIED
            r10.sendErrorEvent2JsCore(r0, r11)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.business.udpsocket.UdpSocketServiceImpl.bind(java.lang.String, java.lang.Integer):int");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.udpsocket.UdpSocketService
    public void connect(final String socketId, final String address, final int i) {
        Intrinsics.checkNotNullParameter(socketId, "socketId");
        Intrinsics.checkNotNullParameter(address, "address");
        final DatagramSocket datagramSocket = this.socketMap.get(socketId);
        if (datagramSocket == null) {
            sendErrorEvent2JsCore(UdpSocketErrorType.CONNECT_BEFORE_BIND, socketId);
        } else if (!datagramSocket.isConnected() && !this.isConnectSet.contains(socketId)) {
            this.isConnectSet.add(socketId);
            BdpPool.postIOQuickly(new Function0<Unit>() { // from class: com.minigame.merge.miniapp.business.udpsocket.UdpSocketServiceImpl.connect.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() throws SocketException {
                    try {
                        datagramSocket.connect(new InetSocketAddress(address, i));
                        BdpLogger.i("UdpSocketService", "connect success");
                    } catch (SocketException e) {
                        CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ud.UdpSocketServiceImpl$connect$1", "inv1", "java/net/SocketException", ProfileManager.VERSION);
                        this.isConnectSet.remove(socketId);
                        BdpLogger.e("UdpSocketService", e);
                        if (Intrinsics.areEqual(e.getMessage(), "Unresolved address")) {
                            this.sendErrorEvent2JsCore(UdpSocketErrorType.ADDRESS_INVALID, socketId);
                        } else {
                            this.sendErrorEvent2JsCore(e.getMessage(), socketId);
                        }
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.mi.me.m.bu.ud.UdpSocketServiceImpl$connect$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        this.isConnectSet.remove(socketId);
                        BdpLogger.e("UdpSocketService", e2);
                        this.sendErrorEvent2JsCore(e2.getMessage(), socketId);
                    }
                    return Unit.INSTANCE;
                }
            });
        } else {
            sendErrorEvent2JsCore(UdpSocketErrorType.CONNECT_REPEATED, socketId);
        }
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.udpsocket.UdpSocketService
    public void send(String socketId, String address, int i, boolean z, String message) {
        Intrinsics.checkNotNullParameter(socketId, "socketId");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(message, "message");
        byte[] bytes = message.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        send(socketId, address, i, z, bytes, null, null);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.udpsocket.UdpSocketService
    public void send(final String socketId, final String address, final int i, boolean z, final byte[] message, Long l, Long l2) {
        long jLongValue;
        long length;
        Intrinsics.checkNotNullParameter(socketId, "socketId");
        Intrinsics.checkNotNullParameter(address, "address");
        Intrinsics.checkNotNullParameter(message, "message");
        final DatagramSocket datagramSocket = this.socketMap.get(socketId);
        if (datagramSocket == null) {
            sendErrorEvent2JsCore(UdpSocketErrorType.SEND_BEFORE_BIND, socketId);
            return;
        }
        final Ref.LongRef longRef = new Ref.LongRef();
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        longRef.element = jLongValue;
        if (l != null && (l.longValue() < 0 || l.longValue() >= message.length)) {
            longRef.element = 0L;
        }
        final Ref.LongRef longRef2 = new Ref.LongRef();
        if (l2 != null) {
            length = l2.longValue();
        } else {
            length = message.length - longRef.element;
        }
        longRef2.element = length;
        if (l2 != null && (l2.longValue() < longRef.element || l2.longValue() == 0 || longRef.element + l2.longValue() > message.length)) {
            longRef2.element = message.length - longRef.element;
        }
        BdpPool.execute(BdpTask.TaskType.IO, new Function0<Unit>() { // from class: com.minigame.merge.miniapp.business.udpsocket.UdpSocketServiceImpl.send.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() throws IOException {
                try {
                    DatagramPacket datagramPacket = new DatagramPacket(message, (int) longRef.element, (int) longRef2.element, InetAddress.getByName(address), i);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("send to ");
                    sb.append(address);
                    sb.append(':');
                    sb.append(i);
                    sb.append(", content:");
                    sb.append(new String(message, Charsets.UTF_8));
                    BdpLogger.i("UdpSocketService", StringBuilderCache.release(sb));
                    datagramSocket.send(datagramPacket);
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.bu.ud.UdpSocketServiceImpl$send$1", "inv1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                    BdpLogger.e("UdpSocketService", e);
                    this.sendErrorEvent2JsCore(UdpSocketErrorType.SEND_ERROR, socketId);
                } catch (UnknownHostException e2) {
                    CatcherTrace.reportThrowable(e2, "c.mi.me.m.bu.ud.UdpSocketServiceImpl$send$1", "inv1", "java/net/UnknownHostException", ProfileManager.VERSION);
                    BdpLogger.e("UdpSocketService", e2);
                    this.sendErrorEvent2JsCore(UdpSocketErrorType.ADDRESS_INVALID, socketId);
                } catch (Exception e3) {
                    CatcherTrace.reportThrowable(e3, "c.mi.me.m.bu.ud.UdpSocketServiceImpl$send$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    BdpLogger.e("UdpSocketService", e3);
                    this.sendErrorEvent2JsCore(e3.getMessage(), socketId);
                }
                return Unit.INSTANCE;
            }
        });
    }
}
