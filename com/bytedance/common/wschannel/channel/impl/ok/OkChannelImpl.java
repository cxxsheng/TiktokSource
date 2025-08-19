package com.bytedance.common.wschannel.channel.impl.ok;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.common.wschannel.WsChannelMultiProcessSharedProvider;
import com.bytedance.common.wschannel.WsChannelSdk;
import com.bytedance.common.wschannel.WsChannelSettings;
import com.bytedance.common.wschannel.channel.IWsChannelClient;
import com.bytedance.common.wschannel.channel.impl.ok.WsOkClient;
import com.bytedance.common.wschannel.channel.impl.ok.policy.RetryTimesPolicy;
import com.bytedance.common.wschannel.model.WsChannelMsg;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes46.dex */
public class OkChannelImpl implements IWsChannelClient, WeakHandler.IHandler {
    public static long sInitMSSdkMilliDuration;
    public final int mChannelId;
    public Map<String, Object> mConfigMap = new HashMap();
    public Context mContext;
    public Handler mHandler;
    public boolean mHasInit;
    public ContentObserver mOkChannelEnableObserver;
    public List<String> mUrls;
    public WsOkClient mWsClient;

    public static void android_content_ContentResolver_fork_by_transmit_registerContentObserver(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
        if (contentObserver != null) {
            CallbackContextCarrier.captureAndSet(contentObserver);
        }
        m393xb219ddd8(contentResolver, uri, z, contentObserver);
    }

    /* renamed from: com_bytedance_common_wschannel_channel_impl_ok_OkChannelImpl_-1151183105_android_content_ContentResolver_registerContentObserver, reason: not valid java name */
    public static void m393xb219ddd8(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
        if (HeliosOptimize.shouldSkip(100600, contentResolver)) {
            contentResolver.registerContentObserver(uri, z, contentObserver);
            return;
        }
        Object[] objArr = {uri, Boolean.valueOf(z), contentObserver};
        if (HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
            contentResolver.registerContentObserver(uri, z, contentObserver);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(-1151183105);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.registerContentObserver(uri, z, contentObserver);
    }

    public static void com_bytedance_common_wschannel_channel_impl_ok_OkChannelImpl_841522180_android_content_ContentResolver_unregisterContentObserver(ContentResolver contentResolver, ContentObserver contentObserver) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(contentObserver);
            return;
        }
        Object[] objArr = {contentObserver};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(contentObserver);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(841522180);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(contentObserver);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onConnection(JSONObject jSONObject) {
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onMessage(WsChannelMsg wsChannelMsg) {
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onMessage(byte[] bArr) {
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onServiceConnectEvent(int i, boolean z, String str) {
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean privateProtocolEnabled() {
        return false;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean privateProtocolProxyEnabled() {
        return false;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void registerService(int i) {
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean sendMessage(WsChannelMsg wsChannelMsg) {
        return false;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void unregisterService(int i) {
    }

    public static long getsInitMSSdkMilliDuration() {
        return sInitMSSdkMilliDuration;
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean isConnected() {
        return this.mWsClient.isConnected();
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void stopConnection() {
        this.mWsClient.stopConnect();
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void destroy() {
        this.mWsClient.destroy();
        unregisterObserver();
    }

    private void unregisterObserver() {
        try {
            Context context = this.mContext;
            if (context != null) {
                com_bytedance_common_wschannel_channel_impl_ok_OkChannelImpl_841522180_android_content_ContentResolver_unregisterContentObserver(context.getContentResolver(), this.mOkChannelEnableObserver);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cha1.im.ok.OkChannelImpl", "unr1obs1", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public boolean okChannelEnable(Context context) {
        return WsChannelSettings.inst(context).isOkChannelEnable();
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onNetworkStateChanged(int i) {
        if (!okChannelEnable(this.mContext)) {
            return;
        }
        this.mWsClient.onNetworkStateChanged(i);
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onAppStateChanged(int i) {
        if (!okChannelEnable(this.mContext)) {
            return;
        }
        WsOkClient wsOkClient = this.mWsClient;
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        wsOkClient.onAppStateChanged(z);
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public boolean sendMessage(byte[] bArr) {
        if (!okChannelEnable(this.mContext)) {
            return false;
        }
        return this.mWsClient.sendMessage(bArr);
    }

    private void observerSpChanged(Context context) {
        try {
            android_content_ContentResolver_fork_by_transmit_registerContentObserver(context.getContentResolver(), WsChannelMultiProcessSharedProvider.getContentUri(context, "key_ok_impl_enable", "boolean"), true, this.mOkChannelEnableObserver);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cha1.im.ok.OkChannelImpl", "observerSpChanged", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    private void initMSSdk(Context context) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.mobsec.metasec.ov.MSB");
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("a", Context.class, Integer.TYPE, Map.class), clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, new Object[]{context, 2, null});
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.com.wsc4.cha1.im.ok.OkChannelImpl", "initMSSdk", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                sInitMSSdkMilliDuration = System.currentTimeMillis() - jCurrentTimeMillis;
            }
        } catch (ClassNotFoundException e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.cha1.im.ok.OkChannelImpl", "initMSSdk", "java/lang/ClassNotFoundException", ProfileManager.VERSION);
            sInitMSSdkMilliDuration = -1L;
        }
    }

    public OkChannelImpl(int i, Handler handler) {
        this.mChannelId = i;
        this.mHandler = handler;
        this.mOkChannelEnableObserver = new ContentObserver(this.mHandler) { // from class: com.bytedance.common.wschannel.channel.impl.ok.OkChannelImpl.1
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_bytedance_common_wschannel_channel_impl_ok_OkChannelImpl$1_fork_by_transmit_onChange(z);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_bytedance_common_wschannel_channel_impl_ok_OkChannelImpl$1_fork_by_transmit_onChange(boolean z) {
                super.onChange(z);
                OkChannelImpl okChannelImpl = OkChannelImpl.this;
                if (okChannelImpl.okChannelEnable(okChannelImpl.mContext)) {
                    OkChannelImpl okChannelImpl2 = OkChannelImpl.this;
                    okChannelImpl2.openConnection(okChannelImpl2.mConfigMap, okChannelImpl2.mUrls);
                } else {
                    OkChannelImpl.this.stopConnection();
                }
            }
        };
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void onParameterChange(Map<String, Object> map, List<String> list) {
        if (map != null) {
            this.mConfigMap.putAll(map);
        }
        this.mUrls = list;
        if (!okChannelEnable(this.mContext)) {
            return;
        }
        this.mWsClient.onParameterChange(map, list);
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void openConnection(Map<String, Object> map, List<String> list) {
        if (map != null) {
            this.mConfigMap.putAll(map);
        }
        this.mUrls = list;
        if (!okChannelEnable(this.mContext)) {
            return;
        }
        this.mWsClient.connect(map, list);
    }

    @Override // com.bytedance.common.wschannel.channel.IWsChannelClient
    public void init(Context context, IWsChannelClient iWsChannelClient) {
        if (this.mHasInit) {
            return;
        }
        this.mHasInit = true;
        this.mContext = context.getApplicationContext();
        initMSSdk(context);
        WsOkClient.Builder builder = new WsOkClient.Builder(context);
        builder.retryPolicy(new RetryTimesPolicy(context));
        builder.heartBeatPolicy(WsChannelSdk.getHeartBeatPolicy(this.mChannelId));
        WsOkClient wsOkClientBuild = builder.build();
        this.mWsClient = wsOkClientBuild;
        wsOkClientBuild.setWsStatusListener(new WsStatusChangedListener(this.mContext, wsOkClientBuild, iWsChannelClient));
        observerSpChanged(context);
    }
}
