package com.tt.miniapp.permission.ui;

import X.C0XNL;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.ClickableSpan;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.auth.constant.AuthEvent;
import com.bytedance.bdp.appbase.auth.contextservice.AuthorizationService;
import com.bytedance.bdp.appbase.auth.ui.entity.AppAuthResultListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewEventListener;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewProperty;
import com.bytedance.bdp.appbase.auth.ui.entity.AuthViewStyle;
import com.bytedance.bdp.appbase.auth.ui.entity.PermissionInfoEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.ui.image.RoundedImageView;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.bdp.serviceapi.defaults.ui.model.BdpLoadImageOptions;
import com.bytedance.bdp.serviceapi.hostimpl.ui.BdpImageService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.permission.AuthDialogUtil;
import com.tt.miniapp.permission.jointauth.JointAuthorizeService;
import com.tt.miniapp.permission.ui.view.CheckItemView;
import com.tt.miniapp.permission.ui.view.MaxWHLinearLayout;
import defpackage.v2;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public abstract class BaseNativeAuthView extends BaseAuthView {
    public static final Companion Companion = new Companion();
    public final ClickableSpan agreementGuidanceClickableSpan;
    public CheckItemView mAgreementCb;
    public LinearLayout mAgreementContainer;
    public TextView mAllowButton;
    public RoundedImageView mAppIcon;
    public LinearLayout mButtonContainer;
    public TextView mCancelButton;
    public ScrollView mContentContainer;
    public TextView mCustomTextButton;
    public CheckItemView mFeedShowCb;
    public LinearLayout mFeedShowContainer;
    public LinearLayout mInnerTitleContainer;
    public View mIvThirdPartAuthority;
    public LinearLayout mOperationContainer;
    public CheckItemView mRememberChoiceCb;
    public LinearLayout mRememberChoiceContainer;
    public LinearLayout mRightFeedShowDetail;
    public MaxWHLinearLayout mRootContainer;
    public boolean mSingleAuth;
    public final AuthViewStyle mStyle;
    public TextView mSubTitle;
    public TextView mTitle;
    public LinearLayout mTitleContainer;
    public boolean shouldRestrictContainerHeight;

    public static final class Companion {
    }

    public abstract View renderContentView(LayoutInflater layoutInflater);

    public final ClickableSpan getAgreementGuidanceClickableSpan() {
        return this.agreementGuidanceClickableSpan;
    }

    public final AuthViewStyle getMStyle() {
        return this.mStyle;
    }

    public final boolean getShouldRestrictContainerHeight() {
        return this.shouldRestrictContainerHeight;
    }

    @Override // com.tt.miniapp.permission.ui.BaseAuthView
    public void setCancel() {
        getMCancelButton().performClick();
    }

    public final CheckItemView getMAgreementCb() {
        CheckItemView checkItemView = this.mAgreementCb;
        if (checkItemView != null) {
            return checkItemView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mAgreementCb");
        return null;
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

    public final TextView getMCustomTextButton() {
        TextView textView = this.mCustomTextButton;
        if (textView != null) {
            return textView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mCustomTextButton");
        return null;
    }

    public final CheckItemView getMFeedShowCb() {
        CheckItemView checkItemView = this.mFeedShowCb;
        if (checkItemView != null) {
            return checkItemView;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFeedShowCb");
        return null;
    }

    public final LinearLayout getMFeedShowContainer() {
        LinearLayout linearLayout = this.mFeedShowContainer;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mFeedShowContainer");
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

    public final LinearLayout getMRightFeedShowDetail() {
        LinearLayout linearLayout = this.mRightFeedShowDetail;
        if (linearLayout != null) {
            return linearLayout;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRightFeedShowDetail");
        return null;
    }

    @Override // com.tt.miniapp.permission.ui.BaseAuthView
    public void setAllow() {
        getMAgreementCb().setChecked(true);
        getMAllowButton().performClick();
    }

    private final void measureAuthView() {
        MaxWHLinearLayout maxWHLinearLayout = this.mRootContainer;
        if (maxWHLinearLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
            maxWHLinearLayout = null;
        }
        TimonTransmit.android_view_View_post(maxWHLinearLayout, new Runnable() { // from class: com.tt.miniapp.permission.ui.BaseNativeAuthView.measureAuthView.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LinearLayout linearLayout = BaseNativeAuthView.this.mOperationContainer;
                TextView textView = null;
                if (linearLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mOperationContainer");
                    linearLayout = null;
                }
                MaxWHLinearLayout maxWHLinearLayout2 = BaseNativeAuthView.this.mRootContainer;
                if (maxWHLinearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                    maxWHLinearLayout2 = null;
                }
                linearLayout.measure(View.MeasureSpec.makeMeasureSpec(maxWHLinearLayout2.getMeasuredWidth(), Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
                ScrollView scrollView = BaseNativeAuthView.this.mContentContainer;
                if (scrollView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
                    scrollView = null;
                }
                ViewGroup.LayoutParams layoutParams = scrollView.getLayoutParams();
                if (BaseNativeAuthView.this.getShouldRestrictContainerHeight()) {
                    MaxWHLinearLayout maxWHLinearLayout3 = BaseNativeAuthView.this.mRootContainer;
                    if (maxWHLinearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                        maxWHLinearLayout3 = null;
                    }
                    int measuredHeight = maxWHLinearLayout3.getMeasuredHeight();
                    LinearLayout linearLayout2 = BaseNativeAuthView.this.mTitleContainer;
                    if (linearLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mTitleContainer");
                        linearLayout2 = null;
                    }
                    int measuredHeight2 = measuredHeight - linearLayout2.getMeasuredHeight();
                    LinearLayout linearLayout3 = BaseNativeAuthView.this.mOperationContainer;
                    if (linearLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mOperationContainer");
                        linearLayout3 = null;
                    }
                    layoutParams.height = measuredHeight2 - linearLayout3.getMeasuredHeight();
                    ScrollView scrollView2 = BaseNativeAuthView.this.mContentContainer;
                    if (scrollView2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
                        scrollView2 = null;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(scrollView2, layoutParams);
                }
                Object[] objArr = new Object[1];
                StringBuilder sb = new StringBuilder("content container height:");
                sb.append(layoutParams.height);
                sb.append(" = ");
                MaxWHLinearLayout maxWHLinearLayout4 = BaseNativeAuthView.this.mRootContainer;
                if (maxWHLinearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                    maxWHLinearLayout4 = null;
                }
                sb.append(maxWHLinearLayout4.getMeasuredHeight());
                sb.append(" - ");
                LinearLayout linearLayout4 = BaseNativeAuthView.this.mTitleContainer;
                if (linearLayout4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTitleContainer");
                    linearLayout4 = null;
                }
                sb.append(linearLayout4.getMeasuredHeight());
                sb.append(" - ");
                LinearLayout linearLayout5 = BaseNativeAuthView.this.mOperationContainer;
                if (linearLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mOperationContainer");
                    linearLayout5 = null;
                }
                sb.append(linearLayout5.getMeasuredHeight());
                sb.append("\nroot container height:");
                MaxWHLinearLayout maxWHLinearLayout5 = BaseNativeAuthView.this.mRootContainer;
                if (maxWHLinearLayout5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                    maxWHLinearLayout5 = null;
                }
                sb.append(maxWHLinearLayout5.getMeasuredHeight());
                sb.append("\ntitle container height:");
                LinearLayout linearLayout6 = BaseNativeAuthView.this.mTitleContainer;
                if (linearLayout6 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTitleContainer");
                    linearLayout6 = null;
                }
                sb.append(linearLayout6.getMeasuredHeight());
                sb.append("\noperation container height:");
                LinearLayout linearLayout7 = BaseNativeAuthView.this.mOperationContainer;
                if (linearLayout7 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mOperationContainer");
                    linearLayout7 = null;
                }
                sb.append(linearLayout7.getMeasuredHeight());
                sb.append(" = remember(");
                sb.append(BaseNativeAuthView.this.getMRememberChoiceContainer().getMeasuredHeight());
                sb.append(") + feedShow(");
                sb.append(BaseNativeAuthView.this.getMFeedShowContainer().getMeasuredHeight());
                sb.append(") + protocol(");
                LinearLayout linearLayout8 = BaseNativeAuthView.this.mAgreementContainer;
                if (linearLayout8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAgreementContainer");
                    linearLayout8 = null;
                }
                sb.append(linearLayout8.getMeasuredHeight());
                sb.append(") + button(");
                LinearLayout linearLayout9 = BaseNativeAuthView.this.mButtonContainer;
                if (linearLayout9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mButtonContainer");
                    linearLayout9 = null;
                }
                sb.append(linearLayout9.getMeasuredHeight());
                sb.append(") + notAsk(");
                sb.append(BaseNativeAuthView.this.getMCustomTextButton().getMeasuredHeight());
                sb.append(")+ paddingVertical(20dp+20dp -> ");
                sb.append((int) UIUtils.dip2Px(BaseNativeAuthView.this.activity, 40.0f));
                sb.append("px)");
                objArr[0] = sb.toString();
                BdpLogger.i("BaseNativeAuthView", objArr);
                TextView textView2 = BaseNativeAuthView.this.mTitle;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTitle");
                    textView2 = null;
                }
                LinearLayout linearLayout10 = BaseNativeAuthView.this.mInnerTitleContainer;
                if (linearLayout10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mInnerTitleContainer");
                    linearLayout10 = null;
                }
                int measuredWidth = linearLayout10.getMeasuredWidth();
                TextView textView3 = BaseNativeAuthView.this.mSubTitle;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSubTitle");
                    textView3 = null;
                }
                textView2.setMaxWidth(measuredWidth - textView3.getMeasuredWidth());
                TextView textView4 = BaseNativeAuthView.this.mTitle;
                if (textView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTitle");
                    textView4 = null;
                }
                ViewGroup.LayoutParams layoutParams2 = textView4.getLayoutParams();
                layoutParams2.width = -2;
                TextView textView5 = BaseNativeAuthView.this.mTitle;
                if (textView5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTitle");
                } else {
                    textView = textView5;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams2);
            }
        });
    }

    public void onAllowButtonClick() {
        if (shouldShowJointAuthInfo()) {
            ((JointAuthorizeService) this.appContext.getService(JointAuthorizeService.class)).authorizeJointAuth(true);
        }
        PermissionInfoEntity permissionInfoEntity = this.property.permissionInfo.get(0);
        AppAuthResultListener mResultListener = getMResultListener();
        if (mResultListener != null) {
            mResultListener.onGranted(CollectionsKt__CollectionsJVMKt.listOf(new AppAuthResultListener.PermissionEntity(permissionInfoEntity.permissionKey, true)), null);
        }
    }

    public void onCancelButtonClick() {
        if (shouldShowJointAuthInfo()) {
            ((JointAuthorizeService) this.appContext.getService(JointAuthorizeService.class)).authorizeJointAuth(false);
        }
        PermissionInfoEntity permissionInfoEntity = this.property.permissionInfo.get(0);
        AppAuthResultListener mResultListener = getMResultListener();
        if (mResultListener != null) {
            mResultListener.onDenied(CollectionsKt__CollectionsJVMKt.listOf(new AppAuthResultListener.PermissionEntity(permissionInfoEntity.permissionKey, false)), null);
        }
    }

    public final boolean shouldShowJointAuthInfo() {
        Integer num = this.property.permissionId;
        if (num == null) {
            return false;
        }
        if (num.intValue() != 11 && num.intValue() != 10 && num.intValue() != 16 && num.intValue() != 26) {
            return false;
        }
        return true;
    }

    private final void initAllowButton() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMAllowButton(), new View.OnClickListener() { // from class: com.tt.miniapp.permission.ui.BaseNativeAuthView.initAllowButton.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_permission_ui_BaseNativeAuthView$initAllowButton$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_permission_ui_BaseNativeAuthView$initAllowButton$1__onClick$___twin___(View view) {
                Activity currentActivity;
                BaseNativeAuthView baseNativeAuthView = BaseNativeAuthView.this;
                if (baseNativeAuthView.property.showAgreementCheckbox && !baseNativeAuthView.getMAgreementCb().isChecked()) {
                    BaseNativeAuthView baseNativeAuthView2 = BaseNativeAuthView.this;
                    if (baseNativeAuthView2.property.remindCheck) {
                        AuthViewEventListener mEventListener = baseNativeAuthView2.getMEventListener();
                        if (mEventListener != null) {
                            mEventListener.onAuthEvent(AuthEvent.EVENT_AGREEMENT_CONFIRM_DIALOG_SHOW, null);
                        }
                        if (((AuthorizationService) BaseNativeAuthView.this.appContext.getService(AuthorizationService.class)).getAuthorizeManager().getInjectActivity() == null && (currentActivity = BaseNativeAuthView.this.appContext.getCurrentActivity()) != null) {
                            BaseNativeAuthView baseNativeAuthView3 = BaseNativeAuthView.this;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AuthDialogUtil.generateAgreementConfirmDialog(currentActivity, baseNativeAuthView3.appContext, baseNativeAuthView3.createAgreementSpan(), new ALambdaS919S0100000_35(baseNativeAuthView3, 231)));
                            return;
                        }
                        return;
                    }
                    return;
                }
                BaseNativeAuthView.this.onAllowButtonClick();
            }

            public static void com_tt_miniapp_permission_ui_BaseNativeAuthView$initAllowButton$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_permission_ui_BaseNativeAuthView$initAllowButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_tt_miniapp_permission_ui_BaseNativeAuthView$initAllowButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_tt_miniapp_permission_ui_BaseNativeAuthView$initAllowButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_tt_miniapp_permission_ui_BaseNativeAuthView$initAllowButton$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.per.ui.BaseNativeAuthView$initAllowButton$1", "com_tt_miniapp_permission_ui_BaseNativeAuthView$initAllowButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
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
    }

    private final void initCancelButton() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getMCancelButton(), new View.OnClickListener() { // from class: com.tt.miniapp.permission.ui.BaseNativeAuthView.initCancelButton.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_permission_ui_BaseNativeAuthView$initCancelButton$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_permission_ui_BaseNativeAuthView$initCancelButton$1__onClick$___twin___(View view) {
                BaseNativeAuthView.this.onCancelButtonClick();
            }

            public static void com_tt_miniapp_permission_ui_BaseNativeAuthView$initCancelButton$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2436751 viewOnClickListenerC2436751, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_permission_ui_BaseNativeAuthView$initCancelButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436751, view);
                } else {
                    OperateMonitor.onClick(view, viewOnClickListenerC2436751.getClass().getName());
                    com_tt_miniapp_permission_ui_BaseNativeAuthView$initCancelButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2436751, view);
                }
            }

            public static void com_tt_miniapp_permission_ui_BaseNativeAuthView$initCancelButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2436751 viewOnClickListenerC2436751, View view) {
                String simpleName;
                viewOnClickListenerC2436751.com_tt_miniapp_permission_ui_BaseNativeAuthView$initCancelButton$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2436751.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.per.ui.BaseNativeAuthView$initCancelButton$1", "com_tt_miniapp_permission_ui_BaseNativeAuthView$initCancelButton$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        getMCancelButton().setText(this.property.cancelText);
        getMCancelButton().setTextColor(this.mStyle.color.negativeTextColor);
        Drawable background = getMCancelButton().getBackground();
        Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        GradientDrawable gradientDrawable = (GradientDrawable) background;
        gradientDrawable.setCornerRadius(this.mStyle.cornerRadius.buttonCornerRadius);
        gradientDrawable.setColor(this.mStyle.color.negativeBackgroundColor);
    }

    private final void initContentContainer() {
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(this.activity);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(activity)");
        View viewRenderContentView = renderContentView(layoutInflaterFrom);
        Intrinsics.checkNotNullExpressionValue(this.mStyle.layout.contentPadding, "mStyle.layout.contentPadding");
        ScrollView scrollView = this.mContentContainer;
        ScrollView scrollView2 = null;
        if (scrollView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
            scrollView = null;
        }
        int iDip2Px = (int) UIUtils.dip2Px(this.activity, r8.left);
        int iDip2Px2 = (int) UIUtils.dip2Px(this.activity, r8.top);
        int iDip2Px3 = (int) UIUtils.dip2Px(this.activity, r8.right);
        int iDip2Px4 = (int) UIUtils.dip2Px(this.activity, r8.bottom);
        ScrollView scrollView3 = this.mContentContainer;
        if (scrollView3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
            scrollView3 = null;
        }
        scrollView.setPadding(iDip2Px, iDip2Px2, iDip2Px3, iDip2Px4 + scrollView3.getPaddingBottom());
        ScrollView scrollView4 = this.mContentContainer;
        if (scrollView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
        } else {
            scrollView2 = scrollView4;
        }
        scrollView2.addView(viewRenderContentView);
    }

    private final void initOperationContainer() {
        initAllowButton();
        initCancelButton();
        getMRememberChoiceCb().setCheckBoxBackgroundColor(this.mStyle.color.positiveColor, ResUtils.getColor(R.color.__res_0x7f060458));
        getMFeedShowCb().setCheckBoxBackgroundColor(this.mStyle.color.positiveColor, ResUtils.getColor(R.color.__res_0x7f060458));
        if (this.property.showAgreementCheckbox) {
            SpannableString spannableStringCreateAgreementSpan = createAgreementSpan();
            LinearLayout linearLayout = this.mAgreementContainer;
            if (linearLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAgreementContainer");
                linearLayout = null;
            }
            UIUtils.setViewVisibility(linearLayout, 0);
            getMAgreementCb().setChecked(false);
            getMAgreementCb().setCheckBoxBackgroundColor(this.mStyle.color.positiveColor, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.activity.getResources(), R.color.__res_0x7f060455));
            getMAgreementCb().setItemNameWithClickableSpan(spannableStringCreateAgreementSpan);
            getMAgreementCb().setTextClickCheckable(false);
        }
    }

    public SpannableString createAgreementSpan() {
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        SpannableString spannableStringValueOf = SpannableString.valueOf(UIUtils.getString(this.activity.getApplicationContext(), R.string.__res_0x7f110c7a));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableStringValueOf, this.agreementGuidanceClickableSpan, 0, spannableStringValueOf.length(), 17);
        spannableStringBuilder.append((CharSequence) spannableStringValueOf).append(' ');
        AuthDialogUtil authDialogUtil = AuthDialogUtil.INSTANCE;
        Activity activity = this.activity;
        String str = this.property.authTitleText;
        Intrinsics.checkNotNullExpressionValue(str, "property.authTitleText");
        authDialogUtil.appendAgreementSpan(spannableStringBuilder, activity, str, null, new ALambdaS866S0100000_35(this, 425));
        return new SpannableString(spannableStringBuilder);
    }

    private final void initTitleContainer() {
        BdpLoadImageOptions bdpLoadImageOptions;
        if (!TextUtils.isEmpty(this.property.appIconURL)) {
            bdpLoadImageOptions = new BdpLoadImageOptions(Uri.parse(this.property.appIconURL));
        } else {
            bdpLoadImageOptions = new BdpLoadImageOptions(R.drawable.__res_0x7f0809ac);
        }
        bdpLoadImageOptions.bitmapLoadCallback(new BdpBitmapLoadCallback() { // from class: com.tt.miniapp.permission.ui.BaseNativeAuthView.initTitleContainer.1
            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public void onSuccess() {
            }

            @Override // com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback
            public void onFail(Exception e) {
                Intrinsics.checkNotNullParameter(e, "e");
                BaseNativeAuthView.this.getMAppIcon().setVisibility(8);
            }
        });
        bdpLoadImageOptions.into(getMAppIcon());
        ((BdpImageService) BdpManager.getInst().getService(BdpImageService.class)).loadImage(this.activity, bdpLoadImageOptions);
        getMAppIcon().setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(this.activity.getResources(), R.color.__res_0x7f060442));
        getMAppIcon().setBorderWidth(UIUtils.dip2Px(this.activity, 0.5f));
        getMAppIcon().setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, this.mStyle.cornerRadius.appLogoCornerRadius, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        TextView textView = this.mTitle;
        View view = null;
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
        textView2.setText(this.property.authSubTitleText);
        View view2 = this.mIvThirdPartAuthority;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvThirdPartAuthority");
            view2 = null;
        }
        view2.setVisibility(this.mStyle.layout.thirdPartAuthorityVisibility);
        View view3 = this.mIvThirdPartAuthority;
        if (view3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvThirdPartAuthority");
        } else {
            view = view3;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new View.OnClickListener() { // from class: com.tt.miniapp.permission.ui.BaseNativeAuthView.initTitleContainer.2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view4) throws JSONException {
                ViewEventTracker.onViewClick(view4);
                com_tt_miniapp_permission_ui_BaseNativeAuthView$initTitleContainer$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view4);
            }

            public final void com_tt_miniapp_permission_ui_BaseNativeAuthView$initTitleContainer$2__onClick$___twin___(View view4) throws JSONException {
                AuthViewEventListener mEventListener = BaseNativeAuthView.this.getMEventListener();
                if (mEventListener != null) {
                    AuthEvent authEvent = AuthEvent.EVENT_THIRD_PART_AUTHORIZE_CLICK;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.putOpt("joint_authorization", Boolean.valueOf(BaseNativeAuthView.this.shouldShowJointAuthInfo()));
                    mEventListener.onAuthEvent(authEvent, jSONObject);
                }
            }

            public static void com_tt_miniapp_permission_ui_BaseNativeAuthView$initTitleContainer$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass2 anonymousClass2, View view4) throws JSONException {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_permission_ui_BaseNativeAuthView$initTitleContainer$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view4);
                } else {
                    OperateMonitor.onClick(view4, anonymousClass2.getClass().getName());
                    com_tt_miniapp_permission_ui_BaseNativeAuthView$initTitleContainer$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass2, view4);
                }
            }

            public static void com_tt_miniapp_permission_ui_BaseNativeAuthView$initTitleContainer$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass2 anonymousClass2, View view4) throws JSONException {
                String simpleName;
                anonymousClass2.com_tt_miniapp_permission_ui_BaseNativeAuthView$initTitleContainer$2__onClick$___twin___(view4);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass2.toString());
                        sb.append(',');
                        if (view4 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view4.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.per.ui.BaseNativeAuthView$initTitleContainer$2", "com_tt_miniapp_permission_ui_BaseNativeAuthView$initTitleContainer$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [android.widget.ScrollView] */
    /* JADX WARN: Type inference failed for: r0v13, types: [android.widget.ScrollView] */
    private final void initView() {
        if (this.shouldRestrictContainerHeight) {
            MaxWHLinearLayout maxWHLinearLayout = null;
            if (this.property.authViewType == 4) {
                AuthDialogUtil.DialogStyle adjustSubscribeMsgPermissionDialogStyle = AuthDialogUtil.getAdjustSubscribeMsgPermissionDialogStyle(this.activity);
                MaxWHLinearLayout maxWHLinearLayout2 = this.mRootContainer;
                if (maxWHLinearLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                    maxWHLinearLayout2 = null;
                }
                maxWHLinearLayout2.setMaxWidthAndHeight(adjustSubscribeMsgPermissionDialogStyle.getMaxWidth(), adjustSubscribeMsgPermissionDialogStyle.getMaxHeight());
                ScrollView scrollView = this.mContentContainer;
                if (scrollView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
                    scrollView = null;
                }
                LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) scrollView.getLayoutParams();
                if (layoutParams == null) {
                    LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, 0, 1.0f);
                    ?? r0 = this.mContentContainer;
                    if (r0 == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
                    } else {
                        maxWHLinearLayout = r0;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(maxWHLinearLayout, layoutParams2);
                } else {
                    layoutParams.height = 0;
                    layoutParams.weight = 1.0f;
                    ?? r02 = this.mContentContainer;
                    if (r02 == 0) {
                        Intrinsics.throwUninitializedPropertyAccessException("mContentContainer");
                    } else {
                        maxWHLinearLayout = r02;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(maxWHLinearLayout, layoutParams);
                }
            } else {
                AuthDialogUtil.DialogStyle adjustMultiPermissionDialogStyle = AuthDialogUtil.getAdjustMultiPermissionDialogStyle(this.activity);
                MaxWHLinearLayout maxWHLinearLayout3 = this.mRootContainer;
                if (maxWHLinearLayout3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRootContainer");
                } else {
                    maxWHLinearLayout = maxWHLinearLayout3;
                }
                maxWHLinearLayout.setMaxWidthAndHeight(adjustMultiPermissionDialogStyle.getMaxWidth(), adjustMultiPermissionDialogStyle.getMaxHeight());
            }
        }
        initTitleContainer();
        initContentContainer();
        initOperationContainer();
        measureAuthView();
    }

    public final View render() {
        View commonLayout = LayoutInflater.from(this.activity).inflate(R.layout.bdp_auth_root_layout, (ViewGroup) null);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.bry);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "commonLayout.findViewByI…dp_auth_dialog_container)");
        this.mRootContainer = (MaxWHLinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.br1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "commonLayout.findViewByI…h_dialog_title_container)");
        this.mTitleContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.bru);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "commonLayout.findViewByI…bdp_auth_dialog_app_icon)");
        setMAppIcon((RoundedImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.br8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "commonLayout.findViewByI…_auth_ll_title_container)");
        this.mInnerTitleContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.brv);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "commonLayout.findViewByI…bdp_auth_dialog_app_name)");
        this.mTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.br2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "commonLayout.findViewByI…p_auth_dialog_title_hint)");
        this.mSubTitle = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.br7);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "commonLayout.findViewByI…_iv_third_part_authority)");
        this.mIvThirdPartAuthority = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.brz);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "commonLayout.findViewByI…dialog_content_container)");
        this.mContentContainer = (ScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.br0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "commonLayout.findViewByI…alog_operation_container)");
        this.mOperationContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.brq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "commonLayout.findViewByI…_always_choice_container)");
        setMRememberChoiceContainer((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.brr);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "commonLayout.findViewByI…_auth_always_choice_item)");
        setMRememberChoiceCb((CheckItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.br4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "commonLayout.findViewByI…auth_feed_show_container)");
        setMFeedShowContainer((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.br6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "commonLayout.findViewByI….bdp_auth_feed_show_item)");
        setMFeedShowCb((CheckItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.br5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "commonLayout.findViewByI…dp_auth_feed_show_detail)");
        setMRightFeedShowDetail((LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.bsk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "commonLayout.findViewByI…_auth_protocol_container)");
        this.mAgreementContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.bsj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "commonLayout.findViewByI….id.bdp_auth_protocol_cb)");
        setMAgreementCb((CheckItemView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.brw);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17, "commonLayout.findViewByI…_dialog_bottom_container)");
        this.mButtonContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById17;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.brt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18, "commonLayout.findViewByI…id.bdp_auth_dialog_allow)");
        setMAllowButton((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById18);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.brx);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19, "commonLayout.findViewByI…d.bdp_auth_dialog_cancel)");
        setMCancelButton((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById19);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(commonLayout, R.id.brs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20, "commonLayout.findViewByI…_auth_custom_bottom_text)");
        setMCustomTextButton((TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById20);
        boolean z = true;
        if (this.property.permissionInfo.size() != 1) {
            z = false;
        }
        this.mSingleAuth = z;
        initView();
        Intrinsics.checkNotNullExpressionValue(commonLayout, "commonLayout");
        return commonLayout;
    }

    public final void setShouldRestrictContainerHeight(boolean z) {
        this.shouldRestrictContainerHeight = z;
    }

    public final void setMAgreementCb(CheckItemView checkItemView) {
        Intrinsics.checkNotNullParameter(checkItemView, "<set-?>");
        this.mAgreementCb = checkItemView;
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

    public final void setMCustomTextButton(TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<set-?>");
        this.mCustomTextButton = textView;
    }

    public final void setMFeedShowCb(CheckItemView checkItemView) {
        Intrinsics.checkNotNullParameter(checkItemView, "<set-?>");
        this.mFeedShowCb = checkItemView;
    }

    public final void setMFeedShowContainer(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.mFeedShowContainer = linearLayout;
    }

    public final void setMRememberChoiceCb(CheckItemView checkItemView) {
        Intrinsics.checkNotNullParameter(checkItemView, "<set-?>");
        this.mRememberChoiceCb = checkItemView;
    }

    public final void setMRememberChoiceContainer(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.mRememberChoiceContainer = linearLayout;
    }

    public final void setMRightFeedShowDetail(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<set-?>");
        this.mRightFeedShowDetail = linearLayout;
    }

    public final void onAgreementClick(AuthEvent event, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(event, "event");
        AuthViewEventListener mEventListener = getMEventListener();
        if (mEventListener != null) {
            mEventListener.onAuthEvent(event, jSONObject);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseNativeAuthView(BdpAppContext appContext, final Activity activity, AuthViewProperty property) {
        super(appContext, activity, property);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(property, "property");
        this.shouldRestrictContainerHeight = true;
        AuthViewStyle authViewStyle = property.style;
        Intrinsics.checkNotNullExpressionValue(authViewStyle, "property.style");
        this.mStyle = authViewStyle;
        this.agreementGuidanceClickableSpan = new ClickableSpan() { // from class: com.tt.miniapp.permission.ui.BaseNativeAuthView$agreementGuidanceClickableSpan$1
            @Override // android.text.style.ClickableSpan
            public void onClick(View widget) {
                Intrinsics.checkNotNullParameter(widget, "widget");
                this.getMAgreementCb().toggle();
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(TextPaint ds) {
                Intrinsics.checkNotNullParameter(ds, "ds");
                super.updateDrawState(ds);
                ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f060453));
                ds.setUnderlineText(false);
            }
        };
    }

    public static /* synthetic */ void onAgreementClick$default(BaseNativeAuthView baseNativeAuthView, AuthEvent authEvent, JSONObject jSONObject, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                jSONObject = null;
            }
            baseNativeAuthView.onAgreementClick(authEvent, jSONObject);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onAgreementClick");
    }
}
