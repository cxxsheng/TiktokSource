package com.dragon.reader.lib.pager;

import X.C2216871Bis;
import X.C2216881Bit;
import X.C2216901Biv;
import X.C2216911Biw;
import X.C2216921Bix;
import X.C2217061BjB;
import android.content.Context;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.dragon.reader.lib.pager.ReaderTurnPageHost;
import com.dragon.reader.lib.util.ReaderLog;
import com.dragon.reader.lib.util.ReaderUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.LinkedList;
import kotlin.Triple;

/* loaded from: classes43.dex */
public class ReaderTurnPageDelegate<T extends ViewGroup & ReaderTurnPageHost> {
    public final T LIZ;
    public VelocityTracker LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final C2216921Bix LJI;
    public GradientDrawable LJIIIZ;
    public final int LJIIJ;
    public View LJIIJJI;
    public final C2216901Biv LJIILL;
    public C2217061BjB LJIILLIIL;
    public boolean LJJII;
    public C2216871Bis LJJIII;
    public final C2216881Bit LJJIIJ;
    public int LIZIZ = 3;
    public final PointF LJII = new PointF();
    public C2216911Biw LJIIIIZZ = new C2216911Biw();
    public int LJIIL = 0;
    public int LJIILIIL = 0;
    public int LJIILJJIL = 0;
    public boolean LJIIZILJ = false;
    public boolean LJIJ = false;
    public boolean LJIJI = false;
    public boolean LJIJJ = false;
    public Direction LJIJJLI = Direction.INVALID;
    public boolean LJIL = false;
    public boolean LJJ = false;
    public boolean LJJI = false;
    public boolean LJJIFFI = true;
    public final LinkedList<Pair<Integer, OnFrameFirstFinalListener>> firstFinalListenersFromOuter = new LinkedList<>();
    public boolean LJJIIJZLJL = false;
    public boolean LJJIIZ = false;

    public final void LJIJJ() {
        ReaderUtils.LIZJ(this.LIZ);
    }

    public final void LJJIIZI() {
        this.LJIIZILJ = false;
        this.LJIJ = false;
    }

    public final void LJIJI() {
        if (this.LIZIZ != 1 || this.LJIILLIIL != null) {
            return;
        }
        LJIIL();
    }

    public final void LJJIJIIJIL() {
        this.LJI.abortAnimation();
        this.LIZ.onScrollFinish();
    }

    public final float LJIILIIL() {
        VelocityTracker velocityTracker = this.LIZJ;
        if (velocityTracker == null) {
            return 0.0f;
        }
        velocityTracker.computeCurrentVelocity(1000, this.LJ);
        return this.LIZJ.getXVelocity();
    }

    public final void LJJIIZ() {
        this.LJIJJLI = Direction.INVALID;
        this.LIZ.log("重置direction", new Object[0]);
    }

    public final void LJFF() {
        int i = this.LJIIL;
        if (i == 1) {
            this.LIZ.turnToNext(this.LJJIIJZLJL);
        } else if (i == 2) {
            this.LIZ.turnToPrevious(this.LJJIIJZLJL);
        }
        this.LIZ.onFinishTurning(this.LJIIL);
        this.LIZ.onScrollFinish();
        this.LJIIL = 0;
        LJJIJIIJI(0);
        LJJIIZ();
        LJJIIZI();
    }

    public final boolean LJIL() {
        if (this.LIZ.getCurrentView() != null && !this.LIZ.hasNext() && this.LIZ.getCurrentView().getBottom() <= this.LIZ.getBottom()) {
            return true;
        }
        return false;
    }

    public final boolean LJJI() {
        if (this.LIZ.getCurrentView() != null && !this.LIZ.hasPrevious() && this.LIZ.getCurrentView().getTop() >= 0) {
            return true;
        }
        return false;
    }

    public final boolean LIZJ() {
        boolean zLJIL;
        boolean zLJJI;
        boolean z = false;
        if ((this.LJIJI && this.LJIJJ) || this.LIZ.isCurrentRunning()) {
            return false;
        }
        if (!this.LJIIZILJ) {
            int i = this.LIZIZ;
            if (i != 4 && i != 5) {
                zLJJI = LJJ();
            } else {
                zLJJI = LJJI();
            }
            if (zLJJI) {
                this.LJIJI = zLJJI;
                this.LJIIZILJ = true;
                C2216881Bit c2216881Bit = this.LJJIIJ;
                if (c2216881Bit != null) {
                    c2216881Bit.onFirstScroll();
                }
                z = true;
            }
        }
        if (!this.LJIJ) {
            int i2 = this.LIZIZ;
            if (i2 != 4 && i2 != 5) {
                zLJIL = LJIJJLI();
            } else {
                zLJIL = LJIL();
            }
            if (zLJIL) {
                this.LJIJJ = zLJIL;
                this.LJIJ = true;
                C2216881Bit c2216881Bit2 = this.LJJIIJ;
                if (c2216881Bit2 != null) {
                    c2216881Bit2.onFinalScroll();
                }
                return true;
            }
        }
        return z;
    }

    public final void LJ() {
        if ((!this.LJIJI && !this.LJIJJ) || this.LIZ.isCurrentRunning()) {
            return;
        }
        boolean z = this.LJIJI;
        if (z) {
            int i = this.LIZIZ;
            if (i != 4 && i != 5) {
                this.LJIJI = LJJ();
            } else {
                this.LJIJI = LJJI();
            }
            if (z != this.LJIJI) {
                this.LJIIZILJ = false;
                C2216881Bit c2216881Bit = this.LJJIIJ;
                if (c2216881Bit != null) {
                    c2216881Bit.unlinkFirstScroll();
                }
            }
        }
        boolean z2 = this.LJIJJ;
        if (z2) {
            int i2 = this.LIZIZ;
            if (i2 != 4 && i2 != 5) {
                this.LJIJJ = LJIJJLI();
            } else {
                this.LJIJJ = LJIL();
            }
            if (z2 != this.LJIJJ) {
                this.LJIJ = false;
                C2216881Bit c2216881Bit2 = this.LJJIIJ;
                if (c2216881Bit2 != null) {
                    c2216881Bit2.unlinkFinalScroll();
                }
            }
        }
    }

    public final C2217061BjB LJIIL() {
        if (this.LJIILLIIL == null) {
            C2217061BjB c2217061BjB = new C2217061BjB(this.LJIIIIZZ.LIZ);
            this.LJIILLIIL = c2217061BjB;
            c2217061BjB.LJJIIJZLJL = Integer.valueOf(this.LJIIIIZZ.LIZIZ);
        }
        C2217061BjB c2217061BjB2 = this.LJIILLIIL;
        float measuredWidth = this.LIZ.getMeasuredWidth();
        float measuredHeight = this.LIZ.getMeasuredHeight();
        if (c2217061BjB2.LIZIZ != measuredHeight || c2217061BjB2.LIZ != measuredWidth) {
            c2217061BjB2.LIZ = measuredWidth;
            c2217061BjB2.LIZIZ = measuredHeight;
            c2217061BjB2.LJIJ = (float) Math.hypot(measuredWidth, measuredHeight);
        }
        return this.LJIILLIIL;
    }

    public final boolean LJIJJLI() {
        boolean z;
        int i = this.LIZIZ;
        if (i == 1) {
            z = this.LJIL;
        } else if ((i == 3 || i == 2) && this.LIZ.getPreviousView() != null && this.LIZ.getPreviousView().getRight() > 0) {
            z = true;
        } else {
            z = false;
        }
        if (this.LIZ.hasNext() || this.LIZ.getCurrentView().getRight() > this.LIZ.getRight() || z) {
            return false;
        }
        return true;
    }

    public final boolean LJJ() {
        boolean z;
        int i = this.LIZIZ;
        if (i == 1) {
            z = this.LJIL;
        } else if (i != 3 ? !(i != 2 || this.LIZ.getNextView() == null || this.LIZ.getCurrentView().getRight() >= this.LIZ.getRight()) : !(this.LIZ.getNextView() == null || this.LIZ.getNextView().getLeft() >= this.LIZ.getRight())) {
            z = true;
        } else {
            z = false;
        }
        if (this.LIZ.hasPrevious() || this.LIZ.getCurrentView().getLeft() < 0 || z) {
            return false;
        }
        return true;
    }

    public final void LIZ() {
        int i = this.LIZIZ;
        if (i != 2 && i != 1) {
            return;
        }
        View currentView = this.LIZ.getCurrentView();
        View nextView = this.LIZ.getNextView();
        View view = this.LJIIJJI;
        if (view != null && view != this.LIZ.getCurrentView()) {
            if (this.LJIIJJI.getLeft() == currentView.getLeft() && this.LJIIJJI.getRight() == currentView.getRight()) {
                int right = this.LJIIJJI.getRight() + this.LIZ.getPaddingLeft();
                currentView.layout(right, currentView.getTop(), (currentView.getRight() - currentView.getLeft()) + right, currentView.getBottom());
                return;
            }
            return;
        }
        if (nextView.getLeft() != currentView.getLeft() || nextView.getRight() != currentView.getRight()) {
            return;
        }
        int right2 = currentView.getRight() + this.LIZ.getPaddingLeft();
        nextView.layout(right2, nextView.getTop(), (nextView.getRight() - nextView.getLeft()) + right2, nextView.getBottom());
    }

    public final void LJI() {
        int i = this.LIZIZ;
        float right = 0.0f;
        if (i == 2) {
            float measuredWidth = this.LIZ.getMeasuredWidth();
            if (this.LJIIJJI == this.LIZ.getPreviousView()) {
                right = (-this.LJIIJJI.getRight()) / measuredWidth;
            } else if (this.LJIIJJI == this.LIZ.getCurrentView()) {
                right = 1.0f - (this.LJIIJJI.getRight() / measuredWidth);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("slip percent = ");
            sb.append(right);
            ReaderLog.i(StringBuilderCache.release(sb), new Object[0]);
            this.LIZ.onProgressChange(right, false);
            return;
        }
        if (i == 3) {
            int left = this.LIZ.getCurrentView().getLeft();
            float measuredWidth2 = (-left) / this.LIZ.getMeasuredWidth();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("translate percent = ");
            sb2.append(measuredWidth2);
            ReaderLog.i(StringBuilderCache.release(sb2), new Object[0]);
            this.LIZ.onProgressChange(measuredWidth2, false);
            return;
        }
        if (i != 1) {
            return;
        }
        float measuredWidth3 = this.LIZ.getMeasuredWidth();
        if (this.LJIIJJI == this.LIZ.getPreviousView()) {
            right = (-this.LJII.x) / measuredWidth3;
        } else if (this.LJIIJJI == this.LIZ.getCurrentView()) {
            right = 1.0f - (this.LJII.x / measuredWidth3);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("simulate percent = ");
        sb3.append(right);
        ReaderLog.i(StringBuilderCache.release(sb3), new Object[0]);
        this.LIZ.onProgressChange(right, false);
    }

    public final void LJJIJ(int i) {
        if (this.LJIILIIL == i) {
            return;
        }
        this.LJIILIIL = i;
    }

    public final void LJJIIJZLJL(boolean z) {
        ViewParent parent = this.LIZ.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(z);
        }
    }

    public final void LJJIJIIJI(int i) {
        if (i == this.LJIILJJIL) {
            return;
        }
        this.LJIILJJIL = i;
        this.LIZ.onOuterScrollStateChange(i);
    }

    public final void LIZIZ(float f) {
        Direction direction;
        if (f > 0.0f) {
            direction = Direction.PREVIOUS;
        } else if (f < 0.0f) {
            direction = Direction.NEXT;
        } else {
            direction = Direction.INVALID;
        }
        this.LJIJJLI = direction;
        this.LIZ.log("滑动方向：%s", direction);
    }

    public final void LIZLLL(MotionEvent motionEvent) {
        boolean z;
        if (this.LJJI) {
            return;
        }
        float fAbs = Math.abs(motionEvent.getX() - this.LJII.x);
        float fAbs2 = Math.abs(motionEvent.getY() - this.LJII.y);
        int i = this.LJFF;
        if (fAbs <= i && fAbs2 <= i) {
            z = false;
        } else {
            z = true;
        }
        this.LJJI = z;
    }

    public final boolean LJJIFFI(boolean z) {
        if (z) {
            if (!this.LIZ.hasPrevious() && this.LIZ.getCurrentView().getLeft() >= 0) {
                return true;
            }
            return false;
        }
        if (!this.LIZ.hasNext() && this.LIZ.getCurrentView().getRight() <= this.LIZ.getRight()) {
            return true;
        }
        return false;
    }

    public final boolean LJIIIZ(MotionEvent motionEvent) {
        int i = this.LIZIZ;
        float yVelocity = 0.0f;
        if (i != 4 && i != 5) {
            if (i == 3) {
                return LJIILL((int) LJIILIIL());
            }
            if (i == 2) {
                return LJIILJJIL((int) LJIILIIL());
            }
            if (i != 1) {
                return false;
            }
            float x = motionEvent.getX();
            float y = motionEvent.getY();
            float fLJIILIIL = LJIILIIL();
            VelocityTracker velocityTracker = this.LIZJ;
            if (velocityTracker != null) {
                velocityTracker.computeCurrentVelocity(1000, this.LJ);
                yVelocity = this.LIZJ.getYVelocity();
            }
            return LJIJ(x, y, fLJIILIIL, yVelocity);
        }
        VelocityTracker velocityTracker2 = this.LIZJ;
        if (velocityTracker2 != null) {
            velocityTracker2.computeCurrentVelocity(1000, this.LJ);
            yVelocity = this.LIZJ.getYVelocity();
        }
        return LJIIZILJ((int) yVelocity, false);
    }

    public final void LJIIJJI(int i) {
        int left;
        if (this.LIZ.getCurrentView() != null && i != 0) {
            if (i > 0) {
                if (!this.LIZ.hasPrevious() && this.LIZ.getCurrentView().getLeft() + i >= 0) {
                    left = this.LIZ.getCurrentView().getLeft();
                    i = -left;
                }
            } else if (!this.LIZ.hasNext() && this.LIZ.getCurrentView().getLeft() + i <= 0) {
                left = this.LIZ.getCurrentView().getLeft();
                i = -left;
            }
            if (this.LIZIZ == 3) {
                LJI();
                LJJIII(i, false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ReaderTurnPageDelegate(T t2) {
        this.LIZ = t2;
        Context context = t2.getContext();
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        float f = context.getResources().getDisplayMetrics().density;
        this.LJIIJ = (int) (12.0f * f);
        this.LJIILL = new C2216901Biv(t2);
        C2216921Bix c2216921Bix = new C2216921Bix(context);
        this.LJI = c2216921Bix;
        this.LJFF = viewConfiguration.getScaledTouchSlop();
        this.LIZLLL = (int) (f * 100.0f);
        int scaledMaximumFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
        this.LJ = scaledMaximumFlingVelocity;
        int i = scaledMaximumFlingVelocity / 3;
        c2216921Bix.LIZLLL = i;
        c2216921Bix.LIZJ = i;
        this.LJJIIJ = new C2216881Bit(this);
    }

    public final boolean LJII(int i) {
        char c = 0;
        if (this.LIZ.getPreviousView() == null || i == 0) {
            return false;
        }
        View previousView = this.LIZ.getPreviousView();
        View nextView = this.LIZ.getNextView();
        View currentView = this.LIZ.getCurrentView();
        if (i > 0) {
            if (this.LIZ.hasPrevious()) {
                int top = previousView.getTop();
                if (top + i >= 0) {
                    i = -top;
                    c = 65535;
                }
            } else {
                int top2 = currentView.getTop();
                if (top2 + i >= 0) {
                    i = -top2;
                }
            }
        } else if (this.LIZ.hasNext()) {
            int bottom = nextView.getBottom();
            if (bottom + i <= this.LIZ.getBottom()) {
                i = this.LIZ.getBottom() - bottom;
                c = 1;
            }
        } else {
            int bottom2 = currentView.getBottom();
            if (bottom2 + i <= this.LIZ.getBottom()) {
                i = this.LIZ.getBottom() - bottom2;
            }
        }
        LJJIII(i, true);
        if (c > 0) {
            this.LIZ.turnToNext(this.LJJIIJZLJL);
        } else if (c < 0) {
            this.LIZ.turnToPrevious(this.LJJIIJZLJL);
            return true;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILL(int r7) {
        /*
            r6 = this;
            T extends android.view.ViewGroup & com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = r6.LIZ
            com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = (com.dragon.reader.lib.pager.ReaderTurnPageHost) r0
            android.view.View r0 = r0.getCurrentView()
            r4 = 0
            if (r0 != 0) goto Lc
            return r4
        Lc:
            int r5 = r0.getLeft()
            if (r5 != 0) goto L19
            r6.LJJIIZ()
            r6.LJJIIZI()
            return r4
        L19:
            int r1 = java.lang.Math.abs(r7)
            int r0 = r6.LIZLLL
            r3 = 2
            r2 = 1
            if (r1 <= r0) goto L66
            if (r7 <= 0) goto L4a
            T extends android.view.ViewGroup & com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = r6.LIZ
            com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = (com.dragon.reader.lib.pager.ReaderTurnPageHost) r0
            boolean r0 = r0.hasPrevious()
            if (r0 == 0) goto L64
            T extends android.view.ViewGroup & com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = r6.LIZ
            com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = (com.dragon.reader.lib.pager.ReaderTurnPageHost) r0
            android.view.View r0 = r0.getPreviousView()
            int r0 = r0.getLeft()
            int r1 = -r0
            r6.LJIIL = r3
        L3e:
            X.1Bix r0 = r6.LJI
            r0.startScroll(r4, r4, r1, r4)
            r6.LJJIJIIJI(r3)
            r6.LJIJJ()
            return r2
        L4a:
            T extends android.view.ViewGroup & com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = r6.LIZ
            com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = (com.dragon.reader.lib.pager.ReaderTurnPageHost) r0
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto L64
            T extends android.view.ViewGroup & com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = r6.LIZ
            com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = (com.dragon.reader.lib.pager.ReaderTurnPageHost) r0
            android.view.View r0 = r0.getNextView()
            int r0 = r0.getLeft()
            int r1 = -r0
            r6.LJIIL = r2
            goto L3e
        L64:
            int r1 = -r5
            goto L3e
        L66:
            int r1 = java.lang.Math.abs(r5)
            T extends android.view.ViewGroup & com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = r6.LIZ
            int r0 = r0.getMeasuredWidth()
            int r0 = r0 / r3
            if (r1 <= r0) goto Lb6
            if (r5 <= 0) goto L9c
            T extends android.view.ViewGroup & com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = r6.LIZ
            com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = (com.dragon.reader.lib.pager.ReaderTurnPageHost) r0
            boolean r0 = r0.hasPrevious()
            if (r0 == 0) goto Lb6
            T extends android.view.ViewGroup & com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = r6.LIZ
            com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = (com.dragon.reader.lib.pager.ReaderTurnPageHost) r0
            android.view.View r0 = r0.getPreviousView()
            int r0 = r0.getLeft()
            int r1 = -r0
            r6.LJIIL = r3
        L8e:
            if (r1 == 0) goto Lb8
            X.1Bix r0 = r6.LJI
            r0.startScroll(r4, r4, r1, r4)
            r6.LJJIJIIJI(r3)
            r6.LJIJJ()
            return r2
        L9c:
            T extends android.view.ViewGroup & com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = r6.LIZ
            com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = (com.dragon.reader.lib.pager.ReaderTurnPageHost) r0
            boolean r0 = r0.hasNext()
            if (r0 == 0) goto Lb6
            T extends android.view.ViewGroup & com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = r6.LIZ
            com.dragon.reader.lib.pager.ReaderTurnPageHost r0 = (com.dragon.reader.lib.pager.ReaderTurnPageHost) r0
            android.view.View r0 = r0.getCurrentView()
            int r0 = r0.getRight()
            int r1 = -r0
            r6.LJIIL = r2
            goto L8e
        Lb6:
            int r1 = -r5
            goto L8e
        Lb8:
            r6.LJJIIZ()
            r6.LJJIIZI()
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.lib.pager.ReaderTurnPageDelegate.LJIILL(int):boolean");
    }

    public final boolean LJIILJJIL(int i) {
        int measuredWidth;
        int measuredWidth2;
        int right;
        int measuredWidth3;
        if (this.LIZ.getCurrentView() != null && this.LJIIJJI != null) {
            if (Math.abs(i) > this.LIZLLL) {
                if (i > 0) {
                    if (this.LJIIJJI == this.LIZ.getCurrentView()) {
                        measuredWidth3 = this.LIZ.getMeasuredWidth() - this.LJIIJJI.getRight();
                    } else {
                        measuredWidth3 = this.LIZ.getMeasuredWidth() - this.LJIIJJI.getRight();
                        this.LJIIL = 2;
                    }
                } else if (this.LJIIJJI == this.LIZ.getCurrentView()) {
                    if (this.LIZ.hasNext()) {
                        measuredWidth3 = (-this.LJIIJJI.getRight()) - this.LJIIJ;
                        this.LJIIL = 1;
                    } else {
                        measuredWidth3 = 0;
                    }
                } else {
                    measuredWidth3 = -this.LJIIJJI.getRight();
                }
                this.LJI.startScroll(0, 0, measuredWidth3, 0);
                LJJIJIIJI(2);
                LJIJJ();
                return true;
            }
            if (Math.abs(this.LJIIJJI.getRight()) > this.LIZ.getMeasuredWidth() / 2) {
                if (this.LJIIJJI == this.LIZ.getCurrentView()) {
                    measuredWidth2 = this.LIZ.getMeasuredWidth();
                    right = this.LJIIJJI.getRight();
                    measuredWidth = measuredWidth2 - right;
                } else {
                    measuredWidth = this.LIZ.getMeasuredWidth() - this.LJIIJJI.getRight();
                    this.LJIIL = 2;
                }
            } else if (this.LJIIJJI == this.LIZ.getCurrentView()) {
                if (this.LIZ.hasNext()) {
                    measuredWidth = (-this.LIZ.getCurrentView().getRight()) - this.LJIIJ;
                    this.LJIIL = 1;
                } else {
                    measuredWidth2 = this.LIZ.getMeasuredWidth();
                    right = this.LIZ.getCurrentView().getRight();
                    measuredWidth = measuredWidth2 - right;
                }
            } else {
                measuredWidth = -this.LJIIJJI.getRight();
            }
            if (measuredWidth != 0) {
                this.LJI.startScroll(0, 0, measuredWidth, 0);
                LJJIJIIJI(2);
                LJIJJ();
                return true;
            }
            this.LJIIJJI = null;
            LJJIIZ();
            LJJIIZI();
            return false;
        }
        LJJIIZI();
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0168  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJ(android.view.MotionEvent r13) {
        /*
            Method dump skipped, instructions count: 623
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dragon.reader.lib.pager.ReaderTurnPageDelegate.LJIIJ(android.view.MotionEvent):boolean");
    }

    public final Triple<Object, Direction, Boolean> LJJII(int i, int i2) {
        Direction direction;
        if (this.LJJI) {
            if (this.LIZIZ != 4 ? i < this.LJII.x : i2 < this.LJII.y) {
                direction = Direction.NEXT;
            } else {
                direction = Direction.PREVIOUS;
            }
            return this.LIZ.isOperationBlocked(direction);
        }
        return new Triple<>(null, Direction.INVALID, Boolean.FALSE);
    }

    public final void LJJIII(int i, boolean z) {
        LIZIZ(i);
        int childCount = this.LIZ.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.LIZ, i2);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                if (z) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.offsetTopAndBottom(i);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.offsetLeftAndRight(i);
                }
                this.LIZ.onOffsetChange(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, i, z);
            }
        }
        this.LIZ.onOffsetChange(i, z);
    }

    public final void LJIILLIIL(int i, boolean z) {
        int bottom;
        int bottom2;
        if (z) {
            if (!this.LIZ.hasNext()) {
                return;
            }
            View nextView = this.LIZ.getNextView();
            bottom = this.LIZ.getTop() + this.LIZ.getPaddingTop();
            bottom2 = nextView.getTop();
        } else {
            if (!this.LIZ.hasPrevious()) {
                return;
            }
            View previousView = this.LIZ.getPreviousView();
            bottom = this.LIZ.getBottom() - this.LIZ.getPaddingBottom();
            bottom2 = previousView.getBottom();
        }
        int i2 = bottom - bottom2;
        if (i > 0) {
            this.LJI.startScroll(0, 0, 0, i2, i);
        } else {
            this.LJI.startScroll(0, 0, 0, i2);
        }
    }

    public final boolean LJIIZILJ(int i, boolean z) {
        int i2 = 0;
        if (this.LIZ.getCurrentView() != null && Math.abs(i) >= this.LIZLLL) {
            if (i < 0) {
                i2 = UserPublishActiveness.INVALID_VALUE;
            }
            this.LJJII = true;
            LJJIJIIJI(2);
            if (z && Math.abs(i) != this.LJ / 3) {
                this.LJI.fling(0, i2, 0, i, 0, UserPublishActiveness.INVALID_VALUE, 0, UserPublishActiveness.INVALID_VALUE);
            } else {
                this.LJI.fling(0, i2, 0, (int) (i * 0.7f), 0, UserPublishActiveness.INVALID_VALUE, 0, UserPublishActiveness.INVALID_VALUE);
            }
            LJIJJ();
            return true;
        }
        LJJIJIIJI(0);
        LJJIIZ();
        LJJIIZI();
        return false;
    }

    public final void LJIIIIZZ(int i, boolean z) {
        if (this.LIZIZ == 2) {
            LIZIZ(i);
            if (this.LJIIJJI == null) {
                if (i > 0) {
                    if (this.LIZ.hasPrevious()) {
                        View previousView = this.LIZ.getPreviousView();
                        this.LJIIJJI = previousView;
                        previousView.offsetLeftAndRight((int) this.LJII.x);
                    } else {
                        this.LJIIJJI = this.LIZ.getCurrentView();
                    }
                } else if (this.LIZ.hasNext()) {
                    this.LJIIJJI = this.LIZ.getCurrentView();
                }
            }
            View view = this.LJIIJJI;
            if (view == null) {
                return;
            }
            if (view == this.LIZ.getCurrentView()) {
                if (this.LJIIJJI.getRight() + i > this.LIZ.getMeasuredWidth()) {
                    i = this.LIZ.getMeasuredWidth() - this.LJIIJJI.getRight();
                }
                this.LJIIJJI.offsetLeftAndRight(i);
                View nextView = this.LIZ.getNextView();
                nextView.offsetLeftAndRight(-nextView.getLeft());
            } else {
                this.LJIIJJI.offsetLeftAndRight(i);
            }
            LIZ();
            if (z) {
                LJIJJ();
            }
            this.LIZ.log("覆盖翻页 ——> slipTarget = %s", this.LJIIJJI);
            LJI();
        }
    }

    public final void LJJIIJ(float f, float f2) {
        boolean z;
        boolean z2;
        float f3 = this.LJII.x;
        this.LIZ.log("仿真翻页 performSimulateMoveTurning mLastMotionX = %s, currentX = %s, slipTarget = %s", Float.valueOf(f3), Float.valueOf(f), this.LJIIJJI);
        if (this.LJIIJJI == null) {
            if (f > f3) {
                if (this.LIZ.hasPrevious()) {
                    this.LJIIJJI = this.LIZ.getPreviousView();
                    C2217061BjB c2217061BjBLJIIL = LJIIL();
                    if (this.LJIIJJI == this.LIZ.getCurrentView()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c2217061BjBLJIIL.LJ(z2);
                    this.LIZ.log("仿真翻页 向右滑动 mLastMotionX = %s, currentX = %s", Float.valueOf(f3), Float.valueOf(f));
                }
            } else if (f < f3 && this.LIZ.hasNext()) {
                this.LJIIJJI = this.LIZ.getCurrentView();
                C2217061BjB c2217061BjBLJIIL2 = LJIIL();
                if (this.LJIIJJI == this.LIZ.getCurrentView()) {
                    z = true;
                } else {
                    z = false;
                }
                c2217061BjBLJIIL2.LJ(z);
                this.LIZ.log("仿真翻页 向左滑动 mLastMotionX = %s, currentX = %s", Float.valueOf(f3), Float.valueOf(f));
            }
        }
        LIZIZ(f - f3);
        this.LJII.set(f, f2);
        if (this.LJIIJJI == null) {
            return;
        }
        this.LJIL = true;
        LJIIL().LIZLLL(f, f2);
        LJI();
        LJIJJ();
    }

    public final boolean LJIJ(float f, float f2, float f3, float f4) {
        boolean z;
        int i;
        int i2;
        float f5;
        float f6;
        boolean z2 = false;
        if (this.LIZ.getCurrentView() == null || this.LJIIJJI == null) {
            return false;
        }
        C2217061BjB c2217061BjBLJIIL = LJIIL();
        if (this.LJIIJJI == this.LIZ.getCurrentView()) {
            z = true;
        } else {
            z = false;
        }
        c2217061BjBLJIIL.LJ(z);
        if (Math.abs(f3) <= this.LIZLLL && Math.abs(f4) <= this.LIZLLL) {
            if (f > this.LIZ.getMeasuredWidth() / 2) {
                if (this.LJIIJJI == this.LIZ.getCurrentView()) {
                    z2 = true;
                }
                if (this.LJIIJJI != this.LIZ.getCurrentView()) {
                    this.LJIIL = 2;
                }
            } else {
                if (this.LJIIJJI != this.LIZ.getCurrentView()) {
                    z2 = true;
                }
                if (this.LJIIJJI == this.LIZ.getCurrentView()) {
                    this.LJIIL = 1;
                }
            }
        } else if (f3 > 0.0f) {
            if (this.LJIIJJI == this.LIZ.getCurrentView()) {
                z2 = true;
            }
            if (this.LJIIJJI != this.LIZ.getCurrentView()) {
                this.LJIIL = 2;
            }
        } else {
            if (this.LJIIJJI != this.LIZ.getCurrentView()) {
                z2 = true;
            }
            if (this.LJIIJJI == this.LIZ.getCurrentView()) {
                this.LJIIL = 1;
            }
        }
        C2217061BjB c2217061BjBLJIIL2 = LJIIL();
        c2217061BjBLJIIL2.LJJIJ = f;
        c2217061BjBLJIIL2.LJJIJIIJI = f2;
        if (z2) {
            if (c2217061BjBLJIIL2.LJIIJ > 0.0f && this.LJIIJJI == this.LIZ.getCurrentView()) {
                i = (int) (c2217061BjBLJIIL2.LIZ - c2217061BjBLJIIL2.LJJIJ);
            } else {
                i = -((int) c2217061BjBLJIIL2.LJJIJ);
            }
            if (this.LJIIJJI != this.LIZ.getCurrentView()) {
                i = (int) (-(c2217061BjBLJIIL2.LIZ + c2217061BjBLJIIL2.LJJIJ));
            }
            if (c2217061BjBLJIIL2.LJIIJJI > 0.0f) {
                f5 = c2217061BjBLJIIL2.LIZIZ;
                f6 = c2217061BjBLJIIL2.LJJIJIIJI;
                i2 = (int) (f5 - f6);
            } else {
                i2 = -((int) c2217061BjBLJIIL2.LJJIJIIJI);
            }
        } else {
            if (c2217061BjBLJIIL2.LJIIJ > 0.0f && this.LJIIJJI == this.LIZ.getCurrentView()) {
                i = -((int) (c2217061BjBLJIIL2.LIZ + c2217061BjBLJIIL2.LJJIJ));
            } else {
                float f7 = c2217061BjBLJIIL2.LIZ;
                i = (int) ((f7 - c2217061BjBLJIIL2.LJJIJ) + f7);
            }
            if (c2217061BjBLJIIL2.LJIIJJI > 0.0f) {
                f5 = c2217061BjBLJIIL2.LIZIZ;
                f6 = c2217061BjBLJIIL2.LJJIJIIJI;
                i2 = (int) (f5 - f6);
            } else {
                i2 = (int) (1.0f - c2217061BjBLJIIL2.LJJIJIIJI);
            }
        }
        this.LJI.startScroll((int) c2217061BjBLJIIL2.LJJIJ, (int) c2217061BjBLJIIL2.LJJIJIIJI, i, i2, 800);
        LJJIJIIJI(2);
        LJIJJ();
        return true;
    }
}
