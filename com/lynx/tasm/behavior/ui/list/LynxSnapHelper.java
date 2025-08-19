package com.lynx.tasm.behavior.ui.list;

import android.view.View;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import com.lynx.tasm.behavior.ui.view.AndroidView;

/* loaded from: classes46.dex */
public class LynxSnapHelper {
    public boolean mIsRtl;
    public boolean mIsVertical = true;
    public double mSnapAlignmentFactor;
    public double mSnapAlignmentMillisecondsPerPx;
    public int mSnapAlignmentOffset;
    public LynxSnapHooks mSnapHooks;

    public interface LynxSnapHooks {
        View getChildAtIndex(int i);

        int getChildrenCount();

        int getIndexFromView(View view);

        int getScrollHeight();

        int getScrollWidth();

        int getScrollX();

        int getScrollY();

        View getViewAtPosition(int i);

        int getVirtualChildrenCount();

        void willSnapTo(int i, int i2, int i3, int i4, int i5);
    }

    private int distanceToItem(View view) {
        int left;
        double scrollX;
        int i;
        if (view instanceof AndroidView) {
            AndroidView androidView = (AndroidView) view;
            if (androidView.getDrawChildHook() instanceof LynxBaseUI) {
                LynxBaseUI lynxBaseUI = (LynxBaseUI) androidView.getDrawChildHook();
                if (this.mIsVertical) {
                    left = (int) (lynxBaseUI.getTop() + (lynxBaseUI.getHeight() * this.mSnapAlignmentFactor) + this.mSnapAlignmentOffset);
                    scrollX = this.mSnapHooks.getScrollY() + (this.mSnapHooks.getScrollHeight() * this.mSnapAlignmentFactor);
                    i = this.mSnapAlignmentOffset;
                } else {
                    left = (int) (lynxBaseUI.getLeft() + (lynxBaseUI.getWidth() * this.mSnapAlignmentFactor) + this.mSnapAlignmentOffset);
                    scrollX = this.mSnapHooks.getScrollX() + (this.mSnapHooks.getScrollWidth() * this.mSnapAlignmentFactor);
                    i = this.mSnapAlignmentOffset;
                }
                return left - ((int) (scrollX + i));
            }
        }
        throw new RuntimeException("A list-item is not an AndroidView, some thing went wrong");
    }

    private boolean isForwardFling(int i, int i2) {
        if (this.mIsVertical) {
            if (i2 >= 0) {
                return true;
            }
            return false;
        }
        if (i >= 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x002c A[PHI: r5 r6
      0x002c: PHI (r5v3 android.view.View) = (r5v1 android.view.View), (r5v4 android.view.View) binds: [B:11:0x0024, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]
      0x002c: PHI (r6v3 int) = (r6v1 int), (r6v4 int) binds: [B:11:0x0024, B:14:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0086 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0087  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private int findTargetSnapPosition(int r11, int r12) {
        /*
            r10 = this;
            boolean r0 = r10.mIsVertical
            r9 = 1
            if (r0 == 0) goto L33
            if (r12 == 0) goto L36
        L7:
            r8 = 1
        L8:
            com.lynx.tasm.behavior.ui.list.LynxSnapHelper$LynxSnapHooks r0 = r10.mSnapHooks
            int r3 = r0.getChildrenCount()
            r4 = 0
            r2 = 0
            r7 = 2147483647(0x7fffffff, float:NaN)
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = r4
        L16:
            if (r2 >= r3) goto L38
            com.lynx.tasm.behavior.ui.list.LynxSnapHelper$LynxSnapHooks r0 = r10.mSnapHooks
            android.view.View r1 = r0.getChildAtIndex(r2)
            if (r1 == 0) goto L30
            int r0 = r10.distanceToItem(r1)
            if (r0 > 0) goto L2c
            if (r0 <= r6) goto L2a
            r5 = r1
            r6 = r0
        L2a:
            if (r0 < 0) goto L30
        L2c:
            if (r0 >= r7) goto L30
            r4 = r1
            r7 = r0
        L30:
            int r2 = r2 + 1
            goto L16
        L33:
            if (r11 == 0) goto L36
            goto L7
        L36:
            r8 = 0
            goto L8
        L38:
            boolean r3 = r10.isForwardFling(r11, r12)
            r2 = -1
            if (r8 != 0) goto L6d
            if (r4 == 0) goto L64
            if (r5 == 0) goto L5d
            int r1 = java.lang.Math.abs(r7)
            int r0 = java.lang.Math.abs(r6)
            if (r1 >= r0) goto L56
            com.lynx.tasm.behavior.ui.list.LynxSnapHelper$LynxSnapHooks r0 = r10.mSnapHooks
            int r0 = r0.getIndexFromView(r4)
        L53:
            if (r0 == r2) goto L81
            return r0
        L56:
            com.lynx.tasm.behavior.ui.list.LynxSnapHelper$LynxSnapHooks r0 = r10.mSnapHooks
            int r0 = r0.getIndexFromView(r5)
            goto L53
        L5d:
            com.lynx.tasm.behavior.ui.list.LynxSnapHelper$LynxSnapHooks r0 = r10.mSnapHooks
            int r0 = r0.getIndexFromView(r4)
            goto L53
        L64:
            if (r5 == 0) goto L81
            com.lynx.tasm.behavior.ui.list.LynxSnapHelper$LynxSnapHooks r0 = r10.mSnapHooks
            int r0 = r0.getIndexFromView(r5)
            goto L53
        L6d:
            if (r3 == 0) goto L78
            if (r4 == 0) goto L83
            com.lynx.tasm.behavior.ui.list.LynxSnapHelper$LynxSnapHooks r0 = r10.mSnapHooks
            int r0 = r0.getIndexFromView(r4)
            goto L53
        L78:
            if (r5 == 0) goto L84
            com.lynx.tasm.behavior.ui.list.LynxSnapHelper$LynxSnapHooks r0 = r10.mSnapHooks
            int r0 = r0.getIndexFromView(r5)
            goto L53
        L81:
            if (r3 == 0) goto L84
        L83:
            r4 = r5
        L84:
            if (r4 != 0) goto L87
            return r2
        L87:
            com.lynx.tasm.behavior.ui.list.LynxSnapHelper$LynxSnapHooks r0 = r10.mSnapHooks
            int r1 = r0.getIndexFromView(r4)
            boolean r0 = r10.mIsVertical
            if (r0 != 0) goto L99
            boolean r0 = r10.mIsRtl
            if (r0 == 0) goto L99
            if (r3 != 0) goto L9b
        L97:
            int r1 = r1 + r9
            return r1
        L99:
            if (r3 != 0) goto L97
        L9b:
            r9 = -1
            goto L97
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.tasm.behavior.ui.list.LynxSnapHelper.findTargetSnapPosition(int, int):int");
    }

    public LynxSnapHelper(double d, int i, double d2, LynxSnapHooks lynxSnapHooks) {
        this.mSnapAlignmentFactor = d;
        this.mSnapAlignmentOffset = i;
        this.mSnapAlignmentMillisecondsPerPx = d2;
        this.mSnapHooks = lynxSnapHooks;
    }

    public int[] findTargetSnapOffset(int i, int i2, boolean z, boolean z2) {
        int i3;
        View viewAtPosition;
        double left;
        int i4;
        this.mIsVertical = z;
        this.mIsRtl = z2;
        int[] iArr = new int[2];
        int iFindTargetSnapPosition = findTargetSnapPosition(i, i2);
        if (iFindTargetSnapPosition != -1 && (iFindTargetSnapPosition = Math.min(Math.max(iFindTargetSnapPosition, 0), this.mSnapHooks.getVirtualChildrenCount() - 1)) != -1 && (viewAtPosition = this.mSnapHooks.getViewAtPosition(iFindTargetSnapPosition)) != null) {
            if (viewAtPosition instanceof AndroidView) {
                AndroidView androidView = (AndroidView) viewAtPosition;
                if (androidView.getDrawChildHook() instanceof LynxBaseUI) {
                    LynxBaseUI lynxBaseUI = (LynxBaseUI) androidView.getDrawChildHook();
                    if (this.mIsVertical) {
                        left = lynxBaseUI.getTop() - ((this.mSnapHooks.getScrollHeight() - lynxBaseUI.getHeight()) * this.mSnapAlignmentFactor);
                        i4 = this.mSnapAlignmentOffset;
                    } else {
                        left = lynxBaseUI.getLeft() - ((this.mSnapHooks.getScrollWidth() - lynxBaseUI.getWidth()) * this.mSnapAlignmentFactor);
                        i4 = this.mSnapAlignmentOffset;
                    }
                    i3 = (int) (left + i4);
                }
            }
            throw new RuntimeException("The target list-item is not an AndroidView, some thing went wrong");
        }
        i3 = 0;
        if (this.mIsVertical) {
            iArr[0] = 0;
            iArr[1] = i3;
        } else {
            iArr[0] = i3;
            iArr[1] = 0;
        }
        LynxSnapHooks lynxSnapHooks = this.mSnapHooks;
        lynxSnapHooks.willSnapTo(iFindTargetSnapPosition, lynxSnapHooks.getScrollX(), this.mSnapHooks.getScrollY(), iArr[0], iArr[1]);
        return iArr;
    }
}
