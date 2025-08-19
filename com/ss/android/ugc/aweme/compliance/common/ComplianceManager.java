package com.ss.android.ugc.aweme.compliance.common;

import X.C020P;
import X.C0IVA;
import X.C1245740iPh;
import X.C1315790kEg;
import X.C1315910kEs;
import X.C819790Vz4;
import X.InterfaceC1315830kEk;
import X.InterfaceC1315840kEl;
import X.InterfaceC1315890kEq;
import android.net.Uri;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timonbase.scene.ScenesDetector;
import com.bytedance.timonbase.scene.SensesUpdateBroadcastReceiver;
import com.bytedance.timonkit.Timon;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.compliance.common.presenter.CompliancePresenter;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ImageInfoStruct;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.MinorStatus;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.PopupWindowStruct;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.TeenABTestParams;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.TeenRecommend;
import com.ss.android.ugc.aweme.teen.api.quality.TeenQualityServiceProxy;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes22.dex */
public final class ComplianceManager {
    public static final ComplianceManager LIZ = new ComplianceManager();
    public static final CompliancePresenter LIZIZ = new CompliancePresenter();
    public static final C819790Vz4 LIZJ = C819790Vz4.LIZ;
    public static final C1315790kEg LIZLLL = new C1315790kEg();

    public static String LJ() {
        String cache = SharePrefCache.inst().getGuardianParentScheme().getCache();
        if (cache != null && (!TextUtils.isEmpty(cache))) {
            return cache;
        }
        return "aweme://webview/?url=https%3A%2F%2Faweme.snssdk.com%2Ffalcon%2Frn%2Fguardian_parent_d%2F%3Fhide_nav_bar%3D1&hide_nav_bar=1&rn_schema=aweme%3A%2F%2Freactnative%2F%3Fchannel_name%3Dfe_app_rn_patch%26bundle_name%3Dfe_app_rn%26module_name%3Dpage_guardian_parent_d%26bg_theme%3D%2523161823%26loading_bgcolor%3D%2523161823%26hide_nav_bar%3D1";
    }

    public static boolean LJFF() {
        TeenABTestParams teenABTestParams;
        LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null && (teenABTestParams = complianceSettingLIZ.getTeenABTestParams()) != null) {
            return teenABTestParams.getEnableNewDesc();
        }
        return false;
    }

    public static TeenRecommend LJI() {
        LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null) {
            return complianceSettingLIZ.getTeenRecommend();
        }
        return null;
    }

    public static PopupWindowStruct LJII() {
        MinorStatus minorStatus;
        LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null && (minorStatus = complianceSettingLIZ.getMinorStatus()) != null) {
            return minorStatus.getWindowConfig();
        }
        return null;
    }

    public static boolean LJIIIIZZ() {
        MinorStatus minorStatus;
        LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null && (minorStatus = complianceSettingLIZ.getMinorStatus()) != null) {
            return minorStatus.getHasAge();
        }
        return false;
    }

    public static boolean LJIIIZ() {
        MinorStatus minorStatus;
        Boolean hasPassword;
        LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null && (minorStatus = complianceSettingLIZ.getMinorStatus()) != null && (hasPassword = minorStatus.getHasPassword()) != null) {
            return hasPassword.booleanValue();
        }
        return false;
    }

    public static boolean LJIIJ() {
        MinorStatus minorStatus;
        LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null && (minorStatus = complianceSettingLIZ.getMinorStatus()) != null) {
            return minorStatus.getHasPhoneNumber();
        }
        return false;
    }

    public static boolean LJIIL() {
        MinorStatus minorStatus;
        LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null && (minorStatus = complianceSettingLIZ.getMinorStatus()) != null && minorStatus.isOversea()) {
            return true;
        }
        return false;
    }

    public static boolean LJIILIIL() {
        MinorStatus minorStatus;
        LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null && (minorStatus = complianceSettingLIZ.getMinorStatus()) != null && minorStatus.getMinorModeType() == 4) {
            return true;
        }
        return false;
    }

    public static boolean LJIIZILJ() {
        TeenABTestParams teenABTestParams;
        LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null && (teenABTestParams = complianceSettingLIZ.getTeenABTestParams()) != null) {
            return teenABTestParams.getSkipIntro();
        }
        return false;
    }

    public static boolean LJIIJJI() {
        Boolean bool;
        LIZJ.getClass();
        if (C819790Vz4.LJFF == null) {
            C819790Vz4.LJFF = Boolean.valueOf(C819790Vz4.LIZLLL.getBoolean("is_guest_mode", false));
            bool = C819790Vz4.LJFF;
        } else {
            bool = C819790Vz4.LJFF;
        }
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static void LJIJ() {
        AFLambdaS326S0000000_28 aFLambdaS326S0000000_28 = AFLambdaS326S0000000_28.get$arr$(118);
        if (!TeenModeServiceProxy.INSTANCE.isTeenModeON() || !TeenQualityServiceProxy.INSTANCE.LIZJ("ComplianceManager_tryMobComplianceSetting")) {
            aFLambdaS326S0000000_28.invoke();
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new ComplianceManager$tryMobComplianceSetting$1(aFLambdaS326S0000000_28, null), 3, null);
        }
    }

    public static PopupWindowStruct LIZLLL() {
        PopupWindowStruct popupWindowStruct;
        PopupWindowStruct popupWindowStructLJII = LJII();
        if (popupWindowStructLJII == null) {
            C1315790kEg c1315790kEg = LIZLLL;
            if (c1315790kEg.LIZIZ == null) {
                String string = c1315790kEg.LIZ.getString("last_cache", "");
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (!TextUtils.isEmpty(string)) {
                    try {
                        popupWindowStruct = (PopupWindowStruct) new Gson().fromJson(string, PopupWindowStruct.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.com.kev.pop26", "loca", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                    c1315790kEg.LIZIZ = popupWindowStruct;
                } else {
                    popupWindowStruct = null;
                    c1315790kEg.LIZIZ = popupWindowStruct;
                }
            }
            return c1315790kEg.LIZIZ;
        }
        return popupWindowStructLJII;
    }

    public static void LJIILLIIL(String str) {
        boolean z;
        LIZJ.getClass();
        C819790Vz4.LJI = str;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C819790Vz4.LIZLLL.erase("guest_mode_enter_from");
        } else {
            C819790Vz4.LIZLLL.storeString("guest_mode_enter_from", str);
        }
    }

    public static void LJIILJJIL(ComplianceSetting setting) {
        int iIntValue;
        PopupWindowStruct windowConfig;
        ImageInfoStruct imageInfo;
        String imageUrl;
        Integer teensModeAlertCount;
        PopupWindowStruct windowConfig2;
        Integer teensModeAlertCount2;
        Intrinsics.checkNotNullParameter(setting, "setting");
        LIZJ.getClass();
        ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        if (complianceSettingLIZ != null && (teensModeAlertCount2 = complianceSettingLIZ.getTeensModeAlertCount()) != null) {
            iIntValue = teensModeAlertCount2.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue == 0 && (teensModeAlertCount = setting.getTeensModeAlertCount()) != null && teensModeAlertCount.intValue() > 0) {
            MinorStatus minorStatus = setting.getMinorStatus();
            if (minorStatus != null) {
                windowConfig2 = minorStatus.getWindowConfig();
            } else {
                windowConfig2 = null;
            }
            LIZLLL.LIZ(windowConfig2);
        }
        MinorStatus minorStatus2 = setting.getMinorStatus();
        if (minorStatus2 != null && (windowConfig = minorStatus2.getWindowConfig()) != null && (imageInfo = windowConfig.getImageInfo()) != null && (imageUrl = imageInfo.getImageUrl()) != null && imageUrl.length() > 0) {
            Fresco.getImagePipeline().prefetchToBitmapCache(ImageRequestBuilder.newBuilderWithSource(Uri.parse(imageUrl)).build(), null);
        }
    }

    public static void LJIILL(boolean z) {
        boolean zBooleanValue;
        if (LJIIJJI() != z) {
            C1245740iPh.LIZ().LJIIJJI("guest_mode_scene", z);
            boolean z2 = Timon.LIZ;
            ScenesDetector.LJIILIIL(ScenesDetector.LIZIZ(ScenesDetector.LJIILJJIL, false, z, false, false, false, 59));
            if (ScenesDetector.LJIIIZ()) {
                C0IVA c0iva = SensesUpdateBroadcastReceiver.LIZJ;
                Boolean boolValueOf = Boolean.valueOf(z);
                c0iva.getClass();
                C0IVA.LIZ(2, boolValueOf);
            }
        }
        C819790Vz4 c819790Vz4 = LIZJ;
        Boolean boolValueOf2 = Boolean.valueOf(z);
        c819790Vz4.getClass();
        C819790Vz4.LJFF = boolValueOf2;
        Keva keva = C819790Vz4.LIZLLL;
        if (boolValueOf2 != null) {
            zBooleanValue = boolValueOf2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        keva.storeBoolean("is_guest_mode", zBooleanValue);
    }

    public static void LIZ(C1315910kEs token, BDNetworkTagContextProviderAdapter provider) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(provider, "provider");
        C020P.LIZ("ComplianceManager getComplianceSetting");
        LIZJ(token, provider, null);
    }

    public static void LIZIZ(C1315910kEs token, BDNetworkTagContextProviderAdapter provider, final InterfaceC1315840kEl callback) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C020P.LIZ("ComplianceManager getComplianceSettingCallback");
        LIZIZ.LIZIZ(token, provider, new InterfaceC1315830kEk() { // from class: X.0kEi
            @Override // X.InterfaceC1315830kEk
            public final void onError() {
                callback.onFailed();
            }

            @Override // X.InterfaceC1315830kEk
            public final void LIZ(ComplianceSetting setting) {
                Intrinsics.checkNotNullParameter(setting, "setting");
                callback.LIZ(setting);
            }
        }, false, false);
    }

    public static void LIZJ(final C1315910kEs token, BDNetworkTagContextProviderAdapter provider, final InterfaceC1315890kEq interfaceC1315890kEq) {
        boolean z;
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(provider, "provider");
        C020P.LIZ("ComplianceManager getComplianceSettingWithCallback.");
        CompliancePresenter compliancePresenter = LIZIZ;
        InterfaceC1315830kEk interfaceC1315830kEk = new InterfaceC1315830kEk() { // from class: com.ss.android.ugc.aweme.compliance.common.ComplianceManager$getComplianceSettingWithCallback$1
            @Override // X.InterfaceC1315830kEk
            public final void onError() {
                InterfaceC1315890kEq interfaceC1315890kEq2 = interfaceC1315890kEq;
                if (interfaceC1315890kEq2 != null) {
                    interfaceC1315890kEq2.onFinished();
                }
            }

            @Override // X.InterfaceC1315830kEk
            public final void LIZ(ComplianceSetting setting) {
                Intrinsics.checkNotNullParameter(setting, "setting");
                final ALambdaS553S0200000_28 aLambdaS553S0200000_28 = new ALambdaS553S0200000_28(setting, token, 23);
                if (TeenQualityServiceProxy.INSTANCE.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(Task.call(new Callable() { // from class: X.01n0
                        @Override // java.util.concurrent.Callable
                        public final Unit call() {
                            aLambdaS553S0200000_28.invoke();
                            return Unit.INSTANCE;
                        }
                    }, ThreadPoolHelper.getIOExecutor()), "call(...)");
                } else {
                    aLambdaS553S0200000_28.invoke();
                }
                InterfaceC1315890kEq interfaceC1315890kEq2 = interfaceC1315890kEq;
                if (interfaceC1315890kEq2 != null) {
                    interfaceC1315890kEq2.onFinished();
                }
                ComplianceManager complianceManager = ComplianceManager.LIZ;
                ComplianceManager.LJIJ();
            }
        };
        if (interfaceC1315890kEq == null) {
            z = true;
        } else {
            z = false;
        }
        compliancePresenter.LIZIZ(token, provider, interfaceC1315830kEk, z, false);
    }
}
