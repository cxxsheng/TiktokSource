package com.tt.miniapp.websocket.task.base;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.request.IWebSocketInterceptor;
import com.bytedance.bdp.appbase.service.protocol.request.entity.SocketRequest;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.websocket.common.IWebSocketTask;
import com.tt.miniapp.websocket.common.WSRequest;
import com.tt.miniapp.websocket.common.WsStatusListener;
import com.tt.miniapp.websocket.interceptor.CommonHeaderInterceptor;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import okio.ByteString;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class BaseWebSocketTask implements IWebSocketTask {
    public String TAG;
    public BdpAppContext mAppContext;
    public final LinkedList<IWebSocketInterceptor> mInterceptors;
    public String mLogUrl;
    public volatile WsStatusListener mStatusListener;
    public WSRequest mWSRequest;
    public volatile String mTransportProtocol = "unknown";
    public int mCurrentStatus = -1;

    public abstract void startConnectReal();

    public abstract void stopConnectReal(int i, String str, SocketRequest.OperateTask.Callback callback);

    @Override // com.tt.miniapp.websocket.common.IWebSocketTask
    public WSRequest getRequest() {
        return this.mWSRequest;
    }

    @Override // com.tt.miniapp.websocket.common.IWebSocketTask
    public final String getTransportProtocol() {
        return this.mTransportProtocol;
    }

    public synchronized int getCurrentStatus() {
        return this.mCurrentStatus;
    }

    public final void onConnecting() {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "onConnecting... ", this.mLogUrl);
        }
    }

    private void doIntercept() {
        if (!this.mInterceptors.isEmpty()) {
            Iterator<IWebSocketInterceptor> it = this.mInterceptors.iterator();
            while (it.hasNext()) {
                IWebSocketInterceptor next = it.next();
                BdpAppContext bdpAppContext = this.mAppContext;
                WSRequest wSRequest = this.mWSRequest;
                String strInterceptUrl = next.interceptUrl(bdpAppContext, wSRequest.url, wSRequest.extra);
                if (strInterceptUrl != null) {
                    this.mWSRequest.url = strInterceptUrl;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("【");
                    sb.append(hashCode());
                    sb.append("(");
                    sb.append(strInterceptUrl);
                    sb.append(")】");
                    String strRelease = StringBuilderCache.release(sb);
                    this.mLogUrl = strRelease;
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d(this.TAG, "after interception, url:", strRelease);
                    }
                }
                BdpAppContext bdpAppContext2 = this.mAppContext;
                WSRequest wSRequest2 = this.mWSRequest;
                JSONObject jSONObjectInterceptHeader = next.interceptHeader(bdpAppContext2, wSRequest2.header, wSRequest2.extra);
                if (jSONObjectInterceptHeader != null) {
                    this.mWSRequest.header = jSONObjectInterceptHeader;
                    if (DebugUtil.DEBUGLOG) {
                        BdpLogger.d(this.TAG, "after interception, header:", jSONObjectInterceptHeader);
                    }
                }
            }
        }
    }

    @Override // com.tt.miniapp.websocket.common.IWebSocketTask
    public final void startConnect() {
        if (!NetUtil.isConnect(this.mAppContext.getApplicationContext())) {
            BdpLogger.w(this.TAG, "network not connected", this.mLogUrl);
            if (this.mWSRequest != null) {
                onFailed(new Exception(String.format("connect to \"%s\" Failed: Error in connection establishment.", this.mWSRequest.url)));
            } else {
                onFailed(new Exception("connect failed: Error in connection establishment."));
            }
            if (this.mAppContext.getAppInfo().isGame()) {
                onDisconnected(-1, "connect failed: Error in connection establishment.");
                return;
            }
            return;
        }
        if (isWsConnected()) {
            BdpLogger.w(this.TAG, "already connected", this.mLogUrl);
            return;
        }
        if (getCurrentStatus() == 0) {
            BdpLogger.w(this.TAG, "connecting now", this.mLogUrl);
            return;
        }
        synchronized (this) {
            if (getCurrentStatus() == 0) {
                BdpLogger.w(this.TAG, "connecting now", this.mLogUrl);
                return;
            }
            setCurrentStatus(0);
            try {
                doIntercept();
            } catch (RuntimeException e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.web3.ta.ba.bas138", "startConnect", "java/lang/RuntimeException", ProfileManager.VERSION);
                onFailed(e);
            }
            BdpLogger.i(this.TAG, "startConnect:", this.mLogUrl, this.mWSRequest.header);
            startConnectReal();
        }
    }

    @Override // com.tt.miniapp.websocket.common.IWebSocketTask
    public final void setStatusListener(WsStatusListener wsStatusListener) {
        this.mStatusListener = wsStatusListener;
    }

    private synchronized void setCurrentStatus(int i) {
        this.mCurrentStatus = i;
    }

    @Override // com.tt.miniapp.websocket.common.IWebSocketTask
    public final void addInterceptors(IWebSocketInterceptor... iWebSocketInterceptorArr) {
        this.mInterceptors.addAll(Arrays.asList(iWebSocketInterceptorArr));
    }

    public final void onFailed(Throwable th) {
        String stackTraceString;
        if (DebugUtil.DEBUGLOG) {
            String str = this.TAG;
            Object[] objArr = new Object[3];
            objArr[0] = "onFailure:";
            objArr[1] = this.mLogUrl;
            if (th != null) {
                stackTraceString = Log.getStackTraceString(th);
            } else {
                stackTraceString = "";
            }
            objArr[2] = stackTraceString;
            BdpLogger.d(str, objArr);
        }
        WsStatusListener wsStatusListener = this.mStatusListener;
        if (wsStatusListener == null) {
            return;
        }
        wsStatusListener.onFailure(th);
    }

    public final void onReceivedMessage(byte[] bArr) {
        if (DebugUtil.DEBUGLOG) {
            String str = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage byte:『");
            sb.append(Arrays.toString(bArr));
            sb.append("』");
            sb.append(this.mLogUrl);
            BdpLogger.d(str, StringBuilderCache.release(sb));
        }
        WsStatusListener wsStatusListener = this.mStatusListener;
        if (wsStatusListener == null) {
            return;
        }
        wsStatusListener.onMessage(bArr);
    }

    public final void onReceivedMessage(String str) {
        if (DebugUtil.DEBUGLOG) {
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMessage text:『");
            sb.append(str);
            sb.append("』");
            sb.append(this.mLogUrl);
            BdpLogger.d(str2, StringBuilderCache.release(sb));
        }
        WsStatusListener wsStatusListener = this.mStatusListener;
        if (wsStatusListener == null) {
            return;
        }
        wsStatusListener.onMessage(str);
    }

    public final void onDisconnected(int i, String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, String.format(Locale.getDefault(), "onClosed:『%d：%s』", Integer.valueOf(i), str), this.mLogUrl);
        }
        setCurrentStatus(-1);
        WsStatusListener wsStatusListener = this.mStatusListener;
        if (wsStatusListener == null) {
            return;
        }
        wsStatusListener.onClosed(i, str);
    }

    public final void onDisconnecting(int i, String str) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, String.format(Locale.getDefault(), "onClosing:『%d：%s』", Integer.valueOf(i), str), this.mLogUrl);
        }
        WsStatusListener wsStatusListener = this.mStatusListener;
        if (wsStatusListener == null) {
            return;
        }
        wsStatusListener.onClosing(i, str);
    }

    @Override // com.tt.miniapp.websocket.common.IWebSocketTask
    public void sendMessage(ByteString byteString, SocketRequest.OperateTask.Callback callback) {
        if (!isWsConnected()) {
            callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.WsNotConnect);
        } else if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "send byte msg:『", byteString.base64(), "』", this.mLogUrl);
        }
    }

    public BaseWebSocketTask(BdpAppContext bdpAppContext, WSRequest wSRequest) {
        LinkedList<IWebSocketInterceptor> linkedList = new LinkedList<>();
        this.mInterceptors = linkedList;
        this.mAppContext = bdpAppContext;
        this.mWSRequest = wSRequest;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("【");
        sb.append(hashCode());
        sb.append("(");
        sb.append(this.mWSRequest.url);
        sb.append(")】");
        this.mLogUrl = StringBuilderCache.release(sb);
        linkedList.add(new CommonHeaderInterceptor());
    }

    public final void onConnected(JSONObject jSONObject, String str) {
        if (DebugUtil.DEBUGLOG) {
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('\n');
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("\nTransportProtocol：");
            sb2.append(str);
            BdpLogger.d(str2, "onOpen:", this.mLogUrl, StringBuilderCache.release(sb), StringBuilderCache.release(sb2));
        }
        setCurrentStatus(1);
        this.mTransportProtocol = str;
        WsStatusListener wsStatusListener = this.mStatusListener;
        if (wsStatusListener == null) {
            return;
        }
        wsStatusListener.onOpen(jSONObject);
    }

    @Override // com.tt.miniapp.websocket.common.IWebSocketTask
    public void sendMessage(String str, SocketRequest.OperateTask.Callback callback) {
        if (!isWsConnected()) {
            callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.WsNotConnect);
            return;
        }
        if (DebugUtil.DEBUGLOG) {
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("send text msg: 『");
            sb.append(str);
            sb.append("』");
            sb.append(this.mLogUrl);
            BdpLogger.d(str2, StringBuilderCache.release(sb));
        }
    }

    @Override // com.tt.miniapp.websocket.common.IWebSocketTask
    public void stopConnect(int i, String str, SocketRequest.OperateTask.Callback callback) {
        if (DebugUtil.DEBUGLOG) {
            String str2 = this.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stopConnect:『");
            sb.append(i);
            sb.append("：");
            sb.append(str);
            sb.append("』");
            sb.append(this.mLogUrl);
            BdpLogger.d(str2, StringBuilderCache.release(sb));
        }
        if (getCurrentStatus() != -1) {
            stopConnectReal(i, str, callback);
            setCurrentStatus(-1);
        } else {
            if (callback == null) {
                return;
            }
            callback.onOperateFail(SocketRequest.OperateTask.OperationFailType.WsNotConnect, "already disconnect");
        }
    }
}
