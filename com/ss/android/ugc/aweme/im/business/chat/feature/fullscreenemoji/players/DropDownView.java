package com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.players;

import X.C0XNL;
import X.C1714980ucX;
import X.C2331831G9i;
import X.InterfaceC1720860um1;
import X.InterpolatorC827910WTa;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.im.business.chat.root.viewmodel.KeyWordAnimateViewModel;
import com.ss.android.ugc.aweme.im.sdk.resource.DropDownAnimate;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Random;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class DropDownView extends View {
    public DropDownAnimate a;
    public final ArrayList<C2331831G9i> b;
    public final Random c;
    public final Paint d;
    public final Matrix e;
    public Bitmap f;
    public float g;
    public float h;
    public ValueAnimator i;
    public long j;
    public long k;
    public InterpolatorC827910WTa l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10461m;
    public String n;
    public long o;
    public int p;
    public int q;

    public final int getAnimateHeight() {
        return this.q;
    }

    public final int getAnimateWidth() {
        return this.p;
    }

    public final DropDownAnimate getDropDownAnimate() {
        return this.a;
    }

    public final String getFilePath() {
        return this.n;
    }

    public final long getPlayTime() {
        return this.o;
    }

    public final void setAnimateHeight(int i) {
        this.q = i;
    }

    public final void setAnimateWidth(int i) {
        this.p = i;
    }

    public final void setDropDownAnimate(DropDownAnimate dropDownAnimate) {
        this.a = dropDownAnimate;
    }

    public final void setPlayTime(long j) {
        this.o = j;
    }

    public final void setFilePath(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.n = str;
    }

    public static int LIZ(List list) {
        if (list == null || list.size() < 2) {
            return 0;
        }
        return ((Number) list.get(1)).intValue() - ((Number) list.get(0)).intValue();
    }

    public final void LIZIZ(boolean z) {
        Bitmap bitmap;
        KeyWordAnimateViewModel keyWordAnimateViewModelLIZ;
        NextLiveData<InterfaceC1720860um1> nextLiveDataYk1;
        if (z && (keyWordAnimateViewModelLIZ = C1714980ucX.LIZ(getContext())) != null && (nextLiveDataYk1 = keyWordAnimateViewModelLIZ.Yk1()) != null) {
            nextLiveDataYk1.postValue(null);
        }
        Bitmap bitmap2 = this.f;
        if (bitmap2 != null && !bitmap2.isRecycled() && (bitmap = this.f) != null) {
            bitmap.recycle();
        }
        ValueAnimator valueAnimator = this.i;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        this.b.clear();
        this.l = null;
        this.k = 0L;
        this.f10461m = false;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.fullscreenemoji.pla17.DropDownView", "com_ss_android_ugc_aweme_im_business_chat_feature_fullscreenemoji_players_DropDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void draw(Canvas canvas) {
        float interpolation;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.draw(canvas);
        if (this.f10461m && this.b.size() > 0) {
            Iterator<C2331831G9i> it = this.b.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            boolean z = false;
            while (it.hasNext()) {
                C2331831G9i next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C2331831G9i c2331831G9i = next;
                this.e.reset();
                Matrix matrix = this.e;
                float f = c2331831G9i.LIZLLL;
                matrix.setScale(f, f);
                float f2 = (this.k - c2331831G9i.LJI) / c2331831G9i.LJIIIIZZ;
                InterpolatorC827910WTa interpolatorC827910WTa = this.l;
                float f3 = 0.0f;
                if (interpolatorC827910WTa != null) {
                    interpolation = interpolatorC827910WTa.getInterpolation(f2);
                } else {
                    interpolation = 0.0f;
                }
                int i = c2331831G9i.LJ;
                float f4 = ((i - r2) * interpolation) + c2331831G9i.LIZ;
                int i2 = c2331831G9i.LJFF;
                float f5 = ((i2 - r3) * interpolation) + c2331831G9i.LIZIZ;
                long j = this.k;
                long j2 = c2331831G9i.LJI;
                long j3 = c2331831G9i.LJII;
                if ((j - j2) - j3 < 0) {
                    f3 = 1.0f;
                } else {
                    if (j - j2 < c2331831G9i.LJIIIIZZ) {
                        long j4 = (j - j2) - j3;
                        float f6 = this.g;
                        f3 = (((this.h - f6) * j4) / (r2 - j3)) + f6;
                    }
                }
                if (f5 < i2) {
                    this.d.setAlpha((int) (255 * f3));
                    this.e.postTranslate(f4, f5);
                    Bitmap bitmap = this.f;
                    if (bitmap != null) {
                        Intrinsics.checkNotNull(bitmap);
                        canvas.drawBitmap(bitmap, this.e, this.d);
                    }
                    z = true;
                }
            }
            if (!z) {
                LIZIZ(true);
            }
        }
    }

    public DropDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.b = new ArrayList<>();
        this.c = new Random();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setFilterBitmap(true);
        paint.setDither(true);
        this.d = paint;
        this.e = new Matrix();
        this.g = 1.0f;
        this.n = "";
    }
}
