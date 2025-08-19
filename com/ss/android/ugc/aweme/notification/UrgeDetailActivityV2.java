package com.ss.android.ugc.aweme.notification;

import X.C0XH9;
import X.C0XNL;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1325480kUJ;
import X.C1325490kUK;
import X.C1363380lTR;
import X.C1745020vOz;
import X.C1849320y7D;
import X.C1857550yKU;
import X.C1866710yZG;
import X.InterfaceC1512505pI;
import X.InterfaceC809380ViH;
import Y.ACListenerS40S0100000_2;
import Y.ASListenerS18S0100000_28;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.dux.titlebar.DuxNormalTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtButton;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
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
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.message.model.GiftStatisticsStruct;
import com.ss.android.ugc.aweme.message.model.UrgeUserStruct;
import com.ss.android.ugc.aweme.notification.UrgeDetailActivityV2;
import com.ss.android.ugc.aweme.notification.UrgeDetailMenuBottomSheet;
import com.ss.android.ugc.aweme.notification.adapter.UrgeAdapterV2;
import com.ss.android.ugc.aweme.notification.api.UrgeApiV2;
import com.ss.android.ugc.aweme.notification.model.UrgeModelV2;
import com.ss.android.ugc.aweme.notification.view.FixedLinearlayoutManager;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.model.UrgeStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.LiveParams;
import com.ss.android.ugc.aweme.services.external.ui.RecordConfig;
import com.ss.android.ugc.aweme.services.external.ui.ReshootConfig;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS203S0101000_28;
import kotlin.jvm.internal.ALambdaS604S0200000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes22.dex */
public final class UrgeDetailActivityV2 extends AmeSSActivity implements C0XH9<UrgeUserStruct>, View.OnClickListener, InterfaceC1512505pI, WeakHandler.IHandler {
    public String a = "";
    public boolean b;
    public RecyclerView c;
    public UrgeAdapterV2 d;
    public C1325480kUJ e;
    public DuxNormalTitleBar f;
    public DmtStatusView g;
    public DmtButton h;
    public C1325490kUK i;
    public final WeakHandler j;
    public boolean k;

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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        PlatformAbility.LIZIZ.getLegacy().onFinish(this);
    }

    @Override // X.C0XH9
    public final void showLoadMoreLoading() {
        UrgeAdapterV2 urgeAdapterV2 = this.d;
        if (urgeAdapterV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            urgeAdapterV2 = null;
        }
        urgeAdapterV2.showLoadMoreLoading();
    }

    public UrgeDetailActivityV2() {
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "UrgeDetailActivityV2_<init>_myHandler");
        this.j = weakHandler;
    }

    public static boolean Y3() {
        UrgeStruct urgeDetail;
        User userLIZ = C1857550yKU.LIZ();
        if (userLIZ == null || (urgeDetail = userLIZ.getUrgeDetail()) == null || urgeDetail.getBlockUrgeSetting() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1512505pI
    public final void loadMore() {
        C1325480kUJ c1325480kUJ = this.e;
        if (c1325480kUJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1325480kUJ = null;
        }
        c1325480kUJ.sendRequest(4);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        C1325480kUJ c1325480kUJ = this.e;
        if (c1325480kUJ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1325480kUJ = null;
        }
        c1325480kUJ.unBindView();
        QmiHandler.removeCallbacksAndMessages2(this.j, null);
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

    public final void c4() {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        String strLJJ = platformAbility.getLegacy().LJJ();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(platformAbility.getLegacy().LJIILJJIL(), "urge_update");
        C1866710yZG.LJFF(strLJJ, c1849320y7D.builder());
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.no.UrgeDetailActivityV2", "com_ss_android_ugc_aweme_notification_UrgeDetailActivityV2_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.no.UrgeDetailActivityV2", "com_ss_android_ugc_aweme_notification_UrgeDetailActivityV2_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final void onRefresh() {
        UrgeAdapterV2 urgeAdapterV2 = null;
        C1325480kUJ c1325480kUJ = null;
        if (PlatformAbility.LIZIZ.getNetwork().LJIIJJI(this)) {
            UrgeAdapterV2 urgeAdapterV22 = this.d;
            if (urgeAdapterV22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                urgeAdapterV22 = null;
            }
            if (urgeAdapterV22.LLLZIIL() == 0) {
                DmtStatusView dmtStatusView = this.g;
                if (dmtStatusView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView = null;
                }
                dmtStatusView.showLoading();
            }
            C1325480kUJ c1325480kUJ2 = this.e;
            if (c1325480kUJ2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                c1325480kUJ = c1325480kUJ2;
            }
            c1325480kUJ.sendRequest(1);
            return;
        }
        UrgeAdapterV2 urgeAdapterV23 = this.d;
        if (urgeAdapterV23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
        } else {
            urgeAdapterV2 = urgeAdapterV23;
        }
        if (urgeAdapterV2.LLLZIIL() != 0) {
            return;
        }
        Worker.postMain(new Runnable() { // from class: X.0kUj
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!this.a.isViewValid()) {
                    return;
                }
                DmtStatusView dmtStatusView2 = this.a.g;
                if (dmtStatusView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("statusView");
                    dmtStatusView2 = null;
                }
                dmtStatusView2.showError();
                C1745020vOz.LIZIZ(this.a, R.string.network_unavailable, 0, 12);
            }
        }, 100);
    }

    @Override // X.C0XH9
    public final void showLoadEmpty() {
        Integer numValueOf;
        loadMore();
        if (!this.b) {
            C1325480kUJ c1325480kUJ = this.e;
            C1325480kUJ c1325480kUJ2 = null;
            if (c1325480kUJ == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                c1325480kUJ = null;
            }
            GiftStatisticsStruct giftStatisticsStructLIZJ = c1325480kUJ.LJJJJZI().LIZJ();
            if (giftStatisticsStructLIZJ != null) {
                numValueOf = Integer.valueOf(giftStatisticsStructLIZJ.LIZ());
            } else {
                numValueOf = null;
            }
            String strValueOf = String.valueOf(numValueOf);
            C1325480kUJ c1325480kUJ3 = this.e;
            if (c1325480kUJ3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                c1325480kUJ2 = c1325480kUJ3;
            }
            d4(strValueOf, String.valueOf(c1325480kUJ2.LJJJJZI().LJI()));
            this.b = true;
        }
    }

    public void com_ss_android_ugc_aweme_notification_UrgeDetailActivityV2__onClick$___twin___(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        PlatformAbility.LIZIZ.getPlugin().LIZJ(IExternalService.class, "urgeDetailActivityV2.onClick", new ALambdaS203S0101000_28(v.getId(), this, 3));
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void onAttachFragment(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.onAttachFragment(fragment);
        if (fragment instanceof UrgeDetailMenuBottomSheet) {
            ((UrgeDetailMenuBottomSheet) fragment).setInfoHost(new InterfaceC809380ViH() { // from class: X.0kUm
                public final WeakHandler LIZ;

                @Override // X.InterfaceC809380ViH
                public final void LIZ() {
                }

                @Override // X.InterfaceC809380ViH
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC809380ViH
                public final WeakHandler LIZJ() {
                    return this.LIZ;
                }

                @Override // X.InterfaceC809380ViH
                public final boolean LIZLLL() {
                    this.LIZIZ.getClass();
                    return UrgeDetailActivityV2.Y3();
                }

                {
                    this.LIZ = this.LIZIZ.j;
                }
            });
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            X3(this, view);
        } else {
            OperateMonitor.onClick(view, UrgeDetailActivityV2.class.getName());
            X3(this, view);
        }
    }

    public final void a4(boolean z) {
        RecordConfig.Builder builder = new RecordConfig.Builder();
        builder.shootWay("urge_update");
        builder.reshootConfig(new ReshootConfig(true, Boolean.TRUE, z));
        PlatformAbility.LIZIZ.getPlugin().LIZJ(IExternalService.class, "UrgeDetailActivityV2.jumpToRecording", new ALambdaS604S0200000_28(this, builder, 5));
    }

    @Override // X.C0XH9
    public final void showLoadMoreError(Exception exc) {
        UrgeAdapterV2 urgeAdapterV2 = this.d;
        DmtStatusView dmtStatusView = null;
        UrgeAdapterV2 urgeAdapterV22 = null;
        if (urgeAdapterV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            urgeAdapterV2 = null;
        }
        if (urgeAdapterV2.LLLZIIL() > 0) {
            UrgeAdapterV2 urgeAdapterV23 = this.d;
            if (urgeAdapterV23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
            } else {
                urgeAdapterV22 = urgeAdapterV23;
            }
            urgeAdapterV22.LLLLLLZZ();
            return;
        }
        DmtStatusView dmtStatusView2 = this.g;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView2;
        }
        dmtStatusView.showError();
    }

    public final void Z3(boolean z) throws JSONException {
        RecordConfig.Builder builder = new RecordConfig.Builder();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("previous_page", "urge_update");
        jSONObject.put("is_from_urge_update", 1);
        jSONObject.put("enter_from", "urge_page");
        LiveParams liveParams = new LiveParams(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), null, null, "", Boolean.FALSE);
        builder.shootWay("urge_update");
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        builder.defaultTab(platformAbility.getAvTools().LJJJJIZL());
        builder.liveParams(liveParams);
        builder.reshootConfig(new ReshootConfig(true, Boolean.TRUE, z));
        platformAbility.getPlugin().LIZJ(IExternalService.class, "UrgeDetailActivityV2.jumpToLive", new ALambdaS604S0200000_28(this, builder, 4));
        c4();
    }

    @Override // X.C0XH9
    public final void showLoadError(Exception exc) {
        UrgeAdapterV2 urgeAdapterV2 = this.d;
        DmtStatusView dmtStatusView = null;
        if (urgeAdapterV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            urgeAdapterV2 = null;
        }
        if (urgeAdapterV2.isShowFooter()) {
            UrgeAdapterV2 urgeAdapterV22 = this.d;
            if (urgeAdapterV22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                urgeAdapterV22 = null;
            }
            urgeAdapterV22.setShowFooter(false);
            UrgeAdapterV2 urgeAdapterV23 = this.d;
            if (urgeAdapterV23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                urgeAdapterV23 = null;
            }
            urgeAdapterV23.notifyDataSetChanged();
        }
        UrgeAdapterV2 urgeAdapterV24 = this.d;
        if (urgeAdapterV24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            urgeAdapterV24 = null;
        }
        if (urgeAdapterV24.LLLZIIL() == 0) {
            DmtStatusView dmtStatusView2 = this.g;
            if (dmtStatusView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView2;
            }
            dmtStatusView.showError();
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message msg) {
        Boolean bool;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        Object obj = msg.obj;
        if (obj instanceof Exception) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type java.lang.Exception");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace((Throwable) obj);
            Object obj2 = msg.obj;
            if (obj2 instanceof ApiServerException) {
                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException");
                C1745020vOz.LIZJ(this, ((ApiServerException) obj2).getErrorMsg(), 12);
                return;
            }
            return;
        }
        if (obj instanceof BaseResponse) {
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.BaseResponse");
            BaseResponse baseResponse = (BaseResponse) obj;
            if (baseResponse.status_code == 0) {
                int i = msg.what;
                if (i != 1) {
                    if (i == 2) {
                        bool = Boolean.FALSE;
                    } else {
                        return;
                    }
                } else {
                    bool = Boolean.TRUE;
                }
                if (bool != null) {
                    if (bool.booleanValue()) {
                        C1745020vOz.LIZLLL(this, R.string.__res_0x7f11b5a2);
                    } else {
                        C1745020vOz.LIZLLL(this, R.string.__res_0x7f11b5a3);
                    }
                    User userLIZ = C1857550yKU.LIZ();
                    if (userLIZ != null && userLIZ.getUrgeDetail() != null) {
                        UrgeStruct urgeDetail = userLIZ.getUrgeDetail();
                        Intrinsics.checkNotNull(urgeDetail);
                        urgeDetail.setBlockUrgeSetting(bool.booleanValue() ? 1 : 0);
                    }
                    if (Y3()) {
                        str = "urge_update_alert_cancel";
                    } else {
                        str = "urge_update_alert_turnon";
                    }
                    PlatformAbility.LIZIZ.getMobEvent().LJIJJLI(str, new Bundle());
                    C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                    c1849320y7D.LJJIFFI("enter_from", "message");
                    c1849320y7D.LJJIFFI("label", "urge_update_push");
                    if (Y3()) {
                        str2 = "off";
                    } else {
                        str2 = "on";
                    }
                    c1849320y7D.LJJIFFI("to_status", str2);
                    C1866710yZG.LJFF("notification_switch", c1849320y7D.builder());
                    return;
                }
                return;
            }
            if (TextUtils.isEmpty(baseResponse.status_msg)) {
                return;
            }
            C1745020vOz.LIZJ(this, baseResponse.status_msg, 12);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        boolean z;
        SimpleItemAnimator simpleItemAnimator;
        String name = UrgeDetailActivityV2.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        this.b = false;
        String stringExtra = getIntent().getStringExtra("enter_from");
        if (stringExtra != null && stringExtra.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        DmtStatusView dmtStatusView = null;
        if (!(!z) || stringExtra == null) {
            stringExtra = "message";
        }
        this.a = stringExtra;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d04e2);
        findViewById(R.id.status_bar).getLayoutParams().height = StatusBarUtils.getStatusBarHeight(this);
        View viewFindViewById = findViewById(R.id.uje);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.g = (DmtStatusView) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.sed);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
        this.c = (RecyclerView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.title_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById3, "findViewById(...)");
        this.f = (DuxNormalTitleBar) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.cim);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById4, "findViewById(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById4, this);
        View viewFindViewById5 = findViewById(R.id.cme);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById5, "findViewById(...)");
        DmtButton dmtButton = (DmtButton) viewFindViewById5;
        this.h = dmtButton;
        if (dmtButton == null) {
            Intrinsics.throwUninitializedPropertyAccessException("btnPublish");
            dmtButton = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtButton, this);
        View viewFindViewById6 = findViewById(R.id.b55);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById6, "findViewById(...)");
        this.i = new C1325490kUK(viewFindViewById6);
        if (ABManager.getInstance().getIntValue(true, "urge_detail_view_type", 31744, 0) == 1) {
            DmtButton dmtButton2 = this.h;
            if (dmtButton2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnPublish");
                dmtButton2 = null;
            }
            dmtButton2.setBackgroundResource(R.drawable.__res_0x7f08090e);
            DmtButton dmtButton3 = this.h;
            if (dmtButton3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("btnPublish");
                dmtButton3 = null;
            }
            dmtButton3.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextReverse));
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.LIZLLL(R.drawable.__res_0x7f0840be);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getProfile().LJJIII();
        String string = "求更新";
        builder.LJFF(getString(R.string.__res_0x7f114c81, "求更新"));
        platformAbility.getProfile().LJJIII();
        builder.LIZJ(getString(R.string.__res_0x7f114c80, "求更新"));
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        DmtStatusView dmtStatusView2 = this.g;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
        builderCreateDefaultBuilder.setErrorView(R.drawable.__res_0x7f0840bf, R.string.__res_0x7f11b48d, R.string.__res_0x7f11b489, R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 3277));
        dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        platformAbility.getProfile().LJJIII();
        DuxNormalTitleBar duxNormalTitleBar = this.f;
        if (duxNormalTitleBar == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            duxNormalTitleBar = null;
        }
        if (TextUtils.isEmpty("求更新")) {
            string = getResources().getString(R.string.__res_0x7f114be1);
        }
        duxNormalTitleBar.setTitle(string);
        DuxNormalTitleBar duxNormalTitleBar2 = this.f;
        if (duxNormalTitleBar2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            duxNormalTitleBar2 = null;
        }
        duxNormalTitleBar2.setOnTitleBarClickListener(new OnTitleBarClickListener() { // from class: X.05hJ
            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onBackClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                this.a.finish();
            }

            @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
            public final void onEndBtnClick(View view) {
                Intrinsics.checkNotNullParameter(view, "view");
                C1866710yZG.LJFF("livesdk_urge_update_more_button_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("user_id", C1857550yKU.LIZIZ())));
                new UrgeDetailMenuBottomSheet().show(this.a.getSupportFragmentManager(), "UrgeDetailMenuBottomSheet");
            }
        });
        DuxNormalTitleBar duxNormalTitleBar3 = this.f;
        if (duxNormalTitleBar3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("titleBar");
            duxNormalTitleBar3 = null;
        }
        duxNormalTitleBar3.getEndBtn().setContentDescription(getString(R.string.__res_0x7f11b599));
        C1325480kUJ c1325480kUJ = new C1325480kUJ();
        this.e = c1325480kUJ;
        c1325480kUJ.bindModel(new UrgeModelV2());
        C1325480kUJ c1325480kUJ2 = this.e;
        if (c1325480kUJ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1325480kUJ2 = null;
        }
        c1325480kUJ2.LJJ(this);
        RecyclerView recyclerView = this.c;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView = null;
        }
        recyclerView.addOnScrollListener(new C1363380lTR(this));
        RecyclerView recyclerView2 = this.c;
        if (recyclerView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView2 = null;
        }
        recyclerView2.addOnScrollListener(new ASListenerS18S0100000_28(this, 5));
        RecyclerView recyclerView3 = this.c;
        if (recyclerView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView3 = null;
        }
        RecyclerView.ItemAnimator itemAnimator = recyclerView3.getItemAnimator();
        if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
            simpleItemAnimator.setSupportsChangeAnimations(false);
        }
        RecyclerView recyclerView4 = this.c;
        if (recyclerView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView4 = null;
        }
        recyclerView4.setLayoutManager(new FixedLinearlayoutManager(this));
        RecyclerView recyclerView5 = this.c;
        if (recyclerView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView5 = null;
        }
        recyclerView5.addItemDecoration(new RecyclerView.ItemDecoration() { // from class: X.0kUi
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int childAdapterPosition = parent.getChildAdapterPosition(view);
                UrgeAdapterV2 urgeAdapterV2 = this.a.d;
                if (urgeAdapterV2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("adapter");
                    urgeAdapterV2 = null;
                }
                if (childAdapterPosition == urgeAdapterV2.getItemCount() - 1) {
                    outRect.bottom = (int) UIUtils.dip2Px(this.a, 72.0f);
                }
            }
        });
        UrgeAdapterV2 urgeAdapterV2 = new UrgeAdapterV2();
        this.d = urgeAdapterV2;
        urgeAdapterV2.o = this;
        urgeAdapterV2.setShowFooter(false);
        RecyclerView recyclerView6 = this.c;
        if (recyclerView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("recyclerView");
            recyclerView6 = null;
        }
        UrgeAdapterV2 urgeAdapterV22 = this.d;
        if (urgeAdapterV22 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            urgeAdapterV22 = null;
        }
        recyclerView6.setAdapter(urgeAdapterV22);
        DmtStatusView dmtStatusView3 = this.g;
        if (dmtStatusView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
        } else {
            dmtStatusView = dmtStatusView3;
        }
        dmtStatusView.showLoading();
        onRefresh();
        ((UrgeApiV2) platformAbility.getNetwork().LIZ(UrgeApiV2.class, "https://aweme.snssdk.com")).clearUrgeUnreadCount(0L, 0, 10).subscribeOn(Schedulers.io()).subscribe();
    }

    public final void d4(String str, String str2) {
        User userLIZ = C1857550yKU.LIZ();
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI(PlatformAbility.LIZIZ.getLegacy().LJJJJLI(), userLIZ.getUid());
        c1849320y7D.LJJIFFI("previous_page", this.a);
        c1849320y7D.LJJIFFI("total_reward_money", str);
        c1849320y7D.LJJIFFI("total_urge_users", str2);
        C1866710yZG.LJFF("enter_urge_update_page", c1849320y7D.builder());
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), UrgeDetailActivityV2.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static void X3(UrgeDetailActivityV2 urgeDetailActivityV2, View view) {
        String simpleName;
        urgeDetailActivityV2.com_ss_android_ugc_aweme_notification_UrgeDetailActivityV2__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(urgeDetailActivityV2.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.no.UrgeDetailActivityV2", "com_ss_android_ugc_aweme_notification_UrgeDetailActivityV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.C0XH9
    public final void onLoadMoreResult(List<UrgeUserStruct> list, boolean z) {
        Intrinsics.checkNotNullParameter(list, "list");
        UrgeAdapterV2 urgeAdapterV2 = this.d;
        C1325480kUJ c1325480kUJ = null;
        DmtStatusView dmtStatusView = null;
        if (urgeAdapterV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            urgeAdapterV2 = null;
        }
        urgeAdapterV2.setShowFooter(true);
        if (z) {
            UrgeAdapterV2 urgeAdapterV22 = this.d;
            if (urgeAdapterV22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                urgeAdapterV22 = null;
            }
            urgeAdapterV22.resetLoadMoreState();
        } else {
            UrgeAdapterV2 urgeAdapterV23 = this.d;
            if (urgeAdapterV23 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                urgeAdapterV23 = null;
            }
            urgeAdapterV23.LLLLLLLLLL();
        }
        UrgeAdapterV2 urgeAdapterV24 = this.d;
        if (urgeAdapterV24 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            urgeAdapterV24 = null;
        }
        C1325480kUJ c1325480kUJ2 = this.e;
        if (c1325480kUJ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1325480kUJ2 = null;
        }
        UrgeModelV2.Data data = c1325480kUJ2.LJJJJZI();
        urgeAdapterV24.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        urgeAdapterV24.LLLLZI(UrgeAdapterV2.LLLZI(data));
        DmtStatusView dmtStatusView2 = this.g;
        if (dmtStatusView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView2 = null;
        }
        dmtStatusView2.reset();
        UrgeAdapterV2 urgeAdapterV25 = this.d;
        if (urgeAdapterV25 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            urgeAdapterV25 = null;
        }
        if (urgeAdapterV25.LLLZIIL() == 0) {
            DmtStatusView dmtStatusView3 = this.g;
            if (dmtStatusView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("statusView");
            } else {
                dmtStatusView = dmtStatusView3;
            }
            dmtStatusView.showEmpty();
            return;
        }
        C1325490kUK c1325490kUK = this.i;
        if (c1325490kUK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bubbleHolder");
            c1325490kUK = null;
        }
        C1325480kUJ c1325480kUJ3 = this.e;
        if (c1325480kUJ3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
        } else {
            c1325480kUJ = c1325480kUJ3;
        }
        c1325490kUK.LIZ(c1325480kUJ.LJJJJZI());
    }

    @Override // X.C0XH9
    public final void onRefreshResult(List<UrgeUserStruct> list, boolean z) {
        Integer numValueOf;
        UrgeAdapterV2 urgeAdapterV2 = this.d;
        C1325480kUJ c1325480kUJ = null;
        if (urgeAdapterV2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            urgeAdapterV2 = null;
        }
        urgeAdapterV2.setShowFooter(true);
        if (z) {
            UrgeAdapterV2 urgeAdapterV22 = this.d;
            if (urgeAdapterV22 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("adapter");
                urgeAdapterV22 = null;
            }
            urgeAdapterV22.resetLoadMoreState();
        }
        UrgeAdapterV2 urgeAdapterV23 = this.d;
        if (urgeAdapterV23 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            urgeAdapterV23 = null;
        }
        C1325480kUJ c1325480kUJ2 = this.e;
        if (c1325480kUJ2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1325480kUJ2 = null;
        }
        UrgeModelV2.Data data = c1325480kUJ2.LJJJJZI();
        urgeAdapterV23.getClass();
        Intrinsics.checkNotNullParameter(data, "data");
        urgeAdapterV23.setData(UrgeAdapterV2.LLLZI(data));
        DmtStatusView dmtStatusView = this.g;
        if (dmtStatusView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("statusView");
            dmtStatusView = null;
        }
        dmtStatusView.reset();
        C1325490kUK c1325490kUK = this.i;
        if (c1325490kUK == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bubbleHolder");
            c1325490kUK = null;
        }
        C1325480kUJ c1325480kUJ3 = this.e;
        if (c1325480kUJ3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("presenter");
            c1325480kUJ3 = null;
        }
        c1325490kUK.LIZ(c1325480kUJ3.LJJJJZI());
        C1325490kUK c1325490kUK2 = this.i;
        if (c1325490kUK2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bubbleHolder");
            c1325490kUK2 = null;
        }
        c1325490kUK2.LJIIIZ = true;
        c1325490kUK2.LIZIZ();
        if (!this.b) {
            C1325480kUJ c1325480kUJ4 = this.e;
            if (c1325480kUJ4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
                c1325480kUJ4 = null;
            }
            GiftStatisticsStruct giftStatisticsStructLIZJ = c1325480kUJ4.LJJJJZI().LIZJ();
            if (giftStatisticsStructLIZJ != null) {
                numValueOf = Integer.valueOf(giftStatisticsStructLIZJ.LIZ());
            } else {
                numValueOf = null;
            }
            String strValueOf = String.valueOf(numValueOf);
            C1325480kUJ c1325480kUJ5 = this.e;
            if (c1325480kUJ5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("presenter");
            } else {
                c1325480kUJ = c1325480kUJ5;
            }
            d4(strValueOf, String.valueOf(c1325480kUJ.LJJJJZI().LJI()));
            this.b = true;
        }
    }
}
