package com.ss.android.ugc.aweme.luckycat.ui;

import X.C0WJ2;
import X.C0XNL;
import X.C1138940fdR;
import X.C1143150fkE;
import X.C1143160fkF;
import X.C1144320fm7;
import X.C1144340fm9;
import X.C1156380g5Z;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.InterfaceC1144290fm4;
import X.InterfaceC1144350fmA;
import android.app.Dialog;
import android.content.Context;
import android.graphics.LinearGradient;
import android.graphics.Shader;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.bytedance.ug.sdk.luckycat.impl.model.ProfitRemindModel;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.AdsUriJumperServiceImpl;
import com.ss.android.ugc.aweme.app.IAdsUriJumperService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.goldbooster_api.GoldBoosterDialogDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterDialog;
import com.ss.android.ugc.aweme.goldbooster_api.model.DialogCloseWay;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopKey;
import com.ss.android.ugc.aweme.goldbooster_api.model.PopType;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.text.DecimalFormat;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes19.dex */
public final class PolarisMoneyAwardDialogStyle1 extends BaseCenterDialog implements View.OnClickListener, InterfaceC1144290fm4 {
    public static final C1144340fm9 Companion = new Object() { // from class: X.0fm9
    };
    public View bgView;
    public final InterfaceC1144350fmA mCallback;
    public ImageView mCloseIv;
    public final Context mContext;
    public C0WJ2 mDialogInfo;
    public C1143150fkE mEntity;
    public TextView mHintTv;
    public final IGoldBoosterDialog mIGoldBoosterDialog;
    public TextView mMoneyTv;
    public final RelativeLayout mRoot;
    public TextView mSubContentTv;
    public TextView mSubTitleTv;
    public TextView mSubmitTv;
    public TextView mTitleTv;

    @Override // X.InterfaceC1144290fm4
    public void initDialog(ProfitRemindModel model, InterfaceC1144350fmA callback) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ViewEventTracker.onViewClick(view);
        com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
    }

    @Override // com.ss.android.ugc.aweme.luckycat.ui.BaseAnimDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
    }

    @Override // com.ss.android.ugc.aweme.luckycat.ui.BaseCenterDialog
    public View getBgView() {
        View view = this.bgView;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bgView");
            return null;
        }
        return view;
    }

    private final void initTitleViewColor() {
        TextView textView = this.mTitleTv;
        Intrinsics.checkNotNull(textView);
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, 0.0f, textView.getPaint().getTextSize(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFF6DB"), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FFE8AF"), Shader.TileMode.CLAMP);
        TextView textView2 = this.mTitleTv;
        Intrinsics.checkNotNull(textView2);
        textView2.getPaint().setShader(linearGradient);
        TextView textView3 = this.mTitleTv;
        Intrinsics.checkNotNull(textView3);
        textView3.invalidate();
    }

    @Override // android.app.Dialog, X.InterfaceC1144290fm4
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        this.mIGoldBoosterDialog.mobShowSuccessEvent(this.mDialogInfo, 0, false);
        try {
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("redpacket_coin_double_pop_show", new JSONObject(), "com.ss.android.ugc.aweme.luckycat.ui.PolarisMoneyAwardDialogStyle1", "com.ss.android.ugc.aweme.luckycat.ui.PolarisMoneyAwardDialogStyle1", "show", "()V", "0");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lu.ui.pol4", "s", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private final void initData() {
        C1143150fkE c1143150fkE = this.mEntity;
        Intrinsics.checkNotNull(c1143150fkE);
        if (!TextUtils.isEmpty(c1143150fkE.LIZ)) {
            TextView textView = this.mTitleTv;
            Intrinsics.checkNotNull(textView);
            C1143150fkE c1143150fkE2 = this.mEntity;
            Intrinsics.checkNotNull(c1143150fkE2);
            textView.setText(c1143150fkE2.LIZ);
        }
        C1143150fkE c1143150fkE3 = this.mEntity;
        Intrinsics.checkNotNull(c1143150fkE3);
        if (!TextUtils.isEmpty(c1143150fkE3.LIZIZ)) {
            TextView textView2 = this.mHintTv;
            Intrinsics.checkNotNull(textView2);
            C1143150fkE c1143150fkE4 = this.mEntity;
            Intrinsics.checkNotNull(c1143150fkE4);
            textView2.setText(c1143150fkE4.LIZIZ);
        }
        DecimalFormat decimalFormat = new DecimalFormat("0.00");
        C1143150fkE c1143150fkE5 = this.mEntity;
        Intrinsics.checkNotNull(c1143150fkE5);
        double d = c1143150fkE5.LIZJ / 100;
        TextView textView3 = this.mMoneyTv;
        Intrinsics.checkNotNull(textView3);
        String str = decimalFormat.format(d);
        str.toString();
        textView3.setText(str);
        C1143150fkE c1143150fkE6 = this.mEntity;
        Intrinsics.checkNotNull(c1143150fkE6);
        C1143160fkF c1143160fkF = c1143150fkE6.LJI;
        Intrinsics.checkNotNull(c1143160fkF);
        if (!TextUtils.isEmpty(c1143160fkF.LIZLLL())) {
            TextView textView4 = this.mSubTitleTv;
            Intrinsics.checkNotNull(textView4);
            C1143150fkE c1143150fkE7 = this.mEntity;
            Intrinsics.checkNotNull(c1143150fkE7);
            C1143160fkF c1143160fkF2 = c1143150fkE7.LJI;
            Intrinsics.checkNotNull(c1143160fkF2);
            textView4.setText(c1143160fkF2.LIZLLL());
        }
        C1143150fkE c1143150fkE8 = this.mEntity;
        Intrinsics.checkNotNull(c1143150fkE8);
        C1143160fkF c1143160fkF3 = c1143150fkE8.LJI;
        Intrinsics.checkNotNull(c1143160fkF3);
        if (!TextUtils.isEmpty(c1143160fkF3.LIZJ())) {
            TextView textView5 = this.mSubContentTv;
            Intrinsics.checkNotNull(textView5);
            C1143150fkE c1143150fkE9 = this.mEntity;
            Intrinsics.checkNotNull(c1143150fkE9);
            C1143160fkF c1143160fkF4 = c1143150fkE9.LJI;
            Intrinsics.checkNotNull(c1143160fkF4);
            textView5.setText(c1143160fkF4.LIZJ());
        }
        C1143150fkE c1143150fkE10 = this.mEntity;
        Intrinsics.checkNotNull(c1143150fkE10);
        C1143160fkF c1143160fkF5 = c1143150fkE10.LJI;
        Intrinsics.checkNotNull(c1143160fkF5);
        if (!TextUtils.isEmpty(c1143160fkF5.LIZ())) {
            TextView textView6 = this.mSubmitTv;
            Intrinsics.checkNotNull(textView6);
            C1143150fkE c1143150fkE11 = this.mEntity;
            Intrinsics.checkNotNull(c1143150fkE11);
            C1143160fkF c1143160fkF6 = c1143150fkE11.LJI;
            Intrinsics.checkNotNull(c1143160fkF6);
            textView6.setText(c1143160fkF6.LIZ());
        }
    }

    private final void initView() {
        setContentView(R.layout.__res_0x7f0d14c7);
        View viewFindViewById = findViewById(R.id.byu);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        this.bgView = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.tv_title);
        Intrinsics.checkNotNull(viewFindViewById2, "null cannot be cast to non-null type android.widget.TextView");
        this.mTitleTv = (TextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.tv_hint);
        Intrinsics.checkNotNull(viewFindViewById3, "null cannot be cast to non-null type android.widget.TextView");
        this.mHintTv = (TextView) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id._2pk_res_0x7f0aba80);
        Intrinsics.checkNotNull(viewFindViewById4, "null cannot be cast to non-null type android.widget.TextView");
        this.mMoneyTv = (TextView) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.z5w);
        Intrinsics.checkNotNull(viewFindViewById5, "null cannot be cast to non-null type android.widget.TextView");
        this.mSubmitTv = (TextView) viewFindViewById5;
        View viewFindViewById6 = findViewById(R.id.iv_close);
        Intrinsics.checkNotNull(viewFindViewById6, "null cannot be cast to non-null type android.widget.ImageView");
        this.mCloseIv = (ImageView) viewFindViewById6;
        this.mSubTitleTv = (TextView) findViewById(R.id.yb6);
        this.mSubContentTv = (TextView) findViewById(R.id._3bz_res_0x7f0abea7);
        ImageView imageView = this.mCloseIv;
        Intrinsics.checkNotNull(imageView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, this);
        TextView textView = this.mSubmitTv;
        Intrinsics.checkNotNull(textView);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, this);
        initTitleViewColor();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseCenterDialog baseCenterDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseCenterDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseCenterDialog baseCenterDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseCenterDialog);
        C1254790ieI.LIZ(baseCenterDialog);
    }

    @Override // com.ss.android.ugc.aweme.luckycat.ui.BaseCenterDialog, com.ss.android.ugc.aweme.luckycat.ui.BaseAnimDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mIGoldBoosterDialog.mobTriggerEvent(null, this.mDialogInfo, false);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseCenterDialog baseCenterDialog) {
        Intrinsics.checkNotNull(baseCenterDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseCenterDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseCenterDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseCenterDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseCenterDialog baseCenterDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseCenterDialog);
        } else {
            ModalEventMonitor.record(3, baseCenterDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseCenterDialog);
        }
    }

    public final void initDialog(C1143150fkE c1143150fkE) {
        if (c1143150fkE == null) {
            return;
        }
        this.mEntity = c1143150fkE;
        initView();
        initData();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PolarisMoneyAwardDialogStyle1(Context mContext) {
        super(mContext, R.style.__res_0x7f12082e);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        this.mContext = mContext;
        this.mIGoldBoosterDialog = GoldBoosterDialogDowngradeImpl.LIZ();
        this.mDialogInfo = new C0WJ2(PopType.POP_TYPE_NATIVE, PopKey.MONEY_AWARD_STYLE.getValue(), -1);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseCenterDialog baseCenterDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseCenterDialog);
        if (baseCenterDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseCenterDialog instanceof BottomSheetDialog) || (baseCenterDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseCenterDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseCenterDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseCenterDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseCenterDialog baseCenterDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseCenterDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseCenterDialog instanceof Dialog) && baseCenterDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseCenterDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseCenterDialog instanceof Dialog) && baseCenterDialog != null) {
                c2252541CzJ.LJIIIIZZ(baseCenterDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseCenterDialog instanceof Dialog) && baseCenterDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseCenterDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseCenterDialog instanceof Dialog) && baseCenterDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseCenterDialog));
        }
    }

    public void com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1__onClick$___twin___(View v) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(v, "v");
        if (v.getId() == R.id.z5w) {
            dismiss();
            InterfaceC1144350fmA interfaceC1144350fmA = this.mCallback;
            if (interfaceC1144350fmA != null) {
                InterfaceC1144290fm4 interfaceC1144290fm4 = ((C1144320fm7) interfaceC1144350fmA).LIZ;
                if (interfaceC1144290fm4 != null) {
                    interfaceC1144290fm4.dismiss();
                }
                C1156380g5Z.LJIIIZ("profit_remind");
            }
            this.mIGoldBoosterDialog.mobClickSuccessEvent("submit_btn", "jump", this.mDialogInfo);
            try {
                JSONObject jSONObject = new JSONObject();
                C1143150fkE c1143150fkE = this.mEntity;
                Intrinsics.checkNotNull(c1143150fkE);
                jSONObject.putOpt("key", c1143150fkE.LJFF);
                jSONObject.putOpt("click_type", "submit");
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("polaris_money_award_dialog_click", jSONObject, "com.ss.android.ugc.aweme.luckycat.ui.PolarisMoneyAwardDialogStyle1", "com.ss.android.ugc.aweme.luckycat.ui.PolarisMoneyAwardDialogStyle1", "com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1__onClick$___twin___", "(Landroid/view/View;)V", "0");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lu.ui.pol4", "com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            }
            C1143150fkE c1143150fkE2 = this.mEntity;
            if (c1143150fkE2 != null && (str = c1143150fkE2.LIZLLL) != null) {
                String strLIZ = C1138940fdR.LIZ(str, "newbie_dialog");
                IAdsUriJumperService iAdsUriJumperServiceLIZ = AdsUriJumperServiceImpl.LIZ();
                if (iAdsUriJumperServiceLIZ != null) {
                    iAdsUriJumperServiceLIZ.startAdsAppActivity(getContext(), strLIZ, null);
                    return;
                }
                return;
            }
            return;
        }
        if (v.getId() == R.id.iv_close) {
            dismiss();
            this.mIGoldBoosterDialog.mobCloseEvent(DialogCloseWay.CLOSE_BTN, this.mDialogInfo);
            try {
                JSONObject jSONObject2 = new JSONObject();
                C1143150fkE c1143150fkE3 = this.mEntity;
                Intrinsics.checkNotNull(c1143150fkE3);
                jSONObject2.putOpt("key", c1143150fkE3.LJFF);
                jSONObject2.putOpt("click_type", "close");
                TrackerAttributionWrapper.appLogNewUtilsOnEventV3("polaris_money_award_dialog_click", jSONObject2, "com.ss.android.ugc.aweme.luckycat.ui.PolarisMoneyAwardDialogStyle1", "com.ss.android.ugc.aweme.luckycat.ui.PolarisMoneyAwardDialogStyle1", "com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1__onClick$___twin___", "(Landroid/view/View;)V", "0");
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.lu.ui.pol4", "com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
            }
            InterfaceC1144350fmA interfaceC1144350fmA2 = this.mCallback;
            if (interfaceC1144350fmA2 != null) {
                InterfaceC1144290fm4 interfaceC1144290fm42 = ((C1144320fm7) interfaceC1144350fmA2).LIZ;
                if (interfaceC1144290fm42 != null) {
                    interfaceC1144290fm42.dismiss();
                }
                C1156380g5Z.LJIIJ("profit_remind");
            }
        }
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(PolarisMoneyAwardDialogStyle1 polarisMoneyAwardDialogStyle1, View view) throws JSONException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(polarisMoneyAwardDialogStyle1, view);
        } else {
            OperateMonitor.onClick(view, polarisMoneyAwardDialogStyle1.getClass().getName());
            com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(polarisMoneyAwardDialogStyle1, view);
        }
    }

    public static void com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(PolarisMoneyAwardDialogStyle1 polarisMoneyAwardDialogStyle1, View view) throws JSONException {
        String simpleName;
        polarisMoneyAwardDialogStyle1.com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1__onClick$___twin___(view);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(polarisMoneyAwardDialogStyle1.toString());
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
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lu.ui.pol4", "com_ss_android_ugc_aweme_luckycat_ui_PolarisMoneyAwardDialogStyle1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
