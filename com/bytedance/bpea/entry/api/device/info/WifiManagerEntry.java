package com.bytedance.bpea.entry.api.device.info;

import android.net.wifi.ScanResult;
import android.net.wifi.WifiConfiguration;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS841S0100000_10;

/* loaded from: classes3.dex */
public final class WifiManagerEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final void addSuggestionConnectionStatusListener(WifiManager wifiManager, Executor executor, WifiManager.SuggestionConnectionStatusListener suggestionConnectionStatusListener, Cert cert) {
        Companion.addSuggestionConnectionStatusListener(wifiManager, executor, suggestionConnectionStatusListener, cert);
    }

    @JvmStatic
    public static final void addSuggestionConnectionStatusListenerUnsafe(WifiManager wifiManager, Executor executor, WifiManager.SuggestionConnectionStatusListener suggestionConnectionStatusListener, Cert cert) {
        Companion.addSuggestionConnectionStatusListenerUnsafe(wifiManager, executor, suggestionConnectionStatusListener, cert);
    }

    @JvmStatic
    public static final List<WifiConfiguration> getConfiguredNetworks(WifiManager wifiManager, Cert cert) {
        return Companion.getConfiguredNetworks(wifiManager, cert);
    }

    @JvmStatic
    public static final List<WifiConfiguration> getConfiguredNetworksUnsafe(WifiManager wifiManager, Cert cert) {
        return Companion.getConfiguredNetworksUnsafe(wifiManager, cert);
    }

    @JvmStatic
    public static final WifiInfo getConnectionInfo(WifiManager wifiManager, Cert cert) {
        return Companion.getConnectionInfo(wifiManager, cert);
    }

    @JvmStatic
    public static final WifiInfo getConnectionInfoUnsafe(WifiManager wifiManager, Cert cert) {
        return Companion.getConnectionInfoUnsafe(wifiManager, cert);
    }

    @JvmStatic
    public static final List<ScanResult> getScanResults(WifiManager wifiManager, Cert cert) {
        return Companion.getScanResults(wifiManager, cert);
    }

    @JvmStatic
    public static final List<ScanResult> getScanResultsUnsafe(WifiManager wifiManager, Cert cert) {
        return Companion.getScanResultsUnsafe(wifiManager, cert);
    }

    @JvmStatic
    public static final Boolean startScan(WifiManager wifiManager, Cert cert) {
        return Companion.startScan(wifiManager, cert);
    }

    @JvmStatic
    public static final boolean startScanUnsafe(WifiManager wifiManager, Cert cert) {
        return Companion.startScanUnsafe(wifiManager, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final List<WifiConfiguration> getConfiguredNetworks(WifiManager wifiManager, Cert cert) {
            try {
                return WifiManagerEntry.Companion.getConfiguredNetworksUnsafe(wifiManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.WifiManagerEntry$Companion", "getConfiguredNetworks", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final List<WifiConfiguration> getConfiguredNetworksUnsafe(WifiManager wifiManager, Cert cert) {
            return (List) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_wifimanager_getConfiguredNetworks", 101001), new ALambdaS841S0100000_10(wifiManager, 77));
        }

        @JvmStatic
        public final WifiInfo getConnectionInfo(WifiManager wifiManager, Cert cert) {
            try {
                return WifiManagerEntry.Companion.getConnectionInfoUnsafe(wifiManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.WifiManagerEntry$Companion", "gcon12i", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final WifiInfo getConnectionInfoUnsafe(WifiManager wifiManager, Cert cert) {
            return (WifiInfo) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_wifimanager_getConnectionInfo", 102301), new ALambdaS841S0100000_10(wifiManager, 78));
        }

        @JvmStatic
        public final List<ScanResult> getScanResults(WifiManager wifiManager, Cert cert) {
            try {
                return WifiManagerEntry.Companion.getScanResultsUnsafe(wifiManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.WifiManagerEntry$Companion", "getScanResults", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final List<ScanResult> getScanResultsUnsafe(WifiManager wifiManager, Cert cert) {
            return (List) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_wifimanager_getScanResults", 102300), new ALambdaS841S0100000_10(wifiManager, 79));
        }

        @JvmStatic
        public final Boolean startScan(WifiManager wifiManager, Cert cert) {
            Boolean boolValueOf = Boolean.FALSE;
            try {
                boolValueOf = Boolean.valueOf(WifiManagerEntry.Companion.startScanUnsafe(wifiManager, cert));
                return boolValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.WifiManagerEntry$Companion", "startScan", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return boolValueOf;
            }
        }

        @JvmStatic
        public final boolean startScanUnsafe(WifiManager wifiManager, Cert cert) {
            return ((Boolean) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_wifimanager_startScan", 102302), new ALambdaS841S0100000_10(wifiManager, 80))).booleanValue();
        }

        @JvmStatic
        public final void addSuggestionConnectionStatusListener(WifiManager wifiManager, Executor executor, WifiManager.SuggestionConnectionStatusListener suggestionConnectionStatusListener, Cert cert) {
            try {
                WifiManagerEntry.Companion.addSuggestionConnectionStatusListenerUnsafe(wifiManager, executor, suggestionConnectionStatusListener, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.WifiManagerEntry$Companion", "addSuggestionConnectionStatusListener", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        @JvmStatic
        public final void addSuggestionConnectionStatusListenerUnsafe(final WifiManager wifiManager, final Executor executor, final WifiManager.SuggestionConnectionStatusListener suggestionConnectionStatusListener, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_wifimanager_addSuggestionConnectionStatusListener", 102303), new Function0<Unit>() { // from class: com.bytedance.bpea.entry.api.device.info.WifiManagerEntry$Companion$addSuggestionConnectionStatusListenerUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static void com_bytedance_bpea_entry_api_device_info_WifiManagerEntry$Companion$addSuggestionConnectionStatusListenerUnsafe$1_366274260_android_net_wifi_WifiManager_addSuggestionConnectionStatusListener(WifiManager wifiManager2, Executor executor2, WifiManager.SuggestionConnectionStatusListener suggestionConnectionStatusListener2) {
                    if (HeliosOptimize.shouldSkip(102303, wifiManager2)) {
                        wifiManager2.addSuggestionConnectionStatusListener(executor2, suggestionConnectionStatusListener2);
                        return;
                    }
                    Object[] objArr = {executor2, suggestionConnectionStatusListener2};
                    if (HeliosOptimize.shouldSkip(102303, wifiManager2, objArr)) {
                        wifiManager2.addSuggestionConnectionStatusListener(executor2, suggestionConnectionStatusListener2);
                        return;
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/util/concurrent/Executor;Landroid/net/wifi/WifiManager$SuggestionConnectionStatusListener;)V");
                    extraInfo.setHashTokenValue(366274260);
                    extraInfo.psm = 0;
                    if (heliosApiHook.preInvoke(102303, "android/net/wifi/WifiManager", "addSuggestionConnectionStatusListener", wifiManager2, objArr, "void", extraInfo).isIntercept()) {
                        return;
                    }
                    wifiManager2.addSuggestionConnectionStatusListener(executor2, suggestionConnectionStatusListener2);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    com_bytedance_bpea_entry_api_device_info_WifiManagerEntry$Companion$addSuggestionConnectionStatusListenerUnsafe$1_366274260_android_net_wifi_WifiManager_addSuggestionConnectionStatusListener(wifiManager, executor, suggestionConnectionStatusListener);
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
