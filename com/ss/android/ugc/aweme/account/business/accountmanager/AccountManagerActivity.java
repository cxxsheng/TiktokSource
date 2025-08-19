package com.ss.android.ugc.aweme.account.business.accountmanager;

import X.C0VLX;
import X.C0VM7;
import X.C0VMS;
import X.C0VSW;
import X.C0VSY;
import X.C0VSZ;
import X.C0X1W;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C410710Fwo;
import X.C800420VLh;
import X.C800460VLl;
import X.C802170VSa;
import X.C802230VSg;
import X.C802250VSi;
import X.C802270VSk;
import X.C802280VSl;
import X.C802350VSs;
import X.C802370VSu;
import X.C810070VjO;
import X.C810080VjP;
import X.InterfaceC802200VSd;
import X.InterfaceC802310VSo;
import X.InterfaceC802320VSp;
import Y.AConsumerS106S0100000_19;
import Y.AContinuationS668S0100000_19;
import Y.AObjectS113S0000000_19;
import Y.AObjectS310S0100000_19;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import bolts.Task;
import com.GlobalProxyLancet;
import com.aweme.account.thirdservicemanger.ThirdAuthServiceManager;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.common.views.CommonItemView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.ext.RxExtKt;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.business.accountmanager.thirdGame.ThirdGamePlatformApi;
import com.ss.android.ugc.aweme.account.business.experiment.FollowHideSyncFansExp;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.account.ui.dialog.AwemeLoadingDialog;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.AmeActivity;
import com.ss.android.ugc.aweme.common.MobClick;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.PlatformInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import defpackage.v2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class AccountManagerActivity extends AmeActivity implements View.OnClickListener, C0VSZ, InterfaceC802320VSp {
    public static final /* synthetic */ int C = 0;
    public AwemeLoadingDialog B;
    public TextView a;
    public CommonItemView b;
    public CommonItemView c;
    public CommonItemView d;
    public CommonItemView e;
    public CommonItemView f;
    public CommonItemView g;
    public View h;
    public DuxTextView i;
    public View j;
    public View k;
    public View l;

    /* renamed from: m, reason: collision with root package name */
    public LinearLayout f8379m;
    public String p;
    public CommonItemView q;
    public C0VSY s;
    public final Map<String, Integer> n = new HashMap();
    public final List<String> o = new ArrayList();
    public ToutiaoSyncAuthDialog r = null;

    /* renamed from: t, reason: collision with root package name */
    public boolean f8380t = false;
    public boolean u = false;
    public Disposable v = null;
    public final C802170VSa w = new C802170VSa(this);
    public final C802350VSs x = new C802350VSs(this);
    public final C802230VSg y = new InterfaceC802200VSd() { // from class: X.0VSg
        @Override // X.InterfaceC802200VSd
        public final void onFailure(C802210VSe c802210VSe) {
        }

        @Override // X.InterfaceC802200VSd
        public final void onSuccess(C802210VSe c802210VSe) {
        }
    };
    public final C802370VSu z = new InterfaceC802200VSd() { // from class: X.0VSu
        @Override // X.InterfaceC802200VSd
        public final void onFailure(C802210VSe c802210VSe) {
            this.a.dismissProgressDialog();
        }

        @Override // X.InterfaceC802200VSd
        public final void onSuccess(C802210VSe c802210VSe) {
            String str;
            C800460VLl.LIZ().updateTTAvatarSyncState(c802210VSe.LIZ);
            this.a.f.setChecked(c802210VSe.LIZ);
            MobClick mobClickObtain = MobClick.obtain();
            mobClickObtain.setEventName("account_click");
            mobClickObtain.setLabelName("tongbu_toutiao");
            EventJsonBuilder eventJsonBuilder = new EventJsonBuilder();
            if (this.a.f.LJIIIZ()) {
                str = "on";
            } else {
                str = "off";
            }
            eventJsonBuilder.addValuePair("to_status", str);
            mobClickObtain.setJsonObject(eventJsonBuilder.build());
            MobClickHelper.onEvent(mobClickObtain);
        }
    };
    public final C802270VSk A = new IAccountUserService.IAccountUserChangeListener() { // from class: X.0VSk
        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final /* synthetic */ AccountListenerParam getListenerParam() {
            return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final String getListenerTag() {
            return "AccountManagerActivity";
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogin(User user) {
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserLogout(User user) {
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserSwitched(User user, User user2) {
        }

        @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
        public final void onUserInfoUpdate(User user, User user2) {
            CommonItemView commonItemView = this.a.g;
            if (commonItemView != null) {
                commonItemView.setChecked(user2.getIsSyncToutiao());
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return false;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar.with(this).init();
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    public final String Z3() {
        if (!((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS113S0000000_19(2))).booleanValue() && this.u) {
            return "video_article";
        }
        if (this.f8380t) {
            return "toutiao";
        }
        return "toutiao_v2";
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity
    public final void dismissProgressDialog() {
        try {
            AwemeLoadingDialog awemeLoadingDialog = this.B;
            if (awemeLoadingDialog != null && awemeLoadingDialog.isShowing()) {
                this.B.dismiss();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.acc6.acc14", "dispro2di", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "aweme-account-throwable");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        AccountProxyService.userService().removeUserChangeListener(this.A);
        dismissProgressDialog();
        ImmersionBar.with(this).destroy();
        C0VSY c0vsy = this.s;
        if (c0vsy != null) {
            c0vsy.LIZLLL.clear();
            C0VSY c0vsy2 = this.s;
            c0vsy2.LIZ = null;
            c0vsy2.LIZIZ = null;
            this.s = null;
        }
        Disposable disposable = this.v;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.bu.acc6.acc14", "com_ss_android_ugc_aweme_account_business_accountmanager_AccountManagerActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ac.bu.acc6.acc14", "com_ss_android_ugc_aweme_account_business_accountmanager_AccountManagerActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.f8379m);
        this.k.setVisibility(8);
        this.f8379m.setVisibility(8);
        C0VSY c0vsy = this.s;
        C802280VSl c802280VSl = new C802280VSl(this);
        c0vsy.getClass();
        ThirdGamePlatformApi.LIZ.getClass();
        Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://webcast.amemv.com").build().create(ThirdGamePlatformApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        Disposable disposableSubscribe = RxExtKt.LIZ(((ThirdGamePlatformApi) objCreate).fetchGameBindRelation()).subscribe(new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((InterfaceC802310VSo) c802280VSl, 78), 37), new AConsumerS106S0100000_19((Function1) new ALambdaS903S0100000_19((InterfaceC802310VSo) c802280VSl, 79), 37));
        if (disposableSubscribe != null) {
            c0vsy.LIZLLL.add(disposableSubscribe);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Y3(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            Y3(this, view);
        }
    }

    public void com_ss_android_ugc_aweme_account_business_accountmanager_AccountManagerActivity__onClick$___twin___(View view) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        int id = view.getId();
        if (id == R.id.mf8) {
            MobClickHelper.onEvent(this, "account_click", "binging_wechat", C800460VLl.LIZLLL(), 0L);
            d4(getString(R.string.__res_0x7f11b8a1), this.b, "weixin", 10005, id);
            return;
        }
        if (id == R.id.mdp) {
            MobClickHelper.onEvent(this, "account_click", "binging_QQ", C800460VLl.LIZLLL(), 0L);
            d4(getString(R.string.__res_0x7f1172b7), this.c, "qzone_sns", 10005, id);
            return;
        }
        if (id == R.id.mef) {
            MobClickHelper.onEvent(this, "account_click", "binging_weibo", C800460VLl.LIZLLL(), 0L);
            d4(getString(R.string.__res_0x7f1183eb), this.d, "sina_weibo", 10005, id);
            return;
        }
        if (id == R.id.l_f_res_0x7f0a5317) {
            MobClickHelper.onEvent(this, "account_click", "binging_toutiao", C800460VLl.LIZLLL(), 0L);
            this.r.enableCheckableForAvatarSync();
            this.r.enableCheckableForContentSync();
            d4(getString(R.string.__res_0x7f118d07), this.e, Z3(), 10006, id);
            return;
        }
        if (id == R.id.mer) {
            if (!this.f.LJIIIZ() && TextUtils.isEmpty((String) this.e.getTag())) {
                this.r.disableCheckableForAvatarSync();
                this.r.enableCheckableForContentSync();
                d4(getString(R.string.__res_0x7f118d07), this.e, Z3(), 10006, id);
                return;
            } else if (this.f.LJIIIZ()) {
                this.x.LIZLLL(this.z);
                return;
            } else {
                this.x.LIZ(this.z);
                return;
            }
        }
        if (id != R.id.met) {
            return;
        }
        if (!this.g.LJIIIZ() && TextUtils.isEmpty((String) this.e.getTag())) {
            this.r.enableCheckableForAvatarSync();
            this.r.disableCheckableForContentSync();
            d4(getString(R.string.__res_0x7f118d07), this.e, Z3(), 10006, id);
        } else if (this.g.LJIIIZ()) {
            this.w.LIZLLL(this.y);
        } else {
            this.w.LIZ(this.y);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4 */
    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        boolean z;
        List<PlatformInfo> platformInfos;
        Map<String, C810070VjO> map;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0355);
        new AccountManagerActivity_ViewBinding(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()));
        this.a.setText(R.string.__res_0x7f110dfd);
        this.s = new C0VSY(this);
        AccountProxyService.userService().addUserChangeListener(this.A);
        C0VSY c0vsy = this.s;
        c0vsy.LIZ = this;
        C800420VLh.LIZIZ().continueWithTask(new AContinuationS668S0100000_19(c0vsy, 0), Task.UI_THREAD_EXECUTOR);
        if (getIntent() != null && getIntent().hasExtra("enter_from")) {
            this.u = TextUtils.equals("middle_video_plan", getIntent().getStringExtra("enter_from"));
        }
        ?? r4 = 0;
        r4 = 0;
        r4 = 0;
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS113S0000000_19(2))).booleanValue()) {
            z = false;
        } else {
            z = this.u;
        }
        this.r = new ToutiaoSyncAuthDialog(this, z, this);
        C0VM7.LIZ.getClass();
        C810080VjP c810080VjPLIZIZ = C0VM7.LIZIZ();
        if ((c810080VjPLIZIZ == null || (map = c810080VjPLIZIZ.LIZJ) == null || !((HashMap) map).containsKey("qzone_sns")) && ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS113S0000000_19(4))).booleanValue()) {
            this.c.setVisibility(8);
        }
        User userLIZJ = C800460VLl.LIZJ();
        if (userLIZJ != null && (platformInfos = userLIZJ.getPlatformInfos()) != null) {
            for (PlatformInfo platformInfo : platformInfos) {
                if (TextUtils.equals(platformInfo.getPatformName(), "toutiao_v2") || TextUtils.equals(platformInfo.getPatformName(), "toutiao")) {
                    r4 = 1;
                    break;
                }
            }
        }
        C0VMS.LJ(r4);
        this.g.setChecked(r4);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.c, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.b, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.e, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.d, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.f, this);
        this.f.setChecked(C800460VLl.LIZ().isTTAvatarSyncOn());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.g, this);
        a4(this.c, "qzone_sns", "qq");
        a4(this.e, "toutiao", "toutiao");
        a4(this.d, "sina_weibo", "weibo");
        a4(this.b, "weixin", "weixin");
        AwemePaasTargetUtilsKt.call(new AObjectS310S0100000_19(this, 1));
        AwemePaasTargetUtilsKt.call(new AObjectS310S0100000_19(this, 2));
        if (((Boolean) FollowHideSyncFansExp.LIZ.getValue()).booleanValue()) {
            this.B = AwemeLoadingDialog.show((Context) this, getString(R.string.__res_0x7f115dd2));
            SocialSettingsQueryApi socialSettingsQueryApi = C410710Fwo.LIZ;
            this.v = C410710Fwo.LIZ.request("hide_fans_count_sync_switch").subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS106S0100000_19(this, 34), new AConsumerS106S0100000_19(this, 35));
        }
    }

    public final void c4(int i, String str) {
        if (((HashMap) this.n).containsKey(str)) {
            ((HashMap) this.n).put(str, Integer.valueOf(i));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void Y3(AccountManagerActivity accountManagerActivity, View view) {
        String simpleName;
        accountManagerActivity.com_ss_android_ugc_aweme_account_business_accountmanager_AccountManagerActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(accountManagerActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.acc6.acc14", "com_ss_android_ugc_aweme_account_business_accountmanager_AccountManagerActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public final void a4(CommonItemView commonItemView, String str, String str2) {
        Lazy<ThirdAuthServiceManager> lazy = ThirdAuthServiceManager.LIZIZ;
        if (!C0VLX.LIZ().LIZ(str)) {
            commonItemView.setVisibility(8);
        } else {
            ((HashMap) this.n).put(str, -1);
        }
        commonItemView.setTag(R.id.bg__res_0x7f0a0e02, str2);
    }

    public final void X3(ArrayList<C802250VSi> arrayList, String str, CommonItemView commonItemView) {
        if (!CollectionUtils.isEmpty(arrayList)) {
            Iterator<C802250VSi> it = arrayList.iterator();
            while (it.hasNext()) {
                C802250VSi next = it.next();
                if (next != null && TextUtils.equals(next.LIZJ, str)) {
                    commonItemView.setRightText(next.LIZIZ);
                    commonItemView.setTag(next.LIZIZ);
                    c4(1, str);
                    return;
                }
            }
        }
        c4(0, str);
        commonItemView.setRightText(getString(R.string.__res_0x7f1162fc));
        commonItemView.setTag("");
    }

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        if (i == 10005) {
            if (i2 == -1) {
                DuxToast.showText(getBaseContext(), R.string.__res_0x7f110dfc);
            } else {
                DuxToast.showText(getBaseContext(), R.string.__res_0x7f110dcb);
            }
            dismissProgressDialog();
        } else {
            if (i == 1024) {
                if (i2 == -1) {
                    String str = this.p;
                    CommonItemView commonItemView = this.q;
                    this.s.LIZJ.LJFF(this.s.LIZIZ(str, this.f8380t), -1, null, new C0VSW(this, commonItemView, str));
                }
            } else if (i == 2048) {
                if (i2 == -1) {
                    String str2 = this.p;
                    CommonItemView commonItemView2 = this.q;
                    this.s.LIZJ.LJFF(this.s.LIZIZ(str2, this.f8380t), -1, null, new C0VSW(this, commonItemView2, str2));
                }
            } else if (i == 3072) {
                if (i2 == -1) {
                    String str3 = this.p;
                    CommonItemView commonItemView3 = this.q;
                    String stringExtra = intent.getStringExtra("ticket");
                    this.s.LIZJ.LJFF(this.s.LIZIZ(str3, this.f8380t), 2002, stringExtra, new C0VSW(this, commonItemView3, str3));
                }
            } else if (i == 10006) {
                dismissProgressDialog();
                if (i2 == -1 && !((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS113S0000000_19(2))).booleanValue() && (!AccountProxyService.userService().getCurUser().isSecret())) {
                    if (this.f.getVisibility() == 0) {
                        this.r.showAvatarCheck();
                    } else {
                        this.r.hideAvatarCheck();
                    }
                    if (this.g.getVisibility() == 0) {
                        this.r.showContentCheck();
                    } else {
                        this.r.hideContentCheck();
                    }
                    C0X1W.LIZJ(this.r);
                }
            } else if (i == 10007 && i2 == -1) {
                String string = getString(R.string.__res_0x7f118d07);
                CommonItemView commonItemView4 = this.e;
                this.s.LIZJ.LJFF(this.s.LIZIZ(string, this.f8380t), -1, null, new C0VSW(this, commonItemView4, string));
            }
            SceneContextTracker.pop(zPush);
        }
        Worker.postMain(new Runnable() { // from class: X.0VSh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C0VSY c0vsy = this.a.s;
                if (c0vsy != null) {
                    C800420VLh.LIZIZ().continueWithTask(new AContinuationS668S0100000_19(c0vsy, 0), Task.UI_THREAD_EXECUTOR);
                    this.a.dismissProgressDialog();
                }
            }
        }, 1000);
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:48:0x019e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d4(final java.lang.String r18, final com.bytedance.ies.dmt.ui.common.views.CommonItemView r19, java.lang.String r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.account.business.accountmanager.AccountManagerActivity.d4(java.lang.String, com.bytedance.ies.dmt.ui.common.views.CommonItemView, java.lang.String, int, int):void");
    }
}
