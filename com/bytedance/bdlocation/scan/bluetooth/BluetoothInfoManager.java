package com.bytedance.bdlocation.scan.bluetooth;

import O.O;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanResult;
import android.bluetooth.le.ScanSettings;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.LocationUtil;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.service.BDLocationExtrasService;
import com.bytedance.bdlocation.thread.ThreadLooperManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* loaded from: classes41.dex */
public class BluetoothInfoManager {
    public BluetoothScanCallback mBluetoothCallback;
    public BluetoothLeScanner mBluetoothLeScanner;
    public Object mBpeaCert;
    public Context mContext;
    public Handler mHandler;
    public boolean mIsRegisterReceiver;
    public BluetoothAdapter.LeScanCallback mLeScanCallback;
    public ScanCallback mScanCallback;
    public final String TAG = "BDShakeCollectManager";
    public int mScanMode = 2;
    public BroadcastReceiver mBluetoothReceiver = new AnonymousClass3();
    public BluetoothAdapter mBluetoothAdapter = BluetoothAdapter.getDefaultAdapter();
    public List<BDBleInfo> mBluetoothList = new ArrayList();

    public interface BluetoothScanCallback {
        void onError();

        void onScan(BDBleInfo bDBleInfo);

        void onSuccess(List<BDBleInfo> list);
    }

    /* renamed from: com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_-1121314200_android_bluetooth_BluetoothAdapter_cancelDiscovery, reason: not valid java name */
    public static boolean m364x37070a61(BluetoothAdapter bluetoothAdapter) {
        if (HeliosOptimize.shouldSkip(104130, bluetoothAdapter)) {
            return bluetoothAdapter.cancelDiscovery();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104130, bluetoothAdapter, objArr)) {
            return bluetoothAdapter.cancelDiscovery();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Z");
        extraInfo.setHashTokenValue(-1121314200);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104130, "android/bluetooth/BluetoothAdapter", "cancelDiscovery", bluetoothAdapter, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : bluetoothAdapter.cancelDiscovery();
    }

    /* renamed from: com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_-1121314200_android_bluetooth_BluetoothAdapter_isDiscovering, reason: not valid java name */
    public static boolean m365x9f9e389a(BluetoothAdapter bluetoothAdapter) {
        if (HeliosOptimize.shouldSkip(104133, bluetoothAdapter)) {
            return bluetoothAdapter.isDiscovering();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104133, bluetoothAdapter, objArr)) {
            return bluetoothAdapter.isDiscovering();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Z");
        extraInfo.setHashTokenValue(-1121314200);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104133, "android/bluetooth/BluetoothAdapter", "isDiscovering", bluetoothAdapter, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : bluetoothAdapter.isDiscovering();
    }

    /* renamed from: com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_-922363483_android_bluetooth_BluetoothAdapter_stopLeScan, reason: not valid java name */
    public static void m366x73a53fd2(BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback) {
        if (HeliosOptimize.shouldSkip(104135, bluetoothAdapter)) {
            bluetoothAdapter.stopLeScan(leScanCallback);
            return;
        }
        Object[] objArr = {leScanCallback};
        if (HeliosOptimize.shouldSkip(104135, bluetoothAdapter, objArr)) {
            bluetoothAdapter.stopLeScan(leScanCallback);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)V");
        extraInfo.setHashTokenValue(-922363483);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(104135, "android/bluetooth/BluetoothAdapter", "stopLeScan", bluetoothAdapter, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        bluetoothAdapter.stopLeScan(leScanCallback);
    }

    public static String com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_1402156442_android_bluetooth_BluetoothDevice_getName(BluetoothDevice bluetoothDevice) {
        if (HeliosOptimize.shouldSkip(104140, bluetoothDevice)) {
            return bluetoothDevice.getName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104140, bluetoothDevice, objArr)) {
            return bluetoothDevice.getName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1402156442);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104140, "android/bluetooth/BluetoothDevice", "getName", bluetoothDevice, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104140, "android/bluetooth/BluetoothDevice", "getName", bluetoothDevice, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String name = bluetoothDevice.getName();
        heliosApiHook.postInvoke(104140, "android/bluetooth/BluetoothDevice", "getName", bluetoothDevice, objArr, name, extraInfo, true);
        return name;
    }

    public static boolean com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_307618156_android_bluetooth_BluetoothAdapter_cancelDiscovery(BluetoothAdapter bluetoothAdapter) {
        if (HeliosOptimize.shouldSkip(104130, bluetoothAdapter)) {
            return bluetoothAdapter.cancelDiscovery();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104130, bluetoothAdapter, objArr)) {
            return bluetoothAdapter.cancelDiscovery();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Z");
        extraInfo.setHashTokenValue(307618156);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104130, "android/bluetooth/BluetoothAdapter", "cancelDiscovery", bluetoothAdapter, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : bluetoothAdapter.cancelDiscovery();
    }

    public static boolean com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_307618156_android_bluetooth_BluetoothAdapter_isDiscovering(BluetoothAdapter bluetoothAdapter) {
        if (HeliosOptimize.shouldSkip(104133, bluetoothAdapter)) {
            return bluetoothAdapter.isDiscovering();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(104133, bluetoothAdapter, objArr)) {
            return bluetoothAdapter.isDiscovering();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Z");
        extraInfo.setHashTokenValue(307618156);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104133, "android/bluetooth/BluetoothAdapter", "isDiscovering", bluetoothAdapter, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : bluetoothAdapter.isDiscovering();
    }

    public static void com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_656631145_android_bluetooth_BluetoothAdapter_stopLeScan(BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback) {
        if (HeliosOptimize.shouldSkip(104135, bluetoothAdapter)) {
            bluetoothAdapter.stopLeScan(leScanCallback);
            return;
        }
        Object[] objArr = {leScanCallback};
        if (HeliosOptimize.shouldSkip(104135, bluetoothAdapter, objArr)) {
            bluetoothAdapter.stopLeScan(leScanCallback);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/bluetooth/BluetoothAdapter$LeScanCallback;)V");
        extraInfo.setHashTokenValue(656631145);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(104135, "android/bluetooth/BluetoothAdapter", "stopLeScan", bluetoothAdapter, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        bluetoothAdapter.stopLeScan(leScanCallback);
    }

    public List<BDBleInfo> getBlueToothList() {
        return this.mBluetoothList;
    }

    private void initScanCallback() {
        this.mScanCallback = new AnonymousClass1();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$null$1() {
        stopBlueScan();
        BluetoothScanCallback bluetoothScanCallback = this.mBluetoothCallback;
        if (bluetoothScanCallback != null) {
            bluetoothScanCallback.onSuccess(this.mBluetoothList);
        }
    }

    private void stopBleScan() {
        ScanCallback scanCallback;
        try {
            Logger.i("stopBleScan BLE扫描结束------------------");
            BluetoothLeScanner bluetoothLeScanner = this.mBluetoothLeScanner;
            if (bluetoothLeScanner != null && (scanCallback = this.mScanCallback) != null) {
                bluetoothLeScanner.stopScan(scanCallback);
            }
            BluetoothAdapter.LeScanCallback leScanCallback = this.mLeScanCallback;
            if (leScanCallback != null) {
                com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_656631145_android_bluetooth_BluetoothAdapter_stopLeScan(this.mBluetoothAdapter, leScanCallback);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.blu.blu1", "stoblesca", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(O.C("stopBleScan error:", e.getMessage()));
        }
    }

    private void stopBlueScan() {
        try {
            if (com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_307618156_android_bluetooth_BluetoothAdapter_isDiscovering(this.mBluetoothAdapter)) {
                Logger.i("stopBlueScan Blue扫描结束------------------");
                com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_307618156_android_bluetooth_BluetoothAdapter_cancelDiscovery(this.mBluetoothAdapter);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.blu.blu1", "stoblu2sca", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(O.C("stopBlueScan error:", e.getMessage()));
        }
    }

    public boolean blueToothIsEnabled() {
        try {
            return this.mBluetoothAdapter.isEnabled();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.blu.blu1", "blu2too6isena2", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(O.C("blueToothIsEnabled error", e.getMessage()));
            return false;
        }
    }

    public synchronized void stopScan() {
        try {
            stopBlueScan();
            stopBleScan();
            this.mBluetoothCallback = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.blu.blu1", "stosca", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i("BDShakeCollectManager", O.C("stopBlueScan error", e.getMessage()));
        }
        if (this.mIsRegisterReceiver) {
            unRegisterScanReceiver(this.mContext);
            this.mIsRegisterReceiver = false;
        }
    }

    /* renamed from: com.bytedance.bdlocation.scan.bluetooth.BluetoothInfoManager$1, reason: invalid class name */
    public class AnonymousClass1 extends ScanCallback {
        public static String com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager$1_1207140938_android_bluetooth_BluetoothDevice_getName(BluetoothDevice bluetoothDevice) {
            if (HeliosOptimize.shouldSkip(104140, bluetoothDevice)) {
                return bluetoothDevice.getName();
            }
            Object[] objArr = new Object[0];
            if (HeliosOptimize.shouldSkip(104140, bluetoothDevice, objArr)) {
                return bluetoothDevice.getName();
            }
            HeliosApiHook heliosApiHook = new HeliosApiHook();
            ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
            extraInfo.setHashTokenValue(1207140938);
            extraInfo.psm = 0;
            Result resultPreInvoke = heliosApiHook.preInvoke(104140, "android/bluetooth/BluetoothDevice", "getName", bluetoothDevice, objArr, "java.lang.String", extraInfo);
            if (resultPreInvoke.isIntercept()) {
                heliosApiHook.postInvoke(104140, "android/bluetooth/BluetoothDevice", "getName", bluetoothDevice, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                return (String) resultPreInvoke.getReturnValue();
            }
            String name = bluetoothDevice.getName();
            heliosApiHook.postInvoke(104140, "android/bluetooth/BluetoothDevice", "getName", bluetoothDevice, objArr, name, extraInfo, true);
            return name;
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onBatchScanResults(List<ScanResult> list) {
            super.onBatchScanResults(list);
        }

        public AnonymousClass1() {
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanFailed(int i) {
            super.onScanFailed(i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startLeScan onScanFailed errorCode:");
            sb.append(i);
            Logger.i("BDShakeCollectManager", StringBuilderCache.release(sb));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onScanResult$0(ScanResult scanResult) {
            try {
                BluetoothDevice device = scanResult.getDevice();
                String address = BDLocationExtrasService.getBPEAManager().getAddress(device, BluetoothInfoManager.this.mBpeaCert);
                BDBleInfo bDBleInfo = new BDBleInfo();
                bDBleInfo.rssi = scanResult.getRssi();
                String strCom_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager$1_1207140938_android_bluetooth_BluetoothDevice_getName = com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager$1_1207140938_android_bluetooth_BluetoothDevice_getName(device);
                if (strCom_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager$1_1207140938_android_bluetooth_BluetoothDevice_getName != null) {
                    bDBleInfo.bleName = strCom_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager$1_1207140938_android_bluetooth_BluetoothDevice_getName;
                }
                bDBleInfo.bleMac = address;
                bDBleInfo.timeStamp = System.currentTimeMillis();
                BluetoothInfoManager.optimizeBeaconData(bDBleInfo, scanResult);
                BluetoothInfoManager.this.addList(bDBleInfo);
                BluetoothScanCallback bluetoothScanCallback = BluetoothInfoManager.this.mBluetoothCallback;
                if (bluetoothScanCallback != null) {
                    bluetoothScanCallback.onScan(bDBleInfo);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.sca.blu.BluetoothInfoManager$1", "lambda$onScanResult$0", "java/lang/Exception", ProfileManager.VERSION);
                Logger.i("BDShakeCollectManager", O.C("startLeScan onScanResult error:", e.getMessage()));
            }
        }

        @Override // android.bluetooth.le.ScanCallback
        public void onScanResult(int i, final ScanResult scanResult) {
            super.onScanResult(i, scanResult);
            BluetoothInfoManager.this.mHandler.post(new Runnable() { // from class: X.19yX
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onScanResult$0(scanResult);
                }
            });
        }
    }

    public void setScanMode(int i) {
        this.mScanMode = i;
    }

    /* renamed from: com.bytedance.bdlocation.scan.bluetooth.BluetoothInfoManager$2, reason: invalid class name */
    public class AnonymousClass2 implements BluetoothAdapter.LeScanCallback {
        public AnonymousClass2() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onLeScan$0(BluetoothDevice bluetoothDevice, int i) {
            try {
                Logger.d("BDShakeCollectManager", "onLeScan onScanResult");
                BluetoothInfoManager.this.setDeviceData(bluetoothDevice, i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.sca.blu.BluetoothInfoManager$2", "lambda$onLeScan$0", "java/lang/Exception", ProfileManager.VERSION);
                Logger.i("BDShakeCollectManager", O.C("startLeScan onLeScan error:", e.getMessage()));
            }
        }

        @Override // android.bluetooth.BluetoothAdapter.LeScanCallback
        public void onLeScan(final BluetoothDevice bluetoothDevice, final int i, byte[] bArr) {
            BluetoothInfoManager.this.mHandler.post(new Runnable() { // from class: X.19yJ
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onLeScan$0(bluetoothDevice, i);
                }
            });
        }
    }

    /* renamed from: com.bytedance.bdlocation.scan.bluetooth.BluetoothInfoManager$3, reason: invalid class name */
    public class AnonymousClass3 extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager$3_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager$3_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager$3_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public AnonymousClass3() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onReceive$0(Intent intent) {
            try {
                BluetoothInfoManager.this.setDeviceData((BluetoothDevice) intent.getParcelableExtra("android.bluetooth.device.extra.DEVICE"), intent.getShortExtra("android.bluetooth.device.extra.RSSI", Short.MIN_VALUE));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bdl.sca.blu.BluetoothInfoManager$3", "lambda$onReceive$0", "java/lang/Exception", ProfileManager.VERSION);
            }
        }

        public void com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager$3__onReceive$___twin___(Context context, final Intent intent) {
            String action = intent.getAction();
            if ("android.bluetooth.device.action.FOUND".equals(action)) {
                Logger.d("BluetoothAdapter BluetoothAdapter.ACTION_FOUND");
                BluetoothInfoManager.this.mHandler.post(new Runnable() { // from class: X.19s3
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.lambda$onReceive$0(intent);
                    }
                });
            } else {
                if (!"android.bluetooth.adapter.action.DISCOVERY_FINISHED".equals(action)) {
                    return;
                }
                Logger.d("BluetoothAdapter BluetoothAdapter.ACTION_DISCOVERY_FINISHED");
            }
        }

        public static void com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager$3_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(AnonymousClass3 anonymousClass3, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager$3_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(anonymousClass3, context, intent);
        }

        public static void com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager$3_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(AnonymousClass3 anonymousClass3, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            anonymousClass3.com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager$3__onReceive$___twin___(context, intent);
        }
    }

    private void unRegisterScanReceiver(Context context) {
        BroadcastReceiver broadcastReceiver;
        if (this.mIsRegisterReceiver) {
            if (context != null && (broadcastReceiver = this.mBluetoothReceiver) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(context, broadcastReceiver);
            }
            this.mIsRegisterReceiver = false;
        }
    }

    public BluetoothInfoManager(Context context) {
        this.mContext = context;
        TransmitHandler transmitHandler = new TransmitHandler(ThreadLooperManager.getBleScanWorker());
        QmiHandler.setName2(transmitHandler, "BluetoothInfoManager_<init>_mHandler");
        this.mHandler = transmitHandler;
        initScanCallback();
    }

    private void registerScanReceiver(Context context) {
        if (context != null && this.mBluetoothReceiver != null && !this.mIsRegisterReceiver) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.bluetooth.device.action.FOUND");
            intentFilter.addAction("android.bluetooth.adapter.action.DISCOVERY_FINISHED");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, this.mBluetoothReceiver, intentFilter);
            this.mIsRegisterReceiver = true;
        }
    }

    public void addList(BDBleInfo bDBleInfo) {
        try {
            List<BDBleInfo> list = this.mBluetoothList;
            if (list != null && bDBleInfo != null && !list.contains(bDBleInfo)) {
                this.mBluetoothList.add(bDBleInfo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.blu.blu1", "ali", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i(O.C("addList error", e.getMessage()));
        }
    }

    private void startBleScan(Object obj) {
        if (!this.mBluetoothAdapter.isEnabled()) {
            Logger.i("未开启蓝牙");
            return;
        }
        try {
            if (LocationUtil.checkBackground()) {
                return;
            }
            ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(this.mScanMode).build();
            BluetoothLeScanner bluetoothLeScanner = this.mBluetoothAdapter.getBluetoothLeScanner();
            this.mBluetoothLeScanner = bluetoothLeScanner;
            ScanCallback scanCallback = this.mScanCallback;
            if (scanCallback != null) {
                bluetoothLeScanner.stopScan(scanCallback);
                Logger.i("BDShakeCollectManager", "startLeScan bluetoothStartScan:");
                BDLocationExtrasService.getBPEAManager().bluetoothStartScan(this.mBluetoothLeScanner, null, scanSettingsBuild, this.mScanCallback, obj);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.blu.blu1", "stblesca", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startBleCollect error");
            sb.append(e.getMessage());
            Logger.i("BDShakeCollectManager", StringBuilderCache.release(sb));
        }
    }

    private void startBlueScan(Object obj) {
        try {
            if (LocationUtil.checkBackground()) {
                return;
            }
            if (!this.mBluetoothAdapter.isEnabled()) {
                Logger.i("未开启蓝牙");
                return;
            }
            if (m365x9f9e389a(this.mBluetoothAdapter)) {
                m364x37070a61(this.mBluetoothAdapter);
            }
            BDLocationExtrasService.getBPEAManager().startDiscovery(this.mBluetoothAdapter, obj);
            Logger.i("BluetoothAdapterstartNormalBlueCollect");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.blu.blu1", "stblu2sca", "java/lang/Exception", ProfileManager.VERSION);
            Logger.i("startBlueCollect error");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$null$0(long j, Object obj) {
        stopBleScan();
        if (j > 0) {
            registerScanReceiver(this.mContext);
            this.mIsRegisterReceiver = true;
            startBlueScan(obj);
        }
    }

    public void setDeviceData(BluetoothDevice bluetoothDevice, int i) {
        if (bluetoothDevice == null) {
            return;
        }
        BDBleInfo bDBleInfo = new BDBleInfo();
        String address = BDLocationExtrasService.getBPEAManager().getAddress(bluetoothDevice, this.mBpeaCert);
        String strCom_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_1402156442_android_bluetooth_BluetoothDevice_getName = com_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_1402156442_android_bluetooth_BluetoothDevice_getName(bluetoothDevice);
        if (strCom_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_1402156442_android_bluetooth_BluetoothDevice_getName != null) {
            bDBleInfo.bleName = strCom_bytedance_bdlocation_scan_bluetooth_BluetoothInfoManager_1402156442_android_bluetooth_BluetoothDevice_getName;
        }
        bDBleInfo.bleMac = address;
        bDBleInfo.rssi = i;
        bDBleInfo.timeStamp = System.currentTimeMillis();
        addList(bDBleInfo);
        BluetoothScanCallback bluetoothScanCallback = this.mBluetoothCallback;
        if (bluetoothScanCallback != null) {
            bluetoothScanCallback.onScan(bDBleInfo);
        }
    }

    public static void optimizeBeaconData(BDBleInfo bDBleInfo, ScanResult scanResult) {
        if (scanResult != null && scanResult.getScanRecord() != null) {
            bDBleInfo.rawData = BluetoothUtil.Bytes2HexString(scanResult.getScanRecord().getBytes());
            byte[] manufacturerSpecificData = scanResult.getScanRecord().getManufacturerSpecificData(76);
            if (manufacturerSpecificData != null && manufacturerSpecificData.length >= 23 && manufacturerSpecificData[0] == 2) {
                String strBytes2HexString = BluetoothUtil.Bytes2HexString(Arrays.copyOfRange(manufacturerSpecificData, 2, 18));
                if (!TextUtils.isEmpty(strBytes2HexString)) {
                    String strSubstring = strBytes2HexString.substring(0, 8);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strSubstring);
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    String strRelease = StringBuilderCache.release(sb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append(strBytes2HexString.substring(8, 12));
                    String strRelease2 = StringBuilderCache.release(sb2);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(strRelease2);
                    sb3.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    String strRelease3 = StringBuilderCache.release(sb3);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(strRelease3);
                    sb4.append(strBytes2HexString.substring(12, 16));
                    String strRelease4 = StringBuilderCache.release(sb4);
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(strRelease4);
                    sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    String strRelease5 = StringBuilderCache.release(sb5);
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append(strRelease5);
                    sb6.append(strBytes2HexString.substring(16, 20));
                    String strRelease6 = StringBuilderCache.release(sb6);
                    StringBuilder sb7 = StringBuilderCache.get();
                    sb7.append(strRelease6);
                    sb7.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
                    String strRelease7 = StringBuilderCache.release(sb7);
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(strRelease7);
                    sb8.append(strBytes2HexString.substring(20, 32));
                    String strRelease8 = StringBuilderCache.release(sb8);
                    int iByteToInt = BluetoothUtil.byteToInt(manufacturerSpecificData[18], manufacturerSpecificData[19]);
                    int iByteToInt2 = BluetoothUtil.byteToInt(manufacturerSpecificData[20], manufacturerSpecificData[21]);
                    bDBleInfo.isBeacon = true;
                    bDBleInfo.major = iByteToInt;
                    bDBleInfo.minor = iByteToInt2;
                    bDBleInfo.beaconUuid = strRelease8;
                    return;
                }
                return;
            }
            return;
        }
        Logger.i("optimizeBeaconData error");
    }

    public synchronized void startScan(final BluetoothScanCallback bluetoothScanCallback, final long j, final long j2, final Object obj) {
        QmiHandler.removeCallbacksAndMessages2(this.mHandler, null);
        this.mHandler.post(new Runnable() { // from class: X.19yW
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$startScan$2(obj, bluetoothScanCallback, j2, j);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startScan$2(final Object obj, BluetoothScanCallback bluetoothScanCallback, long j, final long j2) {
        try {
            this.mBpeaCert = obj;
            if (LocationUtil.checkBackground()) {
                bluetoothScanCallback.onError();
                return;
            }
            if (!this.mBluetoothAdapter.isEnabled()) {
                Logger.i("未开启蓝牙");
                bluetoothScanCallback.onError();
                return;
            }
            this.mBluetoothCallback = bluetoothScanCallback;
            List<BDBleInfo> list = this.mBluetoothList;
            if (list != null && list.size() > 0) {
                this.mBluetoothList.clear();
            }
            if (j > 0) {
                startBleScan(obj);
            }
            this.mHandler.postDelayed(new Runnable() { // from class: X.19yY
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$null$0(j2, obj);
                }
            }, j);
            this.mHandler.postDelayed(new Runnable() { // from class: X.19yZ
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$null$1();
                }
            }, j2 + j);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdl.sca.blu.blu1", "lam8sca4", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("startScan error");
            sb.append(e.getMessage());
            Logger.i(StringBuilderCache.release(sb));
            stopScan();
            bluetoothScanCallback.onError();
        }
    }
}
