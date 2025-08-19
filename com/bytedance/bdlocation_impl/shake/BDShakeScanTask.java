package com.bytedance.bdlocation_impl.shake;

import O.O;
import X.C21762219zV;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.client.LocationOption;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.scan.bluetooth.BDBleInfo;
import com.bytedance.bdlocation.scan.bluetooth.BluetoothInfoManager;
import com.bytedance.bdlocation.scan.wifi.WifiUtil;
import com.bytedance.bdlocation.thread.ThreadLooperManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes41.dex */
public class BDShakeScanTask {
    public static JsonArray mBleInfos;
    public static JsonArray mWifiInfos;
    public BluetoothInfoManager blueToothCollectManager;
    public volatile boolean isBleScanRun;
    public volatile boolean isLocationRun;
    public boolean isStartScanTask;
    public volatile boolean isWifiScanRun;
    public Object mBpeaCert;
    public Context mContext;
    public ScanReceiver receiver;
    public long startScanTime;
    public Handler workHandler;
    public final String TAG = "ShakeScanTask";
    public String mUploadSource = "ShakeScanTask";
    public String mBpeaAction = "";

    private void stopLocationScan() {
        if (this.isLocationRun) {
            this.isLocationRun = false;
        }
    }

    public boolean isBlueToothEnabled() {
        return this.blueToothCollectManager.blueToothIsEnabled();
    }

    private void stopWifiScan() {
        if (this.isWifiScanRun) {
            this.isWifiScanRun = false;
            if (mWifiInfos != null) {
                mWifiInfos = null;
            }
        }
    }

    private void unRegisterScanReceiver() {
        ScanReceiver scanReceiver = this.receiver;
        if (scanReceiver != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.mContext, scanReceiver);
            this.receiver = null;
        }
    }

    public boolean isScanning() {
        if (!this.isBleScanRun && !this.isWifiScanRun && !this.isLocationRun) {
            return false;
        }
        return true;
    }

    private void registerScanReceiver() {
        this.receiver = new ScanReceiver();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.bluetooth.adapter.action.STATE_CHANGED");
        intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, this.receiver, intentFilter);
    }

    public boolean isTimeout() {
        if (System.currentTimeMillis() - this.startScanTime > BDShakeConfig.getScanTimeoutMS()) {
            return true;
        }
        return false;
    }

    public boolean isWifiEnabled() {
        WifiManager wifiManager = (WifiManager) this.mContext.getApplicationContext().getSystemService("wifi");
        if (wifiManager != null && wifiManager.isWifiEnabled()) {
            return true;
        }
        return false;
    }

    public BDShakeScanTask() {
        Context context = BDLocationConfig.getContext();
        this.mContext = context;
        this.blueToothCollectManager = new BluetoothInfoManager(context);
        TransmitHandler transmitHandler = new TransmitHandler(ThreadLooperManager.getShakeTaskWorker());
        QmiHandler.setName2(transmitHandler, "BDShakeScanTask_<init>_workHandler");
        this.workHandler = transmitHandler;
    }

    private boolean startGetLocation() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startGetLocation:");
        sb.append(BDShakeConfig.isStartLocationTask());
        Logger.d("BDShakeTask", StringBuilderCache.release(sb));
        if (BDShakeConfig.isStartLocationTask() && !this.isLocationRun) {
            this.workHandler.post(new LocationTask(this.mBpeaCert));
            return true;
        }
        return false;
    }

    private boolean startWifiScan() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startWifiScan:");
        sb.append(BDShakeConfig.isShakeUploadWifi());
        Logger.d("BDShakeTask", StringBuilderCache.release(sb));
        if (BDShakeConfig.isShakeUploadWifi() && !this.isWifiScanRun && isWifiEnabled()) {
            this.workHandler.post(new WifiScanTask(this.mBpeaCert));
            return true;
        }
        return false;
    }

    private void stopBleScan() {
        try {
            if (this.isBleScanRun) {
                BDLocationConfig.setEnableScanBle(true);
                this.blueToothCollectManager.stopScan();
                this.isBleScanRun = false;
                if (mBleInfos != null) {
                    mBleInfos = null;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl2.sha16.BDShakeScanTask", "stoblesca", "java/lang/Exception", ProfileManager.VERSION);
            Logger.d("ShakeScanTask", O.C("stopBleScan error", e.getMessage()));
        }
    }

    public void stopScan() {
        try {
            Logger.d("ShakeScanTask", "stopScan:");
            stopBleScan();
            stopWifiScan();
            stopLocationScan();
            unRegisterScanReceiver();
            QmiHandler.removeCallbacksAndMessages2(this.workHandler, null);
            this.isStartScanTask = false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl2.sha16.BDShakeScanTask", "stosca", "java/lang/Exception", ProfileManager.VERSION);
            Logger.d("ShakeScanTask", O.C("stopScan error", e.getMessage()));
        }
    }

    public class BleScanTask implements Runnable {
        public CallbackRunnable _d_p;
        public Object mBpeaCert;

        @Override // java.lang.Runnable
        public void run() {
            if (LocationUtil.checkBackground()) {
                BDShakeScanTask.this.isBleScanRun = false;
                return;
            }
            if (!BDShakeScanTask.this.isBleScanRun || BDShakeScanTask.this.isTimeout()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BleScanTask run:");
            sb.append(BDShakeConfig.getBleScanTime());
            sb.append("--");
            sb.append(BDShakeConfig.getClassicScanTime());
            Logger.i("ble_scan_trace", StringBuilderCache.release(sb));
            BDShakeScanTask.this.blueToothCollectManager.startScan(new BluetoothInfoManager.BluetoothScanCallback() { // from class: com.bytedance.bdlocation_impl.shake.BDShakeScanTask.BleScanTask.1
                @Override // com.bytedance.bdlocation.scan.bluetooth.BluetoothInfoManager.BluetoothScanCallback
                public void onScan(BDBleInfo bDBleInfo) {
                }

                @Override // com.bytedance.bdlocation.scan.bluetooth.BluetoothInfoManager.BluetoothScanCallback
                public void onError() {
                    if (BDShakeScanTask.this.isBleScanRun) {
                        Logger.d("ble_scan_trace", "BleScanTask onError:-------------------------------------error");
                        BleScanTask bleScanTask = BleScanTask.this;
                        BDShakeScanTask.this.workHandler.postDelayed(bleScanTask, BDShakeConfig.getBleScanInterval());
                    }
                }

                @Override // com.bytedance.bdlocation.scan.bluetooth.BluetoothInfoManager.BluetoothScanCallback
                public void onSuccess(List<BDBleInfo> list) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BleScanTask onSuccess BleScanInterval:");
                    sb2.append(BDShakeConfig.getBleScanInterval());
                    Logger.d("ShakeScanTask", StringBuilderCache.release(sb2));
                    if (list != null && list.size() != 0) {
                        ArrayList arrayList = new ArrayList(list);
                        int size = 0;
                        if (arrayList.size() > 0) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("BleScanTask onSuccess scan ble num:");
                            sb3.append(arrayList.size());
                            Logger.d("ShakeScanTask", StringBuilderCache.release(sb3));
                            Collections.sort(arrayList);
                            if (arrayList.size() > BDShakeConfig.getBleUploadNum()) {
                                BDShakeScanTask.mBleInfos = ShakeInfoUtil.getBleInfoArray(arrayList.subList(0, BDShakeConfig.getBleUploadNum()));
                            } else {
                                BDShakeScanTask.mBleInfos = ShakeInfoUtil.getBleInfoArray(arrayList);
                            }
                        }
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("shake scanTask2 size:");
                        JsonArray jsonArray = BDShakeScanTask.mBleInfos;
                        if (jsonArray != null) {
                            size = jsonArray.size();
                        }
                        sb4.append(size);
                        Logger.i("ble_scan_trace", StringBuilderCache.release(sb4));
                        if (BDShakeScanTask.this.isBleScanRun) {
                            BleScanTask bleScanTask = BleScanTask.this;
                            BDShakeScanTask.this.workHandler.postDelayed(bleScanTask, BDShakeConfig.getBleScanInterval());
                        }
                    }
                }
            }, BDShakeConfig.getClassicScanTime(), BDShakeConfig.getBleScanTime(), this.mBpeaCert);
        }

        public BleScanTask(Object obj) {
            this.mBpeaCert = obj;
            BDShakeScanTask.this.isBleScanRun = true;
        }
    }

    public class LocationTask implements Runnable {
        public CallbackRunnable _d_p;
        public Object mBpeaCert;

        @Override // java.lang.Runnable
        public void run() {
            if (LocationUtil.checkBackground()) {
                BDShakeScanTask.this.isLocationRun = false;
                return;
            }
            if (!BDShakeScanTask.this.isLocationRun || BDShakeScanTask.this.isTimeout()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LocationTask run--------------:");
            sb.append(BDShakeConfig.getLocationInterval());
            Logger.d("ble_scan_trace", StringBuilderCache.release(sb));
            BDShakeScanTask bDShakeScanTask = BDShakeScanTask.this;
            C21762219zV.LIZIZ(bDShakeScanTask.getShakeScanOption(bDShakeScanTask.mUploadSource, 1, false, 0, 0L, this.mBpeaCert));
            if (BDShakeScanTask.this.isLocationRun) {
                BDShakeScanTask.this.workHandler.postDelayed(this, BDShakeConfig.getLocationInterval());
            }
        }

        public LocationTask(Object obj) {
            this.mBpeaCert = obj;
            BDShakeScanTask.this.isLocationRun = true;
        }
    }

    public class WifiScanTask implements Runnable {
        public CallbackRunnable _d_p;
        public Object mBpeaCert;

        @Override // java.lang.Runnable
        public void run() {
            if (LocationUtil.checkBackground()) {
                BDShakeScanTask.this.isWifiScanRun = false;
                return;
            }
            if (!BDShakeScanTask.this.isWifiScanRun || BDShakeScanTask.this.isTimeout()) {
                return;
            }
            try {
                Logger.d("ShakeScanTask", "WifiScanTask run:");
                BDShakeScanTask.mWifiInfos = WifiUtil.getWifiInfoJson(BDShakeScanTask.this.mContext, this.mBpeaCert);
                if (BDShakeScanTask.this.isWifiScanRun) {
                    BDShakeScanTask.this.workHandler.postDelayed(this, BDShakeConfig.getWifiScanInterval());
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl2.sha16.BDShakeScanTask$WifiScanTask", "ru", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        public WifiScanTask(Object obj) {
            this.mBpeaCert = obj;
            BDShakeScanTask.this.isWifiScanRun = true;
        }
    }

    private boolean startBleScan() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startBleScan:");
        sb.append(BDShakeConfig.isShakeUploadBle());
        Logger.d("BDShakeTask", StringBuilderCache.release(sb));
        if ((Build.VERSION.SDK_INT >= 31 && !PermissionManager.hasBluetoothPermissions(this.mContext)) || !BDShakeConfig.isShakeUploadBle() || this.isBleScanRun || !isBlueToothEnabled()) {
            return false;
        }
        BDLocationConfig.setEnableScanBle(false);
        this.workHandler.post(new BleScanTask(this.mBpeaCert));
        return true;
    }

    public void setUploadSource(String str) {
        this.mUploadSource = str;
    }

    /* loaded from: classes3.dex */
    public class ScanReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_bytedance_bdlocation_impl_shake_BDShakeScanTask$ScanReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_bytedance_bdlocation_impl_shake_BDShakeScanTask$ScanReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_bdlocation_impl_shake_BDShakeScanTask$ScanReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public ScanReceiver() {
        }

        public void com_bytedance_bdlocation_impl_shake_BDShakeScanTask$ScanReceiver__onReceive$___twin___(Context context, Intent intent) {
            String action = intent.getAction();
            action.getClass();
            if (!action.equals("android.net.wifi.WIFI_STATE_CHANGED")) {
                if (action.equals("android.bluetooth.adapter.action.STATE_CHANGED")) {
                    BDShakeScanTask.this.setBluetoothState(intent);
                    return;
                }
                return;
            }
            BDShakeScanTask.this.setWifiState(intent);
        }

        public static void com_bytedance_bdlocation_impl_shake_BDShakeScanTask$ScanReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(ScanReceiver scanReceiver, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_bytedance_bdlocation_impl_shake_BDShakeScanTask$ScanReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(scanReceiver, context, intent);
        }

        public static void com_bytedance_bdlocation_impl_shake_BDShakeScanTask$ScanReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(ScanReceiver scanReceiver, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            scanReceiver.com_bytedance_bdlocation_impl_shake_BDShakeScanTask$ScanReceiver__onReceive$___twin___(context, intent);
        }
    }

    public void setBluetoothState(Intent intent) {
        int intExtra = intent.getIntExtra("android.bluetooth.adapter.extra.STATE", 0);
        switch (intExtra) {
            case 10:
                stopBleScan();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setBluetoothState 10 stopBleScan:");
                sb.append(intExtra);
                Logger.d("BDShakeTask", StringBuilderCache.release(sb));
                break;
            case 11:
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("setBluetoothState 11:");
                sb2.append(intExtra);
                Logger.d("BDShakeTask", StringBuilderCache.release(sb2));
                break;
            case 12:
                if (this.isStartScanTask) {
                    startBleScan();
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("setBluetoothState 12 startBleScan isStartScanTask:");
                sb3.append(this.isStartScanTask);
                Logger.d("BDShakeTask", StringBuilderCache.release(sb3));
                break;
            case 13:
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("setBluetoothState 13:");
                sb4.append(intExtra);
                Logger.d("BDShakeTask", StringBuilderCache.release(sb4));
                break;
        }
    }

    public void setWifiState(Intent intent) {
        int intExtra = intent.getIntExtra("wifi_state", 0);
        if (intExtra != 0) {
            if (intExtra != 1) {
                if (intExtra != 2) {
                    if (intExtra != 3) {
                        if (intExtra == 4) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("setWifiState 4:");
                            sb.append(intExtra);
                            Logger.d("BDShakeTask", StringBuilderCache.release(sb));
                            return;
                        }
                        return;
                    }
                    if (!this.isWifiScanRun) {
                        startWifiScan();
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("setWifiState 3:");
                    sb2.append(intExtra);
                    Logger.d("BDShakeTask", StringBuilderCache.release(sb2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("setWifiState 2:");
                sb3.append(intExtra);
                Logger.d("BDShakeTask", StringBuilderCache.release(sb3));
                return;
            }
            stopWifiScan();
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("setWifiState 1:");
            sb4.append(intExtra);
            Logger.d("BDShakeTask", StringBuilderCache.release(sb4));
            return;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("setWifiState 0:");
        sb5.append(intExtra);
        Logger.d("BDShakeTask", StringBuilderCache.release(sb5));
    }

    public boolean startScan(Object obj, String str) {
        this.mBpeaCert = obj;
        this.mBpeaAction = str;
        if (LocationUtil.checkBackground()) {
            return false;
        }
        if (this.isBleScanRun && this.isWifiScanRun && this.isLocationRun) {
            Logger.d("BDShakeTask", "ScanTask is running!");
            return false;
        }
        this.startScanTime = System.currentTimeMillis();
        boolean zStartBleScan = startBleScan();
        boolean zStartWifiScan = startWifiScan();
        boolean zStartGetLocation = startGetLocation();
        if (!zStartBleScan && !zStartWifiScan && !zStartGetLocation) {
            return false;
        }
        this.isStartScanTask = true;
        registerScanReceiver();
        return true;
    }

    public LocationOption getShakeScanOption(String str, int i, boolean z, int i2, long j, Object obj) {
        LocationOption locationOption = new LocationOption();
        locationOption.setUploadSource(str);
        locationOption.setMaxCacheTime(j);
        locationOption.setTriggerType(i);
        locationOption.setUpload(z);
        locationOption.setLocationTimeOutMs(i2);
        locationOption.setLocateType(BDLocationConfig.getLocateType());
        locationOption.setBpeaCert(obj);
        locationOption.setBpeaAction(this.mBpeaAction);
        locationOption.setScanBle(false);
        return locationOption;
    }
}
