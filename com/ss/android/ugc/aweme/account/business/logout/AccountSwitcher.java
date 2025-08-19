package com.ss.android.ugc.aweme.account.business.logout;

import X.C00CL;
import X.C0VI9;
import X.C0VLQ;
import X.C0VPV;
import X.C0VPX;
import X.C0VQ1;
import X.C0VQ7;
import X.C0VQJ;
import X.C0VQK;
import X.C400101aG;
import X.C793460Uxh;
import X.C799250VGu;
import X.C800090VKa;
import X.C800460VLl;
import X.C801490VPk;
import X.C801500VPl;
import X.C801660VQb;
import Y.ACListenerS103S0300000_19;
import Y.AContinuationS668S0100000_19;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.common.LoginMethodName;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsDataManager;
import com.ss.android.ugc.aweme.account.experiment.AccountMultiTrustUserWhenLoginNewUiExperiment;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.monitor.AccountTimeConsumingMonitor;
import com.ss.android.ugc.aweme.account.service.AvoidRestartData;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.VcdService;
import com.ss.android.ugc.aweme.feed.api.AwemeStatsGroupMananger;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.user.network.UserApi;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class AccountSwitcher {
    public static List<String> LIZJ;
    public static final AccountSwitcher LIZ = new AccountSwitcher();
    public static int LIZIZ = -1;
    public static String LIZLLL = "";
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(221));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(220));
    public static String LJI = "";

    public static IAccountUserService LIZLLL() {
        return (IAccountUserService) LJ.getValue();
    }

    public static Bundle LIZ(boolean z) {
        Bundle bundle = new Bundle();
        if (z) {
            if (!AccountMultiTrustUserWhenLoginNewUiExperiment.LIZ()) {
                bundle.putString("customized_login_priority_scene", "switch_account");
            }
            bundle.putBoolean("show_multi_trust_user_page", true);
        } else {
            bundle.putString("force_use_login_method", "PHONE_SMS");
        }
        bundle.putBoolean("need_restart", true);
        bundle.putBoolean("is_switching_account", true);
        bundle.putString("multi_current_uid", C800460VLl.LIZLLL());
        return bundle;
    }

    public static boolean LIZIZ(Bundle bundle) {
        String string;
        String str = "";
        if (bundle != null && (string = bundle.getString("enter_from", "")) != null) {
            str = string;
        }
        if (!TextUtils.equals("profile", str) && !TextUtils.equals("setting", str)) {
            return false;
        }
        return true;
    }

    public static String LJ(BaseLoginMethod baseLoginMethod) {
        LoginMethodName loginMethodName;
        if (baseLoginMethod != null && (loginMethodName = baseLoginMethod.getLoginMethodName()) != null) {
            int i = C799250VGu.LIZ[loginMethodName.ordinal()];
            if (i != 1 && i != 2 && i != 3) {
                if (i == 4) {
                    return "third_party";
                }
            } else {
                return "mobile_sms";
            }
        }
        if (!AccountProxyService.userService().getCurUser().isPhoneBinded()) {
            return "unknown";
        }
        return "mobile_sms";
    }

    public static boolean LJFF(int i) {
        return ArraysKt___ArraysKt.contains(new Integer[]{2003, 2004, 2027, 2028}, Integer.valueOf(i));
    }

    public static void LJI(String str) {
        List listPlus;
        String[] strArr;
        String[] stringArray = Keva.getRepo("vcd_repo").getStringArray("switch_uid_history", new String[0]);
        if (stringArray == null) {
            strArr = new String[]{str};
        } else {
            List listDistinct = ArraysKt___ArraysKt.distinct(stringArray);
            if (!(true ^ listDistinct.contains(str)) || (listPlus = CollectionsKt___CollectionsKt.plus((Collection<? extends String>) listDistinct, str)) == null || (strArr = (String[]) listPlus.toArray(new String[0])) == null) {
                return;
            }
        }
        Keva.getRepo("vcd_repo").storeStringArray("switch_uid_history", strArr);
    }

    public static boolean LJII(int i) {
        return ArraysKt___ArraysKt.contains(new Integer[]{1945, 7001, 7002}, Integer.valueOf(i));
    }

    public static boolean LIZJ(int i) {
        return ArraysKt___ArraysKt.contains(new Integer[]{1, 4, 2045, -2, 1091, 2003, 2004, 2027, 2028}, Integer.valueOf(i));
    }

    public static BaseLoginMethod LJIIL(List list) {
        Object next;
        if (!list.isEmpty()) {
            Iterator it = list.iterator();
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    Date expires = ((BaseLoginMethod) next).getExpires();
                    do {
                        Object next2 = it.next();
                        Date expires2 = ((BaseLoginMethod) next2).getExpires();
                        if (expires.compareTo(expires2) < 0) {
                            next = next2;
                            expires = expires2;
                        }
                    } while (it.hasNext());
                }
            }
            BaseLoginMethod baseLoginMethod = (BaseLoginMethod) next;
            if (baseLoginMethod != null && baseLoginMethod.getLoginMethodName() != LoginMethodName.SWITCH_ACCOUNT) {
                return baseLoginMethod;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.ArrayList] */
    @JvmStatic
    public static final void LJIIJ(String preUid, final AvoidRestartData avoidRestartData) {
        ?? LIZLLL2;
        int i;
        C801500VPl c801500VPlLJFF;
        String str;
        Intrinsics.checkNotNullParameter(preUid, "preUid");
        LIZ.getClass();
        if (C00CL.LIZ) {
            List<String> listLIZLLL = MultiAccountsDataManager.LIZLLL();
            LIZLLL2 = new ArrayList();
            for (Object obj : listLIZLLL) {
                String str2 = (String) obj;
                if (MultiAccountsDataManager.LJFF(str2) != null) {
                    LIZLLL2.add(obj);
                } else {
                    MultiAccountsDataManager.LIZ(str2);
                }
            }
        } else {
            LIZLLL2 = MultiAccountsDataManager.LIZLLL();
        }
        List<String> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) LIZLLL2);
        LIZJ = mutableList;
        if (mutableList != null) {
            Iterator<String> it = mutableList.iterator();
            i = 0;
            while (it.hasNext()) {
                if (MultiAccountsDataManager.LJFF(it.next()) != null) {
                    break;
                } else {
                    i++;
                }
            }
            i = -1;
        } else {
            i = -1;
        }
        String str3 = "";
        if (i >= 0) {
            LIZIZ = i;
            List<String> list = LIZJ;
            if (list != null && (str = list.get(i)) != null) {
                str3 = str;
            }
            c801500VPlLJFF = MultiAccountsDataManager.LJFF(str3);
        } else {
            c801500VPlLJFF = null;
        }
        C0VQ1.LIZLLL(preUid, str3, String.valueOf(LIZJ), "after logout");
        if (c801500VPlLJFF == null) {
            AccountLog.LIZJ("AccountSwitcher", "switchAfterLogout targetInfo is null");
            Bundle bundle = new Bundle();
            bundle.putString("previous_uid", preUid);
            Task.call(C0VQ7.a, Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS668S0100000_19(bundle, 27));
            return;
        }
        Bundle bundle2 = new Bundle();
        bundle2.putBoolean("need_restart", true);
        bundle2.putBoolean("is_from_logout", true);
        bundle2.putString("enter_from", "logout");
        bundle2.putSerializable("avoid_restart_data", avoidRestartData);
        LJIIIZ(C800090VKa.LIZIZ(), c801500VPlLJFF, bundle2, true, new C0VQK() { // from class: X.0VPm
            @Override // X.C0VQK
            public final void onSuccess() {
                AccountSwitcher.LIZ.getClass();
                AccountSwitcher.LIZJ = null;
                AccountSwitcher.LIZIZ = -1;
                AccountSwitcher.LJI = "";
                AccountSwitcher.LIZLLL = "";
            }

            @Override // X.C0VQK
            public final void onError(Integer num, String str4) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("switchAfterLogout() onError, code:");
                sb.append(num);
                sb.append(" msg: ");
                sb.append(str4);
                AccountLog.LIZJ("AccountSwitcher", StringBuilderCache.release(sb));
                AccountSwitcher.LIZ.getClass();
                AccountSwitcher.LIZJ = null;
                AccountSwitcher.LIZIZ = -1;
                AccountSwitcher.LJI = "";
                AccountSwitcher.LIZLLL = "";
                Bundle bundle3 = new Bundle();
                bundle3.putSerializable("avoid_restart_data", avoidRestartData);
                Task.call(C0VQ7.a, Task.UI_THREAD_EXECUTOR).continueWith(new AContinuationS668S0100000_19(bundle3, 27));
            }
        });
    }

    public static void LJIILIIL(Activity activity, C801500VPl userInfo, Function2 callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJIILJJIL(activity, userInfo, true, callback);
    }

    @JvmStatic
    public static final void LJIIIIZZ(Context context, C801500VPl targetUserInfo, Bundle bundle, C0VQK c0vqk) throws JSONException {
        Intrinsics.checkNotNullParameter(targetUserInfo, "targetUserInfo");
        LJIIIZ(context, targetUserInfo, bundle, false, c0vqk);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v35, types: [T, java.lang.Boolean] */
    public static void LJIILJJIL(Activity activity, C801500VPl userInfo, boolean z, final Function2 callback) {
        boolean z2;
        String strLJIIIZ;
        String[] stringArray;
        boolean z3;
        String registerFrom;
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        Intrinsics.checkNotNullParameter(callback, "callback");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            User curUser = C800460VLl.LIZ().getCurUser();
            if (curUser != null && (registerFrom = curUser.getRegisterFrom()) != null && registerFrom.length() != 0 && !StringsKt__StringsJVMKt.equals(registerFrom, "aweme", true)) {
                z3 = false;
            } else {
                z3 = true;
            }
            callResult.value = Boolean.valueOf(z3);
        }
        if (((Boolean) callScope.getCallResult().value).booleanValue()) {
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            CallResult callResult2 = callScope2.getCallResult();
            if (userInfo.LIZ() == 1112) {
                z2 = true;
            } else {
                z2 = false;
            }
            callResult2.value = Boolean.valueOf(z2);
            callScope2.setHasMatched(true);
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = Boolean.FALSE;
            }
            if (((Boolean) callScope2.getCallResult().value).booleanValue() && (strLJIIIZ = userInfo.LJIIIZ()) != null && ((stringArray = Keva.getRepo("vcd_repo").getStringArray("switch_uid_history", new String[0])) == null || !ArraysKt___ArraysKt.contains(stringArray, strLJIIIZ))) {
                if (!z) {
                    callback.invoke(Boolean.FALSE, "多账号 push 不出验证弹窗,直接返回失败");
                    return;
                }
                if (activity == null) {
                    callback.invoke(Boolean.FALSE, "activity is null");
                    return;
                }
                C0VI9 c0vi9 = new C0VI9() { // from class: X.0IQD
                    @Override // X.C0VI9
                    public final void LIZ(Bundle bundle) {
                        callback.invoke(Boolean.TRUE, null);
                    }

                    @Override // X.C0VI9
                    public final void LIZIZ(Bundle bundle, String str) {
                        callback.invoke(Boolean.FALSE, str);
                    }
                };
                DmtDialog.Builder builder = new DmtDialog.Builder(activity);
                builder.setTitle(activity.getString(R.string.__res_0x7f11b657));
                builder.setNegativeButton(R.string.__res_0x7f110cca, (DialogInterface.OnClickListener) null);
                builder.setPositiveButton(R.string.__res_0x7f1185dd, new ACListenerS103S0300000_19(activity, c0vi9, userInfo, 0));
                builder.create().showDefaultDialog();
                return;
            }
        }
        callback.invoke(Boolean.TRUE, null);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0VPn, X.0VQK] */
    @JvmStatic
    public static final void LJIIIZ(Context context, final C801500VPl c801500VPl, Bundle bundle, final boolean z, final C0VQK c0vqk) throws JSONException {
        Bundle bundle2;
        String string;
        String string2;
        String string3;
        if (c801500VPl == null) {
            if (c0vqk != null) {
                c0vqk.onError(-1225, "");
            }
            AccountLog.LIZJ("AccountSwitcher", "switchAccount(), target user info is null");
            return;
        }
        AwemeStatsGroupMananger.LIZJ();
        Lazy<AccountTimeConsumingMonitor> lazy = AccountTimeConsumingMonitor.LJI;
        final AccountTimeConsumingMonitor accountTimeConsumingMonitorLIZ = C793460Uxh.LIZ();
        if (!z) {
            if (bundle == null || (string2 = bundle.getString("enter_from", "")) == null) {
                string2 = "";
            }
            if (bundle == null || (string3 = bundle.getString("enter_method", "")) == null) {
                string3 = "";
            }
            C0VPV c0vpv = accountTimeConsumingMonitorLIZ.LIZLLL;
            c0vpv.LIZ = 0L;
            c0vpv.LIZIZ = 0L;
            c0vpv.LIZJ = new JSONObject();
            c0vpv.LIZLLL = false;
            c0vpv.LIZ = System.currentTimeMillis();
            c0vpv.LIZJ.put("enter_from", string2);
            c0vpv.LIZJ.put("enter_method", string3);
            c0vpv.LIZLLL = true;
        }
        if (bundle != null && (string = bundle.getString("switch_from")) != null && string.length() > 0) {
            LIZ.getClass();
            C0VPX c0vpx = (C0VPX) ((Map) LJFF.getValue()).get(string);
            if (c0vpx != null) {
                C801660VQb c801660VQb = AvoidRestartData.Companion;
                AvoidRestartData avoidRestartDataLIZIZ = c0vpx.LIZIZ();
                c801660VQb.getClass();
                bundle.putSerializable("avoid_restart_data", C801660VQb.LIZJ(avoidRestartDataLIZIZ));
            }
        }
        ?? r2 = new C0VQK() { // from class: X.0VPn
            @Override // X.C0VQK
            public final void onSuccess() throws JSONException {
                C0VQK c0vqk2 = c0vqk;
                if (c0vqk2 != null) {
                    c0vqk2.onSuccess();
                }
                if (!c801500VPl.LJIILJJIL) {
                    if (z) {
                        accountTimeConsumingMonitorLIZ.LIZJ.LIZIZ(true);
                        return;
                    } else {
                        accountTimeConsumingMonitorLIZ.LIZLLL.LIZ(false);
                        return;
                    }
                }
                accountTimeConsumingMonitorLIZ.LIZLLL.LIZ(true);
            }

            @Override // X.C0VQK
            public final void onError(Integer num, String str) {
                C0VQK c0vqk2 = c0vqk;
                if (c0vqk2 != null) {
                    c0vqk2.onError(num, str);
                }
                if (z && !c801500VPl.LJIILJJIL) {
                    accountTimeConsumingMonitorLIZ.LIZJ.LIZIZ(false);
                }
            }
        };
        if (!c801500VPl.LJIILJJIL) {
            LJIIJJI(context, c801500VPl, bundle, z, r2);
            return;
        }
        AccountProxyService.vcdService().getClass();
        if (!C400101aG.LIZIZ()) {
            r2.onError(-1225, "");
            AccountLog.LIZJ("AccountSwitcher", "switchToAnotherAppIdAccount, vcd is disable");
            return;
        }
        C0VPV c0vpv2 = C793460Uxh.LIZ().LIZLLL;
        if (bundle == null) {
            bundle2 = new Bundle();
        } else {
            bundle2 = bundle;
        }
        bundle2.putLong("current_user_appid", c801500VPl.LIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Switching account to appid: ");
        sb.append(c801500VPl);
        sb.append(".appId, uid: ");
        sb.append(c801500VPl.LJIIIZ());
        AccountLog.LIZJ("AccountSwitcher", StringBuilderCache.release(sb));
        final C801490VPk c801490VPk = new C801490VPk(c0vpv2, c801500VPl, bundle2, r2, context, bundle);
        if (((VcdService) AccountProxyService.vcdService()).LIZIZ()) {
            LIZ.getClass();
            if (c801500VPl.LJIIJ() == null || !Intrinsics.areEqual(c801500VPl.LJIIJ(), C800460VLl.LIZ().getCurUser().getUid())) {
                AccountSwitchApi.LIZ(c801500VPl, new C0VQJ() { // from class: X.0VQ9
                    @Override // X.C0VQJ
                    public final void LIZ(C795340V1t c795340V1t) throws JSONException {
                        c801490VPk.LJFF(c795340V1t);
                    }

                    @Override // X.C0VQJ
                    public final void LIZIZ(C795340V1t c795340V1t, int i) throws JSONException {
                        c801490VPk.LIZLLL(c795340V1t, i);
                    }
                });
                return;
            }
        }
        Lazy lazy2 = AccountSwitchApi.LIZ;
        ((C0VLQ) AccountSwitchApi.LIZ.getValue()).LJJIJL(c801500VPl.LIZ(), UserApi.LIZ(), c801490VPk);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00c0  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJIIJJI(android.content.Context r13, final X.C801500VPl r14, final android.os.Bundle r15, final boolean r16, final X.C0VQK r17) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher.LJIIJJI(android.content.Context, X.0VPl, android.os.Bundle, boolean, X.0VQK):void");
    }
}
