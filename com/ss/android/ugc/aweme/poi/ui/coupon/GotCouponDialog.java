package com.ss.android.ugc.aweme.poi.ui.coupon;

import X.C10787043q;
import X.C1261570ipE;
import X.C160R;
import X.C207613165w;
import X.C818860VxZ;
import Y.ACListenerS79S0100000_42;
import android.app.Activity;
import android.app.Dialog;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.util.FontName;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.commercialize.coupon.model.CouponInfo;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.EnableUIActionAddFeMsgSetting;
import com.ss.android.ugc.aweme.legoImp.task.uiaction.UIActionUtil;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.widget.MerchantAvatarImageView;

/* loaded from: classes38.dex */
public class GotCouponDialog extends Dialog {
    public MerchantAvatarImageView avatarImageView;
    public RemoteImageView headImageIv;
    public ImageView headImageIvBg;
    public boolean inited;
    public C160R mViewModel;
    public DmtTextView merchantNameTv;
    public TextView tvCongrats;
    public TextView tvISee;
    public DmtTextView tvTitle;
    public View vMask;

    public void com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog__hide$___twin___() {
        super.hide();
    }

    public void com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog__onStart$___twin___() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(this);
    }

    public void com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog__onStop$___twin___() {
        super.onStop();
    }

    @Override // android.app.Dialog
    public void hide() {
        com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(this);
    }

    @Override // android.app.Dialog
    public void onStart() {
        com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(this);
    }

    @Override // android.app.Dialog
    public void onStop() {
        com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(this);
    }

    private void init() {
        this.inited = true;
        bindView();
        initViews();
        C160R c160r = this.mViewModel;
        if (c160r != null) {
            bindData(c160r);
        }
    }

    private void bindView() {
        this.headImageIv = (RemoteImageView) findViewById(R.id.kka);
        this.headImageIvBg = (ImageView) findViewById(R.id.kkb);
        this.vMask = findViewById(R.id._0zy_res_0x7f0aaf8e);
        this.avatarImageView = (MerchantAvatarImageView) findViewById(R.id.avatar_iv);
        this.merchantNameTv = (DmtTextView) findViewById(R.id.qr7);
        this.tvCongrats = (TextView) findViewById(R.id._10r_res_0x7f0ab5f6);
        this.tvISee = (TextView) findViewById(R.id._2f3_res_0x7f0ab8fc);
        this.tvTitle = (DmtTextView) findViewById(R.id.tv_title);
    }

    private void initViews() {
        float dimensionPixelOffset = getContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f070940);
        this.headImageIv.getHierarchy().setRoundingParams(RoundingParams.fromCornersRadii(dimensionPixelOffset, dimensionPixelOffset, 0.0f, 0.0f));
        this.headImageIv.getHierarchy().setPlaceholderImage(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f06095c)), ScalingUtils.ScaleType.CENTER_CROP);
        this.vMask.setBackground(new GradientDrawable(GradientDrawable.Orientation.TOP_BOTTOM, new int[]{0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060183)}));
        this.tvTitle.setFontType("");
        this.merchantNameTv.setFontType(FontName.BOLD);
        this.tvISee.setBackground(ViewUtils.LIZIZ(UnitUtils.dp2px(2.0d), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), R.color.__res_0x7f060156)));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.tvISee, new ACListenerS79S0100000_42(this, 55));
        C10787043q.LIZ(this.tvISee);
    }

    public GotCouponDialog(Activity activity) {
        super(activity, R.style.__res_0x7f120a0d);
    }

    public void show(C160R c160r) {
        bindData(c160r);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(this);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_onStart(Dialog dialog) {
        if (EnableUIActionAddFeMsgSetting.enable) {
            UIActionUtil.INSTANCE.callStartDialog(dialog);
        }
        super.onStart();
    }

    public static void com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_dialogHide(GotCouponDialog gotCouponDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(gotCouponDialog, false);
        }
        gotCouponDialog.com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog__hide$___twin___();
    }

    public static void com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStart(GotCouponDialog gotCouponDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(gotCouponDialog, true);
        }
        gotCouponDialog.com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog__onStart$___twin___();
    }

    public static void com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog_com_ss_android_ugc_aweme_lancet_jarvis_DialogVisibilityLancet_onDialogStop(GotCouponDialog gotCouponDialog) {
        if (C1261570ipE.LIZIZ()) {
            C818860VxZ.LIZ.LIZ(gotCouponDialog, false);
        }
        gotCouponDialog.com_ss_android_ugc_aweme_poi_ui_coupon_GotCouponDialog__onStop$___twin___();
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d28b5);
        init();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$initViews$0(View view) {
        dismiss();
        PoiStruct poiStruct = this.mViewModel.LIZJ;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_follow");
        eventMapBuilderNewBuilder.appendParam("enter_method", "click_publish");
        eventMapBuilderNewBuilder.appendParam("coupon_id", this.mViewModel.LIZIZ.getCouponId());
        eventMapBuilderNewBuilder.appendParam("poi_id", this.mViewModel.LIZ);
        C207613165w.LJ(poiStruct, "click_coupon_toast", eventMapBuilderNewBuilder);
    }

    private void bindData(C160R c160r) {
        this.mViewModel = c160r;
        if (!this.inited) {
            return;
        }
        CouponInfo couponInfo = c160r.LIZIZ;
        FrescoHelper.LJIIJJI(couponInfo.getHeadImageUrl(), this.headImageIv);
        FrescoHelper.LJIIJJI(couponInfo.getLogoImageUrl(), this.avatarImageView);
        if (couponInfo.isDefaultHeadImage()) {
            this.headImageIvBg.setVisibility(8);
        } else {
            this.headImageIvBg.setVisibility(0);
        }
        this.merchantNameTv.setText(couponInfo.getMerchantName());
        this.tvTitle.setText(couponInfo.getTitle());
    }
}
