package com.bytedance.ies.uikit.refresh;

import X.C0XNL;
import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Transformation;
import androidx.core.view.MotionEventCompat;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* loaded from: classes46.dex */
public class I18nSwipeRefreshLayout extends ViewGroup {
    public int mActivePointerId;
    public Animation mAlphaMaxAnimation;
    public Animation mAlphaStartAnimation;
    public final Animation mAnimateToCorrectPosition;
    public final Animation mAnimateToStartPosition;
    public int mCircleHeight;
    public CircleImageView mCircleView;
    public int mCircleViewIndex;
    public int mCircleWidth;
    public int mCurrentTargetOffsetTop;
    public final DecelerateInterpolator mDecelerateInterpolator;
    public int mFrom;
    public float mInitialMotionY;
    public boolean mIsBeingDragged;
    public OnRefreshListener mListener;
    public int mMediumAnimationDuration;
    public boolean mNotify;
    public boolean mOriginalOffsetCalculated;
    public int mOriginalOffsetTop;
    public MaterialProgressDrawable mProgress;
    public Animation.AnimationListener mRefreshListener;
    public boolean mRefreshing;
    public boolean mReturningToStart;
    public boolean mScale;
    public Animation mScaleAnimation;
    public Animation mScaleDownAnimation;
    public Animation mScaleDownToStartAnimation;
    public LeanRefreshListener mSmartListener;
    public float mSpinnerFinalOffset;
    public float mStartingScale;
    public View mTarget;
    public float mTotalDragDistance;
    public int mTouchSlop;
    public boolean mUsingCustomStart;
    public static final String LOG_TAG = "I18nSwipeRefreshLayout";
    public static final int[] LAYOUT_ATTRS = {R.attr.enabled};

    public interface LeanRefreshListener {
        void onCancelRefresh();

        void onGoingRefresh();
    }

    public interface OnRefreshListener {
        void onRefresh();
    }

    private boolean isAlphaUsedForScale() {
        return false;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_refresh_I18nSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(this, motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_ies_uikit_refresh_I18nSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z) {
    }

    public boolean isRefreshing() {
        return this.mRefreshing;
    }

    public boolean canChildScrollUp() {
        return ViewCompat.canScrollVertically(this.mTarget, -1);
    }

    private void startProgressAlphaMaxAnimation() {
        this.mAlphaMaxAnimation = startAlphaAnimation(this.mProgress.getAlpha(), 255);
    }

    private void startProgressAlphaStartAnimation() {
        this.mAlphaStartAnimation = startAlphaAnimation(this.mProgress.getAlpha(), 76);
    }

    private void ensureTarget() {
        if (this.mTarget == null) {
            for (int i = 0; i < getChildCount(); i++) {
                View childAt = getChildAt(i);
                if (!childAt.equals(this.mCircleView)) {
                    this.mTarget = childAt;
                    return;
                }
            }
        }
    }

    private void createProgressView() {
        this.mCircleView = new CircleImageView(getContext(), -328966, 20.0f);
        MaterialProgressDrawable materialProgressDrawable = new MaterialProgressDrawable(getContext(), this);
        this.mProgress = materialProgressDrawable;
        materialProgressDrawable.setBackgroundColor(-328966);
        this.mCircleView.setImageDrawable(this.mProgress);
        this.mCircleView.setVisibility(8);
        addView(this.mCircleView);
    }

    public void setColorScheme(int... iArr) {
        setColorSchemeResources(iArr);
    }

    public void setDistanceToTriggerSync(int i) {
        this.mTotalDragDistance = i;
    }

    public void setOnRefreshListener(OnRefreshListener onRefreshListener) {
        this.mListener = onRefreshListener;
    }

    public void setStartEndRefreshListener(LeanRefreshListener leanRefreshListener) {
        this.mSmartListener = leanRefreshListener;
    }

    public I18nSwipeRefreshLayout(Context context) {
        this(context, null);
    }

    public void setColorSchemeColors(int... iArr) {
        ensureTarget();
        this.mProgress.setColorSchemeColors(iArr);
    }

    public void setColorViewAlpha(int i) {
        this.mCircleView.getBackground().setAlpha(i);
        this.mProgress.setAlpha(i);
    }

    private boolean isAnimationRunning(Animation animation) {
        if (animation != null && animation.hasStarted() && !animation.hasEnded()) {
            return true;
        }
        return false;
    }

    private void onSecondaryPointerUp(MotionEvent motionEvent) {
        int i;
        int actionIndex = MotionEventCompat.getActionIndex(motionEvent);
        if (MotionEventCompat.getPointerId(motionEvent, actionIndex) == this.mActivePointerId) {
            if (actionIndex == 0) {
                i = 1;
            } else {
                i = 0;
            }
            this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, i);
        }
    }

    public void moveToStart(float f) {
        setTargetOffsetTopAndBottom((this.mFrom + ((int) ((this.mOriginalOffsetTop - r1) * f))) - this.mCircleView.getTop(), false);
    }

    public void setAnimationProgress(float f) {
        if (isAlphaUsedForScale()) {
            setColorViewAlpha((int) (f * 255.0f));
        } else {
            ViewCompat.setScaleX(this.mCircleView, f);
            ViewCompat.setScaleY(this.mCircleView, f);
        }
    }

    public void setColorSchemeResources(int... iArr) {
        Resources resources = getResources();
        int[] iArr2 = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            iArr2[i] = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(resources, iArr[i]);
        }
        setColorSchemeColors(iArr2);
    }

    public void setProgressBackgroundColor(int i) {
        this.mCircleView.setBackgroundColor(i);
        this.mProgress.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), i));
    }

    public void startScaleDownAnimation(Animation.AnimationListener animationListener) {
        Animation animation = new Animation() { // from class: com.bytedance.ies.uikit.refresh.I18nSwipeRefreshLayout.3
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                I18nSwipeRefreshLayout.this.setAnimationProgress(1.0f - f);
            }
        };
        this.mScaleDownAnimation = animation;
        animation.setDuration(150L);
        this.mCircleView.setAnimationListener(animationListener);
        this.mCircleView.clearAnimation();
        this.mCircleView.startAnimation(this.mScaleDownAnimation);
    }

    private void startScaleUpAnimation(Animation.AnimationListener animationListener) {
        this.mCircleView.setVisibility(0);
        this.mProgress.setAlpha(255);
        Animation animation = new Animation() { // from class: com.bytedance.ies.uikit.refresh.I18nSwipeRefreshLayout.2
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                I18nSwipeRefreshLayout.this.setAnimationProgress(f);
            }
        };
        this.mScaleAnimation = animation;
        animation.setDuration(this.mMediumAnimationDuration);
        if (animationListener != null) {
            this.mCircleView.setAnimationListener(animationListener);
        }
        this.mCircleView.clearAnimation();
        this.mCircleView.startAnimation(this.mScaleAnimation);
    }

    public void setRefreshing(boolean z) {
        float f;
        if (z && this.mRefreshing != z) {
            this.mRefreshing = z;
            if (!this.mUsingCustomStart) {
                f = this.mSpinnerFinalOffset + this.mOriginalOffsetTop;
            } else {
                f = this.mSpinnerFinalOffset;
            }
            setTargetOffsetTopAndBottom(((int) f) - this.mCurrentTargetOffsetTop, true);
            this.mNotify = false;
            startScaleUpAnimation(this.mRefreshListener);
            return;
        }
        setRefreshing(z, false);
    }

    public void setSize(int i) {
        if (i != 0 && i != 1) {
            return;
        }
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        if (i == 0) {
            int i2 = (int) (displayMetrics.density * 56.0f);
            this.mCircleWidth = i2;
            this.mCircleHeight = i2;
        } else {
            int i3 = (int) (displayMetrics.density * 40.0f);
            this.mCircleWidth = i3;
            this.mCircleHeight = i3;
        }
        this.mCircleView.setImageDrawable(null);
        this.mProgress.updateSizes(i);
        this.mCircleView.setImageDrawable(this.mProgress);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean com_bytedance_ies_uikit_refresh_I18nSwipeRefreshLayout__onInterceptTouchEvent$___twin___(android.view.MotionEvent r7) {
        /*
            r6 = this;
            r6.ensureTarget()
            int r1 = androidx.core.view.MotionEventCompat.getActionMasked(r7)
            boolean r0 = r6.mReturningToStart
            r4 = 0
            if (r0 == 0) goto L10
            if (r1 != 0) goto L10
            r6.mReturningToStart = r4
        L10:
            boolean r0 = r6.isEnabled()
            if (r0 == 0) goto L93
            boolean r0 = r6.mReturningToStart
            if (r0 != 0) goto L93
            boolean r0 = r6.canChildScrollUp()
            if (r0 != 0) goto L93
            boolean r0 = r6.mRefreshing
            if (r0 != 0) goto L93
            r5 = -1082130432(0xffffffffbf800000, float:-1.0)
            r3 = -1
            r2 = 1
            if (r1 == 0) goto L47
            if (r1 == r2) goto L3b
            r0 = 2
            if (r1 == r0) goto L66
            r0 = 3
            if (r1 == r0) goto L3b
            r0 = 6
            if (r1 != r0) goto L38
            r6.onSecondaryPointerUp(r7)
        L38:
            boolean r0 = r6.mIsBeingDragged
            return r0
        L3b:
            r6.mIsBeingDragged = r4
            com.bytedance.ies.uikit.refresh.I18nSwipeRefreshLayout$LeanRefreshListener r0 = r6.mSmartListener
            if (r0 == 0) goto L44
            r0.onCancelRefresh()
        L44:
            r6.mActivePointerId = r3
            goto L38
        L47:
            int r1 = r6.mOriginalOffsetTop
            com.bytedance.ies.uikit.refresh.CircleImageView r0 = r6.mCircleView
            int r0 = r0.getTop()
            int r1 = r1 - r0
            r6.setTargetOffsetTopAndBottom(r1, r2)
            int r0 = androidx.core.view.MotionEventCompat.getPointerId(r7, r4)
            r6.mActivePointerId = r0
            r6.mIsBeingDragged = r4
            float r1 = r6.getMotionEventY(r7, r0)
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L64
            return r4
        L64:
            r6.mInitialMotionY = r1
        L66:
            int r0 = r6.mActivePointerId
            if (r0 != r3) goto L6b
            return r4
        L6b:
            float r1 = r6.getMotionEventY(r7, r0)
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 != 0) goto L74
            return r4
        L74:
            float r0 = r6.mInitialMotionY
            float r1 = r1 - r0
            int r0 = r6.mTouchSlop
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L38
            boolean r0 = r6.mIsBeingDragged
            if (r0 != 0) goto L38
            r6.mIsBeingDragged = r2
            com.bytedance.ies.uikit.refresh.I18nSwipeRefreshLayout$LeanRefreshListener r0 = r6.mSmartListener
            if (r0 == 0) goto L8b
            r0.onGoingRefresh()
        L8b:
            com.bytedance.ies.uikit.refresh.MaterialProgressDrawable r1 = r6.mProgress
            r0 = 76
            r1.setAlpha(r0)
            goto L38
        L93:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.uikit.refresh.I18nSwipeRefreshLayout.com_bytedance_ies_uikit_refresh_I18nSwipeRefreshLayout__onInterceptTouchEvent$___twin___(android.view.MotionEvent):boolean");
    }

    public boolean com_bytedance_ies_uikit_refresh_I18nSwipeRefreshLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        Animation.AnimationListener animationListener;
        float f;
        int actionMasked = MotionEventCompat.getActionMasked(motionEvent);
        if (this.mReturningToStart && actionMasked == 0) {
            this.mReturningToStart = false;
        }
        if (!isEnabled() || this.mReturningToStart || canChildScrollUp()) {
            return false;
        }
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                onSecondaryPointerUp(motionEvent);
                            }
                        } else {
                            this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, MotionEventCompat.getActionIndex(motionEvent));
                            return true;
                        }
                    }
                } else {
                    int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, this.mActivePointerId);
                    if (iFindPointerIndex < 0) {
                        return false;
                    }
                    try {
                        float y = (MotionEventCompat.getY(motionEvent, iFindPointerIndex) - this.mInitialMotionY) * 0.5f;
                        if (this.mIsBeingDragged) {
                            this.mProgress.showArrow(true);
                            float f2 = y / this.mTotalDragDistance;
                            if (f2 < 0.0f) {
                                return false;
                            }
                            float fMin = Math.min(1.0f, Math.abs(f2));
                            float fMax = (((float) Math.max(fMin - 0.4d, 0.0d)) * 5.0f) / 3.0f;
                            float fAbs = Math.abs(y) - this.mTotalDragDistance;
                            if (this.mUsingCustomStart) {
                                f = this.mSpinnerFinalOffset - this.mOriginalOffsetTop;
                            } else {
                                f = this.mSpinnerFinalOffset;
                            }
                            double dMax = Math.max(0.0f, Math.min(fAbs, f * 2.0f) / f) / 4.0f;
                            float fPow = ((float) (dMax - Math.pow(dMax, 2.0d))) * 2.0f;
                            int i = this.mOriginalOffsetTop + ((int) ((f * fMin) + (f * fPow * 2.0f)));
                            if (this.mCircleView.getVisibility() != 0) {
                                this.mCircleView.setVisibility(0);
                            }
                            if (!this.mScale) {
                                ViewCompat.setScaleX(this.mCircleView, 1.0f);
                                ViewCompat.setScaleY(this.mCircleView, 1.0f);
                            }
                            float f3 = this.mTotalDragDistance;
                            if (y < f3) {
                                if (this.mScale) {
                                    setAnimationProgress(y / f3);
                                }
                                if (this.mProgress.getAlpha() > 76 && !isAnimationRunning(this.mAlphaStartAnimation)) {
                                    startProgressAlphaStartAnimation();
                                }
                                this.mProgress.setStartEndTrim(0.0f, Math.min(0.8f, fMax * 0.8f));
                                this.mProgress.setArrowScale(Math.min(1.0f, fMax));
                            } else if (this.mProgress.getAlpha() < 255 && !isAnimationRunning(this.mAlphaMaxAnimation)) {
                                startProgressAlphaMaxAnimation();
                            }
                            this.mProgress.setProgressRotation((((fMax * 0.4f) - 0.25f) + (fPow * 2.0f)) * 0.5f);
                            setTargetOffsetTopAndBottom(i - this.mCurrentTargetOffsetTop, true);
                            return true;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.uik.ref.I18nSwipeRefreshLayout", "com_bytedance_ies_uikit_refresh_I18nSwipeRefreshLayout__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return true;
                    }
                }
                return true;
            }
            int i2 = this.mActivePointerId;
            if (i2 == -1) {
                return false;
            }
            try {
                float y2 = (MotionEventCompat.getY(motionEvent, MotionEventCompat.findPointerIndex(motionEvent, i2)) - this.mInitialMotionY) * 0.5f;
                this.mIsBeingDragged = false;
                if (y2 > this.mTotalDragDistance) {
                    setRefreshing(true, true);
                } else {
                    this.mRefreshing = false;
                    this.mProgress.setStartEndTrim(0.0f, 0.0f);
                    if (!this.mScale) {
                        animationListener = new Animation.AnimationListener() { // from class: com.bytedance.ies.uikit.refresh.I18nSwipeRefreshLayout.5
                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationRepeat(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationStart(Animation animation) {
                            }

                            @Override // android.view.animation.Animation.AnimationListener
                            public void onAnimationEnd(Animation animation) {
                                I18nSwipeRefreshLayout i18nSwipeRefreshLayout = I18nSwipeRefreshLayout.this;
                                if (!i18nSwipeRefreshLayout.mScale) {
                                    i18nSwipeRefreshLayout.startScaleDownAnimation(null);
                                }
                            }
                        };
                    } else {
                        animationListener = null;
                    }
                    animateOffsetToStartPosition(this.mCurrentTargetOffsetTop, animationListener);
                    this.mProgress.showArrow(false);
                    LeanRefreshListener leanRefreshListener = this.mSmartListener;
                    if (leanRefreshListener != null) {
                        leanRefreshListener.onCancelRefresh();
                    }
                }
                this.mActivePointerId = -1;
                return false;
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.ie.uik.ref.I18nSwipeRefreshLayout", "com_bytedance_ies_uikit_refresh_I18nSwipeRefreshLayout__onTouchEvent$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return true;
            }
        }
        this.mActivePointerId = MotionEventCompat.getPointerId(motionEvent, 0);
        this.mIsBeingDragged = false;
        return true;
    }

    private float getMotionEventY(MotionEvent motionEvent, int i) {
        int iFindPointerIndex = MotionEventCompat.findPointerIndex(motionEvent, i);
        if (iFindPointerIndex < 0) {
            return -1.0f;
        }
        return MotionEventCompat.getY(motionEvent, iFindPointerIndex);
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i, int i2) {
        int i3 = this.mCircleViewIndex;
        if (i3 < 0) {
            return i2;
        }
        if (i2 == i - 1) {
            return i3;
        }
        if (i2 >= i3) {
            return i2 + 1;
        }
        return i2;
    }

    public void setProgressViewEndTarget(boolean z, int i) {
        this.mSpinnerFinalOffset = i;
        this.mScale = z;
        this.mCircleView.invalidate();
    }

    private void setRefreshing(boolean z, boolean z2) {
        if (this.mRefreshing != z) {
            this.mNotify = z2;
            ensureTarget();
            this.mRefreshing = z;
            if (z) {
                animateOffsetToCorrectPosition(this.mCurrentTargetOffsetTop, this.mRefreshListener);
            } else {
                startScaleDownAnimation(this.mRefreshListener);
            }
        }
    }

    public void setTargetOffsetTopAndBottom(int i, boolean z) {
        this.mCircleView.bringToFront();
        this.mCircleView.offsetTopAndBottom(i);
        this.mCurrentTargetOffsetTop = this.mCircleView.getTop();
    }

    private void animateOffsetToCorrectPosition(int i, Animation.AnimationListener animationListener) {
        this.mFrom = i;
        this.mAnimateToCorrectPosition.reset();
        this.mAnimateToCorrectPosition.setDuration(200L);
        this.mAnimateToCorrectPosition.setInterpolator(this.mDecelerateInterpolator);
        if (animationListener != null) {
            this.mCircleView.setAnimationListener(animationListener);
        }
        this.mCircleView.clearAnimation();
        this.mCircleView.startAnimation(this.mAnimateToCorrectPosition);
    }

    private void animateOffsetToStartPosition(int i, Animation.AnimationListener animationListener) {
        if (this.mScale) {
            startScaleDownReturnToStartAnimation(i, animationListener);
            return;
        }
        this.mFrom = i;
        this.mAnimateToStartPosition.reset();
        this.mAnimateToStartPosition.setDuration(200L);
        this.mAnimateToStartPosition.setInterpolator(this.mDecelerateInterpolator);
        if (animationListener != null) {
            this.mCircleView.setAnimationListener(animationListener);
        }
        this.mCircleView.clearAnimation();
        this.mCircleView.startAnimation(this.mAnimateToStartPosition);
    }

    public static boolean com_bytedance_ies_uikit_refresh_I18nSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent(I18nSwipeRefreshLayout i18nSwipeRefreshLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(i18nSwipeRefreshLayout.com_bytedance_ies_uikit_refresh_I18nSwipeRefreshLayout__onInterceptTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZIZ(zBooleanValue, motionEvent, i18nSwipeRefreshLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.ref.I18nSwipeRefreshLayout", "com_bytedance_ies_uikit_refresh_I18nSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onInterceptTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static boolean com_bytedance_ies_uikit_refresh_I18nSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(I18nSwipeRefreshLayout i18nSwipeRefreshLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(i18nSwipeRefreshLayout.com_bytedance_ies_uikit_refresh_I18nSwipeRefreshLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, i18nSwipeRefreshLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.uik.ref.I18nSwipeRefreshLayout", "com_bytedance_ies_uikit_refresh_I18nSwipeRefreshLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private Animation startAlphaAnimation(final int i, final int i2) {
        if (this.mScale && isAlphaUsedForScale()) {
            return null;
        }
        Animation animation = new Animation() { // from class: com.bytedance.ies.uikit.refresh.I18nSwipeRefreshLayout.4
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                I18nSwipeRefreshLayout.this.mProgress.setAlpha((int) (i + ((i2 - r2) * f)));
            }
        };
        animation.setDuration(300L);
        this.mCircleView.setAnimationListener(null);
        this.mCircleView.clearAnimation();
        this.mCircleView.startAnimation(animation);
        return animation;
    }

    private void startScaleDownReturnToStartAnimation(int i, Animation.AnimationListener animationListener) {
        this.mFrom = i;
        if (isAlphaUsedForScale()) {
            this.mStartingScale = this.mProgress.getAlpha();
        } else {
            this.mStartingScale = ViewCompat.getScaleX(this.mCircleView);
        }
        Animation animation = new Animation() { // from class: com.bytedance.ies.uikit.refresh.I18nSwipeRefreshLayout.8
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                I18nSwipeRefreshLayout i18nSwipeRefreshLayout = I18nSwipeRefreshLayout.this;
                float f2 = i18nSwipeRefreshLayout.mStartingScale;
                i18nSwipeRefreshLayout.setAnimationProgress(f2 + ((-f2) * f));
                I18nSwipeRefreshLayout.this.moveToStart(f);
            }
        };
        this.mScaleDownToStartAnimation = animation;
        animation.setDuration(150L);
        if (animationListener != null) {
            this.mCircleView.setAnimationListener(animationListener);
        }
        this.mCircleView.clearAnimation();
        this.mCircleView.startAnimation(this.mScaleDownToStartAnimation);
    }

    public I18nSwipeRefreshLayout(Context context, AttributeSet attributeSet) throws SecurityException {
        super(context, attributeSet);
        this.mTotalDragDistance = -1.0f;
        this.mActivePointerId = -1;
        this.mCircleViewIndex = -1;
        this.mRefreshListener = new Animation.AnimationListener() { // from class: com.bytedance.ies.uikit.refresh.I18nSwipeRefreshLayout.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                OnRefreshListener onRefreshListener;
                I18nSwipeRefreshLayout i18nSwipeRefreshLayout = I18nSwipeRefreshLayout.this;
                if (i18nSwipeRefreshLayout.mRefreshing) {
                    i18nSwipeRefreshLayout.mProgress.setAlpha(255);
                    I18nSwipeRefreshLayout.this.mProgress.start();
                    I18nSwipeRefreshLayout i18nSwipeRefreshLayout2 = I18nSwipeRefreshLayout.this;
                    if (i18nSwipeRefreshLayout2.mNotify && (onRefreshListener = i18nSwipeRefreshLayout2.mListener) != null) {
                        onRefreshListener.onRefresh();
                    }
                } else {
                    i18nSwipeRefreshLayout.mProgress.stop();
                    I18nSwipeRefreshLayout.this.mCircleView.setVisibility(8);
                    I18nSwipeRefreshLayout.this.setColorViewAlpha(255);
                    I18nSwipeRefreshLayout i18nSwipeRefreshLayout3 = I18nSwipeRefreshLayout.this;
                    if (i18nSwipeRefreshLayout3.mScale) {
                        i18nSwipeRefreshLayout3.setAnimationProgress(0.0f);
                    } else {
                        i18nSwipeRefreshLayout3.setTargetOffsetTopAndBottom(i18nSwipeRefreshLayout3.mOriginalOffsetTop - i18nSwipeRefreshLayout3.mCurrentTargetOffsetTop, true);
                    }
                }
                I18nSwipeRefreshLayout i18nSwipeRefreshLayout4 = I18nSwipeRefreshLayout.this;
                i18nSwipeRefreshLayout4.mCurrentTargetOffsetTop = i18nSwipeRefreshLayout4.mCircleView.getTop();
            }
        };
        this.mAnimateToCorrectPosition = new Animation() { // from class: com.bytedance.ies.uikit.refresh.I18nSwipeRefreshLayout.6
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                int iAbs;
                I18nSwipeRefreshLayout i18nSwipeRefreshLayout = I18nSwipeRefreshLayout.this;
                if (!i18nSwipeRefreshLayout.mUsingCustomStart) {
                    iAbs = (int) (i18nSwipeRefreshLayout.mSpinnerFinalOffset - Math.abs(i18nSwipeRefreshLayout.mOriginalOffsetTop));
                } else {
                    iAbs = (int) i18nSwipeRefreshLayout.mSpinnerFinalOffset;
                }
                I18nSwipeRefreshLayout i18nSwipeRefreshLayout2 = I18nSwipeRefreshLayout.this;
                I18nSwipeRefreshLayout.this.setTargetOffsetTopAndBottom((i18nSwipeRefreshLayout2.mFrom + ((int) ((iAbs - r2) * f))) - i18nSwipeRefreshLayout2.mCircleView.getTop(), false);
            }
        };
        this.mAnimateToStartPosition = new Animation() { // from class: com.bytedance.ies.uikit.refresh.I18nSwipeRefreshLayout.7
            @Override // android.view.animation.Animation
            public void applyTransformation(float f, Transformation transformation) {
                I18nSwipeRefreshLayout.this.moveToStart(f);
            }
        };
        this.mTouchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
        this.mMediumAnimationDuration = getResources().getInteger(R.integer.config_mediumAnimTime);
        setWillNotDraw(false);
        this.mDecelerateInterpolator = new DecelerateInterpolator(2.0f);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, LAYOUT_ATTRS);
        setEnabled(typedArrayObtainStyledAttributes.getBoolean(0, true));
        typedArrayObtainStyledAttributes.recycle();
        DisplayMetrics displayMetrics = getResources().getDisplayMetrics();
        float f = displayMetrics.density;
        this.mCircleWidth = (int) (f * 40.0f);
        this.mCircleHeight = (int) (f * 40.0f);
        createProgressView();
        ViewCompat.setChildrenDrawingOrderEnabled(this, true);
        float f2 = displayMetrics.density * 64.0f;
        this.mSpinnerFinalOffset = f2;
        this.mTotalDragDistance = f2;
    }

    @Override // android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        if (this.mTarget == null) {
            ensureTarget();
        }
        View view = this.mTarget;
        if (view == null) {
            return;
        }
        view.measure(View.MeasureSpec.makeMeasureSpec((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), 1073741824), View.MeasureSpec.makeMeasureSpec((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), 1073741824));
        this.mCircleView.measure(View.MeasureSpec.makeMeasureSpec(this.mCircleWidth, 1073741824), View.MeasureSpec.makeMeasureSpec(this.mCircleHeight, 1073741824));
        if (!this.mUsingCustomStart && !this.mOriginalOffsetCalculated) {
            this.mOriginalOffsetCalculated = true;
            int i3 = -this.mCircleView.getMeasuredHeight();
            this.mOriginalOffsetTop = i3;
            this.mCurrentTargetOffsetTop = i3;
        }
        this.mCircleViewIndex = -1;
        for (int i4 = 0; i4 < getChildCount(); i4++) {
            if (getChildAt(i4) == this.mCircleView) {
                this.mCircleViewIndex = i4;
                return;
            }
        }
    }

    public void setProgressViewOffset(boolean z, int i, int i2) {
        this.mScale = z;
        this.mCircleView.setVisibility(8);
        this.mCurrentTargetOffsetTop = i;
        this.mOriginalOffsetTop = i;
        this.mSpinnerFinalOffset = i2;
        this.mUsingCustomStart = true;
        this.mCircleView.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int measuredWidth = getMeasuredWidth();
        int measuredHeight = getMeasuredHeight();
        if (getChildCount() == 0) {
            return;
        }
        if (this.mTarget == null) {
            ensureTarget();
        }
        View view = this.mTarget;
        if (view == null) {
            return;
        }
        int paddingLeft = getPaddingLeft();
        int paddingTop = getPaddingTop();
        view.layout(paddingLeft, paddingTop, ((measuredWidth - getPaddingLeft()) - getPaddingRight()) + paddingLeft, ((measuredHeight - getPaddingTop()) - getPaddingBottom()) + paddingTop);
        int measuredWidth2 = this.mCircleView.getMeasuredWidth();
        int measuredHeight2 = this.mCircleView.getMeasuredHeight();
        int i5 = measuredWidth / 2;
        int i6 = measuredWidth2 / 2;
        int i7 = this.mCurrentTargetOffsetTop;
        this.mCircleView.layout(i5 - i6, i7, i5 + i6, measuredHeight2 + i7);
    }
}
