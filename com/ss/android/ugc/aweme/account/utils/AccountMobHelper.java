package com.ss.android.ugc.aweme.account.utils;

import X.C0V5I;
import X.C0V5V;
import X.C0VB8;
import X.C0VCL;
import X.C793650Uy0;
import X.C795670V3a;
import X.C798140VCn;
import X.C800110VKc;
import X.C810020VjJ;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment;
import com.ss.android.ugc.aweme.account.business.common.BaseAccountLoginFragment;
import com.ss.android.ugc.aweme.account.business.common.Step;
import com.ss.android.ugc.aweme.account.business.lark.EnterpriseUserKeva;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AccountMobHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZLLL() {
        String strLIZIZ = EnterpriseUserKeva.LIZIZ();
        if (strLIZIZ.length() == 0) {
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        return strLIZIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZIZ(int i) {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        String str = "normal_one_click";
        callScope.getCallResult().value = "normal_one_click";
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            T t2 = str;
            if (i == 2329) {
                t2 = "lite_normal_one_click";
            }
            callResult.value = t2;
        }
        return (String) callScope.getCallResult().value;
    }

    public static void LJIIJJI(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("guide_type", type);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_mobile_bind_guide_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobGuideDialogShow", "(Ljava/lang/String;)V", "0");
    }

    public static void LJIILIIL(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual("login_submit", "login_submit")) {
            C810020VjJ.LJIILJJIL(TTAccountInit.getConfig().getApplicationContext()).LJJII("login");
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_submit", (Map<String, String>) params, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobLoginEvent", "(Ljava/lang/String;Ljava/util/Map;)V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.HashMap LIZJ(com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment r7) {
        /*
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r1 = r7.getSuggestMethod()
            java.lang.String r0 = "trustdevice_one_click"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L17
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            return r0
        L17:
            android.os.Bundle r1 = r7.getArguments()
            r5 = 0
            if (r1 == 0) goto L7b
            java.lang.String r0 = "trusted_env_page_configs_available_count"
            int r6 = r1.getInt(r0, r5)
        L24:
            android.os.Bundle r0 = r7.getArguments()
            java.lang.String r1 = "trusted_env_page_configs"
            r4 = 1
            if (r0 == 0) goto L69
            boolean r0 = r0.containsKey(r1)
            if (r0 != r4) goto L69
            android.os.Bundle r0 = r7.getArguments()
            if (r0 == 0) goto L79
            java.util.ArrayList r0 = r0.getParcelableArrayList(r1)
            if (r0 == 0) goto L79
            java.util.List r0 = kotlin.collections.CollectionsKt.toList(r0)
            if (r0 == 0) goto L79
            int r3 = r0.size()
        L49:
            r0 = 2
            kotlin.Pair[] r2 = new kotlin.Pair[r0]
            java.lang.String r1 = "uid_show_cnt"
            java.lang.String r0 = java.lang.String.valueOf(r3)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r5] = r0
            java.lang.String r1 = "uid_available_cnt"
            java.lang.String r0 = java.lang.String.valueOf(r6)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r1, r0)
            r2[r4] = r0
            java.util.HashMap r0 = kotlin.collections.MapsKt.hashMapOf(r2)
            return r0
        L69:
            android.os.Bundle r1 = r7.getArguments()
            if (r1 == 0) goto L79
            java.lang.String r0 = "trusted_env_page_config"
            boolean r0 = r1.containsKey(r0)
            if (r0 != r4) goto L79
            r3 = 1
            goto L49
        L79:
            r3 = 0
            goto L49
        L7b:
            r6 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.utils.AccountMobHelper.LIZJ(com.ss.android.ugc.aweme.account.business.common.BaseAccountFlowFragment):java.util.HashMap");
    }

    public static void LJIIZILJ(C0VCL param) {
        Intrinsics.checkNotNullParameter(param, "param");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", param.LIZ);
        c793650Uy0.LJFF("enter_method", param.LIZIZ);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("trace_id", param.LIZJ);
        String str = param.LIZLLL;
        if (str != null) {
            c793650Uy0.LIZLLL("get_carrier_sdk_phone_info_result", str);
        }
        String str2 = param.LJ;
        if (str2 != null) {
            c793650Uy0.LIZLLL("get_carrier_sdk_phone_info_error_code", str2);
        }
        String str3 = param.LJFF;
        if (str3 != null) {
            c793650Uy0.LIZLLL("get_carrier_sdk_phone_info_fail_info", str3);
        }
        Integer num = param.LJI;
        if (num != null) {
            c793650Uy0.LIZ(num.intValue(), "is_phone_number_consistent");
        }
        String str4 = param.LJII;
        if (str4 != null) {
            c793650Uy0.LIZLLL("get_carrier_sdk_token_result", str4);
        }
        String str5 = param.LJIIIIZZ;
        if (str5 != null) {
            c793650Uy0.LIZLLL("get_carrier_sdk_token_error_code", str5);
        }
        String str6 = param.LJIIIZ;
        if (str6 != null) {
            c793650Uy0.LIZLLL("get_carrier_sdk_token_fail_info", str6);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("phone_sms_local_mobile_verify_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobSMSLocalMobileVerifyResult", "(Lcom/ss/android/ugc/aweme/account/mobparam/PhoneSMSVerifyResultMobParam;)V", "0");
    }

    public static void LJIIIZ(String str, String str2) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", str);
        c793650Uy0.LJFF("click_type", str2);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_mobile_usable_check_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobCreateSubAccountUseableDialogClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIJ(String type, String clickType) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("guide_type", type);
        c793650Uy0.LJFF("click_type", clickType);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_mobile_bind_guide_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobGuideDialogClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIIL(String str, String str2) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF(MiPushCommandMessage.KEY_REASON, str2);
        c793650Uy0.LJFF("key", str);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_login_loss_popup_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobKickLogoutDialogClick", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LIZ(BaseAccountFlowFragment fragment, C793650Uy0 builder) {
        String string;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Bundle arguments = fragment.getArguments();
        if (arguments != null) {
            string = arguments.getString("switch_from_method", "");
        } else {
            string = null;
        }
        C795670V3a c795670V3a = Step.Companion;
        Bundle arguments2 = fragment.getArguments();
        int i = -1;
        if (arguments2 != null) {
            i = arguments2.getInt("switch_from_method_next_step", -1);
        }
        c795670V3a.getClass();
        if (C795670V3a.LIZ(i) == fragment.EV()) {
            C0V5V.LIZ(string, new ALambdaS903S0100000_19(builder, 400));
        }
    }

    public static void LJIIIIZZ(BaseAccountLoginFragment fragment, String clickType) {
        C0VB8 c0vb8CV;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        C0VB8 c0vb8CV2 = fragment.CV();
        if (c0vb8CV2 != null && c0vb8CV2.d && (c0vb8CV = fragment.CV()) != null && !c0vb8CV.e) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("enter_from", fragment.getEnterFrom());
            c793650Uy0.LJFF("enter_method", fragment.getEnterMethod());
            c793650Uy0.LJFF("login_suggest_method", fragment.getSuggestMethod());
            String str = ProfileManager.VERSION;
            c793650Uy0.LJFF("is_fill_phone_number", ProfileManager.VERSION);
            C0VB8 c0vb8CV3 = fragment.CV();
            if (c0vb8CV3 == null || !c0vb8CV3.b) {
                str = "0";
            }
            c793650Uy0.LJFF("is_mask_phone_number", str);
            c793650Uy0.LJFF("click_type", clickType);
            c793650Uy0.LJFF("params_for_special", "uc_login");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("clear_phone_number", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobClearClick", "(Lcom/ss/android/ugc/aweme/account/business/common/BaseAccountFlowFragment;Ljava/lang/String;)V", "0");
        }
    }

    public static void LJIILJJIL(BaseAccountFlowFragment fragment, String event) {
        String str;
        String string;
        HashMap map = new HashMap();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(event, "event");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", fragment.getEnterFrom());
        c793650Uy0.LJFF("enter_method", fragment.getEnterMethod());
        c793650Uy0.LJFF("login_panel_type", fragment.getPanelType());
        c793650Uy0.LJFF("login_method", fragment.getSuggestMethod());
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("sub_channel", AppContextManager.INSTANCE.getSubChannel());
        c793650Uy0.LJ(map);
        Bundle arguments = fragment.getArguments();
        boolean z = true;
        if (arguments != null && arguments.getBoolean("is_login_guide")) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        c793650Uy0.LIZLLL("is_login_guide", str);
        Bundle arguments2 = fragment.getArguments();
        if (arguments2 == null || !arguments2.containsKey("login_guide_scene")) {
            z = false;
        }
        if (z) {
            Bundle arguments3 = fragment.getArguments();
            if (arguments3 != null) {
                string = arguments3.getString("login_guide_scene", "");
            } else {
                string = null;
            }
            c793650Uy0.LIZLLL("login_guide_scene", string);
        }
        Intrinsics.checkNotNull(c793650Uy0);
        fragment.appendCommonParams(c793650Uy0, null);
        c793650Uy0.LJ(LIZJ(fragment));
        fragment.vV(c793650Uy0);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(event, c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobLoginExitOrReturn", "(Lcom/ss/android/ugc/aweme/account/business/common/BaseAccountFlowFragment;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LJIILLIIL(BaseAccountFlowFragment baseAccountFlowFragment, C798140VCn tipsParams, boolean z, String str) {
        String enterFrom;
        String enterMethod;
        Intrinsics.checkNotNullParameter(tipsParams, "tipsParams");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        if (baseAccountFlowFragment != null) {
            enterFrom = baseAccountFlowFragment.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c793650Uy0.LJFF("enter_from", enterFrom);
        if (baseAccountFlowFragment != null) {
            enterMethod = baseAccountFlowFragment.getEnterMethod();
        } else {
            enterMethod = null;
        }
        c793650Uy0.LJFF("enter_method", enterMethod);
        if (str == null) {
            if (baseAccountFlowFragment != null) {
                str = baseAccountFlowFragment.getSuggestMethod();
            } else {
                str = null;
            }
        }
        c793650Uy0.LJFF("login_method", str);
        c793650Uy0.LJFF("is_auto_send_sms", C800110VKc.LIZIZ(z));
        c793650Uy0.LJFF("tips_type", tipsParams.LIZ);
        c793650Uy0.LJFF("tips_stage", tipsParams.LIZIZ);
        c793650Uy0.LJFF("tips_title", tipsParams.LIZJ);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_panel_tips_show", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobLoginPanelTipsShow", "(Lcom/ss/android/ugc/aweme/account/business/common/BaseAccountFlowFragment;Lcom/ss/android/ugc/aweme/account/utils/TipsMobParam;ZLjava/lang/String;)V", "0");
    }

    public static void LJIILL(BaseAccountFlowFragment baseAccountFlowFragment, C798140VCn tipsParams, boolean z, String button, String str) {
        String enterFrom;
        String enterMethod;
        Intrinsics.checkNotNullParameter(tipsParams, "tipsParams");
        Intrinsics.checkNotNullParameter(button, "button");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        if (baseAccountFlowFragment != null) {
            enterFrom = baseAccountFlowFragment.getEnterFrom();
        } else {
            enterFrom = null;
        }
        c793650Uy0.LJFF("enter_from", enterFrom);
        if (baseAccountFlowFragment != null) {
            enterMethod = baseAccountFlowFragment.getEnterMethod();
        } else {
            enterMethod = null;
        }
        c793650Uy0.LJFF("enter_method", enterMethod);
        if (str == null) {
            if (baseAccountFlowFragment != null) {
                str = baseAccountFlowFragment.getSuggestMethod();
            } else {
                str = null;
            }
        }
        c793650Uy0.LJFF("login_method", str);
        c793650Uy0.LJFF("is_auto_send_sms", C800110VKc.LIZIZ(z));
        c793650Uy0.LJFF("tips_type", tipsParams.LIZ);
        c793650Uy0.LJFF("tips_stage", tipsParams.LIZIZ);
        c793650Uy0.LJFF("tips_title", tipsParams.LIZJ);
        c793650Uy0.LJFF("click_button", button);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_panel_tips_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobLoginPanelTipsClick", "(Lcom/ss/android/ugc/aweme/account/business/common/BaseAccountFlowFragment;Lcom/ss/android/ugc/aweme/account/utils/TipsMobParam;ZLjava/lang/String;Ljava/lang/String;)V", "0");
    }

    public static void LJIJ(BaseAccountFlowFragment fragment, String sendReason, String sendMethod, String sendType, HashMap map) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(sendReason, "sendReason");
        Intrinsics.checkNotNullParameter(sendMethod, "sendMethod");
        Intrinsics.checkNotNullParameter(sendType, "sendType");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        fragment.appendCommonParams(c793650Uy0, null);
        c793650Uy0.LIZLLL("send_method", sendMethod);
        c793650Uy0.LIZLLL("send_reason", sendReason);
        c793650Uy0.LIZLLL("send_type", sendType);
        int i = 1;
        if (fragment.getPanelType().length() > 0) {
            c793650Uy0.LIZLLL("sms_panel_type", fragment.getPanelType());
        }
        c793650Uy0.LIZ(BaseAccountFlowFragment.wV() ? 1 : 0, "is_get_phone_number");
        if (fragment.xV()) {
            C0VB8 c0vb8CV = fragment.CV();
            if (c0vb8CV == null || !c0vb8CV.d) {
                i = 0;
            }
            c793650Uy0.LIZ(i, "is_fill_phone_number");
        }
        C0V5I.LIZIZ(fragment, c793650Uy0);
        c793650Uy0.LIZLLL("params_for_special", "uc_login");
        c793650Uy0.LJ(map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("send_sms", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobSendSms", "(Lcom/ss/android/ugc/aweme/account/business/common/BaseAccountFlowFragment;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LJ(String enterFrom, String uidType, String bindType, String mobileType, String bindChannel, HashMap map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(uidType, "uidType");
        Intrinsics.checkNotNullParameter(bindType, "bindType");
        Intrinsics.checkNotNullParameter(mobileType, "mobileType");
        Intrinsics.checkNotNullParameter(bindChannel, "bindChannel");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("enter_from", enterFrom);
        c793650Uy0.LJFF("uid_type", uidType);
        c793650Uy0.LJFF("bind_type", bindType);
        c793650Uy0.LJFF("mobile_type", mobileType);
        c793650Uy0.LJFF("bind_channel", bindChannel);
        c793650Uy0.LJ(map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_notify", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobBindNotify", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LJII(String enterFrom, String uidType, String bindType, String mobileType, String bindChannel, HashMap map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(uidType, "uidType");
        Intrinsics.checkNotNullParameter(bindType, "bindType");
        Intrinsics.checkNotNullParameter(mobileType, "mobileType");
        Intrinsics.checkNotNullParameter(bindChannel, "bindChannel");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("enter_from", enterFrom);
        c793650Uy0.LJFF("uid_type", uidType);
        c793650Uy0.LJFF("bind_type", bindType);
        c793650Uy0.LJFF("mobile_type", mobileType);
        c793650Uy0.LJFF("bind_channel", bindChannel);
        c793650Uy0.LJ(map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_submit", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobBindSubmit", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/HashMap;)V", "0");
    }

    public static void LJFF(String enterFrom, String uidType, String bindType, String mobileType, String bindChannel, int i, boolean z, int i2, String str, HashMap map) {
        String str2;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(uidType, "uidType");
        Intrinsics.checkNotNullParameter(bindType, "bindType");
        Intrinsics.checkNotNullParameter(mobileType, "mobileType");
        Intrinsics.checkNotNullParameter(bindChannel, "bindChannel");
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("params_for_special", "uc_login");
        c793650Uy0.LJFF("enter_from", enterFrom);
        c793650Uy0.LJFF("uid_type", uidType);
        c793650Uy0.LJFF("bind_type", bindType);
        c793650Uy0.LJFF("mobile_type", mobileType);
        c793650Uy0.LJFF("bind_channel", bindChannel);
        if (z) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        c793650Uy0.LJFF("status", str2);
        if (!z) {
            c793650Uy0.LIZ(i2, "error_code");
            if (str == null) {
                str = "";
            }
            c793650Uy0.LIZLLL("fail_info", str);
        }
        if (TextUtils.equals(bindChannel, "delete_origin_bind")) {
            c793650Uy0.LIZ(i, "is_quick_delete");
        }
        c793650Uy0.LJ(map);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("uc_bind_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "com.ss.android.ugc.aweme.account.utils.AccountMobHelper", "mobBindResult", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;IZILjava/lang/String;Ljava/util/HashMap;)V", "0");
    }
}
