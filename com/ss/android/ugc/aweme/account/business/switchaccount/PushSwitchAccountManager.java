package com.ss.android.ugc.aweme.account.business.switchaccount;

import X.C0VQK;
import X.C19512111Fk;
import X.C2293861Ejl;
import X.C801500VPl;
import X.C802640VTv;
import X.C802650VTw;
import X.C806850VeC;
import X.C809310ViA;
import Y.ACallableS1S2101000_19;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager;
import com.ss.android.ugc.aweme.account.experiment.AccountFixPushSwitchOpenPageSettings;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.service.VcdService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.parentalplatform.IParentalPlatformService;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.ImOuterPush;
import com.ss.android.ugc.aweme.im.OuterPush;
import com.ss.android.ugc.aweme.im.PushType;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS101S1200000_19;
import kotlin.jvm.internal.ALambdaS138S0400000_19;
import kotlin.jvm.internal.ALambdaS148S1200000_19;
import kotlin.jvm.internal.ALambdaS195S1100000_19;
import kotlin.jvm.internal.ALambdaS293S0300000_19;
import kotlin.jvm.internal.ALambdaS482S0200000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__IndentKt;
import org.greenrobot.eventbus.EventBus;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class PushSwitchAccountManager {
    public static final PushSwitchAccountManager LIZ = new PushSwitchAccountManager();
    public static boolean LIZIZ;

    public static String LIZ(C801500VPl c801500VPl) {
        if (c801500VPl.LJIILJJIL) {
            return "vcd_account";
        }
        if (c801500VPl.LJIIJJI()) {
            return "dh_account";
        }
        if (c801500VPl.LJ() == 6) {
            return "biz_account";
        }
        return "dy_account";
    }

    public static void LJII(C801500VPl c801500VPl, PushType pushType) {
        String str;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (pushType instanceof OuterPush) {
            str = "multi_account_push";
        } else {
            str = "multi_account_inner_push";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str);
        eventMapBuilderNewBuilder.appendParam("switch_account_type", LIZ(c801500VPl));
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("switch_account_submit", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager", "com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager", "mobSwitchAccountSubmit", "(Lcom/ss/android/ugc/aweme/account/user/SignificantUserInfo;Lcom/ss/android/ugc/aweme/im/PushType;)V", "0");
    }

    public static void LIZIZ(String str, Function1 callBack) {
        List<String> listAllUidList;
        User curUser;
        Object next;
        C801500VPl c801500VPlFindSignificanUserInfo;
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        String uid = null;
        LIZJ("check isInLocalAccountList", null, null);
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            listAllUidList = iAccountUserServiceUserService.allUidList();
        } else {
            listAllUidList = null;
        }
        IAccountUserService iAccountUserServiceUserService2 = AccountProxyService.userService();
        if (iAccountUserServiceUserService2 != null && (curUser = iAccountUserServiceUserService2.getCurUser()) != null) {
            String secUid = curUser.getSecUid();
            if (secUid != null && secUid.length() != 0 && str != null && str.length() != 0 && !TextUtils.equals(secUid, str)) {
                if (listAllUidList != null) {
                    ArrayList arrayList = new ArrayList();
                    for (String str2 : listAllUidList) {
                        IAccountUserService iAccountUserServiceUserService3 = AccountProxyService.userService();
                        if (iAccountUserServiceUserService3 != null && (c801500VPlFindSignificanUserInfo = iAccountUserServiceUserService3.findSignificanUserInfo(str2)) != null) {
                            arrayList.add(c801500VPlFindSignificanUserInfo);
                        }
                    }
                    List list = CollectionsKt___CollectionsKt.toList(arrayList);
                    if (list != null) {
                        Iterator it = list.iterator();
                        while (true) {
                            if (it.hasNext()) {
                                next = it.next();
                                if (TextUtils.equals(((C801500VPl) next).LJII(), str)) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        C801500VPl c801500VPl = (C801500VPl) next;
                        if (c801500VPl != null) {
                            if (curUser != null) {
                                uid = curUser.getUid();
                            }
                            LIZJ("本地缓存列表存在目标账号", uid, c801500VPl.LJIIIZ());
                            callBack.invoke(Boolean.TRUE);
                            return;
                        }
                    }
                }
                if (curUser != null) {
                    uid = curUser.getUid();
                }
                LIZJ("本地缓存列表不存在目标用户,获取 vcd 账号", uid, null);
                ((VcdService) AccountProxyService.vcdService()).LIZ(new ALambdaS101S1200000_19(str, (String) curUser, (User) callBack, (Function1<? super Boolean, Unit>) 2), new ALambdaS482S0200000_9(curUser, (User) callBack, (Function1<? super Boolean, Unit>) 2));
                return;
            }
            if (curUser != null) {
                uid = curUser.getUid();
            }
        }
        LIZJ("curSecUserId == targetSecUserId or id invalid", uid, null);
        callBack.invoke(Boolean.FALSE);
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("\n                全路径节点：");
        sb.append(str);
        sb.append("\n                切换前uid: ");
        sb.append(str2);
        sb.append("\n                切换后uid: ");
        sb.append(str3);
        sb.append("\n            ");
        CrashlyticsWrapper.log("多账号通知切换账号", StringsKt__IndentKt.trimIndent(StringBuilderCache.release(sb)));
    }

    public static void LJIIIZ(Activity activity, C809310ViA params, C0VQK callback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String str = params.LIZ;
        ALambdaS293S0300000_19 aLambdaS293S0300000_19 = new ALambdaS293S0300000_19(activity, params, callback, 4);
        ALambdaS148S1200000_19 aLambdaS148S1200000_19 = new ALambdaS148S1200000_19(callback, str, params, 5);
        if (ComplianceServiceProvider.teenModeService().isRuleValid()) {
            if (ComplianceServiceProvider.parentalService().getRole() != IParentalPlatformService.Role.CHILD && ComplianceServiceProvider.parentalService().getRole() != IParentalPlatformService.Role.UNLINK_LOCKED) {
                LIZJ("checkTeenagerMode fail:普通模式时间锁验证", null, null);
                aLambdaS148S1200000_19.invoke();
                return;
            }
            boolean zIsTimeLockOn = ComplianceServiceProvider.teenModeService().isTimeLockOn();
            boolean zIsContentFilterOn = ComplianceServiceProvider.teenModeService().isContentFilterOn();
            if (!zIsTimeLockOn && !zIsContentFilterOn) {
                LIZJ("checkTeenagerMode true", null, null);
                aLambdaS293S0300000_19.invoke();
                return;
            } else {
                LIZJ("checkTeenagerMode fail:儿童端开启时间锁或者未成年人模式禁止登出", null, null);
                aLambdaS148S1200000_19.invoke();
                return;
            }
        }
        LIZJ("checkTeenagerMode true", null, null);
        aLambdaS293S0300000_19.invoke();
    }

    @JvmStatic
    public static final void LJ(int i, PushType pushType, String str, String str2) {
        Task.callInBackground(new ACallableS1S2101000_19(i, pushType, str, str2, 0));
    }

    public static void LJFF(boolean z, String str, PushType pushType, String str2) {
        String curUserId;
        String str3;
        if (!(pushType instanceof OuterPush)) {
            return;
        }
        EventMapBuilder eventMapBuilder = new EventMapBuilder();
        IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
        if (iAccountUserServiceUserService != null) {
            curUserId = iAccountUserServiceUserService.getCurUserId();
        } else {
            curUserId = null;
        }
        eventMapBuilder.appendParam("from_account", curUserId);
        if (!z && str2 != null) {
            str = str2;
        }
        eventMapBuilder.appendParam("to_account", str);
        if (Intrinsics.areEqual(pushType, ImOuterPush.INSTANCE)) {
            str3 = "message";
        } else {
            str3 = "interaction";
        }
        eventMapBuilder.appendParam("notice_type", str3);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_multi_account_push", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager", "com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager", "mobClickMultiAccountPush", "(ZLjava/lang/String;Lcom/ss/android/ugc/aweme/im/PushType;Ljava/lang/String;)V", "0");
    }

    public static void LJI(C801500VPl c801500VPl, int i, PushType pushType, Integer num, String str) {
        String str2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (pushType instanceof OuterPush) {
            str2 = "multi_account_push";
        } else {
            str2 = "multi_account_inner_push";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("switch_account_type", LIZ(c801500VPl));
        eventMapBuilderNewBuilder.appendParam("params_for_special", "uc_login");
        eventMapBuilderNewBuilder.appendParam("status", i);
        if (i == 0) {
            eventMapBuilderNewBuilder.appendParam("error_code", num);
            eventMapBuilderNewBuilder.appendParam("error_info", str);
            Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("switch_account_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager", "com.ss.android.ugc.aweme.account.business.switchaccount.PushSwitchAccountManager", "mobSwitchAccountResult", "(Lcom/ss/android/ugc/aweme/account/user/SignificantUserInfo;ILcom/ss/android/ugc/aweme/im/PushType;Ljava/lang/Integer;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v22, types: [T, X.0VTv] */
    /* JADX WARN: Type inference failed for: r8v0, types: [T, X.0VTt] */
    public static void LJIIIIZZ(final C801500VPl c801500VPl, final C0VQK c0vqk, final Activity activity, final boolean z, final PushType pushType) throws JSONException {
        final String strLJFF;
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        C806850VeC c806850VeCLJII = c19512111Fk.getAccountService().LJII(c801500VPl.LJIIIZ());
        if (c806850VeCLJII == null || (strLJFF = c806850VeCLJII.LJIIIIZZ()) == null) {
            strLJFF = c801500VPl.LJFF();
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("switch_account_opt", true);
        bundle.putBoolean("multi_account_push", true);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("push switch start, targetUserName = ");
        sb.append(strLJFF);
        sb.append(", pushType = ");
        sb.append(pushType);
        AccountLog.LIZJ("PushSwitchAccountManager", StringBuilderCache.release(sb));
        ?? r8 = new C0VQK() { // from class: X.0VTt
            @Override // X.C0VQK
            public final void onSuccess() {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("push switch success, targetUserName = ");
                sb2.append(strLJFF);
                AccountLog.LIZJ("PushSwitchAccountManager", StringBuilderCache.release(sb2));
                PushSwitchAccountManager pushSwitchAccountManager = PushSwitchAccountManager.LIZ;
                PushSwitchAccountManager.LJI(c801500VPl, 1, pushType, null, "");
                c0vqk.onSuccess();
                if (z) {
                    EventBus.getDefault().post(new C802680VTz());
                }
                Activity activity2 = activity;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("已切换到");
                sb3.append(strLJFF);
                sb3.append("的账号");
                MapModeKtxKt.runOnUiThread(pushSwitchAccountManager, 1000L, new ALambdaS195S1100000_19(activity2, StringBuilderCache.release(sb3), 11));
            }

            @Override // X.C0VQK
            public final void onError(Integer num, String str) {
                String curUserId;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("push switch failed, errorCode = ");
                sb2.append(num);
                sb2.append(", errorMsg = ");
                sb2.append(str);
                AccountLog.LIZJ("PushSwitchAccountManager", StringBuilderCache.release(sb2));
                PushSwitchAccountManager.LJI(c801500VPl, 0, pushType, num, str);
                c0vqk.onError(num, str);
                IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                String strLJIIIZ = null;
                if (iAccountUserServiceUserService != null) {
                    curUserId = iAccountUserServiceUserService.getCurUserId();
                } else {
                    curUserId = null;
                }
                C801500VPl c801500VPl2 = c801500VPl;
                if (c801500VPl2 != null) {
                    strLJIIIZ = c801500VPl2.LJIIIZ();
                }
                PushSwitchAccountManager.LJ(10, pushType, curUserId, strLJIIIZ);
                if (z) {
                    EventBus.getDefault().post(new C802670VTy());
                }
            }
        };
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = r8;
        if (((Number) AccountFixPushSwitchOpenPageSettings.LIZ.getValue()).intValue() > 0) {
            objectRef.element = new C802640VTv(r8);
        }
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = null;
        if (z) {
            ALambdaS138S0400000_19 aLambdaS138S0400000_19 = new ALambdaS138S0400000_19(activity, (Activity) c801500VPl, (C801500VPl) bundle, (Bundle) objectRef, (Ref.ObjectRef<C0VQK>) 3);
            if (activity != null) {
                try {
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheEnabled(true);
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.buildDrawingCache();
                    bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getDrawingCache(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredWidth(), viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getMeasuredHeight(), true);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.destroyDrawingCache();
                    viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setDrawingCacheEnabled(false);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.swi17.pus41", "atra6pag", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            c19512111Fk.getAccountService().LIZIZ(C2293861Ejl.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap));
            C19512111Fk.LIZIZ.getAccountService().LJIIJ(activity);
            aLambdaS138S0400000_19.invoke();
            return;
        }
        C0VQK c0vqk2 = (C0VQK) objectRef.element;
        if (TTTokenManager.LIZ) {
            AccountSwitcher.LJIIIIZZ(activity, c801500VPl, bundle, c0vqk2);
        } else {
            LIZJ("TTTokenManager not init", null, null);
            AccountProxyService.get().addTokenInitListener(new C802650VTw(activity, c801500VPl, bundle, c0vqk2));
        }
    }
}
