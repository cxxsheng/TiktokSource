package com.ss.android.ugc.aweme.search.swipeback;

import android.content.Context;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.OverScroller;
import androidx.core.view.ViewCompat;
import androidx.customview.widget.ViewDragHelper;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Arrays;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public class SearchViewDragHelper {
    public static final Interpolator sInterpolator = new Interpolator() { // from class: X.0hvM
        @Override // android.animation.TimeInterpolator
        public final float getInterpolation(float f) {
            float f2 = f - 1.0f;
            return (f2 * f2 * f2 * f2 * f2) + 1.0f;
        }
    };
    public int canScrollCheck;
    public final ViewDragHelper.Callback mCallback;
    public View mCapturedView;
    public int mDragState;
    public int[] mEdgeDragsInProgress;
    public int[] mEdgeDragsLocked;
    public int mEdgeSize;
    public int[] mInitialEdgesTouched;
    public float[] mInitialMotionX;
    public float[] mInitialMotionY;
    public float[] mLastMotionX;
    public float[] mLastMotionY;
    public float mMaxVelocity;
    public float mMinVelocity;
    public final ViewGroup mParentView;
    public int mPointersDown;
    public boolean mReleaseInProgress;
    public OverScroller mScroller;
    public int mTouchSlop;
    public int mTrackingEdges;
    public VelocityTracker mVelocityTracker;
    public int mActivePointerId = -1;
    public final Runnable mSetIdleRunnable = new Runnable() { // from class: X.0hvL
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.setDragState(0);
        }
    };

    public int getActivePointerId() {
        return this.mActivePointerId;
    }

    public View getCapturedView() {
        return this.mCapturedView;
    }

    public int getEdgeSize() {
        return this.mEdgeSize;
    }

    public float getMinVelocity() {
        return this.mMinVelocity;
    }

    public int getTouchSlop() {
        return this.mTouchSlop;
    }

    public int getViewDragState() {
        return this.mDragState;
    }

    public void cancel() {
        this.mActivePointerId = -1;
        clearMotionHistory();
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            this.mVelocityTracker = null;
        }
    }

    private void clearMotionHistory() {
        float[] fArr = this.mInitialMotionX;
        if (fArr == null) {
            return;
        }
        Arrays.fill(fArr, 0.0f);
        Arrays.fill(this.mInitialMotionY, 0.0f);
        Arrays.fill(this.mLastMotionX, 0.0f);
        Arrays.fill(this.mLastMotionY, 0.0f);
        Arrays.fill(this.mInitialEdgesTouched, 0);
        Arrays.fill(this.mEdgeDragsInProgress, 0);
        Arrays.fill(this.mEdgeDragsLocked, 0);
        this.mPointersDown = 0;
    }

    private void releaseViewForPointerUp() {
        this.mVelocityTracker.computeCurrentVelocity(1000, this.mMaxVelocity);
        dispatchViewReleased(clampMag(this.mVelocityTracker.getXVelocity(this.mActivePointerId), this.mMinVelocity, this.mMaxVelocity), clampMag(this.mVelocityTracker.getYVelocity(this.mActivePointerId), this.mMinVelocity, this.mMaxVelocity));
    }

    public void abort() {
        cancel();
        if (this.mDragState == 2) {
            int currX = this.mScroller.getCurrX();
            int currY = this.mScroller.getCurrY();
            this.mScroller.abortAnimation();
            int currX2 = this.mScroller.getCurrX();
            int currY2 = this.mScroller.getCurrY();
            this.mCallback.onViewPositionChanged(this.mCapturedView, currX2, currY2, currX2 - currX, currY2 - currY);
        }
        setDragState(0);
    }

    public void setCanScrollCheck(int i) {
        this.canScrollCheck = i;
    }

    public void setEdgeSize(int i) {
        this.mEdgeSize = i;
    }

    public void setEdgeTrackingEnabled(int i) {
        this.mTrackingEdges = i;
    }

    public void setMinVelocity(float f) {
        this.mMinVelocity = f;
    }

    private float distanceInfluenceForSnapDuration(float f) {
        return (float) Math.sin((f - 0.5f) * 0.47123894f);
    }

    private boolean isValidPointerForActionMove(int i) {
        if (!isPointerDown(i)) {
            return false;
        }
        return true;
    }

    public boolean isPointerDown(int i) {
        if (((1 << i) & this.mPointersDown) != 0) {
            return true;
        }
        return false;
    }

    public boolean checkTouchSlop(int i) {
        int length = this.mInitialMotionX.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (checkTouchSlop(i, i2)) {
                return true;
            }
        }
        return false;
    }

    public void setDragState(int i) {
        TimonTransmit.android_view_View_removeCallbacks(this.mParentView, this.mSetIdleRunnable);
        if (this.mDragState != i) {
            this.mDragState = i;
            this.mCallback.onViewDragStateChanged(i);
            if (this.mDragState == 0) {
                this.mCapturedView = null;
            }
        }
    }

    private void saveLastMotion(MotionEvent motionEvent) {
        int pointerCount = motionEvent.getPointerCount();
        for (int i = 0; i < pointerCount; i++) {
            int pointerId = motionEvent.getPointerId(i);
            if (isValidPointerForActionMove(pointerId)) {
                float x = motionEvent.getX(i);
                float y = motionEvent.getY(i);
                this.mLastMotionX[pointerId] = x;
                this.mLastMotionY[pointerId] = y;
            }
        }
    }

    public boolean isEdgeTouched(int i) {
        int length = this.mInitialEdgesTouched.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (isEdgeTouched(i, i2)) {
                return true;
            }
        }
        return false;
    }

    private void clearMotionHistory(int i) {
        if (this.mInitialMotionX != null && isPointerDown(i)) {
            this.mInitialMotionX[i] = 0.0f;
            this.mInitialMotionY[i] = 0.0f;
            this.mLastMotionX[i] = 0.0f;
            this.mLastMotionY[i] = 0.0f;
            this.mInitialEdgesTouched[i] = 0;
            this.mEdgeDragsInProgress[i] = 0;
            this.mEdgeDragsLocked[i] = 0;
            this.mPointersDown = (~(1 << i)) & this.mPointersDown;
        }
    }

    private void ensureMotionHistorySizeForId(int i) {
        float[] fArr = this.mInitialMotionX;
        if (fArr == null || fArr.length <= i) {
            int i2 = i + 1;
            float[] fArr2 = new float[i2];
            float[] fArr3 = new float[i2];
            float[] fArr4 = new float[i2];
            float[] fArr5 = new float[i2];
            int[] iArr = new int[i2];
            int[] iArr2 = new int[i2];
            int[] iArr3 = new int[i2];
            if (fArr != null) {
                System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
                float[] fArr6 = this.mInitialMotionY;
                System.arraycopy(fArr6, 0, fArr3, 0, fArr6.length);
                float[] fArr7 = this.mLastMotionX;
                System.arraycopy(fArr7, 0, fArr4, 0, fArr7.length);
                float[] fArr8 = this.mLastMotionY;
                System.arraycopy(fArr8, 0, fArr5, 0, fArr8.length);
                int[] iArr4 = this.mInitialEdgesTouched;
                System.arraycopy(iArr4, 0, iArr, 0, iArr4.length);
                int[] iArr5 = this.mEdgeDragsInProgress;
                System.arraycopy(iArr5, 0, iArr2, 0, iArr5.length);
                int[] iArr6 = this.mEdgeDragsLocked;
                System.arraycopy(iArr6, 0, iArr3, 0, iArr6.length);
            }
            this.mInitialMotionX = fArr2;
            this.mInitialMotionY = fArr3;
            this.mLastMotionX = fArr4;
            this.mLastMotionY = fArr5;
            this.mInitialEdgesTouched = iArr;
            this.mEdgeDragsInProgress = iArr2;
            this.mEdgeDragsLocked = iArr3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean continueSettling(boolean r11) {
        /*
            r10 = this;
            int r0 = r10.mDragState
            r3 = 0
            r2 = 2
            if (r0 != r2) goto L61
            android.widget.OverScroller r0 = r10.mScroller
            boolean r1 = r0.computeScrollOffset()
            android.widget.OverScroller r0 = r10.mScroller
            int r6 = r0.getCurrX()
            android.widget.OverScroller r0 = r10.mScroller
            int r7 = r0.getCurrY()
            android.view.View r0 = r10.mCapturedView
            int r0 = r0.getLeft()
            int r8 = r6 - r0
            android.view.View r0 = r10.mCapturedView
            int r0 = r0.getTop()
            int r9 = r7 - r0
            if (r8 == 0) goto L2f
            android.view.View r0 = r10.mCapturedView
            androidx.core.view.ViewCompat.offsetLeftAndRight(r0, r8)
        L2f:
            if (r9 == 0) goto L36
            android.view.View r0 = r10.mCapturedView
            androidx.core.view.ViewCompat.offsetTopAndBottom(r0, r9)
        L36:
            if (r8 != 0) goto L3a
            if (r9 == 0) goto L41
        L3a:
            androidx.customview.widget.ViewDragHelper$Callback r4 = r10.mCallback
            android.view.View r5 = r10.mCapturedView
            r4.onViewPositionChanged(r5, r6, r7, r8, r9)
        L41:
            if (r1 == 0) goto L58
            android.widget.OverScroller r0 = r10.mScroller
            int r0 = r0.getFinalX()
            if (r6 != r0) goto L61
            android.widget.OverScroller r0 = r10.mScroller
            int r0 = r0.getFinalY()
            if (r7 != r0) goto L61
            android.widget.OverScroller r0 = r10.mScroller
            r0.abortAnimation()
        L58:
            if (r11 == 0) goto L67
            android.view.ViewGroup r1 = r10.mParentView
            java.lang.Runnable r0 = r10.mSetIdleRunnable
            t.TimonTransmit.android_view_View_post(r1, r0)
        L61:
            int r0 = r10.mDragState
            if (r0 != r2) goto L66
            r3 = 1
        L66:
            return r3
        L67:
            r10.setDragState(r3)
            goto L61
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.swipeback.SearchViewDragHelper.continueSettling(boolean):boolean");
    }

    public void processTouchEvent(MotionEvent motionEvent) {
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            cancel();
        }
        if (this.mVelocityTracker == null) {
            this.mVelocityTracker = VelocityTracker.obtain();
        }
        this.mVelocityTracker.addMovement(motionEvent);
        int i = 0;
        if (actionMasked != 0) {
            if (actionMasked != 1) {
                if (actionMasked != 2) {
                    if (actionMasked != 3) {
                        if (actionMasked != 5) {
                            if (actionMasked == 6) {
                                int pointerId = motionEvent.getPointerId(actionIndex);
                                if (this.mDragState == 1 && pointerId == this.mActivePointerId) {
                                    int pointerCount = motionEvent.getPointerCount();
                                    while (true) {
                                        if (i >= pointerCount) {
                                            break;
                                        }
                                        int pointerId2 = motionEvent.getPointerId(i);
                                        if (pointerId2 != this.mActivePointerId) {
                                            View viewFindTopChildUnder = findTopChildUnder((int) motionEvent.getX(i), (int) motionEvent.getY(i));
                                            View view = this.mCapturedView;
                                            if (viewFindTopChildUnder == view && tryCaptureViewForDrag(view, pointerId2)) {
                                                if (this.mActivePointerId == -1) {
                                                    break;
                                                }
                                            }
                                        }
                                        i++;
                                    }
                                    releaseViewForPointerUp();
                                }
                                clearMotionHistory(pointerId);
                                return;
                            }
                            return;
                        }
                        int pointerId3 = motionEvent.getPointerId(actionIndex);
                        float x = motionEvent.getX(actionIndex);
                        float y = motionEvent.getY(actionIndex);
                        saveInitialMotion(x, y, pointerId3);
                        if (this.mDragState == 0) {
                            tryCaptureViewForDrag(findTopChildUnder((int) x, (int) y), pointerId3);
                            int i2 = this.mInitialEdgesTouched[pointerId3];
                            int i3 = this.mTrackingEdges;
                            if ((i2 & i3) == 0) {
                                return;
                            }
                            this.mCallback.onEdgeTouched(i2 & i3, pointerId3);
                            return;
                        }
                        if (!isCapturedViewUnder((int) x, (int) y)) {
                            return;
                        }
                        tryCaptureViewForDrag(this.mCapturedView, pointerId3);
                        return;
                    }
                    if (this.mDragState == 1) {
                        dispatchViewReleased(0.0f, 0.0f);
                    }
                    cancel();
                    return;
                }
                if (this.mDragState == 1) {
                    if (!isValidPointerForActionMove(this.mActivePointerId)) {
                        return;
                    }
                    int iFindPointerIndex = motionEvent.findPointerIndex(this.mActivePointerId);
                    float x2 = motionEvent.getX(iFindPointerIndex);
                    float y2 = motionEvent.getY(iFindPointerIndex);
                    float[] fArr = this.mLastMotionX;
                    int i4 = this.mActivePointerId;
                    int i5 = (int) (x2 - fArr[i4]);
                    int i6 = (int) (y2 - this.mLastMotionY[i4]);
                    dragTo(this.mCapturedView.getLeft() + i5, this.mCapturedView.getTop() + i6, i5, i6);
                    saveLastMotion(motionEvent);
                    return;
                }
                int pointerCount2 = motionEvent.getPointerCount();
                while (i < pointerCount2) {
                    int pointerId4 = motionEvent.getPointerId(i);
                    if (isValidPointerForActionMove(pointerId4)) {
                        float x3 = motionEvent.getX(i);
                        float y3 = motionEvent.getY(i);
                        float f = x3 - this.mInitialMotionX[pointerId4];
                        float f2 = y3 - this.mInitialMotionY[pointerId4];
                        reportNewEdgeDrags(f, f2, pointerId4);
                        if (this.mDragState == 1) {
                            break;
                        }
                        View viewFindTopChildUnder2 = findTopChildUnder((int) x3, (int) y3);
                        if (checkTouchSlop(viewFindTopChildUnder2, f, f2) && tryCaptureViewForDrag(viewFindTopChildUnder2, pointerId4)) {
                            break;
                        }
                    }
                    i++;
                }
                saveLastMotion(motionEvent);
                return;
            }
            if (this.mDragState == 1) {
                releaseViewForPointerUp();
            }
            cancel();
            return;
        }
        float x4 = motionEvent.getX();
        float y4 = motionEvent.getY();
        int pointerId5 = motionEvent.getPointerId(0);
        View viewFindTopChildUnder3 = findTopChildUnder((int) x4, (int) y4);
        saveInitialMotion(x4, y4, pointerId5);
        tryCaptureViewForDrag(viewFindTopChildUnder3, pointerId5);
        int i7 = this.mInitialEdgesTouched[pointerId5];
        int i8 = this.mTrackingEdges;
        if ((i7 & i8) == 0) {
            return;
        }
        this.mCallback.onEdgeTouched(i7 & i8, pointerId5);
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x0115  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean shouldInterceptTouchEvent(android.view.MotionEvent r25) {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.swipeback.SearchViewDragHelper.shouldInterceptTouchEvent(android.view.MotionEvent):boolean");
    }

    public boolean isCapturedViewUnder(int i, int i2) {
        return isViewUnder(this.mCapturedView, i, i2);
    }

    public static SearchViewDragHelper create(ViewGroup viewGroup, ViewDragHelper.Callback callback) {
        return new SearchViewDragHelper(viewGroup.getContext(), viewGroup, callback);
    }

    private void dispatchViewReleased(float f, float f2) {
        this.mReleaseInProgress = true;
        this.mCallback.onViewReleased(this.mCapturedView, f, f2);
        this.mReleaseInProgress = false;
        if (this.mDragState == 1) {
            setDragState(0);
        }
    }

    public boolean isEdgeTouched(int i, int i2) {
        if (isPointerDown(i2) && (i & this.mInitialEdgesTouched[i2]) != 0) {
            return true;
        }
        return false;
    }

    public boolean tryCaptureViewForDrag(View view, int i) {
        if (view == this.mCapturedView && this.mActivePointerId == i) {
            return true;
        }
        if (view != null && this.mCallback.tryCaptureView(view, i)) {
            this.mActivePointerId = i;
            captureChildView(view, i);
            return true;
        }
        return false;
    }

    private int getEdgesTouched(int i, int i2) {
        int i3;
        if (i < this.mParentView.getLeft() + this.mEdgeSize) {
            i3 = 1;
        } else {
            i3 = 0;
        }
        if (i2 < this.mParentView.getTop() + this.mEdgeSize) {
            i3 |= 4;
        }
        if (i > this.mParentView.getRight() - this.mEdgeSize) {
            i3 |= 2;
        }
        if (i2 > this.mParentView.getBottom() - this.mEdgeSize) {
            return i3 | 8;
        }
        return i3;
    }

    public void captureChildView(View view, int i) {
        if (view.getParent() == this.mParentView) {
            this.mCapturedView = view;
            this.mActivePointerId = i;
            this.mCallback.onViewCaptured(view, i);
            setDragState(1);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("captureChildView: parameter must be a descendant of the ViewDragHelper's tracked parent view (");
        sb.append(this.mParentView);
        sb.append(")");
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public View findTopChildUnder(int i, int i2) {
        for (int childCount = this.mParentView.getChildCount() - 1; childCount >= 0; childCount--) {
            ViewGroup viewGroup = this.mParentView;
            this.mCallback.getOrderedChildIndex(childCount);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
            if (i >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && i2 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i2 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom()) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        return null;
    }

    public boolean settleCapturedViewAt(int i, int i2) {
        if (this.mReleaseInProgress) {
            return forceSettleCapturedViewAt(i, i2, (int) this.mVelocityTracker.getXVelocity(this.mActivePointerId), (int) this.mVelocityTracker.getYVelocity(this.mActivePointerId));
        }
        throw new IllegalStateException("Cannot settleCapturedViewAt outside of a call to Callback#onViewReleased");
    }

    public boolean checkTouchSlop(int i, int i2) {
        boolean z;
        boolean z2;
        if (!isPointerDown(i2)) {
            return false;
        }
        if ((i & 1) == 1) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) == 2) {
            z2 = true;
        } else {
            z2 = false;
        }
        float f = this.mLastMotionX[i2] - this.mInitialMotionX[i2];
        float f2 = this.mLastMotionY[i2] - this.mInitialMotionY[i2];
        if (z) {
            if (z2) {
                float f3 = (f * f) + (f2 * f2);
                int i3 = this.mTouchSlop;
                if (f3 <= i3 * i3) {
                    return false;
                }
                return true;
            }
            if (Math.abs(f) <= this.mTouchSlop) {
                return false;
            }
            return true;
        }
        if (!z2 || Math.abs(f2) <= this.mTouchSlop) {
            return false;
        }
        return true;
    }

    private int clampMag(int i, int i2, int i3) {
        int iAbs = Math.abs(i);
        if (iAbs < i2) {
            return 0;
        }
        if (iAbs > i3) {
            if (i <= 0) {
                return -i3;
            }
            return i3;
        }
        return i;
    }

    private float clampMag(float f, float f2, float f3) {
        float fAbs = Math.abs(f);
        if (fAbs < f2) {
            return 0.0f;
        }
        if (fAbs > f3) {
            if (f <= 0.0f) {
                return -f3;
            }
            return f3;
        }
        return f;
    }

    public static SearchViewDragHelper create(ViewGroup viewGroup, float f, ViewDragHelper.Callback callback) {
        SearchViewDragHelper searchViewDragHelperCreate = create(viewGroup, callback);
        searchViewDragHelperCreate.mTouchSlop = (int) (searchViewDragHelperCreate.mTouchSlop * (1.0f / f));
        return searchViewDragHelperCreate;
    }

    public boolean isViewUnder(View view, int i, int i2) {
        if (view == null || i < view.getLeft() || i >= view.getRight() || i2 < view.getTop() || i2 >= view.getBottom()) {
            return false;
        }
        return true;
    }

    public boolean smoothSlideViewTo(View view, int i, int i2) {
        this.mCapturedView = view;
        this.mActivePointerId = -1;
        boolean zForceSettleCapturedViewAt = forceSettleCapturedViewAt(i, i2, 0, 0);
        if (!zForceSettleCapturedViewAt && this.mDragState == 0 && this.mCapturedView != null) {
            this.mCapturedView = null;
        }
        return zForceSettleCapturedViewAt;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.customview.widget.ViewDragHelper$Callback] */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v3, types: [int] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    private void reportNewEdgeDrags(float f, float f2, int i) {
        boolean zCheckNewEdgeDrag = checkNewEdgeDrag(f, f2, i, 1);
        boolean z = zCheckNewEdgeDrag;
        if (checkNewEdgeDrag(f2, f, i, 4)) {
            z = (zCheckNewEdgeDrag ? 1 : 0) | 4;
        }
        boolean z2 = z;
        if (checkNewEdgeDrag(f, f2, i, 2)) {
            z2 = (z ? 1 : 0) | 2;
        }
        ?? r2 = z2;
        if (checkNewEdgeDrag(f2, f, i, 8)) {
            r2 = (z2 ? 1 : 0) | 8;
        }
        if (r2 != 0) {
            int[] iArr = this.mEdgeDragsInProgress;
            iArr[i] = iArr[i] | r2;
            this.mCallback.onEdgeDragStarted(r2, i);
        }
    }

    private void saveInitialMotion(float f, float f2, int i) {
        ensureMotionHistorySizeForId(i);
        float[] fArr = this.mInitialMotionX;
        this.mLastMotionX[i] = f;
        fArr[i] = f;
        float[] fArr2 = this.mInitialMotionY;
        this.mLastMotionY[i] = f2;
        fArr2[i] = f2;
        this.mInitialEdgesTouched[i] = getEdgesTouched((int) f, (int) f2);
        this.mPointersDown |= 1 << i;
    }

    public SearchViewDragHelper(Context context, ViewGroup viewGroup, ViewDragHelper.Callback callback) {
        if (viewGroup != null) {
            if (callback != null) {
                this.mParentView = viewGroup;
                this.mCallback = callback;
                ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
                this.mEdgeSize = (int) ((context.getResources().getDisplayMetrics().density * 20.0f) + 0.5f);
                this.mTouchSlop = viewConfiguration.getScaledTouchSlop();
                this.mMaxVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
                this.mMinVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
                this.mScroller = new OverScroller(context, sInterpolator);
                return;
            }
            throw new IllegalArgumentException("Callback may not be null");
        }
        throw new IllegalArgumentException("Parent view may not be null");
    }

    private boolean checkTouchSlop(View view, float f, float f2) {
        boolean z;
        boolean z2;
        if (view == null) {
            return false;
        }
        if (this.mCallback.getViewHorizontalDragRange(view) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.mCallback.getViewVerticalDragRange(view) > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z) {
            if (z2) {
                float f3 = (f * f) + (f2 * f2);
                int i = this.mTouchSlop;
                if (f3 <= i * i) {
                    return false;
                }
                return true;
            }
            if (Math.abs(f) <= this.mTouchSlop) {
                return false;
            }
            return true;
        }
        if (!z2 || Math.abs(f2) <= this.mTouchSlop) {
            return false;
        }
        return true;
    }

    private int computeAxisDuration(int i, int i2, int i3) {
        int iAbs;
        if (i == 0) {
            return 0;
        }
        int width = this.mParentView.getWidth();
        float f = width / 2;
        float fDistanceInfluenceForSnapDuration = f + (distanceInfluenceForSnapDuration(Math.min(1.0f, Math.abs(i) / width)) * f);
        int iAbs2 = Math.abs(i2);
        if (iAbs2 > 0) {
            iAbs = Math.round(Math.abs(fDistanceInfluenceForSnapDuration / iAbs2) * 1000.0f) * 4;
        } else {
            iAbs = (int) (((Math.abs(i) / i3) + 1.0f) * 256.0f);
        }
        return Math.min(iAbs, 600);
    }

    private void dragTo(int i, int i2, int i3, int i4) {
        int iClampViewPositionVertical = i2;
        int iClampViewPositionHorizontal = i;
        int left = this.mCapturedView.getLeft();
        int top = this.mCapturedView.getTop();
        if (i3 != 0) {
            iClampViewPositionHorizontal = this.mCallback.clampViewPositionHorizontal(this.mCapturedView, iClampViewPositionHorizontal, i3);
            ViewCompat.offsetLeftAndRight(this.mCapturedView, iClampViewPositionHorizontal - left);
        }
        if (i4 != 0) {
            iClampViewPositionVertical = this.mCallback.clampViewPositionVertical(this.mCapturedView, iClampViewPositionVertical, i4);
            ViewCompat.offsetTopAndBottom(this.mCapturedView, iClampViewPositionVertical - top);
        }
        if (i3 != 0 || i4 != 0) {
            this.mCallback.onViewPositionChanged(this.mCapturedView, iClampViewPositionHorizontal, iClampViewPositionVertical, iClampViewPositionHorizontal - left, iClampViewPositionVertical - top);
        }
    }

    private boolean forceSettleCapturedViewAt(int i, int i2, int i3, int i4) {
        int left = this.mCapturedView.getLeft();
        int top = this.mCapturedView.getTop();
        int i5 = i - left;
        int i6 = i2 - top;
        if (i5 == 0 && i6 == 0) {
            this.mScroller.abortAnimation();
            setDragState(0);
            return false;
        }
        this.mScroller.startScroll(left, top, i5, i6, computeSettleDuration(this.mCapturedView, i5, i6, i3, i4));
        setDragState(2);
        return true;
    }

    public void flingCapturedView(int i, int i2, int i3, int i4) {
        if (this.mReleaseInProgress) {
            this.mScroller.fling(this.mCapturedView.getLeft(), this.mCapturedView.getTop(), (int) this.mVelocityTracker.getXVelocity(this.mActivePointerId), (int) this.mVelocityTracker.getYVelocity(this.mActivePointerId), i, i3, i2, i4);
            setDragState(2);
            return;
        }
        throw new IllegalStateException("Cannot flingCapturedView outside of a call to Callback#onViewReleased");
    }

    private boolean checkNewEdgeDrag(float f, float f2, int i, int i2) {
        float fAbs = Math.abs(f);
        float fAbs2 = Math.abs(f2);
        if ((this.mInitialEdgesTouched[i] & i2) == i2 && (this.mTrackingEdges & i2) != 0 && (this.mEdgeDragsLocked[i] & i2) != i2 && (this.mEdgeDragsInProgress[i] & i2) != i2) {
            int i3 = this.mTouchSlop;
            if (fAbs > i3 || fAbs2 > i3) {
                if (fAbs < fAbs2 * 0.5f && this.mCallback.onEdgeLock(i2)) {
                    int[] iArr = this.mEdgeDragsLocked;
                    iArr[i] = iArr[i] | i2;
                    return false;
                }
                if ((this.mEdgeDragsInProgress[i] & i2) == 0 && fAbs > this.mTouchSlop) {
                    return true;
                }
            }
        }
        return false;
    }

    private boolean canScrollH(View view, boolean z, float f, float f2, float f3) {
        if (view instanceof ViewGroup) {
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                float f4 = f2 + scrollX;
                if (f4 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && f4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight()) {
                    float f5 = f3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                    if (f5 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && f5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() && canScrollH(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, f, f4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), f5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        if (z && view.canScrollHorizontally((int) (-f))) {
            return true;
        }
        return false;
    }

    private boolean canScrollV(View view, boolean z, float f, float f2, float f3) {
        if (view instanceof ViewGroup) {
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            ViewGroup viewGroup = (ViewGroup) view;
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                float f4 = f2 + scrollX;
                if (f4 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && f4 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight()) {
                    float f5 = f3 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY;
                    if (f5 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && f5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() && canScrollV(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, f, f4 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), f5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                        return true;
                    }
                }
            }
        }
        if (z && view.canScrollVertically((int) (-f))) {
            return true;
        }
        return false;
    }

    private int computeSettleDuration(View view, int i, int i2, int i3, int i4) {
        float f;
        float f2;
        float f3;
        float f4;
        int iClampMag = clampMag(i3, (int) this.mMinVelocity, (int) this.mMaxVelocity);
        int iClampMag2 = clampMag(i4, (int) this.mMinVelocity, (int) this.mMaxVelocity);
        int iAbs = Math.abs(i);
        int iAbs2 = Math.abs(i2);
        int iAbs3 = Math.abs(iClampMag);
        int iAbs4 = Math.abs(iClampMag2);
        int i5 = iAbs3 + iAbs4;
        int i6 = iAbs + iAbs2;
        if (iClampMag != 0) {
            f = iAbs3;
            f2 = i5;
        } else {
            f = iAbs;
            f2 = i6;
        }
        float f5 = f / f2;
        if (iClampMag2 != 0) {
            f3 = iAbs4;
            f4 = i5;
        } else {
            f3 = iAbs2;
            f4 = i6;
        }
        return (int) ((computeAxisDuration(i, iClampMag, this.mCallback.getViewHorizontalDragRange(view)) * f5) + (computeAxisDuration(i2, iClampMag2, this.mCallback.getViewVerticalDragRange(view)) * (f3 / f4)));
    }

    private boolean canScrollCheck(View view, boolean z, float f, float f2, float f3, float f4) {
        int i = this.canScrollCheck;
        if (i == 0) {
            return false;
        }
        if (i == 1) {
            return canScrollH(view, z, f, f3, f4);
        }
        if (i == 2) {
            return canScrollV(view, z, f2, f3, f4);
        }
        if (i != 3) {
            return false;
        }
        return canScroll(view, z, (int) f, (int) f2, (int) f3, (int) f4);
    }

    public boolean canScroll(View view, boolean z, int i, int i2, int i3, int i4) {
        int i5;
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int scrollX = view.getScrollX();
            int iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, childCount);
                int i6 = i3 + scrollX;
                if (i6 >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft() && i6 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getRight() && (i5 = i4 + iCom_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY) >= viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop() && i5 < viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getBottom() && canScroll(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, true, i, i2, i6 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getLeft(), i5 - viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTop())) {
                    return true;
                }
            }
        }
        if (z) {
            if (view.canScrollHorizontally(-i) || view.canScrollVertically(-i2)) {
                return true;
            }
            return false;
        }
        return false;
    }
}
