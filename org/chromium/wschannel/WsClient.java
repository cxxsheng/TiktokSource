package org.chromium.wschannel;

import X.C1HW5;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IMessageReceiveListener;
import com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.net.CronetEngine;
import com.ttnet.org.chromium.net.TTWebsocketConnection;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;
import org.chromium.CronetClient;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public class WsClient implements IWsClient {
    public static CronetEngine mCronetEngine;
    public C1HW5 mCallback = new TTWebsocketConnection.Callback() { // from class: X.1HW5
        @Override // com.ttnet.org.chromium.net.TTWebsocketConnection.Callback
        public final void onFeedbackLog(TTWebsocketConnection tTWebsocketConnection, String str) {
            IMessageReceiveListener iMessageReceiveListener = this.LIZ.mListener;
            if (iMessageReceiveListener != null) {
                iMessageReceiveListener.onFeedBackLog(str);
            }
        }

        @Override // com.ttnet.org.chromium.net.TTWebsocketConnection.Callback
        public final void onConnectionStateChanged(TTWebsocketConnection tTWebsocketConnection, int i, String str) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("state", this.LIZ.cronetToWsStateAdapter(i));
                jSONObject.put("url", str);
                IMessageReceiveListener iMessageReceiveListener = this.LIZ.mListener;
                if (iMessageReceiveListener != null) {
                    iMessageReceiveListener.onConnection(i, str, jSONObject);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // com.ttnet.org.chromium.net.TTWebsocketConnection.Callback
        public final void onMessageReceived(TTWebsocketConnection tTWebsocketConnection, ByteBuffer byteBuffer, int i) {
            byte[] bArr = new byte[byteBuffer.capacity()];
            if (i != 1 && i != 2) {
                i = 0;
            }
            try {
                byteBuffer.get(bArr);
                IMessageReceiveListener iMessageReceiveListener = this.LIZ.mListener;
                if (iMessageReceiveListener != null) {
                    iMessageReceiveListener.onMessage(bArr, i);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // com.ttnet.org.chromium.net.TTWebsocketConnection.Callback
        public final void onConnectionError(TTWebsocketConnection tTWebsocketConnection, int i, String str, String str2) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("url", str);
                jSONObject.put("error", str2);
                IMessageReceiveListener iMessageReceiveListener = this.LIZ.mListener;
                if (iMessageReceiveListener != null) {
                    iMessageReceiveListener.onConnection(i, str, jSONObject);
                }
            } catch (Throwable unused) {
            }
        }

        @Override // com.ttnet.org.chromium.net.TTWebsocketConnection.Callback
        public final void onTrafficChanged(TTWebsocketConnection tTWebsocketConnection, String str, long j, long j2, boolean z) {
            try {
                C20341314bo.LIZ().LIZIZ(str, j, j2, z);
            } catch (Throwable unused) {
            }
        }
    };
    public IMessageReceiveListener mListener;
    public TTWebsocketConnection mWebsocketConnection;

    public int cronetToWsStateAdapter(int i) {
        if (i == -1) {
            return 0;
        }
        if (i == 0) {
            return 1;
        }
        if (i == 1) {
            return 5;
        }
        return i;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient
    public boolean isConnected() {
        TTWebsocketConnection tTWebsocketConnection = this.mWebsocketConnection;
        if (tTWebsocketConnection == null) {
            return false;
        }
        return tTWebsocketConnection.isConnected();
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient
    public void stopConnection() {
        TTWebsocketConnection tTWebsocketConnection = this.mWebsocketConnection;
        if (tTWebsocketConnection != null) {
            tTWebsocketConnection.stopConnection();
            this.mWebsocketConnection.destroyConnection();
        }
    }

    private CronetEngine getCronetEngine() {
        Logger.debug();
        try {
            loadCronetKernel();
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            Logger.debug();
        }
        return CronetClient.getCronetEngine();
    }

    public static void loadCronetKernel() throws IllegalAccessException, InstantiationException {
        Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ttnet.TTNetInit").newInstance();
        Reflect.on(objNewInstance).call("getInitCompletedLatch");
        Reflect.on(objNewInstance).call("preInitCronetKernel");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1HW5] */
    public WsClient(IMessageReceiveListener iMessageReceiveListener) {
        if (mCronetEngine == null) {
            mCronetEngine = getCronetEngine();
        }
        this.mListener = iMessageReceiveListener;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient
    public boolean sendMessage(byte[] bArr, int i) {
        Logger.debug();
        if (this.mWebsocketConnection == null) {
            return false;
        }
        if (i == 2) {
            ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
            byteBufferAllocateDirect.put(bArr);
            this.mWebsocketConnection.asyncSendBinary(byteBufferAllocateDirect);
            return true;
        }
        if (i == 1) {
            this.mWebsocketConnection.asyncSendText(new String(bArr, "UTF-8"));
            return true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unsupported message type: ");
        sb.append(i);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient
    public void onParameterChange(Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2) {
        TTWebsocketConnection tTWebsocketConnection = this.mWebsocketConnection;
        if (tTWebsocketConnection != null) {
            tTWebsocketConnection.stopConnection();
            this.mWebsocketConnection.destroyConnection();
        }
        openConnection(map, map2, list, z, z2);
    }

    @Override // com.bytedance.frameworks.baselib.network.http.cronet.websocket.IWsClient
    public void openConnection(Map<String, String> map, Map<String, String> map2, List<String> list, boolean z, boolean z2) {
        if (list != null && list.size() > 0) {
            Logger.debug();
            TTWebsocketConnection.Builder builderNewWebsocketConnectionBuilder = mCronetEngine.newWebsocketConnectionBuilder(this.mCallback, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor());
            builderNewWebsocketConnectionBuilder.setUrlList(list);
            if (map != null && !map.isEmpty()) {
                builderNewWebsocketConnectionBuilder.setCustomizedParams(map);
            }
            if (map2 != null && !map2.isEmpty()) {
                builderNewWebsocketConnectionBuilder.setCustomizedHeaders(map2);
            }
            builderNewWebsocketConnectionBuilder.setSharedConnection(z);
            builderNewWebsocketConnectionBuilder.useFrontierProtocol(z2);
            TTWebsocketConnection tTWebsocketConnectionBuild = builderNewWebsocketConnectionBuilder.build();
            this.mWebsocketConnection = tTWebsocketConnectionBuild;
            tTWebsocketConnectionBuild.startConnection();
            return;
        }
        throw new IllegalArgumentException("urls size <= 0 !!!");
    }
}
