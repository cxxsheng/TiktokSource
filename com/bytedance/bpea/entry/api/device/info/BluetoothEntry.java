package com.bytedance.bpea.entry.api.device.info;

import android.app.PendingIntent;
import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.UUID;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS139S0400000_20;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.ALambdaS851S0100000_20;

/* loaded from: classes14.dex */
public final class BluetoothEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final String getAddress(BluetoothAdapter bluetoothAdapter, Cert cert) {
        return Companion.getAddress(bluetoothAdapter, cert);
    }

    @JvmStatic
    public static final String getAddress(BluetoothDevice bluetoothDevice, Cert cert) {
        return Companion.getAddress(bluetoothDevice, cert);
    }

    @JvmStatic
    public static final String getAddressUnsafe(BluetoothAdapter bluetoothAdapter, Cert cert) {
        return Companion.getAddressUnsafe(bluetoothAdapter, cert);
    }

    @JvmStatic
    public static final String getAddressUnsafe(BluetoothDevice bluetoothDevice, Cert cert) {
        return Companion.getAddressUnsafe(bluetoothDevice, cert);
    }

    @JvmStatic
    public static final Boolean startDiscovery(BluetoothAdapter bluetoothAdapter, Cert cert) {
        return Companion.startDiscovery(bluetoothAdapter, cert);
    }

    @JvmStatic
    public static final Boolean startDiscoveryUnsafe(BluetoothAdapter bluetoothAdapter, Cert cert) {
        return Companion.startDiscoveryUnsafe(bluetoothAdapter, cert);
    }

    @JvmStatic
    public static final Boolean startLeScan(BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback, Cert cert) {
        return Companion.startLeScan(bluetoothAdapter, leScanCallback, cert);
    }

    @JvmStatic
    public static final Boolean startLeScan(BluetoothAdapter bluetoothAdapter, UUID[] uuidArr, BluetoothAdapter.LeScanCallback leScanCallback, Cert cert) {
        return Companion.startLeScan(bluetoothAdapter, uuidArr, leScanCallback, cert);
    }

    @JvmStatic
    public static final Boolean startLeScanUnsafe(BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback, Cert cert) {
        return Companion.startLeScanUnsafe(bluetoothAdapter, leScanCallback, cert);
    }

    @JvmStatic
    public static final boolean startLeScanUnsafe(BluetoothAdapter bluetoothAdapter, UUID[] uuidArr, BluetoothAdapter.LeScanCallback leScanCallback, Cert cert) {
        return Companion.startLeScanUnsafe(bluetoothAdapter, uuidArr, leScanCallback, cert);
    }

    @JvmStatic
    public static final Integer startScan(BluetoothLeScanner bluetoothLeScanner, List<ScanFilter> list, ScanSettings scanSettings, PendingIntent pendingIntent, Cert cert) {
        return Companion.startScan(bluetoothLeScanner, list, scanSettings, pendingIntent, cert);
    }

    @JvmStatic
    public static final void startScan(BluetoothLeScanner bluetoothLeScanner, ScanCallback scanCallback, Cert cert) {
        Companion.startScan(bluetoothLeScanner, scanCallback, cert);
    }

    @JvmStatic
    public static final void startScan(BluetoothLeScanner bluetoothLeScanner, List<ScanFilter> list, ScanSettings scanSettings, ScanCallback scanCallback, Cert cert) {
        Companion.startScan(bluetoothLeScanner, list, scanSettings, scanCallback, cert);
    }

    @JvmStatic
    public static final int startScanUnsafe(BluetoothLeScanner bluetoothLeScanner, List<ScanFilter> list, ScanSettings scanSettings, PendingIntent pendingIntent, Cert cert) {
        return Companion.startScanUnsafe(bluetoothLeScanner, list, scanSettings, pendingIntent, cert);
    }

    @JvmStatic
    public static final void startScanUnsafe(BluetoothLeScanner bluetoothLeScanner, ScanCallback scanCallback, Cert cert) {
        Companion.startScanUnsafe(bluetoothLeScanner, scanCallback, cert);
    }

    @JvmStatic
    public static final void startScanUnsafe(BluetoothLeScanner bluetoothLeScanner, List<ScanFilter> list, ScanSettings scanSettings, ScanCallback scanCallback, Cert cert) {
        Companion.startScanUnsafe(bluetoothLeScanner, list, scanSettings, scanCallback, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final String getAddress(BluetoothDevice bluetoothDevice, Cert cert) {
            try {
                return BluetoothEntry.Companion.getAddressUnsafe(bluetoothDevice, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.BluetoothEntry$Companion", "getAddress", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getAddressUnsafe(BluetoothDevice bluetoothDevice, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_bluetoothDevice_getAddress", 100014), new ALambdaS851S0100000_20(bluetoothDevice, 59));
        }

        @JvmStatic
        public final Boolean startDiscovery(BluetoothAdapter bluetoothAdapter, Cert cert) {
            Boolean boolStartDiscoveryUnsafe = Boolean.FALSE;
            try {
                boolStartDiscoveryUnsafe = BluetoothEntry.Companion.startDiscoveryUnsafe(bluetoothAdapter, cert);
                return boolStartDiscoveryUnsafe;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.BluetoothEntry$Companion", "stdis6", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return boolStartDiscoveryUnsafe;
            }
        }

        @JvmStatic
        public final Boolean startDiscoveryUnsafe(BluetoothAdapter bluetoothAdapter, Cert cert) {
            return (Boolean) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_bluetoothAdapter_start_discovery", 100018), new ALambdaS841S0100000_10(bluetoothAdapter, 38));
        }

        @JvmStatic
        public final String getAddress(BluetoothAdapter bluetoothAdapter, Cert cert) {
            try {
                return BluetoothEntry.Companion.getAddressUnsafe(bluetoothAdapter, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.BluetoothEntry$Companion", "getAddress", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getAddressUnsafe(BluetoothAdapter bluetoothAdapter, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_bluetoothAdapter_getAddress", 100015), new ALambdaS841S0100000_10(bluetoothAdapter, 37));
        }

        @JvmStatic
        public final void startScan(BluetoothLeScanner bluetoothLeScanner, ScanCallback scanCallback, Cert cert) {
            try {
                BluetoothEntry.Companion.startScanUnsafe(bluetoothLeScanner, scanCallback, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.BluetoothEntry$Companion", "startScan", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        @JvmStatic
        public final Boolean startLeScan(BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback, Cert cert) {
            Boolean boolStartLeScanUnsafe = Boolean.FALSE;
            try {
                boolStartLeScanUnsafe = BluetoothEntry.Companion.startLeScanUnsafe(bluetoothAdapter, leScanCallback, cert);
                return boolStartLeScanUnsafe;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.BluetoothEntry$Companion", "startLeScan", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return boolStartLeScanUnsafe;
            }
        }

        @JvmStatic
        public final Boolean startLeScanUnsafe(BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback, Cert cert) {
            return (Boolean) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_bluetoothAdapter_start_le_scan", 100024), new ALambdaS545S0200000_20(bluetoothAdapter, leScanCallback, 13));
        }

        @JvmStatic
        public final void startScanUnsafe(BluetoothLeScanner bluetoothLeScanner, ScanCallback scanCallback, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_BluetoothLeScanner_startScan", 100025), new ALambdaS545S0200000_20(bluetoothLeScanner, scanCallback, 14));
        }

        @JvmStatic
        public final Boolean startLeScan(BluetoothAdapter bluetoothAdapter, UUID[] uuidArr, BluetoothAdapter.LeScanCallback leScanCallback, Cert cert) {
            Boolean boolValueOf = Boolean.FALSE;
            try {
                boolValueOf = Boolean.valueOf(BluetoothEntry.Companion.startLeScanUnsafe(bluetoothAdapter, uuidArr, leScanCallback, cert));
                return boolValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.BluetoothEntry$Companion", "startLeScan", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return boolValueOf;
            }
        }

        @JvmStatic
        public final boolean startLeScanUnsafe(BluetoothAdapter bluetoothAdapter, UUID[] uuidArr, BluetoothAdapter.LeScanCallback leScanCallback, Cert cert) {
            return ((Boolean) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_bluetoothAdapter_start_le_scan", 100024), new ALambdaS294S0300000_20(bluetoothAdapter, uuidArr, leScanCallback, 3))).booleanValue();
        }

        @JvmStatic
        public final int startScanUnsafe(final BluetoothLeScanner bluetoothLeScanner, final List<ScanFilter> list, final ScanSettings scanSettings, final PendingIntent pendingIntent, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_BluetoothLeScanner_startScan", 100025), new Function0<Integer>() { // from class: com.bytedance.bpea.entry.api.device.info.BluetoothEntry$Companion$startScanUnsafe$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static int com_bytedance_bpea_entry_api_device_info_BluetoothEntry$Companion$startScanUnsafe$3_1521180553_android_bluetooth_le_BluetoothLeScanner_startScan(BluetoothLeScanner bluetoothLeScanner2, List list2, ScanSettings scanSettings2, PendingIntent pendingIntent2) {
                    if (HeliosOptimize.shouldSkip(100025, bluetoothLeScanner2)) {
                        return bluetoothLeScanner2.startScan((List<ScanFilter>) list2, scanSettings2, pendingIntent2);
                    }
                    Object[] objArr = {list2, scanSettings2, pendingIntent2};
                    if (HeliosOptimize.shouldSkip(100025, bluetoothLeScanner2, objArr)) {
                        return bluetoothLeScanner2.startScan((List<ScanFilter>) list2, scanSettings2, pendingIntent2);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/util/List;Landroid/bluetooth/le/ScanSettings;Landroid/app/PendingIntent;)I");
                    extraInfo.setHashTokenValue(1521180553);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(100025, "android/bluetooth/le/BluetoothLeScanner", "startScan", bluetoothLeScanner2, objArr, "int", extraInfo);
                    return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : bluetoothLeScanner2.startScan((List<ScanFilter>) list2, scanSettings2, pendingIntent2);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Integer invoke() {
                    return Integer.valueOf(com_bytedance_bpea_entry_api_device_info_BluetoothEntry$Companion$startScanUnsafe$3_1521180553_android_bluetooth_le_BluetoothLeScanner_startScan(bluetoothLeScanner, list, scanSettings, pendingIntent));
                }
            })).intValue();
        }

        @JvmStatic
        public final void startScan(BluetoothLeScanner bluetoothLeScanner, List<ScanFilter> list, ScanSettings scanSettings, ScanCallback scanCallback, Cert cert) {
            try {
                BluetoothEntry.Companion.startScanUnsafe(bluetoothLeScanner, list, scanSettings, scanCallback, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.BluetoothEntry$Companion", "startScan", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        @JvmStatic
        public final void startScanUnsafe(BluetoothLeScanner bluetoothLeScanner, List<ScanFilter> list, ScanSettings scanSettings, ScanCallback scanCallback, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_BluetoothLeScanner_startScan", 100025), new ALambdaS139S0400000_20(bluetoothLeScanner, list, scanSettings, scanCallback, 1));
        }

        @JvmStatic
        public final Integer startScan(BluetoothLeScanner bluetoothLeScanner, List<ScanFilter> list, ScanSettings scanSettings, PendingIntent pendingIntent, Cert cert) {
            int iValueOf = 0;
            try {
                iValueOf = Integer.valueOf(BluetoothEntry.Companion.startScanUnsafe(bluetoothLeScanner, list, scanSettings, pendingIntent, cert));
                return iValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.BluetoothEntry$Companion", "startScan", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iValueOf;
            }
        }
    }
}
