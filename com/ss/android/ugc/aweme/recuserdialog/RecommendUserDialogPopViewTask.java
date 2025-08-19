package com.ss.android.ugc.aweme.recuserdialog;

import X.AbstractC19824012aZ;
import X.C1091650ePA;
import X.C112J;
import X.C1300570jq8;
import X.C1302540jtJ;
import X.C19326610cX;
import X.C19326710cY;
import X.C19327610ch;
import X.C19327810cj;
import X.C19328510cq;
import X.C19328610cr;
import X.C19328810ct;
import X.C19328910cu;
import X.C19512111Fk;
import X.C784780Ujh;
import X.C784790Uji;
import X.C788130Up6;
import X.InterfaceC1339640kr9;
import X.InterfaceC19328310co;
import X.InterfaceC997303oO;
import Y.AConsumerS125S0100000_38;
import android.app.Activity;
import android.os.BaseBundle;
import android.text.TextUtils;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.android.ug.legacy.userdialog.UserPopupStrategyImpl;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.SharePrefCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ShowTeenDialogFrom;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList;
import com.ss.android.ugc.aweme.recuser.service.RecommendRequestApiImpl;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.service.RelationService;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecommendUserDialogPopViewTask extends AbstractC19824012aZ<DialogFragment> {
    public static boolean k;
    public final String e;
    public int f;
    public String g;
    public String h;
    public final String i;
    public final C1302540jtJ j;

    public final boolean LJFF() {
        AccountProxyService.get().addLoginOrLogoutListener(C19328610cr.LIZ);
        if (HomepageCommonService.LJII().LJIJJLI()) {
            this.j.getClass();
            C1302540jtJ.LIZ("当前主页有弹窗展示");
            return false;
        }
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || !AccountProxyService.userService().isLogin()) {
            return false;
        }
        if (C19328910cu.LIZ) {
            this.j.getClass();
            C1302540jtJ.LIZ("规避推人大卡片");
            return false;
        }
        return true;
    }

    public RecommendUserDialogPopViewTask(String triggerTag) {
        Intrinsics.checkNotNullParameter(triggerTag, "triggerTag");
        this.e = triggerTag;
        this.g = "";
        this.h = "";
        this.i = RelationService.INSTANCE.getRelationListPerformanceMonitor().getUniqueKey();
        this.j = C1302540jtJ.LIZ;
    }

    @Override // com.bytedance.ies.popviewmanager.IPopViewTask
    public final Object LIZLLL(C112J context) {
        FragmentActivity fragmentActivityLIZJ;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C1091650ePA.LIZ(context) == null || (fragmentActivityLIZJ = context.LIZJ()) == null) {
            return null;
        }
        String str = this.h;
        RecommendList recommendList = C19328810ct.LIZ;
        if (recommendList == null) {
            return null;
        }
        C788130Up6.LIZ.getClass();
        InterfaceC997303oO interfaceC997303oO = (InterfaceC997303oO) C788130Up6.LJFF(InterfaceC997303oO.class, fragmentActivityLIZJ);
        if (interfaceC997303oO == null) {
            return null;
        }
        C1300570jq8 c1300570jq8 = new C1300570jq8(new WeakReference(fragmentActivityLIZJ), interfaceC997303oO.L01(str), interfaceC997303oO.L01(this.g));
        Activity activity = c1300570jq8.LIZ.get();
        if (!(activity instanceof FragmentActivity) || (fragmentActivity = (FragmentActivity) activity) == null) {
            return null;
        }
        k = true;
        String uniqueKey = RelationService.INSTANCE.getRelationListPerformanceMonitor().getUniqueKey();
        C19327610ch c19327610ch = RecommendUserDialogFragment.Companion;
        FragmentManager supportFragmentManager = fragmentActivity.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        String str2 = c1300570jq8.LIZIZ;
        String str3 = c1300570jq8.LIZJ;
        int i = c1300570jq8.LJ;
        c19327610ch.getClass();
        return C19327610ch.LIZIZ(supportFragmentManager, recommendList, str2, str3, i, uniqueKey);
    }

    public final void LJI(C112J c112j) {
        this.j.getClass();
        C1302540jtJ.LIZ("开始拉取推人数据");
        RelationService relationService = RelationService.INSTANCE;
        relationService.getRelationListPerformanceMonitor().LJII(new C784780Ujh(20, RecommendUserDialogRecommendTypeSettings.LIZ(), 0, this.i, "rec_dialog_debug"));
        RecommendRequestApiImpl recommendRequestApiImplLIZIZ = relationService.recommendService().LIZIZ();
        C19326610cX c19326610cX = new C19326610cX();
        c19326610cX.LIZ = 20;
        c19326610cX.LIZIZ = RecommendUserDialogRecommendTypeSettings.LIZ();
        recommendRequestApiImplLIZIZ.LIZ(new C19326710cY(c19326610cX), 0).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS511S0200000_38(this, c112j, 143), 137), new AConsumerS125S0100000_38((Function1) new ALambdaS511S0200000_38(this, c112j, 144), 137));
    }

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        List<User> userList;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C19328910cu.LIZ) {
            this.j.getClass();
            C1302540jtJ.LIZ("规避推人大卡片");
            return false;
        }
        RecommendList recommendList = C19328810ct.LIZ;
        if (recommendList != null && (userList = recommendList.getUserList()) != null && !userList.isEmpty()) {
            if (!ABManager.getInstance().getBooleanValue(true, "recommend_dialog_force_show_debug", 31744, false) && !C19327810cj.LIZ()) {
                return false;
            }
            return true;
        }
        this.j.getClass();
        C1302540jtJ.LIZ("无推人数据");
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x00a2, code lost:
    
        if (((java.lang.Boolean) r2.getCallResult().value).booleanValue() == false) goto L11;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.Boolean] */
    @Override // X.InterfaceC549150LYw
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void runAsyncTask(X.C112J r8) {
        /*
            r7 = this;
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService r0 = com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider.teenModeService()
            boolean r0 = r0.isTeenModeON()
            r4 = 1
            r3 = 0
            if (r0 != 0) goto L67
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            boolean r0 = r0.isLogin()
            if (r0 == 0) goto L67
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 31744(0x7c00, float:4.4483E-41)
            java.lang.String r0 = "recommend_dialog_force_show_debug"
            boolean r0 = r2.getBooleanValue(r4, r0, r1, r3)
            if (r0 != 0) goto La5
            int r0 = X.C19327810cj.LIZ
            java.lang.String r0 = X.C19327910ck.LIZJ
            X.10ck r0 = X.C19328010cl.LIZ()
            com.bytedance.keva.Keva r5 = r0.LIZ
            java.lang.String r2 = "dialog_last_response_empty_timestamp"
            r0 = 0
            long r5 = r5.getLong(r2, r0)
            java.util.Calendar r2 = java.util.Calendar.getInstance()
            long r0 = java.lang.System.currentTimeMillis()
            r2.setTimeInMillis(r0)
            r0 = 11
            r2.set(r0, r3)
            r0 = 12
            r2.set(r0, r3)
            r0 = 13
            r2.set(r0, r3)
            long r1 = r2.getTimeInMillis()
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 >= 0) goto L6b
            X.0jtJ r0 = r7.j
            r0.getClass()
            java.lang.String r0 = "触发拉空频控"
            X.C1302540jtJ.LIZ(r0)
        L67:
            X.C549160LYx.LIZ(r7, r3)
            return
        L6b:
            boolean r0 = X.C19327810cj.LIZ()
            if (r0 == 0) goto L67
            boolean r0 = X.C19328910cu.LIZ
            if (r0 == 0) goto L80
            X.0jtJ r0 = r7.j
            r0.getClass()
            java.lang.String r0 = "规避推人大卡片"
            X.C1302540jtJ.LIZ(r0)
            goto L67
        L80:
            com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
            r2.<init>()
            com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
            boolean r0 = r2.getHasMatched()
            if (r0 != 0) goto L96
            com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.value = r0
        L96:
            com.ss.aweme.paas.CallResult r0 = r2.getCallResult()
            T r0 = r0.value
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto La5
            goto L67
        La5:
            com.ss.android.ugc.aweme.recuser.core.api.resp.RecommendList r0 = X.C19328810ct.LIZ
            if (r0 != 0) goto Lad
            r7.LJI(r8)
            return
        Lad:
            X.C549160LYx.LIZ(r7, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.recuserdialog.RecommendUserDialogPopViewTask.runAsyncTask(X.112J):void");
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        BaseBundle baseBundle;
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (UserPopupStrategyImpl.LIZIZ().LIZ("RecommendUserDialogRegistryForColdBoot") || (baseBundle = (BaseBundle) PopViewManager.LIZLLL(this.e)) == null) {
            return false;
        }
        boolean z3 = baseBundle.getBoolean("isColdBoot");
        if (!z3) {
            String string = baseBundle.getString("fromTab");
            String str = "";
            if (string == null) {
                string = "";
            }
            this.g = string;
            String string2 = baseBundle.getString("toTab");
            if (string2 != null) {
                str = string2;
            }
            this.h = str;
            if (this.g.length() == 0 || this.h.length() == 0) {
                C1302540jtJ c1302540jtJ = this.j;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("当前非冷启，但 from 或者 to 有一个是空，from=");
                sb.append(this.g);
                sb.append(", to=");
                sb.append(this.h);
                String strRelease = StringBuilderCache.release(sb);
                c1302540jtJ.getClass();
                C1302540jtJ.LIZ(strRelease);
                return false;
            }
        } else {
            this.h = "HOME";
        }
        InterfaceC1339640kr9 interfaceC1339640kr9LIZ = C1091650ePA.LIZ(context);
        if (interfaceC1339640kr9LIZ == null) {
            return false;
        }
        if (z3) {
            boolean zEquals = TextUtils.equals(interfaceC1339640kr9LIZ.getEnterFrom(), "homepage_hot");
            if (TextUtils.equals(this.g, "HOME") && zEquals) {
                z = true;
            } else {
                z = false;
            }
            if (TextUtils.equals(this.h, "HOME") && zEquals) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (ComplianceServiceProvider.teenModeService().isTeenModeON() || !AccountProxyService.userService().isLogin() || ComplianceServiceProvider.teenModeService().isTeenModeON() || ComplianceServiceProvider.teenModeService().shouldShowTeenModeGuideDialog(ShowTeenDialogFrom.OTHERS)) {
                return false;
            }
            if (!ABManager.getInstance().getBooleanValue(true, "recommend_dialog_force_show_debug", 31744, false) && !C19328510cq.LIZIZ.LIZ()) {
                return false;
            }
            if ((!z && !z2) || !LJFF()) {
                return false;
            }
        } else {
            String str2 = this.g;
            String str3 = this.h;
            if (ComplianceServiceProvider.teenModeService().isTeenModeON() || !AccountProxyService.userService().isLogin()) {
                return false;
            }
            if (!TextUtils.equals("HOME", str2)) {
                C1302540jtJ.LIZ("判断从 Feed 切换 tab 时是否应该展示：不是从首页 tab 切过来的，不展示");
                return false;
            }
            if (!TextUtils.equals("NOTIFICATION", str3) && !TextUtils.equals("USER", str3)) {
                C1302540jtJ.LIZ("判断从 Feed 切换 tab 时是否应该展示：目标 tab 不是消息 tab 和我 tab，不展示");
                return false;
            }
            String tabName = this.h;
            Intrinsics.checkNotNullParameter(tabName, "tabName");
            if (!SettingsManager.getInstance().getBooleanValue("recommend_user_dialog_opt", true)) {
                if (ComplianceServiceProvider.teenModeService().isTeenModeON() || !AccountProxyService.userService().isLogin()) {
                    return false;
                }
                User curUser = AccountProxyService.userService().getCurUser();
                int iHashCode = tabName.hashCode();
                if (iHashCode != -1382453013) {
                    if (iHashCode != 2223327) {
                        if (iHashCode == 2614219 && tabName.equals("USER")) {
                            int wxTag = curUser.getWxTag();
                            if ((wxTag == 1 || wxTag == 3 || wxTag == 2) && SharePrefCache.inst().getIsEnableUpdateUserDialog().getCache().booleanValue() && !C19512111Fk.LIZIZ.isShowUpdateUserInfoDialog(true)) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("判断切至消息 tab 时是否展示：需要根据 wxTag=");
                                sb2.append(wxTag);
                                sb2.append(" 展示弹窗，不展示");
                                C1302540jtJ.LIZ(StringBuilderCache.release(sb2));
                                return false;
                            }
                            if (curUser.userRateRemindInfo != null) {
                                C1302540jtJ.LIZ("判断切至消息 tab 时是否展示：userRateRemindInfo != null，要展示用户评级提醒弹窗，不展示");
                                return false;
                            }
                        }
                    } else {
                        tabName.equals("HOME");
                    }
                } else if (tabName.equals("NOTIFICATION") && IMProxy.get().getContactService().LIZJ()) {
                    C1302540jtJ.LIZ("判断切至消息 tab 时是否展示：需要展示 user active privacy hint 弹窗，不展示");
                    return false;
                }
            }
            if (!LJFF()) {
                return false;
            }
        }
        return true;
    }

    public final void LJII(boolean z, RecommendList recommendList) {
        List<User> userList;
        InterfaceC19328310co relationListPerformanceMonitor = RelationService.INSTANCE.getRelationListPerformanceMonitor();
        String str = this.i;
        int i = 1;
        if (z && recommendList != null && (userList = recommendList.getUserList()) != null && userList.size() != 0) {
            i = 0;
        }
        relationListPerformanceMonitor.LIZLLL(new C784790Uji(str, z ? 1 : 0, i));
    }
}
