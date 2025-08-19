package com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog;

import X.C020P;
import X.C1254790ieI;
import X.C1314950kDK;
import X.C1315190kDi;
import X.C1315250kDo;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C446140HUr;
import X.C819790Vz4;
import X.InterpolatorC699100RNp;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.AnimationSet;
import android.view.animation.TranslateAnimation;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.keva.Keva;
import com.bytedance.lighten.core.ISmartImageView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.common.widget.RadiusLayout;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.MinorSettingRespV2;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.TeenageModeApi;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.utils.TeenDialogController;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.Certification;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ComplianceSetting;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.MinorStatus;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes22.dex */
public final class U14TeenDialog extends BottomSheetDialog {
    public final ComplianceSetting setting;
    public final int type;

    public final ComplianceSetting getSetting() {
        return this.setting;
    }

    public final int getType() {
        return this.type;
    }

    private final void closeForOver14UnbindParentPlatform() {
        dismiss();
        gotoContinueUserTeenMode();
    }

    public final void gotoAppeal() {
        C1315250kDo.LJIIJ(getContext());
    }

    private final void closeForTypeOver14BindParentPlatform() {
        C020P.LIZ("U14TeenDialog closeForTypeOver14BindParentPlatform");
        cleanU14TeenStatus();
        dismiss();
    }

    public final void gotoGuardianRealNameAuthentication() {
        SmartRouter.buildRoute(getContext(), "sslocal://webcast_webview?type=fullscreen&hide_nav_bar=1&hide_status_bar=0&url=https%3A%2F%2Fwebcast.amemv.com%2Ffalcon%2Fwebcast_douyin%2Fpage%2Fcertification%2Findex.html%3Fenter_from%3Dverify_guardian%26hide_nav_bar%3D1%26hide_status_bar%3D0").open();
    }

    private final void gotoContinueUserTeenMode() {
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(getContext(), "//settimelock");
        smartRouteBuildRoute.withParam("from_u14_exit_for_grow", true);
        smartRouteBuildRoute.open();
    }

    private final void adjustDialogWindow() {
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.z8h).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int iDip2Px = (int) UIUtils.dip2Px(getContext(), 12.0f);
        marginLayoutParams.setMargins(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.z8h), marginLayoutParams);
        RadiusLayout radiusLayout = (RadiusLayout) findViewById(R.id.z8h);
        radiusLayout.a = iDip2Px;
        radiusLayout.b = iDip2Px;
        radiusLayout.c = iDip2Px;
        radiusLayout.d = iDip2Px;
    }

    private final void cleanU14TeenStatus() {
        TeenageModeApi.LIZ.getClass();
        C1314950kDK.LIZ().setTeenModeStatus(0, null, -1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<MinorSettingRespV2>() { // from class: X.0kDU
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                String strValueOf;
                int errorCode;
                Intrinsics.checkNotNullParameter(e, "e");
                if (e instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) e;
                    strValueOf = apiServerException.getErrorMsg();
                    Intrinsics.checkNotNullExpressionValue(strValueOf, "getErrorMsg(...)");
                    errorCode = apiServerException.getErrorCode();
                } else {
                    strValueOf = String.valueOf(e.getMessage());
                    errorCode = -1;
                }
                boolean z = TeenMonitorManager.LIZ;
                TeenMonitorManager.LIZLLL(errorCode, 0, 2, strValueOf, TokenEnum.CLEAN_U14_TEENAGER_STATUS.getValue());
            }

            @Override // io.reactivex.Observer
            public final void onNext(MinorSettingRespV2 minorSettingRespV2) {
                MinorSettingRespV2 t2 = minorSettingRespV2;
                Intrinsics.checkNotNullParameter(t2, "t");
                C020P.LIZ("U14TeenDialog cleanU14TeenStatus");
                ComplianceManager complianceManager = ComplianceManager.LIZ;
                TokenEnum tokenEnum = TokenEnum.CLEAN_U14_TEENAGER_STATUS;
                ComplianceManager.LIZ(new C858660XfZ(tokenEnum).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.U14TeenDialog$cleanU14TeenStatus$1$onNext$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                });
                boolean z = TeenMonitorManager.LIZ;
                TeenMonitorManager.LIZLLL(t2.status_code, 0, 2, t2.status_msg, tokenEnum.getValue());
            }
        });
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        TranslateAnimation translateAnimation = new TranslateAnimation(400.0f, 0.0f, 400.0f, 0.0f);
        translateAnimation.setDuration(160L);
        translateAnimation.setInterpolator(new InterpolatorC699100RNp(0.4d, 0.0d, 0.9d, 0.6d));
        translateAnimation.start();
        super.dismiss();
    }

    public final void exitTeenModeAfterOver14() {
        TeenageModeApi.LIZ.getClass();
        C1314950kDK.LIZ().setTeenModeStatus(0, null, -1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<MinorSettingRespV2>() { // from class: X.0kDV
            @Override // io.reactivex.Observer
            public final void onComplete() {
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                String strValueOf;
                int errorCode;
                Intrinsics.checkNotNullParameter(e, "e");
                if (e instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) e;
                    strValueOf = apiServerException.getErrorMsg();
                    Intrinsics.checkNotNullExpressionValue(strValueOf, "getErrorMsg(...)");
                    errorCode = apiServerException.getErrorCode();
                } else {
                    strValueOf = String.valueOf(e.getMessage());
                    errorCode = -1;
                }
                boolean z = TeenMonitorManager.LIZ;
                TeenMonitorManager.LIZLLL(errorCode, 0, 2, strValueOf, TokenEnum.EXIT_TEENAGER_MODE_AFTER_OVER14.getValue());
            }

            @Override // io.reactivex.Observer
            public final void onNext(MinorSettingRespV2 minorSettingRespV2) {
                MinorSettingRespV2 t2 = minorSettingRespV2;
                Intrinsics.checkNotNullParameter(t2, "t");
                C020P.LIZ("U14TeenDialog exitTeenModeAfterOver14");
                ComplianceManager complianceManager = ComplianceManager.LIZ;
                TokenEnum tokenEnum = TokenEnum.EXIT_TEENAGER_MODE_AFTER_OVER14;
                ComplianceManager.LIZ(new C858660XfZ(tokenEnum).LIZJ(), new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.U14TeenDialog$exitTeenModeAfterOver14$1$onNext$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return 0;
                    }
                });
                boolean z = TeenMonitorManager.LIZ;
                TeenMonitorManager.LIZLLL(t2.status_code, 0, 2, t2.status_msg, tokenEnum.getValue());
            }
        });
    }

    public final void onClose() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("U14TeenDialog onClose type=");
        sb.append(this.type);
        C020P.LIZ(StringBuilderCache.release(sb));
        int i = this.type;
        if (i != 1) {
            if (i != 4) {
                if (i != 5 && i != 6) {
                    dismiss();
                    return;
                } else {
                    closeForTypeOver14BindParentPlatform();
                    return;
                }
            }
            closeForOver14UnbindParentPlatform();
            return;
        }
        closeForTypeNotifyEnterTeenMode();
    }

    private final void closeForTypeNotifyEnterTeenMode() {
        dismiss();
        Lazy lazy = TeenageEERefactorExp.LIZ;
        int iIntValue = ((Number) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(213), AFLambdaS326S0000000_28.get$arr$(214))).intValue();
        if (iIntValue != -1) {
            TeenDialogController teenDialogController = TeenDialogController.LIZ;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            ComplianceSetting complianceSettingLIZ = this.setting;
            teenDialogController.getClass();
            if (complianceSettingLIZ == null) {
                ComplianceManager.LIZJ.getClass();
                complianceSettingLIZ = C819790Vz4.LIZ();
                if (complianceSettingLIZ == null) {
                    return;
                }
            }
            U14TeenDialog u14TeenDialog = new U14TeenDialog(context, iIntValue, complianceSettingLIZ);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(u14TeenDialog, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(u14TeenDialog);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        TranslateAnimation translateAnimation = new TranslateAnimation(0.0f, 400.0f, 0.0f, 400.0f);
        translateAnimation.setDuration(300L);
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.addAnimation(translateAnimation);
        animationSet.setInterpolator(new InterpolatorC699100RNp(0.0d, 0.4d, 0.2d, 1.0d));
        animationSet.start();
        int i = this.type;
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    Keva keva = C1315190kDi.LIZ;
                    C1315190kDi.LIZ.storeLong("ask_guardian_for_auth_dialog_pop_time", C1315250kDo.LIZIZ());
                }
            } else {
                Keva keva2 = C1315190kDi.LIZ;
                C1315190kDi.LIZ.storeLong("enter_teen_mode_in_future_dialog_pop_up_time", C1315250kDo.LIZIZ());
            }
        } else {
            Keva keva3 = C1315190kDi.LIZ;
            C1315190kDi.LIZ.storeBoolean("has_pop_up_first_enter_teen_mode_dialog", true);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_U14TeenDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void initForOver14BindParentPlatform() throws Throwable {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f081690);
        lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.z8w));
        lightenImageRequestBuilderLoad.display();
        ((TextView) findViewById(R.id.z8v)).setText(getContext().getString(R.string.__res_0x7f118a5e));
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        if (ComplianceManager.LJFF()) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strLIZ = C446140HUr.LIZ(context);
            String stringAppName = AppContextManager.INSTANCE.getStringAppName();
            String string = getContext().getString(R.string.__res_0x7f118a5c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(string, "%1$s", strLIZ, false, 4, (Object) null), "%2$s", stringAppName, false, 4, (Object) null);
            SpannableString spannableString = new SpannableString(strReplace$default);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 11, StringsKt__StringsKt.indexOf$default((CharSequence) strReplace$default, stringAppName, 0, false, 6, (Object) null) + stringAppName.length() + 1, 33);
            ((TextView) findViewById(R.id.z8e)).setText(spannableString);
        } else {
            ((TextView) findViewById(R.id.z8e)).setText(getContext().getString(R.string.__res_0x7f118a57));
        }
        findViewById(R.id.oiy).setVisibility(8);
        ((TextView) findViewById(R.id.ccn)).setText(getContext().getString(R.string.__res_0x7f118a56));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ccn), new ACListenerS40S0100000_2(this, 1775));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cch), new ACListenerS40S0100000_2(this, 1776));
    }

    private final void initForOver14BindParentPlatformAndOpenTeenMode() {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f081690);
        lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.z8w));
        lightenImageRequestBuilderLoad.display();
        ((TextView) findViewById(R.id.z8v)).setText(getContext().getString(R.string.__res_0x7f118a5e));
        ((TextView) findViewById(R.id.z8e)).setText(getContext().getString(R.string.__res_0x7f118a59));
        findViewById(R.id.oiy).setVisibility(8);
        ((TextView) findViewById(R.id.ccn)).setText(getContext().getString(R.string.__res_0x7f118a58));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ccn), new ACListenerS40S0100000_2(this, 1777));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cch), new ACListenerS40S0100000_2(this, 1778));
    }

    private final void initForTypeAskGuardianAuth() {
        Long lValueOf;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f081625);
        lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.z8w));
        lightenImageRequestBuilderLoad.display();
        ((TextView) findViewById(R.id.z8v)).setText(getContext().getString(R.string.__res_0x7f118a55));
        Certification certification = this.setting.getCertification();
        if (certification != null) {
            lValueOf = Long.valueOf(certification.getSelfVerifyTimestamp());
        } else {
            lValueOf = null;
        }
        Intrinsics.checkNotNull(lValueOf);
        ((TextView) findViewById(R.id.z8e)).setText(getContext().getString(R.string.__res_0x7f118a53, Integer.valueOf(((int) (Math.abs(((lValueOf.longValue() * 1000) + 604800000) - C1315250kDo.LIZIZ()) / 86400000)) + 1)));
        findViewById(R.id.z8x).setVisibility(0);
        ((TextView) findViewById(R.id.z8x)).setText(getContext().getString(R.string.__res_0x7f118a54));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.z8x), new ACListenerS40S0100000_2(this, 1782));
        ((TextView) findViewById(R.id.ccn)).setText(getContext().getString(R.string.__res_0x7f118a52));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ccn), new ACListenerS40S0100000_2(this, 1783));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cch), new ACListenerS40S0100000_2(this, 1784));
    }

    private final void initForTypeNotifyEnterTeenMode() {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f081625);
        lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.z8w));
        lightenImageRequestBuilderLoad.display();
        ((TextView) findViewById(R.id.z8v)).setText(getContext().getString(R.string.__res_0x7f118a61));
        ((TextView) findViewById(R.id.z8e)).setText(getContext().getString(R.string.__res_0x7f118a5f));
        findViewById(R.id.z8x).setVisibility(0);
        ((TextView) findViewById(R.id.z8x)).setText(getContext().getString(R.string.__res_0x7f118a60));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.z8x), new ACListenerS40S0100000_2(this, 1785));
        ((TextView) findViewById(R.id.ccn)).setText(getContext().getString(R.string.__res_0x7f113a6b));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ccn), new ACListenerS40S0100000_2(this, 1786));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cch), new ACListenerS40S0100000_2(this, 1787));
    }

    private final void initForTypeNotifyEnterTeenModeInFuture() {
        Long lValueOf;
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f081625);
        lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.z8w));
        lightenImageRequestBuilderLoad.display();
        ((TextView) findViewById(R.id.z8v)).setText(getContext().getString(R.string.__res_0x7f118a64));
        MinorStatus minorStatus = this.setting.getMinorStatus();
        if (minorStatus != null) {
            lValueOf = Long.valueOf(minorStatus.getEnterU14ModeTimestamp());
        } else {
            lValueOf = null;
        }
        Intrinsics.checkNotNull(lValueOf);
        long jLongValue = lValueOf.longValue() * 1000;
        TextView textView = (TextView) findViewById(R.id.z8e);
        Context context = getContext();
        Date date = new Date(jLongValue);
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        calendar.setTime(date);
        Date date2 = new Date(jLongValue);
        Calendar calendar2 = Calendar.getInstance(TimeZone.getTimeZone("GMT+8"));
        calendar2.setTime(date2);
        textView.setText(context.getString(R.string.__res_0x7f118a62, Integer.valueOf(calendar.get(2) + 1), Integer.valueOf(calendar2.get(5))));
        findViewById(R.id.z8x).setVisibility(0);
        ((TextView) findViewById(R.id.z8x)).setText(getContext().getString(R.string.__res_0x7f118a63));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.z8x), new ACListenerS40S0100000_2(this, 1788));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ccn), new ACListenerS40S0100000_2(this, 1789));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cch), new ACListenerS40S0100000_2(this, 1790));
    }

    private final void initForOver14UnbindParentPlatform() throws Throwable {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(R.drawable.__res_0x7f081690);
        lightenImageRequestBuilderLoad.into((ISmartImageView) findViewById(R.id.z8w));
        lightenImageRequestBuilderLoad.display();
        ((TextView) findViewById(R.id.z8v)).setText(getContext().getString(R.string.__res_0x7f118a5e));
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        if (ComplianceManager.LJFF()) {
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String strLIZ = C446140HUr.LIZ(context);
            String stringAppName = AppContextManager.INSTANCE.getStringAppName();
            String string = getContext().getString(R.string.__res_0x7f118a5c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String strReplace$default = StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(string, "%1$s", strLIZ, false, 4, (Object) null), "%2$s", stringAppName, false, 4, (Object) null);
            SpannableString spannableString = new SpannableString(strReplace$default);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 11, StringsKt__StringsKt.indexOf$default((CharSequence) strReplace$default, stringAppName, 0, false, 6, (Object) null) + stringAppName.length() + 1, 33);
            ((TextView) findViewById(R.id.z8e)).setText(spannableString);
        } else {
            ((TextView) findViewById(R.id.z8e)).setText(getContext().getString(R.string.__res_0x7f118a5b));
        }
        findViewById(R.id.z8x).setVisibility(0);
        ((TextView) findViewById(R.id.z8x)).setText(getContext().getString(R.string.__res_0x7f118a5d));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.z8x), new ACListenerS40S0100000_2(this, 1779));
        ((TextView) findViewById(R.id.ccn)).setText(getContext().getString(R.string.__res_0x7f118a5a));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.ccn), new ACListenerS40S0100000_2(this, 1780));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cch), new ACListenerS40S0100000_2(this, 1781));
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_U14TeenDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_U14TeenDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_U14TeenDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_U14TeenDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_U14TeenDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_U14TeenDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_U14TeenDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_U14TeenDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_U14TeenDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_U14TeenDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d0a76);
        fix(this);
        adjustDialogWindow();
        switch (this.type) {
            case 1:
                initForTypeNotifyEnterTeenMode();
                break;
            case 2:
                initForTypeNotifyEnterTeenModeInFuture();
                break;
            case 3:
                initForTypeAskGuardianAuth();
                break;
            case 4:
                initForOver14UnbindParentPlatform();
                break;
            case 5:
                initForOver14BindParentPlatform();
                break;
            case 6:
                initForOver14BindParentPlatformAndOpenTeenMode();
                break;
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_U14TeenDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_compliance_protection_teenmode_ui_dialog_U14TeenDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    public final void fix(BottomSheetDialog dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Context context = dialog.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Window window = dialog.getWindow();
        int screenHeight = UIUtils.getScreenHeight(context) - UIUtils.getStatusBarHeight(context);
        if (window != null) {
            if (screenHeight == 0) {
                screenHeight = -1;
            }
            setLayout(window, -1, screenHeight);
            window.setGravity(80);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.gravity = 80;
            window.setAttributes(attributes);
            View viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById(window, R.id.ehu);
            viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById.setBackground(new ColorDrawable(0));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), R.id.v9__res_0x7f0a9185);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1774));
            }
            BottomSheetBehavior.from(viewCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_findViewById).setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.04ot
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View p0, int i) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    if (i == 5) {
                        this.LIZ.onClose();
                    }
                }
            });
            dialog.setCanceledOnTouchOutside(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(window, ViewCompat.MEASURED_STATE_MASK);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public U14TeenDialog(Context context, int i, ComplianceSetting setting) {
        super(context, R.style.__res_0x7f120b48);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(setting, "setting");
        this.type = i;
        this.setting = setting;
    }

    private final void setLayout(Window window, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(Build.MANUFACTURER);
        sb.append('-');
        sb.append(Build.MODEL);
        String strRelease = StringBuilderCache.release(sb);
        if (!TextUtils.equals("vivo-V1821A", strRelease) && !TextUtils.equals("vivo-V1821T", strRelease)) {
            window.setLayout(i, i2);
        } else {
            window.setLayout(i, -2);
        }
    }
}
