package com.ss.android.ugc.aweme.account.business.subaccount;

import X.AnonymousClass0180;
import X.C0VKH;
import X.C0XNL;
import X.C793460Uxh;
import X.C793650Uy0;
import X.C800460VLl;
import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class CreateSubAccountLogicHandler$initCreateBtnClickListener$1 implements View.OnClickListener {
    public final /* synthetic */ CreateSubAccountLogicHandler a;

    public CreateSubAccountLogicHandler$initCreateBtnClickListener$1(CreateSubAccountLogicHandler createSubAccountLogicHandler) {
        this.a = createSubAccountLogicHandler;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, CreateSubAccountLogicHandler$initCreateBtnClickListener$1.class.getName());
            LIZ(this, view);
        }
    }

    public static void LIZ(CreateSubAccountLogicHandler$initCreateBtnClickListener$1 createSubAccountLogicHandler$initCreateBtnClickListener$1, View view) throws JSONException {
        String simpleName;
        Integer num = createSubAccountLogicHandler$initCreateBtnClickListener$1.a.LIZLLL;
        if (num != null && num.intValue() == 0) {
            RelationService.INSTANCE.getAfterLoginRecommendUserDataManager().LIZIZ(0, 100);
            CreateSubAccountLogicHandler createSubAccountLogicHandler = createSubAccountLogicHandler$initCreateBtnClickListener$1.a;
            Activity activity = createSubAccountLogicHandler.LIZ;
            String str = createSubAccountLogicHandler.LIZIZ;
            if (str == null) {
                str = "";
            }
            LoginMethodName loginMethodName = LoginMethodName.CREATE_SUB_ACCOUNT;
            Bundle bundle = new Bundle();
            bundle.putString("force_use_login_method", loginMethodName.name());
            bundle.putBoolean("need_restart", true);
            bundle.putBoolean("is_switching_account", true);
            bundle.putString("multi_current_uid", C800460VLl.LIZLLL());
            AccountProxyService.showLogin(activity, str, "add_account_window", bundle);
            BottomSheetDialog bottomSheetDialog = createSubAccountLogicHandler$initCreateBtnClickListener$1.a.LJFF;
            if (bottomSheetDialog != null) {
                bottomSheetDialog.dismiss();
            }
            AccountLog.LIZJ("CreateSubAccountDialog", "show login activity");
            Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
            C793460Uxh.LIZ().LJFF.LIZ(createSubAccountLogicHandler$initCreateBtnClickListener$1.a.LIZIZ);
        } else if (num != null) {
            if (num.intValue() == 2001) {
                CreateSubAccountLogicHandler createSubAccountLogicHandler2 = createSubAccountLogicHandler$initCreateBtnClickListener$1.a;
                Activity activity2 = createSubAccountLogicHandler2.LIZ;
                String string = activity2.getString(R.string.__res_0x7f110dd2);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                createSubAccountLogicHandler2.LIZLLL(activity2, string, new ALambdaS850S0100000_19(createSubAccountLogicHandler$initCreateBtnClickListener$1.a, 335), R.string.__res_0x7f11b4b8, null);
            } else if (num.intValue() != 2108 && num.intValue() != 2105) {
                if (num.intValue() == 2112 && AnonymousClass0180.LIZ == 1) {
                    CreateSubAccountLogicHandler createSubAccountLogicHandler3 = createSubAccountLogicHandler$initCreateBtnClickListener$1.a;
                    Activity activity3 = createSubAccountLogicHandler3.LIZ;
                    String string2 = activity3.getString(R.string.__res_0x7f11087c);
                    Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                    createSubAccountLogicHandler3.LIZLLL(activity3, string2, new ALambdaS850S0100000_19(createSubAccountLogicHandler$initCreateBtnClickListener$1.a, 337), R.string.__res_0x7f110888, new ALambdaS850S0100000_19(createSubAccountLogicHandler$initCreateBtnClickListener$1.a, 338));
                    C793650Uy0 c793650Uy0 = new C793650Uy0();
                    c793650Uy0.LJFF("enter_from", createSubAccountLogicHandler$initCreateBtnClickListener$1.a.LIZIZ);
                    c793650Uy0.LJFF("params_for_special", "uc_login");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("add_account_block_window_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountLogicHandler", "com.ss.android.ugc.aweme.account.business.subaccount.CreateSubAccountLogicHandler$initCreateBtnClickListener$1", "com_ss_android_ugc_aweme_account_business_subaccount_CreateSubAccountLogicHandler$initCreateBtnClickListener$1__onClick$___twin___", "(Landroid/view/View;)V", "0");
                } else {
                    createSubAccountLogicHandler$initCreateBtnClickListener$1.a.LIZJ();
                }
            } else {
                CreateSubAccountLogicHandler createSubAccountLogicHandler4 = createSubAccountLogicHandler$initCreateBtnClickListener$1.a;
                Activity activity4 = createSubAccountLogicHandler4.LIZ;
                String string3 = activity4.getString(R.string.__res_0x7f110854);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                createSubAccountLogicHandler4.LIZLLL(activity4, string3, new ALambdaS850S0100000_19(createSubAccountLogicHandler$initCreateBtnClickListener$1.a, 336), R.string.__res_0x7f11b4b8, null);
            }
        } else {
            createSubAccountLogicHandler$initCreateBtnClickListener$1.a.LIZJ();
        }
        CreateSubAccountLogicHandler createSubAccountLogicHandler5 = createSubAccountLogicHandler$initCreateBtnClickListener$1.a;
        Integer num2 = createSubAccountLogicHandler5.LIZJ;
        if (num2 != null) {
            CreateSubAccountHelper createSubAccountHelper = CreateSubAccountHelper.LIZ;
            String str2 = createSubAccountLogicHandler5.LIZIZ;
            DialogType.Companion.getClass();
            DialogType dialogTypeLIZ = C0VKH.LIZ(num2);
            CreateSubAccountLogicHandler createSubAccountLogicHandler6 = createSubAccountLogicHandler$initCreateBtnClickListener$1.a;
            Integer num3 = createSubAccountLogicHandler6.LIZLLL;
            String str3 = createSubAccountLogicHandler6.LJ;
            createSubAccountHelper.getClass();
            CreateSubAccountHelper.LIZIZ(str2, dialogTypeLIZ, "create", num3, str3);
        } else {
            CreateSubAccountHelper createSubAccountHelper2 = CreateSubAccountHelper.LIZ;
            String str4 = createSubAccountLogicHandler5.LIZIZ;
            Integer num4 = createSubAccountLogicHandler5.LIZLLL;
            String str5 = createSubAccountLogicHandler5.LJ;
            createSubAccountHelper2.getClass();
            CreateSubAccountHelper.LIZJ(num4, str4, "create", str5);
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(createSubAccountLogicHandler$initCreateBtnClickListener$1.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.sub5.CreateSubAccountLogicHandler$initCreateBtnClickListener$1", "com_ss_android_ugc_aweme_account_business_subaccount_CreateSubAccountLogicHandler$initCreateBtnClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
