package com.tt.miniapp.modal;

import X.C0XNL;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterAbstract;
import com.bytedance.bdp.serviceapi.hostimpl.ui.modal.BdpWindowSizeUpdate;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.modal.ActionSheetV2;
import defpackage.v2;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes43.dex */
public final class ActionSheetV2 extends DialogV2 implements IAdaptSizeChange {
    public AdaptSizeChangeCallback adaptSizeChangeCallback;
    public final Builder builder;
    public final TextView cancelButton;
    public final AnimatorSet enterAnimSet;
    public final AnimatorSet exitAnimSet;
    public boolean hasMeasured;
    public ActionSheetListener listener;
    public final LinearLayout optionsContainer;
    public final View rootView;

    /* loaded from: classes45.dex */
    public interface ActionSheetListener {
        void onCancel();

        void onItemClick(int i);
    }

    public static final class Builder {
        public final Activity activity;
        public String cancelText;
        public boolean cancelable;
        public final FrameLayout container;
        public boolean itemTextBold;
        public String itemTextColor;
        public float itemTextSize;
        public String[] items;
        public ActionSheetListener listener;
        public String title;

        public final Activity getActivity() {
            return this.activity;
        }

        public final String getCancelText() {
            return this.cancelText;
        }

        public final boolean getCancelable() {
            return this.cancelable;
        }

        public final FrameLayout getContainer() {
            return this.container;
        }

        public final boolean getItemTextBold() {
            return this.itemTextBold;
        }

        public final String getItemTextColor() {
            return this.itemTextColor;
        }

        public final float getItemTextSize() {
            return this.itemTextSize;
        }

        public final String[] getItems() {
            return this.items;
        }

        public final ActionSheetListener getListener() {
            return this.listener;
        }

        public final String getTitle() {
            return this.title;
        }

        public final ActionSheetV2 build() {
            return new ActionSheetV2(this);
        }

        public final Builder setCancelText(String str) {
            this.cancelText = str;
            return this;
        }

        public final Builder setCancelable(boolean z) {
            this.cancelable = z;
            return this;
        }

        public final Builder setItemTextBold(boolean z) {
            this.itemTextBold = z;
            return this;
        }

        public final Builder setItemTextColor(String str) {
            this.itemTextColor = str;
            return this;
        }

        public final Builder setItemTextSize(float f) {
            this.itemTextSize = f;
            return this;
        }

        public final Builder setListener(ActionSheetListener actionSheetListener) {
            this.listener = actionSheetListener;
            return this;
        }

        public final Builder setTitle(String str) {
            this.title = str;
            return this;
        }

        public final Builder setItems(String[] items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
            return this;
        }

        public Builder(Activity activity, FrameLayout container) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(container, "container");
            this.activity = activity;
            this.container = container;
            this.items = new String[0];
            this.cancelable = true;
        }
    }

    public final Builder getBuilder() {
        return this.builder;
    }

    public final void dismissWithAnimation() {
        this.exitAnimSet.start();
    }

    @Override // com.tt.miniapp.modal.DialogV2, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        ActionSheetListener actionSheetListener = this.listener;
        if (actionSheetListener != null) {
            actionSheetListener.onCancel();
        }
        this.listener = null;
        this.adaptSizeChangeCallback = null;
    }

    @Override // com.tt.miniapp.modal.DialogV2
    public void show() {
        super.show();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.rootView.getViewTreeObserver(), new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.tt.miniapp.modal.ActionSheetV2.show.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(ActionSheetV2.this.rootView.getViewTreeObserver(), this);
                ActionSheetV2 actionSheetV2 = ActionSheetV2.this;
                actionSheetV2.hasMeasured = true;
                actionSheetV2.setupParameters(actionSheetV2.enterAnimSet);
                ActionSheetV2 actionSheetV22 = ActionSheetV2.this;
                actionSheetV22.setupParameters(actionSheetV22.exitAnimSet);
                ActionSheetV2.this.startEnterAnimation();
            }
        });
    }

    private final void addDivider() {
        View view = new View(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(view.getContext(), 0.5f));
        layoutParams.setMargins(0, 0, 0, 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823"));
        this.optionsContainer.addView(view);
    }

    public final void startEnterAnimation() {
        this.rootView.setTranslationY(this.optionsContainer.getHeight() + UIUtils.dip2Px(getContext(), 8.0f) + this.cancelButton.getHeight());
        this.enterAnimSet.start();
    }

    @Override // com.tt.miniapp.modal.IAdaptSizeChange
    public void registerAdaptSizeChangeCallback(AdaptSizeChangeCallback callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.adaptSizeChangeCallback = callback;
    }

    public static final class CubicBezierInterpolator implements Interpolator {
        public final float a;
        public final float b;
        public final float c;
        public final float d;

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            double d = 1;
            double d2 = f;
            double d3 = d - d2;
            return (float) ((Math.pow(d3, 3.0d) * 0) + (3 * Math.pow(d3, 2.0d) * d2 * this.c) + (3 * (1 - f) * Math.pow(d2, 2.0d) * this.d) + (Math.pow(d2, 3.0d) * d));
        }

        public CubicBezierInterpolator(float f, float f2, float f3, float f4) {
            this.a = f;
            this.b = f2;
            this.c = f3;
            this.d = f4;
        }
    }

    public final void setupParameters(AnimatorSet animatorSet) {
        float height = this.optionsContainer.getHeight() + UIUtils.dip2Px(getContext(), 8.0f) + this.cancelButton.getHeight();
        if (Intrinsics.areEqual(animatorSet, this.enterAnimSet)) {
            Animator animator = animatorSet.getChildAnimations().get(0);
            Intrinsics.checkNotNull(animator, "null cannot be cast to non-null type android.animation.ObjectAnimator");
            ((ObjectAnimator) animator).setFloatValues(height, 0.0f);
        } else {
            if (!Intrinsics.areEqual(animatorSet, this.exitAnimSet)) {
                return;
            }
            Animator animator2 = animatorSet.getChildAnimations().get(0);
            Intrinsics.checkNotNull(animator2, "null cannot be cast to non-null type android.animation.ObjectAnimator");
            ((ObjectAnimator) animator2).setFloatValues(0.0f, height);
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [com.tt.miniapp.modal.ActionSheetV2$adaptSizeChangeListener$1] */
    public ActionSheetV2(Builder builder) {
        super(builder.getActivity(), builder.getContainer(), 0);
        this.builder = builder;
        this.listener = builder.getListener();
        setCancelable(builder.getCancelable());
        setCanceledOnTouchOutside(builder.getCancelable());
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d0567, null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(context, R.layou…dp_action_sheet_v2, null)");
        this.rootView = viewInflate;
        final Activity activity = builder.getActivity();
        final ?? r1 = new WindowAdapterAbstract(activity) { // from class: com.tt.miniapp.modal.ActionSheetV2$adaptSizeChangeListener$1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterAbstract
            public void adaptSizeChange(BdpWindowSizeUpdate windowSizeUpdate) {
                Intrinsics.checkNotNullParameter(windowSizeUpdate, "windowSizeUpdate");
                final ViewGroup.LayoutParams layoutParams = this.this$0.rootView.getLayoutParams();
                layoutParams.width = windowSizeUpdate.getWindowSize().getWidth();
                final ActionSheetV2 actionSheetV2 = this.this$0;
                BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.modal.ActionSheetV2$adaptSizeChangeListener$1$adaptSizeChange$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(actionSheetV2.rootView, layoutParams);
                    }
                });
                AdaptSizeChangeCallback adaptSizeChangeCallback = this.this$0.adaptSizeChangeCallback;
                if (adaptSizeChangeCallback != null) {
                    adaptSizeChangeCallback.adaptSizeChange();
                }
            }
        };
        viewInflate.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.tt.miniapp.modal.ActionSheetV2.1
            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                registerWindowSizeChangeListener();
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                unRegisterWindowSizeChangeListener();
            }
        });
        setContentView(viewInflate);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.sow);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "rootView.findViewById(R.id.options_container)");
        this.optionsContainer = (LinearLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c18);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "rootView.findViewById(R.id.cancel_button)");
        this.cancelButton = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        int iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823");
        if (!TextUtils.isEmpty(builder.getItemTextColor()) && UIUtils.isColor(builder.getItemTextColor())) {
            iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor = UIUtils.parseRGBAColor(builder.getItemTextColor(), "#FF161823");
        }
        String[] items = builder.getItems();
        int length = items.length;
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i2 + 1;
            addOptionItem(items[i], i2, iCom_ss_android_ugc_aweme_lancet_ColorLancet_parseColor);
            if (i2 != ArraysKt___ArraysKt.getLastIndex(this.builder.getItems())) {
                addDivider();
            }
            i++;
            i2 = i3;
        }
        TextView textView = this.cancelButton;
        String cancelText = this.builder.getCancelText();
        textView.setText((!Boolean.valueOf(TextUtils.isEmpty(cancelText) ^ true).booleanValue() || cancelText == null) ? textView.getContext().getString(R.string.__res_0x7f110c74) : cancelText);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.modal.ActionSheetV2$3$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_modal_ActionSheetV2$3$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_modal_ActionSheetV2$3$2__onClick$___twin___(View view) {
                this.this$0.dismissWithAnimation();
                ActionSheetV2.ActionSheetListener actionSheetListener = this.this$0.listener;
                if (actionSheetListener != null) {
                    actionSheetListener.onCancel();
                }
                this.this$0.listener = null;
            }

            public static void com_tt_miniapp_modal_ActionSheetV2$3$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ActionSheetV2$3$2 actionSheetV2$3$2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_modal_ActionSheetV2$3$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(actionSheetV2$3$2, view);
                } else {
                    OperateMonitor.onClick(view, actionSheetV2$3$2.getClass().getName());
                    com_tt_miniapp_modal_ActionSheetV2$3$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(actionSheetV2$3$2, view);
                }
            }

            public static void com_tt_miniapp_modal_ActionSheetV2$3$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ActionSheetV2$3$2 actionSheetV2$3$2, View view) {
                String simpleName;
                actionSheetV2$3$2.com_tt_miniapp_modal_ActionSheetV2$3$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(actionSheetV2$3$2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.modal.ActionSheetV2$3$2", "com_tt_miniapp_modal_ActionSheetV2$3$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        TextView textView2 = this.cancelButton;
        textView2.setTextSize(17.0f);
        textView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FF161823"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView2, new LinearLayout.LayoutParams(-1, (int) UIUtils.dip2Px(textView2.getContext(), 56.0f)));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.c2b);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams().height = (int) UIUtils.dip2Px(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getContext(), 8.0f);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1F161823"));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.mDialogRoot, new View.OnClickListener() { // from class: com.tt.miniapp.modal.ActionSheetV2.6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_modal_ActionSheetV2$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_modal_ActionSheetV2$6__onClick$___twin___(View view) {
                if (ActionSheetV2.this.getBuilder().getCancelable()) {
                    ActionSheetV2.this.dismissWithAnimation();
                    ActionSheetListener actionSheetListener = ActionSheetV2.this.listener;
                    if (actionSheetListener != null) {
                        actionSheetListener.onCancel();
                    }
                    ActionSheetV2.this.listener = null;
                }
            }

            public static void com_tt_miniapp_modal_ActionSheetV2$6_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass6 anonymousClass6, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_modal_ActionSheetV2$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass6.getClass().getName());
                    com_tt_miniapp_modal_ActionSheetV2$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass6, view);
                }
            }

            public static void com_tt_miniapp_modal_ActionSheetV2$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass6 anonymousClass6, View view) {
                String simpleName;
                anonymousClass6.com_tt_miniapp_modal_ActionSheetV2$6__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass6.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.modal.ActionSheetV2$6", "com_tt_miniapp_modal_ActionSheetV2$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        LinearLayout linearLayout = this.optionsContainer;
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        layoutParams2.gravity = 80;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams2);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(ObjectAnimator.ofFloat(this.rootView, "translationY", 0.0f, 0.0f), ObjectAnimator.ofFloat(this.mDialogRoot, "alpha", 0.0f, 1.0f));
        animatorSet.setDuration(260L);
        animatorSet.setInterpolator(new CubicBezierInterpolator(0.0f, 0.4f, 0.2f, 1.0f));
        this.enterAnimSet = animatorSet;
        AnimatorSet animatorSet2 = new AnimatorSet();
        animatorSet2.playTogether(ObjectAnimator.ofFloat(this.rootView, "translationY", 0.0f, 0.0f), ObjectAnimator.ofFloat(this.mDialogRoot, "alpha", 1.0f, 0.0f));
        animatorSet2.setDuration(160L);
        animatorSet2.setInterpolator(new CubicBezierInterpolator(0.3f, 0.0f, 0.9f, 0.6f));
        TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: com.tt.miniapp.modal.ActionSheetV2$9$1
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.this$0.hasMeasured) {
                    super.onAnimationEnd(animation);
                }
                this.this$0.dismiss();
            }
        });
        this.exitAnimSet = animatorSet2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.vx1);
        TextView textView3 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.v02);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.rootView, R.id.vw6);
        String title = this.builder.getTitle();
        if (title != null && title.length() != 0) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            textView3.setText(this.builder.getTitle());
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5.getLayoutParams().height = (int) UIUtils.dip2Px(getContext(), 0.5f);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(8);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, new View.OnClickListener() { // from class: com.tt.miniapp.modal.ActionSheetV2.10
            public final void com_tt_miniapp_modal_ActionSheetV2$10__onClick$___twin___(View view) {
            }

            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_modal_ActionSheetV2$10_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public static void com_tt_miniapp_modal_ActionSheetV2$10_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass10 anonymousClass10, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_modal_ActionSheetV2$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass10, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass10.getClass().getName());
                    com_tt_miniapp_modal_ActionSheetV2$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass10, view);
                }
            }

            public static void com_tt_miniapp_modal_ActionSheetV2$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass10 anonymousClass10, View view) {
                String simpleName;
                anonymousClass10.com_tt_miniapp_modal_ActionSheetV2$10__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass10.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.modal.ActionSheetV2$10", "com_tt_miniapp_modal_ActionSheetV2$10_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    private final void addOptionItem(String str, final int i, int i2) {
        TextView textView = new TextView(getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
        layoutParams.gravity = 16;
        textView.setPadding(24, 16, 24, 16);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, layoutParams);
        textView.setMaxLines(3);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTextColor(i2);
        textView.setTextSize(17.0f);
        textView.setText(str);
        textView.setGravity(17);
        textView.setForeground(ContextCompat.getDrawable(textView.getContext(), R.drawable.__res_0x7f0809b8));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new View.OnClickListener() { // from class: com.tt.miniapp.modal.ActionSheetV2$addOptionItem$1$2
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_tt_miniapp_modal_ActionSheetV2$addOptionItem$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_tt_miniapp_modal_ActionSheetV2$addOptionItem$1$2__onClick$___twin___(View view) {
                ActionSheetV2.ActionSheetListener actionSheetListener = this.this$0.listener;
                if (actionSheetListener != null) {
                    actionSheetListener.onItemClick(i);
                }
                ActionSheetV2 actionSheetV2 = this.this$0;
                actionSheetV2.listener = null;
                actionSheetV2.dismissWithAnimation();
            }

            public static void com_tt_miniapp_modal_ActionSheetV2$addOptionItem$1$2_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ActionSheetV2$addOptionItem$1$2 actionSheetV2$addOptionItem$1$2, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_modal_ActionSheetV2$addOptionItem$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(actionSheetV2$addOptionItem$1$2, view);
                } else {
                    OperateMonitor.onClick(view, actionSheetV2$addOptionItem$1$2.getClass().getName());
                    com_tt_miniapp_modal_ActionSheetV2$addOptionItem$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(actionSheetV2$addOptionItem$1$2, view);
                }
            }

            public static void com_tt_miniapp_modal_ActionSheetV2$addOptionItem$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ActionSheetV2$addOptionItem$1$2 actionSheetV2$addOptionItem$1$2, View view) {
                String simpleName;
                actionSheetV2$addOptionItem$1$2.com_tt_miniapp_modal_ActionSheetV2$addOptionItem$1$2__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(actionSheetV2$addOptionItem$1$2.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.modal.ActionSheetV2$addOptionItem$1$2", "com_tt_miniapp_modal_ActionSheetV2$addOptionItem$1$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        this.optionsContainer.addView(textView);
    }
}
