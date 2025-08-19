package com.ss.android.ugc.aweme.face2face.bottomdialog;

import Y.ACListenerS41S0200000_29;
import android.app.Dialog;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.facebook.drawee.view.SimpleDraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.AvatarWithBorderView;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.profile.model.F2fCouponInfo;
import com.ss.android.ugc.aweme.profile.model.User;

/* loaded from: classes24.dex */
public abstract class Face2FaceBottomDialogFragment extends BottomSheetDialogFragment implements SceneInterface {
    public static final int BTN_ACTIVITY_IID = 2131376206;
    public static final int BTN_ACTIVITY_RID = 2131563245;
    public static final int BTN_DEFAULT_IID = 2131376218;
    public static final int BTN_DEFAULT_RID = 2131563247;
    public int mBtnInflatedId;
    public String mBtnJumpSchema;
    public int mBtnLayoutResId;
    public F2fCouponInfo mF2fCouponInfo;
    public ImageView mFaceTwoFaceDialogClose;
    public ImmersionBar mImmersionBar;
    public Boolean mIsActivityStyle = Boolean.FALSE;
    public Boolean mIsCouponRunOut = Boolean.TRUE;
    public View mMainBtn;
    public DialogInterface.OnDismissListener mOnDismissListener;
    public AvatarWithBorderView mSecondUserImage;
    public AvatarWithBorderView mUserHeaderImage;
    public DmtTextView mUserNameText;
    public DmtTextView mUserNameTextInfo;

    public abstract void doMorePreparationsIfNeeded();

    public abstract void entityMainButton(View view);

    public abstract String getFlag();

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/face2face/bottomdialog/Face2FaceBottomDialogFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "Face2FaceBottomDialogFragment";
    }

    public abstract void initMoreViewIfNeeded(View view);

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        if (!SimpleLocationHelper.Companion.isLocationPermissionsGranted()) {
            dismissAllowingStateLoss();
        }
    }

    public void initData() {
        this.mBtnInflatedId = getArguments().getInt("btn_inflated_id");
        this.mBtnLayoutResId = getArguments().getInt("btn_layout_res_id");
    }

    public void initActivityData() {
        this.mIsActivityStyle = Boolean.valueOf(getArguments().getBoolean("is_activity_style"));
        this.mBtnJumpSchema = getArguments().getString("btn_jump_schema");
        this.mF2fCouponInfo = (F2fCouponInfo) getArguments().getSerializable("f2f_coupon_info");
        this.mIsCouponRunOut = Boolean.valueOf(getArguments().getBoolean("is_coupon_run_out"));
    }

    public final void setOnDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R.style.__res_0x7f1207dd);
    }

    public static void defaultStyleBuildHelper(Bundle bundle) {
        bundle.putInt("btn_inflated_id", BTN_DEFAULT_IID);
        bundle.putInt("btn_layout_res_id", BTN_DEFAULT_RID);
        bundle.putBoolean("is_activity_style", false);
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
        DialogInterface.OnDismissListener onDismissListener = this.mOnDismissListener;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialogInterface);
        }
        ImmersionBar immersionBar = this.mImmersionBar;
        if (immersionBar != null) {
            immersionBar.destroy();
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public final Dialog onCreateDialog(Bundle bundle) {
        AppCompatDialog appCompatDialog = (AppCompatDialog) super.onCreateDialog(bundle);
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d12f2, null);
        initData();
        initView(viewInflate, getArguments().getInt("btn_inflated_id"), getArguments().getInt("btn_layout_res_id"));
        appCompatDialog.getWindow().getAttributes().windowAnimations = R.style.__res_0x7f1207e0;
        appCompatDialog.setContentView(viewInflate);
        appCompatDialog.setCanceledOnTouchOutside(true);
        ImmersionBar immersionBarWith = ImmersionBar.with(this, appCompatDialog);
        immersionBarWith.transparentBar();
        this.mImmersionBar = immersionBarWith;
        immersionBarWith.init();
        doMorePreparationsIfNeeded();
        return appCompatDialog;
    }

    public void bindActivityMainButton(View view, User user) {
        if (this.mF2fCouponInfo == null) {
            return;
        }
        TextView textView = (TextView) ViewCompat.requireViewById(view, R.id.h54);
        TextView textView2 = (TextView) ViewCompat.requireViewById(view, R.id.h53);
        TextView textView3 = (TextView) ViewCompat.requireViewById(view, R.id.h51);
        View viewRequireViewById = ViewCompat.requireViewById(view, R.id.h5z);
        SimpleDraweeView simpleDraweeView = (SimpleDraweeView) ViewCompat.requireViewById(view, R.id.h52);
        textView.setText(this.mF2fCouponInfo.getName());
        textView2.setText(this.mF2fCouponInfo.getDesc());
        textView3.setText(this.mF2fCouponInfo.getBtnTxt());
        FrescoHelper.bindImage(simpleDraweeView, this.mF2fCouponInfo.getImageUrl());
        if (this.mF2fCouponInfo.getBackgroudColor() != null && !this.mF2fCouponInfo.getBackgroudColor().isEmpty()) {
            viewRequireViewById.getBackground().setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(this.mF2fCouponInfo.getBackgroudColor()), PorterDuff.Mode.OVERLAY);
        } else {
            viewRequireViewById.getBackground().setColorFilter(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060000), PorterDuff.Mode.OVERLAY);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView3, new ACListenerS41S0200000_29(user, this, 14));
    }

    private View inflateBtn(View view, int i, int i2) {
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h57);
        viewStub.setInflatedId(i);
        viewStub.setLayoutResource(i2);
        return viewStub.inflate();
    }

    public static void activityStyleBuildHelper(Bundle bundle, F2fCouponInfo f2fCouponInfo, boolean z) {
        bundle.putBoolean("is_coupon_run_out", z);
        bundle.putBoolean("is_activity_style", true);
        if (z) {
            bundle.putInt("btn_inflated_id", BTN_DEFAULT_IID);
            bundle.putInt("btn_layout_res_id", BTN_DEFAULT_RID);
            return;
        }
        bundle.putInt("btn_inflated_id", BTN_ACTIVITY_IID);
        bundle.putInt("btn_layout_res_id", BTN_ACTIVITY_RID);
        bundle.putSerializable("f2f_coupon_info", f2fCouponInfo);
        if (f2fCouponInfo == null) {
            return;
        }
        bundle.putString("btn_jump_schema", f2fCouponInfo.getSchema());
    }

    private void initView(View view, int i, int i2) {
        this.mUserHeaderImage = (AvatarWithBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._30__res_0x7f0ac2a8);
        AvatarWithBorderView avatarWithBorderView = (AvatarWithBorderView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xk9);
        this.mSecondUserImage = avatarWithBorderView;
        avatarWithBorderView.setVisibility(8);
        this.mUserNameText = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._32n_res_0x7f0ac2e0);
        this.mUserNameTextInfo = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._32o_res_0x7f0ac2e1);
        this.mFaceTwoFaceDialogClose = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h6a);
        View viewInflateBtn = inflateBtn(view, i, i2);
        this.mMainBtn = viewInflateBtn;
        entityMainButton(viewInflateBtn);
        initMoreViewIfNeeded(view);
    }
}
