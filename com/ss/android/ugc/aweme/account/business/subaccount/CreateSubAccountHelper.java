package com.ss.android.ugc.aweme.account.business.subaccount;

import X.C012F;
import X.C012G;
import X.C0VEN;
import X.C0VKA;
import X.C0VKB;
import X.C0VKG;
import X.C0X1W;
import X.C793460Uxh;
import X.C793650Uy0;
import X.C795760V3j;
import android.app.Activity;
import androidx.core.app.ComponentActivity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.scene.Scene;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.business.experiment.RestRelatedRequestUseSaaSOpt;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.model.SubAccountCallbackType;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes13.dex */
public final class CreateSubAccountHelper {
    public static final CreateSubAccountHelper LIZ = new CreateSubAccountHelper();

    public static String LIZ(DialogType dialogType) {
        if (dialogType == null) {
            return "";
        }
        int i = C0VKG.LIZ[dialogType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "v2_triple_button";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "v2_double_button";
            }
            return "v1_single_button";
        }
        return "v1_double_button";
    }

    public static void LIZLLL(Activity activity, C0VKB config) {
        ComponentActivity componentActivity;
        LifecycleCoroutineScope lifecycleScope;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        if (!C0VEN.LIZIZ.LJIIJJI()) {
            AccountLog.LIZJ("CreateSubAccountHelper", "switch disabled.");
            Function2<SubAccountCallbackType, Map<String, ? extends Object>, Unit> function2 = config.LJFF;
            if (function2 != null) {
                function2.invoke(SubAccountCallbackType.DIALOG_DISABLE, null);
                return;
            }
            return;
        }
        if ((C012G.LIZ || C012F.LIZ > 0) && ComplianceServiceProvider.parentalService().getRole() != IParentalPlatformService.Role.CHILD && ComplianceServiceProvider.parentalService().getRole() != IParentalPlatformService.Role.UNLINK_LOCKED) {
            DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(activity);
            dmtLoadingDialog.setCanceledOnTouchOutside(false);
            C0X1W.LIZJ(dmtLoadingDialog);
            Map<String, String> mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to(Scene.SCENE_SERVICE, ProfileManager.VERSION));
            Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
            C795760V3j c795760V3j = C793460Uxh.LIZ().LJFF;
            C0VKA c0vka = new C0VKA(dmtLoadingDialog, c795760V3j, config, activity);
            if (c795760V3j.LIZLLL) {
                c795760V3j.LIZIZ = System.currentTimeMillis();
            }
            if (RestRelatedRequestUseSaaSOpt.LIZIZ()) {
                if (!(activity instanceof FragmentActivity) || (componentActivity = (ComponentActivity) activity) == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(componentActivity)) == null) {
                    return;
                }
                BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, new CreateSubAccountHelper$tryShowDialog$1(c0vka, null), 3, null);
                return;
            }
            BDAccountDelegate.getCommonRequestProxy().LIZIZ("/passport/account/before_register/check/", mapMapOf, c0vka);
            return;
        }
        Function2<SubAccountCallbackType, Map<String, ? extends Object>, Unit> function22 = config.LJFF;
        if (function22 != null) {
            function22.invoke(SubAccountCallbackType.DIALOG_DISABLE, null);
        }
    }

    public static void LIZJ(Integer num, String str, String str2, String str3) {
        String str4;
        int iIntValue;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        if (str == null) {
            str = "";
        }
        c793650Uy0.LJFF("enter_from", str);
        c793650Uy0.LJFF("click_type", str2);
        if (num != null && num.intValue() == 0) {
            str4 = "success";
        } else {
            str4 = "fail";
        }
        c793650Uy0.LJFF("status", str4);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        if (num == null) {
            iIntValue = -1;
        } else {
            if (num.intValue() != 0) {
                iIntValue = num.intValue();
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("create_account_page_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountHelper", "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountHelper", "mobSecondCreatePageClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
        }
        c793650Uy0.LIZ(iIntValue, "error_code");
        if (str3 == null) {
            str3 = "";
        }
        c793650Uy0.LIZLLL("fail_info", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("create_account_page_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountHelper", "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountHelper", "mobSecondCreatePageClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }

    public static void LIZIZ(String str, DialogType dialogType, String str2, Integer num, String str3) {
        String str4;
        int iIntValue;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        if (str == null) {
            str = "";
        }
        c793650Uy0.LJFF("enter_from", str);
        c793650Uy0.LJFF("click_type", str2);
        if (num != null && num.intValue() == 0) {
            str4 = "success";
        } else {
            str4 = "fail";
        }
        c793650Uy0.LJFF("status", str4);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("panel_type", LIZ(dialogType));
        if (num == null) {
            iIntValue = -1;
        } else {
            if (num.intValue() != 0) {
                iIntValue = num.intValue();
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("add_account_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountHelper", "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountHelper", "mobAddAccountClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/account/business/subaccount/DialogType;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
        }
        c793650Uy0.LIZ(iIntValue, "error_code");
        if (str3 == null) {
            str3 = "";
        }
        c793650Uy0.LIZLLL("fail_info", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("add_account_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountHelper", "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountHelper", "mobAddAccountClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/account/business/subaccount/DialogType;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }
}
