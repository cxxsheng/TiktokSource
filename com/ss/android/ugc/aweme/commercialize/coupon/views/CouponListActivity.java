package com.ss.android.ugc.aweme.commercialize.coupon.views;

import X.AbstractC1023460cdB;
import X.AbstractC1033500ctN;
import X.C0XH9;
import X.C0XNL;
import X.C1017930cUG;
import X.C1076440e0d;
import X.C1076460e0f;
import X.C1076470e0g;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1321800kON;
import X.C2249061Cth;
import X.C2258008mF;
import X.C413080G1n;
import X.InterfaceC1017920cUF;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS65S0100000_28;
import Y.AContinuationS676S0100000_28;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.commercialize.PoiCouponInputActivity;
import com.ss.android.ugc.aweme.commercialize.coupon.api.ConfirmerPermissionApi;
import com.ss.android.ugc.aweme.commercialize.coupon.model.WalletCouponInfo;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.discover.adapter.LoadMoreAdapter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.legoImp.task.backgroundstate.BackgroundStateDetectUtil;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.music.MusicServiceV2Impl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.qrcode.presenter.QrCodeImpl;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public class CouponListActivity extends AmeSSActivity implements C0XH9<WalletCouponInfo>, InterfaceC1017920cUF, View.OnClickListener {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f9140m = 0;
    public DmtTextView a;
    public DmtStatusView b;
    public RecyclerView c;
    public TextView d;
    public C1321800kON e;
    public C1076440e0d f;
    public LoadMoreAdapter g;
    public boolean h;
    public List<AbstractC1033500ctN> i = new ArrayList();
    public boolean j = true;
    public boolean k = false;
    public boolean l = false;

    @Override // com.ss.android.ugc.aweme.base.AmeActivity, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<WalletCouponInfo> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        if (!isViewValid()) {
            return;
        }
        this.g.LLLLJI(1);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        if (isTaskRoot()) {
            C2249061Cth.LIZLLL();
            C2249061Cth.LJFF.LJI(this, "aweme://main");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        if (getModel() == 0) {
            return false;
        }
        return ((AbstractC1023460cdB) getModel()).isHasMore();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C1321800kON c1321800kON = this.e;
        if (c1321800kON != null) {
            c1321800kON.unBindModel();
            unBindView();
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

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        C1321800kON c1321800kON = this.e;
        if (c1321800kON != null) {
            c1321800kON.sendRequest(4);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarColor(R.color.BGPrimary);
        immersionBarWith.autoStatusBarDarkModeEnable(true);
        immersionBarWith.init();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0XH9
    public final void showLoadEmpty() {
        if (!isViewValid()) {
            return;
        }
        this.b.showEmpty();
        Z3((C413080G1n) getModel());
    }

    @Override // X.C0XH9
    public final void showLoading() {
        if (isViewValid() && !this.b.hasLoadSuccess()) {
            this.b.showLoading();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com1.cou.vie3.CouponListActivity", "com_ss_android_ugc_aweme_commercialize_coupon_views_CouponListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.com1.cou.vie3.CouponListActivity", "com_ss_android_ugc_aweme_commercialize_coupon_views_CouponListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        this.g.LLLLJI(z ? 1 : 0);
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.b.showError();
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        if (!isViewValid()) {
            return;
        }
        this.g.LLLLJI(2);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            X3(this, view);
        } else {
            OperateMonitor.onClick(view, getClass().getName());
            X3(this, view);
        }
    }

    public static void Y3(Activity activity) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "card_bag");
        eventMapBuilderNewBuilder.appendParam("previous_page", "card_bag");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_im_seller", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.coupon.views.CouponListActivity", "com.ss.android.ugc.aweme.commercialize.coupon.views.CouponListActivity", "gotoPoiCouponInputActivity", "(Landroid/app/Activity;)V", ProfileManager.VERSION);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, new Intent(activity, (Class<?>) PoiCouponInputActivity.class));
    }

    public void com_ss_android_ugc_aweme_commercialize_coupon_views_CouponListActivity__onClick$___twin___(View view) {
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        int id = view.getId();
        if (id == R.id.bjt) {
            finish();
            return;
        }
        if (id != R.id.qr8) {
            return;
        }
        if (this.l) {
            if (this.k) {
                VerifyCouponDialog.show(this);
                return;
            } else {
                Y3(this);
                return;
            }
        }
        if (!this.k) {
            return;
        }
        QrCodeImpl.LJIIJJI().openQRCodeScanActivity(this, false, 3);
    }

    public final void Z3(C413080G1n c413080G1n) {
        int i = 0;
        this.l = false;
        if (c413080G1n != null && c413080G1n.e) {
            if (!this.h) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "card_bag");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("show_im_seller", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commercialize.coupon.views.CouponListActivity", "com.ss.android.ugc.aweme.commercialize.coupon.views.CouponListActivity", "showMerchant", "(Lcom/ss/android/ugc/aweme/commercialize/coupon/presenter/CouponListModel;)V", "0");
                this.h = true;
            }
            this.l = true;
        }
        TextView textView = this.d;
        if (textView != null) {
            if (!this.l && !this.k) {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    /* JADX WARN: Type inference failed for: r2v4, types: [X.0kON, X.1CmQ] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d0110);
        this.b = (DmtStatusView) findViewById(R.id.uje);
        this.a = (DmtTextView) findViewById(R.id._0ok_res_0x7f0aadb0);
        this.c = (RecyclerView) findViewById(R.id.cj);
        this.d = (TextView) findViewById(R.id.qr8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.bjt), this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.qr8), this);
        String str = (String) LiveOuterService.LLLLLLIL().getLive().getLiveSettingValue("coupon_list_to_h5", "");
        if (!TextUtils.isEmpty(str)) {
            SmartRouter.buildRoute(this, str).open();
            finish();
            return;
        }
        MusicServiceV2Impl.LIZJ().LJFF();
        if (getIntent() != null && getIntent().hasExtra("is_coupon_valid")) {
            this.j = getIntent().getBooleanExtra("is_coupon_valid", true);
        }
        if (this.j) {
            i = R.string.__res_0x7f111f78;
        } else {
            i = R.string.__res_0x7f114f08;
        }
        this.a.setText(i);
        DmtDefaultStatus dmtDefaultStatusLIZIZ = C2258008mF.LIZIZ(this, new ACListenerS65S0100000_28(this, 2));
        DmtDefaultView dmtDefaultView = new DmtDefaultView(this, null);
        dmtDefaultView.setSupportDelayVisible(true);
        dmtDefaultView.setStatus(dmtDefaultStatusLIZIZ);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        if (this.j) {
            View viewInflate = LayoutInflater.from(this).inflate(R.layout.__res_0x7f0d4470, (ViewGroup) null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.container), new ACListenerS40S0100000_2(this, 17));
            builderCreateDefaultBuilder.setEmptyView(viewInflate);
        } else {
            builderCreateDefaultBuilder.LIZ(R.string.__res_0x7f111f85);
        }
        builderCreateDefaultBuilder.setErrorView(dmtDefaultView);
        this.b.setBuilder(builderCreateDefaultBuilder);
        this.b.setUseScreenHeight(getResources().getDimensionPixelSize(R.dimen.__res_0x7f070a68));
        this.c.setLayoutManager(new WrapLinearLayoutManager(this, 1));
        C1076440e0d c1076440e0d = new C1076440e0d(this.i, this.j);
        this.f = c1076440e0d;
        LoadMoreAdapter loadMoreAdapterLLLLIL = LoadMoreAdapter.LLLLIL(c1076440e0d, null);
        this.g = loadMoreAdapterLLLLIL;
        this.c.setAdapter(loadMoreAdapterLLLLIL);
        RecyclerView recyclerView = this.c;
        recyclerView.setOnFlingListener(new C1017930cUG(recyclerView, this));
        ?? r2 = new BaseListPresenter<C413080G1n>() { // from class: X.0kON
        };
        this.e = r2;
        r2.bindModel(new C413080G1n(this.j));
        LJJ(this);
        ConfirmerPermissionApi.LIZ().continueWith(new AContinuationS676S0100000_28(this, 0), Task.UI_THREAD_EXECUTOR);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<WalletCouponInfo> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        List<AbstractC1033500ctN> list2 = C1076470e0g.LIZ(list, z, this.j);
        this.i = list2;
        C1076440e0d c1076440e0d = this.f;
        c1076440e0d.getClass();
        Intrinsics.checkNotNullParameter(list2, "list");
        c1076440e0d.a = list2;
        c1076440e0d.notifyDataSetChanged();
        this.g.LLLLJI(0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C0XH9
    public final void onRefreshResult(List<WalletCouponInfo> list, boolean z) {
        if (!isViewValid()) {
            return;
        }
        this.b.reset(true);
        this.g.LLLLJI(0);
        List<AbstractC1033500ctN> list2 = C1076470e0g.LIZ(list, z, this.j);
        this.i = list2;
        C1076440e0d c1076440e0d = this.f;
        c1076440e0d.getClass();
        Intrinsics.checkNotNullParameter(list2, "list");
        c1076440e0d.a = list2;
        c1076440e0d.notifyDataSetChanged();
        Z3((C413080G1n) getModel());
    }

    public static void X3(CouponListActivity couponListActivity, View view) {
        String simpleName;
        couponListActivity.com_ss_android_ugc_aweme_commercialize_coupon_views_CouponListActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(couponListActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.cou.vie3.CouponListActivity", "com_ss_android_ugc_aweme_commercialize_coupon_views_CouponListActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "activity");
        if (BackgroundStateDetectUtil.INSTANCE.isInit()) {
            BackgroundStateDetectUtil.callOnActivityResult(getClass().getSimpleName());
        }
        super.onActivityResult(i, i2, intent);
        int i3 = -1;
        if (i2 == -1) {
            int intExtra = intent.getIntExtra("coupon_list_position", -1);
            List<AbstractC1033500ctN> list = this.i;
            if (list != null && !list.isEmpty() && intExtra > 0) {
                AbstractC1033500ctN abstractC1033500ctN = this.i.get(intExtra);
                if (abstractC1033500ctN instanceof C1076460e0f) {
                    C1076460e0f c1076460e0f = (C1076460e0f) abstractC1033500ctN;
                    String couponId = c1076460e0f.LIZ.getCouponId();
                    String merchantId = String.valueOf(c1076460e0f.LIZ.getMerchantId());
                    if (this.f != null && getModel() != 0) {
                        boolean zIsHasMore = ((AbstractC1023460cdB) getModel()).isHasMore();
                        C413080G1n c413080G1n = (C413080G1n) getModel();
                        if (c413080G1n.a != null && !TextUtils.isEmpty(couponId) && !TextUtils.isEmpty(merchantId)) {
                            List<WalletCouponInfo> list2 = c413080G1n.a;
                            Intrinsics.checkNotNullParameter(merchantId, "merchantId");
                            Intrinsics.checkNotNullParameter(couponId, "couponId");
                            Intrinsics.checkNotNullParameter(list2, "list");
                            Iterator it = ((ArrayList) list2).iterator();
                            int i4 = 0;
                            while (true) {
                                if (!it.hasNext()) {
                                    break;
                                }
                                WalletCouponInfo walletCouponInfo = (WalletCouponInfo) it.next();
                                if ((walletCouponInfo instanceof WalletCouponInfo) && Intrinsics.areEqual(String.valueOf(walletCouponInfo.getMerchantId()), merchantId) && Intrinsics.areEqual(walletCouponInfo.getCouponId(), couponId)) {
                                    i3 = i4;
                                    break;
                                }
                                i4++;
                            }
                            ((ArrayList) c413080G1n.a).remove(i3);
                        }
                        onRefreshResult(((C413080G1n) getModel()).a, zIsHasMore);
                    }
                }
            }
        }
        SceneContextTracker.pop(zPush);
    }
}
