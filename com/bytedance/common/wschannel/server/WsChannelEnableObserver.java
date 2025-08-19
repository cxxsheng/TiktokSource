package com.bytedance.common.wschannel.server;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.wschannel.WsChannelMultiProcessSharedProvider;
import com.bytedance.common.wschannel.WsChannelSettings;
import com.bytedance.common.wschannel.server.IEnableObserver;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;

/* loaded from: classes3.dex */
public class WsChannelEnableObserver implements IEnableObserver {
    public final Context mContext;
    public final Handler mHandler;
    public IEnableObserver.OnWsChannelEnableChangedObserver mObserver;
    public boolean mPushSdkEnabled;
    public ContentObserver mPushSdkEnabledObserver;

    public static void android_content_ContentResolver_fork_by_transmit_registerContentObserver(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
        if (contentObserver != null) {
            CallbackContextCarrier.captureAndSet(contentObserver);
        }
        com_bytedance_common_wschannel_server_WsChannelEnableObserver_768420144_android_content_ContentResolver_registerContentObserver(contentResolver, uri, z, contentObserver);
    }

    public static void com_bytedance_common_wschannel_server_WsChannelEnableObserver_768420144_android_content_ContentResolver_registerContentObserver(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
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
        extraInfo.setHashTokenValue(768420144);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.registerContentObserver(uri, z, contentObserver);
    }

    @Override // com.bytedance.common.wschannel.server.IEnableObserver
    public boolean isEnable() {
        return this.mPushSdkEnabled;
    }

    @Override // com.bytedance.common.wschannel.server.IEnableObserver
    public void startLoad() {
        loadPushSdkEnabled();
        this.mPushSdkEnabledObserver = new ContentObserver(this.mHandler) { // from class: com.bytedance.common.wschannel.server.WsChannelEnableObserver.1
            public AsyncContext _async_context;

            @Override // android.database.ContentObserver
            public void onChange(boolean z) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_bytedance_common_wschannel_server_WsChannelEnableObserver$1_fork_by_transmit_onChange(z);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_bytedance_common_wschannel_server_WsChannelEnableObserver$1_fork_by_transmit_onChange(boolean z) {
                Logger.debug();
                WsChannelEnableObserver.this.handlePushSdkEnabled();
            }
        };
        registerContentObservers();
    }

    public void handlePushSdkEnabled() {
        IEnableObserver.OnWsChannelEnableChangedObserver onWsChannelEnableChangedObserver;
        try {
            boolean z = this.mPushSdkEnabled;
            loadPushSdkEnabled();
            boolean z2 = this.mPushSdkEnabled;
            if (z != z2 && (onWsChannelEnableChangedObserver = this.mObserver) != null) {
                onWsChannelEnableChangedObserver.onWsChannelEnableChange(z2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.com.wsc4.ser4.WsChannelEnableObserver", "handlePushSdkEnabled", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    private void loadPushSdkEnabled() {
        try {
            boolean zIsEnable = WsChannelSettings.inst(this.mContext).isEnable();
            Logger.debug();
            if (zIsEnable != this.mPushSdkEnabled) {
                this.mPushSdkEnabled = zIsEnable;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelEnableObserver", "loadPushSdkEnabled", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private void registerContentObservers() {
        try {
            android_content_ContentResolver_fork_by_transmit_registerContentObserver(this.mContext.getContentResolver(), WsChannelMultiProcessSharedProvider.getContentUri(this.mContext, "frontier_enabled", "boolean"), true, this.mPushSdkEnabledObserver);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.com.wsc4.ser4.WsChannelEnableObserver", "registerContentObservers", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.common.wschannel.server.IEnableObserver
    public void setEnableListener(IEnableObserver.OnWsChannelEnableChangedObserver onWsChannelEnableChangedObserver) {
        this.mObserver = onWsChannelEnableChangedObserver;
    }

    public WsChannelEnableObserver(Context context, Handler handler) {
        this.mHandler = handler;
        this.mContext = context;
    }
}
