package com.lynx.tasm.behavior.ui.list.container;

import android.content.Context;
import android.view.ViewConfiguration;
import android.view.animation.AnimationUtils;
import android.view.animation.Interpolator;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;

/* loaded from: classes46.dex */
public class ListCustomScroller {
    public final boolean mFlywheel;
    public Interpolator mInterpolator;
    public int mMode;
    public final SplineOverScroller mScrollerX;
    public final SplineOverScroller mScrollerY;

    public static class SplineOverScroller {
        public static final float INFLEXION = 0.35f;
        public float mCurrVelocity;
        public int mCurrentPosition;
        public float mDeceleration;
        public int mDuration;
        public int mFinal;
        public int mOver;
        public float mPhysicalCoeff;
        public int mSplineDistance;
        public int mSplineDuration;
        public int mStart;
        public long mStartTime;
        public int mVelocity;
        public static float DECELERATION_RATE = (float) (Math.log(0.78d) / Math.log(0.9d));
        public static final float[] SPLINE_POSITION = new float[101];
        public static final float[] SPLINE_TIME = new float[101];
        public float mFlingFriction = ViewConfiguration.getScrollFriction();
        public int mState = 0;
        public boolean mFinished = true;

        private float adjustDurationFromLimitedDistance(float f, float f2, int i) {
            return (float) (((i * 1.0d) * f) / f2);
        }

        public static float getDeceleration(int i) {
            return i > 0 ? -2000.0f : 2000.0f;
        }

        public void finish() {
            this.mCurrentPosition = this.mFinal;
            this.mFinished = true;
        }

        private void onEdgeReached() {
            int i = this.mVelocity;
            float f = i * i;
            float fAbs = f / (Math.abs(this.mDeceleration) * 2.0f);
            float fSignum = Math.signum(this.mVelocity);
            int i2 = this.mOver;
            if (fAbs > i2) {
                this.mDeceleration = ((-fSignum) * f) / (i2 * 2.0f);
                fAbs = i2;
            }
            this.mOver = (int) fAbs;
            this.mState = 2;
            int i3 = this.mStart;
            int i4 = this.mVelocity;
            if (i4 <= 0) {
                fAbs = -fAbs;
            }
            this.mFinal = i3 + ((int) fAbs);
            this.mDuration = -((int) ((i4 * 1000.0f) / this.mDeceleration));
        }

        public boolean continueWhenFinished() {
            int i = this.mState;
            if (i != 0) {
                if (i == 1) {
                    return false;
                }
                if (i == 2) {
                    this.mStartTime += this.mDuration;
                    startSpringback(this.mFinal, this.mStart, 0);
                }
            } else {
                if (this.mDuration >= this.mSplineDuration) {
                    return false;
                }
                int i2 = this.mFinal;
                this.mStart = i2;
                this.mCurrentPosition = i2;
                int i3 = (int) this.mCurrVelocity;
                this.mVelocity = i3;
                this.mDeceleration = getDeceleration(i3);
                this.mStartTime += this.mDuration;
                onEdgeReached();
            }
            update();
            return true;
        }

        static {
            float f;
            float f2;
            float f3;
            float f4;
            float f5;
            float f6;
            float f7;
            float f8;
            float f9;
            float f10;
            float f11 = 0.0f;
            float f12 = 0.0f;
            for (int i = 0; i < 100; i++) {
                float f13 = i / 100.0f;
                float f14 = 1.0f;
                while (true) {
                    f = 2.0f;
                    f2 = ((f14 - f11) / 2.0f) + f11;
                    f3 = 3.0f;
                    f4 = 1.0f - f2;
                    f5 = f2 * 3.0f * f4;
                    f6 = f2 * f2 * f2;
                    float f15 = (((f4 * 0.175f) + (f2 * 0.35000002f)) * f5) + f6;
                    if (Math.abs(f15 - f13) < 1.0E-5d) {
                        break;
                    } else if (f15 > f13) {
                        f14 = f2;
                    } else {
                        f11 = f2;
                    }
                }
                SPLINE_POSITION[i] = (f5 * ((f4 * 0.5f) + f2)) + f6;
                float f16 = 1.0f;
                while (true) {
                    f7 = ((f16 - f12) / f) + f12;
                    f8 = 1.0f - f7;
                    f9 = f7 * f3 * f8;
                    f10 = f7 * f7 * f7;
                    float f17 = (((f8 * 0.5f) + f7) * f9) + f10;
                    if (Math.abs(f17 - f13) < 1.0E-5d) {
                        break;
                    }
                    if (f17 > f13) {
                        f16 = f7;
                    } else {
                        f12 = f7;
                    }
                    f = 2.0f;
                    f3 = 3.0f;
                }
                SPLINE_TIME[i] = (f9 * ((f8 * 0.175f) + (f7 * 0.35000002f))) + f10;
            }
            float[] fArr = SPLINE_POSITION;
            SPLINE_TIME[100] = 1.0f;
            fArr[100] = 1.0f;
        }

        public boolean update() {
            float f;
            float f2;
            double d;
            long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis() - this.mStartTime;
            if (jCurrentAnimationTimeMillis == 0) {
                if (this.mDuration <= 0) {
                    return false;
                }
                return true;
            }
            int i = this.mDuration;
            if (jCurrentAnimationTimeMillis > i) {
                return false;
            }
            int i2 = this.mState;
            if (i2 != 0) {
                if (i2 != 1) {
                    if (i2 != 2) {
                        d = 0.0d;
                    } else {
                        float f3 = jCurrentAnimationTimeMillis / 1000.0f;
                        int i3 = this.mVelocity;
                        float f4 = this.mDeceleration;
                        this.mCurrVelocity = i3 + (f4 * f3);
                        d = (i3 * f3) + (((f4 * f3) * f3) / 2.0f);
                    }
                } else {
                    float f5 = jCurrentAnimationTimeMillis / i;
                    float f6 = f5 * f5;
                    float fSignum = Math.signum(this.mVelocity);
                    int i4 = this.mOver;
                    d = i4 * fSignum * ((3.0f * f6) - ((2.0f * f5) * f6));
                    this.mCurrVelocity = fSignum * i4 * 6.0f * ((-f5) + f6);
                }
            } else {
                int i5 = this.mSplineDuration;
                float f7 = jCurrentAnimationTimeMillis / i5;
                int i6 = (int) (f7 * 100.0f);
                if (i6 < 100) {
                    float f8 = i6 / 100.0f;
                    int i7 = i6 + 1;
                    float[] fArr = SPLINE_POSITION;
                    float f9 = fArr[i6];
                    f2 = (fArr[i7] - f9) / ((i7 / 100.0f) - f8);
                    f = f9 + ((f7 - f8) * f2);
                } else {
                    f = 1.0f;
                    f2 = 0.0f;
                }
                int i8 = this.mSplineDistance;
                d = f * i8;
                this.mCurrVelocity = ((f2 * i8) / i5) * 1000.0f;
            }
            this.mCurrentPosition = this.mStart + ((int) Math.round(d));
            return true;
        }

        public void setFriction(float f) {
            this.mFlingFriction = f;
        }

        public void setFinalPosition(int i) {
            this.mFinal = i;
            this.mSplineDistance = i - this.mStart;
            this.mFinished = false;
        }

        public void updateScroll(float f) {
            this.mCurrentPosition = this.mStart + Math.round(f * (this.mFinal - r1));
        }

        private double getSplineDeceleration(int i) {
            return Math.log((Math.abs(i) * 0.35f) / (this.mFlingFriction * this.mPhysicalCoeff));
        }

        private double getSplineFlingDistance(int i) {
            double splineDeceleration = getSplineDeceleration(i);
            float f = DECELERATION_RATE;
            return this.mFlingFriction * this.mPhysicalCoeff * Math.exp((f / (f - 1.0d)) * splineDeceleration);
        }

        private int getSplineFlingDuration(int i) {
            return (int) (Math.exp(getSplineDeceleration(i) / (DECELERATION_RATE - 1.0d)) * 1000.0d);
        }

        public void extendDuration(int i) {
            int iCurrentAnimationTimeMillis = ((int) (AnimationUtils.currentAnimationTimeMillis() - this.mStartTime)) + i;
            this.mSplineDuration = iCurrentAnimationTimeMillis;
            this.mDuration = iCurrentAnimationTimeMillis;
            this.mFinished = false;
        }

        public SplineOverScroller(Context context) {
            this.mPhysicalCoeff = context.getResources().getDisplayMetrics().density * 160.0f * 386.0878f * 0.84f;
        }

        private float getSplineDurationFromDistance(float f) {
            double d = DECELERATION_RATE - 1.0d;
            return (float) (Math.exp((Math.log(f / (this.mFlingFriction * this.mPhysicalCoeff)) / (DECELERATION_RATE / d)) / d) * 1000.0d);
        }

        private void startBounceAfterEdge(int i, int i2, int i3) {
            int i4;
            if (i3 == 0) {
                i4 = i - i2;
            } else {
                i4 = i3;
            }
            this.mDeceleration = getDeceleration(i4);
            fitOnBounceCurve(i, i2, i3);
            onEdgeReached();
        }

        public void notifyEdgeReached(int i, int i2, int i3) {
            if (this.mState == 0) {
                this.mOver = i3;
                this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
                startAfterEdge(i, i2, i2, (int) this.mCurrVelocity);
            }
        }

        public void startScroll(int i, int i2, int i3) {
            this.mFinished = false;
            this.mStart = i;
            this.mCurrentPosition = i;
            this.mFinal = i + i2;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mDuration = i3;
            this.mDeceleration = 0.0f;
            this.mVelocity = 0;
        }

        private void adjustDuration(int i, int i2, int i3) {
            float fAbs = Math.abs((i3 - i) / (i2 - i));
            int i4 = (int) (fAbs * 100.0f);
            if (i4 < 100) {
                float f = i4 / 100.0f;
                int i5 = i4 + 1;
                float[] fArr = SPLINE_TIME;
                float f2 = fArr[i4];
                this.mDuration = (int) (this.mDuration * (f2 + (((fAbs - f) / ((i5 / 100.0f) - f)) * (fArr[i5] - f2))));
            }
        }

        private void fitOnBounceCurve(int i, int i2, int i3) {
            float f = this.mDeceleration;
            float f2 = i3;
            float fSqrt = (float) Math.sqrt((((((f2 * f2) / 2.0f) / Math.abs(f)) + Math.abs(i2 - i)) * 2.0d) / Math.abs(this.mDeceleration));
            this.mStartTime -= (int) ((fSqrt - ((-i3) / f)) * 1000.0f);
            this.mStart = i2;
            this.mCurrentPosition = i2;
            this.mVelocity = (int) ((-this.mDeceleration) * fSqrt);
        }

        private void startSpringback(int i, int i2, int i3) {
            this.mFinished = false;
            this.mState = 1;
            this.mStart = i;
            this.mCurrentPosition = i;
            this.mFinal = i2;
            int i4 = i - i2;
            this.mDeceleration = getDeceleration(i4);
            this.mVelocity = -i4;
            this.mOver = Math.abs(i4);
            this.mDuration = (int) (Math.sqrt((i4 * (-2.0d)) / this.mDeceleration) * 1000.0d);
        }

        public boolean springback(int i, int i2, int i3) {
            this.mFinished = true;
            this.mFinal = i;
            this.mStart = i;
            this.mCurrentPosition = i;
            this.mVelocity = 0;
            this.mStartTime = AnimationUtils.currentAnimationTimeMillis();
            this.mDuration = 0;
            if (i < i2) {
                startSpringback(i, i2, 0);
            } else if (i > i3) {
                startSpringback(i, i3, 0);
            }
            return !this.mFinished;
        }

        private void startAfterEdge(int i, int i2, int i3, int i4) {
            boolean z;
            int i5;
            int i6 = i2;
            int i7 = i3;
            if (i > i6 && i < i7) {
                this.mFinished = true;
                return;
            }
            if (i > i7) {
                z = true;
                i5 = i7;
            } else {
                z = false;
                i5 = i6;
            }
            if ((i - i5) * i4 >= 0) {
                startBounceAfterEdge(i, i5, i4);
                return;
            }
            if (getSplineFlingDistance(i4) > Math.abs(r1)) {
                if (z) {
                    i7 = i;
                } else {
                    i6 = i;
                }
                fling(i, i4, i6, i7, this.mOver, UserPublishActiveness.INVALID_VALUE);
                return;
            }
            startSpringback(i, i5, i4);
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0056  */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
        /* JADX WARN: Removed duplicated region for block: B:21:? A[RETURN, SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void fling(int r8, int r9, int r10, int r11, int r12, int r13) {
            /*
                r7 = this;
                r7.mOver = r12
                r2 = 0
                r7.mFinished = r2
                r7.mVelocity = r9
                float r4 = (float) r9
                r7.mCurrVelocity = r4
                r7.mSplineDuration = r2
                r7.mDuration = r2
                long r0 = android.view.animation.AnimationUtils.currentAnimationTimeMillis()
                r7.mStartTime = r0
                r7.mStart = r8
                r7.mCurrentPosition = r8
                if (r8 > r11) goto L75
                if (r8 < r10) goto L75
                r7.mState = r2
                if (r9 == 0) goto L69
                int r0 = r7.getSplineFlingDuration(r9)
                r7.mSplineDuration = r0
                r7.mDuration = r0
                double r0 = r7.getSplineFlingDistance(r9)
                double r2 = (double) r13
                int r5 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r5 >= 0) goto L6b
                float r3 = (float) r13
                float r5 = r7.getSplineDurationFromDistance(r3)
                float r2 = (float) r0
                int r0 = r7.mDuration
                float r0 = r7.adjustDurationFromLimitedDistance(r3, r2, r0)
                float r5 = r5 + r0
                double r1 = (double) r5
                r5 = 4611686018427387904(0x4000000000000000, double:2.0)
                double r1 = r1 / r5
                int r0 = (int) r1
                r7.mSplineDuration = r0
                r7.mDuration = r0
                float r0 = java.lang.Math.signum(r4)
                float r3 = r3 * r0
                int r0 = (int) r3
                r7.mSplineDistance = r0
            L4f:
                int r0 = r7.mSplineDistance
                int r8 = r8 + r0
                r7.mFinal = r8
                if (r8 >= r10) goto L5d
                int r0 = r7.mStart
                r7.adjustDuration(r0, r8, r10)
                r7.mFinal = r10
            L5d:
                int r1 = r7.mFinal
                if (r1 <= r11) goto L68
                int r0 = r7.mStart
                r7.adjustDuration(r0, r1, r11)
                r7.mFinal = r11
            L68:
                return
            L69:
                r0 = 0
            L6b:
                float r2 = java.lang.Math.signum(r4)
                double r2 = (double) r2
                double r0 = r0 * r2
                int r2 = (int) r0
                r7.mSplineDistance = r2
                goto L4f
            L75:
                r7.startAfterEdge(r8, r10, r11, r9)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.list.container.ListCustomScroller.SplineOverScroller.fling(int, int, int, int, int, int):void");
        }
    }

    public final int getCurrX() {
        return this.mScrollerX.mCurrentPosition;
    }

    public final int getCurrY() {
        return this.mScrollerY.mCurrentPosition;
    }

    public final int getStartX() {
        return this.mScrollerX.mStart;
    }

    public final int getStartY() {
        return this.mScrollerY.mStart;
    }

    public void abortAnimation() {
        this.mScrollerX.finish();
        this.mScrollerY.finish();
    }

    public final int getDuration() {
        return Math.max(this.mScrollerX.mDuration, this.mScrollerY.mDuration);
    }

    public final boolean isFinished() {
        if (this.mScrollerX.mFinished && this.mScrollerY.mFinished) {
            return true;
        }
        return false;
    }

    public boolean computeScrollOffset() {
        if (isFinished()) {
            return false;
        }
        int i = this.mMode;
        if (i != 0) {
            if (i == 1) {
                SplineOverScroller splineOverScroller = this.mScrollerX;
                if (!splineOverScroller.mFinished && !splineOverScroller.update() && !this.mScrollerX.continueWhenFinished()) {
                    this.mScrollerX.finish();
                }
                SplineOverScroller splineOverScroller2 = this.mScrollerY;
                if (!splineOverScroller2.mFinished && !splineOverScroller2.update() && !this.mScrollerY.continueWhenFinished()) {
                    this.mScrollerY.finish();
                }
            }
            return true;
        }
        long jCurrentAnimationTimeMillis = AnimationUtils.currentAnimationTimeMillis();
        SplineOverScroller splineOverScroller3 = this.mScrollerX;
        long j = jCurrentAnimationTimeMillis - splineOverScroller3.mStartTime;
        int i2 = splineOverScroller3.mDuration;
        if (j < i2) {
            float interpolation = this.mInterpolator.getInterpolation(j / i2);
            this.mScrollerX.updateScroll(interpolation);
            this.mScrollerY.updateScroll(interpolation);
            return true;
        }
        abortAnimation();
        return true;
    }

    public ListCustomScroller(Context context) {
        this(context, null);
    }

    public final void setFriction(float f) {
        this.mScrollerX.setFriction(f);
        this.mScrollerY.setFriction(f);
    }

    public ListCustomScroller(Context context, Interpolator interpolator) {
        this(context, interpolator, true);
    }

    public boolean isScrollingInDirection(float f, float f2) {
        SplineOverScroller splineOverScroller = this.mScrollerX;
        int i = splineOverScroller.mFinal - splineOverScroller.mStart;
        SplineOverScroller splineOverScroller2 = this.mScrollerY;
        int i2 = splineOverScroller2.mFinal - splineOverScroller2.mStart;
        if (!isFinished() && Math.signum(f) == Math.signum(i) && Math.signum(f2) == Math.signum(i2)) {
            return true;
        }
        return false;
    }

    public void notifyHorizontalEdgeReached(int i, int i2, int i3) {
        this.mScrollerX.notifyEdgeReached(i, i2, i3);
    }

    public ListCustomScroller(Context context, Interpolator interpolator, boolean z) {
        this.mInterpolator = interpolator;
        this.mFlywheel = z;
        this.mScrollerX = new SplineOverScroller(context);
        this.mScrollerY = new SplineOverScroller(context);
    }

    public void startScroll(int i, int i2, int i3, int i4) {
        startScroll(i, i2, i3, i4, 250);
    }

    public void startScroll(int i, int i2, int i3, int i4, int i5) {
        this.mMode = 0;
        this.mScrollerX.startScroll(i, i3, i5);
        this.mScrollerY.startScroll(i2, i4, i5);
    }

    public void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        fling(i, i2, i3, i4, i5, i6, i7, i8, 0, 0, UserPublishActiveness.INVALID_VALUE, UserPublishActiveness.INVALID_VALUE);
    }

    public void fling(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12) {
        int i13;
        int i14 = i3;
        int i15 = i11;
        int i16 = i4;
        if (this.mFlywheel && !isFinished()) {
            float f = this.mScrollerX.mCurrVelocity;
            float f2 = this.mScrollerY.mCurrVelocity;
            float f3 = i14;
            if (Math.signum(f3) == Math.signum(f)) {
                float f4 = i16;
                if (Math.signum(f4) == Math.signum(f2)) {
                    i14 = (int) (f3 + f);
                    i16 = (int) (f4 + f2);
                }
            }
        }
        this.mMode = 1;
        SplineOverScroller splineOverScroller = this.mScrollerX;
        if (i14 >= 0.0f) {
            i13 = i15;
        } else {
            i13 = i12;
        }
        splineOverScroller.fling(i, i14, i5, i6, i9, i13);
        SplineOverScroller splineOverScroller2 = this.mScrollerY;
        if (i16 < 0.0f) {
            i15 = i12;
        }
        splineOverScroller2.fling(i2, i16, i7, i8, i10, i15);
    }
}
