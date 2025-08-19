package com.bytedance.minigame.merge.appbase.auth.ui;

import X.C0XNL;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewStyle;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.auth.ui.BaseView;
import com.bytedance.minigame.merge.appbase.auth.ui.view.CheckItemView;
import com.bytedance.minigame.merge.appbase.auth.ui.view.MaxWHLinearLayout;
import com.bytedance.minigame.merge.appbase.auth.util.AuthDialogUtil;
import com.bytedance.minigame.merge.appbase.ui.image.RoundedImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public abstract class BaseAuthView extends BaseView {
    public TextView mAllowButton;
    public RoundedImageView mAppIcon;
    public LinearLayout mBottomContainer;
    public LinearLayout mBottomExtraContainer;
    public TextView mCancelButton;
    public FrameLayout mContentContainer;
    public LinearLayout mInnerTitleContainer;
    public ImageView mIvPrivacyProtected;
    public LinearLayout mLlPrivacyPolicy;
    public CheckItemView mRememberChoiceCb;
    public LinearLayout mRememberChoiceContainer;
    public MaxWHLinearLayout mRootContainer;
    public final AuthViewStyle mStyle;
    public TextView mSubTitle;
    public TextView mTitle;
    public LinearLayout mTitleContainer;
    public TextView mTvPrivacyPolicy;
    public TextView mTvPrivacyPolicyHint;

    /* loaded from: classes9.dex */
    public interface AuthViewEventListener {
        void onAuthEvent(AuthEvent authEvent, String str);
    }

    public abstract View renderSub(LayoutInflater layoutInflater);

    public final AuthViewStyle getMStyle() {
        return this.mStyle;
    }

    public final TextView getMAllowButton() {
        TextView textView = this.mAllowButton;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAllowButton");
        return null;
    }

    public final RoundedImageView getMAppIcon() {
        RoundedImageView roundedImageView = this.mAppIcon;
        if (roundedImageView != null) {
            return roundedImageView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAppIcon");
        return null;
    }

    public final TextView getMCancelButton() {
        TextView textView = this.mCancelButton;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mCancelButton");
        return null;
    }

    public final CheckItemView getMRememberChoiceCb() {
        CheckItemView checkItemView = this.mRememberChoiceCb;
        if (checkItemView != null) {
            return checkItemView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRememberChoiceCb");
        return null;
    }

    public final LinearLayout getMRememberChoiceContainer() {
        LinearLayout linearLayout = this.mRememberChoiceContainer;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRememberChoiceContainer");
        return null;
    }

    private final void measureAuthView() {
        MaxWHLinearLayout maxWHLinearLayout = this.mRootContainer;
        if (maxWHLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
            maxWHLinearLayout = null;
        }
        TimonTransmit.android_view_View_post(maxWHLinearLayout, new Runnable() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.BaseAuthView.measureAuthView.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:38:0x00b6  */
            /* JADX WARN: Removed duplicated region for block: B:41:0x00c4  */
            /* JADX WARN: Removed duplicated region for block: B:44:0x00d9  */
            /* JADX WARN: Removed duplicated region for block: B:58:0x0111  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 340
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.auth.ui.BaseAuthView.AnonymousClass1.run():void");
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.ui.BaseView
    public View render() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.activity);
        FrameLayout frameLayout = null;
        View commonLayout = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d2552, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "commonLayout.findViewByI…me_auth_dialog_container)");
        this.mRootContainer = (MaxWHLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "commonLayout.findViewByI…h_dialog_title_container)");
        this.mTitleContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.ra__res_0x7f0a72d4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "commonLayout.findViewByI…ame_auth_dialog_app_icon)");
        setMAppIcon((RoundedImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rba);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "commonLayout.findViewByI…ame_auth_dialog_app_name)");
        this.mTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "commonLayout.findViewByI…e_auth_dialog_title_hint)");
        this.mSubTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "commonLayout.findViewByI…dialog_content_container)");
        this.mContentContainer = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "commonLayout.findViewByI…_dialog_bottom_container)");
        this.mBottomContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.ra6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "commonLayout.findViewByI…_always_choice_container)");
        setMRememberChoiceContainer((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.ra7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "commonLayout.findViewByI…_auth_always_choice_item)");
        setMRememberChoiceCb((CheckItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.ra__res_0x7f0a72d3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "commonLayout.findViewByI…nigame_auth_dialog_allow)");
        setMAllowButton((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "commonLayout.findViewByI…igame_auth_dialog_cancel)");
        setMCancelButton((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.ra8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "commonLayout.findViewByI…h_bottom_extra_container)");
        this.mBottomExtraContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "commonLayout.findViewByI…ermission_privacy_policy)");
        this.mLlPrivacyPolicy = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "commonLayout.findViewByI…_privacy_policy_app_name)");
        this.mTvPrivacyPolicy = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rcj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "commonLayout.findViewByI…m_tv_privacy_policy_hint)");
        this.mTvPrivacyPolicyHint = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "commonLayout.findViewByI…_auth_ll_title_container)");
        this.mInnerTitleContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "commonLayout.findViewByI…auth_iv_privacy_protocol)");
        this.mIvPrivacyProtected = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        configView();
        adjustMultiPermissionDialogStyle();
        View viewRenderSub = renderSub(layoutInflaterFrom);
        FrameLayout frameLayout2 = this.mContentContainer;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
        } else {
            frameLayout = frameLayout2;
        }
        frameLayout.addView(viewRenderSub);
        Intrinsics.checkNotNullExpressionValue(commonLayout, "commonLayout");
        return commonLayout;
    }

    private final void configView() {
        FrameLayout frameLayout = null;
        if (this.property.authViewType == 4) {
            AuthDialogUtil.DialogStyle adjustSubscribeMsgPermissionDialogStyle = AuthDialogUtil.getAdjustSubscribeMsgPermissionDialogStyle(this.activity);
            MaxWHLinearLayout maxWHLinearLayout = this.mRootContainer;
            if (maxWHLinearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                maxWHLinearLayout = null;
            }
            maxWHLinearLayout.setMaxWidthAndHeight(adjustSubscribeMsgPermissionDialogStyle.getMaxWidth(), adjustSubscribeMsgPermissionDialogStyle.getMaxHeight());
            FrameLayout frameLayout2 = this.mContentContainer;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
                frameLayout2 = null;
            }
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) frameLayout2.getLayoutParams();
            if (layoutParams == null) {
                LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                FrameLayout frameLayout3 = this.mContentContainer;
                if (frameLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
                    frameLayout3 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout3, layoutParams2);
            } else {
                layoutParams.height = 0;
                layoutParams.weight = 1.0f;
                FrameLayout frameLayout4 = this.mContentContainer;
                if (frameLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
                    frameLayout4 = null;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout4, layoutParams);
            }
        } else {
            AuthDialogUtil.DialogStyle adjustMultiPermissionDialogStyle = AuthDialogUtil.getAdjustMultiPermissionDialogStyle(this.activity);
            MaxWHLinearLayout maxWHLinearLayout2 = this.mRootContainer;
            if (maxWHLinearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                maxWHLinearLayout2 = null;
            }
            maxWHLinearLayout2.setMaxWidthAndHeight(adjustMultiPermissionDialogStyle.getMaxWidth(), adjustMultiPermissionDialogStyle.getMaxHeight());
        }
        if (!TextUtils.isEmpty(this.property.appIconURL)) {
            String str = this.property.appIconURL;
            Intrinsics.checkNotNull(str);
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(str));
            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.BaseAuthView$configView$loaderOptions$1
                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public void onSuccess() {
                }

                @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
                public void onFail(Exception e) {
                    Intrinsics.checkNotNullParameter(e, "e");
                    this.this$0.getMAppIcon().setVisibility(8);
                }
            });
            bdpLoadImageOptions.into(getMAppIcon());
            ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.activity, bdpLoadImageOptions);
        } else {
            getMAppIcon().setVisibility(8);
        }
        getMAppIcon().setBorderColor(-1);
        getMAppIcon().setBorderWidth(UIUtils.dip2Px(this.activity, 2.0f));
        AuthViewStyle.CornerRadius cornerRadius = this.mStyle.cornerRadius;
        Intrinsics.checkNotNullExpressionValue(cornerRadius, "mStyle.cornerRadius");
        if (cornerRadius.isRatioOval(cornerRadius.appLogoCornerRadiusRatio)) {
            getMAppIcon().setIsOval(true);
        } else {
            getMAppIcon().setCornerRadius((int) (getMAppIcon().getLayoutParams().height * cornerRadius.appLogoCornerRadiusRatio));
        }
        TextView textView = this.mTitle;
        if (textView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTitle");
            textView = null;
        }
        textView.setText(this.property.authTitleText);
        TextView textView2 = this.mSubTitle;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSubTitle");
            textView2 = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(this.property.authSubTitleText);
        textView2.setText(StringBuilderCache.release(sb));
        AuthViewProperty.PrivacyPolicyConfig privacyPolicyConfig = this.property.privacyPolicyConfig;
        if (privacyPolicyConfig != null) {
            LinearLayout linearLayout = this.mLlPrivacyPolicy;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLlPrivacyPolicy");
                linearLayout = null;
            }
            UIUtils.setViewVisibility(linearLayout, 0);
            if (!TextUtils.isEmpty(privacyPolicyConfig.customerText)) {
                TextView textView3 = this.mTvPrivacyPolicyHint;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvPrivacyPolicyHint");
                    textView3 = null;
                }
                textView3.setText(privacyPolicyConfig.customerText);
            } else {
                TextView textView4 = this.mTvPrivacyPolicy;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvPrivacyPolicy");
                    textView4 = null;
                }
                String str2 = privacyPolicyConfig.appName;
                if (str2 == null) {
                    str2 = "";
                }
                textView4.setText(str2);
                TextView textView5 = this.mTvPrivacyPolicyHint;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvPrivacyPolicyHint");
                    textView5 = null;
                }
                String string = privacyPolicyConfig.privacyPolicySuffix;
                if (string == null) {
                    string = UIUtils.getString(this.activity, R.string.__res_0x7f115c4d);
                }
                textView5.setText(string);
            }
            LinearLayout linearLayout2 = this.mLlPrivacyPolicy;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLlPrivacyPolicy");
                linearLayout2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout2, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.BaseAuthView$configView$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$1$1__onClick$___twin___(View view) {
                    BaseView.AuthViewEventListener mEventListener = this.this$0.getMEventListener();
                    if (mEventListener != null) {
                        mEventListener.onAuthEvent(AuthEvent.EVENT_PRIVACY_AGREEMENT_CLICK, null);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BaseAuthView$configView$1$1 baseAuthView$configView$1$1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(baseAuthView$configView$1$1, view);
                    } else {
                        OperateMonitor.onClick(view, baseAuthView$configView$1$1.getClass().getName());
                        com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(baseAuthView$configView$1$1, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BaseAuthView$configView$1$1 baseAuthView$configView$1$1, View view) {
                    String simpleName;
                    baseAuthView$configView$1$1.com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$1$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(baseAuthView$configView$1$1.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.BaseAuthView$configView$1$1", "com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMAllowButton(), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.BaseAuthView.configView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$2__onClick$___twin___(View view) {
                if (BaseAuthView.this.getMSingleAuth()) {
                    PermissionInfoEntity permissionInfoEntity = BaseAuthView.this.property.permissionInfo.get(0);
                    AppAuthResultListener mResultListener = BaseAuthView.this.getMResultListener();
                    if (mResultListener != null) {
                        mResultListener.onGranted(CollectionsKt__CollectionsJVMKt.listOf(new AppAuthResultListener.PermissionEntity(permissionInfoEntity.permissionKey, true)), null);
                    }
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(anonymousClass2.toString());
                        sb2.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.BaseAuthView$configView$2", "com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        getMAllowButton().setText(this.property.allowText);
        getMAllowButton().setTextColor(this.mStyle.color.positiveTextColor);
        Drawable background = getMAllowButton().getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        gradientDrawable.setCornerRadius(this.mStyle.cornerRadius.buttonCornerRadius);
        gradientDrawable.setColor(this.mStyle.color.positiveBackgroundColor);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMCancelButton(), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.BaseAuthView.configView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$3__onClick$___twin___(View view) {
                if (BaseAuthView.this.getMSingleAuth()) {
                    PermissionInfoEntity permissionInfoEntity = BaseAuthView.this.property.permissionInfo.get(0);
                    AppAuthResultListener mResultListener = BaseAuthView.this.getMResultListener();
                    if (mResultListener != null) {
                        mResultListener.onDenied(CollectionsKt__CollectionsJVMKt.listOf(new AppAuthResultListener.PermissionEntity(permissionInfoEntity.permissionKey, false)), null);
                    }
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                    com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                String simpleName;
                anonymousClass3.com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$3__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(anonymousClass3.toString());
                        sb2.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.BaseAuthView$configView$3", "com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        getMCancelButton().setText(this.property.cancelText);
        getMCancelButton().setTextColor(this.mStyle.color.negativeTextColor);
        Drawable background2 = getMCancelButton().getBackground();
        Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable2 = (GradientDrawable) background2;
        gradientDrawable2.setCornerRadius(this.mStyle.cornerRadius.buttonCornerRadius);
        gradientDrawable2.setColor(this.mStyle.color.negativeBackgroundColor);
        ImageView imageView = this.mIvPrivacyProtected;
        if (imageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvPrivacyProtected");
            imageView = null;
        }
        imageView.setVisibility(this.mStyle.layout.thirdPartAuthorityVisibility);
        ImageView imageView2 = this.mIvPrivacyProtected;
        if (imageView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvPrivacyProtected");
            imageView2 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.BaseAuthView.configView.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$4__onClick$___twin___(View view) {
                BaseView.AuthViewEventListener mEventListener = BaseAuthView.this.getMEventListener();
                if (mEventListener != null) {
                    mEventListener.onAuthEvent(AuthEvent.EVENT_THIRD_PART_AUTHORIZE_CLICK, null);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass4.getClass().getName());
                    com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                String simpleName;
                anonymousClass4.com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$4__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(System.currentTimeMillis());
                        sb2.append(",2,");
                        sb2.append(anonymousClass4.toString());
                        sb2.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb2.append(simpleName);
                        sb2.append(',');
                        sb2.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb2.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.BaseAuthView$configView$4", "com_bytedance_minigame_merge_appbase_auth_ui_BaseAuthView$configView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        getMRememberChoiceCb().setCheckBoxBackgroundColor(this.mStyle.color.positiveColor, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.activity.getResources(), R.color.__res_0x7f0613d0));
        LinearLayout linearLayout3 = this.mBottomExtraContainer;
        if (linearLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomExtraContainer");
            linearLayout3 = null;
        }
        linearLayout3.setVisibility(this.mStyle.layout.bottomLayoutVisibility);
        Intrinsics.checkNotNullExpressionValue(this.mStyle.layout.contentPadding, "mStyle.layout.contentPadding");
        FrameLayout frameLayout5 = this.mContentContainer;
        if (frameLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
            frameLayout5 = null;
        }
        int iDip2Px = (int) UIUtils.dip2Px(this.activity, r6.left);
        int iDip2Px2 = (int) UIUtils.dip2Px(this.activity, r6.top);
        int iDip2Px3 = (int) UIUtils.dip2Px(this.activity, r6.right);
        int iDip2Px4 = (int) UIUtils.dip2Px(this.activity, r6.bottom);
        FrameLayout frameLayout6 = this.mContentContainer;
        if (frameLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
        } else {
            frameLayout = frameLayout6;
        }
        frameLayout5.setPadding(iDip2Px, iDip2Px2, iDip2Px3, iDip2Px4 + frameLayout.getPaddingBottom());
    }

    public final void setMAllowButton(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mAllowButton = textView;
    }

    public final void setMAppIcon(RoundedImageView roundedImageView) {
        Intrinsics.checkNotNullParameter(roundedImageView, "<set-?>");
        this.mAppIcon = roundedImageView;
    }

    public final void setMCancelButton(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mCancelButton = textView;
    }

    public final void setMRememberChoiceCb(CheckItemView checkItemView) {
        Intrinsics.checkNotNullParameter(checkItemView, "<set-?>");
        this.mRememberChoiceCb = checkItemView;
    }

    public final void setMRememberChoiceContainer(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.mRememberChoiceContainer = linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseAuthView(Activity activity, AuthViewProperty property) {
        super(activity, property);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        AuthViewStyle authViewStyle = property.style;
        Intrinsics.checkNotNullExpressionValue(authViewStyle, "property.style");
        this.mStyle = authViewStyle;
    }
}
