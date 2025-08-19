package com.tt.miniapp.modal;

import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.dynamicanimation.animation.DynamicAnimation;
import androidx.dynamicanimation.animation.SpringAnimation;
import androidx.dynamicanimation.animation.SpringForce;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.CharacterUtils;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.BdpKeyboardHeightProviderService;
import com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterAbstract;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeUpdate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public class ModalDialogV2 extends DialogV2 implements IAdaptSizeChange {
    public static DialogInterface.OnShowListener sGlobalOnShowListener;
    public ObjectAnimator downAnim;
    public AnimatorSet enAnimSet;
    public AnimatorSet exitAnimSet;
    public boolean keyboardHasShown;
    public IKeyboardObserver keyboardObserver;
    public AdaptSizeChangeCallback mAdaptSizeChangeCallback;
    public EditText mEditText;
    public TextView mNegativeBtn;
    public OnNegativeBtnClickListener mOnNegativeBtnClickListener;
    public OnPositiveBtnClickListener mOnPositiveBtnClickListener;
    public TextView mPositiveBtn;
    public OnSoftKeyboardChangeListener onSoftKeyboardChangeListener;
    public ObjectAnimator upAnim;

    /* loaded from: classes45.dex */
    public interface OnNegativeBtnClickListener {
        void onClick();
    }

    /* loaded from: classes45.dex */
    public interface OnPositiveBtnClickListener {

        /* renamed from: com.tt.miniapp.modal.ModalDialogV2$OnPositiveBtnClickListener$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$onClickWithContent(OnPositiveBtnClickListener onPositiveBtnClickListener, String str) {
            }
        }

        void onClick();

        void onClickWithContent(String str);
    }

    public interface OnSoftKeyboardChangeListener {
        void onKeyboardHide();

        void onKeyboardShow(int i);
    }

    @Override // com.tt.miniapp.modal.DialogV2
    public void onWindowFocusChanged(boolean z) {
    }

    public static class Builder {
        public boolean confirmBold;
        public boolean contentBold;
        public Integer contentSize;
        public Bitmap imageBitmap;
        public Activity mActivity;
        public boolean mCancelable;
        public FrameLayout mContainer;
        public String mContent;
        public String mNegativeBtnText;
        public String mNegativeBtnTextColor;
        public OnNegativeBtnClickListener mOnNegativeBtnClickListener;
        public OnPositiveBtnClickListener mOnPositiveBtnClickListener;
        public String mPlaceholderText;
        public String mPositiveBtnText;
        public String mPositiveBtnTextColor;
        public String mTitle;
        public boolean titleBold;
        public Integer titleSize;
        public Integer contentMaxLine = Integer.valueOf(UserPublishActiveness.INVALID_VALUE);
        public boolean mShowCancel = true;
        public boolean mEditable = false;
        public boolean isFromSDK = false;

        public ModalDialogV2 build() {
            return new ModalDialogV2(this);
        }

        public Builder cancelable(boolean z) {
            this.mCancelable = z;
            return this;
        }

        public Builder confirmBold(boolean z) {
            this.confirmBold = z;
            return this;
        }

        public Builder content(String str) {
            this.mContent = str;
            return this;
        }

        public Builder contentBold(boolean z) {
            this.contentBold = z;
            return this;
        }

        public Builder contentSize(Integer num) {
            this.contentSize = num;
            return this;
        }

        public Builder editable(boolean z) {
            this.mEditable = z;
            return this;
        }

        public Builder imageSrc(Bitmap bitmap) {
            this.imageBitmap = bitmap;
            return this;
        }

        public Builder isFromSDK(boolean z) {
            this.isFromSDK = z;
            return this;
        }

        public Builder negativeBtnText(String str) {
            this.mNegativeBtnText = str;
            return this;
        }

        public Builder negativeBtnTextColor(String str) {
            this.mNegativeBtnTextColor = str;
            return this;
        }

        public Builder onNegativeBtnClickListener(OnNegativeBtnClickListener onNegativeBtnClickListener) {
            this.mOnNegativeBtnClickListener = onNegativeBtnClickListener;
            return this;
        }

        public Builder onPositiveBtnClickListener(OnPositiveBtnClickListener onPositiveBtnClickListener) {
            this.mOnPositiveBtnClickListener = onPositiveBtnClickListener;
            return this;
        }

        public Builder placeholderText(String str) {
            this.mPlaceholderText = str;
            return this;
        }

        public Builder positiveBtnText(String str) {
            this.mPositiveBtnText = str;
            return this;
        }

        public Builder positiveBtnTextColor(String str) {
            this.mPositiveBtnTextColor = str;
            return this;
        }

        public Builder showCancel(boolean z) {
            this.mShowCancel = z;
            return this;
        }

        public Builder title(String str) {
            this.mTitle = str;
            return this;
        }

        public Builder titleBold(boolean z) {
            this.titleBold = z;
            return this;
        }

        public Builder titleSize(Integer num) {
            this.titleSize = num;
            return this;
        }

        public Builder contentMaxLine(int i) {
            this.contentMaxLine = Integer.valueOf(i);
            return this;
        }

        public static Builder builder(Activity activity, FrameLayout frameLayout) {
            return new Builder(activity, frameLayout);
        }

        public Builder(Activity activity, FrameLayout frameLayout) {
            this.mActivity = activity;
            this.mContainer = frameLayout;
        }
    }

    private void initKeyboardListener() {
        this.onSoftKeyboardChangeListener = new OnSoftKeyboardChangeListener() { // from class: com.tt.miniapp.modal.ModalDialogV2.4
            @Override // com.tt.miniapp.modal.ModalDialogV2.OnSoftKeyboardChangeListener
            public void onKeyboardHide() {
                ModalDialogV2 modalDialogV2 = ModalDialogV2.this;
                ObjectAnimator objectAnimator = modalDialogV2.downAnim;
                if (objectAnimator != null) {
                    modalDialogV2.keyboardHasShown = false;
                    objectAnimator.start();
                }
            }

            @Override // com.tt.miniapp.modal.ModalDialogV2.OnSoftKeyboardChangeListener
            public void onKeyboardShow(int i) {
                ModalDialogV2 modalDialogV2 = ModalDialogV2.this;
                ObjectAnimator objectAnimator = modalDialogV2.upAnim;
                if (objectAnimator != null) {
                    modalDialogV2.keyboardHasShown = true;
                    objectAnimator.start();
                }
            }
        };
    }

    public void setCancel() {
        this.mNegativeBtn.performClick();
    }

    public void setConfirm() {
        this.mPositiveBtn.performClick();
    }

    @Override // com.tt.miniapp.modal.DialogV2, android.content.DialogInterface
    public void dismiss() {
        hideKeyboard();
        super.dismiss();
        OnNegativeBtnClickListener onNegativeBtnClickListener = this.mOnNegativeBtnClickListener;
        if (onNegativeBtnClickListener != null) {
            onNegativeBtnClickListener.onClick();
            this.mOnNegativeBtnClickListener = null;
        }
        this.mAdaptSizeChangeCallback = null;
    }

    private void hideKeyboard() {
        InputMethodManager inputMethodManager;
        if (this.mEditText.getVisibility() == 0 && (inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method")) != null) {
            inputMethodManager.hideSoftInputFromWindow(this.mEditText.getWindowToken(), 0);
        }
    }

    public void clearKeyboardHeightProvider() {
        ((BdpKeyboardHeightProviderService) BdpManager.getInst().getService(BdpKeyboardHeightProviderService.class)).removeObserver(this.keyboardObserver);
        ((BdpKeyboardHeightProviderService) BdpManager.getInst().getService(BdpKeyboardHeightProviderService.class)).unBind();
    }

    @Override // com.tt.miniapp.modal.DialogV2
    public void show() {
        Context baseContext = ((ContextWrapper) getContext()).getBaseContext();
        if (baseContext == null) {
            return;
        }
        if (baseContext instanceof Activity) {
            Activity activity = (Activity) baseContext;
            if (activity.isFinishing() || activity.isDestroyed()) {
                return;
            }
        }
        super.show();
        this.enAnimSet.start();
        DialogInterface.OnShowListener onShowListener = sGlobalOnShowListener;
        if (onShowListener != null) {
            onShowListener.onShow(this);
        }
    }

    public static void setGlobalOnShowListener(DialogInterface.OnShowListener onShowListener) {
        sGlobalOnShowListener = onShowListener;
    }

    @Override // com.tt.miniapp.modal.IAdaptSizeChange
    public void registerAdaptSizeChangeCallback(AdaptSizeChangeCallback adaptSizeChangeCallback) {
        this.mAdaptSizeChangeCallback = adaptSizeChangeCallback;
    }

    public ModalDialogV2(Builder builder) throws Resources.NotFoundException {
        super(builder.mActivity, builder.mContainer, 0);
        initKeyboardHeightProvider(builder.mActivity);
        setCancelable(builder.mCancelable);
        setCanceledOnTouchOutside(false);
        initView(builder);
    }

    /* renamed from: com.tt.miniapp.modal.ModalDialogV2$2, reason: invalid class name */
    public class AnonymousClass2 extends WindowAdapterAbstract {
        public final /* synthetic */ View val$rootView;

        @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterAbstract
        public void adaptSizeChange(BdpWindowSizeUpdate bdpWindowSizeUpdate) {
            final ViewGroup.LayoutParams layoutParams = this.val$rootView.getLayoutParams();
            layoutParams.width = bdpWindowSizeUpdate.getWindowSize().getWidth();
            final View view = this.val$rootView;
            BdpPool.runOnMain(new Runnable() { // from class: X.1CDs
                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
                }
            });
            AdaptSizeChangeCallback adaptSizeChangeCallback = ModalDialogV2.this.mAdaptSizeChangeCallback;
            if (adaptSizeChangeCallback != null) {
                adaptSizeChangeCallback.adaptSizeChange();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Activity activity, View view) {
            super(activity);
            this.val$rootView = view;
        }
    }

    private void initKeyboardHeightProvider(Activity activity) {
        ((BdpKeyboardHeightProviderService) BdpManager.getInst().getService(BdpKeyboardHeightProviderService.class)).bind(activity);
        this.keyboardObserver = new IKeyboardObserver() { // from class: com.tt.miniapp.modal.ModalDialogV2.1
            @Override // com.bytedance.bdp.serviceapi.defaults.keyboarddetect.IKeyboardObserver
            public void onKeyboardHeightChanged(int i, int i2) {
                ModalDialogV2 modalDialogV2 = ModalDialogV2.this;
                OnSoftKeyboardChangeListener onSoftKeyboardChangeListener = modalDialogV2.onSoftKeyboardChangeListener;
                if (onSoftKeyboardChangeListener != null) {
                    if (modalDialogV2.keyboardHasShown) {
                        onSoftKeyboardChangeListener.onKeyboardHide();
                    } else {
                        if (!UIUtils.isKeyboardActive(i)) {
                            return;
                        }
                        ModalDialogV2.this.onSoftKeyboardChangeListener.onKeyboardShow(i);
                    }
                }
            }
        };
        ((BdpKeyboardHeightProviderService) BdpManager.getInst().getService(BdpKeyboardHeightProviderService.class)).addObserver(this.keyboardObserver);
    }

    private void initView(Builder builder) throws Resources.NotFoundException {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d0587, null);
        final AnonymousClass2 anonymousClass2 = new AnonymousClass2(builder.mActivity, viewInflate);
        viewInflate.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.tt.miniapp.modal.ModalDialogV2.3
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                anonymousClass2.registerWindowSizeChangeListener();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                anonymousClass2.unRegisterWindowSizeChangeListener();
            }
        });
        setContentView(viewInflate);
        initAnimations(viewInflate);
        initContent(viewInflate, builder);
        initButtons(viewInflate, builder);
        setRootViewSize(viewInflate, builder);
        initKeyboardListener();
    }

    private void initAnimations(View view) {
        this.enAnimSet = new AnimatorSet();
        ObjectAnimator duration = ObjectAnimator.ofFloat(view, "alpha", 0.0f, 1.0f).setDuration(90L);
        duration.setInterpolator(new LinearInterpolator());
        AnimatorSet animatorSet = new AnimatorSet();
        final SpringAnimation springAnimation = new SpringAnimation(view, DynamicAnimation.SCALE_X, 1.0f);
        springAnimation.setStartValue(0.9f);
        final SpringAnimation springAnimation2 = new SpringAnimation(view, DynamicAnimation.SCALE_Y, 1.0f);
        springAnimation2.setStartValue(0.9f);
        SpringForce springForce = new SpringForce(1.0f);
        springForce.setDampingRatio(0.61f);
        springForce.setStiffness(600.0f);
        springAnimation.setSpring(springForce);
        springAnimation2.setSpring(springForce);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.tt.miniapp.modal.ModalDialogV2.8
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public void onAnimationUpdate(ValueAnimator valueAnimator) {
                if (!springAnimation.isRunning()) {
                    springAnimation.start();
                }
                if (!springAnimation2.isRunning()) {
                    springAnimation2.start();
                }
            }
        });
        animatorSet.play(valueAnimatorOfFloat);
        ObjectAnimator duration2 = ObjectAnimator.ofFloat(this.mDialogRoot, "alpha", 0.0f, 1.0f).setDuration(300L);
        duration2.setInterpolator(new CubicBezierInterpolator(0.0d, 0.3d, 0.2d, 1.0d));
        this.enAnimSet.playTogether(duration, animatorSet, duration2);
        ObjectAnimator duration3 = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f).setDuration(160L);
        duration3.setInterpolator(new CubicBezierInterpolator(0.4d, 0.0d, 0.9d, 0.6d));
        ObjectAnimator duration4 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, 0.9f).setDuration(160L);
        duration4.setInterpolator(new CubicBezierInterpolator(0.4d, 0.0d, 0.9d, 0.6d));
        ObjectAnimator duration5 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, 0.9f).setDuration(160L);
        duration5.setInterpolator(new CubicBezierInterpolator(0.4d, 0.0d, 0.9d, 0.6d));
        ObjectAnimator duration6 = ObjectAnimator.ofFloat(this.mDialogRoot, "alpha", 1.0f, 0.0f).setDuration(160L);
        duration6.setInterpolator(new CubicBezierInterpolator(0.4d, 0.0d, 0.9d, 0.6d));
        AnimatorSet animatorSet2 = new AnimatorSet();
        this.exitAnimSet = animatorSet2;
        animatorSet2.playTogether(duration3, duration4, duration5, duration6);
        TimonTransmit.android_animation_Animator_addListener(this.exitAnimSet, new AnimatorListenerAdapter() { // from class: com.tt.miniapp.modal.ModalDialogV2.9
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animator) {
                super.onAnimationEnd(animator);
                ModalDialogV2.this.clearKeyboardHeightProvider();
                ModalDialogV2.this.dismiss();
            }
        });
        this.upAnim = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, 0.0f, -170.0f).setDuration(250L);
        this.downAnim = ObjectAnimator.ofFloat(view, (Property<View, Float>) View.TRANSLATION_Y, -170.0f, 0.0f).setDuration(250L);
    }

    private void initButtons(final View view, final Builder builder) {
        this.mOnNegativeBtnClickListener = builder.mOnNegativeBtnClickListener;
        this.mOnPositiveBtnClickListener = builder.mOnPositiveBtnClickListener;
        this.mNegativeBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bt__res_0x7f0a1019);
        this.mPositiveBtn = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bua);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bs__res_0x7f0a0fef);
        String strTrimString = CharacterUtils.trimString(builder.mPositiveBtnText, 8, false, null);
        if (builder.isFromSDK) {
            strTrimString = builder.mPositiveBtnText;
        }
        if (TextUtils.isEmpty(strTrimString)) {
            strTrimString = getContext().getText(R.string.__res_0x7f110c75).toString();
        }
        this.mPositiveBtn.setTextColor(UIUtils.parseRGBAColor(builder.mPositiveBtnTextColor, "#f85959"));
        this.mPositiveBtn.setText(strTrimString);
        if (builder.confirmBold) {
            this.mPositiveBtn.setTypeface(Typeface.defaultFromStyle(1));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mPositiveBtn, new View.OnClickListener() { // from class: com.tt.miniapp.modal.ModalDialogV2.5
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_tt_miniapp_modal_ModalDialogV2$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public void com_tt_miniapp_modal_ModalDialogV2$5__onClick$___twin___(View view2) {
                if (ModalDialogV2.this.mOnPositiveBtnClickListener != null) {
                    String string = ((EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.buc)).getText().toString();
                    if (!builder.mEditable) {
                        ModalDialogV2.this.mOnPositiveBtnClickListener.onClick();
                    } else {
                        ModalDialogV2.this.mOnPositiveBtnClickListener.onClickWithContent(string);
                    }
                }
                AnimatorSet animatorSet = ModalDialogV2.this.exitAnimSet;
                if (animatorSet != null) {
                    animatorSet.start();
                }
            }

            public static void com_tt_miniapp_modal_ModalDialogV2$5_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass5 anonymousClass5, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_modal_ModalDialogV2$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass5.getClass().getName());
                    com_tt_miniapp_modal_ModalDialogV2$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass5, view2);
                }
            }

            public static void com_tt_miniapp_modal_ModalDialogV2$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass5 anonymousClass5, View view2) {
                String simpleName;
                anonymousClass5.com_tt_miniapp_modal_ModalDialogV2$5__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass5.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.modal.ModalDialogV2$5", "com_tt_miniapp_modal_ModalDialogV2$5_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        String strTrimString2 = CharacterUtils.trimString(builder.mNegativeBtnText, 8, false, null);
        if (builder.isFromSDK) {
            strTrimString2 = builder.mNegativeBtnText;
        }
        if (TextUtils.isEmpty(strTrimString2) || !builder.mShowCancel) {
            this.mNegativeBtn.setVisibility(8);
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
        this.mNegativeBtn.setTextColor(UIUtils.parseRGBAColor(builder.mNegativeBtnTextColor, "#cc000000"));
        this.mNegativeBtn.setText(strTrimString2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mNegativeBtn, new View.OnClickListener() { // from class: com.tt.miniapp.modal.ModalDialogV2.6
            @Override // android.view.View.OnClickListener
            public void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_tt_miniapp_modal_ModalDialogV2$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public void com_tt_miniapp_modal_ModalDialogV2$6__onClick$___twin___(View view2) {
                OnNegativeBtnClickListener onNegativeBtnClickListener = ModalDialogV2.this.mOnNegativeBtnClickListener;
                if (onNegativeBtnClickListener != null) {
                    onNegativeBtnClickListener.onClick();
                    ModalDialogV2.this.mOnNegativeBtnClickListener = null;
                }
                AnimatorSet animatorSet = ModalDialogV2.this.exitAnimSet;
                if (animatorSet != null) {
                    animatorSet.start();
                }
            }

            public static void com_tt_miniapp_modal_ModalDialogV2$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass6 anonymousClass6, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_modal_ModalDialogV2$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view2);
                } else {
                    OperateMonitor.onClick(view2, anonymousClass6.getClass().getName());
                    com_tt_miniapp_modal_ModalDialogV2$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view2);
                }
            }

            public static void com_tt_miniapp_modal_ModalDialogV2$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass6 anonymousClass6, View view2) {
                String simpleName;
                anonymousClass6.com_tt_miniapp_modal_ModalDialogV2$6__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass6.toString());
                        sb.append(',');
                        if (view2 == null) {
                            simpleName = null;
                        } else {
                            simpleName = view2.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.tt.m.modal.ModalDialogV2$6", "com_tt_miniapp_modal_ModalDialogV2$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.tt.miniapp.modal.ModalDialogV2.7
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                OnNegativeBtnClickListener onNegativeBtnClickListener = ModalDialogV2.this.mOnNegativeBtnClickListener;
                if (onNegativeBtnClickListener != null) {
                    onNegativeBtnClickListener.onClick();
                    ModalDialogV2.this.mOnNegativeBtnClickListener = null;
                }
            }
        });
    }

    private void initContent(View view, Builder builder) {
        float fDip2Px;
        int i;
        boolean z = !TextUtils.isEmpty(builder.mTitle);
        if (z) {
            fDip2Px = UIUtils.dip2Px(builder.mActivity, 8.0f);
        } else {
            fDip2Px = UIUtils.dip2Px(builder.mActivity, 24.0f);
        }
        ((LinearLayout.LayoutParams) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.btm).getLayoutParams()).topMargin = (int) fDip2Px;
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bud);
        if (builder.titleBold) {
            textView.setTypeface(Typeface.defaultFromStyle(1));
        }
        if (builder.titleSize != null) {
            textView.setTextSize(r0.intValue());
        }
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        textView.setText(builder.mTitle);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bub);
        if (builder.contentBold) {
            textView2.setTypeface(Typeface.defaultFromStyle(1));
        }
        if (builder.contentSize != null) {
            textView2.setTextSize(r0.intValue());
        }
        Integer num = builder.contentMaxLine;
        if (num != null) {
            textView2.setMaxLines(num.intValue());
        }
        EditText editText = (EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.buc);
        this.mEditText = editText;
        if (builder.mEditable) {
            textView2.setVisibility(8);
            this.mEditText.setVisibility(0);
            if (!TextUtils.isEmpty(builder.mContent)) {
                this.mEditText.setText(builder.mContent);
            }
            this.mEditText.setHint(builder.mPlaceholderText);
            return;
        }
        editText.setVisibility(8);
        textView2.setVisibility(0);
        textView2.setText(builder.mContent);
    }

    private void setRootViewSize(View view, Builder builder) throws Resources.NotFoundException {
        boolean z;
        Context context = getContext();
        if (context.getResources().getConfiguration().orientation == 2) {
            z = true;
        } else {
            z = false;
        }
        float screenWidth = DevicesUtil.getScreenWidth(context) / context.getResources().getDimension(R.dimen.__res_0x7f070208);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) view.getLayoutParams();
        layoutParams.gravity = 17;
        float dimension = context.getResources().getDimension(R.dimen.__res_0x7f070209);
        if (!z) {
            dimension *= screenWidth;
        }
        int i = (int) dimension;
        layoutParams.width = i;
        initTopImage(view, builder, i);
        int screenHeight = (int) (DevicesUtil.getScreenHeight(context) * 0.6d);
        view.measure(View.MeasureSpec.makeMeasureSpec(i, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = view.getMeasuredHeight();
        float dimension2 = context.getResources().getDimension(R.dimen.__res_0x7f070207);
        if (!z) {
            dimension2 *= screenWidth;
        }
        int i2 = (int) dimension2;
        if (measuredHeight < i2) {
            layoutParams.height = i2;
            if (TextUtils.isEmpty(builder.mTitle)) {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bub);
                ((LinearLayout.LayoutParams) findViewById(R.id.btm).getLayoutParams()).topMargin = 0;
                textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), 0);
                ((FrameLayout.LayoutParams) textView.getLayoutParams()).gravity = 17;
                return;
            }
            return;
        }
        if (measuredHeight > screenHeight) {
            Bitmap bitmap = builder.imageBitmap;
            if (bitmap != null && bitmap.getWidth() / builder.imageBitmap.getHeight() < 2) {
                TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bub);
                int i3 = measuredHeight - screenHeight;
                if (textView2 != null && textView2.getVisibility() == 0) {
                    int lineCount = textView2.getLineCount();
                    if (lineCount <= 4) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bta).getLayoutParams().height -= i3;
                    } else {
                        float measuredHeight2 = ((textView2.getMeasuredHeight() * 1.0f) / lineCount) * (lineCount - 4);
                        if (measuredHeight2 >= i3) {
                            textView2.getLayoutParams().height -= i3;
                        } else {
                            int i4 = (int) measuredHeight2;
                            textView2.getLayoutParams().height -= i4;
                            ViewGroup.LayoutParams layoutParams2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bta).getLayoutParams();
                            layoutParams2.height = (layoutParams2.height - i3) + i4;
                        }
                    }
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bta).getLayoutParams().height -= i3;
                }
            }
            layoutParams.height = screenHeight;
            return;
        }
        layoutParams.height = -2;
    }

    private void initTopImage(View view, Builder builder, int i) {
        if (builder.imageBitmap != null) {
            ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bta);
            imageView.setVisibility(0);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = i;
            layoutParams.height = (int) ((i * 1.0f) / ((builder.imageBitmap.getWidth() * 1.0f) / builder.imageBitmap.getHeight()));
            imageView.setImageBitmap(builder.imageBitmap);
            imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        }
    }
}
