package com.ss.android.ugc.aweme.compliance.protection.teenmode.utils;

import X.C1314950kDK;
import X.C1315910kEs;
import X.C858660XfZ;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.compliance.api.config.TokenEnum;
import com.ss.android.ugc.aweme.compliance.common.ComplianceManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenMonitorManager;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.TeenageEERefactorExp;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.MinorSettingRespV2;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.api.TeenageModeApi;
import com.ss.android.ugc.aweme.compliance.protection.teenmode.ui.dialog.TeenDoubleBallLoadingDialog;
import com.ss.android.ugc.aweme.compliance.protection.timelock.ui.SetTimeLockActivity;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.ContentStruct;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.PopupWindowStruct;
import com.ss.android.ugc.aweme.compliance_protection_common_api.common.WindowVisualStyleType;
import io.reactivex.Observer;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenDialogController {
    public static final TeenDialogController LIZ = new TeenDialogController();
    public static PopupWindowStruct LIZIZ;
    public static Integer LIZJ;
    public static ContentStruct LIZLLL;
    public static List<ContentStruct> LJ;
    public static WindowVisualStyleType LJFF;
    public static String LJI;
    public static String LJII;
    public static String LJIIIIZZ;

    public static boolean LIZIZ() {
        boolean z;
        Lazy lazy = TeenageEERefactorExp.LIZ;
        boolean zBooleanValue = ((Boolean) TeenageEERefactorExp.LIZ(AFLambdaS326S0000000_28.get$arr$(219), AFLambdaS326S0000000_28.get$arr$(220))).booleanValue();
        ComplianceManager complianceManager = ComplianceManager.LIZ;
        if (ComplianceManager.LJIIZILJ() && ComplianceManager.LJIIIZ() && zBooleanValue) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("should jump to teen mode direct ");
        sb.append(z);
        ALog.i("TeenDialogController", StringBuilderCache.release(sb));
        return z;
    }

    static {
        Integer numValueOf;
        ContentStruct content;
        List<ContentStruct> contentList;
        WindowVisualStyleType style;
        String enterText;
        String exitText;
        PopupWindowStruct popupWindowStruct = LIZIZ;
        String uiid = null;
        if (popupWindowStruct != null) {
            numValueOf = Integer.valueOf(popupWindowStruct.getTarget());
        } else {
            numValueOf = null;
        }
        LIZJ = numValueOf;
        PopupWindowStruct popupWindowStruct2 = LIZIZ;
        if (popupWindowStruct2 != null) {
            popupWindowStruct2.getImageInfo();
        }
        PopupWindowStruct popupWindowStruct3 = LIZIZ;
        if (popupWindowStruct3 != null) {
            popupWindowStruct3.getWindowType();
        }
        PopupWindowStruct popupWindowStruct4 = LIZIZ;
        if (popupWindowStruct4 != null) {
            content = popupWindowStruct4.getContent();
        } else {
            content = null;
        }
        LIZLLL = content;
        PopupWindowStruct popupWindowStruct5 = LIZIZ;
        if (popupWindowStruct5 != null) {
            contentList = popupWindowStruct5.getContentList();
        } else {
            contentList = null;
        }
        LJ = contentList;
        PopupWindowStruct popupWindowStruct6 = LIZIZ;
        if (popupWindowStruct6 != null) {
            popupWindowStruct6.getTitleImageUrl();
        }
        PopupWindowStruct popupWindowStruct7 = LIZIZ;
        if (popupWindowStruct7 != null) {
            popupWindowStruct7.getContentPosition();
        }
        PopupWindowStruct popupWindowStruct8 = LIZIZ;
        if (popupWindowStruct8 != null) {
            style = popupWindowStruct8.getStyle();
        } else {
            style = null;
        }
        LJFF = style;
        PopupWindowStruct popupWindowStruct9 = LIZIZ;
        if (popupWindowStruct9 != null) {
            enterText = popupWindowStruct9.getEnterText();
        } else {
            enterText = null;
        }
        LJI = enterText;
        PopupWindowStruct popupWindowStruct10 = LIZIZ;
        if (popupWindowStruct10 != null) {
            exitText = popupWindowStruct10.getExitText();
        } else {
            exitText = null;
        }
        LJII = exitText;
        PopupWindowStruct popupWindowStruct11 = LIZIZ;
        if (popupWindowStruct11 != null) {
            popupWindowStruct11.getListColor();
        }
        PopupWindowStruct popupWindowStruct12 = LIZIZ;
        if (popupWindowStruct12 != null) {
            uiid = popupWindowStruct12.getUiid();
        }
        LJIIIIZZ = uiid;
        PopupWindowStruct popupWindowStruct13 = LIZIZ;
        if (popupWindowStruct13 != null) {
            popupWindowStruct13.getOptWindowConfigs();
        }
    }

    public static void LIZ(final Context context, String dialogType) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogType, "dialogType");
        C858660XfZ c858660XfZ = new C858660XfZ(TokenEnum.OPEN_TEENAGER_MODE_DIRECT_BY_TEEN_DIALOG);
        c858660XfZ.LIZ("dialog_type", dialogType);
        final C1315910kEs c1315910kEsLIZJ = c858660XfZ.LIZJ();
        ALog.i("TeenDialogController", "set teen mode status open");
        final TeenDoubleBallLoadingDialog teenDoubleBallLoadingDialog = new TeenDoubleBallLoadingDialog(context, R.style.__res_0x7f120b4a);
        TeenageModeApi.LIZ.getClass();
        C1314950kDK.LIZ().setTeenModeStatus(1, null, -1).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new Observer<MinorSettingRespV2>() { // from class: X.0kDT
            @Override // io.reactivex.Observer
            public final void onComplete() {
                teenDoubleBallLoadingDialog.dismiss();
            }

            @Override // io.reactivex.Observer
            public final void onSubscribe(Disposable d) {
                Intrinsics.checkNotNullParameter(d, "d");
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(teenDoubleBallLoadingDialog);
            }

            @Override // io.reactivex.Observer
            public final void onError(Throwable e) {
                String message;
                int errorCode;
                String errorMsg;
                Intrinsics.checkNotNullParameter(e, "e");
                teenDoubleBallLoadingDialog.dismiss();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set teen mode error ");
                sb.append(e.getMessage());
                ALog.i("TeenDialogController", StringBuilderCache.release(sb));
                if (e instanceof ApiServerException) {
                    ApiServerException apiServerException = (ApiServerException) e;
                    if (TextUtils.isEmpty(apiServerException.getErrorMsg())) {
                        errorMsg = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f11891f);
                    } else {
                        errorMsg = apiServerException.getErrorMsg();
                    }
                    errorCode = apiServerException.getErrorCode();
                    message = apiServerException.getErrorMsg();
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), errorMsg).show();
                } else {
                    message = e.getMessage();
                    DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), R.string.__res_0x7f11891f).show();
                    errorCode = -1;
                }
                boolean z = TeenMonitorManager.LIZ;
                TeenMonitorManager.LIZLLL(errorCode, 1, 2, message, "teen_dialog");
            }

            @Override // io.reactivex.Observer
            public final void onNext(MinorSettingRespV2 minorSettingRespV2) {
                MinorSettingRespV2 t2 = minorSettingRespV2;
                Intrinsics.checkNotNullParameter(t2, "t");
                teenDoubleBallLoadingDialog.dismiss();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("set teen mode status success ");
                sb.append(t2.LJJLIIIJLJLI());
                ALog.i("TeenDialogController", StringBuilderCache.release(sb));
                Integer numLJJLIIIJLJLI = t2.LJJLIIIJLJLI();
                if (numLJJLIIIJLJLI != null && numLJJLIIIJLJLI.intValue() == 0) {
                    C020P.LIZ("TeenDialogController handleJumpToTeenModeDirect");
                    Lazy lazy = TeenageEERefactorExp.LIZ;
                    TeenageEERefactorExp.LIZ(new ALambdaS553S0200000_28(context, c1315910kEsLIZJ, 31), new ALambdaS553S0200000_28(context, c1315910kEsLIZJ, 32));
                } else {
                    Context context2 = context;
                    Intent intent = new Intent(context2, (Class<?>) SetTimeLockActivity.class);
                    intent.putExtra("SetTimeLockActivityKeyType", 1);
                    intent.putExtra("SetTimeLockActivityKeyFromParent", false);
                    intent.putExtra("SetTimeLockActivityKeySetPasswordPage", true);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context2, intent);
                }
                boolean z = TeenMonitorManager.LIZ;
                TeenMonitorManager.LIZLLL(t2.status_code, 1, 2, t2.status_msg, "teen_dialog");
            }
        });
    }
}
