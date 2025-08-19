package com.ss.ugc.android.editor.track.maintrack;

import X.C1EKO;
import Y.ASListenerS35S0100000_49;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class TrimTrackScrollerHelper implements RecyclerView.OnItemTouchListener {
    public static final /* synthetic */ int o = 0;
    public final C1EKO a;
    public final VelocityTracker b;
    public int c;
    public int d;
    public final int e;
    public final int f;
    public final int g;
    public Function1<? super Integer, Unit> h;
    public boolean i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f14161m;
    public final ASListenerS35S0100000_49 n;

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public void onRequestDisallowInterceptTouchEvent(boolean z) {
    }

    public TrimTrackScrollerHelper(C1EKO autoScrollerTrack) {
        Intrinsics.checkNotNullParameter(autoScrollerTrack, "autoScrollerTrack");
        this.a = autoScrollerTrack;
        this.b = VelocityTracker.obtain();
        this.d = UserPublishActiveness.INVALID_VALUE;
        this.e = LivePhotoEditExperiments.DEFAULT;
        this.f = 10;
        this.g = 30;
        this.n = new ASListenerS35S0100000_49(this, 13);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
        Intrinsics.checkNotNullParameter(rv, "rv");
        Intrinsics.checkNotNullParameter(e, "e");
        if (rv.getScrollState() == 0) {
            this.l = 0;
            this.f14161m = false;
        }
        return this.i;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x009f  */
    @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onTouchEvent(androidx.recyclerview.widget.RecyclerView r9, android.view.MotionEvent r10) {
        /*
            r8 = this;
            java.lang.String r0 = "rv"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r0 = "e"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            float r0 = r10.getX()
            int r5 = (int) r0
            r10.getY()
            android.view.VelocityTracker r0 = r8.b
            r0.addMovement(r10)
            int r2 = r10.getAction()
            r1 = 0
            r6 = 1
            if (r2 == r6) goto L2b
            r0 = 2
            if (r2 != r0) goto Lb2
            X.1EKO r0 = r8.a
            boolean r0 = r0.LJLLI()
            if (r0 != 0) goto Laa
            return
        L2b:
            int r0 = r8.l
            int r1 = java.lang.Math.abs(r0)
            int r0 = r8.f
            r2 = 0
            if (r1 >= r0) goto L42
            kotlin.jvm.internal.ALambdaS880S0100000_49 r1 = new kotlin.jvm.internal.ALambdaS880S0100000_49
            r0 = 283(0x11b, float:3.97E-43)
            r1.<init>(r8, r0)
            X.C501510Jes.LIZ(r2, r1)
            return
        L42:
            X.1EKO r0 = r8.a
            boolean r0 = r0.LJLLI()
            if (r0 != 0) goto L4b
            return
        L4b:
            int r0 = r8.l
            int r1 = java.lang.Math.abs(r0)
            int r0 = r8.d
            if (r1 <= r0) goto L69
            int r0 = r8.l
            if (r0 > 0) goto L5a
            r6 = -1
        L5a:
            kotlin.jvm.internal.ALambdaS133S0201000_49 r1 = new kotlin.jvm.internal.ALambdaS133S0201000_49
            r0 = 6
            r1.<init>(r8, r6, r9, r0)
            X.C501510Jes.LIZ(r2, r1)
        L63:
            android.view.VelocityTracker r0 = r8.b
            r0.clear()
            goto Lb2
        L69:
            android.view.VelocityTracker r1 = r8.b
            r0 = 1000(0x3e8, float:1.401E-42)
            r1.computeCurrentVelocity(r0)
            android.view.VelocityTracker r0 = r8.b
            float r7 = r0.getXVelocity()
            float r1 = java.lang.Math.abs(r7)
            int r0 = r8.e
            float r0 = (float) r0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L9f
            int r0 = r8.l
            if (r0 <= 0) goto L9d
            r4 = 1
        L86:
            r0 = 0
            int r1 = (r7 > r0 ? 1 : (r7 == r0 ? 0 : -1))
            if (r1 <= 0) goto L9b
            r0 = -1
        L8c:
            if (r4 != r0) goto L9f
            if (r1 <= 0) goto L91
            r6 = -1
        L91:
            kotlin.jvm.internal.ALambdaS133S0201000_49 r1 = new kotlin.jvm.internal.ALambdaS133S0201000_49
            r0 = 7
            r1.<init>(r8, r6, r9, r0)
            X.C501510Jes.LIZ(r2, r1)
            goto L63
        L9b:
            r0 = 1
            goto L8c
        L9d:
            r4 = -1
            goto L86
        L9f:
            kotlin.jvm.internal.ALambdaS574S0200000_49 r1 = new kotlin.jvm.internal.ALambdaS574S0200000_49
            r0 = 29
            r1.<init>(r8, r9, r0)
            X.C501510Jes.LIZ(r2, r1)
            goto L63
        Laa:
            int r0 = r8.c
            int r0 = r5 - r0
            int r0 = -r0
            r9.scrollBy(r0, r1)
        Lb2:
            r8.c = r5
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.maintrack.TrimTrackScrollerHelper.onTouchEvent(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):void");
    }

    public final void LIZ(RecyclerView recyclerView, int i, int i2) {
        int i3;
        int i4 = this.l;
        Integer numLJJLIIIJLLLLLLLZ = this.a.LJJLIIIJLLLLLLLZ();
        if (numLJJLIIIJLLLLLLLZ != null) {
            int iIntValue = numLJJLIIIJLLLLLLLZ.intValue();
            int iLJLZ = this.a.LJLZ() - Math.abs(i4);
            if (i != -1) {
                if (i != 1) {
                    i3 = iIntValue;
                } else {
                    i3 = iIntValue + 1;
                }
            } else {
                i3 = iIntValue - 1;
            }
            if (this.a.LLILZIL(i3)) {
                this.k = i3;
            } else {
                this.k = iIntValue;
                i = 0;
            }
            if (i != -1) {
                if (i != 1) {
                    recyclerView.smoothScrollBy(-i4, 0, null, i2);
                    this.j = this.l - i4;
                    return;
                } else {
                    recyclerView.smoothScrollBy(iLJLZ, 0, null, i2);
                    this.j = this.l + iLJLZ;
                    return;
                }
            }
            recyclerView.smoothScrollBy(-iLJLZ, 0, null, i2);
            this.j = this.l - iLJLZ;
        }
    }
}
