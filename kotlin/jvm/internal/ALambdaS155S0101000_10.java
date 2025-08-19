package kotlin.jvm.internal;

import android.content.pm.PackageManager;
import android.hardware.SensorManager;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.telephony.TelephonyManager;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import java.util.List;
import kotlin.jvm.functions.Function0;

/* loaded from: classes3.dex */
public class ALambdaS155S0101000_10 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public Object l0;

    public static SubscriptionInfo com_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$getActiveSubscriptionInfoForSimSlotIndexUnsafe$1_235002725_android_telephony_SubscriptionManager_getActiveSubscriptionInfoForSimSlotIndex$0(SubscriptionManager subscriptionManager, int i) {
        if (HeliosOptimize.shouldSkip(102007, subscriptionManager)) {
            return subscriptionManager.getActiveSubscriptionInfoForSimSlotIndex(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(102007, subscriptionManager, objArr)) {
            return subscriptionManager.getActiveSubscriptionInfoForSimSlotIndex(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Landroid/telephony/SubscriptionInfo;");
        extraInfo.setHashTokenValue(235002725);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102007, "android/telephony/SubscriptionManager", "getActiveSubscriptionInfoForSimSlotIndex", subscriptionManager, objArr, "android.telephony.SubscriptionInfo", extraInfo);
        return resultPreInvoke.isIntercept() ? (SubscriptionInfo) resultPreInvoke.getReturnValue() : subscriptionManager.getActiveSubscriptionInfoForSimSlotIndex(i);
    }

    public static SubscriptionInfo com_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$getActiveSubscriptionInfoUnsafe$1_186432883_android_telephony_SubscriptionManager_getActiveSubscriptionInfo$1(SubscriptionManager subscriptionManager, int i) {
        if (HeliosOptimize.shouldSkip(102046, subscriptionManager)) {
            return subscriptionManager.getActiveSubscriptionInfo(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(102046, subscriptionManager, objArr)) {
            return subscriptionManager.getActiveSubscriptionInfo(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Landroid/telephony/SubscriptionInfo;");
        extraInfo.setHashTokenValue(186432883);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102046, "android/telephony/SubscriptionManager", "getActiveSubscriptionInfo", subscriptionManager, objArr, "android.telephony.SubscriptionInfo", extraInfo);
        return resultPreInvoke.isIntercept() ? (SubscriptionInfo) resultPreInvoke.getReturnValue() : subscriptionManager.getActiveSubscriptionInfo(i);
    }

    public static String com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getDeviceIdUnsafe$2_1247522130_android_telephony_TelephonyManager_getDeviceId$2(TelephonyManager telephonyManager, int i) {
        if (HeliosOptimize.shouldSkip(101600, telephonyManager)) {
            return telephonyManager.getDeviceId(i);
        }
        Object[] objArr = {Integer.valueOf(i)};
        if (HeliosOptimize.shouldSkip(101600, telephonyManager, objArr)) {
            return telephonyManager.getDeviceId(i);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(I)Ljava/lang/String;");
        extraInfo.setHashTokenValue(1247522130);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(101600, "android/telephony/TelephonyManager", "getDeviceId", telephonyManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : telephonyManager.getDeviceId(i);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS155S0101000_10 aLambdaS155S0101000_10) {
        List listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getInstalledApplications = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getInstalledApplications((PackageManager) aLambdaS155S0101000_10.l0, aLambdaS155S0101000_10.i1);
        Intrinsics.checkExpressionValueIsNotNull(listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getInstalledApplications, "getInstalledApplications(flags)");
        return listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getInstalledApplications;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS155S0101000_10 aLambdaS155S0101000_10) {
        List listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getInstalledPackages = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getInstalledPackages((PackageManager) aLambdaS155S0101000_10.l0, aLambdaS155S0101000_10.i1);
        Intrinsics.checkExpressionValueIsNotNull(listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getInstalledPackages, "getInstalledPackages(flags)");
        return listCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getInstalledPackages;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS155S0101000_10 aLambdaS155S0101000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getDefaultSensor((SensorManager) aLambdaS155S0101000_10.l0, aLambdaS155S0101000_10.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS155S0101000_10 aLambdaS155S0101000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getSensorList((SensorManager) aLambdaS155S0101000_10.l0, aLambdaS155S0101000_10.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS155S0101000_10 aLambdaS155S0101000_10) {
        return com_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$getActiveSubscriptionInfoForSimSlotIndexUnsafe$1_235002725_android_telephony_SubscriptionManager_getActiveSubscriptionInfoForSimSlotIndex$0((SubscriptionManager) aLambdaS155S0101000_10.l0, aLambdaS155S0101000_10.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS155S0101000_10 aLambdaS155S0101000_10) {
        return com_bytedance_bpea_entry_api_device_info_SubscriptionManagerEntry$Companion$getActiveSubscriptionInfoUnsafe$1_186432883_android_telephony_SubscriptionManager_getActiveSubscriptionInfo$1((SubscriptionManager) aLambdaS155S0101000_10.l0, aLambdaS155S0101000_10.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS155S0101000_10 aLambdaS155S0101000_10) {
        return com_bytedance_bpea_entry_api_device_info_TelephonyManagerEntry$Companion$getDeviceIdUnsafe$2_1247522130_android_telephony_TelephonyManager_getDeviceId$2((TelephonyManager) aLambdaS155S0101000_10.l0, aLambdaS155S0101000_10.i1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS155S0101000_10 aLambdaS155S0101000_10) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getImei_com_ss_android_ugc_aweme_lancet_TeenPrivacyLancet_getImei((TelephonyManager) aLambdaS155S0101000_10.l0, aLambdaS155S0101000_10.i1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0101000_10(SubscriptionManager subscriptionManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = subscriptionManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0101000_10(PackageManager packageManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = packageManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0101000_10(TelephonyManager telephonyManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = telephonyManager;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS155S0101000_10(SensorManager sensorManager, int i, int i2) {
        super(0);
        this.$t = i2;
        this.l0 = sensorManager;
        this.i1 = i;
    }
}
