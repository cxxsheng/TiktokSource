package com.bytedance.bpea.entry.api.device.info;

import android.telecom.PhoneAccountHandle;
import android.telecom.TelecomManager;
import com.GlobalProxyLancet;
import com.bytedance.bpea.basics.BPEAException;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.entry.common.BaseAuthEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS159S0110000_49;
import kotlin.jvm.internal.ALambdaS535S0200000_10;
import kotlin.jvm.internal.ALambdaS880S0100000_49;

/* loaded from: classes46.dex */
public final class TelecomManagerEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final String getLine1Number(TelecomManager telecomManager, PhoneAccountHandle phoneAccountHandle, Cert cert) {
        return Companion.getLine1Number(telecomManager, phoneAccountHandle, cert);
    }

    @JvmStatic
    public static final String getLine1NumberUnsafe(TelecomManager telecomManager, PhoneAccountHandle phoneAccountHandle, Cert cert) {
        return Companion.getLine1NumberUnsafe(telecomManager, phoneAccountHandle, cert);
    }

    @JvmStatic
    public static final Boolean isInCall(TelecomManager telecomManager, Cert cert) {
        return Companion.isInCall(telecomManager, cert);
    }

    @JvmStatic
    public static final boolean isInCallUnsafe(TelecomManager telecomManager, Cert cert) {
        return Companion.isInCallUnsafe(telecomManager, cert);
    }

    @JvmStatic
    public static final Boolean isInManagedCall(TelecomManager telecomManager, Cert cert) {
        return Companion.isInManagedCall(telecomManager, cert);
    }

    @JvmStatic
    public static final boolean isInManagedCallUnsafe(TelecomManager telecomManager, Cert cert) {
        return Companion.isInManagedCallUnsafe(telecomManager, cert);
    }

    @JvmStatic
    public static final void showInCallScreen(TelecomManager telecomManager, boolean z, Cert cert) {
        Companion.showInCallScreen(telecomManager, z, cert);
    }

    @JvmStatic
    public static final void showInCallScreenUnsafe(TelecomManager telecomManager, boolean z, Cert cert) {
        Companion.showInCallScreenUnsafe(telecomManager, z, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final Boolean isInCall(TelecomManager telecomManager, Cert cert) {
            Boolean boolValueOf = Boolean.FALSE;
            try {
                boolValueOf = Boolean.valueOf(TelecomManagerEntry.Companion.isInCallUnsafe(telecomManager, cert));
                return boolValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelecomManagerEntry$Companion", "isInCall", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return boolValueOf;
            }
        }

        @JvmStatic
        public final boolean isInCallUnsafe(TelecomManager telecomManager, Cert cert) {
            return ((Boolean) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telecomManager_isInCall", 102028), new ALambdaS880S0100000_49(telecomManager, 93))).booleanValue();
        }

        @JvmStatic
        public final Boolean isInManagedCall(TelecomManager telecomManager, Cert cert) {
            Boolean boolValueOf = Boolean.FALSE;
            try {
                boolValueOf = Boolean.valueOf(TelecomManagerEntry.Companion.isInManagedCallUnsafe(telecomManager, cert));
                return boolValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelecomManagerEntry$Companion", "isInManagedCall", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return boolValueOf;
            }
        }

        @JvmStatic
        public final boolean isInManagedCallUnsafe(final TelecomManager telecomManager, Cert cert) {
            return ((Boolean) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telecomManager_isInManagedCall", 102029), new Function0<Boolean>() { // from class: com.bytedance.bpea.entry.api.device.info.TelecomManagerEntry$Companion$isInManagedCallUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Boolean invoke() {
                    return Boolean.valueOf(telecomManager.isInManagedCall());
                }
            })).booleanValue();
        }

        @JvmStatic
        public final String getLine1Number(TelecomManager telecomManager, PhoneAccountHandle phoneAccountHandle, Cert cert) {
            try {
                return TelecomManagerEntry.Companion.getLine1NumberUnsafe(telecomManager, phoneAccountHandle, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelecomManagerEntry$Companion", "getLine1Number", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final String getLine1NumberUnsafe(TelecomManager telecomManager, PhoneAccountHandle phoneAccountHandle, Cert cert) {
            return (String) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telecomManager_getLine1Number", 102012), new ALambdaS535S0200000_10(telecomManager, phoneAccountHandle, 3));
        }

        @JvmStatic
        public final void showInCallScreen(TelecomManager telecomManager, boolean z, Cert cert) {
            try {
                TelecomManagerEntry.Companion.showInCallScreenUnsafe(telecomManager, z, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.TelecomManagerEntry$Companion", "showInCallScreen", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        @JvmStatic
        public final void showInCallScreenUnsafe(TelecomManager telecomManager, boolean z, Cert cert) {
            BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_telecomManager_showInCallScreen", 102030), new ALambdaS159S0110000_49(telecomManager, z, 2));
        }
    }
}
