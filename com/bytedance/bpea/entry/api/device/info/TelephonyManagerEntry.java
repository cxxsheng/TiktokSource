package com.bytedance.bpea.entry.api.device.info;

import android.os.PersistableBundle;
import android.telephony.CellIdentityLte;
import android.telephony.CellInfo;
import android.telephony.CellLocation;
import android.telephony.NetworkScan;
import android.telephony.NetworkScanRequest;
import android.telephony.PhoneStateListener;
import android.telephony.ServiceState;
import android.telephony.TelephonyManager;
import android.telephony.TelephonyScanManager;
import android.telephony.cdma.CdmaCellLocation;
import android.telephony.emergency.EmergencyNumber;
import android.telephony.gsm.GsmCellLocation;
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
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS155S0101000_10;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class TelephonyManagerEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final List<CellInfo> getAllCellInfo(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getAllCellInfo(telephonyManager, cert);
    }

    @JvmStatic
    public static final List<CellInfo> getAllCellInfoUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getAllCellInfoUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final Integer getBaseStationId(CdmaCellLocation cdmaCellLocation, Cert cert) {
        return Companion.getBaseStationId(cdmaCellLocation, cert);
    }

    @JvmStatic
    public static final Integer getBaseStationIdUnsafe(CdmaCellLocation cdmaCellLocation, Cert cert) {
        return Companion.getBaseStationIdUnsafe(cdmaCellLocation, cert);
    }

    @JvmStatic
    public static final Integer getBaseStationLatitude(CdmaCellLocation cdmaCellLocation, Cert cert) {
        return Companion.getBaseStationLatitude(cdmaCellLocation, cert);
    }

    @JvmStatic
    public static final Integer getBaseStationLatitudeUnsafe(CdmaCellLocation cdmaCellLocation, Cert cert) {
        return Companion.getBaseStationLatitudeUnsafe(cdmaCellLocation, cert);
    }

    @JvmStatic
    public static final Integer getBaseStationLongitude(CdmaCellLocation cdmaCellLocation, Cert cert) {
        return Companion.getBaseStationLongitude(cdmaCellLocation, cert);
    }

    @JvmStatic
    public static final Integer getBaseStationLongitudeUnsafe(CdmaCellLocation cdmaCellLocation, Cert cert) {
        return Companion.getBaseStationLongitudeUnsafe(cdmaCellLocation, cert);
    }

    @JvmStatic
    public static final PersistableBundle getCarrierConfig(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getCarrierConfig(telephonyManager, cert);
    }

    @JvmStatic
    public static final PersistableBundle getCarrierConfigUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getCarrierConfigUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final CellLocation getCellLocation(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getCellLocation(telephonyManager, cert);
    }

    @JvmStatic
    public static final CellLocation getCellLocationUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getCellLocationUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final Integer getCid(GsmCellLocation gsmCellLocation, Cert cert) {
        return Companion.getCid(gsmCellLocation, cert);
    }

    @JvmStatic
    public static final Integer getCidUnsafe(GsmCellLocation gsmCellLocation, Cert cert) {
        return Companion.getCidUnsafe(gsmCellLocation, cert);
    }

    @JvmStatic
    public static final Integer getDataNetworkType(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getDataNetworkType(telephonyManager, cert);
    }

    @JvmStatic
    public static final Integer getDataNetworkTypeUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getDataNetworkTypeUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getDeviceId(TelephonyManager telephonyManager, int i, Cert cert) {
        return Companion.getDeviceId(telephonyManager, i, cert);
    }

    @JvmStatic
    public static final String getDeviceId(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getDeviceId(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getDeviceIdUnsafe(TelephonyManager telephonyManager, int i, Cert cert) {
        return Companion.getDeviceIdUnsafe(telephonyManager, i, cert);
    }

    @JvmStatic
    public static final String getDeviceIdUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getDeviceIdUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getDeviceSoftwareVersion(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getDeviceSoftwareVersion(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getDeviceSoftwareVersionUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getDeviceSoftwareVersionUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final Map<Integer, List<EmergencyNumber>> getEmergencyNumberList(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getEmergencyNumberList(telephonyManager, cert);
    }

    @JvmStatic
    public static final Map<Integer, List<EmergencyNumber>> getEmergencyNumberListUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getEmergencyNumberListUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final String[] getForbiddenPlmns(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getForbiddenPlmns(telephonyManager, cert);
    }

    @JvmStatic
    public static final String[] getForbiddenPlmnsUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getForbiddenPlmnsUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getGroupIdLevel1(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getGroupIdLevel1(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getGroupIdLevel1Unsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getGroupIdLevel1Unsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getImei(TelephonyManager telephonyManager, int i, Cert cert) {
        return Companion.getImei(telephonyManager, i, cert);
    }

    @JvmStatic
    public static final String getImei(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getImei(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getImeiUnsafe(TelephonyManager telephonyManager, int i, Cert cert) {
        return Companion.getImeiUnsafe(telephonyManager, i, cert);
    }

    @JvmStatic
    public static final String getImeiUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getImeiUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final Integer getLac(GsmCellLocation gsmCellLocation, Cert cert) {
        return Companion.getLac(gsmCellLocation, cert);
    }

    @JvmStatic
    public static final Integer getLacUnsafe(GsmCellLocation gsmCellLocation, Cert cert) {
        return Companion.getLacUnsafe(gsmCellLocation, cert);
    }

    @JvmStatic
    public static final String getLine1Number(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getLine1Number(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getLine1NumberUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getLine1NumberUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getMeid(TelephonyManager telephonyManager, int i, Cert cert) {
        return Companion.getMeid(telephonyManager, i, cert);
    }

    @JvmStatic
    public static final String getMeid(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getMeid(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getMeidUnsafe(TelephonyManager telephonyManager, int i, Cert cert) {
        return Companion.getMeidUnsafe(telephonyManager, i, cert);
    }

    @JvmStatic
    public static final String getMeidUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getMeidUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getNetworkCountryIso(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getNetworkCountryIso(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getNetworkCountryIsoUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getNetworkCountryIsoUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final Integer getNetworkId(CdmaCellLocation cdmaCellLocation, Cert cert) {
        return Companion.getNetworkId(cdmaCellLocation, cert);
    }

    @JvmStatic
    public static final Integer getNetworkIdUnsafe(CdmaCellLocation cdmaCellLocation, Cert cert) {
        return Companion.getNetworkIdUnsafe(cdmaCellLocation, cert);
    }

    @JvmStatic
    public static final String getNetworkOperator(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getNetworkOperator(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getNetworkOperatorName(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getNetworkOperatorName(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getNetworkOperatorNameUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getNetworkOperatorNameUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getNetworkOperatorUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getNetworkOperatorUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final Integer getNetworkType(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getNetworkType(telephonyManager, cert);
    }

    @JvmStatic
    public static final int getNetworkTypeUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getNetworkTypeUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final Integer getPreferredOpportunisticDataSubscription(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getPreferredOpportunisticDataSubscription(telephonyManager, cert);
    }

    @JvmStatic
    public static final int getPreferredOpportunisticDataSubscriptionUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getPreferredOpportunisticDataSubscriptionUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final Integer getPsc(GsmCellLocation gsmCellLocation, Cert cert) {
        return Companion.getPsc(gsmCellLocation, cert);
    }

    @JvmStatic
    public static final Integer getPscUnsafe(GsmCellLocation gsmCellLocation, Cert cert) {
        return Companion.getPscUnsafe(gsmCellLocation, cert);
    }

    @JvmStatic
    public static final ServiceState getServiceState(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getServiceState(telephonyManager, cert);
    }

    @JvmStatic
    public static final ServiceState getServiceStateUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getServiceStateUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getSimCountIso(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getSimCountIso(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getSimCountIsoUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getSimCountIsoUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getSimOperator(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getSimOperator(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getSimOperatorUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getSimOperatorUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getSimSerialNumber(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getSimSerialNumber(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getSimSerialNumberUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getSimSerialNumberUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getSubscriberId(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getSubscriberId(telephonyManager, cert);
    }

    @JvmStatic
    public static final String getSubscriberIdUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getSubscriberIdUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final Integer getSubscriptionId(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getSubscriptionId(telephonyManager, cert);
    }

    @JvmStatic
    public static final int getSubscriptionIdUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.getSubscriptionIdUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final Integer getSystemId(CdmaCellLocation cdmaCellLocation, Cert cert) {
        return Companion.getSystemId(cdmaCellLocation, cert);
    }

    @JvmStatic
    public static final Integer getSystemIdUnsafe(CdmaCellLocation cdmaCellLocation, Cert cert) {
        return Companion.getSystemIdUnsafe(cdmaCellLocation, cert);
    }

    @JvmStatic
    public static final Integer getTac(CellIdentityLte cellIdentityLte, Cert cert) {
        return Companion.getTac(cellIdentityLte, cert);
    }

    @JvmStatic
    public static final Integer getTacUnsafe(CellIdentityLte cellIdentityLte, Cert cert) {
        return Companion.getTacUnsafe(cellIdentityLte, cert);
    }

    @JvmStatic
    public static final Boolean isDataRoamingEnabled(TelephonyManager telephonyManager, Cert cert) {
        return Companion.isDataRoamingEnabled(telephonyManager, cert);
    }

    @JvmStatic
    public static final boolean isDataRoamingEnabledUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.isDataRoamingEnabledUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final Boolean isModemEnabledForSlot(TelephonyManager telephonyManager, int i, Cert cert) {
        return Companion.isModemEnabledForSlot(telephonyManager, i, cert);
    }

    @JvmStatic
    public static final boolean isModemEnabledForSlotUnsafe(TelephonyManager telephonyManager, int i, Cert cert) {
        return Companion.isModemEnabledForSlotUnsafe(telephonyManager, i, cert);
    }

    @JvmStatic
    public static final Integer isMultiSimSupported(TelephonyManager telephonyManager, Cert cert) {
        return Companion.isMultiSimSupported(telephonyManager, cert);
    }

    @JvmStatic
    public static final int isMultiSimSupportedUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.isMultiSimSupportedUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final Boolean isWorldPhone(TelephonyManager telephonyManager, Cert cert) {
        return Companion.isWorldPhone(telephonyManager, cert);
    }

    @JvmStatic
    public static final boolean isWorldPhoneUnsafe(TelephonyManager telephonyManager, Cert cert) {
        return Companion.isWorldPhoneUnsafe(telephonyManager, cert);
    }

    @JvmStatic
    public static final void listen(TelephonyManager telephonyManager, PhoneStateListener phoneStateListener, int i, Cert cert) {
        Companion.listen(telephonyManager, phoneStateListener, i, cert);
    }

    @JvmStatic
    public static final void listenUnsafe(TelephonyManager telephonyManager, PhoneStateListener phoneStateListener, int i, Cert cert) {
        Companion.listenUnsafe(telephonyManager, phoneStateListener, i, cert);
    }

    @JvmStatic
    public static final void requestCellInfoUpdate(TelephonyManager telephonyManager, Executor executor, TelephonyManager.CellInfoCallback cellInfoCallback, Cert cert) {
        Companion.requestCellInfoUpdate(telephonyManager, executor, cellInfoCallback, cert);
    }

    @JvmStatic
    public static final void requestCellInfoUpdateUnsafe(TelephonyManager telephonyManager, Executor executor, TelephonyManager.CellInfoCallback cellInfoCallback, Cert cert) {
        Companion.requestCellInfoUpdateUnsafe(telephonyManager, executor, cellInfoCallback, cert);
    }

    @JvmStatic
    public static final NetworkScan requestNetworkScan(TelephonyManager telephonyManager, NetworkScanRequest networkScanRequest, Executor executor, TelephonyScanManager.NetworkScanCallback networkScanCallback, Cert cert) {
        return Companion.requestNetworkScan(telephonyManager, networkScanRequest, executor, networkScanCallback, cert);
    }

    @JvmStatic
    public static final NetworkScan requestNetworkScanUnsafe(TelephonyManager telephonyManager, NetworkScanRequest networkScanRequest, Executor executor, TelephonyScanManager.NetworkScanCallback networkScanCallback, Cert cert) {
        return Companion.requestNetworkScanUnsafe(telephonyManager, networkScanRequest, executor, networkScanCallback, cert);
    }

    @JvmStatic
    public static final Integer setForbiddenPlmns(TelephonyManager telephonyManager, List<String> list, Cert cert) {
        return Companion.setForbiddenPlmns(telephonyManager, list, cert);
    }

    @JvmStatic
    public static final int setForbiddenPlmnsUnsafe(TelephonyManager telephonyManager, List<String> list, Cert cert) {
        return Companion.setForbiddenPlmnsUnsafe(telephonyManager, list, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final List<CellInfo> getAllCellInfo(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getAllCellInfoUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getAllCellInfo", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final List<CellInfo> getAllCellInfoUnsafe(TelephonyManager telephonyManager, Cert cert) {
            return (List) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getAllCellInfo", 100909), new ALambdaS841S0100000_10(telephonyManager, 48));
        }

        @JvmStatic
        public final Integer getBaseStationId(CdmaCellLocation cdmaCellLocation, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getBaseStationIdUnsafe(cdmaCellLocation, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getBaseStationId", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final Integer getBaseStationIdUnsafe(CdmaCellLocation cdmaCellLocation, Cert cert) {
            return (Integer) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_cdmaCellLocationgetBaseStationId", 100901), new ALambdaS841S0100000_10(cdmaCellLocation, 49));
        }

        @JvmStatic
        public final Integer getBaseStationLatitude(CdmaCellLocation cdmaCellLocation, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getBaseStationLatitudeUnsafe(cdmaCellLocation, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getBaseStationLatitude", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final Integer getBaseStationLatitudeUnsafe(CdmaCellLocation cdmaCellLocation, Cert cert) {
            return (Integer) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_cdmaCellLocationgetBaseStationLatitude", 100902), new ALambdaS841S0100000_10(cdmaCellLocation, 50));
        }

        @JvmStatic
        public final Integer getBaseStationLongitude(CdmaCellLocation cdmaCellLocation, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getBaseStationLongitudeUnsafe(cdmaCellLocation, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getBaseStationLongitude", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final Integer getBaseStationLongitudeUnsafe(CdmaCellLocation cdmaCellLocation, Cert cert) {
            return (Integer) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_cdmaCellLocationgetBaseStationLongitude", 100903), new ALambdaS841S0100000_10(cdmaCellLocation, 51));
        }

        @JvmStatic
        public final PersistableBundle getCarrierConfig(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getCarrierConfigUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getCarrierConfig", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final PersistableBundle getCarrierConfigUnsafe(final TelephonyManager telephonyManager, Cert cert) {
            return (PersistableBundle) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getCarrierConfig", 102045), new Function0<PersistableBundle>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$getCarrierConfigUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ PersistableBundle invoke() {
                    return telephonyManager.getCarrierConfig();
                }
            });
        }

        @JvmStatic
        public final CellLocation getCellLocation(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getCellLocationUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getCellLocation", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final CellLocation getCellLocationUnsafe(TelephonyManager telephonyManager, Cert cert) {
            return (CellLocation) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getCellLocation", 100900), new ALambdaS841S0100000_10(telephonyManager, 52));
        }

        @JvmStatic
        public final Integer getCid(GsmCellLocation gsmCellLocation, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getCidUnsafe(gsmCellLocation, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getCid", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final Integer getCidUnsafe(GsmCellLocation gsmCellLocation, Cert cert) {
            return (Integer) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_gsmCellLocationgetCid", 100906), new ALambdaS841S0100000_10(gsmCellLocation, 53));
        }

        @JvmStatic
        public final Integer getDataNetworkType(TelephonyManager telephonyManager, Cert cert) {
            int dataNetworkTypeUnsafe = -1;
            try {
                dataNetworkTypeUnsafe = TelephonyManagerEntry.Companion.getDataNetworkTypeUnsafe(telephonyManager, cert);
                return dataNetworkTypeUnsafe;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "gdnetty", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return dataNetworkTypeUnsafe;
            }
        }

        @JvmStatic
        public final Integer getDataNetworkTypeUnsafe(TelephonyManager telephonyManager, Cert cert) {
            return (Integer) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getDataNetworkType", 102044), new ALambdaS841S0100000_10(telephonyManager, 54));
        }

        @JvmStatic
        public final String getDeviceId(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getDeviceIdUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "gdevid", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getDeviceIdUnsafe(TelephonyManager telephonyManager, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getDeviceId", 101600), new ALambdaS841S0100000_10(telephonyManager, 55));
        }

        @JvmStatic
        public final String getDeviceSoftwareVersion(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getDeviceSoftwareVersionUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getDeviceSoftwareVersion", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getDeviceSoftwareVersionUnsafe(TelephonyManager telephonyManager, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getDeviceSoftwareVersion", 102015), new ALambdaS841S0100000_10(telephonyManager, 56));
        }

        @JvmStatic
        public final Map<Integer, List<EmergencyNumber>> getEmergencyNumberList(TelephonyManager telephonyManager, Cert cert) {
            Map<Integer, List<EmergencyNumber>> map = new HashMap<>();
            try {
                map = TelephonyManagerEntry.Companion.getEmergencyNumberListUnsafe(telephonyManager, cert);
                return map;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getEmergencyNumberList", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return map;
            }
        }

        @JvmStatic
        public final Map<Integer, List<EmergencyNumber>> getEmergencyNumberListUnsafe(final TelephonyManager telephonyManager, Cert cert) {
            Object objCheckAndCall = BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getEmergencyNumberList", 102034), new Function0<Map<Integer, List<EmergencyNumber>>>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$getEmergencyNumberListUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* renamed from: com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getEmergencyNumberListUnsafe$1_-2048429373_android_telephony_TelephonyManager_getEmergencyNumberList, reason: not valid java name */
                public static Map m386xeaec5feb(TelephonyManager telephonyManager2) {
                    if (HeliosOptimize.shouldSkip(102034, telephonyManager2)) {
                        return telephonyManager2.getEmergencyNumberList();
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(102034, telephonyManager2, objArr)) {
                        return telephonyManager2.getEmergencyNumberList();
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/Map;");
                    extraInfo.setHashTokenValue(-2048429373);
                    extraInfo.psm = 1;
                    Result resultPreInvoke = heliosApiHook.preInvoke(102034, "android/telephony/TelephonyManager", "getEmergencyNumberList", telephonyManager2, objArr, "java.util.Map", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(102034, "android/telephony/TelephonyManager", "getEmergencyNumberList", telephonyManager2, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return (Map) resultPreInvoke.getReturnValue();
                    }
                    Map<Integer, List<EmergencyNumber>> emergencyNumberList = telephonyManager2.getEmergencyNumberList();
                    heliosApiHook.postInvoke(102034, "android/telephony/TelephonyManager", "getEmergencyNumberList", telephonyManager2, objArr, emergencyNumberList, extraInfo, true);
                    return emergencyNumberList;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Map<Integer, List<EmergencyNumber>> invoke() {
                    Map<Integer, List<EmergencyNumber>> emergencyNumberList = m386xeaec5feb(telephonyManager);
                    Intrinsics.checkExpressionValueIsNotNull(emergencyNumberList, "emergencyNumberList");
                    return emergencyNumberList;
                }
            });
            Intrinsics.checkExpressionValueIsNotNull(objCheckAndCall, "BaseAuthEntry.checkAndCa…yNumberList\n            }");
            return (Map) objCheckAndCall;
        }

        @JvmStatic
        public final String[] getForbiddenPlmns(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getForbiddenPlmnsUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getForbiddenPlmns", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final String[] getForbiddenPlmnsUnsafe(final TelephonyManager telephonyManager, Cert cert) {
            return (String[]) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getForbiddenPlmns", 102035), new Function0<String[]>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$getForbiddenPlmnsUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static String[] com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getForbiddenPlmnsUnsafe$1_1562863862_android_telephony_TelephonyManager_getForbiddenPlmns(TelephonyManager telephonyManager2) {
                    if (HeliosOptimize.shouldSkip(102035, telephonyManager2)) {
                        return telephonyManager2.getForbiddenPlmns();
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(102035, telephonyManager2, objArr)) {
                        return telephonyManager2.getForbiddenPlmns();
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()[Ljava/lang/String;");
                    extraInfo.setHashTokenValue(1562863862);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(102035, "android/telephony/TelephonyManager", "getForbiddenPlmns", telephonyManager2, objArr, "java.lang.String[]", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(102035, "android/telephony/TelephonyManager", "getForbiddenPlmns", telephonyManager2, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return (String[]) resultPreInvoke.getReturnValue();
                    }
                    String[] forbiddenPlmns = telephonyManager2.getForbiddenPlmns();
                    heliosApiHook.postInvoke(102035, "android/telephony/TelephonyManager", "getForbiddenPlmns", telephonyManager2, objArr, forbiddenPlmns, extraInfo, true);
                    return forbiddenPlmns;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String[] invoke() {
                    return com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getForbiddenPlmnsUnsafe$1_1562863862_android_telephony_TelephonyManager_getForbiddenPlmns(telephonyManager);
                }
            });
        }

        @JvmStatic
        public final String getGroupIdLevel1(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getGroupIdLevel1Unsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getGroupIdLevel1", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final String getGroupIdLevel1Unsafe(TelephonyManager telephonyManager, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getGroupIdLevel1", 102036), new ALambdaS841S0100000_10(telephonyManager, 57));
        }

        @JvmStatic
        public final String getImei(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getImeiUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "gime", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getImeiUnsafe(TelephonyManager telephonyManager, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getImei", 101601), new ALambdaS841S0100000_10(telephonyManager, 58));
        }

        @JvmStatic
        public final Integer getLac(GsmCellLocation gsmCellLocation, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getLacUnsafe(gsmCellLocation, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getLac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final Integer getLacUnsafe(GsmCellLocation gsmCellLocation, Cert cert) {
            return (Integer) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_gsmCellLocationgetLac", 100907), new ALambdaS841S0100000_10(gsmCellLocation, 59));
        }

        @JvmStatic
        public final String getLine1Number(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getLine1NumberUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getLine1Number", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final String getLine1NumberUnsafe(TelephonyManager telephonyManager, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getLine1Number", 102000), new ALambdaS841S0100000_10(telephonyManager, 60));
        }

        @JvmStatic
        public final String getMeid(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getMeidUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "gmei1", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getNetworkCountryIso(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getNetworkCountryIsoUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getNetworkCountryIso", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getNetworkCountryIsoUnsafe(TelephonyManager telephonyManager, Cert cert) {
            Object objCheckAndCall = BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getNetworkCountryIso", 102022), new ALambdaS841S0100000_10(telephonyManager, 61));
            Intrinsics.checkExpressionValueIsNotNull(objCheckAndCall, "BaseAuthEntry.checkAndCa…kCountryIso\n            }");
            return (String) objCheckAndCall;
        }

        @JvmStatic
        public final Integer getNetworkId(CdmaCellLocation cdmaCellLocation, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getNetworkIdUnsafe(cdmaCellLocation, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getNetworkId", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final Integer getNetworkIdUnsafe(CdmaCellLocation cdmaCellLocation, Cert cert) {
            return (Integer) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_cdmaCellLocationgetNetworkId", 100905), new ALambdaS841S0100000_10(cdmaCellLocation, 62));
        }

        @JvmStatic
        public final String getNetworkOperator(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getNetworkOperatorUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "gnetope2", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getNetworkOperatorName(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getNetworkOperatorNameUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "gnetope2na", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getNetworkOperatorNameUnsafe(TelephonyManager telephonyManager, Cert cert) {
            Object objCheckAndCall = BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getNetworkOperatorName", 102047), new ALambdaS841S0100000_10(telephonyManager, 63));
            Intrinsics.checkExpressionValueIsNotNull(objCheckAndCall, "BaseAuthEntry.checkAndCa…peratorName\n            }");
            return (String) objCheckAndCall;
        }

        @JvmStatic
        public final String getNetworkOperatorUnsafe(TelephonyManager telephonyManager, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getNetworkOperator", 102020), new ALambdaS841S0100000_10(telephonyManager, 64));
        }

        @JvmStatic
        public final Integer getNetworkType(TelephonyManager telephonyManager, Cert cert) {
            int iValueOf = -1;
            try {
                iValueOf = Integer.valueOf(TelephonyManagerEntry.Companion.getNetworkTypeUnsafe(telephonyManager, cert));
                return iValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "gnetty", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iValueOf;
            }
        }

        @JvmStatic
        public final int getNetworkTypeUnsafe(TelephonyManager telephonyManager, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getNetworkType", 102043), new ALambdaS841S0100000_10(telephonyManager, 65))).intValue();
        }

        @JvmStatic
        public final Integer getPreferredOpportunisticDataSubscription(TelephonyManager telephonyManager, Cert cert) {
            int iValueOf = -1;
            try {
                iValueOf = Integer.valueOf(TelephonyManagerEntry.Companion.getPreferredOpportunisticDataSubscriptionUnsafe(telephonyManager, cert));
                return iValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getPreferredOpportunisticDataSubscription", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iValueOf;
            }
        }

        @JvmStatic
        public final int getPreferredOpportunisticDataSubscriptionUnsafe(final TelephonyManager telephonyManager, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getPreferredOpportunisticDataSubscription", 102037), new Function0<Integer>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$getPreferredOpportunisticDataSubscriptionUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Integer invoke() {
                    return Integer.valueOf(telephonyManager.getPreferredOpportunisticDataSubscription());
                }
            })).intValue();
        }

        @JvmStatic
        public final Integer getPsc(GsmCellLocation gsmCellLocation, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getPscUnsafe(gsmCellLocation, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getPsc", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final Integer getPscUnsafe(GsmCellLocation gsmCellLocation, Cert cert) {
            return (Integer) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_gsmCellLocationgetPsc", 100908), new ALambdaS841S0100000_10(gsmCellLocation, 66));
        }

        @JvmStatic
        public final ServiceState getServiceState(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getServiceStateUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getServiceState", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final ServiceState getServiceStateUnsafe(final TelephonyManager telephonyManager, Cert cert) {
            return (ServiceState) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getServiceState", 102033), new Function0<ServiceState>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$getServiceStateUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ ServiceState invoke() {
                    return telephonyManager.getServiceState();
                }
            });
        }

        @JvmStatic
        public final String getSimCountIso(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getSimCountIsoUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getSimCountIso", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getSimCountIsoUnsafe(TelephonyManager telephonyManager, Cert cert) {
            Object objCheckAndCall = BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getSimCountIso", 102031), new ALambdaS841S0100000_10(telephonyManager, 67));
            Intrinsics.checkExpressionValueIsNotNull(objCheckAndCall, "BaseAuthEntry.checkAndCa…mCountryIso\n            }");
            return (String) objCheckAndCall;
        }

        @JvmStatic
        public final String getSimOperator(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getSimOperatorUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getSimOperator", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getSimOperatorUnsafe(TelephonyManager telephonyManager, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getSimOperator", 102021), new ALambdaS841S0100000_10(telephonyManager, 68));
        }

        @JvmStatic
        public final String getSimSerialNumber(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getSimSerialNumberUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "gsim1ser4num", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getSimSerialNumberUnsafe(TelephonyManager telephonyManager, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getSimSerialNumber", 101400), new ALambdaS841S0100000_10(telephonyManager, 69));
        }

        @JvmStatic
        public final String getSubscriberId(TelephonyManager telephonyManager, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getSubscriberIdUnsafe(telephonyManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getSubscriberId", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getSubscriberIdUnsafe(TelephonyManager telephonyManager, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getSubscriberId", 101900), new ALambdaS841S0100000_10(telephonyManager, 70));
        }

        @JvmStatic
        public final Integer getSubscriptionId(TelephonyManager telephonyManager, Cert cert) {
            int iValueOf = -1;
            try {
                iValueOf = Integer.valueOf(TelephonyManagerEntry.Companion.getSubscriptionIdUnsafe(telephonyManager, cert));
                return iValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getSubscriptionId", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iValueOf;
            }
        }

        @JvmStatic
        public final int getSubscriptionIdUnsafe(final TelephonyManager telephonyManager, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getSubscriptionId", 102014), new Function0<Integer>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$getSubscriptionIdUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                /* renamed from: com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getSubscriptionIdUnsafe$1_-2103779979_android_telephony_TelephonyManager_getSubscriptionId, reason: not valid java name */
                public static int m387x61fb7783(TelephonyManager telephonyManager2) {
                    if (HeliosOptimize.shouldSkip(102014, telephonyManager2)) {
                        return telephonyManager2.getSubscriptionId();
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(102014, telephonyManager2, objArr)) {
                        return telephonyManager2.getSubscriptionId();
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()I");
                    extraInfo.setHashTokenValue(-2103779979);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(102014, "android/telephony/TelephonyManager", "getSubscriptionId", telephonyManager2, objArr, "int", extraInfo);
                    return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : telephonyManager2.getSubscriptionId();
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Integer invoke() {
                    return Integer.valueOf(m387x61fb7783(telephonyManager));
                }
            })).intValue();
        }

        @JvmStatic
        public final Integer getSystemId(CdmaCellLocation cdmaCellLocation, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getSystemIdUnsafe(cdmaCellLocation, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getSystemId", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final Integer getSystemIdUnsafe(CdmaCellLocation cdmaCellLocation, Cert cert) {
            return (Integer) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_cdmaCellLocationgetSystemId", 100904), new ALambdaS841S0100000_10(cdmaCellLocation, 71));
        }

        @JvmStatic
        public final Integer getTac(CellIdentityLte cellIdentityLte, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getTacUnsafe(cellIdentityLte, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "getTac", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final Integer getTacUnsafe(CellIdentityLte cellIdentityLte, Cert cert) {
            return (Integer) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_cellIdentityLtegetTac", 102016), new ALambdaS841S0100000_10(cellIdentityLte, 72));
        }

        @JvmStatic
        public final Boolean isDataRoamingEnabled(TelephonyManager telephonyManager, Cert cert) {
            Boolean boolValueOf = Boolean.FALSE;
            try {
                boolValueOf = Boolean.valueOf(TelephonyManagerEntry.Companion.isDataRoamingEnabledUnsafe(telephonyManager, cert));
                return boolValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "isDataRoamingEnabled", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return boolValueOf;
            }
        }

        @JvmStatic
        public final boolean isDataRoamingEnabledUnsafe(final TelephonyManager telephonyManager, Cert cert) {
            return ((Boolean) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_isDataRoamingEnabled", 102038), new Function0<Boolean>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$isDataRoamingEnabledUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Boolean invoke() {
                    return Boolean.valueOf(telephonyManager.isDataRoamingEnabled());
                }
            })).booleanValue();
        }

        @JvmStatic
        public final Integer isMultiSimSupported(TelephonyManager telephonyManager, Cert cert) {
            int iValueOf = 1;
            try {
                iValueOf = Integer.valueOf(TelephonyManagerEntry.Companion.isMultiSimSupportedUnsafe(telephonyManager, cert));
                return iValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "isMultiSimSupported", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iValueOf;
            }
        }

        @JvmStatic
        public final int isMultiSimSupportedUnsafe(final TelephonyManager telephonyManager, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_isMultiSimSupported", 102040), new Function0<Integer>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$isMultiSimSupportedUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Integer invoke() {
                    return Integer.valueOf(telephonyManager.isMultiSimSupported());
                }
            })).intValue();
        }

        @JvmStatic
        public final Boolean isWorldPhone(TelephonyManager telephonyManager, Cert cert) {
            Boolean boolValueOf = Boolean.FALSE;
            try {
                boolValueOf = Boolean.valueOf(TelephonyManagerEntry.Companion.isWorldPhoneUnsafe(telephonyManager, cert));
                return boolValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "isWorldPhone", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return boolValueOf;
            }
        }

        @JvmStatic
        public final boolean isWorldPhoneUnsafe(TelephonyManager telephonyManager, Cert cert) {
            return ((Boolean) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_isWorldPhone", 102041), new ALambdaS841S0100000_10(telephonyManager, 73))).booleanValue();
        }

        @JvmStatic
        public final String getMeidUnsafe(final TelephonyManager telephonyManager, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getMeid", 101602), new Function0<String>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$getMeidUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static String com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getMeidUnsafe$1_995572467_android_telephony_TelephonyManager_getMeid(TelephonyManager telephonyManager2) {
                    if (HeliosOptimize.shouldSkip(101602, telephonyManager2)) {
                        return telephonyManager2.getMeid();
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(101602, telephonyManager2, objArr)) {
                        return telephonyManager2.getMeid();
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
                    extraInfo.setHashTokenValue(995572467);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(101602, "android/telephony/TelephonyManager", "getMeid", telephonyManager2, objArr, "java.lang.String", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(101602, "android/telephony/TelephonyManager", "getMeid", telephonyManager2, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return (String) resultPreInvoke.getReturnValue();
                    }
                    String meid = telephonyManager2.getMeid();
                    heliosApiHook.postInvoke(101602, "android/telephony/TelephonyManager", "getMeid", telephonyManager2, objArr, meid, extraInfo, true);
                    return meid;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    return com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getMeidUnsafe$1_995572467_android_telephony_TelephonyManager_getMeid(telephonyManager);
                }
            });
        }

        @JvmStatic
        public final String getMeidUnsafe(final TelephonyManager telephonyManager, final int i, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getMeid", 101602), new Function0<String>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$getMeidUnsafe$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static String com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getMeidUnsafe$2_995572468_android_telephony_TelephonyManager_getMeid(TelephonyManager telephonyManager2, int i2) {
                    if (HeliosOptimize.shouldSkip(101602, telephonyManager2)) {
                        return telephonyManager2.getMeid(i2);
                    }
                    Object[] objArr = {Integer.valueOf(i2)};
                    if (HeliosOptimize.shouldSkip(101602, telephonyManager2, objArr)) {
                        return telephonyManager2.getMeid(i2);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/lang/String;");
                    extraInfo.setHashTokenValue(995572468);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(101602, "android/telephony/TelephonyManager", "getMeid", telephonyManager2, objArr, "java.lang.String", extraInfo);
                    if (resultPreInvoke.isIntercept()) {
                        heliosApiHook.postInvoke(101602, "android/telephony/TelephonyManager", "getMeid", telephonyManager2, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
                        return (String) resultPreInvoke.getReturnValue();
                    }
                    String meid = telephonyManager2.getMeid(i2);
                    heliosApiHook.postInvoke(101602, "android/telephony/TelephonyManager", "getMeid", telephonyManager2, objArr, meid, extraInfo, true);
                    return meid;
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ String invoke() {
                    return com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getMeidUnsafe$2_995572468_android_telephony_TelephonyManager_getMeid(telephonyManager, i);
                }
            });
        }

        @JvmStatic
        public final Boolean isModemEnabledForSlot(TelephonyManager telephonyManager, int i, Cert cert) {
            Boolean boolValueOf = Boolean.FALSE;
            try {
                boolValueOf = Boolean.valueOf(TelephonyManagerEntry.Companion.isModemEnabledForSlotUnsafe(telephonyManager, i, cert));
                return boolValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "isModemEnabledForSlot", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return boolValueOf;
            }
        }

        @JvmStatic
        public final boolean isModemEnabledForSlotUnsafe(final TelephonyManager telephonyManager, final int i, Cert cert) {
            return ((Boolean) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_isModemEnabledForSlot", 102039), new Function0<Boolean>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$isModemEnabledForSlotUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Boolean invoke() {
                    return Boolean.valueOf(telephonyManager.isModemEnabledForSlot(i));
                }
            })).booleanValue();
        }

        @JvmStatic
        public final int setForbiddenPlmnsUnsafe(final TelephonyManager telephonyManager, final List<String> list, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_setForbiddenPlmns", 102042), new Function0<Integer>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$setForbiddenPlmnsUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Integer invoke() {
                    return Integer.valueOf(telephonyManager.setForbiddenPlmns(list));
                }
            })).intValue();
        }

        @JvmStatic
        public final String getDeviceId(TelephonyManager telephonyManager, int i, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getDeviceIdUnsafe(telephonyManager, i, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "gdevid", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getDeviceIdUnsafe(TelephonyManager telephonyManager, int i, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getDeviceId", 101600), new ALambdaS155S0101000_10(telephonyManager, i, 6));
        }

        @JvmStatic
        public final String getImei(TelephonyManager telephonyManager, int i, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getImeiUnsafe(telephonyManager, i, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "gime", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final String getImeiUnsafe(TelephonyManager telephonyManager, int i, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_getImei", 101601), new ALambdaS155S0101000_10(telephonyManager, i, 7));
        }

        @JvmStatic
        public final String getMeid(TelephonyManager telephonyManager, int i, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.getMeidUnsafe(telephonyManager, i, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "gmei1", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return "";
            }
        }

        @JvmStatic
        public final Integer setForbiddenPlmns(TelephonyManager telephonyManager, List<String> list, Cert cert) {
            int iValueOf = -1;
            try {
                iValueOf = Integer.valueOf(TelephonyManagerEntry.Companion.setForbiddenPlmnsUnsafe(telephonyManager, list, cert));
                return iValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "setForbiddenPlmns", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iValueOf;
            }
        }

        @JvmStatic
        public final void listen(TelephonyManager telephonyManager, PhoneStateListener phoneStateListener, int i, Cert cert) {
            try {
                TelephonyManagerEntry.Companion.listenUnsafe(telephonyManager, phoneStateListener, i, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "listen", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        @JvmStatic
        public final void listenUnsafe(final TelephonyManager telephonyManager, final PhoneStateListener phoneStateListener, final int i, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_listen", 100913), new Function0<Unit>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$listenUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static void com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$listenUnsafe$1_1687335251_android_telephony_TelephonyManager_listen(TelephonyManager telephonyManager2, PhoneStateListener phoneStateListener2, int i2) {
                    if (HeliosOptimize.shouldSkip(100913, telephonyManager2)) {
                        telephonyManager2.listen(phoneStateListener2, i2);
                        return;
                    }
                    Object[] objArr = {phoneStateListener2, Integer.valueOf(i2)};
                    if (HeliosOptimize.shouldSkip(100913, telephonyManager2, objArr)) {
                        telephonyManager2.listen(phoneStateListener2, i2);
                        return;
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/telephony/PhoneStateListener;I)V");
                    extraInfo.setHashTokenValue(1687335251);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100913, "android/telephony/TelephonyManager", "listen", telephonyManager2, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                    telephonyManager2.listen(phoneStateListener2, i2);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$listenUnsafe$1_1687335251_android_telephony_TelephonyManager_listen(telephonyManager, phoneStateListener, i);
                    return Unit.INSTANCE;
                }
            });
        }

        @JvmStatic
        public final void requestCellInfoUpdate(TelephonyManager telephonyManager, Executor executor, TelephonyManager.CellInfoCallback cellInfoCallback, Cert cert) {
            try {
                TelephonyManagerEntry.Companion.requestCellInfoUpdateUnsafe(telephonyManager, executor, cellInfoCallback, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "requestCellInfoUpdate", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        @JvmStatic
        public final void requestCellInfoUpdateUnsafe(final TelephonyManager telephonyManager, final Executor executor, final TelephonyManager.CellInfoCallback cellInfoCallback, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_requestCellInfoUpdate", 100910), new Function0<Unit>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$requestCellInfoUpdateUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static void android_telephony_TelephonyManager_fork_by_transmit_requestCellInfoUpdate(TelephonyManager telephonyManager2, Executor executor2, TelephonyManager.CellInfoCallback cellInfoCallback2) {
                    if (cellInfoCallback2 != null) {
                        CallbackContextCarrier.captureAndSet(cellInfoCallback2);
                    }
                    com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$requestCellInfoUpdateUnsafe$1_1307697148_android_telephony_TelephonyManager_requestCellInfoUpdate(telephonyManager2, executor2, cellInfoCallback2);
                }

                public static void com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$requestCellInfoUpdateUnsafe$1_1307697148_android_telephony_TelephonyManager_requestCellInfoUpdate(TelephonyManager telephonyManager2, Executor executor2, TelephonyManager.CellInfoCallback cellInfoCallback2) {
                    if (HeliosOptimize.shouldSkip(100910, telephonyManager2)) {
                        telephonyManager2.requestCellInfoUpdate(executor2, cellInfoCallback2);
                        return;
                    }
                    Object[] objArr = {executor2, cellInfoCallback2};
                    if (HeliosOptimize.shouldSkip(100910, telephonyManager2, objArr)) {
                        telephonyManager2.requestCellInfoUpdate(executor2, cellInfoCallback2);
                        return;
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/util/concurrent/Executor;Landroid/telephony/TelephonyManager$CellInfoCallback;)V");
                    extraInfo.setHashTokenValue(1307697148);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(100910, "android/telephony/TelephonyManager", "requestCellInfoUpdate", telephonyManager2, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                    telephonyManager2.requestCellInfoUpdate(executor2, cellInfoCallback2);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    android_telephony_TelephonyManager_fork_by_transmit_requestCellInfoUpdate(telephonyManager, executor, cellInfoCallback);
                    return Unit.INSTANCE;
                }
            });
        }

        @JvmStatic
        public final NetworkScan requestNetworkScan(TelephonyManager telephonyManager, NetworkScanRequest networkScanRequest, Executor executor, TelephonyScanManager.NetworkScanCallback networkScanCallback, Cert cert) {
            try {
                return TelephonyManagerEntry.Companion.requestNetworkScanUnsafe(telephonyManager, networkScanRequest, executor, networkScanCallback, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelephonyManagerEntry$Companion", "requestNetworkScan", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final NetworkScan requestNetworkScanUnsafe(final TelephonyManager telephonyManager, final NetworkScanRequest networkScanRequest, final Executor executor, final TelephonyScanManager.NetworkScanCallback networkScanCallback, Cert cert) {
            return (NetworkScan) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telephonyManager_requestNetworkScan", 102032), new Function0<NetworkScan>() { // from class: com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry$Companion$requestNetworkScanUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ NetworkScan invoke() {
                    return telephonyManager.requestNetworkScan(networkScanRequest, executor, networkScanCallback);
                }
            });
        }
    }
}
