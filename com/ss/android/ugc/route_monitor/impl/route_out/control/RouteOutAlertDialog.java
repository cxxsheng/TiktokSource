package com.ss.android.ugc.route_monitor.impl.route_out.control;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C305580Brd;
import X.C818860VxZ;
import X.InterfaceC1433705ca;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.utils.Logger;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class RouteOutAlertDialog extends Dialog {
    public static final C305580Brd Companion = new Object() { // from class: X.0Brd
    };
    public TextView negativeView;
    public CharSequence nextCacheContent;
    public CharSequence nextCacheNegativeText;
    public CharSequence nextCachePositiveText;
    public CharSequence nextCacheTitle;
    public final Context originContext;
    public TextView positiveView;
    public InterfaceC1433705ca routeIRouteOutAlertDialogEventListener;
    public TextView userContentView;
    public TextView userTitleView;

    public void com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog__hide$___twin___() {
        super.hide();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    public final int makeWindowGravity() {
        return 17;
    }

    public final int makeWindowHeight() {
        return -2;
    }

    public final int makeWindowWidth() {
        return -2;
    }

    public void onInitFinish(ViewGroup viewGroup) {
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public final TextView getNegativeView() {
        return this.negativeView;
    }

    public final TextView getPositiveView() {
        return this.positiveView;
    }

    public final TextView getUserContentView() {
        return this.userContentView;
    }

    public final TextView getUserTitleView() {
        return this.userTitleView;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (activityIsValid() && isShowing()) {
            super.dismiss();
        }
    }

    public void com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog__onStart$___twin___() {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart: ");
        sb.append(this);
        logger.i("RouteOutAlertDialog", StringBuilderCache.release(sb));
        INVOKESPECIAL_com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog__onStop$___twin___() {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop: ");
        sb.append(this);
        logger.i("RouteOutAlertDialog", StringBuilderCache.release(sb));
        super.onStop();
    }

    public final Activity getActivity() {
        Context context = this.originContext;
        if (context instanceof Activity) {
            return (Activity) context;
        }
        Context context2 = getContext();
        Intrinsics.checkExpressionValueIsNotNull(context2, "getContext()");
        if (context2 instanceof Activity) {
            return (Activity) context2;
        }
        return null;
    }

    public final boolean activityIsValid() {
        boolean z;
        boolean z2;
        Context context = this.originContext;
        if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
            z = true;
        } else {
            z = false;
        }
        Context context2 = this.originContext;
        if ((context2 instanceof Activity) && ((Activity) context2).isDestroyed()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z && !z2) {
            return true;
        }
        return false;
    }

    @Override // android.app.Dialog
    public void show() {
        if (activityIsValid() && !isShowing()) {
            try {
                INVOKESPECIAL_com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.route_monitor.im.route_out.con7.RouteOutAlertDialog", "s", "java/lang/Throwable", ProfileManager.VERSION);
                Logger.LIZJ.LIZ(th);
            }
        }
    }

    private final void init() {
        View viewInflate = getLayoutInflater().inflate(R.layout.__res_0x7f0d0bad, (ViewGroup) null);
        TextView it = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wj3);
        CharSequence charSequence = this.nextCacheTitle;
        if (!TextUtils.isEmpty(charSequence)) {
            it.setText(charSequence);
            this.nextCacheTitle = null;
        }
        Intrinsics.checkExpressionValueIsNotNull(it, "it");
        it.setTextSize(0, it.getTextSize() * 1.2f);
        this.userTitleView = it;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wj0);
        CharSequence charSequence2 = this.nextCacheContent;
        if (!TextUtils.isEmpty(charSequence2)) {
            textView.setText(charSequence2);
            this.nextCacheContent = null;
        }
        this.userContentView = textView;
        TextView it2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wj1);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(it2, new ACListenerS40S0100000_2(this, 4485));
        CharSequence charSequence3 = this.nextCacheNegativeText;
        if (!TextUtils.isEmpty(charSequence3)) {
            it2.setText(charSequence3);
            this.nextCacheNegativeText = null;
        }
        Intrinsics.checkExpressionValueIsNotNull(it2, "it");
        it2.setTextSize(0, it2.getTextSize() * 1.1f);
        this.negativeView = it2;
        TextView it3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wj2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(it3, new ACListenerS40S0100000_2(this, 4486));
        CharSequence charSequence4 = this.nextCachePositiveText;
        if (!TextUtils.isEmpty(charSequence4)) {
            it3.setText(charSequence4);
            this.nextCachePositiveText = null;
        }
        Intrinsics.checkExpressionValueIsNotNull(it3, "it");
        it3.setTextSize(0, it3.getTextSize() * 1.1f);
        this.positiveView = it3;
        setContentView(viewInflate);
        Window window = getWindow();
        if (window != null) {
            Context context = getContext();
            Intrinsics.checkExpressionValueIsNotNull(context, "context");
            window.setBackgroundDrawable(context.getResources().getDrawable(R.drawable.__res_0x7f0852fb));
        }
        if (viewInflate != null) {
            onInitFinish((ViewGroup) viewInflate);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.view.ViewGroup");
    }

    public final RouteOutAlertDialog cancelable(boolean z) {
        setCancelable(z);
        return this;
    }

    public final RouteOutAlertDialog cancelableTouchOutside(boolean z) {
        setCanceledOnTouchOutside(z);
        return this;
    }

    public final RouteOutAlertDialog onCancelListener(DialogInterface.OnCancelListener onCancelListener) {
        GlobalProxyLancet.com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnCancelListener(this, onCancelListener);
        return this;
    }

    public final RouteOutAlertDialog onDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, onDismissListener);
        return this;
    }

    public final RouteOutAlertDialog onKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        setOnKeyListener(onKeyListener);
        return this;
    }

    public final RouteOutAlertDialog onShowListener(DialogInterface.OnShowListener onShowListener) {
        setOnShowListener(onShowListener);
        return this;
    }

    public final RouteOutAlertDialog setAlertEventListener(InterfaceC1433705ca interfaceC1433705ca) {
        this.routeIRouteOutAlertDialogEventListener = interfaceC1433705ca;
        return this;
    }

    public RouteOutAlertDialog(Context context) {
        super(context);
        this.originContext = context;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(RouteOutAlertDialog routeOutAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(routeOutAlertDialog, false);
        }
        routeOutAlertDialog.com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(RouteOutAlertDialog routeOutAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(routeOutAlertDialog, true);
        }
        routeOutAlertDialog.com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(RouteOutAlertDialog routeOutAlertDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(routeOutAlertDialog, false);
        }
        routeOutAlertDialog.com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog__onStop$___twin___();
    }

    public final RouteOutAlertDialog dialogContent(CharSequence charSequence) {
        TextView textView = this.userContentView;
        if (textView != null) {
            textView.setText(charSequence);
            return this;
        }
        this.nextCacheContent = charSequence;
        return this;
    }

    public final RouteOutAlertDialog dialogViewTitle(CharSequence charSequence) {
        TextView textView = this.userTitleView;
        if (textView != null) {
            textView.setText(charSequence);
            return this;
        }
        this.nextCacheTitle = charSequence;
        return this;
    }

    public final RouteOutAlertDialog gravity(int i) {
        Window window = getWindow();
        if (window != null) {
            window.setGravity(i);
        }
        return this;
    }

    public final RouteOutAlertDialog negativeText(CharSequence charSequence) {
        TextView textView = this.negativeView;
        if (textView != null) {
            textView.setText(charSequence);
            return this;
        }
        this.nextCacheNegativeText = charSequence;
        return this;
    }

    public final RouteOutAlertDialog positiveText(CharSequence charSequence) {
        TextView textView = this.positiveView;
        if (textView != null) {
            textView.setText(charSequence);
            return this;
        }
        this.nextCachePositiveText = charSequence;
        return this;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        Logger logger = Logger.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreate: ");
        sb.append(this);
        logger.i("RouteOutAlertDialog", StringBuilderCache.release(sb));
        super.onCreate(bundle);
        init();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_ss_android_ugc_route_monitor_impl_route_out_control_RouteOutAlertDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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
}
