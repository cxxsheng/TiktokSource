package com.bytedance.android.xrtc.widget;

import X.C0H2U;
import X.C1254790ieI;
import X.C1261570ipE;
import X.C1849500y7V;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2318031Fhe;
import X.C555440Ljf;
import X.C818860VxZ;
import X.C824470WFu;
import X.C824480WFv;
import Y.ACListenerS57S0100000_20;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class XrtcSecurityDialog extends Dialog {
    public final C824480WFv toastModel;

    private final int createContentView() {
        return R.layout.__res_0x7f0d4575;
    }

    public void com_bytedance_android_xrtc_widget_XrtcSecurityDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_xrtc_widget_XrtcSecurityDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_xrtc_widget_XrtcSecurityDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // android.app.Dialog
    public void show() throws JSONException {
        INVOKESPECIAL_com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Integer num = 4;
        Integer numValueOf = Integer.valueOf(AppContextManager.INSTANCE.getAppId());
        String strLJI = C1849500y7V.LJ().LJI();
        String strLIZ = C0H2U.LIZ();
        JSONObject jSONObject = new JSONObject();
        if (num != null) {
            try {
                jSONObject.put("popup_window_type", num.intValue());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.xrt.bu.xrs3", "lpopwis", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (numValueOf != null) {
            jSONObject.put("popup_window_app_from", numValueOf.intValue());
        }
        if (strLIZ != null) {
            jSONObject.put("popup_time", strLIZ);
        }
        if (strLJI != null) {
            jSONObject.put("receiver_id", strLJI);
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3("popup_window_show", jSONObject, "com.bytedance.android.xrtc.business.XrSecurityToastMonitor", "com.bytedance.android.xrtc.business.XrSecurityToastMonitor", "logPopupWindowShow", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    private final void initView() {
        C824480WFv c824480WFv = this.toastModel;
        ImageView headImage = (ImageView) findViewById(R.id.kjl);
        c824480WFv.getClass();
        Intrinsics.checkNotNullParameter(headImage, "headImage");
        if (c824480WFv.LIZ.length() != 0) {
            C555440Ljf c555440Ljf = new C555440Ljf(headImage);
            c555440Ljf.LIZ.LIZLLL = c824480WFv.LIZ;
            c555440Ljf.LIZ("cause_XrtcJsToastModel");
            ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        }
        C824480WFv c824480WFv2 = this.toastModel;
        TextView titleTv = (TextView) findViewById(R.id.title);
        c824480WFv2.getClass();
        Intrinsics.checkNotNullParameter(titleTv, "titleTv");
        titleTv.setText(c824480WFv2.LIZJ);
        C824480WFv c824480WFv3 = this.toastModel;
        TextView confirmTv = (TextView) findViewById(R.id.d5y);
        c824480WFv3.getClass();
        Intrinsics.checkNotNullParameter(confirmTv, "confirmTv");
        confirmTv.setText(c824480WFv3.LIZLLL);
        C824480WFv c824480WFv4 = this.toastModel;
        TextView contentTv = (TextView) findViewById(R.id.content);
        final AFLambdaS318S0000000_20 onSpanClicked = AFLambdaS318S0000000_20.get$arr$(22);
        c824480WFv4.getClass();
        Intrinsics.checkNotNullParameter(contentTv, "contentTv");
        Intrinsics.checkNotNullParameter(onSpanClicked, "onSpanClicked");
        String strReplace = c824480WFv4.LIZIZ;
        for (C824470WFu c824470WFu : c824480WFv4.LJ) {
            String str = c824470WFu.LIZ;
            String str2 = c824470WFu.LIZIZ;
            if (str != null && str2 != null) {
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) c824480WFv4.LIZIZ, str, 0, false, 6, (Object) null);
                int length = str2.length() + iIndexOf$default;
                strReplace = StringsKt__StringsJVMKt.replace(strReplace, str, str2, false);
                c824470WFu.LJ = Integer.valueOf(iIndexOf$default);
                c824470WFu.LJFF = Integer.valueOf(length);
            } else {
                C2318031Fhe c2318031Fhe = C2318031Fhe.LIZ;
                String str3 = c824480WFv4.LJFF;
                c2318031Fhe.getClass();
                C2318031Fhe.LIZ(str3, "configContentText, highLight illegal");
            }
        }
        SpannableString spannableString = new SpannableString(strReplace);
        for (C824470WFu c824470WFu2 : c824480WFv4.LJ) {
            Integer num = c824470WFu2.LJ;
            Integer num2 = c824470WFu2.LJFF;
            String str4 = c824470WFu2.LIZLLL;
            if (num != null && num2 != null) {
                if (str4 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str4)), num.intValue(), num2.intValue(), 33);
                }
                final String str5 = c824470WFu2.LIZJ;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ClickableSpan(str5, onSpanClicked) { // from class: X.08VA
                    public final String a;
                    public final Function0<Unit> b;

                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        String str6 = this.a;
                        if (str6 != null) {
                            this.b.invoke();
                            SmartRouter.buildRoute(ActivityStack.getValidTopActivity(), str6).open();
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(onSpanClicked, "onSpanClicked");
                        this.a = str5;
                        this.b = onSpanClicked;
                    }
                }, num.intValue(), num2.intValue(), 33);
            } else {
                C2318031Fhe c2318031Fhe2 = C2318031Fhe.LIZ;
                String str6 = c824480WFv4.LJFF;
                c2318031Fhe2.getClass();
                C2318031Fhe.LIZ(str6, "configContentText, highLight index illegal");
            }
        }
        contentTv.setText(spannableString);
        contentTv.setMovementMethod(LinkMovementMethod.getInstance());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.d5y), new ACListenerS57S0100000_20(this, 38));
    }

    public static void INVOKESPECIAL_com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(XrtcSecurityDialog xrtcSecurityDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(xrtcSecurityDialog, false);
        }
        xrtcSecurityDialog.com_bytedance_android_xrtc_widget_XrtcSecurityDialog__hide$___twin___();
    }

    public static void com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(XrtcSecurityDialog xrtcSecurityDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(xrtcSecurityDialog, true);
        }
        xrtcSecurityDialog.com_bytedance_android_xrtc_widget_XrtcSecurityDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(XrtcSecurityDialog xrtcSecurityDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(xrtcSecurityDialog, false);
        }
        xrtcSecurityDialog.com_bytedance_android_xrtc_widget_XrtcSecurityDialog__onStop$___twin___();
    }

    public static void INVOKESPECIAL_com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(createContentView());
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        initView();
    }

    public static void INVOKESPECIAL_com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_xrtc_widget_XrtcSecurityDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public XrtcSecurityDialog(Context context, C824480WFv toastModel) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(toastModel, "toastModel");
        this.toastModel = toastModel;
    }
}
