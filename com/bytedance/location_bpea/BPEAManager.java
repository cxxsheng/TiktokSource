package com.bytedance.location_bpea;

import android.bluetooth.BluetoothAdapter;
import android.bluetooth.BluetoothDevice;
import android.bluetooth.le.BluetoothLeScanner;
import android.bluetooth.le.ScanCallback;
import android.bluetooth.le.ScanFilter;
import android.bluetooth.le.ScanSettings;
import android.content.Context;
import android.hardware.Sensor;
import android.hardware.SensorManager;
import android.location.GnssStatus;
import android.location.GpsStatus;
import android.location.Location;
import android.location.LocationListener;
import android.location.LocationManager;
import android.net.wifi.ScanResult;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Looper;
import android.telephony.CellIdentityLte;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.TelephonyManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.gsm.GsmCellLocation;
import com.GlobalProxyLancet;
import com.bytedance.bdlocation.api.IBPEALocal;
import com.bytedance.bdlocation.client.BDLocationConfig;
import com.bytedance.bdlocation.entity.bpea.BPEACertCheckResult;
import com.bytedance.bdlocation.exception.BDLocationException;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.monitor.LocationMonitor;
import com.bytedance.bdlocation.permission.PermissionManager;
import com.bytedance.bdlocation.trace.LocateState;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.BluetoothEntry;
import com.bytedance.bpea.entry.api.device.info.SensorEntry;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.bpea.entry.api.device.info.WifiInfoEntry;
import com.bytedance.bpea.entry.api.device.info.WifiManagerEntry;
import com.bytedance.bpea.entry.api.location.LocationEntry;
import com.bytedance.bpea.entry.api.location.sdk.LocationCertCheckResult;
import com.bytedance.bpea.entry.api.location.sdk.LocationSDKEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.List;
import java.util.concurrent.Executor;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public class BPEAManager implements IBPEALocal {
    /* renamed from: com_bytedance_location_bpea_BPEAManager_-1804436046_android_location_LocationManager_registerGnssStatusCallback, reason: not valid java name */
    public static boolean m595x91321d1d(LocationManager locationManager, GnssStatus.Callback callback) {
        if (HeliosOptimize.shouldSkip(100011, locationManager)) {
            return locationManager.registerGnssStatusCallback(callback);
        }
        Object[] objArr = {callback};
        if (HeliosOptimize.shouldSkip(100011, locationManager, objArr)) {
            return locationManager.registerGnssStatusCallback(callback);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/location/GnssStatus$Callback;)Z");
        extraInfo.setHashTokenValue(-1804436046);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100011, "android/location/LocationManager", "registerGnssStatusCallback", locationManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : locationManager.registerGnssStatusCallback(callback);
    }

    public BPEAManager(Context context) {
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public Object getBpeaCert(String str) {
        try {
            return TokenCert.with("bpea-location_sdk_rescan_wifi");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.location_bpea.BPEAManager", "getBpeaCert", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public String getBpeaToken(Object obj) throws BDLocationException {
        if (obj == null) {
            return "bpea-error-token";
        }
        try {
            return ((Cert) obj).certToken();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getBpeaToken", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBpeaToken error:");
            sb.append(e.toString());
            Logger.i(StringBuilderCache.release(sb));
            throw new BDLocationException("BPEA getBpeaToken Exception", "unknown", "82");
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public String getAddress(BluetoothDevice bluetoothDevice, Object obj) {
        boolean z;
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA bluetooth getAddress bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    return BluetoothEntry.getAddressUnsafe(bluetoothDevice, (Cert) obj);
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getAddress", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    Logger.i("BPEAException getAddress error:" + e.getErrorCode());
                    LocateState.privacyMethodExecuteSubtract();
                    return "";
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getAddress", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getAddress error");
                LocateState.privacyMethodExecuteSubtract();
                return "";
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public List<CellInfo> getAllCellInfo(TelephonyManager telephonyManager, Object obj) {
        boolean z;
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getAllCellInfo bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    return TelephonyManagerEntry.getAllCellInfoUnsafe(telephonyManager, (Cert) obj);
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getAllCellInfo", "java/lang/ClassCastException", ProfileManager.VERSION);
                    Logger.e("ClassCastException getAllCellInfo error" + e);
                    LocateState.privacyMethodExecuteSubtract();
                    return null;
                }
            } catch (BPEAException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getAllCellInfo", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                Logger.i("BPEAException getAllCellInfo error:" + e2.getErrorCode());
                LocateState.privacyMethodExecuteSubtract();
                return null;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public String getBSSID(WifiInfo wifiInfo, Object obj) {
        boolean z;
        try {
            try {
                LocateState.privacyMethodExecuteAdd();
                StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getBSSID bpeaCert:");
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                Logger.i(sb.toString());
                return WifiInfoEntry.getBSSIDUnsafe(wifiInfo, (Cert) obj);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getBSSID", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                Logger.i("BPEAException getBSSID error:" + e.getErrorCode());
                LocateState.privacyMethodExecuteSubtract();
                return null;
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getBSSID", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getBSSID error");
                LocateState.privacyMethodExecuteSubtract();
                return null;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getBaseStationId(CdmaCellLocation cdmaCellLocation, Object obj) {
        boolean z;
        try {
            try {
                LocateState.privacyMethodExecuteAdd();
                StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getBaseStationId bpeaCert:");
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                Logger.i(sb.toString());
                return TelephonyManagerEntry.getBaseStationIdUnsafe(cdmaCellLocation, (Cert) obj).intValue();
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getBaseStationId", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                Logger.i("BPEAException getBaseStationId error:" + e.getErrorCode());
                LocateState.privacyMethodExecuteSubtract();
                return -1;
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getBaseStationId", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getBaseStationId error");
                LocateState.privacyMethodExecuteSubtract();
                return -1;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getBaseStationLatitude(CdmaCellLocation cdmaCellLocation, Object obj) {
        boolean z;
        try {
            try {
                LocateState.privacyMethodExecuteAdd();
                StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getBaseStationLatitude bpeaCert:");
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                Logger.i(sb.toString());
                return TelephonyManagerEntry.getBaseStationLatitudeUnsafe(cdmaCellLocation, (Cert) obj).intValue();
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getBaseStationLatitude", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                Logger.i("BPEAException getBaseStationLatitude error:" + e.getErrorCode());
                LocateState.privacyMethodExecuteSubtract();
                return UserPublishActiveness.INVALID_VALUE;
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getBaseStationLatitude", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getBaseStationLatitude error");
                LocateState.privacyMethodExecuteSubtract();
                return UserPublishActiveness.INVALID_VALUE;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getBaseStationLongitude(CdmaCellLocation cdmaCellLocation, Object obj) {
        boolean z;
        try {
            try {
                LocateState.privacyMethodExecuteAdd();
                StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getBaseStationLongitude bpeaCert:");
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                Logger.i(sb.toString());
                return TelephonyManagerEntry.getBaseStationLongitudeUnsafe(cdmaCellLocation, (Cert) obj).intValue();
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getBaseStationLongitude", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                Logger.i("BPEAException getBaseStationLongitude error:" + e.getErrorCode());
                LocateState.privacyMethodExecuteSubtract();
                return UserPublishActiveness.INVALID_VALUE;
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getBaseStationLongitude", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getBaseStationLongitude error");
                LocateState.privacyMethodExecuteSubtract();
                return UserPublishActiveness.INVALID_VALUE;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public CellLocation getCellLocation(TelephonyManager telephonyManager, Object obj) {
        boolean z;
        try {
            try {
                LocateState.privacyMethodExecuteAdd();
                StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getCellLocation bpeaCert:");
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                Logger.i(sb.toString());
                return TelephonyManagerEntry.getCellLocationUnsafe(telephonyManager, (Cert) obj);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getCellLocation", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                Logger.i("BPEAException getCellLocation error:" + e.getErrorCode());
                LocateState.privacyMethodExecuteSubtract();
                return null;
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getCellLocation", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getCellLocation error");
                LocateState.privacyMethodExecuteSubtract();
                return null;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getCid(GsmCellLocation gsmCellLocation, Object obj) {
        boolean z;
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getCid bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    return TelephonyManagerEntry.getCidUnsafe(gsmCellLocation, (Cert) obj).intValue();
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getCid", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    Logger.i("BPEAException getCid error:" + e.getErrorCode());
                    LocateState.privacyMethodExecuteSubtract();
                    return -1;
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getCid", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getCid error");
                LocateState.privacyMethodExecuteSubtract();
                return -1;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public WifiInfo getConnectionInfo(WifiManager wifiManager, Object obj) {
        boolean z;
        try {
            try {
                LocateState.privacyMethodExecuteAdd();
                StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getConnectionInfo bpeaCert:");
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                Logger.i(sb.toString());
                return WifiManagerEntry.getConnectionInfoUnsafe(wifiManager, (Cert) obj);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "gcon12i", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                Logger.i("BPEAException getConnectionInfo error:" + e.getErrorCode());
                LocateState.privacyMethodExecuteSubtract();
                return null;
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "gcon12i", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getConnectionInfo error");
                LocateState.privacyMethodExecuteSubtract();
                return null;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getLac(GsmCellLocation gsmCellLocation, Object obj) {
        boolean z;
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getLac bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    return TelephonyManagerEntry.getLacUnsafe(gsmCellLocation, (Cert) obj).intValue();
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getLac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    Logger.i("BPEAException getLac error:" + e.getErrorCode());
                    LocateState.privacyMethodExecuteSubtract();
                    return -1;
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getLac", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getLac error");
                LocateState.privacyMethodExecuteSubtract();
                return -1;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getNetworkId(CdmaCellLocation cdmaCellLocation, Object obj) {
        boolean z;
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getNetworkId bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    return TelephonyManagerEntry.getNetworkIdUnsafe(cdmaCellLocation, (Cert) obj).intValue();
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getNetworkId", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    Logger.i("BPEAException getNetworkId error:" + e.getErrorCode());
                    LocateState.privacyMethodExecuteSubtract();
                    return -1;
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getNetworkId", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getNetworkId error");
                LocateState.privacyMethodExecuteSubtract();
                return -1;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getPsc(GsmCellLocation gsmCellLocation, Object obj) {
        boolean z;
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getPsc bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    return TelephonyManagerEntry.getPscUnsafe(gsmCellLocation, (Cert) obj).intValue();
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getPsc", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    Logger.i("BPEAException getPsc error:" + e.getErrorCode());
                    LocateState.privacyMethodExecuteSubtract();
                    return -1;
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getPsc", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getPsc error");
                LocateState.privacyMethodExecuteSubtract();
                return -1;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public String getSSID(WifiInfo wifiInfo, Object obj) {
        boolean z;
        try {
            try {
                LocateState.privacyMethodExecuteAdd();
                StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getSSID bpeaCert:");
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                Logger.i(sb.toString());
                return WifiInfoEntry.getSSIDUnsafe(wifiInfo, (Cert) obj);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "gssid", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                Logger.i("BPEAException getBSSID error:" + e.getErrorCode());
                LocateState.privacyMethodExecuteSubtract();
                return null;
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "gssid", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getBSSID error");
                LocateState.privacyMethodExecuteSubtract();
                return null;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public List<ScanResult> getScanResults(WifiManager wifiManager, Object obj) {
        boolean z;
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getScanResults bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    return WifiManagerEntry.getScanResultsUnsafe(wifiManager, (Cert) obj);
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getScanResults", "java/lang/ClassCastException", ProfileManager.VERSION);
                    Logger.e("ClassCastException getScanResults error" + e);
                    LocateState.privacyMethodExecuteSubtract();
                    return null;
                }
            } catch (BPEAException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getScanResults", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                Logger.i("BPEAException getScanResults error:" + e2.getErrorCode());
                LocateState.privacyMethodExecuteSubtract();
                return null;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getSystemId(CdmaCellLocation cdmaCellLocation, Object obj) {
        boolean z;
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getSystemId bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    return TelephonyManagerEntry.getSystemIdUnsafe(cdmaCellLocation, (Cert) obj).intValue();
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getSystemId", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    Logger.i("BPEAException getSystemId error:" + e.getErrorCode());
                    LocateState.privacyMethodExecuteSubtract();
                    return -1;
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getSystemId", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getSystemId error");
                LocateState.privacyMethodExecuteSubtract();
                return -1;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public int getTac(CellIdentityLte cellIdentityLte, Object obj) {
        boolean z;
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getTac bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    return TelephonyManagerEntry.getTacUnsafe(cellIdentityLte, (Cert) obj).intValue();
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getTac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    Logger.i("BPEAException getTac error:" + e.getErrorCode());
                    LocateState.privacyMethodExecuteSubtract();
                    return UserPublishActiveness.INVALID_VALUE;
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getTac", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getTac error");
                LocateState.privacyMethodExecuteSubtract();
                return UserPublishActiveness.INVALID_VALUE;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public boolean startDiscovery(BluetoothAdapter bluetoothAdapter, Object obj) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 31 && !PermissionManager.hasBluetoothPermissions(BDLocationConfig.getContext())) {
            return false;
        }
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA bluetooth startDiscovery bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    return BluetoothEntry.startDiscoveryUnsafe(bluetoothAdapter, (Cert) obj).booleanValue();
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "stdis6", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    Logger.i("BPEAException startDiscovery error:" + e.getErrorCode());
                    return false;
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "stdis6", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException startDiscovery error");
                return false;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public boolean wifiStartScan(WifiManager wifiManager, Object obj) {
        boolean z;
        try {
            try {
                LocateState.privacyMethodExecuteAdd();
                StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA wifiStartScan bpeaCert:");
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                Logger.i(sb.toString());
                return WifiManagerEntry.startScanUnsafe(wifiManager, (Cert) obj);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "wifiStartScan", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                Logger.i("BPEAException wifiStartScan error:" + e.getErrorCode());
                return false;
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "wifiStartScan", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException wifiStartScan error");
                return false;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public BPEACertCheckResult checkAndTranslateCert(Object obj, String str) throws JSONException, BDLocationException {
        String str2 = "";
        try {
            String bpeaToken = getBpeaToken(obj);
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LocationPrivacy API BPEA checkAndTranslateCert action:");
                sb.append(str);
                Logger.i(StringBuilderCache.release(sb));
                long jCurrentTimeMillis = System.currentTimeMillis();
                BPEACertCheckResult checkResult = getCheckResult(bpeaToken, str, LocationSDKEntry.Companion.checkAndTranslateCert((Cert) obj, str));
                LocationMonitor.doBpeaCertCheck(str, true, "", System.currentTimeMillis() - jCurrentTimeMillis);
                return checkResult;
            } catch (BDLocationException e) {
                e = e;
                str2 = bpeaToken;
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "checkAndTranslateCert", "com/bytedance/bdlocation/exception/BDLocationException", ProfileManager.VERSION);
                LocationMonitor.doBpeaCertCheck(str, false, str2, 0L);
                throw e;
            } catch (BPEAException e2) {
                e = e2;
                str2 = bpeaToken;
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "checkAndTranslateCert", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                LocationMonitor.doBpeaCertCheck(str, false, str2, 0L);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BPEA requestLocationUpdates error:");
                sb2.append(e.getErrorMsg());
                throw new BDLocationException(StringBuilderCache.release(sb2), "unknown", "58");
            } catch (ClassCastException e3) {
                e = e3;
                str2 = bpeaToken;
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "checkAndTranslateCert", "java/lang/ClassCastException", ProfileManager.VERSION);
                LocationMonitor.doBpeaCertCheck(str, false, str2, 0L);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("BPEA Cert ClassCastException:");
                sb3.append(e.getMessage());
                throw new BDLocationException(StringBuilderCache.release(sb3), "unknown", "82");
            }
        } catch (BDLocationException e4) {
            e = e4;
        } catch (BPEAException e5) {
            e = e5;
        } catch (ClassCastException e6) {
            e = e6;
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public void registerGnssStatusCallback(LocationManager locationManager, GnssStatus.Callback callback, Object obj) {
        boolean z;
        try {
            try {
                LocateState.privacyMethodExecuteAdd();
                StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA registerGnssStatusCallback bpeaCert:");
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                Logger.i(sb.toString());
                m595x91321d1d(locationManager, callback);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "registerGnssStatusCallback", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException addGpsStatusListener error");
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    private BPEACertCheckResult getCheckResult(String str, String str2, LocationCertCheckResult locationCertCheckResult) throws JSONException {
        JSONObject configParams;
        BPEACertCheckResult bPEACertCheckResult = new BPEACertCheckResult();
        if (locationCertCheckResult != null) {
            bPEACertCheckResult.setCode(locationCertCheckResult.getCode());
            bPEACertCheckResult.setMsg(locationCertCheckResult.getMsg());
            if (locationCertCheckResult.getParams() != null && (configParams = locationCertCheckResult.getParams().getConfigParams()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("BPEACertCheckResult params is:");
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(configParams));
                Logger.i(StringBuilderCache.release(sb));
                bPEACertCheckResult.setParams(configParams);
            }
        }
        if (bPEACertCheckResult.getParams() == null) {
            Logger.i("BPEACertCheckResult params is null");
            LocationMonitor.doBpeaCertParamsNull(str, str2);
        }
        return bPEACertCheckResult;
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public void addGpsStatusListener(LocationManager locationManager, GpsStatus.Listener listener, Object obj) {
        boolean z;
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA addGpsStatusListener bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    LocationEntry.addGpsStatusListener(locationManager, listener, (Cert) obj);
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "addGpsStatusListener", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    Logger.i("BPEAException addGpsStatusListener error:" + e.getErrorCode());
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "addGpsStatusListener", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException addGpsStatusListener error");
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public Sensor getDefaultSensor(SensorManager sensorManager, int i, Object obj) {
        Cert certWith;
        boolean z;
        try {
            try {
                LocateState.privacyMethodExecuteAdd();
                if (obj == null) {
                    certWith = TokenCert.with("bpea-location_sdk_collect_sensor_info");
                } else {
                    certWith = (Cert) obj;
                }
                StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA sensor getDefaultSensor bpeaCert:");
                if (certWith != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                Logger.i(sb.toString());
                return SensorEntry.Companion.getDefaultSensor(sensorManager, i, certWith);
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getDefaultSensor", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getDefaultSensor error");
                LocateState.privacyMethodExecuteSubtract();
                return null;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public Location getLastKnownLocation(LocationManager locationManager, String str, Object obj) {
        boolean z;
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA getLastKnownLocation bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    return LocationEntry.getLastKnownLocation(locationManager, str, (Cert) obj);
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "getLastKnownLocation", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    Logger.i("BPEAException getLastKnownLocation error:" + e.getErrorCode());
                    LocateState.privacyMethodExecuteSubtract();
                    return null;
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "getLastKnownLocation", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException getLastKnownLocation error");
                LocateState.privacyMethodExecuteSubtract();
                return null;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public boolean startLeScan(BluetoothAdapter bluetoothAdapter, BluetoothAdapter.LeScanCallback leScanCallback, Object obj) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 31 && !PermissionManager.hasBluetoothPermissions(BDLocationConfig.getContext())) {
            return false;
        }
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA bluetooth startLeScan bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    return BluetoothEntry.startLeScanUnsafe(bluetoothAdapter, leScanCallback, (Cert) obj).booleanValue();
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "startLeScan", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    Logger.i("BPEAException startLeScan error:" + e.getErrorCode());
                    return false;
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "startLeScan", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException startLeScan error");
                return false;
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public void requestCellInfoUpdate(TelephonyManager telephonyManager, Executor executor, TelephonyManager.CellInfoCallback cellInfoCallback, Object obj) {
        boolean z;
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = new StringBuilder("LocationPrivacy API BPEA requestCellInfoUpdate bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(sb.toString());
                    TelephonyManagerEntry.requestCellInfoUpdateUnsafe(telephonyManager, executor, cellInfoCallback, (Cert) obj);
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "requestCellInfoUpdate", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    Logger.i("BPEAException requestCellInfoUpdate error:" + e.getErrorCode());
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "requestCellInfoUpdate", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException requestCellInfoUpdate error");
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public void bluetoothStartScan(BluetoothLeScanner bluetoothLeScanner, List<ScanFilter> list, ScanSettings scanSettings, ScanCallback scanCallback, Object obj) {
        boolean z;
        if (Build.VERSION.SDK_INT >= 31 && !PermissionManager.hasBluetoothPermissions(BDLocationConfig.getContext())) {
            return;
        }
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LocationPrivacy API BPEA bluetooth startScan bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(StringBuilderCache.release(sb));
                    BluetoothEntry.startScanUnsafe(bluetoothLeScanner, list, scanSettings, scanCallback, (Cert) obj);
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "bluetoothStartScan", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BPEAException startScan error:");
                    sb2.append(e.getErrorCode());
                    Logger.i(StringBuilderCache.release(sb2));
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "bluetoothStartScan", "java/lang/ClassCastException", ProfileManager.VERSION);
                Logger.i("ClassCastException startScan error");
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public void requestSingleUpdate(LocationManager locationManager, String str, LocationListener locationListener, Looper looper, Object obj) {
        boolean z;
        try {
            try {
                try {
                    LocateState.privacyMethodExecuteAdd();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("LocationPrivacy API BPEA requestSingleUpdate bpeaCert:");
                    if (obj != null) {
                        z = true;
                    } else {
                        z = false;
                    }
                    sb.append(z);
                    Logger.i(StringBuilderCache.release(sb));
                    LocationEntry.requestSingleUpdate(locationManager, str, locationListener, looper, (Cert) obj);
                } catch (BPEAException e) {
                    CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "requestSingleUpdate", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("BPEA requestLocationUpdates error:");
                    sb2.append(e.getErrorMsg());
                    throw new BDLocationException(StringBuilderCache.release(sb2), "unknown", "58");
                }
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "requestSingleUpdate", "java/lang/ClassCastException", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("BPEA Cert ClassCastException:");
                sb3.append(e2.getMessage());
                throw new BDLocationException(StringBuilderCache.release(sb3), "unknown", "82");
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }

    @Override // com.bytedance.bdlocation.api.IBPEALocal
    public void requestLocationUpdates(LocationManager locationManager, String str, long j, float f, LocationListener locationListener, Looper looper, Object obj) {
        boolean z;
        try {
            try {
                LocateState.privacyMethodExecuteAdd();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LocationPrivacy API BPEA requestLocationUpdates bpeaCert:");
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                Logger.i(StringBuilderCache.release(sb));
                if (PermissionManager.hasAnyPermission("android.permission.ACCESS_COARSE_LOCATION", "android.permission.ACCESS_FINE_LOCATION")) {
                    LocationEntry.requestLocationUpdates(locationManager, str, j, f, locationListener, looper, (Cert) obj);
                }
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.location_bpea.BPEAManager", "reloc1upd7", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("BPEA requestLocationUpdates error:");
                sb2.append(e.getErrorMsg());
                throw new BDLocationException(StringBuilderCache.release(sb2), "unknown", "58");
            } catch (ClassCastException e2) {
                CatcherTrace.reportThrowable(e2, "c.b.location_bpea.BPEAManager", "reloc1upd7", "java/lang/ClassCastException", ProfileManager.VERSION);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("BPEA Cert ClassCastException:");
                sb3.append(e2.getMessage());
                throw new BDLocationException(StringBuilderCache.release(sb3), "unknown", "82");
            }
        } finally {
            LocateState.privacyMethodExecuteSubtract();
        }
    }
}
