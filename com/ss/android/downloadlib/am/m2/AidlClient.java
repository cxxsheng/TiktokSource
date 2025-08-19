package com.ss.android.downloadlib.am.m2;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.os.IBinder;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.am.m2.IAidlService;
import com.ss.android.socialbase.appdownloader.util.DecryptUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AidlClient {
    public static String ACTION = "";
    public static String MARKET = "";
    public static String PACKAGE = "";
    public static volatile AidlClient mInstance;
    public boolean bindWaivePriority;
    public volatile boolean bindingService;
    public Context mContext;
    public IAidlService mServerClient;
    public boolean bSupportAidl = true;
    public final List<Pair<AidlMsg, ICallback>> mRequestCache = new ArrayList();
    public final List<OnServiceConnectedChangeListener> mServiceConnectedChangeListeners = new ArrayList();
    public final ServiceConnection mServiceConnection = new ServiceConnection() { // from class: com.ss.android.downloadlib.am.m2.AidlClient.1
        public AsyncContext _async_context;

        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_ss_android_downloadlib_am_m2_AidlClient$1_fork_by_transmit_onServiceConnected(componentName, iBinder);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            synchronized (AidlClient.this.syncObject) {
                AidlClient.this.setBindingService(false);
                AidlClient aidlClient = AidlClient.this;
                aidlClient.mServerClient = null;
                Iterator<OnServiceConnectedChangeListener> it = aidlClient.mServiceConnectedChangeListeners.iterator();
                while (it.hasNext()) {
                    it.next().onDisConnected();
                }
            }
        }

        public void com_ss_android_downloadlib_am_m2_AidlClient$1_fork_by_transmit_onServiceConnected(ComponentName componentName, IBinder iBinder) {
            synchronized (AidlClient.this.syncObject) {
                AidlClient.this.setBindingService(false);
                AidlClient.this.mServerClient = IAidlService.Stub.asInterface(iBinder);
                AidlClient.this.doCachedRequest();
                Iterator<OnServiceConnectedChangeListener> it = AidlClient.this.mServiceConnectedChangeListeners.iterator();
                while (it.hasNext()) {
                    it.next().onConnected();
                }
            }
        }
    };
    public String mSourceInfo = "";
    public final Object syncObject = new Object();

    public interface OnServiceConnectedChangeListener {
        void onConnected();

        void onDisConnected();
    }

    public boolean isBindingService() {
        return this.bindingService;
    }

    public static AidlClient getInstance() {
        if (mInstance == null) {
            synchronized (AidlClient.class) {
                if (mInstance == null) {
                    mInstance = new AidlClient();
                }
            }
        }
        return mInstance;
    }

    public void onDestroy() {
        if (this.mServerClient != null) {
            this.mContext.unbindService(this.mServiceConnection);
            this.mServerClient = null;
        }
        this.mServiceConnectedChangeListeners.clear();
        this.mRequestCache.clear();
    }

    public void doCachedRequest() {
        for (Pair<AidlMsg, ICallback> pair : this.mRequestCache) {
            try {
                this.mServerClient.doAction((AidlMsg) pair.first, (ICallback) pair.second);
            } catch (RemoteException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.am.m2.AidlClient", "doCachedRequest", "android/os/RemoteException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        this.mRequestCache.clear();
    }

    public void setBindingService(boolean z) {
        this.bindingService = z;
    }

    public Intent getExplicitIntent(Context context) {
        Intent intent = new Intent();
        intent.setAction(ACTION);
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.size() != 1) {
            return null;
        }
        Iterator<ResolveInfo> it = listQueryIntentServices.iterator();
        while (it.hasNext()) {
            ServiceInfo serviceInfo = it.next().serviceInfo;
            String str = serviceInfo.packageName;
            String str2 = serviceInfo.name;
            if (MARKET.equals(str)) {
                ComponentName componentName = new ComponentName(str, str2);
                Intent intent2 = new Intent(intent);
                intent2.setComponent(componentName);
                return intent2;
            }
        }
        return null;
    }

    public void doAction(AidlMsg aidlMsg, ICallback iCallback) {
        synchronized (this.syncObject) {
            aidlMsg.sourceApk = PACKAGE;
            if (TextUtils.isEmpty(aidlMsg.sourceApkInfo)) {
                aidlMsg.sourceApkInfo = this.mSourceInfo;
            }
            IAidlService iAidlService = this.mServerClient;
            if (iAidlService != null) {
                try {
                    iAidlService.doAction(aidlMsg, iCallback);
                } catch (RemoteException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.am.m2.AidlClient", "doact", "android/os/RemoteException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            } else if (isBindingService() || init(this.mContext, this.bindWaivePriority)) {
                this.mRequestCache.add(Pair.create(aidlMsg, iCallback));
            }
        }
    }

    public boolean init(Context context, boolean z) {
        JSONObject tTDownloaderAdSettings;
        String strOptString;
        if (TextUtils.isEmpty(ACTION)) {
            IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
            if (iAdSDKSettingsProvider != null) {
                tTDownloaderAdSettings = iAdSDKSettingsProvider.getTTDownloaderAdSettings();
                if (tTDownloaderAdSettings != null) {
                    strOptString = tTDownloaderAdSettings.optString("s");
                }
                ACTION = DecryptUtils.decrypt(tTDownloaderAdSettings.optString("q"), strOptString);
                MARKET = DecryptUtils.decrypt(tTDownloaderAdSettings.optString("u"), strOptString);
                PACKAGE = DecryptUtils.decrypt(tTDownloaderAdSettings.optString("w"), strOptString);
            } else {
                tTDownloaderAdSettings = null;
            }
            strOptString = "";
            ACTION = DecryptUtils.decrypt(tTDownloaderAdSettings.optString("q"), strOptString);
            MARKET = DecryptUtils.decrypt(tTDownloaderAdSettings.optString("u"), strOptString);
            PACKAGE = DecryptUtils.decrypt(tTDownloaderAdSettings.optString("w"), strOptString);
        }
        this.bindWaivePriority = z;
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            this.mContext = applicationContext;
            if (applicationContext == null) {
                return true;
            }
            if (TextUtils.isEmpty(PACKAGE)) {
                PACKAGE = this.mContext.getPackageName();
            }
            if (this.mServerClient == null && !isBindingService()) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(this.mContext, getExplicitIntent(context), this.mServiceConnection, 33);
            }
        }
        return true;
    }
}
