package com.ss.android.ugc.aweme.lancet.privacy.location;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiInfo;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import me.ele.lancet.base.Origin;

/* loaded from: classes14.dex */
public class LocationSensitiveApiProxy extends BroadcastReceiver {
    public AsyncContext _async_context;
    public volatile long cacheTimestamp;
    public volatile WifiInfo cachedObject;

    public static class InstanceHolder {
        public static final LocationSensitiveApiProxy INSTANCE = new LocationSensitiveApiProxy();
    }

    public void com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_fork_by_transmit_onReceive(Context context, Intent intent) {
        com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_fork_by_transmit_onReceive(context, intent);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    public LocationSensitiveApiProxy() {
    }

    public static LocationSensitiveApiProxy getInstance() {
        return InstanceHolder.INSTANCE;
    }

    public WifiInfo cacheData() {
        return this.cachedObject;
    }

    public void invalidateCache() {
        this.cachedObject = null;
        this.cacheTimestamp = 0L;
    }

    public boolean cacheValid() {
        if (System.currentTimeMillis() < this.cacheTimestamp + ConnectionInfoFrequencySettings.duration() && this.cachedObject != null) {
            return true;
        }
        return false;
    }

    public WifiInfo getConnectionInfo() {
        if (ConnectionInfoFrequencySettings.enable()) {
            LocationSensitiveApiProxy locationSensitiveApiProxy = getInstance();
            synchronized (LocationSensitiveApiProxy.class) {
                if (locationSensitiveApiProxy.cacheValid()) {
                    return locationSensitiveApiProxy.cacheData();
                }
                WifiInfo wifiInfo = (WifiInfo) Origin.call();
                locationSensitiveApiProxy.cacheData(wifiInfo);
                return wifiInfo;
            }
        }
        return (WifiInfo) Origin.call();
    }

    public void cacheData(WifiInfo wifiInfo) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        this.cachedObject = wifiInfo;
        this.cacheTimestamp = jCurrentTimeMillis;
    }

    public static void registerBroadcasts(Application application) throws Exception {
        boolean z;
        IntentFilter intentFilter = new IntentFilter();
        if (ConnectionInfoFrequencySettings.enableNetworkState()) {
            intentFilter.addAction("android.net.wifi.RSSI_CHANGED");
            z = true;
        } else {
            z = false;
        }
        if (ConnectionInfoFrequencySettings.enableNetworkState()) {
            intentFilter.addAction("android.net.wifi.STATE_CHANGE");
        } else if (!z) {
            return;
        }
        GlobalProxyLancet.com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(application, getInstance(), intentFilter);
    }

    public void com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy__onReceive$___twin___(Context context, Intent intent) {
        if (intent.getAction().equals("android.net.wifi.STATE_CHANGE") || intent.getAction().equals("android.net.wifi.RSSI_CHANGED")) {
            synchronized (LocationSensitiveApiProxy.class) {
                invalidateCache();
            }
        }
    }

    public static void com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(LocationSensitiveApiProxy locationSensitiveApiProxy, Context context, Intent intent) {
        AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
        LocationManagerLancet.dealWithLocationEnableChanged(intent);
        com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(locationSensitiveApiProxy, context, intent);
    }

    public static void com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(LocationSensitiveApiProxy locationSensitiveApiProxy, Context context, Intent intent) {
        if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
            PlayerJatoHelper.onReceiverReceive();
        }
        locationSensitiveApiProxy.com_ss_android_ugc_aweme_lancet_privacy_location_LocationSensitiveApiProxy__onReceive$___twin___(context, intent);
    }
}
