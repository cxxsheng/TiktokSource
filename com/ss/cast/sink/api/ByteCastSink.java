package com.ss.cast.sink.api;

import X.C2212041Bb5;
import Y.ARunnableS383S0100000_47;
import Y.ARunnableS8S1101000_47;
import android.text.TextUtils;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.Logger;
import com.byted.cast.common.NetworkUtil;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.api.ICastSink;
import com.byted.cast.common.api.ISendResultListener;
import com.byted.cast.common.api.IServerListener;
import com.byted.cast.common.async.ConcurrentSubject;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.sink.CallbackServerInfo;
import com.byted.cast.common.sink.CastInfo;
import com.byted.cast.common.sink.ClientInfo;
import com.byted.cast.common.sink.IMessageListener;
import com.byted.cast.common.sink.IServer;
import com.byted.cast.common.sink.IServerListener;
import com.byted.cast.common.sink.ServerInfo;
import com.byted.cast.common.sink.Statistics;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.sink.ByteCastSinkImpl$11;
import java.util.HashMap;
import java.util.Iterator;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes43.dex */
public final class ByteCastSink {
    public static volatile ByteCastSink LIZJ;
    public final C2212041Bb5 LIZ;
    public final ContextManager.CastContext LIZIZ;

    public ByteCastSink() {
        TeaEventTrack.getInstance().isSource = Boolean.FALSE;
        Dispatcher.enableCompatibleConfig("sink");
        String string = UUID.randomUUID().toString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sink_");
        sb.append(string);
        ContextManager.CastContext castContext = new ContextManager.CastContext(StringBuilderCache.release(sb));
        this.LIZIZ = castContext;
        this.LIZ = new C2212041Bb5(castContext);
    }

    /* renamed from: com.ss.cast.sink.api.ByteCastSink$1, reason: invalid class name */
    public final class AnonymousClass1 implements IInitListener {
        public Long LIZ = Long.valueOf(System.currentTimeMillis());
        public final /* synthetic */ IInitListener LIZIZ;

        @Override // com.byted.cast.common.config.IInitListener
        public final void onFail(int i, String str, Exception exc) {
        }

        @Override // com.byted.cast.common.config.IInitListener
        public final void onSuccess() throws JSONException {
            ContextManager.getMonitor(null).sendByteCastAuthEvent("success", -1);
            ContextManager.getMonitor(null).sendSinkEvent("ByteCast_BindSdk_Result", "true");
            TeaEventTrack.getInstance().trackSinkEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_AUTH, new HashMap<String, String>() { // from class: com.ss.cast.sink.api.ByteCastSink.1.1
                {
                    put("state", "success");
                    put("origin_from", "0");
                }
            });
            if (this.LIZ != null) {
                TeaEventTrack.getInstance().trackSinkEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_AUTH_TIME, new HashMap<String, String>() { // from class: com.ss.cast.sink.api.ByteCastSink.1.2
                    {
                        put("cast_duration", String.valueOf(System.currentTimeMillis() - AnonymousClass1.this.LIZ.longValue()));
                    }
                });
                this.LIZ = null;
            }
            Dispatcher.getInstance().runOnMainThread(new ARunnableS383S0100000_47(this.LIZIZ, 7));
        }

        public AnonymousClass1(IInitListener iInitListener) {
            this.LIZIZ = iInitListener;
        }

        @Override // com.byted.cast.common.config.IInitListener
        public final void onError(int i, String str) throws JSONException {
            ContextManager.getMonitor(null).sendByteCastAuthEvent("fail", i);
            ContextManager.getMonitor(null).sendSinkEvent("ByteCast_BindSdk_Result", "false");
            TeaEventTrack.getInstance().trackSinkEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_AUTH, new HashMap<String, String>(i, str) { // from class: com.ss.cast.sink.api.ByteCastSink.1.3
                public final /* synthetic */ int val$errCode;
                public final /* synthetic */ String val$errMsg;

                {
                    this.val$errCode = i;
                    this.val$errMsg = str;
                    put("state", "failure");
                    put("origin_from", "0");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("");
                    sb.append(i);
                    put("err_code", StringBuilderCache.release(sb));
                    put("err_msg", str);
                }
            });
            Dispatcher.getInstance().runOnMainThread(new ARunnableS8S1101000_47(this.LIZIZ, i, str, 0));
        }
    }

    public final void LIZIZ(IMessageListener iMessageListener) {
        C2212041Bb5 c2212041Bb5 = this.LIZ;
        ICastSink iCastSink = c2212041Bb5.LIZ;
        if (iCastSink != null) {
            iCastSink.setMessageListener(iMessageListener);
        }
        ICastSink iCastSink2 = c2212041Bb5.LIZLLL;
        if (iCastSink2 != null) {
            iCastSink2.setMessageListener(iMessageListener);
        }
        ICastSink iCastSink3 = c2212041Bb5.LJ;
        if (iCastSink3 != null) {
            iCastSink3.setMessageListener(iMessageListener);
        }
        ICastSink iCastSink4 = c2212041Bb5.LIZIZ;
        if (iCastSink4 != null) {
            iCastSink4.setMessageListener(iMessageListener);
        }
    }

    public final void LIZLLL(final IServerListener iServerListener) {
        IServerListener iServerListener2 = new IServerListener() { // from class: com.ss.cast.sink.api.ByteCastSink.3
            @Override // com.byted.cast.common.sink.IServerListener
            public final void onStop(int i) {
                IServerListener iServerListener3 = iServerListener;
                if (iServerListener3 != null) {
                    iServerListener3.onStop(i);
                }
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public final void onConnect(int i, ClientInfo clientInfo) {
                IServerListener iServerListener3 = iServerListener;
                if (iServerListener3 != null) {
                    iServerListener3.onConnect(i, clientInfo);
                }
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public final void onDisconnect(int i, ClientInfo clientInfo) {
                IServerListener iServerListener3 = iServerListener;
                if (iServerListener3 != null) {
                    iServerListener3.onDisconnect(i, clientInfo);
                }
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public final void onStart(int i, ServerInfo serverInfo) {
                IServerListener iServerListener3 = iServerListener;
                if (iServerListener3 != null) {
                    iServerListener3.onStart(i, serverInfo);
                }
            }

            @Override // com.byted.cast.common.sink.IServerListener
            public final void onError(int i, int i2, String str) throws JSONException {
                IServerListener iServerListener3 = iServerListener;
                if (iServerListener3 != null) {
                    iServerListener3.onError(i, i2, str);
                }
                TeaEventTrack.getInstance().trackSinkEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_START_SERVER_ERROR, new HashMap<String, String>(str, i2) { // from class: com.ss.cast.sink.api.ByteCastSink.3.1
                    public final /* synthetic */ int val$errCode;
                    public final /* synthetic */ String val$errMsg;

                    {
                        this.val$errMsg = str;
                        this.val$errCode = i2;
                        put("state", "failure");
                        put("err_msg", str);
                        put("err_code", String.valueOf(i2));
                    }
                });
            }
        };
        final C2212041Bb5 c2212041Bb5 = this.LIZ;
        c2212041Bb5.LJJI = iServerListener2;
        com.byted.cast.common.api.IServerListener iServerListener3 = new com.byted.cast.common.api.IServerListener() { // from class: X.1Baz
            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onAuthSDK(int i, int i2) {
                IServerListener.CC.$default$onAuthSDK(this, i, i2);
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onStart(int i) {
                IServerListener.CC.$default$onStart(this, i);
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ boolean onStartMirrorAuthorization() {
                return IServerListener.CC.$default$onStartMirrorAuthorization(this);
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onStartRecorder(int i) {
                Logger.d("onStartRecorder");
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onStatistics(Statistics statistics) {
                IServerListener.CC.$default$onStatistics(this, statistics);
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final /* synthetic */ void onStopRecorder(int i) {
                Logger.d("onStopRecorder");
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final void onStop(int i) {
                com.byted.cast.common.sink.IServerListener iServerListener4 = c2212041Bb5.LJJI;
                if (iServerListener4 != null) {
                    iServerListener4.onStop(i);
                }
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final void onDisconnect(int i, ClientInfo clientInfo) {
                com.byted.cast.common.sink.IServerListener iServerListener4 = c2212041Bb5.LJJI;
                if (iServerListener4 != null) {
                    iServerListener4.onDisconnect(i, clientInfo);
                }
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final void onConnect(int i, ClientInfo clientInfo) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConnect id:");
                sb.append(i);
                sb.append(", info:");
                sb.append(clientInfo);
                Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb));
                if (!TextUtils.isEmpty(clientInfo.ip)) {
                    NetworkUtil.setConnectionIpAdd(clientInfo.ip);
                }
                com.byted.cast.common.sink.IServerListener iServerListener4 = c2212041Bb5.LJJI;
                if (iServerListener4 != null) {
                    iServerListener4.onConnect(i, clientInfo);
                }
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final void onCast(int i, CastInfo castInfo) throws JSONException {
                ByteCastSinkImpl$11 byteCastSinkImpl$11 = c2212041Bb5.LJJIFFI;
                if (byteCastSinkImpl$11 != null) {
                    byteCastSinkImpl$11.onCast(i, castInfo);
                }
                if (castInfo != null) {
                    int i2 = castInfo.infoType;
                    if (i2 == 100) {
                        ((HashMap) c2212041Bb5.LJIILJJIL).put(castInfo.clientID, castInfo);
                    } else if (i2 == 102) {
                        c2212041Bb5.LJIIJJI(castInfo.clientID, "ByteCast_Stop", null);
                        ((HashMap) c2212041Bb5.LJIILJJIL).remove(castInfo.clientID);
                    }
                    ContextManager.getMonitor(c2212041Bb5.LJJIL).sendByteCastSinkEvent("bytecast_cast", "", castInfo.connectID, castInfo.toString());
                }
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final void onStart(int i, ServerInfo serverInfo) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onStart serviceId:");
                sb.append(i);
                sb.append(", serverInfo:");
                sb.append(serverInfo);
                Logger.i("ByteCastSinkImpl", StringBuilderCache.release(sb));
                CallbackServerInfo callbackServerInfo = new CallbackServerInfo(serverInfo, i);
                synchronized (c2212041Bb5.LJJIIZ) {
                    ((HashMap) c2212041Bb5.LJJIIJ).put(serverInfo.aliasName, callbackServerInfo);
                    ConcurrentSubject<CallbackServerInfo> concurrentSubject = c2212041Bb5.LJJIIJZLJL;
                    if (concurrentSubject != null) {
                        concurrentSubject.notifyObserver(new CallbackServerInfo(serverInfo, i));
                    }
                }
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final void onSinkLatencyStat(int i, String str, String str2) {
                ByteCastSinkImpl$11 byteCastSinkImpl$11 = c2212041Bb5.LJJIFFI;
                if (byteCastSinkImpl$11 != null) {
                    byteCastSinkImpl$11.onSinkLatencyStat(i, str, str2);
                }
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final void onSinkStuckStat(int i, String str, String str2) {
                ByteCastSinkImpl$11 byteCastSinkImpl$11 = c2212041Bb5.LJJIFFI;
                if (byteCastSinkImpl$11 != null) {
                    byteCastSinkImpl$11.onSinkStuckStat(i, str, str2);
                }
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final void onError(int i, int i2, int i3) throws JSONException {
                com.byted.cast.common.sink.IServerListener iServerListener4 = c2212041Bb5.LJJI;
                if (iServerListener4 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(i3);
                    sb.append("");
                    iServerListener4.onError(i, i2, StringBuilderCache.release(sb));
                }
                CastMonitor monitor = ContextManager.getMonitor(c2212041Bb5.LJJIL);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("id:");
                sb2.append(i);
                sb2.append(",what:");
                sb2.append(i2);
                sb2.append(",extra:");
                sb2.append(i3);
                monitor.sendByteCastSinkEvent("bytecast_start_server_failure", StringBuilderCache.release(sb2), "", "");
            }

            @Override // com.byted.cast.common.api.IServerListener
            public final void onAudioFrame(byte[] bArr, int i, int i2, int i3, int i4, long j) {
                ByteCastSinkImpl$11 byteCastSinkImpl$11 = c2212041Bb5.LJJIFFI;
                if (byteCastSinkImpl$11 != null) {
                    byteCastSinkImpl$11.onAudioOutput(null, null, bArr, i, i2, i3, i4, j);
                }
            }
        };
        IServer iServer = c2212041Bb5.LJIIJ;
        if (iServer != null) {
            iServer.setServerListener(iServerListener3);
        }
        Iterator it = ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).keySet().iterator();
        while (it.hasNext()) {
            ICastSink iCastSink = (ICastSink) ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).get(it.next());
            if (iCastSink != null) {
                iCastSink.setServerListener(iServerListener3);
            }
        }
        Iterator it2 = ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).keySet().iterator();
        while (it2.hasNext()) {
            ICastSink iCastSink2 = (ICastSink) ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).get(it2.next());
            if (iCastSink2 != null) {
                iCastSink2.setServerListener(iServerListener2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0068 A[LOOP:0: B:30:0x0062->B:32:0x0068, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(int r7, java.lang.Object... r8) {
        /*
            Method dump skipped, instructions count: 660
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.cast.sink.api.ByteCastSink.LIZJ(int, java.lang.Object[]):void");
    }

    public final void LIZ(CastInfo castInfo, String str, ISendResultListener iSendResultListener) {
        if (castInfo != null && !TextUtils.isEmpty(str)) {
            C2212041Bb5 c2212041Bb5 = this.LIZ;
            c2212041Bb5.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send CastInfo:");
            sb.append(castInfo);
            sb.append(", message:");
            sb.append(str);
            Logger.d("ByteCastSinkImpl", StringBuilderCache.release(sb));
            Iterator it = ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).keySet().iterator();
            while (it.hasNext()) {
                ((ICastSink) ((ConcurrentHashMap) c2212041Bb5.LJIIJJI).get(it.next())).send(castInfo, str, iSendResultListener);
            }
        }
    }
}
