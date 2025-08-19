package com.ss.android.ugc.aweme.pad_impl.device_connect.ble;

import X.C15XZ;
import X.C20577115Xa;
import X.C20593515bO;
import X.C20593715bQ;
import Y.AObjectS751S0100000_42;
import android.app.Activity;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.BluetoothGatt;
import android.bluetooth.BluetoothGattCallback;
import android.bluetooth.BluetoothGattCharacteristic;
import android.bluetooth.BluetoothGattService;
import android.bluetooth.BluetoothManager;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.ParcelUuid;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.BluetoothEntry;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.pad_api.experiment.ContinuedBroadcastGuideExperiment;
import com.ss.android.ugc.aweme.pad_api.experiment.PadDeviceScanExperiment;
import com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes38.dex */
public final class BleScannerManager {
    public Function2<? super Boolean, ? super String, Unit> LIZ;
    public boolean LIZIZ;
    public BluetoothAdapter LIZLLL;
    public BluetoothLeScanner LJ;
    public final C20593515bO LJI;
    public final LinkedBlockingQueue<String> LIZJ = new LinkedBlockingQueue<>();
    public final HashMap<String, Integer> LJFF = new HashMap<>();

    /* JADX WARN: Type inference failed for: r0v4, types: [X.15bO] */
    public BleScannerManager() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "BleScannerManager_<init>_handler");
        this.LJI = new BluetoothGattCallback() { // from class: X.15bO
            @Override // android.bluetooth.BluetoothGattCallback
            public final void onServicesDiscovered(BluetoothGatt gatt, int i) {
                List<BluetoothGattService> services;
                Intrinsics.checkNotNullParameter(gatt, "gatt");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onServicesDiscovered status=");
                sb.append(i);
                ALog.i("BleScannerManager", StringBuilderCache.release(sb));
                boolean z = false;
                if (i == 0 && (services = gatt.getServices()) != null) {
                    Iterator<BluetoothGattService> it = services.iterator();
                    while (it.hasNext()) {
                        List<BluetoothGattCharacteristic> characteristics = it.next().getCharacteristics();
                        Intrinsics.checkNotNullExpressionValue(characteristics, "getCharacteristics(...)");
                        BleScannerManager bleScannerManager = this.LIZ;
                        for (BluetoothGattCharacteristic bluetoothGattCharacteristic : characteristics) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("uuid=");
                            sb2.append(bluetoothGattCharacteristic.getUuid());
                            ALog.e("BleScannerManager", StringBuilderCache.release(sb2));
                            if (Intrinsics.areEqual(bluetoothGattCharacteristic.getUuid().toString(), "00002a24-0000-1000-8000-00805f9b34fb")) {
                                if (bleScannerManager.LIZIZ()) {
                                    ALog.e("BleScannerManager", "ipad uuid begin read");
                                    gatt.readCharacteristic(bluetoothGattCharacteristic);
                                    z = true;
                                }
                            } else if (Intrinsics.areEqual(bluetoothGattCharacteristic.getUuid().toString(), "00002a00-0000-1000-8000-00805f9b34fb") && bleScannerManager.LIZIZ()) {
                                ALog.e("BleScannerManager", "android device_name uuid begin read");
                                gatt.readCharacteristic(bluetoothGattCharacteristic);
                                z = true;
                            }
                        }
                    }
                    if (z) {
                        return;
                    }
                }
                gatt.disconnect();
                gatt.close();
                this.LIZ.LIZJ();
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public final void onCharacteristicRead(BluetoothGatt gatt, BluetoothGattCharacteristic characteristic, int i) {
                Intrinsics.checkNotNullParameter(gatt, "gatt");
                Intrinsics.checkNotNullParameter(characteristic, "characteristic");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onCharacteristicRead status=");
                sb.append(i);
                ALog.e("BleScannerManager", StringBuilderCache.release(sb));
                if (i == 0) {
                    String stringValue = characteristic.getStringValue(0);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("onCharacteristicRead=");
                    sb2.append(stringValue);
                    ALog.e("BleScannerManager", StringBuilderCache.release(sb2));
                    gatt.disconnect();
                    gatt.close();
                    Intrinsics.checkNotNull(stringValue);
                    String str = "iPad";
                    if (!StringsKt__StringsKt.contains((CharSequence) stringValue, (CharSequence) "iPad", true) && !StringsKt__StringsKt.contains$default((CharSequence) stringValue, (CharSequence) "Tab", false, 2, (Object) null) && !StringsKt__StringsKt.contains$default((CharSequence) stringValue, (CharSequence) "Pad", false, 2, (Object) null)) {
                        this.LIZ.LIZJ();
                        return;
                    }
                    if (!StringsKt__StringsKt.contains((CharSequence) stringValue, (CharSequence) "iPad", true)) {
                        str = "Android Pad";
                    }
                    this.LIZ.getClass();
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("device_name", str);
                    eventMapBuilderNewBuilder.appendParam("device_model", "");
                    eventMapBuilderNewBuilder.appendParam("distance", "0");
                    eventMapBuilderNewBuilder.appendParam("is_bound", 0);
                    eventMapBuilderNewBuilder.appendParam("type", 0);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("dev_pad_device_discovery", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager", "com.ss.android.ugc.aweme.pad_impl.device_connect.ble.BleScannerManager", "reportDeviceDiscovery", "(Ljava/lang/String;Ljava/lang/String;Z)V", "0");
                    this.LIZ.LIZJ.clear();
                    BleScannerManager bleScannerManager = this.LIZ;
                    bleScannerManager.LIZIZ = true;
                    Function2<? super Boolean, ? super String, Unit> function2 = bleScannerManager.LIZ;
                    if (function2 == null) {
                        return;
                    }
                    function2.invoke(Boolean.TRUE, stringValue);
                    return;
                }
                gatt.disconnect();
                gatt.close();
                this.LIZ.LIZJ();
            }

            @Override // android.bluetooth.BluetoothGattCallback
            public final void onConnectionStateChange(BluetoothGatt gatt, int i, int i2) {
                int iIntValue;
                Intrinsics.checkNotNullParameter(gatt, "gatt");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onConnectionStateChange newState=");
                sb.append(i2);
                sb.append("，status=");
                sb.append(i);
                ALog.i("BleScannerManager", StringBuilderCache.release(sb));
                if (i2 == 2) {
                    gatt.discoverServices();
                    return;
                }
                gatt.disconnect();
                gatt.close();
                if (!this.LIZ.LIZIZ()) {
                    return;
                }
                BluetoothEntry.Companion companion = BluetoothEntry.Companion;
                BluetoothDevice device = gatt.getDevice();
                Intrinsics.checkNotNullExpressionValue(device, "getDevice(...)");
                TokenCert tokenCertWith = TokenCert.Companion.with("bpea-device-discovery-read-device-address-1");
                tokenCertWith.auth("tjud");
                String address = companion.getAddress(device, tokenCertWith);
                if (address == null) {
                    address = "";
                }
                Integer num = this.LIZ.LJFF.get(address);
                if (num != null) {
                    iIntValue = num.intValue();
                } else {
                    iIntValue = 0;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("retryTime=");
                sb2.append(iIntValue);
                C109X.LIZLLL("BleScannerManager", StringBuilderCache.release(sb2));
                if (iIntValue < 3) {
                    this.LIZ.LJFF.put(address, Integer.valueOf(iIntValue + 1));
                    gatt.getDevice().connectGatt(ActivityStack.getMainActivity(), false, this, 2);
                    return;
                }
                this.LIZ.LIZJ();
            }
        };
    }

    public static int LJ() {
        if (ContinuedBroadcastGuideExperiment.LIZJ()) {
            ContinuedBroadcastGuideExperiment.LIZ.getClass();
            C15XZ c15xzLIZ = ContinuedBroadcastGuideExperiment.LIZ();
            if (c15xzLIZ != null) {
                return c15xzLIZ.LJFF();
            }
            return 10;
        }
        PadDeviceScanExperiment.LIZ.getClass();
        C20577115Xa c20577115Xa = (C20577115Xa) PadDeviceScanExperiment.LIZJ.getValue();
        if (c20577115Xa != null) {
            return c20577115Xa.LJ();
        }
        return 10;
    }

    public final boolean LIZIZ() {
        boolean zIsTeenModeON = ComplianceServiceProvider.teenModeService().isTeenModeON();
        boolean zIsGuestMode = ComplianceServiceProvider.businessService().isGuestMode();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isTeenMode=");
        sb.append(zIsTeenModeON);
        sb.append(", isGuestMode=");
        sb.append(zIsGuestMode);
        ALog.i("BleScannerManager", StringBuilderCache.release(sb));
        if (!ActivityStack.isAppBackGround() && !zIsTeenModeON && !zIsGuestMode && PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            return true;
        }
        this.LIZJ.clear();
        return false;
    }

    public final void LIZJ() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("connectDevice hasFoundPadDevices=");
        sb.append(this.LIZIZ);
        sb.append(", isAppBackGround=");
        sb.append(ActivityStack.isAppBackGround());
        ALog.i("BleScannerManager", StringBuilderCache.release(sb));
        int i = Build.VERSION.SDK_INT;
        if (!LIZIZ()) {
            return;
        }
        if (this.LIZIZ) {
            this.LIZJ.clear();
            return;
        }
        if (i >= 31) {
            Activity mainActivity = ActivityStack.getMainActivity();
            if (mainActivity == null) {
                return;
            }
            if (mainActivity.getPackageManager().checkPermission("android.permission.BLUETOOTH_CONNECT", mainActivity.getPackageName()) == 0) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("connectDevice permission=");
            sb2.append(z);
            ALog.i("BleScannerManager", StringBuilderCache.release(sb2));
            if (!z) {
                return;
            }
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new BleScannerManager$connectDevice$1(this, null), 3, null);
    }

    public final void LIZLLL(AObjectS751S0100000_42 foundPadDeviceListener) {
        Intrinsics.checkNotNullParameter(foundPadDeviceListener, "foundPadDeviceListener");
        this.LIZ = foundPadDeviceListener;
        if (ActivityStack.isAppBackGround()) {
            return;
        }
        ALog.i("BleScannerManager", "doScanTwice");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new BleScannerManager$doScanTwice$1(this, null), 2, null);
    }

    public final void LIZ(C20593715bQ c20593715bQ, ParcelUuid parcelUuid) {
        boolean z;
        boolean z2;
        boolean z3;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("beginScanner uuid=");
        sb.append(parcelUuid);
        ALog.i("BleScannerManager", StringBuilderCache.release(sb));
        Activity mainActivity = ActivityStack.getMainActivity();
        BluetoothLeScanner bluetoothLeScanner = null;
        if (mainActivity != null) {
            PackageManager packageManager = mainActivity.getPackageManager();
            int i = Build.VERSION.SDK_INT;
            if (i >= 31) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("permission BLUETOOTH=");
                sb2.append(packageManager.checkPermission("android.permission.BLUETOOTH_SCAN", mainActivity.getPackageName()));
                ALog.i("BleScannerManager", StringBuilderCache.release(sb2));
                if (packageManager.checkPermission("android.permission.BLUETOOTH_SCAN", mainActivity.getPackageName()) != 0) {
                    return;
                }
            } else {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("permission BLUETOOTH=");
                sb3.append(packageManager.checkPermission("android.permission.BLUETOOTH", mainActivity.getPackageName()));
                sb3.append(", ");
                sb3.append(packageManager.checkPermission("android.permission.BLUETOOTH_ADMIN", mainActivity.getPackageName()));
                ALog.i("BleScannerManager", StringBuilderCache.release(sb3));
                if (packageManager.checkPermission("android.permission.BLUETOOTH", mainActivity.getPackageName()) != 0) {
                    return;
                }
            }
            if (packageManager.checkPermission("android.permission.ACCESS_COARSE_LOCATION", mainActivity.getPackageName()) == 0) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("coarseLocationPermission=");
            sb4.append(z);
            ALog.i("BleScannerManager", StringBuilderCache.release(sb4));
            if (z) {
                if (i > 29) {
                    if (packageManager.checkPermission("android.permission.ACCESS_FINE_LOCATION", mainActivity.getPackageName()) == 0) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("fineLocationPermission=");
                    sb5.append(z3);
                    ALog.i("BleScannerManager", StringBuilderCache.release(sb5));
                    if (!z3) {
                        return;
                    }
                }
                Object systemService = mainActivity.getSystemService("bluetooth");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.bluetooth.BluetoothManager");
                BluetoothAdapter adapter = ((BluetoothManager) systemService).getAdapter();
                this.LIZLLL = adapter;
                if (adapter == null || adapter.getState() == 10 || this.LIZLLL == null) {
                    return;
                }
                if (Build.VERSION.SDK_INT >= 31) {
                    Activity mainActivity2 = ActivityStack.getMainActivity();
                    if (mainActivity2 == null) {
                        return;
                    }
                    if (mainActivity2.getPackageManager().checkPermission("android.permission.BLUETOOTH_SCAN", mainActivity2.getPackageName()) == 0) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("beginScanner permission=");
                    sb6.append(z2);
                    ALog.i("BleScannerManager", StringBuilderCache.release(sb6));
                    if (!z2) {
                        return;
                    }
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("beginScanner mBluetoothAdapter=");
                sb7.append(this.LIZLLL);
                ALog.i("BleScannerManager", StringBuilderCache.release(sb7));
                BluetoothAdapter bluetoothAdapter = this.LIZLLL;
                if (bluetoothAdapter != null) {
                    bluetoothLeScanner = bluetoothAdapter.getBluetoothLeScanner();
                }
                this.LJ = bluetoothLeScanner;
                ScanSettings scanSettingsBuild = new ScanSettings.Builder().setScanMode(0).setCallbackType(1).setMatchMode(1).setNumOfMatches(3).setReportDelay(0L).build();
                List<ScanFilter> listListOf = CollectionsKt__CollectionsJVMKt.listOf(new ScanFilter.Builder().setServiceUuid(parcelUuid).build());
                BluetoothLeScanner bluetoothLeScanner2 = this.LJ;
                if (bluetoothLeScanner2 != null) {
                    BluetoothEntry.Companion companion = BluetoothEntry.Companion;
                    TokenCert tokenCertWith = TokenCert.Companion.with("bpea-startScan");
                    tokenCertWith.auth("tjud");
                    companion.startScan(bluetoothLeScanner2, listListOf, scanSettingsBuild, c20593715bQ, tokenCertWith);
                }
            }
        }
    }
}
