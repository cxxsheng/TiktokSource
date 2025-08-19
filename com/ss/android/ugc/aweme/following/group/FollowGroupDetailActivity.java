package com.ss.android.ugc.aweme.following.group;

import X.C0XE4;
import X.C0XL1;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C19460310y6;
import X.C2258008mF;
import X.C832270We6;
import X.C851050XKa;
import X.C985103mQ;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.AObjectS158S0100000_20;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.ui.DoubleCheckDialog;
import com.ss.android.ugc.aweme.following.group.adapter.FollowingGroupDetailAdapter;
import com.ss.android.ugc.aweme.following.group.viewModel.FollowingGroupDetailViewModel;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS493S0200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class FollowGroupDetailActivity extends C0XE4 implements View.OnClickListener {
    public Long d;
    public boolean g;
    public FollowingGroupDetailAdapter h;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 407));
    public String c = "";
    public String e = "";
    public String f = "";

    @Override // X.C0XE4
    public final int getDayBackgroundRes() {
        return R.color.BGPrimary;
    }

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d2a85;
    }

    @Override // X.C0XE4
    public final int getNightBackgroundRes() {
        return R.color.BGPrimary;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        return R.color.BGPrimary;
    }

    public final FollowingGroupDetailViewModel Z3() {
        return (FollowingGroupDetailViewModel) this.b.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        ImmersionBar.with(this).destroy();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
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
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        Long l;
        super.finish();
        if (Intrinsics.areEqual(Z3().a.LIZIZ, "custom") && this.g && (l = this.d) != null) {
            C985103mQ.LIZ.LJJ(new C0XL1(3, l.longValue(), this.e));
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.gr.FollowGroupDetailActivity", "com_ss_android_ugc_aweme_following_group_FollowGroupDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fol.gr.FollowGroupDetailActivity", "com_ss_android_ugc_aweme_following_group_FollowGroupDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void Y3() {
        a4("add_member");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(this, "//profile/following/group/select");
        smartRouteBuildRoute.withParam("enter_from", "follow_group_detail");
        smartRouteBuildRoute.withParam("previous_page", this.c);
        smartRouteBuildRoute.withParam("follow_group_type", Z3().a.LIZIZ);
        smartRouteBuildRoute.withParam("follow_group_name", Z3().a.LIZJ);
        smartRouteBuildRoute.withParam("group_id", this.d);
        smartRouteBuildRoute.withParam("sec_userid", this.f);
        smartRouteBuildRoute.open(521);
    }

    public final void a4(String str) {
        Map<Integer, String> map = C19460310y6.LIZ;
        C19460310y6.LJIIJJI("follow_group_detail", Z3().a.LIZ, str, Z3().a.LIZJ, Z3().a.LIZIZ);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            X3(this, view);
        } else {
            OperateMonitor.onClick(view, FollowGroupDetailActivity.class.getName());
            X3(this, view);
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
        Map<Integer, String> map = C19460310y6.LIZ;
        String str2 = this.c;
        if (str2 == null) {
            str2 = "";
        }
        C19460310y6.LJIIL("follow_group_detail", str2, str, Z3().a.LIZJ, Z3().a.LIZIZ, null, null, null);
    }

    public void com_ss_android_ugc_aweme_following_group_FollowGroupDetailActivity__onClick$___twin___(View view) {
        Integer numValueOf;
        if (view != null && (numValueOf = Integer.valueOf(view.getId())) != null) {
            if (numValueOf.intValue() == R.id.lf8) {
                finish();
                return;
            }
            if (numValueOf.intValue() == R.id.rku) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(C832270We6.LIZ(new ALambdaS904S0100000_20(this, 171)));
                arrayList.add(C832270We6.LIZ(new ALambdaS904S0100000_20(this, 172)));
                DoubleCheckDialog doubleCheckDialog = new DoubleCheckDialog(this);
                doubleCheckDialog.bindView(arrayList, new ALambdaS493S0200000_20(this, doubleCheckDialog, 55));
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(doubleCheckDialog);
                return;
            }
            if (numValueOf.intValue() != R.id.ced) {
                return;
            }
            Y3();
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String stringExtra;
        Long lValueOf;
        String stringExtra2;
        String stringExtra3;
        int iIntValue;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        String name = FollowGroupDetailActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        String stringExtra4 = getIntent().getStringExtra("follow_group_type");
        String str = "";
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        Intent intent = getIntent();
        if (intent != null) {
            stringExtra = intent.getStringExtra("enter_from");
        } else {
            stringExtra = null;
        }
        this.c = stringExtra;
        Intent intent2 = getIntent();
        if (intent2 != null) {
            lValueOf = Long.valueOf(intent2.getLongExtra("group_id", -1L));
        } else {
            lValueOf = null;
        }
        this.d = lValueOf;
        Z3().h = this.d;
        this.h = new FollowingGroupDetailAdapter(this, stringExtra4, this.d);
        Intent intent3 = getIntent();
        if (intent3 == null || (stringExtra2 = intent3.getStringExtra(MiPushMessage.KEY_TITLE)) == null) {
            stringExtra2 = "";
        }
        this.e = stringExtra2;
        Intent intent4 = getIntent();
        if (intent4 == null || (stringExtra3 = intent4.getStringExtra("sec_userid")) == null) {
            stringExtra3 = "";
        }
        this.f = stringExtra3;
        C851050XKa c851050XKa = Z3().a;
        String str2 = this.e;
        c851050XKa.getClass();
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c851050XKa.LIZJ = str2;
        C851050XKa c851050XKa2 = Z3().a;
        c851050XKa2.getClass();
        c851050XKa2.LIZIZ = stringExtra4;
        C851050XKa c851050XKa3 = Z3().a;
        String str3 = this.c;
        if (str3 == null) {
            str3 = "";
        }
        c851050XKa3.getClass();
        c851050XKa3.LIZ = str3;
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.status_bar);
        if (view_$_findCachedViewById != null && (layoutParams2 = view_$_findCachedViewById.getLayoutParams()) != null) {
            layoutParams2.height = StatusBarUtils.getStatusBarHeight(this);
        }
        TextView textView = (TextView) _$_findCachedViewById(R.id.tv_title);
        if (textView != null) {
            textView.setText(this.e);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.lf8), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.ced), this);
        String str4 = Z3().a.LIZIZ;
        if (Intrinsics.areEqual(str4, "system")) {
            ((ImageView) _$_findCachedViewById(R.id.rku)).setVisibility(8);
        } else if (Intrinsics.areEqual(str4, "custom")) {
            ImageView imageView = (ImageView) _$_findCachedViewById(R.id.rku);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
            imageView.setVisibility(0);
        }
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.spn);
        FollowingGroupDetailAdapter followingGroupDetailAdapter = this.h;
        if (followingGroupDetailAdapter == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            followingGroupDetailAdapter = null;
        }
        recyclerView.setAdapter(followingGroupDetailAdapter);
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(this));
        FollowingGroupDetailAdapter followingGroupDetailAdapter2 = this.h;
        if (followingGroupDetailAdapter2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            followingGroupDetailAdapter2 = null;
        }
        followingGroupDetailAdapter2.o = new InterfaceC1512505pI() { // from class: X.0XKj
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                if (this.a.Z3().c.LIZ) {
                    this.a.Z3().Yk1();
                }
            }
        };
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(this, new ACListenerS43S0100000_6(this, 467));
        DuxVacantView duxVacantView = new DuxVacantView(this, null, null, 14);
        duxVacantView.setPadding(0, 0, 0, DuxUnitExtensionKt.dp2px(56));
        duxVacantView.getStatusImageView().setScaleType(ImageView.ScaleType.CENTER_INSIDE);
        duxVacantView.setStatusImage(getDrawable(R.drawable.__res_0x7f083486));
        duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.SMALL);
        duxVacantView.disableAutoFitImageSize();
        duxVacantView.getTitleView().setTextSize(0, DuxUnitExtensionKt.dp2px(17.0f));
        String string = getString(R.string.__res_0x7f116f06);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        duxVacantView.setTitle(string);
        ViewExtensionsKt.makeGone(duxVacantView.getDescView());
        if (Intrinsics.areEqual(Z3().a.LIZIZ, "custom")) {
            DuxButton btnView = duxVacantView.getBtnView();
            btnView.setText(getString(R.string.__res_0x7f116ef4));
            ViewExtensionFunctionsKt.setMargin(btnView, 0, DuxUnitExtensionKt.dp2px(40), 0, 0);
            ViewGroup.LayoutParams layoutParams3 = btnView.getLayoutParams();
            layoutParams3.width = DuxUnitExtensionKt.dp2px(165);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(btnView, layoutParams3);
            duxVacantView.setOnGuideBtnClickListener(new ACListenerS40S0100000_2(this, 2209));
        } else {
            ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
        }
        ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusLIZIZ);
        builderCreateDefaultBuilder.setEmptyView(duxVacantView);
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        ViewGroup.LayoutParams layoutParams4 = _$_findCachedViewById(R.id.uje).getLayoutParams();
        if ((layoutParams4 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams4) != null) {
            int i2 = marginLayoutParams.topMargin;
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.status_bar);
            if (view_$_findCachedViewById2 != null && (layoutParams = view_$_findCachedViewById2.getLayoutParams()) != null) {
                i = layoutParams.height;
            } else {
                i = 0;
            }
            marginLayoutParams.topMargin = i2 + i;
            _$_findCachedViewById(R.id.uje).requestLayout();
        }
        Map<Integer, String> map = C19460310y6.LIZ;
        String str5 = this.c;
        String stringExtra5 = getIntent().getStringExtra("follow_group_type");
        String str6 = this.e;
        Integer numValueOf = Integer.valueOf(getIntent().getIntExtra("order", 0));
        Integer numValueOf2 = Integer.valueOf(getIntent().getIntExtra("user_num", 0));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        if (str5 == null) {
            str5 = "";
        }
        eventMapBuilderNewBuilder.appendParam("enter_from", str5);
        if (stringExtra5 == null) {
            stringExtra5 = "";
        }
        eventMapBuilderNewBuilder.appendParam("follow_group_type", stringExtra5);
        if (str6 != null) {
            str = str6;
        }
        eventMapBuilderNewBuilder.appendParam("follow_group_name", str);
        int iIntValue2 = -1;
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = -1;
        }
        eventMapBuilderNewBuilder.appendParam("order", iIntValue);
        if (numValueOf2 != null) {
            iIntValue2 = numValueOf2.intValue();
        }
        eventMapBuilderNewBuilder.appendParam("user_num", iIntValue2);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow_group_detail_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "com.ss.android.ugc.aweme.following.FollowRelationMobHelper", "logFollowGroupDetailShow", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "0");
        Z3().d.observe(this, new AObjectS158S0100000_20(this, 39));
        Z3().i.observe(this, new AObjectS158S0100000_20(this, 40));
        Z3().e.observe(this, new AObjectS158S0100000_20(this, 41));
        Z3().f.observe(this, new AObjectS158S0100000_20(this, 42));
        Z3().Zk1(this.d);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), FollowGroupDetailActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void X3(FollowGroupDetailActivity followGroupDetailActivity, View view) {
        String simpleName;
        followGroupDetailActivity.com_ss_android_ugc_aweme_following_group_FollowGroupDetailActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(followGroupDetailActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.gr.FollowGroupDetailActivity", "com_ss_android_ugc_aweme_following_group_FollowGroupDetailActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult("FollowGroupDetailActivity");
        }
        super.onActivityResult(i, i2, intent);
        if (i == 521) {
            Z3().Zk1(this.d);
        }
        SceneContextTracker.pop(zPush);
    }
}
