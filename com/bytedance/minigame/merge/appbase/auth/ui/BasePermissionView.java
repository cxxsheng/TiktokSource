package com.bytedance.minigame.merge.appbase.auth.ui;

import X.C0XNL;
import android.app.Activity;
import android.graphics.Rect;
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
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.auth.ui.BaseView;
import com.bytedance.minigame.merge.appbase.auth.ui.view.CheckItemView;
import com.bytedance.minigame.merge.appbase.auth.ui.view.MaxWHRelativeLayout;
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
public abstract class BasePermissionView extends BaseView {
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
    public MaxWHRelativeLayout mRootContainer;
    public final AuthViewStyle mStyle;
    public TextView mSubTitle;
    public TextView mTitle;
    public LinearLayout mTitleContainer;
    public TextView mTvPrivacyPolicy;
    public TextView mTvPrivacyPolicyHint;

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

    public final FrameLayout getMContentContainer() {
        FrameLayout frameLayout = this.mContentContainer;
        if (frameLayout != null) {
            return frameLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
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

    public final TextView getMSubTitle() {
        TextView textView = this.mSubTitle;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mSubTitle");
        return null;
    }

    public final TextView getMTitle() {
        TextView textView = this.mTitle;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTitle");
        return null;
    }

    public final LinearLayout getMTitleContainer() {
        LinearLayout linearLayout = this.mTitleContainer;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTitleContainer");
        return null;
    }

    private final void measureAuthView() {
        MaxWHRelativeLayout maxWHRelativeLayout = this.mRootContainer;
        if (maxWHRelativeLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
            maxWHRelativeLayout = null;
        }
        TimonTransmit.android_view_View_post(maxWHRelativeLayout, new Runnable() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView.measureAuthView.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:39:0x00b7  */
            /* JADX WARN: Removed duplicated region for block: B:47:0x0136  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 377
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView.AnonymousClass1.run():void");
            }
        });
    }

    @Override // com.bytedance.minigame.merge.appbase.auth.ui.BaseView
    public View render() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.activity);
        View commonLayout = layoutInflaterFrom.inflate(R.layout.__res_0x7f0d2555, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbd);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "commonLayout.findViewByI…me_auth_dialog_container)");
        this.mRootContainer = (MaxWHRelativeLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "commonLayout.findViewByI…h_dialog_title_container)");
        setMTitleContainer((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.ra__res_0x7f0a72d4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "commonLayout.findViewByI…ame_auth_dialog_app_icon)");
        setMAppIcon((RoundedImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rba);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "commonLayout.findViewByI…ame_auth_dialog_app_name)");
        setMTitle((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "commonLayout.findViewByI…e_auth_dialog_title_hint)");
        setMSubTitle((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.rbe);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "commonLayout.findViewByI…dialog_content_container)");
        setMContentContainer((FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6);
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
        getMContentContainer().addView(renderSub(layoutInflaterFrom));
        measureAuthView();
        Intrinsics.checkNotNullExpressionValue(commonLayout, "commonLayout");
        return commonLayout;
    }

    private final void configView() {
        int i;
        LinearLayout linearLayout = null;
        if (this.property.authViewType == 4) {
            AuthDialogUtil.DialogStyle adjustSubscribeMsgPermissionDialogStyle = AuthDialogUtil.getAdjustSubscribeMsgPermissionDialogStyle(this.activity);
            MaxWHRelativeLayout maxWHRelativeLayout = this.mRootContainer;
            if (maxWHRelativeLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                maxWHRelativeLayout = null;
            }
            maxWHRelativeLayout.setMaxWidthAndHeight(adjustSubscribeMsgPermissionDialogStyle.getMaxWidth(), adjustSubscribeMsgPermissionDialogStyle.getMaxHeight());
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) getMContentContainer().getLayoutParams();
            if (layoutParams == null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMContentContainer(), new LinearLayout.LayoutParams(-1, 0, 1.0f));
            } else {
                layoutParams.height = 0;
                layoutParams.weight = 1.0f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getMContentContainer(), layoutParams);
            }
        } else {
            AuthDialogUtil.DialogStyle adjustMultiPermissionDialogStyle = AuthDialogUtil.getAdjustMultiPermissionDialogStyle(this.activity);
            MaxWHRelativeLayout maxWHRelativeLayout2 = this.mRootContainer;
            if (maxWHRelativeLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                maxWHRelativeLayout2 = null;
            }
            maxWHRelativeLayout2.setMaxWidthAndHeight(adjustMultiPermissionDialogStyle.getMaxWidth(), adjustMultiPermissionDialogStyle.getMaxHeight());
        }
        if (!TextUtils.isEmpty(this.property.appIconURL)) {
            String str = this.property.appIconURL;
            Intrinsics.checkNotNull(str);
            BdpLoadImageOptions bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(str));
            bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView$configView$loaderOptions$1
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
        getMTitle().setText(this.property.authTitleText);
        TextView mSubTitle = getMSubTitle();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(' ');
        sb.append(this.property.authSubTitleText);
        mSubTitle.setText(StringBuilderCache.release(sb));
        AuthViewProperty.PrivacyPolicyConfig privacyPolicyConfig = this.property.privacyPolicyConfig;
        if (privacyPolicyConfig != null) {
            LinearLayout linearLayout2 = this.mLlPrivacyPolicy;
            if (linearLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLlPrivacyPolicy");
                linearLayout2 = null;
            }
            UIUtils.setViewVisibility(linearLayout2, 0);
            if (!TextUtils.isEmpty(privacyPolicyConfig.customerText)) {
                TextView textView = this.mTvPrivacyPolicyHint;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvPrivacyPolicyHint");
                    textView = null;
                }
                textView.setText(privacyPolicyConfig.customerText);
            } else {
                TextView textView2 = this.mTvPrivacyPolicy;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvPrivacyPolicy");
                    textView2 = null;
                }
                String str2 = privacyPolicyConfig.appName;
                if (str2 == null) {
                    str2 = "";
                }
                textView2.setText(str2);
                TextView textView3 = this.mTvPrivacyPolicyHint;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTvPrivacyPolicyHint");
                    textView3 = null;
                }
                String string = privacyPolicyConfig.privacyPolicySuffix;
                if (string == null) {
                    string = UIUtils.getString(this.activity, R.string.__res_0x7f115c4d);
                }
                textView3.setText(string);
            }
            LinearLayout linearLayout3 = this.mLlPrivacyPolicy;
            if (linearLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLlPrivacyPolicy");
                linearLayout3 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(linearLayout3, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView$configView$1$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
                }

                public final void com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$1$1__onClick$___twin___(View view) {
                    BaseView.AuthViewEventListener mEventListener = this.this$0.getMEventListener();
                    if (mEventListener != null) {
                        mEventListener.onAuthEvent(AuthEvent.EVENT_PRIVACY_AGREEMENT_CLICK, null);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$1$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BasePermissionView$configView$1$1 basePermissionView$configView$1$1, View view) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(basePermissionView$configView$1$1, view);
                    } else {
                        OperateMonitor.onClick(view, basePermissionView$configView$1$1.getClass().getName());
                        com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(basePermissionView$configView$1$1, view);
                    }
                }

                public static void com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BasePermissionView$configView$1$1 basePermissionView$configView$1$1, View view) {
                    String simpleName;
                    basePermissionView$configView$1$1.com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$1$1__onClick$___twin___(view);
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(basePermissionView$configView$1$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.BasePermissionView$configView$1$1", "com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$1$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMAllowButton(), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView.configView.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$2__onClick$___twin___(View view) {
                if (BasePermissionView.this.getMSingleAuth()) {
                    PermissionInfoEntity permissionInfoEntity = BasePermissionView.this.property.permissionInfo.get(0);
                    AppAuthResultListener mResultListener = BasePermissionView.this.getMResultListener();
                    if (mResultListener != null) {
                        mResultListener.onGranted(CollectionsKt__CollectionsJVMKt.listOf(new AppAuthResultListener.PermissionEntity(permissionInfoEntity.permissionKey, true)), null);
                    }
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass2.getClass().getName());
                    com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view) {
                String simpleName;
                anonymousClass2.com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$2__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.BasePermissionView$configView$2", "com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMCancelButton(), new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView.configView.3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$3__onClick$___twin___(View view) {
                if (BasePermissionView.this.getMSingleAuth()) {
                    PermissionInfoEntity permissionInfoEntity = BasePermissionView.this.property.permissionInfo.get(0);
                    AppAuthResultListener mResultListener = BasePermissionView.this.getMResultListener();
                    if (mResultListener != null) {
                        mResultListener.onDenied(CollectionsKt__CollectionsJVMKt.listOf(new AppAuthResultListener.PermissionEntity(permissionInfoEntity.permissionKey, false)), null);
                    }
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$3_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass3.getClass().getName());
                    com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass3, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass3 anonymousClass3, View view) {
                String simpleName;
                anonymousClass3.com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$3__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.BasePermissionView$configView$3", "com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView2, new View.OnClickListener() { // from class: com.bytedance.minigame.merge.appbase.auth.ui.BasePermissionView.configView.4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$4__onClick$___twin___(View view) {
                BaseView.AuthViewEventListener mEventListener = BasePermissionView.this.getMEventListener();
                if (mEventListener != null) {
                    mEventListener.onAuthEvent(AuthEvent.EVENT_THIRD_PART_AUTHORIZE_CLICK, null);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$4_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass4.getClass().getName());
                    com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass4, view);
                }
            }

            public static void com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass4 anonymousClass4, View view) {
                String simpleName;
                anonymousClass4.com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$4__onClick$___twin___(view);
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
                    CatcherTrace.reportThrowable(e, "c.b.mi.me.app.aut.ui.BasePermissionView$configView$4", "com_bytedance_minigame_merge_appbase_auth_ui_BasePermissionView$configView$4_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        getMRememberChoiceCb().setCheckBoxBackgroundColor(this.mStyle.color.positiveColor, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.activity.getResources(), R.color.__res_0x7f0613d0));
        LinearLayout linearLayout4 = this.mBottomExtraContainer;
        if (linearLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBottomExtraContainer");
        } else {
            linearLayout = linearLayout4;
        }
        linearLayout.setVisibility(this.mStyle.layout.bottomLayoutVisibility);
        Rect rect = this.mStyle.layout.contentPadding;
        Intrinsics.checkNotNullExpressionValue(rect, "mStyle.layout.contentPadding");
        int i2 = this.property.authViewType;
        if ((i2 == 7 || i2 == 9) && !DevicesUtil.isScreenPortrait(this.activity)) {
            i = rect.top / 4;
        } else {
            i = rect.top / 2;
        }
        getMContentContainer().setPadding((int) UIUtils.dip2Px(this.activity, rect.left), (int) UIUtils.dip2Px(this.activity, rect.top), (int) UIUtils.dip2Px(this.activity, rect.right), ((int) UIUtils.dip2Px(this.activity, i)) + getMContentContainer().getPaddingBottom());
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

    public final void setMContentContainer(FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<set-?>");
        this.mContentContainer = frameLayout;
    }

    public final void setMRememberChoiceCb(CheckItemView checkItemView) {
        Intrinsics.checkNotNullParameter(checkItemView, "<set-?>");
        this.mRememberChoiceCb = checkItemView;
    }

    public final void setMRememberChoiceContainer(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.mRememberChoiceContainer = linearLayout;
    }

    public final void setMSubTitle(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mSubTitle = textView;
    }

    public final void setMTitle(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mTitle = textView;
    }

    public final void setMTitleContainer(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.mTitleContainer = linearLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasePermissionView(Activity activity, AuthViewProperty property) {
        super(activity, property);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        AuthViewStyle authViewStyle = property.style;
        Intrinsics.checkNotNullExpressionValue(authViewStyle, "property.style");
        this.mStyle = authViewStyle;
    }
}
