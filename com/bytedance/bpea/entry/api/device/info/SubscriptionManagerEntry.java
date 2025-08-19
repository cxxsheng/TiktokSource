package com.bytedance.bpea.entry.api.device.info;

import android.os.ParcelUuid;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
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
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS155S0101000_10;
import kotlin.jvm.internal.ALambdaS841S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class SubscriptionManagerEntry {
    public static final Companion Companion = new Companion();

    @JvmStatic
    public static final SubscriptionInfo getActiveSubscriptionInfo(SubscriptionManager subscriptionManager, int i, Cert cert) {
        return Companion.getActiveSubscriptionInfo(subscriptionManager, i, cert);
    }

    @JvmStatic
    public static final Integer getActiveSubscriptionInfoCount(SubscriptionManager subscriptionManager, Cert cert) {
        return Companion.getActiveSubscriptionInfoCount(subscriptionManager, cert);
    }

    @JvmStatic
    public static final int getActiveSubscriptionInfoCountUnsafe(SubscriptionManager subscriptionManager, Cert cert) {
        return Companion.getActiveSubscriptionInfoCountUnsafe(subscriptionManager, cert);
    }

    @JvmStatic
    public static final SubscriptionInfo getActiveSubscriptionInfoForSimSlotIndex(SubscriptionManager subscriptionManager, int i, Cert cert) {
        return Companion.getActiveSubscriptionInfoForSimSlotIndex(subscriptionManager, i, cert);
    }

    @JvmStatic
    public static final SubscriptionInfo getActiveSubscriptionInfoForSimSlotIndexUnsafe(SubscriptionManager subscriptionManager, int i, Cert cert) {
        return Companion.getActiveSubscriptionInfoForSimSlotIndexUnsafe(subscriptionManager, i, cert);
    }

    @JvmStatic
    public static final List<SubscriptionInfo> getActiveSubscriptionInfoList(SubscriptionManager subscriptionManager, Cert cert) {
        return Companion.getActiveSubscriptionInfoList(subscriptionManager, cert);
    }

    @JvmStatic
    public static final List<SubscriptionInfo> getActiveSubscriptionInfoListUnsafe(SubscriptionManager subscriptionManager, Cert cert) {
        return Companion.getActiveSubscriptionInfoListUnsafe(subscriptionManager, cert);
    }

    @JvmStatic
    public static final SubscriptionInfo getActiveSubscriptionInfoUnsafe(SubscriptionManager subscriptionManager, int i, Cert cert) {
        return Companion.getActiveSubscriptionInfoUnsafe(subscriptionManager, i, cert);
    }

    @JvmStatic
    public static final List<SubscriptionInfo> getOpportunisticSubscriptions(SubscriptionManager subscriptionManager, Cert cert) {
        return Companion.getOpportunisticSubscriptions(subscriptionManager, cert);
    }

    @JvmStatic
    public static final List<SubscriptionInfo> getOpportunisticSubscriptionsUnsafe(SubscriptionManager subscriptionManager, Cert cert) {
        return Companion.getOpportunisticSubscriptionsUnsafe(subscriptionManager, cert);
    }

    @JvmStatic
    public static final List<SubscriptionInfo> getSubscriptionsInGroup(SubscriptionManager subscriptionManager, ParcelUuid parcelUuid, Cert cert) {
        return Companion.getSubscriptionsInGroup(subscriptionManager, parcelUuid, cert);
    }

    @JvmStatic
    public static final List<SubscriptionInfo> getSubscriptionsInGroupUnsafe(SubscriptionManager subscriptionManager, ParcelUuid parcelUuid, Cert cert) {
        return Companion.getSubscriptionsInGroupUnsafe(subscriptionManager, parcelUuid, cert);
    }

    @JvmStatic
    public static final Boolean isActiveSubscriptionId(SubscriptionManager subscriptionManager, int i, Cert cert) {
        return Companion.isActiveSubscriptionId(subscriptionManager, i, cert);
    }

    @JvmStatic
    public static final boolean isActiveSubscriptionIdUnsafe(SubscriptionManager subscriptionManager, int i, Cert cert) {
        return Companion.isActiveSubscriptionIdUnsafe(subscriptionManager, i, cert);
    }

    public static final class Companion {
        @JvmStatic
        public final Integer getActiveSubscriptionInfoCount(SubscriptionManager subscriptionManager, Cert cert) {
            int iValueOf = 0;
            try {
                iValueOf = Integer.valueOf(SubscriptionManagerEntry.Companion.getActiveSubscriptionInfoCountUnsafe(subscriptionManager, cert));
                return iValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SubscriptionManagerEntry$Companion", "getActiveSubscriptionInfoCount", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return iValueOf;
            }
        }

        @JvmStatic
        public final int getActiveSubscriptionInfoCountUnsafe(SubscriptionManager subscriptionManager, Cert cert) {
            return ((Number) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_subscriptionManager_getActiveSubscriptionInfoCount", 102006), new ALambdaS841S0100000_10(subscriptionManager, 46))).intValue();
        }

        @JvmStatic
        public final List<SubscriptionInfo> getActiveSubscriptionInfoList(SubscriptionManager subscriptionManager, Cert cert) {
            try {
                return SubscriptionManagerEntry.Companion.getActiveSubscriptionInfoListUnsafe(subscriptionManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SubscriptionManagerEntry$Companion", "gact2sub4ili", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final List<SubscriptionInfo> getActiveSubscriptionInfoListUnsafe(SubscriptionManager subscriptionManager, Cert cert) {
            return (List) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_subscriptionManager_getActiveSubscriptionInfoList", 102008), new ALambdaS841S0100000_10(subscriptionManager, 47));
        }

        @JvmStatic
        public final List<SubscriptionInfo> getOpportunisticSubscriptions(SubscriptionManager subscriptionManager, Cert cert) {
            try {
                return SubscriptionManagerEntry.Companion.getOpportunisticSubscriptionsUnsafe(subscriptionManager, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SubscriptionManagerEntry$Companion", "getOpportunisticSubscriptions", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final List<SubscriptionInfo> getOpportunisticSubscriptionsUnsafe(final SubscriptionManager subscriptionManager, Cert cert) {
            Object objCheckAndCall = BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_subscriptionManager_getOpportunisticSubscriptions", 102009), new Function0<List<SubscriptionInfo>>() { // from class: com.bytedance.bpea.entry.api.device.info.SubscriptionManagerEntry$Companion$getOpportunisticSubscriptionsUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static List com_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$getOpportunisticSubscriptionsUnsafe$1_446312723_android_telephony_SubscriptionManager_getOpportunisticSubscriptions(SubscriptionManager subscriptionManager2) {
                    if (HeliosOptimize.shouldSkip(102009, subscriptionManager2)) {
                        return subscriptionManager2.getOpportunisticSubscriptions();
                    }
                    Object[] objArr = new Object[0];
                    if (HeliosOptimize.shouldSkip(102009, subscriptionManager2, objArr)) {
                        return subscriptionManager2.getOpportunisticSubscriptions();
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/util/List;");
                    extraInfo.setHashTokenValue(446312723);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(102009, "android/telephony/SubscriptionManager", "getOpportunisticSubscriptions", subscriptionManager2, objArr, "java.util.List", extraInfo);
                    return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : subscriptionManager2.getOpportunisticSubscriptions();
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ List<SubscriptionInfo> invoke() {
                    List<SubscriptionInfo> opportunisticSubscriptions = com_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$getOpportunisticSubscriptionsUnsafe$1_446312723_android_telephony_SubscriptionManager_getOpportunisticSubscriptions(subscriptionManager);
                    Intrinsics.checkExpressionValueIsNotNull(opportunisticSubscriptions, "opportunisticSubscriptions");
                    return opportunisticSubscriptions;
                }
            });
            Intrinsics.checkExpressionValueIsNotNull(objCheckAndCall, "BaseAuthEntry.checkAndCa…bscriptions\n            }");
            return (List) objCheckAndCall;
        }

        @JvmStatic
        public final SubscriptionInfo getActiveSubscriptionInfo(SubscriptionManager subscriptionManager, int i, Cert cert) {
            try {
                return SubscriptionManagerEntry.Companion.getActiveSubscriptionInfoUnsafe(subscriptionManager, i, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SubscriptionManagerEntry$Companion", "getActiveSubscriptionInfo", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final SubscriptionInfo getActiveSubscriptionInfoForSimSlotIndex(SubscriptionManager subscriptionManager, int i, Cert cert) {
            try {
                return SubscriptionManagerEntry.Companion.getActiveSubscriptionInfoForSimSlotIndexUnsafe(subscriptionManager, i, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SubscriptionManagerEntry$Companion", "getActiveSubscriptionInfoForSimSlotIndex", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final SubscriptionInfo getActiveSubscriptionInfoForSimSlotIndexUnsafe(SubscriptionManager subscriptionManager, int i, Cert cert) {
            return (SubscriptionInfo) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_subscriptionManager_getActiveSubscriptionInfoForSimSlotIndex", 102007), new ALambdaS155S0101000_10(subscriptionManager, i, 4));
        }

        @JvmStatic
        public final SubscriptionInfo getActiveSubscriptionInfoUnsafe(SubscriptionManager subscriptionManager, int i, Cert cert) {
            return (SubscriptionInfo) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_subscriptionManager_getActiveSubscriptionInfo", 102046), new ALambdaS155S0101000_10(subscriptionManager, i, 5));
        }

        @JvmStatic
        public final List<SubscriptionInfo> getSubscriptionsInGroup(SubscriptionManager subscriptionManager, ParcelUuid parcelUuid, Cert cert) {
            try {
                return SubscriptionManagerEntry.Companion.getSubscriptionsInGroupUnsafe(subscriptionManager, parcelUuid, cert);
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SubscriptionManagerEntry$Companion", "getSubscriptionsInGroup", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }

        @JvmStatic
        public final List<SubscriptionInfo> getSubscriptionsInGroupUnsafe(final SubscriptionManager subscriptionManager, final ParcelUuid parcelUuid, Cert cert) {
            Object objCheckAndCall = BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_subscriptionManager_getSubscriptionsInGroup", 102010), new Function0<List<SubscriptionInfo>>() { // from class: com.bytedance.bpea.entry.api.device.info.SubscriptionManagerEntry$Companion$getSubscriptionsInGroupUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static List com_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$getSubscriptionsInGroupUnsafe$1_2007827434_android_telephony_SubscriptionManager_getSubscriptionsInGroup(SubscriptionManager subscriptionManager2, ParcelUuid parcelUuid2) {
                    if (HeliosOptimize.shouldSkip(102010, subscriptionManager2)) {
                        return subscriptionManager2.getSubscriptionsInGroup(parcelUuid2);
                    }
                    Object[] objArr = {parcelUuid2};
                    if (HeliosOptimize.shouldSkip(102010, subscriptionManager2, objArr)) {
                        return subscriptionManager2.getSubscriptionsInGroup(parcelUuid2);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/os/ParcelUuid;)Ljava/util/List;");
                    extraInfo.setHashTokenValue(2007827434);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(102010, "android/telephony/SubscriptionManager", "getSubscriptionsInGroup", subscriptionManager2, objArr, "java.util.List", extraInfo);
                    return resultPreInvoke.isIntercept() ? (List) resultPreInvoke.getReturnValue() : subscriptionManager2.getSubscriptionsInGroup(parcelUuid2);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ List<SubscriptionInfo> invoke() {
                    List<SubscriptionInfo> listCom_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$getSubscriptionsInGroupUnsafe$1_2007827434_android_telephony_SubscriptionManager_getSubscriptionsInGroup = com_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$getSubscriptionsInGroupUnsafe$1_2007827434_android_telephony_SubscriptionManager_getSubscriptionsInGroup(subscriptionManager, parcelUuid);
                    Intrinsics.checkExpressionValueIsNotNull(listCom_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$getSubscriptionsInGroupUnsafe$1_2007827434_android_telephony_SubscriptionManager_getSubscriptionsInGroup, "getSubscriptionsInGroup(groupUuid)");
                    return listCom_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$getSubscriptionsInGroupUnsafe$1_2007827434_android_telephony_SubscriptionManager_getSubscriptionsInGroup;
                }
            });
            Intrinsics.checkExpressionValueIsNotNull(objCheckAndCall, "BaseAuthEntry.checkAndCa…(groupUuid)\n            }");
            return (List) objCheckAndCall;
        }

        @JvmStatic
        public final Boolean isActiveSubscriptionId(SubscriptionManager subscriptionManager, int i, Cert cert) {
            Boolean boolValueOf = Boolean.FALSE;
            try {
                boolValueOf = Boolean.valueOf(SubscriptionManagerEntry.Companion.isActiveSubscriptionIdUnsafe(subscriptionManager, i, cert));
                return boolValueOf;
            } catch (BPEAException e) {
                CatcherTrace.reportThrowable(e, "c.b.bp.ent53.api.dev.inf7.SubscriptionManagerEntry$Companion", "isActiveSubscriptionId", "com/bytedance/bpea/basics/BPEAException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return boolValueOf;
            }
        }

        @JvmStatic
        public final boolean isActiveSubscriptionIdUnsafe(final SubscriptionManager subscriptionManager, final int i, Cert cert) {
            return ((Boolean) BaseAuthEntry.Companion.checkAndCall(DeviceInfoEntry.Companion.buildDeviceInfoContext(cert, "deviceInfo_subscriptionManager_isActiveSubscriptionId", 102011), new Function0<Boolean>() { // from class: com.bytedance.bpea.entry.api.device.info.SubscriptionManagerEntry$Companion$isActiveSubscriptionIdUnsafe$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                public static boolean com_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$isActiveSubscriptionIdUnsafe$1_252417273_android_telephony_SubscriptionManager_isActiveSubscriptionId(SubscriptionManager subscriptionManager2, int i2) {
                    if (HeliosOptimize.shouldSkip(102011, subscriptionManager2)) {
                        return subscriptionManager2.isActiveSubscriptionId(i2);
                    }
                    Object[] objArr = {Integer.valueOf(i2)};
                    if (HeliosOptimize.shouldSkip(102011, subscriptionManager2, objArr)) {
                        return subscriptionManager2.isActiveSubscriptionId(i2);
                    }
                    HeliosApiHook heliosApiHook = new HeliosApiHook();
                    ExtraInfo extraInfo = new ExtraInfo(false, "(I)Z");
                    extraInfo.setHashTokenValue(252417273);
                    extraInfo.psm = 0;
                    Result resultPreInvoke = heliosApiHook.preInvoke(102011, "android/telephony/SubscriptionManager", "isActiveSubscriptionId", subscriptionManager2, objArr, "boolean", extraInfo);
                    return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : subscriptionManager2.isActiveSubscriptionId(i2);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Boolean invoke() {
                    return Boolean.valueOf(com_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$isActiveSubscriptionIdUnsafe$1_252417273_android_telephony_SubscriptionManager_isActiveSubscriptionId(subscriptionManager, i));
                }
            })).booleanValue();
        }
    }
}
