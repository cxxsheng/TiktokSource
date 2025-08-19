package com.bytedance.android.livesdk.livecommerce.dialog;

import X.C1254790ieI;
import X.C1261570ipE;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C818860VxZ;
import X.InterfaceC20722015w7;
import X.InterfaceC2346381GmH;
import Y.ACListenerS79S0100000_42;
import Y.ADListenerS722S0100000_42;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.livesdk.livecommerce.room.coupon.CouponGrowProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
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
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ECExitRoomCouponGrowDialog extends Dialog implements InterfaceC2346381GmH {
    public boolean isCouponApplyed;
    public TextView mBtnExit;
    public TextView mBtnWatch;
    public InterfaceC20722015w7 mClickListener;
    public long mCountDown;
    public JSONObject mEcomLiveParams;
    public long mGrowAfterAmount;
    public String mRoomId;
    public TextView mTvCouponTitle;
    public TextView mTvGrowAfterNum;
    public TextView mTvGrowAfterThreshold;
    public TextView mTvGrowAgoNum;
    public TextView mTvGrowAgoThreshold;

    public void com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    @Override // X.InterfaceC2346381GmH
    public void onFinish() {
        this.mCountDown = 0L;
        onTick(0L);
        changeButtonStatus();
    }

    public void closeDialog() {
        try {
            dismiss();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.di.ece4", "clodi", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        CouponGrowProvider couponGrowProvider = CouponGrowProvider.LJFF;
        String roomId = this.mRoomId;
        couponGrowProvider.getClass();
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        if (roomId.length() != 0) {
            couponGrowProvider.LIZIZ.put(roomId, this);
        }
    }

    private void changeButtonStatus() {
        if (this.mBtnWatch == null) {
            return;
        }
        if (CouponGrowProvider.Companion.LIZIZ(this.mRoomId) <= 0) {
            this.mBtnWatch.setText("去使用");
        } else {
            this.mBtnWatch.setText("继续观看");
        }
    }

    private void initView() {
        setContentView(R.layout.__res_0x7f0d0da3);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = (int) UIUtils.dip2Px(getContext(), 280.0f);
        attributes.height = -2;
        attributes.gravity = 17;
        getWindow().setAttributes(attributes);
        this.mTvCouponTitle = (TextView) findViewById(R.id.mz);
        this.mTvGrowAgoThreshold = (TextView) findViewById(R.id._2d6_res_0x7f0ab8af);
        this.mTvGrowAgoNum = (TextView) findViewById(R.id._2d7_res_0x7f0ab8b0);
        this.mTvGrowAfterThreshold = (TextView) findViewById(R.id._2d2_res_0x7f0ab8ab);
        this.mTvGrowAfterNum = (TextView) findViewById(R.id._2d3_res_0x7f0ab8ac);
        TextView textView = (TextView) findViewById(R.id._179_res_0x7f0ab720);
        this.mBtnExit = textView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS79S0100000_42(this, 98));
        TextView textView2 = (TextView) findViewById(R.id._17__res_0x7f0ab723);
        this.mBtnWatch = textView2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView2, new ACListenerS79S0100000_42(this, 99));
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS722S0100000_42(this, 1));
    }

    public void setEcCouponGrowClickListener(InterfaceC20722015w7 interfaceC20722015w7) {
        this.mClickListener = interfaceC20722015w7;
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(Dialog dialog) {
        super.show();
        C1254790ieI.LIZ(dialog);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        InterfaceC20722015w7 interfaceC20722015w7 = this.mClickListener;
        if (interfaceC20722015w7 != null) {
            interfaceC20722015w7.onExitRoom();
        }
    }

    public ECExitRoomCouponGrowDialog(Context context) {
        super(context);
        initView();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ECExitRoomCouponGrowDialog eCExitRoomCouponGrowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eCExitRoomCouponGrowDialog, false);
        }
        eCExitRoomCouponGrowDialog.com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ECExitRoomCouponGrowDialog eCExitRoomCouponGrowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eCExitRoomCouponGrowDialog, true);
        }
        eCExitRoomCouponGrowDialog.com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ECExitRoomCouponGrowDialog eCExitRoomCouponGrowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eCExitRoomCouponGrowDialog, false);
        }
        eCExitRoomCouponGrowDialog.com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog__onStop$___twin___();
    }

    public static ECExitRoomCouponGrowDialog createDialog(Context context) {
        return new ECExitRoomCouponGrowDialog(context, R.style.__res_0x7f12046f);
    }

    @Override // X.InterfaceC2346381GmH
    public void onTick(long j) {
        TextView textView = this.mTvCouponTitle;
        if (textView != null) {
            textView.setText(createHintSpannable(j, this.mGrowAfterAmount));
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(Dialog dialog) {
        Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(dialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(dialog);
        }
        INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(dialog);
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(Dialog dialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        } else {
            ModalEventMonitor.record(3, dialog.getClass().getName());
            INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(dialog);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        InterfaceC20722015w7 interfaceC20722015w7 = this.mClickListener;
        if (interfaceC20722015w7 == null) {
            return;
        }
        if (this.mCountDown > 0) {
            interfaceC20722015w7.LIZ();
        } else {
            this.isCouponApplyed = true;
            interfaceC20722015w7.LIZIZ();
        }
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(Dialog dialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(dialog);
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

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(Dialog dialog) {
        INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECExitRoomCouponGrowDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialog);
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

    public ECExitRoomCouponGrowDialog(Context context, int i) {
        super(context, i);
        initView();
    }

    private SpannableStringBuilder createHintSpannable(long j, long j2) {
        this.mCountDown = j;
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        try {
            if (j <= 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("优惠券已膨胀为");
                sb.append(j2);
                sb.append("元");
                spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
                spannableStringBuilder.setSpan(new ForegroundColorSpan(-119723), 7, spannableStringBuilder.length(), 33);
                return spannableStringBuilder;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("就剩");
            sb2.append(j);
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-119723), 2, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "秒即可膨胀为");
            int length = spannableStringBuilder.length();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(j2);
            sb3.append("元");
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb3));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-119723), length, spannableStringBuilder.length(), 33);
            return spannableStringBuilder;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.di.ece4", "chinspa1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return spannableStringBuilder;
        }
    }

    public void setCouponInfo(String str, JSONObject jSONObject) {
        this.mRoomId = str;
        this.mEcomLiveParams = jSONObject;
        try {
            JSONObject jSONObjectLIZJ = CouponGrowProvider.Companion.LIZJ(jSONObject);
            if (jSONObjectLIZJ == null) {
                return;
            }
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "params");
            long jOptLong = jSONObject2.optLong("coupon_amount");
            long jOptLong2 = jSONObject2.optLong("coupon_threshold");
            long jOptLong3 = jSONObjectLIZJ.optLong("value");
            long jOptLong4 = jSONObjectLIZJ.optLong("threshold");
            this.mGrowAfterAmount = jOptLong3 + jOptLong;
            this.mTvCouponTitle.setText(createHintSpannable(CouponGrowProvider.Companion.LIZIZ(str), this.mGrowAfterAmount));
            if (jSONObject2.optInt("coupon_type") == 26) {
                this.mTvGrowAgoThreshold.setText(String.format("满%s可用", Long.valueOf(jOptLong2)));
                this.mTvGrowAfterThreshold.setText(String.format("满%s可用", Long.valueOf(jOptLong2 + jOptLong4)));
            }
            this.mTvGrowAgoNum.setText(String.valueOf(jOptLong));
            this.mTvGrowAfterNum.setText(String.valueOf(this.mGrowAfterAmount));
            changeButtonStatus();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.di.ece4", "secou1i", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    public ECExitRoomCouponGrowDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        initView();
    }
}
