package com.ss.android.ugc.aweme.notification;

import X.C0XH9;
import X.C0XNL;
import X.C1066870dlC;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1286504tw;
import X.C1325810kUq;
import X.C1325830kUs;
import X.C1325860kUv;
import X.C1325900kUz;
import X.C1334180kiL;
import X.C1363380lTR;
import X.C157R;
import X.C1745020vOz;
import X.C1849320y7D;
import X.C1857550yKU;
import X.C1866710yZG;
import X.C1HGI;
import X.InterfaceC1512505pI;
import X.InterfaceC817150Vuo;
import Y.ACListenerS40S0100000_2;
import Y.ACallableS8S0010000_9;
import Y.AObjectS463S0200000_28;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.dmt.ui.titlebar.TextTitleBar;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.im.platform.PlatformAbility;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.activity.AmeSSActivity;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.message.model.UrgeListResponse;
import com.ss.android.ugc.aweme.message.model.UrgeUserStruct;
import com.ss.android.ugc.aweme.notice.api.bean.NotificationIndicator;
import com.ss.android.ugc.aweme.notification.UrgeDetailActivity;
import com.ss.android.ugc.aweme.notification.model.UrgeModel;
import com.ss.android.ugc.aweme.notification.view.FixedLinearlayoutManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.UrgeStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes22.dex */
public class UrgeDetailActivity extends AmeSSActivity implements C0XH9<UrgeUserStruct>, InterfaceC1512505pI, WeakHandler.IHandler, View.OnClickListener {
    public String a = "";
    public RecyclerView b;
    public C1066870dlC c;
    public C1325860kUv d;
    public TextTitleBar e;
    public DmtTextView f;
    public DmtStatusView g;
    public DmtButton h;
    public DmtButton i;
    public View j;
    public C1325830kUs k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f11450m;
    public boolean n;
    public final WeakHandler o;
    public View p;
    public boolean q;

    @Override // X.C0XH9
    public final void onLoadLatestResult(List<UrgeUserStruct> list, boolean z) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestError(Exception exc) {
    }

    @Override // X.C0XH9
    public final void showLoadLatestLoading() {
    }

    @Override // X.C0XH9
    public final void showLoading() {
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        this.c.showLoadMoreLoading();
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        PlatformAbility.LIZIZ.getLegacy().onFinish(this);
    }

    public UrgeDetailActivity() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "UrgeDetailActivity_<init>_mHandler");
        this.o = weakHandler;
        this.q = false;
    }

    public final void c4() {
        int iLIZ = C157R.LIZ("UrgeDetailActivity#refreshNoticeUnReadCount");
        if (iLIZ > 0) {
            this.f.setText(C1325900kUz.LIZ(iLIZ));
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(8);
        }
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C1325860kUv c1325860kUv = this.d;
        if (c1325860kUv != null) {
            c1325860kUv.sendRequest(4, Integer.valueOf(this.f11450m));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C1325860kUv c1325860kUv = this.d;
        if (c1325860kUv != null) {
            c1325860kUv.unBindView();
        }
        WeakHandler weakHandler = this.o;
        if (weakHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(weakHandler, null);
        }
        EventBusWrapper.unregister(this);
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

    public final void a4() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        String strLJJ = platformAbility.getLegacy().LJJ();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(platformAbility.getLegacy().LJIILJJIL(), "urge_update");
        C1866710yZG.LJFF(strLJJ, c1849320y7D.builder());
    }

    public final void h4() {
        UrgeStruct urgeDetail;
        User userLIZ = C1857550yKU.LIZ();
        if (userLIZ != null && (urgeDetail = userLIZ.getUrgeDetail()) != null) {
            if (urgeDetail.getBlockUrgeSetting() == 0) {
                TextTitleBar textTitleBar = this.e;
                if (textTitleBar != null) {
                    textTitleBar.setEndText(R.string.__res_0x7f11b58e);
                }
                this.n = false;
                return;
            }
            TextTitleBar textTitleBar2 = this.e;
            if (textTitleBar2 != null) {
                textTitleBar2.setEndText(R.string.__res_0x7f11b5a0);
            }
            this.n = true;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.no.UrgeDetailActivity", "com_ss_android_ugc_aweme_notification_UrgeDetailActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.no.UrgeDetailActivity", "com_ss_android_ugc_aweme_notification_UrgeDetailActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        if (this.c.isShowFooter()) {
            this.c.setShowFooter(false);
            this.c.notifyDataSetChanged();
            this.c.LLLLLLLLLL();
        }
        List<T> list = this.c.mItems;
        if (list == 0 || list.size() == 0) {
            this.g.showEmpty();
        }
    }

    public final void onRefresh() {
        if (PlatformAbility.LIZIZ.getNetwork().LJIIJJI(this)) {
            List<T> list = this.c.mItems;
            if (list == 0 || list.size() == 0) {
                this.g.showLoading();
                C1334180kiL c1334180kiL = this.c.C;
                if (c1334180kiL != null) {
                    UIUtils.setViewVisibility(c1334180kiL.itemView, 4);
                }
            }
            sendRequest(1, Integer.valueOf(this.f11450m));
            return;
        }
        List<T> list2 = this.c.mItems;
        if (list2 != 0 && list2.size() != 0) {
            return;
        }
        Worker.postMain(new Runnable() { // from class: X.0kUr
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.isViewValid()) {
                    return;
                }
                this.a.g.showError();
                C1334180kiL c1334180kiL2 = this.a.c.C;
                if (c1334180kiL2 != null) {
                    UIUtils.setViewVisibility(c1334180kiL2.itemView, 4);
                }
                C1745020vOz.LIZ(R.string.network_unavailable, this.a);
            }
        }, 100);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onNotificationIndicatorEvent(NotificationIndicator notificationIndicator) {
        c4();
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        this.c.LLLLLLZZ();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public void onEvent(C1286504tw c1286504tw) {
        this.f11450m = 1;
        this.c.setShowFooter(true);
        loadMore();
    }

    public void com_ss_android_ugc_aweme_notification_UrgeDetailActivity__onClick$___twin___(View view) {
        PlatformAbility.LIZIZ.getPlugin().LIZJ(IExternalService.class, "urgeDetailActivity.onClick", new C1325810kUq(this, view.getId()));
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

    public final void Y3(boolean z) {
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootWay("urge_update");
        builder.previousPage("urge_update");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        builder.defaultTab(platformAbility.getAvTools().LJJJJIZL());
        builder.reshootConfig(new ReshootConfig(true, Boolean.TRUE, z));
        platformAbility.getPlugin().LIZJ(IExternalService.class, "urgeDetailActivity.jumpToLive", new AObjectS463S0200000_28(this, builder, 0));
        a4();
    }

    public final void Z3(boolean z) {
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootWay("urge_update");
        builder.reshootConfig(new ReshootConfig(true, Boolean.TRUE, z));
        PlatformAbility.LIZIZ.getPlugin().LIZJ(IExternalService.class, "urgeDetailActivity.jumpToRecording", new AObjectS463S0200000_28(this, builder, 1));
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        if (this.c.isShowFooter()) {
            this.c.setShowFooter(false);
            this.c.notifyDataSetChanged();
        }
        List<T> list = this.c.mItems;
        if (list == 0 || list.size() == 0) {
            this.g.showError();
        }
    }

    public final boolean d4(List<UrgeUserStruct> list) {
        C1334180kiL c1334180kiL;
        if (!Lists.isEmpty(list) && list.size() < 5000 && this.f11450m == 0 && this.d.mModel.getData() != null && ((UrgeListResponse) this.d.mModel.getData()).LJJLIIIJLJLI() == 1) {
            UrgeUserStruct urgeUserStruct = new UrgeUserStruct();
            urgeUserStruct.isDividerType = true;
            list.add(urgeUserStruct);
            C1066870dlC c1066870dlC = this.c;
            if (c1066870dlC != null && (c1334180kiL = c1066870dlC.C) != null) {
                UIUtils.setViewVisibility(c1334180kiL.itemView, 4);
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        String str;
        Object obj = message.obj;
        if (obj instanceof Exception) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
            Object obj2 = message.obj;
            if (obj2 instanceof ApiServerException) {
                C1745020vOz.LIZJ(this, ((ApiServerException) obj2).getErrorMsg(), 12);
                return;
            }
            return;
        }
        if (obj instanceof BaseResponse) {
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse.status_code == 0) {
                boolean z = !this.n;
                this.n = z;
                if (z) {
                    C1745020vOz.LIZLLL(this, R.string.__res_0x7f11b5a2);
                } else {
                    C1745020vOz.LIZLLL(this, R.string.__res_0x7f11b5a3);
                }
                User userLIZ = C1857550yKU.LIZ();
                if (userLIZ != null && userLIZ.getUrgeDetail() != null) {
                    userLIZ.getUrgeDetail().setBlockUrgeSetting(this.n ? 1 : 0);
                    h4();
                }
                if (this.n) {
                    str = "urge_update_alert_cancel";
                } else {
                    str = "urge_update_alert_turnon";
                }
                PlatformAbility.LIZIZ.getMobEvent().LJIJJLI(str, new Bundle());
                return;
            }
            if (TextUtils.isEmpty(baseResponse.status_msg)) {
                return;
            }
            C1745020vOz.LIZJ(this, baseResponse.status_msg, 12);
        }
    }

    /* JADX WARN: Type inference failed for: r1v13, types: [X.0kUv, X.1CmQ] */
    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d04e1);
        View viewFindViewById = findViewById(R.id.status_bar);
        this.p = viewFindViewById;
        viewFindViewById.getLayoutParams().height = StatusBarUtils.getStatusBarHeight(this);
        String stringExtra = getIntent().getStringExtra("enter_from");
        this.a = stringExtra;
        if (TextUtils.isEmpty(stringExtra)) {
            this.a = "message";
        }
        int intExtra = getIntent().getIntExtra("unRead_message_count", -1);
        this.l = intExtra;
        if (intExtra == 0) {
            this.f11450m = 1;
        }
        this.j = findViewById(R.id.b5__res_0x7f0a1202);
        this.i = (DmtButton) findViewById(R.id.cim);
        this.h = (DmtButton) findViewById(R.id.cme);
        this.g = (DmtStatusView) findViewById(R.id.uje);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getProfile().LJJIII();
        String string = "求更新";
        builder.LJFF(getString(R.string.__res_0x7f114c81, "求更新"));
        platformAbility.getProfile().LJJIII();
        builder.LIZJ(getString(R.string.__res_0x7f114c80, "求更新"));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView dmtStatusView = this.g;
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3276));
        dmtStatusView.setBuilder(builderCreateDefaultBuilder);
        this.b = (RecyclerView) findViewById(R.id.sed);
        this.e = (TextTitleBar) findViewById(R.id.title_bar);
        platformAbility.getProfile().LJJIII();
        TextTitleBar textTitleBar = this.e;
        if (TextUtils.isEmpty("求更新")) {
            string = getResources().getString(R.string.__res_0x7f114be1);
        }
        textTitleBar.setTitle(string);
        this.e.setEndTextSize(1, 15.0f);
        this.e.setEndTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
        this.e.getBackBtn().setContentDescription(getString(R.string.__res_0x7f1108d8));
        this.e.setOnTitleBarClickListener(new InterfaceC817150Vuo() { // from class: X.0kUt
            @Override // X.InterfaceC817150Vuo
            public final void onBackClick(View view) {
                this.a.finish();
            }

            @Override // X.InterfaceC817150Vuo
            public final void onEndBtnClick(View view) {
                UrgeDetailActivity urgeDetailActivity = this.a;
                C1008460cEz.LIZIZ().LIZ(urgeDetailActivity.o, new ACallableS8S0010000_9(urgeDetailActivity.n, 1), 1);
            }
        });
        this.j.setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.i, this);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, this);
        this.f = (DmtTextView) findViewById(R.id.opv);
        this.b.addOnScrollListener(new C1363380lTR(this));
        ((SimpleItemAnimator) this.b.getItemAnimator()).setSupportsChangeAnimations(false);
        this.b.setLayoutManager(new FixedLinearlayoutManager(this));
        ?? r1 = new BaseListPresenter<UrgeModel>() { // from class: X.0kUv
        };
        this.d = r1;
        r1.bindModel(new UrgeModel());
        LJJ(this);
        C1066870dlC c1066870dlC = new C1066870dlC(this, this.a);
        this.c = c1066870dlC;
        c1066870dlC.o = this;
        c1066870dlC.setShowFooter(false);
        this.c.LLLLLLLLLL();
        C1325830kUs c1325830kUs = new C1325830kUs(this, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(this), R.layout.__res_0x7f0d052d, this.b, false));
        this.k = c1325830kUs;
        this.c.LLLZ(c1325830kUs.itemView);
        this.b.setAdapter(this.c);
        this.g.showLoading();
        EventBusWrapper.register(this);
        h4();
        onRefresh();
        User userLIZ = C1857550yKU.LIZ();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(platformAbility.getLegacy().LJJJJLI(), userLIZ.getUid());
        c1849320y7D.LJJIFFI("previous_page", this.a);
        C1866710yZG.LJFF("enter_urge_update_page", c1849320y7D.builder());
        c4();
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
    public final void onLoadMoreResult(List<UrgeUserStruct> list, boolean z) {
        AppCompatTextView appCompatTextView;
        if (list != null && !list.isEmpty() && z) {
            this.c.resetLoadMoreState();
        } else {
            if (!d4(list)) {
                this.c.LLLLLLLLLL();
            }
            if (Lists.notEmpty(list) && list.size() >= 5000 && (appCompatTextView = this.c.D) != null) {
                appCompatTextView.setText(R.string.__res_0x7f11b59a);
            }
        }
        this.c.LLLLZI(list);
    }

    public static void X3(UrgeDetailActivity urgeDetailActivity, View view) {
        String simpleName;
        urgeDetailActivity.com_ss_android_ugc_aweme_notification_UrgeDetailActivity__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(urgeDetailActivity.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.UrgeDetailActivity", "com_ss_android_ugc_aweme_notification_UrgeDetailActivity_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<UrgeUserStruct> list, boolean z) throws Resources.NotFoundException {
        String string;
        this.c.setShowFooter(true);
        if (!z) {
            if (!d4(list)) {
                this.c.LLLLLLLLLL();
            }
        } else {
            this.c.resetLoadMoreState();
        }
        this.c.setData(list);
        this.g.reset();
        List<T> list2 = this.c.mItems;
        if (list2 == 0) {
            return;
        }
        if (list2.size() <= 7) {
            this.c.setShowFooter(false);
        } else {
            this.c.setShowFooter(true);
        }
        if (this.c.mItems.size() > 0) {
            C1325830kUs c1325830kUs = this.k;
            c1325830kUs.getClass();
            UrgeStruct urgeDetail = C1857550yKU.LIZ().getUrgeDetail();
            if (urgeDetail != null) {
                long latestAwemeTime = urgeDetail.getLatestAwemeTime();
                long latestRoomTime = urgeDetail.getLatestRoomTime();
                if (latestAwemeTime > 0) {
                    c1325830kUs.itemView.setVisibility(0);
                    c1325830kUs.b.setVisibility(0);
                    c1325830kUs.b.setText(c1325830kUs.d.getResources().getString(R.string.__res_0x7f11b596, PlatformAbility.LIZIZ.getLegacy().LJJIFFI(c1325830kUs.itemView.getContext(), latestAwemeTime * 1000)));
                }
                if (latestRoomTime > 0) {
                    c1325830kUs.itemView.setVisibility(0);
                    c1325830kUs.c.setVisibility(0);
                    c1325830kUs.c.setText(c1325830kUs.d.getResources().getString(R.string.__res_0x7f11b597, PlatformAbility.LIZIZ.getLegacy().LJJIFFI(c1325830kUs.itemView.getContext(), latestRoomTime * 1000)));
                }
            }
            UrgeDetailActivity urgeDetailActivity = c1325830kUs.d;
            if (urgeDetailActivity.f11450m == 0 && urgeDetailActivity.l > 0) {
                c1325830kUs.itemView.setVisibility(0);
                c1325830kUs.a.setVisibility(0);
                c1325830kUs.a.setText(c1325830kUs.d.getResources().getString(R.string.__res_0x7f11b59e, C1HGI.LIZ(c1325830kUs.d.l)));
            }
            C1325830kUs c1325830kUs2 = this.k;
            UrgeListResponse urgeListResponse = (UrgeListResponse) c1325830kUs2.d.d.mModel.getData();
            if (urgeListResponse != null && urgeListResponse.getTotal() > 0) {
                c1325830kUs2.itemView.setVisibility(0);
                c1325830kUs2.a.setVisibility(0);
                String strLIZ = C1HGI.LIZ(urgeListResponse.getTotal());
                UrgeDetailActivity urgeDetailActivity2 = c1325830kUs2.d;
                if (urgeDetailActivity2.f11450m == 0) {
                    string = urgeDetailActivity2.getResources().getString(R.string.__res_0x7f11b59e, strLIZ);
                } else {
                    Resources resources = urgeDetailActivity2.getResources();
                    PlatformAbility.LIZIZ.getProfile().LJJIII();
                    string = resources.getString(R.string.__res_0x7f11b59d, strLIZ, "求更新");
                }
                c1325830kUs2.a.setText(string);
            }
        }
    }
}
