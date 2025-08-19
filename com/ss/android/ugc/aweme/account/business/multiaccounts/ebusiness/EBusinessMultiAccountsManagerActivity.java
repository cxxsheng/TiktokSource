package com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness;

import X.AbstractC799030VFy;
import X.C0VLQ;
import X.C0VQ1;
import X.C0VQK;
import X.C0VQO;
import X.C0VQS;
import X.C0VR4;
import X.C0VR9;
import X.C0VRB;
import X.C0VRF;
import X.C0VRM;
import X.C0X1W;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C793650Uy0;
import X.C800460VLl;
import X.C801500VPl;
import X.InterfaceC544290LGe;
import Y.ACListenerS43S0100000_6;
import Y.AConsumerS106S0100000_19;
import Y.AFunctionS452S0100000_19;
import android.app.Dialog;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RectShape;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.account.api.call.BaseApiResponse;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.logout.AccountSwitcher;
import com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.BackpressureStrategy;
import io.reactivex.Flowable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.mixed.FlowableConcatMapSingle;
import io.reactivex.internal.util.ErrorMode;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class EBusinessMultiAccountsManagerActivity extends AmeSSActivity implements C0VRF {
    public static final /* synthetic */ int s = 0;
    public Disposable b;
    public C801500VPl d;
    public boolean h;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 175));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 171));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 172));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 173));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 180));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(224));
    public final Map<String, C0VR4> k = new LinkedHashMap();
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 174));

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f8397m = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 178));
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 176));
    public final Lazy o = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 181));
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 182));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 177));
    public final Lazy r = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS850S0100000_19(this, 170));

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        super.onBackPressed();
    }

    public final C0VR9 X3() {
        return (C0VR9) this.r.getValue();
    }

    public final String getEnterFrom() {
        return (String) this.f.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C0X1W.LIZ((Dialog) this.c.getValue());
        Disposable disposable = this.b;
        if (disposable != null) {
            disposable.dispose();
        }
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
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.mul16.eb.EBusinessMultiAccountsManagerActivity", "com_ss_android_ugc_aweme_account_business_multiaccounts_ebusiness_EBusinessMultiAccountsManagerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.mul16.eb.EBusinessMultiAccountsManagerActivity", "com_ss_android_ugc_aweme_account_business_multiaccounts_ebusiness_EBusinessMultiAccountsManagerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3() {
        Flowable flowableLJIILL = Flowable.LJI(new InterfaceC544290LGe() { // from class: com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity$loadData$1
            /* JADX WARN: Removed duplicated region for block: B:77:0x0230  */
            @Override // X.InterfaceC544290LGe
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(io.reactivex.FlowableEmitter<java.util.List<X.C801500VPl>> r15) throws org.json.JSONException {
                /*
                    Method dump skipped, instructions count: 562
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity$loadData$1.LIZ(io.reactivex.FlowableEmitter):void");
            }
        }, BackpressureStrategy.BUFFER).observeOn(AndroidSchedulers.mainThread()).LJIILL(new AFunctionS452S0100000_19(this, 2));
        AFunctionS452S0100000_19 aFunctionS452S0100000_19 = new AFunctionS452S0100000_19((Function1) new ALambdaS903S0100000_19(this, 129), 3);
        flowableLJIILL.getClass();
        ObjectHelper.requireNonNull(aFunctionS452S0100000_19, "mapper is null");
        ObjectHelper.LIZIZ(2, "prefetch");
        this.b = new FlowableConcatMapSingle(flowableLJIILL, aFunctionS452S0100000_19, ErrorMode.IMMEDIATE).subscribeOn(Schedulers.io()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19(this, 130), 49), new AConsumerS106S0100000_19((Function1) AFLambdaS377S0000000_19.get$arr$(162), 49));
    }

    public EBusinessMultiAccountsManagerActivity() {
        User curUser = AccountProxyService.get().userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        C0VQS.LIZIZ(curUser);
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

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0VRF
    public final void k3(EBusinessMultiAccountAddUserViewHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Hive.INSTANCE.getClass();
        IExternalService iExternalService = (IExternalService) Hive.LIZIZ(IExternalService.class);
        if (iExternalService != null && !iExternalService.publishService().isPublishable()) {
            DmtToast.makeNeutralToast(this, R.string.__res_0x7f11721a).show();
            return;
        }
        if (holder instanceof EBusinessMultiAccountAddUserViewHolder) {
            C793650Uy0 c793650Uy0 = new C793650Uy0();
            c793650Uy0.LJFF("enter_from", getEnterFrom());
            c793650Uy0.LJFF("click_position", "add");
            TrackerAttributionWrapper.LIZJ("click_switch_account", "com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity", "com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity", "onClick", "(Lcom/ss/android/ugc/aweme/account/business/multiaccounts/ebusiness/EBusinessMultiAccountsViewHolder;)V", "0", c793650Uy0.LIZ);
            C0VRM.LIZ("add_account", new ALambdaS850S0100000_19(this, 179));
            return;
        }
        if (!(holder instanceof C0VRB)) {
            return;
        }
        C0VRB c0vrb = (C0VRB) holder;
        if (c0vrb.j) {
            return;
        }
        C801500VPl c801500VPl = c0vrb.i;
        if (c801500VPl != null) {
            C0VRM.LIZ("switch_account", new ALambdaS544S0200000_19(this, c801500VPl, 17));
        } else {
            EnsureManager.ensureNotNull(c801500VPl);
        }
    }

    public final void Z3(C801500VPl c801500VPl) {
        JSONObject jSONObjectLIZJ;
        JSONObject jSONObjectLIZJ2;
        String strLIZ;
        String strLIZ2;
        C0X1W.LIZJ((Dialog) this.c.getValue());
        String strLIZLLL = C800460VLl.LIZLLL();
        C0VR4 c0vr4 = (C0VR4) ((LinkedHashMap) this.k).get(strLIZLLL);
        C0VR4 c0vr42 = (C0VR4) ((LinkedHashMap) this.k).get(c801500VPl.LJIIIZ());
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", "personal_settings");
        c793650Uy0.LIZ(((List) this.j.getValue()).size(), "account_cnt");
        String strReplace$default = null;
        if (c0vr4 != null) {
            jSONObjectLIZJ = c0vr4.LIZJ();
        } else {
            jSONObjectLIZJ = null;
        }
        c793650Uy0.LJFF("from_account", String.valueOf(jSONObjectLIZJ));
        if (c0vr42 != null) {
            jSONObjectLIZJ2 = c0vr42.LIZJ();
        } else {
            jSONObjectLIZJ2 = null;
        }
        c793650Uy0.LJFF("to_account", String.valueOf(jSONObjectLIZJ2));
        String str = "";
        if (c0vr4 == null || (strLIZ = c0vr4.LIZ()) == null) {
            strLIZ = "";
        }
        c793650Uy0.LJFF("from_account_platform", strLIZ);
        if (c0vr42 == null || (strLIZ2 = c0vr42.LIZ()) == null) {
            strLIZ2 = "";
        }
        c793650Uy0.LJFF("to_account_platform", strLIZ2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("multi_account_switch", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity", "com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity", "switchReal", "(Lcom/ss/android/ugc/aweme/account/user/SignificantUserInfo;)V", "0");
        Intrinsics.checkNotNull(strLIZLLL);
        C0VQ1.LIZLLL(strLIZLLL, c801500VPl.LJIIIZ(), ((LinkedHashMap) this.k).keySet().toString(), "multi account page");
        if (Intrinsics.areEqual(this.n.getValue(), C800460VLl.LIZJ().getSecUid())) {
            strReplace$default = (String) this.q.getValue();
        } else {
            String str2 = (String) this.q.getValue();
            if (str2 != null) {
                strReplace$default = StringsKt__StringsJVMKt.replace$default(str2, "%22show_law%22%3A0", "%22show_law%22%3A1", false, 4, (Object) null);
            }
        }
        Bundle bundle = new Bundle();
        if (strReplace$default != null) {
            str = strReplace$default;
        }
        bundle.putString("after_switch_account_next_enter_live_room_uri", str);
        AccountSwitcher.LJIIIIZZ(this, c801500VPl, bundle, new C0VQK() { // from class: X.0VR8
            @Override // X.C0VQK
            public final void onSuccess() {
            }

            @Override // X.C0VQK
            public final void onError(Integer num, String str3) {
                C0X1W.LIZ((Dialog) this.LIZ.c.getValue());
                this.LIZ.Y3();
                if (str3 != null && str3.length() != 0) {
                    DmtToast.makeNegativeToast(this.LIZ, str3).show();
                } else {
                    DmtToast.makeNegativeToast(this.LIZ, R.string.__res_0x7f112c3b).show();
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = EBusinessMultiAccountsManagerActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0378);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setNavigationBarColor(getWindow(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this, R.color.BGPrimary));
        if (Intrinsics.areEqual(this.o.getValue(), "saas_internal_anchor")) {
            TextView textView = (TextView) _$_findCachedViewById(R.id._29e_res_0x7f0abda2);
            String string = getString(R.string.__res_0x7f110891);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            textView.setText(string);
        } else {
            ((TextView) _$_findCachedViewById(R.id._29e_res_0x7f0abda2)).setText(getString(R.string.__res_0x7f11088f));
        }
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(this, 1);
        ShapeDrawable shapeDrawable = new ShapeDrawable(new RectShape());
        shapeDrawable.getPaint().setColor(0);
        shapeDrawable.setIntrinsicWidth(UnitUtils.dp2px(0.0d));
        shapeDrawable.setIntrinsicHeight(UnitUtils.dp2px(8.0d));
        dividerItemDecoration.setDrawable(shapeDrawable);
        ((C0VLQ) this.i.getValue()).LIZ(new AbstractC799030VFy() { // from class: X.0VQQ
            @Override // X.AbstractC795540V2n
            public final void LJFF(BaseApiResponse baseApiResponse) {
                C799020VFx c799020VFx = (C799020VFx) baseApiResponse;
                C810030VjK c810030VjK = null;
                if (c799020VFx != null) {
                    c810030VjK = c799020VFx.LIZ;
                }
                if ((c810030VjK instanceof C810030VjK) && c810030VjK != null) {
                    EBusinessMultiAccountsManagerActivity eBusinessMultiAccountsManagerActivity = this.c;
                    if (c810030VjK.LJJJJIZL != 1128) {
                        String str = C0VQO.LIZ;
                        C0VQO.LIZIZ((Uri) eBusinessMultiAccountsManagerActivity.p.getValue(), false);
                        eBusinessMultiAccountsManagerActivity.finish();
                    }
                }
            }

            @Override // X.AbstractC795540V2n
            public final /* bridge */ /* synthetic */ void LIZLLL(BaseApiResponse baseApiResponse, int i) {
            }
        });
        ((RecyclerView) _$_findCachedViewById(R.id.rnd)).addItemDecoration(dividerItemDecoration);
        ((RecyclerView) _$_findCachedViewById(R.id.rnd)).setLayoutManager(new LinearLayoutManager(this));
        ((RecyclerView) _$_findCachedViewById(R.id.rnd)).setAdapter(X3());
        Y3();
        C793650Uy0 c793650Uy0 = new C793650Uy0();
        c793650Uy0.LJFF("enter_from", getEnterFrom());
        c793650Uy0.LJFF("enter_method", (String) this.g.getValue());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_switch_account", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity", "com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity", "com_ss_android_ugc_aweme_account_business_multiaccounts_ebusiness_EBusinessMultiAccountsManagerActivity__onCreate$___twin___", "(Landroid/os/Bundle;)V", "0");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.be9), new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity.onCreate.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                C801500VPl c801500VPl = EBusinessMultiAccountsManagerActivity.this.X3().f;
                C793650Uy0 c793650Uy02 = new C793650Uy0();
                c793650Uy02.LJFF("enter_from", EBusinessMultiAccountsManagerActivity.this.getEnterFrom());
                c793650Uy02.LJFF("click_position", "use");
                c793650Uy02.LJFF("select_user_id", c801500VPl.LJIIIZ());
                TrackerAttributionWrapper.LIZJ("click_switch_account", "com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity", "com.ss.android.ugc.aweme.account.business.multiaccounts.ebusiness.EBusinessMultiAccountsManagerActivity$onCreate$1", "com_ss_android_ugc_aweme_account_business_multiaccounts_ebusiness_EBusinessMultiAccountsManagerActivity$onCreate$1__onClick$___twin___", "(Landroid/view/View;)V", "0", c793650Uy02.LIZ);
                if (!Intrinsics.areEqual(c801500VPl.LJIIIZ(), C800460VLl.LIZLLL()) && !c801500VPl.LJIIJJI()) {
                    C0VRM.LIZ("switch_account", new ALambdaS544S0200000_19(EBusinessMultiAccountsManagerActivity.this, c801500VPl, 18));
                } else {
                    String str = C0VQO.LIZ;
                    C0VQO.LIZIZ((Uri) EBusinessMultiAccountsManagerActivity.this.p.getValue(), false);
                }
                EBusinessMultiAccountsManagerActivity.this.finish();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.mul16.eb.EBusinessMultiAccountsManagerActivity$onCreate$1", "com_ss_android_ugc_aweme_account_business_multiaccounts_ebusiness_EBusinessMultiAccountsManagerActivity$onCreate$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(((TextTitleBar) _$_findCachedViewById(R.id.rne)).getBackBtn(), new ACListenerS43S0100000_6(this, 379));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), EBusinessMultiAccountsManagerActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
