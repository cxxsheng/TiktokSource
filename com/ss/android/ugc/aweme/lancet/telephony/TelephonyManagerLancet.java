package com.ss.android.ugc.aweme.lancet.telephony;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Build;
import android.os.Handler;
import android.telephony.PhoneStateListener;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import androidx.core.content.ContextCompat;
import com.bytedance.apm.ApmAgent;
import com.bytedance.article.common.monitor.stack.ExceptionMonitor;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import me.ele.lancet.base.Origin;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public class TelephonyManagerLancet {
    public static LocalHelper sInstance;
    public static TelephonyManagerLancetSwitcher sLancetSwitcher = getSwitcherSetting();
    public static final AtomicBoolean sInitialized = new AtomicBoolean(false);

    /* loaded from: classes41.dex */
    public static class LocalHelper {
        public final AtomicInteger mEqualCount;
        public volatile int mLastDefaultDataSubId;
        public PhoneStateListener mListener;
        public final AtomicInteger mNetworkType;
        public TelephonyManager mTelephonyManager;

        public static void com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet$LocalHelper_302813665_android_telephony_TelephonyManager_listen(TelephonyManager telephonyManager, PhoneStateListener phoneStateListener, int i) {
            if (HeliosOptimize.shouldSkip(100913, telephonyManager)) {
                telephonyManager.listen(phoneStateListener, i);
                return;
            }
            Object[] objArr = {phoneStateListener, Integer.valueOf(i)};
            if (HeliosOptimize.shouldSkip(100913, telephonyManager, objArr)) {
                telephonyManager.listen(phoneStateListener, i);
                return;
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/PhoneStateListener;I)V");
            extraInfo.setHashTokenValue(302813665);
            extraInfo.psm = 0;
            if (heliosApiHook.preInvoke(100913, "android/telephony/TelephonyManager", "listen", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
                return;
            }
            telephonyManager.listen(phoneStateListener, i);
        }

        private ConnectivityManager.NetworkCallback createNetworkCallback() {
            return new ConnectivityManager.NetworkCallback() { // from class: com.ss.android.ugc.aweme.lancet.telephony.TelephonyManagerLancet.LocalHelper.1
                public AsyncContext _async_context;

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onAvailable(Network network) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet$LocalHelper$1_fork_by_transmit_onAvailable(network);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                @Override // android.net.ConnectivityManager.NetworkCallback
                public void onLost(Network network) {
                    super.onLost(network);
                    LocalHelper.this.setNetworkType(-1);
                }

                public void com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet$LocalHelper$1_fork_by_transmit_onAvailable(Network network) {
                    super.onAvailable(network);
                    int defaultDataSubscriptionId = SubscriptionManager.getDefaultDataSubscriptionId();
                    if (defaultDataSubscriptionId != LocalHelper.this.mLastDefaultDataSubId) {
                        LocalHelper.this.listenPhoneState(defaultDataSubscriptionId);
                    }
                }
            };
        }

        private PhoneStateListener createPhoneStateListener() {
            return new PhoneStateListener() { // from class: com.ss.android.ugc.aweme.lancet.telephony.TelephonyManagerLancet.LocalHelper.2
                @Override // android.telephony.PhoneStateListener
                public void onDataConnectionStateChanged(int i, int i2) {
                    super.onDataConnectionStateChanged(i, i2);
                    LocalHelper.this.mNetworkType.set(i2);
                }
            };
        }

        public int getNetworkType() {
            return this.mNetworkType.get();
        }

        private boolean grantedReadPhoneState() {
            if (ContextCompat.checkSelfPermission(ApplicationHolder.getApplication(), "android.permission.READ_PHONE_STATE") == 0) {
                return true;
            }
            return false;
        }

        public void initialize() {
            LocalThread.getHandler().post(new Runnable() { // from class: X.1A0m
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$initialize$0();
                }
            });
        }

        public LocalHelper() {
            this.mEqualCount = new AtomicInteger(0);
            this.mNetworkType = new AtomicInteger(-1);
            this.mLastDefaultDataSubId = -1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$initialize$0() {
            try {
                initialize(ApplicationHolder.getApplication());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.tel1.tel3", "lam73", "java/lang/Exception", ProfileManager.VERSION);
                TelephonyManagerLancet.sLancetSwitcher.enabled = false;
                ExceptionMonitor.ensureNotReachHere(e);
            }
        }

        public void setNetworkType(int i) {
            this.mNetworkType.set(i);
        }

        private void initialize(Context context) {
            this.mLastDefaultDataSubId = -1;
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            this.mTelephonyManager = (TelephonyManager) context.getSystemService("phone");
            listenPhoneState(SubscriptionManager.getDefaultDataSubscriptionId());
            NetworkRequest.Builder builder = new NetworkRequest.Builder();
            builder.addCapability(12).addTransportType(0);
            connectivityManager.registerNetworkCallback(builder.build(), createNetworkCallback());
        }

        public void listenPhoneState(int i) {
            this.mTelephonyManager = this.mTelephonyManager.createForSubscriptionId(i);
            this.mLastDefaultDataSubId = i;
            if (Build.VERSION.SDK_INT < 30 || grantedReadPhoneState()) {
                Integer networkType = TelephonyManagerEntry.getNetworkType(this.mTelephonyManager, TokenCert.with("bpea-target_api_level_compatible"));
                if (networkType == null) {
                    networkType = 0;
                }
                this.mNetworkType.set(networkType.intValue());
            }
            PhoneStateListener phoneStateListener = this.mListener;
            if (phoneStateListener != null) {
                com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet$LocalHelper_302813665_android_telephony_TelephonyManager_listen(this.mTelephonyManager, phoneStateListener, 0);
            } else {
                this.mListener = createPhoneStateListener();
            }
            com_ss_android_ugc_aweme_lancet_telephony_TelephonyManagerLancet$LocalHelper_302813665_android_telephony_TelephonyManager_listen(this.mTelephonyManager, this.mListener, 64);
        }

        public void checkType(int i, int i2) {
            if (i != i2 && i2 != 0) {
                report(i, i2);
            } else {
                if (this.mEqualCount.incrementAndGet() < 2000) {
                    return;
                }
                report(i, i2);
            }
        }

        private void report(int i, int i2) {
            boolean z;
            String str;
            synchronized (this) {
                int i3 = 1;
                if (i != i2 && i2 != 0) {
                    z = false;
                } else {
                    z = true;
                }
                try {
                    JSONObject jSONObject = new JSONObject();
                    if (z) {
                        str = "equal";
                    } else {
                        str = "non_equal";
                    }
                    jSONObject.put(PushMessageHelper.ERROR_TYPE, str);
                    JSONObject jSONObject2 = new JSONObject();
                    if (z) {
                        i3 = this.mEqualCount.get();
                    }
                    jSONObject2.put("count", i3);
                    jSONObject2.put("local_type", i);
                    jSONObject2.put("sys_type", i2);
                    ApmAgent.monitorEvent("get_network_type_error", jSONObject, jSONObject2, null);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.tel1.tel3", "r", "org/json/JSONException", ProfileManager.VERSION);
                }
                this.mEqualCount.set(0);
            }
        }
    }

    /* loaded from: classes3.dex */
    public static class LocalThread extends TransmitHandlerThread {
        public static Handler sHandler;
        public static LocalThread sInstance;
        public CallbackRunnable _d_p;

        public LocalThread() {
            super("Telephony.lancet", 0);
        }

        public static Handler getHandler() {
            Handler handler;
            synchronized (LocalThread.class) {
                ensureThreadLocked();
                handler = sHandler;
            }
            return handler;
        }

        public static void ensureThreadLocked() {
            if (sInstance == null) {
                LocalThread localThread = new LocalThread();
                sInstance = localThread;
                ThreadMethodProxy.start(localThread);
                TransmitHandler transmitHandler = new TransmitHandler(sInstance.getLooper());
                QmiHandler.setName2(transmitHandler, "TelephonyManagerLancet$LocalThread_ensureThreadLocked_sHandler");
                sHandler = transmitHandler;
            }
        }
    }

    public static LocalHelper getLocalHelper() {
        if (sInstance == null) {
            synchronized (TelephonyManagerLancet.class) {
                if (sInstance == null) {
                    sInstance = new LocalHelper();
                }
            }
        }
        return sInstance;
    }

    public static TelephonyManagerLancetSwitcher getSwitcherSetting() {
        TelephonyManagerLancetSwitcher telephonyManagerLancetSwitcher = (TelephonyManagerLancetSwitcher) SettingsManager.getInstance().getValueSafely("TelephonyManagerLancet_switcher_settings_test", TelephonyManagerLancetSwitcher.class, TelephonyManagerLancetSwitcherSettings.VALUE);
        if (telephonyManagerLancetSwitcher == null) {
            return new TelephonyManagerLancetSwitcher();
        }
        return telephonyManagerLancetSwitcher;
    }

    public int getDataNetworkType() {
        try {
            return ((Integer) Origin.call()).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.tel1.tel2", "gdnetty", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }

    public int getNetworkType() {
        try {
            if (sLancetSwitcher.enabled && Build.VERSION.SDK_INT >= sLancetSwitcher.sdkVersion) {
                if (!sInitialized.getAndSet(true)) {
                    getLocalHelper().initialize();
                }
                int networkType = getLocalHelper().getNetworkType();
                if (networkType != -1) {
                    if (sLancetSwitcher.localCheckEnabled) {
                        getLocalHelper().checkType(networkType, ((Integer) Origin.call()).intValue());
                        return networkType;
                    }
                    return networkType;
                }
                int iIntValue = ((Integer) Origin.call()).intValue();
                getLocalHelper().setNetworkType(iIntValue);
                return iIntValue;
            }
            return ((Integer) Origin.call()).intValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.tel1.tel2", "gnetty", "java/lang/Exception", ProfileManager.VERSION);
            return 0;
        }
    }
}
