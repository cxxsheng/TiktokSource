package com.bytedance.common.wschannel.channel;

import android.content.Context;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.wschannel.channel.impl.ok.OkChannelImpl;
import com.bytedance.common.wschannel.model.ServiceConnectEvent;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class WsChannelClient implements IWsChannelClient {
    public static String sMyselfChannelImplClass = "";
    public final int mChannelId;
    public final Handler mHandler;
    public IMessageHandler mMessageHandler;
    public List<String> mUrls;
    public boolean mUseCronetPlugin = true;
    public IWsChannelClient mWsChannelImpl;

    public boolean isOkChannelImpl() {
        return this.mWsChannelImpl instanceof OkChannelImpl;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void stopConnection() {
        IWsChannelClient iWsChannelClient = this.mWsChannelImpl;
        if (iWsChannelClient != null) {
            iWsChannelClient.stopConnection();
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean isConnected() {
        IWsChannelClient iWsChannelClient = this.mWsChannelImpl;
        if (iWsChannelClient != null) {
            return iWsChannelClient.isConnected();
        }
        return false;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean privateProtocolEnabled() {
        IWsChannelClient iWsChannelClient = this.mWsChannelImpl;
        if (iWsChannelClient != null) {
            return iWsChannelClient.privateProtocolEnabled();
        }
        return false;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean privateProtocolProxyEnabled() {
        IWsChannelClient iWsChannelClient = this.mWsChannelImpl;
        if (iWsChannelClient != null) {
            return iWsChannelClient.privateProtocolProxyEnabled();
        }
        return false;
    }

    private void tryResolveMySelfChannelImpl() throws IllegalAccessException, InstantiationException, ClassNotFoundException {
        Class<?> clsCheckClass;
        if (this.mWsChannelImpl == null) {
            if (StringUtils.isEmpty(sMyselfChannelImplClass) || (clsCheckClass = checkClass(sMyselfChannelImplClass)) == null) {
                clsCheckClass = checkClass("org.chromium.wschannel.MySelfChannelImpl");
                this.mUseCronetPlugin = true;
                if (clsCheckClass == null) {
                    clsCheckClass = checkClass("com.b.c.ws.MySelfChannelImpl");
                    this.mUseCronetPlugin = false;
                    if (clsCheckClass == null) {
                        throw new ClassNotFoundException("plugin class not found");
                    }
                }
            }
            Object objNewInstance = clsCheckClass.newInstance();
            if (objNewInstance instanceof IWsChannelClient) {
                this.mWsChannelImpl = (IWsChannelClient) objNewInstance;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0055 A[Catch: all -> 0x0057, DONT_GENERATE, TryCatch #0 {, blocks: (B:3:0x0001, B:5:0x0005, B:7:0x000e, B:9:0x0019, B:11:0x001f, B:13:0x002a, B:15:0x0047, B:16:0x0055), top: B:21:0x0001, inners: #1 }] */
    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void destroy() {
        /*
            r5 = this;
            monitor-enter(r5)
            com.bytedance.common.wschannel.channel.IWsChannelClient r0 = r5.mWsChannelImpl     // Catch: java.lang.Throwable -> L57
            if (r0 == 0) goto L55
            r0.destroy()     // Catch: java.lang.Throwable -> L57
            com.bytedance.common.wschannel.channel.IWsChannelClient r0 = r5.mWsChannelImpl     // Catch: java.lang.Throwable -> L57
            boolean r0 = r0 instanceof com.bytedance.common.wschannel.channel.impl.ok.OkChannelImpl     // Catch: java.lang.Throwable -> L57
            if (r0 != 0) goto L55
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L57
            r4.<init>()     // Catch: java.lang.Throwable -> L57
            java.util.List<java.lang.String> r0 = r5.mUrls     // Catch: java.lang.Throwable -> L57
            r1 = 0
            r3 = 1
            if (r0 == 0) goto L28
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L57
            if (r0 < r3) goto L28
            java.util.List<java.lang.String> r0 = r5.mUrls     // Catch: java.lang.Throwable -> L57
            java.lang.Object r2 = r0.get(r1)     // Catch: java.lang.Throwable -> L57
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L57
            goto L2a
        L28:
            java.lang.String r2 = ""
        L2a:
            java.lang.String r0 = "type"
            r4.put(r0, r1)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L57
            java.lang.String r1 = "state"
            r0 = 3
            r4.put(r1, r0)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L57
            java.lang.String r0 = "url"
            r4.put(r0, r2)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L57
            java.lang.String r0 = "channel_type"
            r4.put(r0, r3)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L57
            r5.onConnectionInternal(r4)     // Catch: java.lang.Exception -> L46 java.lang.Throwable -> L57
            goto L55
        L46:
            r4 = move-exception
            java.lang.String r3 = "c.b.com.wsc4.cha1.WsChannelClient"
            java.lang.String r2 = "des"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L57
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r4)     // Catch: java.lang.Throwable -> L57
        L55:
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            return
        L57:
            r0 = move-exception
            monitor-exit(r5)     // Catch: java.lang.Throwable -> L57
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.common.wschannel.channel.WsChannelClient.destroy():void");
    }

    public static void setMyselfChannelImplClass(String str) {
        sMyselfChannelImplClass = str;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onAppStateChanged(int i) {
        IWsChannelClient iWsChannelClient = this.mWsChannelImpl;
        if (iWsChannelClient != null) {
            iWsChannelClient.onAppStateChanged(i);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onNetworkStateChanged(int i) {
        IWsChannelClient iWsChannelClient = this.mWsChannelImpl;
        if (iWsChannelClient != null) {
            iWsChannelClient.onNetworkStateChanged(i);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void registerService(int i) {
        IWsChannelClient iWsChannelClient = this.mWsChannelImpl;
        if (iWsChannelClient != null) {
            iWsChannelClient.registerService(i);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void unregisterService(int i) {
        IWsChannelClient iWsChannelClient = this.mWsChannelImpl;
        if (iWsChannelClient != null) {
            iWsChannelClient.unregisterService(i);
        }
    }

    private void onConnectionInternal(JSONObject jSONObject) {
        IMessageHandler iMessageHandler = this.mMessageHandler;
        if (iMessageHandler != null) {
            iMessageHandler.onConnection(this, this.mChannelId, jSONObject);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onConnection(JSONObject jSONObject) {
        synchronized (this) {
            onConnectionInternal(jSONObject);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onMessage(byte[] bArr) {
        IMessageHandler iMessageHandler = this.mMessageHandler;
        if (iMessageHandler != null) {
            iMessageHandler.onMessage(this.mChannelId, bArr);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean sendMessage(WsChannelMsg wsChannelMsg) {
        IWsChannelClient iWsChannelClient = this.mWsChannelImpl;
        if (iWsChannelClient != null) {
            return iWsChannelClient.sendMessage(wsChannelMsg);
        }
        return false;
    }

    private Class<?> checkClass(String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cha1.WsChannelClient", "checkClass", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onMessage(WsChannelMsg wsChannelMsg) {
        IMessageHandler iMessageHandler = this.mMessageHandler;
        if (iMessageHandler != null) {
            iMessageHandler.onMessage(this.mChannelId, wsChannelMsg);
        }
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean sendMessage(byte[] bArr) {
        IWsChannelClient iWsChannelClient = this.mWsChannelImpl;
        if (iWsChannelClient != null) {
            return iWsChannelClient.sendMessage(bArr);
        }
        return false;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onParameterChange(Map<String, Object> map, List<String> list) {
        IWsChannelClient iWsChannelClient = this.mWsChannelImpl;
        if (iWsChannelClient != null) {
            iWsChannelClient.onParameterChange(map, list);
        }
        this.mUrls = list;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void openConnection(Map<String, Object> map, List<String> list) {
        IWsChannelClient iWsChannelClient = this.mWsChannelImpl;
        if (iWsChannelClient != null) {
            iWsChannelClient.openConnection(map, list);
        }
        this.mUrls = list;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void init(Context context, IWsChannelClient iWsChannelClient) {
        IWsChannelClient iWsChannelClient2 = this.mWsChannelImpl;
        if (iWsChannelClient2 != null) {
            try {
                iWsChannelClient2.init(context, iWsChannelClient);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cha1.WsChannelClient", "in", "java/lang/Throwable", ProfileManager.VERSION);
                if (!(this.mWsChannelImpl instanceof OkChannelImpl)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    OkChannelImpl okChannelImpl = new OkChannelImpl(this.mChannelId, this.mHandler);
                    this.mWsChannelImpl = okChannelImpl;
                    okChannelImpl.init(context, iWsChannelClient);
                    return;
                }
                throw th;
            }
        }
    }

    public static WsChannelClient newInstance(int i, IMessageHandler iMessageHandler, Handler handler) {
        return new WsChannelClient(i, iMessageHandler, handler);
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onServiceConnectEvent(int i, boolean z, String str) {
        IMessageHandler iMessageHandler = this.mMessageHandler;
        if (iMessageHandler != null) {
            iMessageHandler.onServiceConnectEvent(new ServiceConnectEvent(this.mChannelId, i, z, str));
        }
    }

    public WsChannelClient(int i, IMessageHandler iMessageHandler, Handler handler) {
        this.mChannelId = i;
        this.mMessageHandler = iMessageHandler;
        this.mHandler = handler;
        try {
            tryResolveMySelfChannelImpl();
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cha1.WsChannelClient", "<i", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cha1.WsChannelClient", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        if (this.mWsChannelImpl == null) {
            this.mWsChannelImpl = new OkChannelImpl(i, handler);
        }
    }
}
