package com.ss.android.ugc.aweme.poi.ui.coupon;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C207613165w;
import X.C207614165x;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.InterfaceC2217008fd;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS42S0100000_4;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class CouponReceiveSuccessTipDialog extends Dialog {
    public String bookUrl;
    public boolean canBook;
    public final boolean canCouponShare;
    public CouponInfo couponInfo;
    public final PoiBundle poiBundle;
    public final InterfaceC2217008fd shareCouponListener;

    public void com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final CouponInfo getCouponInfo() {
        return this.couponInfo;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        if (this.canBook) {
            mobShowCouponToast("click_reserve");
        } else if (this.canCouponShare) {
            mobShowCouponToast("click_first_coupon_share_friend");
        } else {
            mobShowCouponToast("click_first_coupon");
        }
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.close), new ACListenerS40S0100000_2(this, 3424));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.n7g), new ACListenerS42S0100000_4(this, 470));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.j29), new ACListenerS42S0100000_4(this, 471));
    }

    private final void initData() throws Resources.NotFoundException {
        setCanceledOnTouchOutside(false);
        CouponInfo couponInfo = this.couponInfo;
        if (couponInfo != null) {
            TextView textView = (TextView) findViewById(R.id.e_i_res_0x7f0a269f);
            String string = getContext().getResources().getString(R.string.__res_0x7f111fa4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{couponInfo.getValidStart(), couponInfo.getValidEnd()}, 2));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            textView.setText(str);
            if (this.canBook) {
                ((TextView) findViewById(R.id.n7g)).setText(R.string.__res_0x7f116a53);
                findViewById(R.id.j29).setVisibility(8);
            } else {
                if (this.canCouponShare) {
                    ((TextView) findViewById(R.id.n7g)).setText(R.string.__res_0x7f111f99);
                } else {
                    ((TextView) findViewById(R.id.n7g)).setText(R.string.__res_0x7f11b54c);
                }
                findViewById(R.id.j29).setVisibility(0);
            }
        }
    }

    public final void setCouponInfo(CouponInfo couponInfo) {
        this.couponInfo = couponInfo;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(CouponReceiveSuccessTipDialog couponReceiveSuccessTipDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(couponReceiveSuccessTipDialog, false);
        }
        couponReceiveSuccessTipDialog.com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(CouponReceiveSuccessTipDialog couponReceiveSuccessTipDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(couponReceiveSuccessTipDialog, true);
        }
        couponReceiveSuccessTipDialog.com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(CouponReceiveSuccessTipDialog couponReceiveSuccessTipDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(couponReceiveSuccessTipDialog, false);
        }
        couponReceiveSuccessTipDialog.com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d28c9);
        initData();
        initListener();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
        if (dialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((dialog instanceof BottomSheetDialog) || (dialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (dialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        DialogLancet.addEyeProtectionMaskView(dialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(dialog);
    }

    private final void mobShowCouponToast(String str) {
        String str2;
        PoiBundle poiBundle = this.poiBundle;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        CouponInfo couponInfo = this.couponInfo;
        Intrinsics.checkNotNull(couponInfo);
        eventMapBuilderNewBuilder.appendParam("coupon_id", couponInfo.getCouponId());
        PoiBundle poiBundle2 = this.poiBundle;
        if (poiBundle2 != null) {
            str2 = poiBundle2.poiId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str2);
        C207613165w.LIZLLL(poiBundle, "show_coupon_toast", eventMapBuilderNewBuilder);
    }

    public final void mobClickCouponToast(String str) {
        String str2;
        PoiBundle poiBundle = this.poiBundle;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "poi_page");
        eventMapBuilderNewBuilder.appendParam("enter_method", str);
        CouponInfo couponInfo = this.couponInfo;
        Intrinsics.checkNotNull(couponInfo);
        eventMapBuilderNewBuilder.appendParam("coupon_id", couponInfo.getCouponId());
        PoiBundle poiBundle2 = this.poiBundle;
        if (poiBundle2 != null) {
            str2 = poiBundle2.poiId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str2);
        C207613165w.LIZLLL(poiBundle, "click_coupon_toast", eventMapBuilderNewBuilder);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_CouponReceiveSuccessTipDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((dialog instanceof Dialog) && dialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(dialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (dialog instanceof Dialog) && dialog != null) {
                c2252541CzJ.LJIIIIZZ(dialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (dialog instanceof Dialog) && dialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(dialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (dialog instanceof Dialog) && dialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(dialog));
        }
    }

    public final void openBrowser(String str, String str2) {
        Bundle bundle = new Bundle();
        bundle.putString(MiPushMessage.KEY_TITLE, str2);
        bundle.putBoolean("hide_nav_bar", false);
        bundle.putBoolean("hide_status_bar", false);
        bundle.putBoolean("use_webview_title", false);
        bundle.putBoolean("show_closeall", true);
        C207614165x.LIZ(getContext(), bundle, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponReceiveSuccessTipDialog(Context context, CouponInfo couponInfo, boolean z, String str, boolean z2, PoiBundle poiBundle, InterfaceC2217008fd interfaceC2217008fd) {
        super(context, R.style.__res_0x7f12092d);
        Intrinsics.checkNotNullParameter(context, "context");
        this.couponInfo = couponInfo;
        this.canBook = z;
        this.bookUrl = str;
        this.canCouponShare = z2;
        this.poiBundle = poiBundle;
        this.shareCouponListener = interfaceC2217008fd;
    }
}
