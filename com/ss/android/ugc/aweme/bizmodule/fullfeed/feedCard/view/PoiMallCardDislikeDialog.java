package com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view;

import X.C0WOS;
import X.C1273304ro;
import X.C823780WDd;
import X.C836100WkH;
import X.C836110WkI;
import X.C836140WkL;
import X.C836180WkP;
import X.InterfaceC836150WkM;
import X.InterfaceC945000aad;
import Y.ACListenerS33S0200000_20;
import Y.ACListenerS40S0100000_2;
import Y.AUListenerS205S0100000_20;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.PointF;
import android.os.Bundle;
import android.text.method.LinkMovementMethod;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiMallCardDislikeDialog;
import com.ss.android.ugc.aweme.feed.model.LongPressDialogConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class PoiMallCardDislikeDialog extends BottomSheetDialog implements InterfaceC945000aad {
    public static final C836110WkI Companion = new C836110WkI();
    public final long mAnimDurationTime;
    public final float mAnimMargin;
    public AnimatorSet mAnimSetBackMain;
    public AnimatorSet mAnimSetToSecond;
    public BottomSheetBehavior<FrameLayout> mBehavior;
    public ImageView mBtnBack;
    public final C836100WkH mCustomEvaluator;
    public List<C823780WDd> mData;
    public InterfaceC836150WkM mDismissListener;
    public View mMainOptionView;
    public LinearLayout mOptionsView;
    public View mRootView;
    public View mSecondInfoView;
    public float mSlide;
    public TextView mTitleView;
    public View mTopTips;
    public ViewStub mViewStub;
    public boolean needNormalInit;
    public boolean showing;

    @JvmStatic
    public static final PoiMallCardDislikeDialog newInstance(Context context, LongPressDialogConfig longPressDialogConfig) {
        Companion.getClass();
        return C836110WkI.LIZ(context, longPressDialogConfig);
    }

    public final void backToMainOptionView() {
        playBackMainOptionViewAnim();
    }

    public final List<C823780WDd> getPoiMallCardDislikeItems() {
        return this.mData;
    }

    public final boolean getShowing() {
        return this.showing;
    }

    private final void addOptionItemView() {
        addOptionItemView(getPoiMallCardDislikeItems());
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        InterfaceC836150WkM interfaceC836150WkM = this.mDismissListener;
        if (interfaceC836150WkM != null) {
            interfaceC836150WkM.dismiss();
        }
    }

    private final void configureBottomSheetBehavior() {
        View viewFindViewById = findViewById(R.id.ehu);
        Intrinsics.checkNotNull(viewFindViewById, "null cannot be cast to non-null type android.widget.FrameLayout");
        BottomSheetBehavior<FrameLayout> bottomSheetBehaviorFrom = BottomSheetBehavior.from(viewFindViewById);
        this.mBehavior = bottomSheetBehaviorFrom;
        if (bottomSheetBehaviorFrom != null) {
            bottomSheetBehaviorFrom.setBottomSheetCallback(new BottomSheetBehavior.BottomSheetCallback() { // from class: X.0WDg
                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onSlide(View p0, float f) {
                    Intrinsics.checkNotNullParameter(p0, "p0");
                    this.LIZ.mSlide = f;
                }

                @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.BottomSheetCallback
                public final void onStateChanged(View bottomSheet, int i) {
                    View view;
                    final PoiMallCardDislikeDialog poiMallCardDislikeDialog;
                    View view2;
                    Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                    if (i != 2) {
                        if (i == 5 && (view2 = (poiMallCardDislikeDialog = this.LIZ).mRootView) != null) {
                            TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.0WDe
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    poiMallCardDislikeDialog.dismiss();
                                }
                            });
                            return;
                        }
                        return;
                    }
                    final PoiMallCardDislikeDialog poiMallCardDislikeDialog2 = this.LIZ;
                    float f = poiMallCardDislikeDialog2.mSlide;
                    if (((f <= 0.0f || f >= 0.5f) && (f <= -1.0f || f >= -0.5f)) || (view = poiMallCardDislikeDialog2.mRootView) == null) {
                        return;
                    }
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0WDf
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            poiMallCardDislikeDialog2.dismiss();
                        }
                    });
                }
            });
        }
    }

    public final void initMainView() {
        ImageView imageView = this.mBtnBack;
        if (imageView != null) {
            imageView.setVisibility(8);
        }
        View view = this.mSecondInfoView;
        if (view != null) {
            view.setVisibility(8);
        }
        String string = getContext().getString(R.string.__res_0x7f1161a7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        setTitle(string);
    }

    private final void initView() {
        LinearLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        this.mRootView = findViewById(R.id.root);
        this.mTopTips = findViewById(R.id._01h_res_0x7f0aafcd);
        this.mTitleView = (TextView) findViewById(R.id._15g_res_0x7f0ab6b3);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.sov);
        this.mOptionsView = linearLayout;
        this.mMainOptionView = linearLayout;
        this.mViewStub = (ViewStub) findViewById(R.id._4q4_res_0x7f0ac758);
        View view = this.mRootView;
        Intrinsics.checkNotNull(view);
        C1273304ro.LIZ(this, view);
        configureBottomSheetBehavior();
        View viewFindViewById = findViewById(R.id.v9__res_0x7f0a9185);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1490));
            viewFindViewById.setContentDescription("关闭");
            viewFindViewById.setImportantForAccessibility(1);
        }
        View viewFindViewById2 = findViewById(R.id.ehu);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setImportantForAccessibility(1);
            viewFindViewById2.setFocusable(true);
            viewFindViewById2.setClickable(true);
            viewFindViewById2.setBackgroundResource(R.drawable.__res_0x7f0812f1);
        }
        View viewFindViewById3 = findViewById(R.id.mve);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS40S0100000_2(this, 1491));
        }
        ImageView imageView = (ImageView) findViewById(R.id.m_d_res_0x7f0a5939);
        this.mBtnBack = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1492));
        }
        View view2 = this.mRootView;
        if (view2 != null && (layoutParams2 = view2.getLayoutParams()) != null) {
            layoutParams2.height = UnitUtils.dp2px(320.0d);
        }
        LinearLayout linearLayout2 = this.mOptionsView;
        ViewGroup.LayoutParams layoutParams3 = null;
        if (linearLayout2 != null) {
            layoutParams3 = linearLayout2.getLayoutParams();
        }
        if ((layoutParams3 instanceof LinearLayout.LayoutParams) && (layoutParams = (LinearLayout.LayoutParams) layoutParams3) != null) {
            int i = C836140WkL.LIZ;
            layoutParams.leftMargin = i;
            layoutParams.rightMargin = i;
        }
        initMainView();
        addOptionItemView();
    }

    private final void playBackMainOptionViewAnim() {
        if (this.mAnimSetBackMain == null) {
            View view = this.mMainOptionView;
            Intrinsics.checkNotNull(view);
            float f = this.mAnimMargin;
            View view2 = this.mMainOptionView;
            Intrinsics.checkNotNull(view2);
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(this.mCustomEvaluator, new PointF(-UIUtils.getScreenWidth(getContext()), view.getY()), new PointF(f, view2.getY()));
            valueAnimatorOfObject.addUpdateListener(new AUListenerS205S0100000_20(this, 48));
            valueAnimatorOfObject.setDuration(this.mAnimDurationTime);
            C836100WkH c836100WkH = this.mCustomEvaluator;
            View view3 = this.mSecondInfoView;
            Intrinsics.checkNotNull(view3);
            float screenWidth = UIUtils.getScreenWidth(getContext());
            View view4 = this.mSecondInfoView;
            Intrinsics.checkNotNull(view4);
            ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(c836100WkH, new PointF(0.0f, view3.getY()), new PointF(screenWidth, view4.getY()));
            valueAnimatorOfObject2.addUpdateListener(new AUListenerS205S0100000_20(this, 49));
            valueAnimatorOfObject2.setDuration(this.mAnimDurationTime);
            AnimatorSet animatorSet = new AnimatorSet();
            this.mAnimSetBackMain = animatorSet;
            AnimatorSet.Builder builderPlay = animatorSet.play(valueAnimatorOfObject);
            if (builderPlay != null) {
                builderPlay.with(valueAnimatorOfObject2);
            }
            AnimatorSet animatorSet2 = this.mAnimSetBackMain;
            if (animatorSet2 != null) {
                TimonTransmit.android_animation_Animator_addListener(animatorSet2, new Animator.AnimatorListener() { // from class: X.0WkK
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator p0) {
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        this.a.initMainView();
                    }
                });
            }
        }
        AnimatorSet animatorSet3 = this.mAnimSetBackMain;
        if (animatorSet3 != null) {
            animatorSet3.start();
        }
    }

    public final void playShowSecondInfoViewAnim() {
        if (this.mAnimSetToSecond == null) {
            C836100WkH c836100WkH = this.mCustomEvaluator;
            float f = this.mAnimMargin;
            View view = this.mMainOptionView;
            Intrinsics.checkNotNull(view);
            View view2 = this.mMainOptionView;
            Intrinsics.checkNotNull(view2);
            ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(c836100WkH, new PointF(f, view.getY()), new PointF(-UIUtils.getScreenWidth(getContext()), view2.getY()));
            valueAnimatorOfObject.addUpdateListener(new AUListenerS205S0100000_20(this, 50));
            valueAnimatorOfObject.setDuration(this.mAnimDurationTime);
            C836100WkH c836100WkH2 = this.mCustomEvaluator;
            float screenWidth = UIUtils.getScreenWidth(getContext());
            View view3 = this.mSecondInfoView;
            Intrinsics.checkNotNull(view3);
            View view4 = this.mSecondInfoView;
            Intrinsics.checkNotNull(view4);
            ValueAnimator valueAnimatorOfObject2 = ValueAnimator.ofObject(c836100WkH2, new PointF(screenWidth, view3.getY()), new PointF(0.0f, view4.getY()));
            valueAnimatorOfObject2.addUpdateListener(new AUListenerS205S0100000_20(this, 51));
            valueAnimatorOfObject2.setDuration(this.mAnimDurationTime);
            AnimatorSet animatorSet = new AnimatorSet();
            this.mAnimSetToSecond = animatorSet;
            AnimatorSet.Builder builderPlay = animatorSet.play(valueAnimatorOfObject);
            if (builderPlay != null) {
                builderPlay.with(valueAnimatorOfObject2);
            }
        }
        AnimatorSet animatorSet2 = this.mAnimSetToSecond;
        if (animatorSet2 != null) {
            animatorSet2.start();
        }
    }

    public final void setShowing(boolean z) {
        this.showing = z;
    }

    private final void setTitle(String str) {
        TextView textView = this.mTitleView;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public final void setData(List<C823780WDd> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.mData = data;
    }

    public final void setDismissListener(InterfaceC836150WkM listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.mDismissListener = listener;
    }

    private final void setSecondInfoTitle(String str) {
        TextView textView = (TextView) findViewById(R.id._2_9_res_0x7f0abe11);
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // X.InterfaceC945000aad
    public void dismiss(String exitMethod) {
        Intrinsics.checkNotNullParameter(exitMethod, "exitMethod");
        super.dismiss();
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!this.needNormalInit) {
            return;
        }
        setContentView(R.layout.__res_0x7f0d26da);
        initView();
    }

    public final void showSecondInfoView(final C0WOS secondInfo) {
        Intrinsics.checkNotNullParameter(secondInfo, "secondInfo");
        View view = this.mRootView;
        if (view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0WkJ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.initSecondInfoView(secondInfo);
                    this.a.playShowSecondInfoViewAnim();
                }
            });
        }
    }

    private final void addOptionItemView(List<C823780WDd> list) {
        int i = 0;
        if (list != null && !list.isEmpty()) {
            LinearLayout linearLayout = this.mOptionsView;
            if (linearLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
                linearLayout.setBackgroundResource(R.drawable.__res_0x7f0812ba);
                for (C823780WDd c823780WDd : list) {
                    LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                    Context context = linearLayout.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    insertCommonItemIntoOptions(c823780WDd, layoutParams, context, linearLayout, i, list.size());
                    i++;
                }
                linearLayout.requestLayout();
            }
            View view = this.mRootView;
            if (view != null) {
                view.requestLayout();
            }
        }
    }

    public final void initSecondInfoView(C0WOS c0wos) {
        View viewInflate;
        if (this.mSecondInfoView == null) {
            ViewStub viewStub = this.mViewStub;
            if (viewStub != null) {
                viewInflate = viewStub.inflate();
            } else {
                viewInflate = null;
            }
            this.mSecondInfoView = viewInflate;
            View viewFindViewById = findViewById(R.id.ni8);
            if (viewFindViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1488));
            }
            View viewFindViewById2 = findViewById(R.id.ni7);
            if (viewFindViewById2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 1489));
            }
        }
        View view = this.mSecondInfoView;
        if (view != null) {
            view.setVisibility(0);
        }
        setSecondInfoTitle(c0wos.LIZ);
        TextView textView = (TextView) findViewById(R.id._2_3_res_0x7f0abe5b);
        if (textView != null) {
            textView.setText(c0wos.LIZIZ);
            textView.setMovementMethod(LinkMovementMethod.getInstance());
        }
    }

    public PoiMallCardDislikeDialog(Context context, LongPressDialogConfig longPressDialogConfig) {
        super(context, R.style.__res_0x7f120732);
        this.mCustomEvaluator = new C836100WkH(new PointF(0.46f, 0.0f), new PointF(0.18f, 1.0f));
        this.mAnimDurationTime = 260L;
        this.mAnimMargin = C836140WkL.LIZ;
        this.needNormalInit = true;
    }

    private final void insertCommonItemIntoOptions(C823780WDd c823780WDd, LinearLayout.LayoutParams layoutParams, Context context, LinearLayout linearLayout, int i, int i2) {
        C836180WkP c836180WkP = new C836180WkP(context, i, i2);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c836180WkP, new ACListenerS33S0200000_20(this, c823780WDd, 29));
        int i3 = c823780WDd.LIZ;
        RemoteImageView remoteImageView = c836180WkP.b;
        if (remoteImageView != null) {
            remoteImageView.setActualImageResource(i3);
        }
        String text = c823780WDd.LIZIZ;
        Intrinsics.checkNotNullParameter(text, "text");
        TextView textView = c836180WkP.a;
        if (textView != null) {
            textView.setText(text);
        }
        if (linearLayout != null) {
            linearLayout.addView(c836180WkP, -1, layoutParams);
        }
        if (i < i2 - 1 && linearLayout != null) {
            final Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            final int iDip2Px = (int) UIUtils.dip2Px(context, 49.0f);
            linearLayout.addView(new ConstraintLayout(context2, iDip2Px) { // from class: X.06Tc
                @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
                public final boolean onTouchEvent(MotionEvent motionEvent) {
                    Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                    if (boolValueOf != null) {
                        boolean zBooleanValue = boolValueOf.booleanValue();
                        try {
                            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                v2.LIZJ(zBooleanValue, motionEvent, this);
                                return zBooleanValue;
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.fu.fee3.v.PoiCardFeedbackItemDividerView", "com_ss_android_ugc_aweme_bizmodule_fullfeed_feedCard_view_PoiCardFeedbackItemDividerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        return zBooleanValue;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(context2, null, 0);
                    Intrinsics.checkNotNullParameter(context2, "context");
                    ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(-1, 1);
                    ((ViewGroup.MarginLayoutParams) layoutParams2).leftMargin = iDip2Px;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams2);
                    setId(ViewGroup.generateViewId());
                    SceneContextHookUtil.setViewInvokePoint(this, "com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiCardFeedbackItemDividerView.<init>()");
                    View view = new View(context2);
                    ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(0, -1);
                    layoutParams3.constrainedWidth = true;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams3);
                    view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#1E161823"));
                    view.setId(ViewGroup.generateViewId());
                    SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.view.PoiCardFeedbackItemDividerView.<init>()");
                    addView(view);
                }
            });
        }
    }
}
