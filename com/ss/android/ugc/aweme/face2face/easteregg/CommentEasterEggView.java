package com.ss.android.ugc.aweme.face2face.easteregg;

import X.C0XNL;
import X.C1053000dOp;
import X.C1381540lwj;
import X.C1381650lwu;
import X.InterfaceC1381660lwv;
import X.InterpolatorC699100RNp;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class CommentEasterEggView extends FrameLayout {
    public C1381540lwj a;
    public final ArrayList<C1381650lwu> b;
    public final Random c;
    public final Paint d;
    public final Matrix e;
    public final List<Bitmap> f;
    public float g;
    public float h;
    public ValueAnimator i;
    public long j;
    public long k;
    public InterpolatorC699100RNp l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9720m;
    public ArrayList<String> n;
    public int o;
    public int p;
    public Runnable q;

    public final void setAnimationListener(InterfaceC1381660lwv interfaceC1381660lwv) {
    }

    public final int getAnimateHeight() {
        return this.p;
    }

    public final int getAnimateWidth() {
        return this.o;
    }

    public final ArrayList<String> getFilePaths() {
        return this.n;
    }

    public final void LIZ() {
        C1053000dOp.LJI("PublishEgg: releaseInner");
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.b.clear();
        Iterator it = ((ArrayList) this.f).iterator();
        while (it.hasNext()) {
            Bitmap bitmap = (Bitmap) it.next();
            if (!bitmap.isRecycled()) {
                bitmap.recycle();
            }
        }
        ((ArrayList) this.f).clear();
        this.l = null;
        this.k = 0L;
        this.f9720m = false;
        invalidate();
    }

    public final void setAnimateHeight(int i) {
        this.p = i;
    }

    public final void setAnimateWidth(int i) {
        this.o = i;
    }

    public final void setFlowerClickRunnable(Runnable runnable) {
        this.q = runnable;
    }

    public final void setFilePaths(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.n = arrayList;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fac1.ea.CommentEasterEggView", "com_ss_android_ugc_aweme_face2face_easteregg_CommentEasterEggView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00b6  */
    @Override // android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dispatchDraw(android.graphics.Canvas r20) {
        /*
            Method dump skipped, instructions count: 231
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.face2face.easteregg.CommentEasterEggView.dispatchDraw(android.graphics.Canvas):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentEasterEggView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new ArrayList<>();
        this.c = new Random();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        this.d = paint;
        this.e = new Matrix();
        this.f = new ArrayList();
        this.g = 1.0f;
        this.n = new ArrayList<>();
    }
}
