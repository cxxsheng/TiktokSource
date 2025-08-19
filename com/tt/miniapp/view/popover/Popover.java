package com.tt.miniapp.view.popover;

import X.C0XNL;
import X.C1254800ieJ;
import X.C1261570ipE;
import X.C851540XLx;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Point;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.tt.miniapp.view.popover.PopoverLayout;
import defpackage.v2;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes4.dex */
public final class Popover extends PopupWindow {
    public static final Companion Companion = new Companion();
    public static volatile int currentShowBubbleNumbers;
    public final Activity activity;
    public AnimatorSet animSet;
    public final BdpAppContext bdpAppContext;
    public String bubbleText;
    public int bubbleTextRes;
    public boolean enableAutoDismiss = true;
    public boolean hasReverseDirection;
    public boolean isAlreadyDismiss;
    public boolean mAdjustWithinScreen;
    public boolean mAlignArrowPadding;
    public long mAnimTime;
    public float mArrowOffset;
    public long mAutoDismissDelayMillis;
    public int mBgColor;
    public PopoverLayout mBubbleLayout;
    public float mBubbleOffset;
    public OnBubbleClickListener mClickListener;
    public OnBubbleDismissListener mDismissListener;
    public final Runnable mDismissRunnable;
    public int mGravity;
    public int mHeight;
    public boolean mNeedArrow;
    public boolean mNeedInAnimation;
    public boolean mNeedOutAnimation;
    public boolean mNeedOverShoot;
    public boolean mOnlyAlphaAnimation;
    public boolean mOutsideTouchable;
    public float mPadding;
    public int mParentHeight;
    public int mParentWidth;
    public OnBubbleShowListener mShowListener;
    public Point mTargetLocation;
    public int mTextColor;
    public float mTextSize;
    public TextView mTextView;
    public Typeface mTypeFace;
    public boolean mUseDefaultView;
    public View mView;
    public int mWidth;
    public int mXOffset;
    public int mYOffset;

    /* loaded from: classes23.dex */
    public interface OnBubbleClickListener {
        void clickBubble();
    }

    public interface OnBubbleDismissListener {
        void bubbleDismiss();
    }

    public interface OnBubbleShowListener {
        void bubbleShow();
    }

    @JvmStatic
    public static final int getCurrentShowBubbleNumbers() {
        return Companion.getCurrentShowBubbleNumbers();
    }

    private final int getOrientation(int i) {
        if (i == 3) {
            return 2;
        }
        if (i == 5) {
            return 1;
        }
        if (i != 48) {
            return i == 80 ? 0 : 1;
        }
        return 3;
    }

    public static final class Builder {
        public final BdpAppContext bdpAppContext;
        public Activity mActivity;
        public boolean mAdjustWithinScreen;
        public boolean mAlignArrowPadding;
        public long mAnimTime;
        public float mArrowOffset;
        public long mAutoDismissDelayMillis;
        public int mBgColor;
        public String mBubbleText;
        public int mBubbleTextRes;
        public OnBubbleClickListener mClickListener;
        public OnBubbleDismissListener mDismissListener;
        public int mGravity;
        public int mHeight;
        public boolean mNeedArrow;
        public boolean mNeedInAnimation;
        public boolean mNeedOutAnimation;
        public boolean mNeedOverShoot;
        public boolean mOutsideTouchable;
        public float mPadding;
        public OnBubbleShowListener mShowListener;
        public int mTextColor;
        public float mTextSize;
        public Typeface mTypeFace;
        public boolean mUseDefaultView;
        public View mView;
        public int mWidth;
        public int mXOffset;
        public int mYOffset;

        public final BdpAppContext getBdpAppContext() {
            return this.bdpAppContext;
        }

        public final boolean getMAdjustWithinScreen() {
            return this.mAdjustWithinScreen;
        }

        public final boolean getMAlignArrowPadding() {
            return this.mAlignArrowPadding;
        }

        public final long getMAnimTime() {
            return this.mAnimTime;
        }

        public final float getMArrowOffset() {
            return this.mArrowOffset;
        }

        public final long getMAutoDismissDelayMillis() {
            return this.mAutoDismissDelayMillis;
        }

        public final int getMBgColor() {
            return this.mBgColor;
        }

        public final String getMBubbleText() {
            return this.mBubbleText;
        }

        public final int getMBubbleTextRes() {
            return this.mBubbleTextRes;
        }

        public final OnBubbleClickListener getMClickListener() {
            return this.mClickListener;
        }

        public final OnBubbleDismissListener getMDismissListener() {
            return this.mDismissListener;
        }

        public final int getMGravity() {
            return this.mGravity;
        }

        public final int getMHeight() {
            return this.mHeight;
        }

        public final boolean getMNeedArrow() {
            return this.mNeedArrow;
        }

        public final boolean getMNeedInAnimation() {
            return this.mNeedInAnimation;
        }

        public final boolean getMNeedOutAnimation() {
            return this.mNeedOutAnimation;
        }

        public final boolean getMNeedOverShoot() {
            return this.mNeedOverShoot;
        }

        public final boolean getMOutsideTouchable() {
            return this.mOutsideTouchable;
        }

        public final float getMPadding() {
            return this.mPadding;
        }

        public final OnBubbleShowListener getMShowListener() {
            return this.mShowListener;
        }

        public final int getMTextColor() {
            return this.mTextColor;
        }

        public final float getMTextSize() {
            return this.mTextSize;
        }

        public final Typeface getMTypeFace() {
            return this.mTypeFace;
        }

        public final boolean getMUseDefaultView() {
            return this.mUseDefaultView;
        }

        public final View getMView() {
            return this.mView;
        }

        public final int getMWidth() {
            return this.mWidth;
        }

        public final int getMXOffset() {
            return this.mXOffset;
        }

        public final int getMYOffset() {
            return this.mYOffset;
        }

        public final Activity getMActivity() {
            Activity activity = this.mActivity;
            if (activity != null) {
                return activity;
            }
            Intrinsics.throwUninitializedPropertyAccessException("mActivity");
            return null;
        }

        public final Popover build() {
            Activity currentActivity = this.bdpAppContext.getCurrentActivity();
            if (currentActivity == null) {
                return null;
            }
            setMActivity(currentActivity);
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("Popover", "build popover success");
            }
            return new Popover(this);
        }

        public final Builder alignArrowPadding(boolean z) {
            this.mAlignArrowPadding = z;
            return this;
        }

        public final Builder mAdjustWithinScreen(boolean z) {
            this.mAdjustWithinScreen = z;
            return this;
        }

        public final Builder setAnimTime(long j) {
            this.mAnimTime = j;
            return this;
        }

        public final Builder setAutoDismissDelayMillis(long j) {
            this.mAutoDismissDelayMillis = j;
            return this;
        }

        public final Builder setBgColor(int i) {
            this.mBgColor = i;
            return this;
        }

        public final Builder setBubbleTextRes(int i) {
            this.mBubbleTextRes = i;
            return this;
        }

        public final Builder setGravity(int i) {
            this.mGravity = i;
            return this;
        }

        public final Builder setHeight(int i) {
            this.mHeight = i;
            return this;
        }

        public final void setMAdjustWithinScreen(boolean z) {
            this.mAdjustWithinScreen = z;
        }

        public final void setMAlignArrowPadding(boolean z) {
            this.mAlignArrowPadding = z;
        }

        public final void setMAnimTime(long j) {
            this.mAnimTime = j;
        }

        public final void setMArrowOffset(float f) {
            this.mArrowOffset = f;
        }

        public final void setMAutoDismissDelayMillis(long j) {
            this.mAutoDismissDelayMillis = j;
        }

        public final void setMBgColor(int i) {
            this.mBgColor = i;
        }

        public final void setMBubbleTextRes(int i) {
            this.mBubbleTextRes = i;
        }

        public final void setMClickListener(OnBubbleClickListener onBubbleClickListener) {
            this.mClickListener = onBubbleClickListener;
        }

        public final void setMDismissListener(OnBubbleDismissListener onBubbleDismissListener) {
            this.mDismissListener = onBubbleDismissListener;
        }

        public final void setMGravity(int i) {
            this.mGravity = i;
        }

        public final void setMHeight(int i) {
            this.mHeight = i;
        }

        public final void setMNeedArrow(boolean z) {
            this.mNeedArrow = z;
        }

        public final void setMNeedInAnimation(boolean z) {
            this.mNeedInAnimation = z;
        }

        public final void setMNeedOutAnimation(boolean z) {
            this.mNeedOutAnimation = z;
        }

        public final void setMNeedOverShoot(boolean z) {
            this.mNeedOverShoot = z;
        }

        public final void setMOutsideTouchable(boolean z) {
            this.mOutsideTouchable = z;
        }

        public final void setMPadding(float f) {
            this.mPadding = f;
        }

        public final void setMShowListener(OnBubbleShowListener onBubbleShowListener) {
            this.mShowListener = onBubbleShowListener;
        }

        public final void setMTextColor(int i) {
            this.mTextColor = i;
        }

        public final void setMTextSize(float f) {
            this.mTextSize = f;
        }

        public final void setMUseDefaultView(boolean z) {
            this.mUseDefaultView = z;
        }

        public final void setMView(View view) {
            this.mView = view;
        }

        public final void setMWidth(int i) {
            this.mWidth = i;
        }

        public final void setMXOffset(int i) {
            this.mXOffset = i;
        }

        public final void setMYOffset(int i) {
            this.mYOffset = i;
        }

        public final Builder setNeedArrow(boolean z) {
            this.mNeedArrow = z;
            return this;
        }

        public final Builder setNeedInAnimation(boolean z) {
            this.mNeedInAnimation = z;
            return this;
        }

        public final Builder setNeedOutAnimation(boolean z) {
            this.mNeedOutAnimation = z;
            return this;
        }

        public final Builder setNeedOverShoot(boolean z) {
            this.mNeedOverShoot = z;
            return this;
        }

        public final Builder setOutSideTouchable(boolean z) {
            this.mOutsideTouchable = z;
            return this;
        }

        public final Builder setPadding(float f) {
            this.mPadding = f;
            return this;
        }

        public final Builder setTextColor(int i) {
            this.mTextColor = i;
            return this;
        }

        public final Builder setTextSize(float f) {
            this.mTextSize = f;
            return this;
        }

        public final Builder setUseDefaultView(boolean z) {
            this.mUseDefaultView = z;
            return this;
        }

        public final Builder setWidth(int i) {
            this.mWidth = i;
            return this;
        }

        public final Builder setBubbleText(String str) {
            Intrinsics.checkNotNullParameter(str, "str");
            this.mBubbleText = str;
            return this;
        }

        public final void setMActivity(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "<set-?>");
            this.mActivity = activity;
        }

        public final void setMBubbleText(String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.mBubbleText = str;
        }

        public final void setMTypeFace(Typeface typeface) {
            Intrinsics.checkNotNullParameter(typeface, "<set-?>");
            this.mTypeFace = typeface;
        }

        public final Builder setOnClickListener(OnBubbleClickListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.mClickListener = listener;
            return this;
        }

        public final Builder setOnDismissListener(OnBubbleDismissListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.mDismissListener = listener;
            return this;
        }

        public final Builder setOnShowListener(OnBubbleShowListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
            this.mShowListener = listener;
            return this;
        }

        public final Builder setTypeface(Typeface tf) {
            Intrinsics.checkNotNullParameter(tf, "tf");
            this.mTypeFace = tf;
            return this;
        }

        public final Builder setArrowOffset(float f) {
            this.mArrowOffset = TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
            return this;
        }

        public final Builder setView(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            this.mView = view;
            return this;
        }

        public final Builder setXOffset(int i) {
            this.mXOffset = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            return this;
        }

        public final Builder setYOffset(int i) {
            this.mYOffset = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            return this;
        }

        public Builder(BdpAppContext bdpAppContext) {
            Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
            this.bdpAppContext = bdpAppContext;
            this.mNeedInAnimation = true;
            this.mNeedOutAnimation = true;
            this.mAnimTime = 800L;
            this.mAutoDismissDelayMillis = 5000L;
            this.mUseDefaultView = true;
            this.mBubbleText = "";
            this.mTextSize = 13.0f;
            Typeface SANS_SERIF = Typeface.SANS_SERIF;
            Intrinsics.checkNotNullExpressionValue(SANS_SERIF, "SANS_SERIF");
            this.mTypeFace = SANS_SERIF;
            this.mNeedArrow = true;
            this.mPadding = 12.0f;
            this.mOutsideTouchable = true;
            this.mAdjustWithinScreen = true;
        }
    }

    public static final class Companion {
        @JvmStatic
        public final int getCurrentShowBubbleNumbers() {
            return Popover.currentShowBubbleNumbers;
        }
    }

    private final int getArrowHeight() {
        PopoverLayout popoverLayout = this.mBubbleLayout;
        if (popoverLayout != null) {
            return popoverLayout.getPadding();
        }
        return 0;
    }

    public final int getMeasuredHeight() {
        measure();
        return getContentView().getMeasuredHeight();
    }

    public final int getMeasuredWidth() {
        measure();
        return getContentView().getMeasuredWidth();
    }

    public final void hideView() {
        PopoverLayout popoverLayout = this.mBubbleLayout;
        if (popoverLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            popoverLayout = null;
        }
        popoverLayout.setVisibility(8);
    }

    private final int getBubbleHeight() {
        int measuredHeight = getMeasuredHeight();
        PopoverLayout popoverLayout = this.mBubbleLayout;
        if (popoverLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            popoverLayout = null;
        }
        return measuredHeight - (popoverLayout.getPadding() * 2);
    }

    private final int getBubbleWidth() {
        int measuredWidth = getMeasuredWidth();
        PopoverLayout popoverLayout = this.mBubbleLayout;
        if (popoverLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            popoverLayout = null;
        }
        return measuredWidth - (popoverLayout.getPadding() * 2);
    }

    @Override // android.widget.PopupWindow
    public void dismiss() {
        if (!this.isAlreadyDismiss) {
            animatorEasyInOut(false);
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.mDismissRunnable);
        }
    }

    private final void measure() {
        int i = this.mWidth;
        if (i != 0 && this.mHeight != 0) {
            getContentView().measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mHeight, 1073741824));
            return;
        }
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final void dismissDirectly() {
        if (!this.isAlreadyDismiss) {
            currentShowBubbleNumbers--;
            PopoverLayout popoverLayout = this.mBubbleLayout;
            if (popoverLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
                popoverLayout = null;
            }
            popoverLayout.setVisibility(8);
            onDestroy();
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.mDismissRunnable);
        }
    }

    public final void onDestroy() {
        AnimatorSet animatorSet = this.animSet;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.animSet;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.animSet = null;
        if (!this.activity.isFinishing() && isShowing()) {
            try {
                INVOKESPECIAL_com_tt_miniapp_view_popover_Popover_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.v.pop.pop11", "odes", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e("Popover", e);
            }
        }
    }

    private final void initContentView() {
        int i = this.mWidth;
        if (i != 0 && this.mHeight != 0) {
            setWidth(i);
            setHeight(this.mHeight);
            PopoverLayout.Companion companion = PopoverLayout.Companion;
            companion.setDefaultWidth(getWidth());
            companion.setDefaultHeight(getHeight());
        }
        PopoverLayout popoverLayout = null;
        if (this.mBgColor != 0) {
            PopoverLayout popoverLayout2 = this.mBubbleLayout;
            if (popoverLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
                popoverLayout2 = null;
            }
            popoverLayout2.setMBgColor(this.mBgColor);
        }
        PopoverLayout popoverLayout3 = this.mBubbleLayout;
        if (popoverLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            popoverLayout3 = null;
        }
        popoverLayout3.setBubbleOrientation(getOrientation(this.mGravity));
        if (this.mPadding != 0.0f) {
            PopoverLayout popoverLayout4 = this.mBubbleLayout;
            if (popoverLayout4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            } else {
                popoverLayout = popoverLayout4;
            }
            popoverLayout.setMPadding(this.mPadding);
        }
    }

    private final void setDefaultView() {
        TextView textView = new TextView(this.activity);
        this.mTextView = textView;
        if (this.mTextColor != 0) {
            textView.setTextColor(this.mTextColor);
        } else {
            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.activity, R.color.__res_0x7f0602cd));
        }
        TextView textView2 = this.mTextView;
        TextView textView3 = null;
        if (textView2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
            textView2 = null;
        }
        textView2.setTextAlignment(5);
        TextView textView4 = this.mTextView;
        if (textView4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
            textView4 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, new ViewGroup.LayoutParams(-2, -2));
        TextView textView5 = this.mTextView;
        if (textView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
            textView5 = null;
        }
        textView5.setGravity(17);
        TextView textView6 = this.mTextView;
        if (textView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
            textView6 = null;
        }
        textView6.setMaxLines(1);
        TextView textView7 = this.mTextView;
        if (textView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
            textView7 = null;
        }
        setBubbleLayout(textView7);
        if (!TextUtils.isEmpty(this.bubbleText)) {
            TextView textView8 = this.mTextView;
            if (textView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                textView8 = null;
            }
            textView8.setText(this.bubbleText);
        }
        if (this.bubbleTextRes != 0) {
            TextView textView9 = this.mTextView;
            if (textView9 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                textView9 = null;
            }
            textView9.setText(this.bubbleTextRes);
        }
        TextView textView10 = this.mTextView;
        if (textView10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
            textView10 = null;
        }
        TextView textView11 = this.mTextView;
        if (textView11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
            textView11 = null;
        }
        textView10.setText(PopoverUtilKt.endEllipsize(textView11.getText().toString(), PopoverLayout.Companion.getMaxTextLength()));
        if (this.mTextSize != 0.0f) {
            TextView textView12 = this.mTextView;
            if (textView12 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                textView12 = null;
            }
            textView12.setTextSize(this.mTextSize);
        }
        TextView textView13 = this.mTextView;
        if (textView13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTextView");
        } else {
            textView3 = textView13;
        }
        textView3.setTypeface(this.mTypeFace);
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_popover_Popover_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(PopupWindow popupWindow) {
        super.dismiss();
    }

    public final void setNeedInAnimation(boolean z) {
        this.mNeedInAnimation = z;
    }

    public final void setNeedOutAnimation(boolean z) {
        this.mNeedOutAnimation = z;
    }

    public final void setOnlyAlphaAnimation(boolean z) {
        this.mOnlyAlphaAnimation = z;
    }

    public final void setTargetLocation(Point targetLocation) {
        Intrinsics.checkNotNullParameter(targetLocation, "targetLocation");
        this.mTargetLocation = targetLocation;
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_popover_Popover_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(PopupWindow popupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_tt_miniapp_view_popover_Popover_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(popupWindow);
        }
        INVOKESPECIAL_com_tt_miniapp_view_popover_Popover_com_ss_android_ugc_aweme_lancet_DebugCheckLancet_popupWindowDismiss(popupWindow);
    }

    public final void setGravity$miniapp_basic_release(int i) {
        PopoverLayout popoverLayout = this.mBubbleLayout;
        if (popoverLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            popoverLayout = null;
        }
        popoverLayout.setBubbleOrientation(getOrientation(i));
    }

    public final void animatorEasyInOut(final boolean z) {
        final PopoverLayout popoverLayout = this.mBubbleLayout;
        if (popoverLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            popoverLayout = null;
        }
        if (!z) {
            currentShowBubbleNumbers--;
            this.isAlreadyDismiss = true;
            if (!this.mNeedOutAnimation) {
                popoverLayout.setVisibility(8);
                OnBubbleDismissListener onBubbleDismissListener = this.mDismissListener;
                if (onBubbleDismissListener != null) {
                    onBubbleDismissListener.bubbleDismiss();
                }
                onDestroy();
                return;
            }
        } else if (!this.mNeedInAnimation) {
            OnBubbleShowListener onBubbleShowListener = this.mShowListener;
            if (onBubbleShowListener != null) {
                onBubbleShowListener.bubbleShow();
            }
            popoverLayout.setVisibility(0);
            return;
        }
        this.animSet = new AnimatorSet();
        TimonTransmit.android_view_View_post(popoverLayout, new Runnable() { // from class: com.tt.miniapp.view.popover.Popover.animatorEasyInOut.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0053  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0062  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0068  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0077  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x0080  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x009b  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00a8  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00ae  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00bc  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x00c6  */
            /* JADX WARN: Removed duplicated region for block: B:52:0x00d6  */
            /* JADX WARN: Removed duplicated region for block: B:57:0x00e3  */
            /* JADX WARN: Removed duplicated region for block: B:69:0x0111  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0115  */
            /* JADX WARN: Removed duplicated region for block: B:78:0x0129  */
            /* JADX WARN: Removed duplicated region for block: B:79:0x012c  */
            /* JADX WARN: Removed duplicated region for block: B:80:0x0130  */
            /* JADX WARN: Removed duplicated region for block: B:81:0x0133  */
            /* JADX WARN: Removed duplicated region for block: B:82:0x0138  */
            /* JADX WARN: Removed duplicated region for block: B:83:0x013c  */
            /* JADX WARN: Removed duplicated region for block: B:84:0x0140  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 456
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.view.popover.Popover.AnonymousClass1.run():void");
            }
        });
    }

    private final void setBubbleLayout(View view) {
        PopoverLayout popoverLayout = new PopoverLayout(this.activity);
        this.mBubbleLayout = popoverLayout;
        popoverLayout.setBackgroundColor(0);
        PopoverLayout popoverLayout2 = this.mBubbleLayout;
        PopoverLayout popoverLayout3 = null;
        if (popoverLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            popoverLayout2 = null;
        }
        popoverLayout2.addView(view);
        PopoverLayout popoverLayout4 = this.mBubbleLayout;
        if (popoverLayout4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            popoverLayout4 = null;
        }
        popoverLayout4.setGravity(17);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        PopoverLayout popoverLayout5 = this.mBubbleLayout;
        if (popoverLayout5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            popoverLayout5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(popoverLayout5, marginLayoutParams);
        PopoverLayout popoverLayout6 = this.mBubbleLayout;
        if (popoverLayout6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            popoverLayout6 = null;
        }
        popoverLayout6.setVisibility(8);
        if (this.mBgColor != 0) {
            PopoverLayout popoverLayout7 = this.mBubbleLayout;
            if (popoverLayout7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
                popoverLayout7 = null;
            }
            popoverLayout7.setMBgColor(this.mBgColor);
        }
        PopoverLayout popoverLayout8 = this.mBubbleLayout;
        if (popoverLayout8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            popoverLayout8 = null;
        }
        popoverLayout8.setMNeedArrow(this.mNeedArrow);
        PopoverLayout popoverLayout9 = this.mBubbleLayout;
        if (popoverLayout9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            popoverLayout9 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(popoverLayout9, new View.OnClickListener() { // from class: com.tt.miniapp.view.popover.Popover.setBubbleLayout.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                ViewEventTracker.onViewClick(view2);
                com_tt_miniapp_view_popover_Popover$setBubbleLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view2);
            }

            public final void com_tt_miniapp_view_popover_Popover$setBubbleLayout$1__onClick$___twin___(View view2) {
                OnBubbleClickListener onBubbleClickListener = Popover.this.mClickListener;
                if (onBubbleClickListener != null) {
                    onBubbleClickListener.clickBubble();
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(Popover.this);
            }

            public static void com_tt_miniapp_view_popover_Popover$setBubbleLayout$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(ViewOnClickListenerC2437701 viewOnClickListenerC2437701, View view2) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_tt_miniapp_view_popover_Popover$setBubbleLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2437701, view2);
                } else {
                    OperateMonitor.onClick(view2, viewOnClickListenerC2437701.getClass().getName());
                    com_tt_miniapp_view_popover_Popover$setBubbleLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(viewOnClickListenerC2437701, view2);
                }
            }

            public static void com_tt_miniapp_view_popover_Popover$setBubbleLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(ViewOnClickListenerC2437701 viewOnClickListenerC2437701, View view2) {
                String simpleName;
                viewOnClickListenerC2437701.com_tt_miniapp_view_popover_Popover$setBubbleLayout$1__onClick$___twin___(view2);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC2437701.toString());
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
                    CatcherTrace.reportThrowable(e, "c.tt.m.v.pop.Popover$setBubbleLayout$1", "com_tt_miniapp_view_popover_Popover$setBubbleLayout$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        PopoverLayout popoverLayout10 = this.mBubbleLayout;
        if (popoverLayout10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
        } else {
            popoverLayout3 = popoverLayout10;
        }
        setContentView(popoverLayout3);
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public Popover(Builder builder) {
        View view;
        this.mNeedInAnimation = true;
        this.mNeedOutAnimation = true;
        this.mAnimTime = 800L;
        this.mAutoDismissDelayMillis = 5000L;
        this.mUseDefaultView = true;
        this.bubbleText = "";
        this.mTextSize = 13.0f;
        this.mTypeFace = Typeface.SANS_SERIF;
        this.mNeedArrow = true;
        this.mPadding = 12.0f;
        this.mOutsideTouchable = true;
        this.mAdjustWithinScreen = true;
        this.activity = builder.getMActivity();
        this.bdpAppContext = builder.getBdpAppContext();
        this.mGravity = builder.getMGravity();
        this.mArrowOffset = builder.getMArrowOffset();
        this.mBgColor = builder.getMBgColor();
        this.mNeedOverShoot = builder.getMNeedOverShoot();
        this.mNeedInAnimation = builder.getMNeedInAnimation();
        this.mNeedOutAnimation = builder.getMNeedOutAnimation();
        this.mXOffset = builder.getMXOffset();
        this.mYOffset = builder.getMYOffset();
        this.mAnimTime = builder.getMAnimTime();
        this.mAutoDismissDelayMillis = builder.getMAutoDismissDelayMillis();
        this.mUseDefaultView = builder.getMUseDefaultView();
        this.mView = builder.getMView();
        this.mHeight = builder.getMHeight();
        this.mWidth = builder.getMWidth();
        this.bubbleText = builder.getMBubbleText();
        this.bubbleTextRes = builder.getMBubbleTextRes();
        this.mTextSize = builder.getMTextSize();
        this.mTextColor = builder.getMTextColor();
        this.mTypeFace = builder.getMTypeFace();
        this.mClickListener = builder.getMClickListener();
        this.mDismissListener = builder.getMDismissListener();
        this.mShowListener = builder.getMShowListener();
        this.mNeedArrow = builder.getMNeedArrow();
        this.mPadding = builder.getMPadding();
        this.mOutsideTouchable = builder.getMOutsideTouchable();
        this.mAlignArrowPadding = builder.getMAlignArrowPadding();
        this.mAdjustWithinScreen = builder.getMAdjustWithinScreen();
        setWidth(-2);
        setHeight(-2);
        setFocusable(false);
        setOutsideTouchable(this.mOutsideTouchable);
        setClippingEnabled(false);
        setInputMethodMode(1);
        setSoftInputMode(16);
        if (!this.mUseDefaultView && (view = this.mView) != null) {
            setBubbleLayout(view);
            PopoverLayout popoverLayout = this.mBubbleLayout;
            if (popoverLayout == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
                popoverLayout = null;
            }
            popoverLayout.setUseDefaultView(false);
        } else {
            setDefaultView();
        }
        initContentView();
        this.mDismissRunnable = new Runnable() { // from class: com.tt.miniapp.view.popover.Popover$mDismissRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Popover popover = this.this$0;
                if (popover.enableAutoDismiss) {
                    popover.animatorEasyInOut(false);
                }
            }
        };
    }

    private final void setBubblePositionAndShow(View view, int i, boolean z) {
        int[] iArr = new int[2];
        Point point = this.mTargetLocation;
        if (point != null) {
            Intrinsics.checkNotNull(point);
            iArr[0] = point.x;
            iArr[1] = point.y;
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        }
        int[] iArrCalTargetPosition = calTargetPosition(z, i, view.getMeasuredWidth(), view.getMeasuredHeight());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, view, 0, iArr[0] + iArrCalTargetPosition[0], iArr[1] + iArrCalTargetPosition[1]);
    }

    public final void show(View view, int i, boolean z) {
        int bubbleWidth;
        if (!this.activity.isFinishing() && view != null && view.getWindowToken() != null) {
            this.mParentHeight = view.getMeasuredHeight();
            this.mParentWidth = view.getMeasuredWidth();
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.mDismissRunnable);
            this.mGravity = i;
            if (!isShowing()) {
                int orientation = getOrientation(i);
                measure();
                if (z) {
                    if (i != 48 && i != 80) {
                        bubbleWidth = getBubbleHeight();
                    } else {
                        bubbleWidth = getBubbleWidth();
                    }
                    this.mBubbleOffset = bubbleWidth / 2.0f;
                }
                PopoverLayout popoverLayout = this.mBubbleLayout;
                if (popoverLayout == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
                    popoverLayout = null;
                }
                popoverLayout.setBubbleParams(orientation, this.mArrowOffset + this.mBubbleOffset);
                if (this.mAdjustWithinScreen) {
                    adjustOffsetWithinScreenAndShow(view, i, z);
                } else {
                    setBubblePositionAndShow(view, i, z);
                }
                this.isAlreadyDismiss = false;
                if (this.mAutoDismissDelayMillis > 0) {
                    TimonTransmit.android_view_View_postDelayed(getContentView(), this.mDismissRunnable, this.mAutoDismissDelayMillis);
                }
                currentShowBubbleNumbers++;
                return;
            }
            INVOKESPECIAL_com_tt_miniapp_view_popover_Popover_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
        }
    }

    private final void adjustOffsetWithinScreenAndShow(View view, int i, boolean z) {
        int screenWidth;
        int[] iArr = new int[2];
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        Point point = this.mTargetLocation;
        if (point != null) {
            Intrinsics.checkNotNull(point);
            iArr[0] = point.x;
            iArr[1] = point.y;
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(view, iArr);
        }
        int[] iArrCalTargetPosition = calTargetPosition(z, i, view.getMeasuredWidth(), view.getMeasuredHeight());
        int screenWidth2 = iArr[0] + iArrCalTargetPosition[0];
        int screenHeight = iArr[1] + iArrCalTargetPosition[1];
        if (screenWidth2 < 0) {
            if (i != 3) {
                if (i != 48 && i != 80) {
                    screenWidth = 0;
                } else {
                    screenWidth = -screenWidth2;
                }
                screenWidth2 = 0;
            } else {
                if (this.hasReverseDirection) {
                    this.mXOffset = 0;
                    this.mYOffset = 0;
                    this.mArrowOffset = 0.0f;
                    show(view, 48, z);
                    return;
                }
                this.mXOffset = -this.mXOffset;
                this.mArrowOffset = getBubbleWidth() - this.mArrowOffset;
                show(view, 5, z);
                return;
            }
        } else {
            int i2 = screenWidth2 + measuredWidth;
            if (i2 > PopoverUtilKt.getScreenWidth(this.activity)) {
                if (i != 5) {
                    if (i != 48 && i != 80) {
                        screenWidth = 0;
                    } else {
                        screenWidth = i2 - PopoverUtilKt.getScreenWidth(this.activity);
                    }
                    screenWidth2 = PopoverUtilKt.getScreenWidth(this.activity) - measuredWidth;
                } else {
                    if (this.hasReverseDirection) {
                        this.mXOffset = 0;
                        this.mYOffset = 0;
                        this.mArrowOffset = 0.0f;
                        show(view, 48, z);
                        return;
                    }
                    this.mXOffset = -this.mXOffset;
                    this.mArrowOffset = getBubbleWidth() - this.mArrowOffset;
                    show(view, 3, z);
                    return;
                }
            } else {
                screenWidth = 0;
            }
        }
        if (screenHeight < 0) {
            if (i != 3 && i != 5) {
                if (i == 48) {
                    this.mYOffset = -this.mYOffset;
                    this.mArrowOffset = getBubbleHeight() - this.mArrowOffset;
                    show(view, 80, z);
                    return;
                }
            } else {
                screenWidth = -screenHeight;
            }
            screenHeight = 0;
        } else {
            int i3 = screenHeight + measuredHeight;
            if (i3 > PopoverUtilKt.getScreenHeight(this.activity)) {
                if (i != 3 && i != 5) {
                    if (i == 80) {
                        this.mYOffset = -this.mYOffset;
                        this.mArrowOffset = getBubbleHeight() - this.mArrowOffset;
                        show(view, 48, z);
                        return;
                    }
                } else {
                    screenWidth = i3 - PopoverUtilKt.getScreenHeight(this.activity);
                }
                screenHeight = PopoverUtilKt.getScreenHeight(this.activity) - measuredHeight;
            }
        }
        PopoverLayout popoverLayout = this.mBubbleLayout;
        PopoverLayout popoverLayout2 = null;
        if (popoverLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
            popoverLayout = null;
        }
        PopoverLayout popoverLayout3 = this.mBubbleLayout;
        if (popoverLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mBubbleLayout");
        } else {
            popoverLayout2 = popoverLayout3;
        }
        popoverLayout.updateBubbleArrowOffset(popoverLayout2.getArrowOffset() + screenWidth);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, view, 0, screenWidth2, screenHeight);
    }

    @Override // android.widget.PopupWindow
    public void showAtLocation(View anchor, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        try {
            INVOKESPECIAL_com_tt_miniapp_view_popover_Popover_com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation(this, anchor, i, i2, i3);
            animatorEasyInOut(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.v.pop.pop11", "satloc1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("Popover", e);
        }
    }

    private final int[] calTargetPosition(boolean z, int i, int i2, int i3) {
        int measuredHeight;
        int measuredHeight2;
        int measuredWidth;
        int measuredWidth2;
        int[] iArr = new int[2];
        if (this.mAlignArrowPadding && !z) {
            int i4 = this.mGravity;
            if (i4 != 3 && i4 != 5) {
                if (i4 == 48 || i4 == 80) {
                    this.mXOffset -= getArrowHeight();
                }
            } else {
                this.mYOffset -= getArrowHeight();
            }
        }
        if (i != 3) {
            if (i != 5) {
                if (i != 48) {
                    if (i == 80) {
                        if (z) {
                            measuredWidth2 = (i2 - getMeasuredWidth()) / 2;
                        } else {
                            measuredWidth2 = 0;
                        }
                        iArr[0] = this.mXOffset + measuredWidth2;
                        iArr[1] = this.mYOffset + i3;
                    }
                    return iArr;
                }
                if (z) {
                    measuredWidth = (i2 - getMeasuredWidth()) / 2;
                } else {
                    measuredWidth = 0;
                }
                iArr[0] = this.mXOffset + measuredWidth;
                iArr[1] = (-getMeasuredHeight()) + this.mYOffset;
                return iArr;
            }
            if (z) {
                measuredHeight2 = (i3 - getMeasuredHeight()) / 2;
            } else {
                measuredHeight2 = 0;
            }
            iArr[0] = this.mXOffset + i2;
            iArr[1] = this.mYOffset + measuredHeight2;
            return iArr;
        }
        if (z) {
            measuredHeight = (i3 - getMeasuredHeight()) / 2;
        } else {
            measuredHeight = 0;
        }
        iArr[0] = this.mXOffset - getMeasuredWidth();
        iArr[1] = this.mYOffset + measuredHeight;
        return iArr;
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_popover_Popover_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_popover_Popover_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        INVOKESPECIAL_com_tt_miniapp_view_popover_Popover_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(popupWindow, view, i, i2, i3);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    public static void INVOKESPECIAL_com_tt_miniapp_view_popover_Popover_com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_tt_miniapp_view_popover_Popover_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation(popupWindow, view, i, i2, i3);
            return;
        }
        ModalEventMonitor.record(2, popupWindow.getClass().getName());
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZJ(popupWindow, view);
        }
        INVOKESPECIAL_com_tt_miniapp_view_popover_Popover_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation(popupWindow, view, i, i2, i3);
        PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(popupWindow);
    }
}
