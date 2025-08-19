package com.ss.cast.source;

import O.O;
import X.C2212121BbD;
import X.C2212221BbN;
import X.C2212251BbQ;
import X.C2212261BbR;
import X.C2212411Bbg;
import Y.ARunnableS383S0100000_47;
import android.media.projection.MediaProjection;
import android.net.wifi.p2p.WifiP2pDevice;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.MD5;
import com.byted.cast.common.NetworkUtil;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.api.ICastSource;
import com.byted.cast.common.api.IConnectListener;
import com.byted.cast.common.api.MirrorInfo;
import com.byted.cast.common.source.IMirrorListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.cast.common.source.Statistics;
import com.byted.cast.wifidirect.WiFiP2PHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.cast.source.MirrorController;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class MirrorController {
    public C2212121BbD LIZ;
    public ICastSource LIZIZ;
    public ICastSource LIZJ;
    public C2212221BbN LIZLLL;
    public CastLogger LJ;
    public CastMonitor LJFF;
    public TeaEventTrack LJI;
    public MirrorInfo LJII;
    public IMirrorListener LJIIIIZZ;
    public IConnectListener LJIIIZ;
    public Long LJIIJ;
    public final Object LJIIJJI = new Object();

    /* JADX INFO: Access modifiers changed from: private */
    public void LIZJ() throws JSONException {
        C2212121BbD c2212121BbD = this.LIZ;
        ServiceInfo serviceInfo = this.LJII.getServiceInfo();
        c2212121BbD.getClass();
        WifiP2pDevice wifiP2pDevice = new WifiP2pDevice();
        wifiP2pDevice.deviceAddress = serviceInfo.ip;
        if (!TextUtils.isEmpty(serviceInfo.name)) {
            wifiP2pDevice.deviceName = serviceInfo.name;
        }
        List<C2212251BbQ> list = c2212121BbD.LIZLLL;
        if (list != null && ((CopyOnWriteArrayList) list).size() != 0) {
            Iterator it = ((CopyOnWriteArrayList) c2212121BbD.LIZLLL).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                C2212261BbR c2212261BbR = (C2212261BbR) it.next();
                if (TextUtils.equals(c2212261BbR.LIZ, serviceInfo.ip) && TextUtils.equals(c2212261BbR.LIZIZ, serviceInfo.name)) {
                    wifiP2pDevice = null;
                    break;
                }
            }
        }
        CastLogger castLogger = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("select wifi-p2p device:");
        sb.append(wifiP2pDevice);
        castLogger.d("MirrorController", StringBuilderCache.release(sb));
        if (wifiP2pDevice != null) {
            this.LIZLLL.LIZ.connect(wifiP2pDevice);
            CastMonitor castMonitor = this.LJFF;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("connect by wifi-p2p target device:");
            sb2.append(wifiP2pDevice);
            castMonitor.sendSourceEvent("wifi_p2p_connect", StringBuilderCache.release(sb2));
        }
    }

    /* renamed from: com.ss.cast.source.MirrorController$2, reason: invalid class name */
    public class AnonymousClass2 implements IMirrorListener {
        public Long LIZ;

        @Override // com.byted.cast.common.api.IConnectListener
        public final /* synthetic */ void onConnectFailed(ServiceInfo serviceInfo, int i, String str) {
            IConnectListener.CC.$default$onConnectFailed(this, serviceInfo, i, str);
        }

        @Override // com.byted.cast.common.api.IConnectListener
        public final /* synthetic */ void onConnected(ServiceInfo serviceInfo) {
            IConnectListener.CC.$default$onConnected(this, serviceInfo);
        }

        @Override // com.byted.cast.common.api.IConnectListener
        public final /* synthetic */ void onConnecting(ServiceInfo serviceInfo) {
            IConnectListener.CC.$default$onConnecting(this, serviceInfo);
        }

        @Override // com.byted.cast.common.api.IConnectListener
        public final /* synthetic */ void onDisconnected(ServiceInfo serviceInfo, int i, String str) {
            IConnectListener.CC.$default$onDisconnected(this, serviceInfo, i, str);
        }

        @Override // com.byted.cast.common.api.IConnectListener
        public final /* synthetic */ void onDisconnecting(ServiceInfo serviceInfo) {
            IConnectListener.CC.$default$onDisconnecting(this, serviceInfo);
        }

        @Override // com.byted.cast.common.api.IConnectListener
        public final /* synthetic */ void onInfo(ServiceInfo serviceInfo, int i, String str) {
            IConnectListener.CC.$default$onInfo(this, serviceInfo, i, str);
        }

        @Override // com.byted.cast.common.source.IMirrorListener
        public final boolean onStartMirrorAuthorization() {
            return false;
        }

        public AnonymousClass2() {
        }

        @Override // com.byted.cast.common.source.IMirrorListener
        public final void onMirrorModeChange(int i) {
            IMirrorListener iMirrorListener = MirrorController.this.LJIIIIZZ;
            if (iMirrorListener != null) {
                iMirrorListener.onMirrorModeChange(i);
            }
        }

        @Override // com.byted.cast.common.source.IMirrorListener
        public final void onStatistics(Statistics statistics) {
            IMirrorListener iMirrorListener = MirrorController.this.LJIIIIZZ;
            if (iMirrorListener != null) {
                iMirrorListener.onStatistics(statistics);
            }
        }

        @Override // com.byted.cast.common.source.IMirrorListener
        public final void onStart(int i) throws JSONException {
            this.LIZ = Long.valueOf(System.currentTimeMillis());
            IMirrorListener iMirrorListener = MirrorController.this.LJIIIIZZ;
            if (iMirrorListener != null) {
                iMirrorListener.onStart(3);
                MirrorController mirrorController = MirrorController.this;
                TeaEventTrack teaEventTrack = mirrorController.LJI;
                if (teaEventTrack != null) {
                    teaEventTrack.trackSourceMirrorEvent("ByteLink", "success", mirrorController.LJIIJ);
                }
            }
        }

        @Override // com.byted.cast.common.source.IMirrorListener
        public final void onStop(int i) throws JSONException {
            IMirrorListener iMirrorListener = MirrorController.this.LJIIIIZZ;
            if (iMirrorListener != null) {
                iMirrorListener.onStop(3);
            }
            TeaEventTrack teaEventTrack = MirrorController.this.LJI;
            if (teaEventTrack != null) {
                teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_CAST_TIME, new HashMap<String, String>() { // from class: com.ss.cast.source.MirrorController.2.1
                    {
                        put("cast_protocol", "ByteLink");
                        if (AnonymousClass2.this.LIZ != null) {
                            put("cast_duration", String.valueOf(System.currentTimeMillis() - AnonymousClass2.this.LIZ.longValue()));
                        }
                    }
                });
            }
        }

        @Override // com.byted.cast.common.source.IMirrorListener
        public final boolean onInvite(String str, int i) {
            IMirrorListener iMirrorListener = MirrorController.this.LJIIIIZZ;
            if (iMirrorListener != null) {
                return iMirrorListener.onInvite(str, i);
            }
            return false;
        }

        @Override // com.byted.cast.common.api.IConnectListener
        public final void onConnect(ServiceInfo serviceInfo, int i) {
            MirrorController mirrorController = MirrorController.this;
            if (mirrorController.LJIIIIZZ != null) {
                mirrorController.LJ.d("MirrorController", "mMirrorListener: onConnect");
                MirrorController.this.LJIIIIZZ.onConnect(serviceInfo, i);
            } else {
                mirrorController.LJ.d("MirrorController", "mMirrorListener: onConnect No mMirrorListener");
            }
            MirrorController mirrorController2 = MirrorController.this;
            if (mirrorController2.LJIIIZ != null) {
                mirrorController2.LJ.d("MirrorController", "mConnectListener: onConnect");
                MirrorController.this.LJIIIZ.onConnect(serviceInfo, i);
            } else {
                mirrorController2.LJ.d("MirrorController", "mConnectListener: onConnect No mConnectListener");
            }
        }

        @Override // com.byted.cast.common.source.IMirrorListener
        public final boolean onInvite(String str, int i, String str2) {
            IMirrorListener iMirrorListener = MirrorController.this.LJIIIIZZ;
            if (iMirrorListener != null) {
                return iMirrorListener.onInvite(str, i, str2);
            }
            return false;
        }

        @Override // com.byted.cast.common.source.IMirrorListener, com.byted.cast.common.api.IConnectListener
        public final void onError(ServiceInfo serviceInfo, int i, String str) throws JSONException {
            IMirrorListener iMirrorListener = MirrorController.this.LJIIIIZZ;
            if (iMirrorListener != null) {
                iMirrorListener.onError(serviceInfo, i, str);
            }
            TeaEventTrack teaEventTrack = MirrorController.this.LJI;
            if (teaEventTrack != null) {
                teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, new HashMap<String, String>(str, i) { // from class: com.ss.cast.source.MirrorController.2.2
                    public final /* synthetic */ int val$errCode;
                    public final /* synthetic */ String val$errMsg;

                    {
                        this.val$errMsg = str;
                        this.val$errCode = i;
                        put("state", "failure");
                        put("err_msg", str);
                        put("err_code", String.valueOf(i));
                    }
                });
            }
        }

        @Override // com.byted.cast.common.api.IConnectListener
        public final void onDisconnect(ServiceInfo serviceInfo, int i, int i2) {
            MirrorController mirrorController = MirrorController.this;
            if (mirrorController.LJIIIIZZ != null) {
                mirrorController.LJ.d("MirrorController", "mMirrorListener: onDisconnect");
                MirrorController.this.LJIIIIZZ.onDisconnect(serviceInfo, i, i2);
            } else {
                mirrorController.LJ.d("MirrorController", "mMirrorListener: onDisconnect No mMirrorListener");
            }
            MirrorController mirrorController2 = MirrorController.this;
            if (mirrorController2.LJIIIZ != null) {
                mirrorController2.LJ.d("MirrorController", "mConnectListener: onDisconnect");
                MirrorController.this.LJIIIZ.onDisconnect(serviceInfo, i, i2);
            } else {
                mirrorController2.LJ.d("MirrorController", "mMirrorListener: onDisconnect No mConnectListener");
            }
        }

        @Override // com.byted.cast.common.source.IMirrorListener
        public final void onError(int i, int i2, int i3, String str) throws JSONException {
            ServiceInfo serviceInfo;
            MirrorInfo mirrorInfo = MirrorController.this.LJII;
            if (mirrorInfo == null) {
                serviceInfo = null;
            } else {
                serviceInfo = mirrorInfo.getServiceInfo();
            }
            onError(serviceInfo, i3, str);
        }

        @Override // com.byted.cast.common.source.IMirrorListener
        public final void onInfo(int i, int i2, int i3, String str) {
            IMirrorListener iMirrorListener = MirrorController.this.LJIIIIZZ;
            if (iMirrorListener != null) {
                iMirrorListener.onInfo(3, i2, i3, str);
            }
        }
    }

    public void setAudioMixScale(int i) {
        ICastSource iCastSource = this.LIZIZ;
        if (iCastSource != null) {
            iCastSource.setAudioMixScale(i);
        }
        ICastSource iCastSource2 = this.LIZJ;
        if (iCastSource2 != null) {
            iCastSource2.setAudioMixScale(i);
        }
    }

    public void setMediaProjection(MediaProjection mediaProjection) {
        ICastSource iCastSource = this.LIZIZ;
        if (iCastSource != null) {
            iCastSource.setMediaProjection(mediaProjection);
        }
        ICastSource iCastSource2 = this.LIZJ;
        if (iCastSource2 != null) {
            iCastSource2.setMediaProjection(mediaProjection);
        }
    }

    public void setMirrorInfo(MirrorInfo mirrorInfo) {
        this.LJII = mirrorInfo;
        ICastSource iCastSource = this.LIZJ;
        if (iCastSource != null) {
            iCastSource.setMirrorInfo(mirrorInfo);
        }
    }

    public void setMirrorListener(IMirrorListener iMirrorListener) {
        CastLogger castLogger = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMirrorListener: iMirrorListener=");
        sb.append(iMirrorListener);
        castLogger.d("MirrorController", StringBuilderCache.release(sb));
        if (iMirrorListener == null) {
            return;
        }
        this.LJIIIIZZ = iMirrorListener;
        ICastSource iCastSource = this.LIZJ;
        if (iCastSource != null) {
            iCastSource.setMirrorListener(new IMirrorListener() { // from class: com.ss.cast.source.MirrorController.1
                @Override // com.byted.cast.common.api.IConnectListener
                public final /* synthetic */ void onConnectFailed(ServiceInfo serviceInfo, int i, String str) {
                    IConnectListener.CC.$default$onConnectFailed(this, serviceInfo, i, str);
                }

                @Override // com.byted.cast.common.api.IConnectListener
                public final /* synthetic */ void onConnected(ServiceInfo serviceInfo) {
                    IConnectListener.CC.$default$onConnected(this, serviceInfo);
                }

                @Override // com.byted.cast.common.api.IConnectListener
                public final /* synthetic */ void onConnecting(ServiceInfo serviceInfo) {
                    IConnectListener.CC.$default$onConnecting(this, serviceInfo);
                }

                @Override // com.byted.cast.common.api.IConnectListener
                public final /* synthetic */ void onDisconnected(ServiceInfo serviceInfo, int i, String str) {
                    IConnectListener.CC.$default$onDisconnected(this, serviceInfo, i, str);
                }

                @Override // com.byted.cast.common.api.IConnectListener
                public final /* synthetic */ void onDisconnecting(ServiceInfo serviceInfo) {
                    IConnectListener.CC.$default$onDisconnecting(this, serviceInfo);
                }

                @Override // com.byted.cast.common.api.IConnectListener
                public final /* synthetic */ void onInfo(ServiceInfo serviceInfo, int i, String str) {
                    IConnectListener.CC.$default$onInfo(this, serviceInfo, i, str);
                }

                @Override // com.byted.cast.common.source.IMirrorListener
                public final boolean onStartMirrorAuthorization() {
                    return false;
                }

                @Override // com.byted.cast.common.source.IMirrorListener
                public final void onMirrorModeChange(int i) {
                    IMirrorListener iMirrorListener2 = MirrorController.this.LJIIIIZZ;
                    if (iMirrorListener2 != null) {
                        iMirrorListener2.onMirrorModeChange(i);
                    }
                }

                @Override // com.byted.cast.common.source.IMirrorListener
                public final void onStatistics(Statistics statistics) {
                    IMirrorListener iMirrorListener2 = MirrorController.this.LJIIIIZZ;
                    if (iMirrorListener2 != null) {
                        iMirrorListener2.onStatistics(statistics);
                    }
                }

                @Override // com.byted.cast.common.source.IMirrorListener
                public final void onStop(int i) {
                    IMirrorListener iMirrorListener2 = MirrorController.this.LJIIIIZZ;
                    if (iMirrorListener2 != null) {
                        iMirrorListener2.onStop(10);
                    }
                }

                @Override // com.byted.cast.common.source.IMirrorListener
                public final void onStart(int i) throws JSONException {
                    IMirrorListener iMirrorListener2 = MirrorController.this.LJIIIIZZ;
                    if (iMirrorListener2 != null) {
                        iMirrorListener2.onStart(10);
                    }
                    MirrorController mirrorController = MirrorController.this;
                    TeaEventTrack teaEventTrack = mirrorController.LJI;
                    if (teaEventTrack != null) {
                        teaEventTrack.trackSourceMirrorEvent("UsbSource", "success", mirrorController.LJIIJ);
                    }
                }

                @Override // com.byted.cast.common.source.IMirrorListener
                public final boolean onInvite(String str, int i) {
                    IMirrorListener iMirrorListener2 = MirrorController.this.LJIIIIZZ;
                    if (iMirrorListener2 != null) {
                        return iMirrorListener2.onInvite(str, i);
                    }
                    return false;
                }

                @Override // com.byted.cast.common.api.IConnectListener
                public final void onConnect(ServiceInfo serviceInfo, int i) {
                    MirrorController mirrorController = MirrorController.this;
                    if (mirrorController.LJIIIZ != null) {
                        mirrorController.LJ.d("MirrorController", "mConnectListener: onConnect");
                        MirrorController.this.LJIIIZ.onConnect(serviceInfo, i);
                    }
                    MirrorController mirrorController2 = MirrorController.this;
                    if (mirrorController2.LJIIIIZZ != null) {
                        mirrorController2.LJ.d("MirrorController", "mMirrorListener: onConnect");
                        MirrorController.this.LJIIIIZZ.onConnect(serviceInfo, i);
                    }
                }

                @Override // com.byted.cast.common.source.IMirrorListener
                public final boolean onInvite(String str, int i, String str2) {
                    IMirrorListener iMirrorListener2 = MirrorController.this.LJIIIIZZ;
                    if (iMirrorListener2 != null) {
                        return iMirrorListener2.onInvite(str, i, str2);
                    }
                    return false;
                }

                @Override // com.byted.cast.common.source.IMirrorListener, com.byted.cast.common.api.IConnectListener
                public final void onError(ServiceInfo serviceInfo, int i, String str) throws JSONException {
                    IMirrorListener iMirrorListener2 = MirrorController.this.LJIIIIZZ;
                    if (iMirrorListener2 != null) {
                        iMirrorListener2.onError(serviceInfo, i, str);
                    }
                    TeaEventTrack teaEventTrack = MirrorController.this.LJI;
                    if (teaEventTrack != null) {
                        teaEventTrack.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_PLAY_PROTOCOL, new HashMap<String, String>(str, i) { // from class: com.ss.cast.source.MirrorController.1.1
                            public final /* synthetic */ int val$errCode;
                            public final /* synthetic */ String val$errMsg;

                            {
                                this.val$errMsg = str;
                                this.val$errCode = i;
                                put("state", "failure");
                                put("err_msg", str);
                                put("err_code", String.valueOf(i));
                            }
                        });
                    }
                }

                @Override // com.byted.cast.common.api.IConnectListener
                public final void onDisconnect(ServiceInfo serviceInfo, int i, int i2) {
                    MirrorController mirrorController = MirrorController.this;
                    if (mirrorController.LJIIIZ != null) {
                        mirrorController.LJ.d("MirrorController", "mConnectListener: onDisconnect");
                        MirrorController.this.LJIIIZ.onDisconnect(serviceInfo, i, i2);
                    }
                    MirrorController mirrorController2 = MirrorController.this;
                    if (mirrorController2.LJIIIIZZ != null) {
                        mirrorController2.LJ.d("MirrorController", "mMirrorListener: onDisconnect");
                        MirrorController.this.LJIIIIZZ.onDisconnect(serviceInfo, i, i2);
                    }
                }

                @Override // com.byted.cast.common.source.IMirrorListener
                public final void onError(int i, int i2, int i3, String str) throws JSONException {
                    onError(MirrorController.this.LJII.getServiceInfo(), i3, str);
                }

                @Override // com.byted.cast.common.source.IMirrorListener
                public final void onInfo(int i, int i2, int i3, String str) {
                    IMirrorListener iMirrorListener2 = MirrorController.this.LJIIIIZZ;
                    if (iMirrorListener2 != null) {
                        iMirrorListener2.onInfo(10, i2, i3, str);
                    }
                }
            });
        }
        ICastSource iCastSource2 = this.LIZIZ;
        if (iCastSource2 != null) {
            iCastSource2.setMirrorListener(new AnonymousClass2());
        }
    }

    public void stopMirror(String str) throws JSONException {
        WiFiP2PHelper wiFiP2PHelper;
        this.LJ.d("MirrorController", "stopMirror");
        if (TextUtils.equals("UsbSource", str)) {
            ICastSource iCastSource = this.LIZJ;
            if (iCastSource != null) {
                iCastSource.stopMirror();
                return;
            }
            return;
        }
        this.LJFF.sendByteCastSourceEvent("bytecast_stop_mirror", "", null, "");
        ICastSource iCastSource2 = this.LIZIZ;
        if (iCastSource2 != null) {
            iCastSource2.stopMirror();
        }
        C2212221BbN c2212221BbN = this.LIZLLL;
        if (c2212221BbN != null && (wiFiP2PHelper = c2212221BbN.LIZ) != null) {
            wiFiP2PHelper.disConnect();
        }
    }

    public void startMirror(String str) throws JSONException {
        C2212221BbN c2212221BbN;
        CastLogger castLogger = this.LJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startMirror mirrorInfo:");
        sb.append(this.LJII);
        sb.append(", gitInfo:");
        sb.append("1.448d9c5");
        castLogger.i("MirrorController", StringBuilderCache.release(sb));
        if (TextUtils.equals("UsbSource", str)) {
            if (this.LIZJ != null) {
                this.LJIIJ = Long.valueOf(System.currentTimeMillis());
                this.LIZJ.startMirror(this.LJII);
                TeaEventTrack teaEventTrack = this.LJI;
                if (teaEventTrack != null) {
                    teaEventTrack.trackSourceMirrorEvent(str, "start", null);
                    return;
                }
                return;
            }
            return;
        }
        MirrorInfo mirrorInfo = this.LJII;
        if (mirrorInfo != null && mirrorInfo.getServiceInfo() != null) {
            ServiceInfo serviceInfo = this.LJII.getServiceInfo();
            if (serviceInfo != null && TextUtils.isEmpty(serviceInfo.connectID)) {
                CastMonitor castMonitor = this.LJFF;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("byteCast_");
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("");
                sb3.append(serviceInfo.ip);
                sb3.append(System.currentTimeMillis());
                sb2.append(MD5.hexdigest(StringBuilderCache.release(sb3)));
                castMonitor.sourceConnectID = StringBuilderCache.release(sb2);
                serviceInfo.connectID = this.LJFF.sourceConnectID;
            }
            CastLogger castLogger2 = this.LJ;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("initConnectID: ");
            sb4.append(this.LJFF.sourceConnectID);
            castLogger2.d("MirrorController", StringBuilderCache.release(sb4));
            this.LJIIJ = Long.valueOf(System.currentTimeMillis());
            TeaEventTrack teaEventTrack2 = this.LJI;
            if (teaEventTrack2 != null) {
                teaEventTrack2.trackSourceMirrorEvent(str, "start", null);
            }
            if (!TextUtils.isEmpty(this.LJII.getServiceInfo().ip)) {
                NetworkUtil.setConnectionIpAdd(this.LJII.getServiceInfo().ip);
            }
            this.LJFF.sendByteCastSourceEvent("bytecast_start_mirror", "", this.LJII.toString(), "");
            if (!this.LJII.getServiceInfo().protocols.contains("ByteLink") && !this.LJII.getServiceInfo().protocols.contains("RtcLink")) {
                if (this.LJII.getServiceInfo().protocols.contains("WIFIP2P") && (c2212221BbN = this.LIZLLL) != null) {
                    c2212221BbN.getClass();
                    Dispatcher.getInstance().enqueue(new ARunnableS383S0100000_47(this, 16));
                    return;
                }
                CastLogger castLogger3 = this.LJ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("startMirror invalid protocol type:");
                sb5.append(this.LJII.getServiceInfo());
                castLogger3.e("MirrorController", StringBuilderCache.release(sb5));
                return;
            }
            ICastSource iCastSource = this.LIZIZ;
            if (iCastSource == null) {
                return;
            }
            iCastSource.startMirror(this.LJII);
        }
    }

    public static boolean LIZIZ(InetAddress inetAddress, int i) throws Throwable {
        Socket socket;
        Socket socket2 = null;
        try {
            try {
                socket = new Socket();
            } catch (Throwable th) {
                th = th;
                if (socket2 != null) {
                }
                throw th;
            }
        } catch (Exception e) {
            e = e;
        }
        try {
            socket.connect(new InetSocketAddress(inetAddress, i), 3000);
            try {
                socket.close();
                return true;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.cas.sou.mir1", "con9", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return true;
            }
        } catch (Exception e3) {
            e = e3;
            socket2 = socket;
            CatcherTrace.reportThrowable(e, "c.s.cas.sou.mir1", "con9", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            if (socket2 != null) {
                try {
                    socket2.close();
                    return false;
                } catch (Exception e4) {
                    CatcherTrace.reportThrowable(e4, "c.s.cas.sou.mir1", "con9", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                    return false;
                }
            }
            return false;
        } catch (Throwable th2) {
            th = th2;
            socket2 = socket;
            try {
                socket2.close();
                throw th;
            } catch (Exception e5) {
                CatcherTrace.reportThrowable(e5, "c.s.cas.sou.mir1", "con9", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                throw th;
            }
        }
    }

    public String detectIps(List<String> list, int i) {
        String str = null;
        if (i <= 0) {
            return null;
        }
        ExecutorService executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(4);
        ArrayList arrayList = new ArrayList();
        for (String str2 : list) {
            try {
                final C2212411Bbg c2212411Bbg = new C2212411Bbg();
                c2212411Bbg.LIZ = str2;
                c2212411Bbg.LIZIZ = i;
                c2212411Bbg.LIZJ = false;
                arrayList.add(c2212411Bbg);
                executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool.execute(new Runnable(c2212411Bbg) { // from class: X.1BbM
                    public CallbackRunnable _d_p;
                    public final C2212411Bbg a;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.b.LJ.i("MirrorController", "ConnectTask: start IP=" + this.a.LIZ + " port=" + this.a.LIZIZ);
                        C2212411Bbg c2212411Bbg2 = this.a;
                        if (c2212411Bbg2.LIZIZ > 0) {
                            try {
                                if (!MirrorController.LIZIZ(InetAddress.getByName(c2212411Bbg2.LIZ), this.a.LIZIZ)) {
                                    this.b.LJ.w("MirrorController", "ConnectTask: connect fail, ip=" + this.a.LIZ + " port=" + this.a.LIZIZ);
                                    this.a.LIZJ = false;
                                } else {
                                    this.b.LJ.i("MirrorController", "ConnectTask: connect success, ip=" + this.a.LIZ + " port=" + this.a.LIZIZ);
                                    this.a.LIZJ = true;
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.cas.sou.MirrorController$ConnectTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                this.b.LJ.w("MirrorController", "ConnectTask: parse fail, ip=" + this.a.LIZ + " port=" + this.a.LIZIZ);
                                this.a.LIZJ = false;
                            }
                        }
                        this.b.LJ.i("MirrorController", "ConnectTask: end IP=" + this.a.LIZ);
                        if (this.a.LIZJ) {
                            synchronized (this.b.LJIIJJI) {
                                try {
                                    this.b.LJ.i("MirrorController", "ConnectTask: notifyAll");
                                    this.b.LJIIJJI.notifyAll();
                                } catch (Exception e2) {
                                    CatcherTrace.reportThrowable(e2, "c.s.cas.sou.MirrorController$ConnectTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                                }
                            }
                        }
                    }

                    {
                        this.a = c2212411Bbg;
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.cas.sou.mir1", "det1ips", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        synchronized (this.LJIIJJI) {
            try {
                this.LJIIJJI.wait(5000L);
                this.LJ.i("MirrorController", "ConnectTask: awake");
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.cas.sou.mir1", "det1ips", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        try {
            executorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool.shutdown();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.cas.sou.mir1", "det1ips", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            C2212411Bbg c2212411Bbg2 = (C2212411Bbg) it.next();
            if (c2212411Bbg2.LIZJ) {
                str = c2212411Bbg2.LIZ;
                break;
            }
        }
        this.LJ.i("MirrorController", O.C("ConnectTask: ret=", str));
        return str;
    }
}
