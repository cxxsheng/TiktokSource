package com.ss.cast.source.api;

import Y.ARunnableS178S0200000_47;
import Y.ARunnableS383S0100000_47;
import Y.ARunnableS42S0400000_47;
import Y.ARunnableS8S1101000_47;
import android.content.Context;
import com.byted.cast.common.CastMonitor;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.Dispatcher;
import com.byted.cast.common.TeaEventTrack;
import com.byted.cast.common.api.IBrowseListener;
import com.byted.cast.common.api.IConnectListener;
import com.byted.cast.common.api.ISendResultListener;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.source.IMessageListener;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.source.ByteCastSourceImpl;
import com.ss.cast.source.Experiment;
import com.ss.cast.source.PlayerController;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.UUID;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class ByteCastSource {
    public final ByteCastSourceImpl LIZ;
    public final ContextManager.CastContext LIZIZ;
    public final CastMonitor LIZJ;
    public final TeaEventTrack LIZLLL;

    public void startServer() {
    }

    public void stopServer() {
    }

    public Experiment getExperiment() {
        return this.LIZ.LJJJJJ;
    }

    public PlayerController getPlayerController() {
        return this.LIZ.LJJJJLI;
    }

    public void deInit() {
        Dispatcher.getInstance().runOnByteCastThread(new ARunnableS383S0100000_47(this, 10));
    }

    public void startBrowse() {
        Dispatcher.getInstance().runOnByteCastThread(new ARunnableS383S0100000_47(this, 12));
    }

    public void stopBrowse() {
        Dispatcher.getInstance().runOnByteCastThread(new ARunnableS383S0100000_47(this, 11));
    }

    /* renamed from: com.ss.cast.source.api.ByteCastSource$1, reason: invalid class name */
    public final class AnonymousClass1 implements IInitListener {
        public Long LIZ = Long.valueOf(System.currentTimeMillis());
        public final /* synthetic */ IInitListener LIZIZ;

        @Override // com.byted.cast.common.config.IInitListener
        public final void onFail(int i, String str, Exception exc) {
        }

        @Override // com.byted.cast.common.config.IInitListener
        public final void onSuccess() throws JSONException {
            ByteCastSource.this.LIZJ.sendByteCastAuthEvent("success", -1);
            ByteCastSource.this.LIZLLL.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_AUTH, new HashMap<String, String>() { // from class: com.ss.cast.source.api.ByteCastSource.1.1
                {
                    put("state", "success");
                    put("origin_from", "0");
                }
            });
            if (this.LIZ != null) {
                ByteCastSource.this.LIZLLL.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_AUTH_TIME, new HashMap<String, String>() { // from class: com.ss.cast.source.api.ByteCastSource.1.2
                    {
                        put("cast_duration", String.valueOf(System.currentTimeMillis() - AnonymousClass1.this.LIZ.longValue()));
                    }
                });
                this.LIZ = null;
            }
            ByteCastSource.this.LIZJ.sendSourceEvent("ByteCast_BindSdk_Result", "true");
            Dispatcher.getInstance().runOnMainThread(new ARunnableS383S0100000_47(this.LIZIZ, 13));
        }

        public AnonymousClass1(IInitListener iInitListener) {
            this.LIZIZ = iInitListener;
        }

        @Override // com.byted.cast.common.config.IInitListener
        public final void onError(int i, String str) throws JSONException {
            ByteCastSource.this.LIZJ.sendByteCastAuthEvent("fail", i);
            ByteCastSource.this.LIZLLL.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_AUTH, new HashMap<String, String>(i, str) { // from class: com.ss.cast.source.api.ByteCastSource.1.3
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
            ByteCastSource.this.LIZJ.sendSourceEvent("ByteCast_BindSdk_Result", "false");
            Dispatcher.getInstance().runOnMainThread(new ARunnableS8S1101000_47(this.LIZIZ, i, str, 1));
        }
    }

    public ByteCastSource() {
        new ServiceInfo();
        String string = UUID.randomUUID().toString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source_");
        sb.append(string);
        ContextManager.CastContext castContext = new ContextManager.CastContext(StringBuilderCache.release(sb));
        this.LIZIZ = castContext;
        ContextManager.getLogger(castContext);
        this.LIZJ = ContextManager.getMonitor(castContext);
        TeaEventTrack teaEventTrack = ContextManager.getTeaEventTrack(castContext);
        this.LIZLLL = teaEventTrack;
        teaEventTrack.isSource = Boolean.TRUE;
        Dispatcher.enableCompatibleConfig("source");
        this.LIZ = new ByteCastSourceImpl(castContext);
    }

    public void connect(ServiceInfo serviceInfo) {
        this.LIZ.connect(serviceInfo);
    }

    public boolean disConnect(ServiceInfo serviceInfo) {
        return this.LIZ.disConnect(serviceInfo);
    }

    public void setMessageListener(IMessageListener iMessageListener) {
        this.LIZ.setMessageListener(iMessageListener);
    }

    public void setBrowseResultListener(final IBrowseListener iBrowseListener) {
        this.LIZ.setBrowseResultListener(new IBrowseListener() { // from class: com.ss.cast.source.api.ByteCastSource.2
            @Override // com.byted.cast.common.api.IBrowseListener
            public final void onBrowseInvalidDevice(int i, List<ServiceInfo> list) {
                IBrowseListener iBrowseListener2 = iBrowseListener;
                if (iBrowseListener2 != null) {
                    iBrowseListener2.onBrowseInvalidDevice(i, list);
                }
            }

            @Override // com.byted.cast.common.api.IBrowseListener
            public final void onBrowse(int i, List<ServiceInfo> list) {
                IBrowseListener iBrowseListener2 = iBrowseListener;
                if (iBrowseListener2 != null) {
                    if (i == 17100001 && list == null) {
                        list = Collections.EMPTY_LIST;
                    }
                    iBrowseListener2.onBrowse(i, list);
                }
            }

            @Override // com.byted.cast.common.api.IBrowseListener
            public final void onError(int i, String str) throws JSONException {
                IBrowseListener iBrowseListener2 = iBrowseListener;
                if (iBrowseListener2 != null) {
                    iBrowseListener2.onError(i, str);
                }
                ByteCastSource.this.LIZLLL.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_BROWSE_PROTOCOL, new HashMap<String, String>(str, i) { // from class: com.ss.cast.source.api.ByteCastSource.2.1
                    public final /* synthetic */ int val$err;
                    public final /* synthetic */ String val$errMsg;

                    {
                        this.val$errMsg = str;
                        this.val$err = i;
                        put("state", "failure");
                        put("err_msg", str);
                        put("err_code", String.valueOf(i));
                    }
                });
            }
        });
    }

    public void setConnectListener(final IConnectListener iConnectListener) {
        this.LIZ.setConnectListener(new IConnectListener() { // from class: com.ss.cast.source.api.ByteCastSource.5
            @Override // com.byted.cast.common.api.IConnectListener
            public final void onConnected(ServiceInfo serviceInfo) {
                IConnectListener iConnectListener2 = iConnectListener;
                if (iConnectListener2 != null) {
                    iConnectListener2.onConnected(serviceInfo);
                }
            }

            @Override // com.byted.cast.common.api.IConnectListener
            public final void onConnecting(ServiceInfo serviceInfo) {
                IConnectListener iConnectListener2 = iConnectListener;
                if (iConnectListener2 != null) {
                    iConnectListener2.onConnecting(serviceInfo);
                }
            }

            @Override // com.byted.cast.common.api.IConnectListener
            public final void onDisconnecting(ServiceInfo serviceInfo) {
                IConnectListener iConnectListener2 = iConnectListener;
                if (iConnectListener2 != null) {
                    iConnectListener2.onDisconnecting(serviceInfo);
                }
            }

            @Override // com.byted.cast.common.api.IConnectListener
            public final void onConnect(ServiceInfo serviceInfo, int i) {
                IConnectListener iConnectListener2 = iConnectListener;
                if (iConnectListener2 != null) {
                    iConnectListener2.onConnect(serviceInfo, i);
                }
            }

            @Override // com.byted.cast.common.api.IConnectListener
            public final void onConnectFailed(ServiceInfo serviceInfo, int i, String str) {
                IConnectListener iConnectListener2 = iConnectListener;
                if (iConnectListener2 != null) {
                    iConnectListener2.onConnectFailed(serviceInfo, i, str);
                }
            }

            @Override // com.byted.cast.common.api.IConnectListener
            public final void onInfo(ServiceInfo serviceInfo, int i, String str) {
                IConnectListener iConnectListener2 = iConnectListener;
                if (iConnectListener2 != null) {
                    iConnectListener2.onError(serviceInfo, i, str);
                }
            }

            @Override // com.byted.cast.common.api.IConnectListener
            public final void onDisconnect(ServiceInfo serviceInfo, int i, int i2) throws JSONException {
                IConnectListener iConnectListener2 = iConnectListener;
                if (iConnectListener2 != null) {
                    iConnectListener2.onDisconnect(serviceInfo, i, i2);
                }
                ByteCastSource.this.LIZLLL.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_CONNECT_PROTOCOL, new HashMap<String, String>(i2, i) { // from class: com.ss.cast.source.api.ByteCastSource.5.2
                    public final /* synthetic */ int val$extra;
                    public final /* synthetic */ int val$what;

                    {
                        this.val$extra = i2;
                        this.val$what = i;
                        put("state", "failure");
                        put("err_msg", String.valueOf(i2));
                        put("err_code", String.valueOf(i));
                    }
                });
            }

            @Override // com.byted.cast.common.api.IConnectListener
            public final void onDisconnected(ServiceInfo serviceInfo, int i, String str) throws JSONException {
                IConnectListener iConnectListener2 = iConnectListener;
                if (iConnectListener2 != null) {
                    iConnectListener2.onDisconnected(serviceInfo, i, str);
                }
                ByteCastSource.this.LIZLLL.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_CONNECT_PROTOCOL, new HashMap<String, String>(str, i) { // from class: com.ss.cast.source.api.ByteCastSource.5.1
                    public final /* synthetic */ int val$errCode;
                    public final /* synthetic */ String val$errMsg;

                    {
                        this.val$errMsg = str;
                        this.val$errCode = i;
                        put("state", "failure");
                        put("err_msg", String.valueOf(str));
                        put("err_code", String.valueOf(i));
                    }
                });
            }

            @Override // com.byted.cast.common.api.IConnectListener
            public final void onError(ServiceInfo serviceInfo, int i, String str) throws JSONException {
                IConnectListener iConnectListener2 = iConnectListener;
                if (iConnectListener2 != null) {
                    iConnectListener2.onError(serviceInfo, i, str);
                }
                ByteCastSource.this.LIZLLL.trackSourceEvent(TeaEventTrack.BYTECASTSDK_INDICATOR_CONNECT_PROTOCOL, new HashMap<String, String>(str, i) { // from class: com.ss.cast.source.api.ByteCastSource.5.3
                    public final /* synthetic */ int val$errCode;
                    public final /* synthetic */ String val$errMsg;

                    {
                        this.val$errMsg = str;
                        this.val$errCode = i;
                        put("state", "failure");
                        put("err_msg", String.valueOf(str));
                        put("err_code", String.valueOf(i));
                    }
                });
            }
        });
    }

    public void startBrowse(List<String> list) {
        Dispatcher.getInstance().runOnByteCastThread(new ARunnableS178S0200000_47(this, list, 3));
    }

    public void stopBrowse(List<String> list) {
        Dispatcher.getInstance().runOnByteCastThread(new ARunnableS178S0200000_47(this, list, 2));
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:12:0x0042  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.byted.cast.common.source.ServiceInfo getServiceInfo(java.lang.String r10) {
        /*
            Method dump skipped, instructions count: 640
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.cast.source.api.ByteCastSource.getServiceInfo(java.lang.String):com.byted.cast.common.source.ServiceInfo");
    }

    public String sendSync(ServiceInfo serviceInfo, String str) {
        return this.LIZ.sendSync(serviceInfo, str);
    }

    public void setOption(int i, Object... objArr) {
        this.LIZ.setOption(i, objArr);
    }

    public void getMsg(ServiceInfo serviceInfo, String str, final ISendResultListener iSendResultListener) {
        this.LIZ.getMsg(serviceInfo, str, new com.byted.cast.common.source.ISendResultListener() { // from class: X.1Bbd
            @Override // com.byted.cast.common.api.ISendResultListener
            public final /* synthetic */ void onFailure(int i, String str2) {
                ISendResultListener.CC.$default$onFailure(this, i, str2);
            }

            @Override // com.byted.cast.common.source.ISendResultListener, com.byted.cast.common.api.ISendResultListener
            public final void onSuccess() {
                ISendResultListener iSendResultListener2 = iSendResultListener;
                if (iSendResultListener2 != null) {
                    iSendResultListener2.onSuccess();
                }
            }

            @Override // com.byted.cast.common.source.ISendResultListener, com.byted.cast.common.api.ISendResultListener
            public final void onReceive(String str2) {
                ISendResultListener iSendResultListener2 = iSendResultListener;
                if (iSendResultListener2 != null) {
                    iSendResultListener2.onReceive(str2);
                }
            }

            @Override // com.byted.cast.common.source.ISendResultListener
            public final void onError(ServiceInfo serviceInfo2, int i, String str2) {
                ISendResultListener iSendResultListener2 = iSendResultListener;
                if (iSendResultListener2 == null) {
                    return;
                }
                if (iSendResultListener2 instanceof com.byted.cast.common.source.ISendResultListener) {
                    ((com.byted.cast.common.source.ISendResultListener) iSendResultListener2).onError(serviceInfo2, i, str2);
                } else {
                    iSendResultListener2.onFailure(i, str2);
                }
            }
        });
    }

    public void send(ServiceInfo serviceInfo, String str, final ISendResultListener iSendResultListener) {
        this.LIZ.send(serviceInfo, str, new com.byted.cast.common.source.ISendResultListener() { // from class: X.1Bbc
            @Override // com.byted.cast.common.api.ISendResultListener
            public final /* synthetic */ void onFailure(int i, String str2) {
                ISendResultListener.CC.$default$onFailure(this, i, str2);
            }

            @Override // com.byted.cast.common.source.ISendResultListener, com.byted.cast.common.api.ISendResultListener
            public final void onSuccess() {
                ISendResultListener iSendResultListener2 = iSendResultListener;
                if (iSendResultListener2 != null) {
                    iSendResultListener2.onSuccess();
                }
            }

            @Override // com.byted.cast.common.source.ISendResultListener, com.byted.cast.common.api.ISendResultListener
            public final void onReceive(String str2) {
                ISendResultListener iSendResultListener2 = iSendResultListener;
                if (iSendResultListener2 != null) {
                    iSendResultListener2.onReceive(str2);
                }
            }

            @Override // com.byted.cast.common.source.ISendResultListener
            public final void onError(ServiceInfo serviceInfo2, int i, String str2) {
                ISendResultListener iSendResultListener2 = iSendResultListener;
                if (iSendResultListener2 == null) {
                    return;
                }
                if (iSendResultListener2 instanceof com.byted.cast.common.source.ISendResultListener) {
                    ((com.byted.cast.common.source.ISendResultListener) iSendResultListener2).onError(serviceInfo2, i, str2);
                } else {
                    iSendResultListener2.onFailure(i, str2);
                }
            }
        });
    }

    public void init(Context context, Config config, IInitListener iInitListener) {
        Dispatcher.getInstance().runOnByteCastThread(new ARunnableS42S0400000_47(this, config, context, iInitListener, 1));
    }
}
