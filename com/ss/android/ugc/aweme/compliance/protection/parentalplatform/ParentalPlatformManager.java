package com.ss.android.ugc.aweme.compliance.protection.parentalplatform;

import X.C020P;
import X.C0MDP;
import X.C1315910kEs;
import X.C1IMO;
import X.C818910Vxe;
import X.C819790Vz4;
import X.C858660XfZ;
import X.C895903Vi;
import X.InterfaceC1315840kEl;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.app.SharePrefCacheItem;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.api.interfaces.ParentalPlatformInfoCallback;
import com.ss.android.ugc.aweme.compliance.api.model.NotifyParentMode;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformManager;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.api.ParentalPlatformApi;
import com.ss.android.ugc.aweme.compliance.protection.parentalplatform.entity.ChildDynamicPassword;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageModeManager;
import com.ss.android.ugc.aweme.compliance.protection.timelock.TimeLockRuler;
import com.ss.android.ugc.aweme.compliance_protection_business_api.teen_mode.service.TeenageModeSetting;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.MinorStatus;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public final class ParentalPlatformManager {
    public static final ParentalPlatformManager LIZ;

    static {
        ParentalPlatformManager parentalPlatformManager = new ParentalPlatformManager();
        LIZ = parentalPlatformManager;
        EventBusWrapper.register(parentalPlatformManager);
    }

    public static final void LIZLLL() {
        Looper looperMyLooper = Looper.myLooper();
        Intrinsics.checkNotNull(looperMyLooper);
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
        QmiHandler.setName2(transmitHandler, "ParentalPlatformManager_onSettingChanged$closeTeenMode");
        transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformManager$onSettingChanged$closeTeenMode$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy = TeenageEERefactorExp.LIZ;
                TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(159), AFLambdaS326S0000000_28.get$arr$(BalanceExecutionNormalLow.ID));
            }
        });
    }

    public static final void LJ(final ComplianceSetting complianceSetting) {
        Looper looperMyLooper = Looper.myLooper();
        Intrinsics.checkNotNull(looperMyLooper);
        TransmitHandler transmitHandler = new TransmitHandler(looperMyLooper);
        QmiHandler.setName2(transmitHandler, "ParentalPlatformManager_onSettingChanged$openTeenMode");
        transmitHandler.post(new Runnable() { // from class: com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformManager$onSettingChanged$openTeenMode$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Lazy lazy = TeenageEERefactorExp.LIZ;
                TeenageEERefactorExp.LIZ(new ALambdaS859S0100000_28(complianceSetting, 165), new ALambdaS859S0100000_28(complianceSetting, 166));
            }
        });
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onParentalModeChanged(C895903Vi event) {
        Intrinsics.checkNotNullParameter(event, "event");
        String string = JSONObjectProtectorUtils.getString(event.LIZIZ, "eventName");
        if (TextUtils.equals("guardian_platform_open", string) || TextUtils.equals("guardian_platform_close", string) || TextUtils.equals("guardian_platform_child_unlink", string)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ParentalPlatformManager onParentalModeChanged eventName=");
            sb.append(string);
            C020P.LIZ(StringBuilderCache.release(sb));
            C858660XfZ c858660XfZ = new C858660XfZ(TokenEnum.GUARDIAN_PLATFORM_JS_BROADCAST_EVENT);
            Intrinsics.checkNotNull(string);
            c858660XfZ.LIZ("event_name", string);
            LJFF(c858660XfZ.LIZJ(), null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d2 A[PHI: r0
      0x00d2: PHI (r0v13 java.lang.String) = 
      (r0v6 java.lang.String)
      (r0v12 java.lang.String)
      (r0v19 java.lang.String)
      (r0v25 java.lang.String)
      (r0v27 java.lang.String)
      (r0v29 java.lang.String)
     binds: [B:48:0x00cf, B:39:0x0094, B:32:0x0081, B:23:0x0046, B:16:0x0035, B:9:0x0022] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(java.lang.String r5) {
        /*
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "sidebar"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            r4 = 1
            java.lang.String r1 = ""
            if (r0 == 0) goto L84
            X.0Vz4 r0 = X.C819790Vz4.LIZ
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r2 = X.C819790Vz4.LIZIZ()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r0 = com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService.Role.PARENT
            if (r2 != r0) goto L25
            X.0b7K r0 = X.C965260b7J.LIZ
            if (r0 == 0) goto L24
            java.lang.String r0 = r0.LIZLLL()
            if (r0 != 0) goto Ld2
        L24:
            return r1
        L25:
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r2 = X.C819790Vz4.LIZIZ()
            com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService$Role r0 = com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService.Role.CHILD
            if (r2 != r0) goto L38
            X.0b7K r0 = X.C965260b7J.LIZ
            if (r0 == 0) goto L24
            java.lang.String r0 = r0.LIZ()
            if (r0 != 0) goto Ld2
            return r1
        L38:
            boolean r0 = com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformShareManager.LIZIZ()
            if (r0 == 0) goto L79
            X.0b7K r0 = X.C965260b7J.LIZ
            if (r0 == 0) goto L48
            java.lang.String r0 = r0.LIZJ()
            if (r0 != 0) goto Ld2
        L48:
            com.ss.aweme.paas.CallScope r3 = new com.ss.aweme.paas.CallScope
            r3.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            com.ss.aweme.paas.CallResult r2 = r3.getCallResult()
            java.lang.String r0 = "sslocal://microapp?app_id=ttcc3bba865303f6d901&bdp_log=%7B%22launch_from%22%3A%22solid_entrance%22%2C%22location%22%3A%22minor_parent_mp%22%7D&scene=021008&start_page=pages%2Fchild_main%2Findex&version=v2&version_type=current&bdpsum=ef9930b"
            r2.value = r0
            r3.setHasMatched(r4)
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r3.getHasMatched()
            if (r0 != 0) goto L70
            com.ss.aweme.paas.CallResult r0 = r3.getCallResult()
            r0.value = r1
        L70:
            com.ss.aweme.paas.CallResult r0 = r3.getCallResult()
            T r1 = r0.value
            java.lang.String r1 = (java.lang.String) r1
            return r1
        L79:
            X.0b7K r0 = X.C965260b7J.LIZ
            if (r0 == 0) goto L24
            java.lang.String r0 = r0.LIZLLL()
            if (r0 != 0) goto Ld2
            return r1
        L84:
            java.lang.String r0 = "apply_to_parent"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto Lc7
            X.0b7K r0 = X.C965260b7J.LIZ
            if (r0 == 0) goto L96
            java.lang.String r0 = r0.LIZIZ()
            if (r0 != 0) goto Ld2
        L96:
            com.ss.aweme.paas.CallScope r3 = new com.ss.aweme.paas.CallScope
            r3.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            com.ss.aweme.paas.CallResult r2 = r3.getCallResult()
            java.lang.String r0 = "sslocal://microapp?app_id=ttcc3bba865303f6d901&bdp_log=%7B%22launch_from%22%3A%22minor_parent_mp%22%2C%22location%22%3A%22apply_bind%22%7D&scene=026023&start_page=pages%2Fchild_main%2Findex&version=v2&version_type=current&bdpsum=36afb03"
            r2.value = r0
            r3.setHasMatched(r4)
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r3.getHasMatched()
            if (r0 != 0) goto Lbe
            com.ss.aweme.paas.CallResult r0 = r3.getCallResult()
            r0.value = r1
        Lbe:
            com.ss.aweme.paas.CallResult r0 = r3.getCallResult()
            T r1 = r0.value
            java.lang.String r1 = (java.lang.String) r1
            return r1
        Lc7:
            X.0b7K r0 = X.C965260b7J.LIZ
            if (r0 == 0) goto L24
            java.lang.String r0 = r0.LIZLLL()
            if (r0 != 0) goto Ld2
            return r1
        Ld2:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformManager.LIZIZ(java.lang.String):java.lang.String");
    }

    public static void LJFF(C1315910kEs token, final ParentalPlatformInfoCallback parentalPlatformInfoCallback) {
        Intrinsics.checkNotNullParameter(token, "token");
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        final ComplianceSetting complianceSettingLIZ = C819790Vz4.LIZ();
        C020P.LIZ("ParentalPlatformManager syncParentalData");
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        ComplianceManager.LIZIZ(token, new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.parentalplatform.ParentalPlatformManager$syncParentalData$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 1;
            }
        }, new InterfaceC1315840kEl() { // from class: X.0kER
            @Override // X.InterfaceC1315840kEl
            public final void onFailed() {
                ParentalPlatformInfoCallback parentalPlatformInfoCallback2 = parentalPlatformInfoCallback;
                if (parentalPlatformInfoCallback2 != null) {
                    parentalPlatformInfoCallback2.onFailed(new Exception());
                }
            }

            @Override // X.InterfaceC1315840kEl
            public final void LIZ(ComplianceSetting complianceSetting) {
                if (complianceSetting != null) {
                    ParentalPlatformManager parentalPlatformManager = ParentalPlatformManager.LIZ;
                    ComplianceSetting complianceSetting2 = complianceSettingLIZ;
                    parentalPlatformManager.getClass();
                    boolean zLIZJ = ParentalPlatformManager.LIZJ(complianceSetting2, complianceSetting);
                    ParentalPlatformInfoCallback parentalPlatformInfoCallback2 = parentalPlatformInfoCallback;
                    if (parentalPlatformInfoCallback2 != null) {
                        parentalPlatformInfoCallback2.onSuccess(complianceSetting, zLIZJ);
                    }
                    NotifyParentMode notifyParentMode = new NotifyParentMode();
                    notifyParentMode.setNotifyParentModeOnly(true);
                    EventBusWrapper.post(notifyParentMode);
                }
            }
        });
    }

    public static boolean LIZJ(ComplianceSetting complianceSetting, ComplianceSetting newSetting) {
        String json;
        Boolean boolValueOf;
        Boolean boolValueOf2;
        Boolean boolValueOf3;
        MinorStatus minorStatus;
        Boolean boolValueOf4;
        MinorStatus minorStatus2;
        MinorStatus minorStatus3;
        int screenTime;
        Intrinsics.checkNotNullParameter(newSetting, "newSetting");
        CrashlyticsWrapper.log("ParentalPlatformManager", "on setting changed ");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("old setting ");
        if (complianceSetting == null) {
            json = "null";
        } else {
            json = GsonProtectorUtils.toJson(new Gson(), complianceSetting);
        }
        sb.append(json);
        CrashlyticsWrapper.log("ParentalPlatformManager", StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("new setting ");
        sb2.append(GsonProtectorUtils.toJson(new Gson(), newSetting));
        CrashlyticsWrapper.log("ParentalPlatformManager", StringBuilderCache.release(sb2));
        C819790Vz4 c819790Vz4 = C819790Vz4.LIZ;
        C819790Vz4.LIZLLL(newSetting);
        if (!TeenageEERefactorExp.LIZIZ()) {
            TeenageModeManager.LIZ.getClass();
            TeenageModeSetting teenageModeSetting = TeenageModeManager.LIZJ;
            if (teenageModeSetting != null) {
                MinorStatus minorStatus4 = newSetting.getMinorStatus();
                if (minorStatus4 != null) {
                    screenTime = minorStatus4.getScreenTime();
                } else {
                    screenTime = 0;
                }
                teenageModeSetting.setScreenTime(screenTime);
            }
            TeenageModeManager.LIZ(TeenageModeManager.LIZJ);
        }
        IParentalPlatformService.Role roleLIZJ = C819790Vz4.LIZJ(newSetting);
        IParentalPlatformService.Role role = IParentalPlatformService.Role.CHILD;
        if (roleLIZJ == role || C819790Vz4.LIZJ(newSetting) == IParentalPlatformService.Role.PARENT) {
            C1IMO c1imo = C818910Vxe.LIZ;
            if (c1imo.LJJII == null) {
                c1imo.LJJII = new SharePrefCacheItem<>("had_open_parent_care", Boolean.FALSE);
            }
            c1imo.LJJII.LIZLLL(Boolean.TRUE, false);
        }
        boolean lastContentFilterState = TimeLockRuler.getLastContentFilterState();
        if (C819790Vz4.LIZJ(complianceSetting) == role && C819790Vz4.LIZJ(newSetting) != role) {
            if (C819790Vz4.LIZJ(newSetting) == IParentalPlatformService.Role.UNLINK_LOCKED) {
                return true;
            }
            if (complianceSetting != null && (minorStatus2 = complianceSetting.getMinorStatus()) != null && minorStatus2.getMinorMode() && (minorStatus3 = complianceSetting.getMinorStatus()) != null && minorStatus3.getMinorModeType() == 1) {
                LIZLLL();
                return true;
            }
        } else {
            Boolean boolValueOf5 = null;
            if (C819790Vz4.LIZJ(complianceSetting) != role && C819790Vz4.LIZJ(newSetting) == role) {
                MinorStatus minorStatus5 = newSetting.getMinorStatus();
                if (minorStatus5 != null) {
                    boolValueOf4 = Boolean.valueOf(minorStatus5.getMinorMode());
                } else {
                    boolValueOf4 = null;
                }
                Intrinsics.checkNotNull(boolValueOf4);
                if (boolValueOf4.booleanValue() && !lastContentFilterState) {
                    LJ(newSetting);
                    return true;
                }
                MinorStatus minorStatus6 = newSetting.getMinorStatus();
                if (minorStatus6 != null) {
                    boolValueOf5 = Boolean.valueOf(minorStatus6.getMinorMode());
                }
                Intrinsics.checkNotNull(boolValueOf5);
                if (!boolValueOf5.booleanValue() && lastContentFilterState) {
                    LIZLLL();
                }
            } else if (C819790Vz4.LIZJ(complianceSetting) == role && C819790Vz4.LIZJ(newSetting) == role) {
                if (complianceSetting != null && (minorStatus = complianceSetting.getMinorStatus()) != null) {
                    boolValueOf = Boolean.valueOf(minorStatus.getMinorMode());
                } else {
                    boolValueOf = null;
                }
                Intrinsics.checkNotNull(boolValueOf);
                if (boolValueOf.booleanValue()) {
                    MinorStatus minorStatus7 = newSetting.getMinorStatus();
                    if (minorStatus7 != null) {
                        boolValueOf3 = Boolean.valueOf(minorStatus7.getMinorMode());
                    } else {
                        boolValueOf3 = null;
                    }
                    Intrinsics.checkNotNull(boolValueOf3);
                    if (!boolValueOf3.booleanValue()) {
                        LIZLLL();
                        return true;
                    }
                }
                MinorStatus minorStatus8 = complianceSetting.getMinorStatus();
                if (minorStatus8 != null) {
                    boolValueOf2 = Boolean.valueOf(minorStatus8.getMinorMode());
                } else {
                    boolValueOf2 = null;
                }
                Intrinsics.checkNotNull(boolValueOf2);
                if (!boolValueOf2.booleanValue()) {
                    MinorStatus minorStatus9 = newSetting.getMinorStatus();
                    if (minorStatus9 != null) {
                        boolValueOf5 = Boolean.valueOf(minorStatus9.getMinorMode());
                    }
                    Intrinsics.checkNotNull(boolValueOf5);
                    if (boolValueOf5.booleanValue()) {
                        LJ(newSetting);
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static void LIZ(Context context, String uid, String secUid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(context, "context");
        ListenableFuture<ChildDynamicPassword> listenableFutureLIZIZ = ParentalPlatformApi.LIZIZ(uid, secUid);
        if (listenableFutureLIZIZ == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, C0MDP.LIZ, null, new ParentalPlatformManager$getDynamicPassword$1(listenableFutureLIZIZ, context, null), 2, null);
    }
}
