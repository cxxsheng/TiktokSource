package com.ss.android.ugc.aweme.account.business.multiaccounts;

import X.C0V53;
import X.C0VQ1;
import X.C0VQK;
import X.C0VR4;
import X.C0X1W;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19512111Fk;
import X.C793650Uy0;
import X.C800460VLl;
import X.C801500VPl;
import X.C806850VeC;
import X.C816920VuR;
import X.InterfaceC801690VQe;
import Y.ACListenerS40S0100000_2;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.gson.annotations.SerializedName;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS956S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class MultiAccountsManagerActivity extends AmeSSActivity {
    public static final /* synthetic */ int l = 0;
    public C816920VuR b;
    public boolean d;
    public boolean g;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 168));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 166));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 167));
    public final List<C806850VeC> h = new ArrayList();
    public final Map<String, C0VR4> i = new LinkedHashMap();
    public String j = "";
    public final InterfaceC801690VQe k = C19512111Fk.LIZIZ.getEasySwitchAccountData(new Function5<C806850VeC, List<? extends C806850VeC>, Set<? extends C801500VPl>, Map<String, ? extends Triple<? extends Long, ? extends Boolean, ? extends Integer>>, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity$accountDataProvider$1
        {
            super(5);
        }

        /* JADX WARN: Removed duplicated region for block: B:102:0x009b A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0090  */
        @Override // kotlin.jvm.functions.Function5
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ kotlin.Unit invoke(X.C806850VeC r18, java.util.List<? extends X.C806850VeC> r19, java.util.Set<? extends X.C801500VPl> r20, java.util.Map<java.lang.String, ? extends kotlin.Triple<? extends java.lang.Long, ? extends java.lang.Boolean, ? extends java.lang.Integer>> r21, java.lang.Boolean r22) {
            /*
                Method dump skipped, instructions count: 521
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity$accountDataProvider$1.invoke(java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
        }
    });

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public final DmtLoadingDialog Z3() {
        return (DmtLoadingDialog) this.c.getValue();
    }

    public final String getEnterFrom() {
        return (String) this.e.getValue();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        if (this.d) {
            return;
        }
        super.onBackPressed();
    }

    public final boolean X3() {
        IExternalService orNull = IExternalService.Companion.getOrNull();
        if (orNull != null && !orNull.publishService().isPublishable()) {
            DmtToast.makeNeutralToast(this, R.string.__res_0x7f11721a).show();
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C0X1W.LIZ(Z3());
        ImmersionBar.with(this).destroy();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.mul16.MultiAccountsManagerActivity", "com_ss_android_ugc_aweme_account_business_multiaccounts_MultiAccountsManagerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.mul16.MultiAccountsManagerActivity", "com_ss_android_ugc_aweme_account_business_multiaccounts_MultiAccountsManagerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static String Y3(C801500VPl c801500VPl) {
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

    @Subscribe
    public final void onTwoStepVerify(C0V53 state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (state.LIZ == 0) {
            C0X1W.LIZ(Z3());
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void c4(String str) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("click_position", str);
        c793650Uy0.LJFF("login_panel_type", "fullscreen");
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.LIZJ("click_switch_account", "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "mobClickSwitchAccount", "(Ljava/lang/String;)V", "0", c793650Uy0.LIZ);
    }

    public final void j4(boolean z) {
        this.d = z;
        C816920VuR c816920VuR = this.b;
        if (c816920VuR != null) {
            c816920VuR.e = z;
            c816920VuR.LLLLJI(z);
        }
        TextTitleBar textTitleBar = (TextTitleBar) _$_findCachedViewById(R.id.rne);
        int i = 8;
        if (z) {
            textTitleBar.getBackBtn().setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textTitleBar.getBackBtn(), null);
            textTitleBar.setTitle(R.string.__res_0x7f118534);
            textTitleBar.setEndText(R.string.__res_0x7f1130a6);
        } else {
            textTitleBar.getBackBtn().setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textTitleBar.getBackBtn(), new ACListenerS40S0100000_2(this, 1264));
            textTitleBar.setTitle(R.string.__res_0x7f118705);
            textTitleBar.setEndText(R.string.__res_0x7f115678);
            DmtTextView endText = textTitleBar.getEndText();
            boolean z2 = true;
            if (((ArrayList) this.h).size() <= 1) {
                z2 = false;
            }
            if (endText != null) {
                if (z2) {
                    i = 0;
                }
                endText.setVisibility(i);
            }
        }
        textTitleBar.adaptLargeFont();
        textTitleBar.setEndTextSize(2, 15.0f);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = MultiAccountsManagerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d03e0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.BGPrimary));
        this.b = new C816920VuR(new ALambdaS956S0100000_19(this, 12));
        ((RecyclerView) _$_findCachedViewById(R.id.rnd)).setLayoutManager(new LinearLayoutManager(this));
        ((RecyclerView) _$_findCachedViewById(R.id.rnd)).setAdapter(this.b);
        j4(false);
        this.k.loadAsync();
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", (String) this.f.getValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_switch_account", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "com_ss_android_ugc_aweme_account_business_multiaccounts_MultiAccountsManagerActivity__onCreate$___twin___", "(Landroid/os/Bundle;)V", "0");
    }

    public final void k4(final C801500VPl c801500VPl) {
        JSONObject jSONObjectLIZJ;
        String strLIZ;
        String strLIZ2;
        C0X1W.LIZJ(Z3());
        final String strLIZLLL = C800460VLl.LIZLLL();
        C0VR4 c0vr4 = (C0VR4) ((LinkedHashMap) this.i).get(strLIZLLL);
        C0VR4 c0vr42 = (C0VR4) ((LinkedHashMap) this.i).get(c801500VPl.LJIIIZ());
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LIZ(((ArrayList) this.h).size(), "account_cnt");
        JSONObject jSONObjectLIZJ2 = null;
        if (c0vr4 != null) {
            jSONObjectLIZJ = c0vr4.LIZJ();
        } else {
            jSONObjectLIZJ = null;
        }
        c793650Uy0.LJFF("from_account", String.valueOf(jSONObjectLIZJ));
        if (c0vr42 != null) {
            jSONObjectLIZJ2 = c0vr42.LIZJ();
        }
        c793650Uy0.LJFF("to_account", String.valueOf(jSONObjectLIZJ2));
        String str = "";
        if (c0vr4 == null || (strLIZ = c0vr4.LIZ()) == null) {
            strLIZ = "";
        }
        c793650Uy0.LJFF("from_account_platform", strLIZ);
        if (c0vr42 != null && (strLIZ2 = c0vr42.LIZ()) != null) {
            str = strLIZ2;
        }
        c793650Uy0.LJFF("to_account_platform", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_account_switch", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "switchReal", "(Lcom/ss/android/ugc/aweme/account/user/SignificantUserInfo;)V", "0");
        C793650Uy0 c793650Uy02 = new C793650Uy0();
        c793650Uy02.LJFF("enter_from", getEnterFrom());
        c793650Uy02.LJFF("switch_account_type", Y3(c801500VPl));
        c793650Uy02.LJFF("login_panel_type", "fullscreen");
        c793650Uy02.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("switch_account_submit", c793650Uy02.LIZ, "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "mobSwitchSubmit", "(Lcom/ss/android/ugc/aweme/account/user/SignificantUserInfo;)V", "0");
        C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
        c19512111Fk.getAccountService().LJIIL();
        Intrinsics.checkNotNull(strLIZLLL);
        C0VQ1.LIZLLL(strLIZLLL, c801500VPl.LJIIIZ(), ((LinkedHashMap) this.i).keySet().toString(), "multi account page");
        c19512111Fk.getAccountService().LJI("setting", "点击切换账号", strLIZLLL, c801500VPl.LJIIIZ());
        Bundle bundle = new Bundle();
        bundle.putString("enter_from", "setting");
        bundle.putString("enter_method", "fullscreen");
        bundle.putBoolean("switch_account_opt", true);
        bundle.putBoolean("switch_account_to_profile", true);
        AccountSwitcher.LJIIIIZZ(this, c801500VPl, bundle, new C0VQK() { // from class: X.0VR3
            @Override // X.C0VQK
            public final void onSuccess() {
                C19512111Fk.LIZIZ.getAccountService().LJI("setting", "请求成功", strLIZLLL, c801500VPl.LJIIIZ());
                this.h4(c801500VPl, true, null, null);
            }

            @Override // X.C0VQK
            public final void onError(Integer num, String str2) {
                C19512111Fk.LIZIZ.getAccountService().LJI("setting", "请求失败", strLIZLLL, c801500VPl.LJIIIZ());
                C0X1W.LIZ(this.Z3());
                this.h4(c801500VPl, false, num, str2);
                this.k.loadAsync();
                if (str2 != null && str2.length() != 0) {
                    DmtToast.makeNegativeToast(this, str2).show();
                }
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), MultiAccountsManagerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    /* JADX WARN: Type inference failed for: r3v4, types: [X.0VR2] */
    public final void a4(final int i, final List list) {
        final int i2;
        final int i3;
        final int i4;
        final int i5;
        if (this.j.length() > 0) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        List<C806850VeC> list2 = this.h;
        if ((list2 instanceof Collection) && ((ArrayList) list2).isEmpty()) {
            i3 = 0;
        } else {
            Iterator it = ((ArrayList) list2).iterator();
            i3 = 0;
            while (it.hasNext()) {
                C806850VeC c806850VeC = (C806850VeC) it.next();
                Boolean boolLJIIZILJ = c806850VeC.LJIIZILJ();
                if (boolLJIIZILJ == null || !boolLJIIZILJ.booleanValue()) {
                    if (!TextUtils.equals(c806850VeC.LJIILIIL(), this.j) && !TextUtils.equals(curUserId, c806850VeC.LJIILIIL()) && !c806850VeC.LJIILLIIL() && (i3 = i3 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                    }
                }
            }
        }
        List<C806850VeC> list3 = this.h;
        if ((list3 instanceof Collection) && ((ArrayList) list3).isEmpty()) {
            i4 = 0;
        } else {
            Iterator it2 = ((ArrayList) list3).iterator();
            i4 = 0;
            while (it2.hasNext()) {
                if (((C806850VeC) it2.next()).LJIILLIIL() && (i4 = i4 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        List<C806850VeC> list4 = this.h;
        if ((list4 instanceof Collection) && ((ArrayList) list4).isEmpty()) {
            i5 = 0;
        } else {
            Iterator it3 = ((ArrayList) list4).iterator();
            i5 = 0;
            while (it3.hasNext()) {
                C806850VeC c806850VeC2 = (C806850VeC) it3.next();
                if (Intrinsics.areEqual(c806850VeC2.LJIIZILJ(), Boolean.TRUE) && !TextUtils.equals(c806850VeC2.LJIILIIL(), this.j) && !TextUtils.equals(curUserId, c806850VeC2.LJIILIIL()) && (i5 = i5 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        final String enterFrom = getEnterFrom();
        final int size = ((ArrayList) this.h).size();
        TrackerAttributionWrapper.mobClickHelperOnEventV3("account_show", new Object(enterFrom, size, list, i2, i3, i5, i4, i) { // from class: X.0VR2

            @SerializedName("enter_from")
            public final String LIZ;

            @SerializedName("account_cnt")
            public final int LIZIZ;

            @SerializedName("detail_info")
            public final List<C0VR4> LIZJ;

            @SerializedName("vcd_account")
            public final int LIZLLL;

            @SerializedName("dy_account")
            public final int LJ;

            @SerializedName("dh_account")
            public final int LJFF;

            @SerializedName("biz_account")
            public final int LJI;

            @SerializedName("list_completed")
            public final int LJII;

            public final Object[] LIZ() {
                return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI), Integer.valueOf(this.LJII)};
            }

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (obj instanceof C0VR2) {
                    return CheckNpe.checkEqual(((C0VR2) obj).LIZ(), LIZ());
                }
                return false;
            }

            public final int hashCode() {
                return Objects.hash(LIZ());
            }

            public final String toString() {
                return CheckNpe.toStringFormat("MultiAccountsMobInfo:%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
            }

            public final JSONObject LIZIZ() throws JSONException {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("enter_from", this.LIZ);
                jSONObject.put("account_cnt", this.LIZIZ);
                JSONArray jSONArray = new JSONArray();
                Iterator<C0VR4> it4 = this.LIZJ.iterator();
                while (it4.hasNext()) {
                    jSONArray.put(it4.next().LIZJ());
                }
                jSONObject.put("detail_info", jSONArray);
                jSONObject.put("login_panel_type", "fullscreen");
                jSONObject.put("vcd_account", this.LIZLLL);
                jSONObject.put("dy_account", this.LJ);
                jSONObject.put("dh_account", this.LJFF);
                jSONObject.put("biz_account", this.LJI);
                jSONObject.put("list_completed", this.LJII);
                jSONObject.put("params_for_special", "uc_login");
                return jSONObject;
            }

            {
                Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                Intrinsics.checkNotNullParameter(list, "accountsLoginIn");
                this.LIZ = enterFrom;
                this.LIZIZ = size;
                this.LIZJ = list;
                this.LIZLLL = i2;
                this.LJ = i3;
                this.LJFF = i5;
                this.LJI = i4;
                this.LJII = i;
            }
        }.LIZIZ(), "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "mobAccountShow", "(Ljava/util/List;I)V", "0");
    }

    public static void d4(String str, String str2, String str3, String str4) {
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("caption", str2);
        c793650Uy0.LJFF("text", str3);
        c793650Uy0.LIZ(AccountProxyService.userService().isAccountAssistRegister(str) ? 1 : 0, "is_sub");
        c793650Uy0.LJFF("click_type", str4);
        c793650Uy0.LJFF("params_for_special", "uc_login");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("logout_confirm_window_click", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "mobDeleteAccountDialogClick", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    public final void h4(C801500VPl c801500VPl, boolean z, Integer num, String str) {
        int iIntValue;
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("switch_account_type", Y3(c801500VPl));
        c793650Uy0.LJFF("login_panel_type", "fullscreen");
        c793650Uy0.LJFF("params_for_special", "uc_login");
        if (z) {
            c793650Uy0.LIZ(1, "status");
        } else {
            c793650Uy0.LIZ(0, "status");
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            c793650Uy0.LIZ(iIntValue, "error_code");
            c793650Uy0.LIZLLL("error_info", str);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("switch_account_result", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "com.ss.android.ugc.aweme.account.business.multiaccounts.MultiAccountsManagerActivity", "mobSwitchAccountResult", "(Lcom/ss/android/ugc/aweme/account/user/SignificantUserInfo;ZLjava/lang/Integer;Ljava/lang/String;)V", "0");
    }
}
