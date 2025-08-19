package com.bytedance.android.livesdk.livecommerce.dialog;

import X.C1261570ipE;
import X.C818860VxZ;
import X.InterfaceC20722115w8;
import Y.ACListenerS79S0100000_42;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.livecommerce.room.coupon.CouponGrowProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class ECEnterRoomCouponGrowDialog extends Dialog {
    public Button mBtnDirectObtain;
    public Button mBtnToGrow;
    public InterfaceC20722115w8 mClickListener;
    public JSONObject mEcomLiveParams;
    public long mTaskTime;
    public TextView mTvCouponTitle;
    public TextView mTvGrowAfterNum;
    public TextView mTvGrowAfterThreshold;
    public TextView mTvGrowAgoNum;
    public TextView mTvGrowAgoThreshold;

    public void com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog__hide$___twin___() {
        super.hide();
    }

    public void com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog__onStart$___twin___() {
        INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    public void closeDialog() {
        try {
            dismiss();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.di.ece3", "clodi", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    private void initView() {
        setContentView(R.layout.__res_0x7f0d0da2);
        WindowManager.LayoutParams attributes = getWindow().getAttributes();
        attributes.width = -1;
        attributes.height = -2;
        attributes.gravity = 80;
        getWindow().setAttributes(attributes);
        this.mTvCouponTitle = (TextView) findViewById(R.id.mz);
        this.mTvGrowAgoThreshold = (TextView) findViewById(R.id._2d6_res_0x7f0ab8af);
        this.mTvGrowAgoNum = (TextView) findViewById(R.id._2d7_res_0x7f0ab8b0);
        this.mTvGrowAfterThreshold = (TextView) findViewById(R.id._2d2_res_0x7f0ab8ab);
        this.mTvGrowAfterNum = (TextView) findViewById(R.id._2d3_res_0x7f0ab8ac);
        Button button = (Button) findViewById(R.id.cha);
        this.mBtnDirectObtain = button;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button, new ACListenerS79S0100000_42(this, 96));
        Button button2 = (Button) findViewById(R.id.cgs);
        this.mBtnToGrow = button2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(button2, new ACListenerS79S0100000_42(this, 97));
    }

    public void setEcCouponGrowClickListener(InterfaceC20722115w8 interfaceC20722115w8) {
        this.mClickListener = interfaceC20722115w8;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$0(View view) {
        InterfaceC20722115w8 interfaceC20722115w8 = this.mClickListener;
        if (interfaceC20722115w8 != null) {
            interfaceC20722115w8.LIZ();
        }
    }

    public ECEnterRoomCouponGrowDialog(Context context) {
        super(context);
        initView();
    }

    public static void INVOKESPECIAL_com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(ECEnterRoomCouponGrowDialog eCEnterRoomCouponGrowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eCEnterRoomCouponGrowDialog, false);
        }
        eCEnterRoomCouponGrowDialog.com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog__hide$___twin___();
    }

    public static void com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(ECEnterRoomCouponGrowDialog eCEnterRoomCouponGrowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eCEnterRoomCouponGrowDialog, true);
        }
        eCEnterRoomCouponGrowDialog.com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog__onStart$___twin___();
    }

    public static void com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(ECEnterRoomCouponGrowDialog eCEnterRoomCouponGrowDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(eCEnterRoomCouponGrowDialog, false);
        }
        eCEnterRoomCouponGrowDialog.com_bytedance_android_livesdk_livecommerce_dialog_ECEnterRoomCouponGrowDialog__onStop$___twin___();
    }

    public static ECEnterRoomCouponGrowDialog createDialog(Context context) {
        return new ECEnterRoomCouponGrowDialog(context, R.style.__res_0x7f12046f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initView$1(View view) {
        InterfaceC20722115w8 interfaceC20722115w8 = this.mClickListener;
        if (interfaceC20722115w8 != null) {
            interfaceC20722115w8.LIZIZ(this.mTaskTime);
        }
    }

    public void setCouponInfo(JSONObject jSONObject) {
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
            long jOptLong5 = jSONObjectLIZJ.optLong("task_time");
            this.mTaskTime = jOptLong5;
            long j = jOptLong3 + jOptLong;
            this.mTvCouponTitle.setText(createHintSpannable(jOptLong5, j));
            this.mTvGrowAgoNum.setText(String.valueOf(jOptLong));
            this.mTvGrowAfterNum.setText(String.valueOf(j));
            if (jSONObject2.optInt("coupon_type") == 26) {
                this.mTvGrowAgoThreshold.setText(String.format("满%s可用", Long.valueOf(jOptLong2)));
                this.mTvGrowAfterThreshold.setText(String.format("满%s可用", Long.valueOf(jOptLong2 + jOptLong4)));
            }
            this.mBtnDirectObtain.setText(String.format("直接领取%s元", Long.valueOf(jOptLong)));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.di.ece3", "secou1i", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public ECEnterRoomCouponGrowDialog(Context context, int i) {
        super(context, i);
        initView();
    }

    private SpannableStringBuilder createHintSpannable(long j, long j2) {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        try {
            spannableStringBuilder.append((CharSequence) "完成观看直播间");
            int length = spannableStringBuilder.length();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(j);
            sb.append("秒");
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-119723), length, spannableStringBuilder.length(), 33);
            spannableStringBuilder.append((CharSequence) "任务\n优惠券金额可膨胀至");
            int length2 = spannableStringBuilder.length();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(j2);
            sb2.append("元");
            spannableStringBuilder.append((CharSequence) StringBuilderCache.release(sb2));
            spannableStringBuilder.setSpan(new ForegroundColorSpan(-119723), length2, spannableStringBuilder.length(), 33);
            return spannableStringBuilder;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.di.ece3", "chinspa1", "java/lang/Exception", ProfileManager.VERSION);
            return spannableStringBuilder;
        }
    }

    public ECEnterRoomCouponGrowDialog(Context context, boolean z, DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
        initView();
    }
}
