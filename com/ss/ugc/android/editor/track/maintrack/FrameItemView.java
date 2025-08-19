package com.ss.ugc.android.editor.track.maintrack;

import X.C0XNL;
import X.C1399970mQS;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class FrameItemView extends View {
    public Bitmap a;
    public boolean b;
    public int c;
    public RoundCorner d;
    public final Lazy e;
    public final Path f;
    public final float[] g;
    public final Matrix h;
    public int i;
    public boolean j;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class RoundCorner {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ RoundCorner[] $VALUES;
        public static final RoundCorner FULL;
        public static final RoundCorner LEFT;
        public static final RoundCorner NONE;
        public static final RoundCorner RIGHT;

        public static EnumEntries<RoundCorner> getEntries() {
            return $ENTRIES;
        }

        public static RoundCorner[] values() {
            return (RoundCorner[]) $VALUES.clone();
        }

        static {
            RoundCorner roundCorner = new RoundCorner("LEFT", 0);
            LEFT = roundCorner;
            RoundCorner roundCorner2 = new RoundCorner("RIGHT", 1);
            RIGHT = roundCorner2;
            RoundCorner roundCorner3 = new RoundCorner("FULL", 2);
            FULL = roundCorner3;
            RoundCorner roundCorner4 = new RoundCorner("NONE", 3);
            NONE = roundCorner4;
            RoundCorner[] roundCornerArr = {roundCorner, roundCorner2, roundCorner3, roundCorner4};
            $VALUES = roundCornerArr;
            $ENTRIES = EnumEntriesKt.enumEntries(roundCornerArr);
        }

        public static RoundCorner valueOf(String str) {
            return (RoundCorner) Enum.valueOf(RoundCorner.class, str);
        }

        public RoundCorner(String str, int i) {
        }
    }

    private final RectF getRoundRect() {
        return (RectF) this.e.getValue();
    }

    public final void setFrameBitmap(Bitmap bitmap) {
        this.a = bitmap;
        invalidate();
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.mai10.FrameItemView", "com_ss_ugc_android_editor_track_maintrack_FrameItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.d != RoundCorner.NONE) {
            getRoundRect().set(0.0f, 0.0f, getMeasuredWidth(), getMeasuredHeight());
            this.f.reset();
            this.f.addRoundRect(getRoundRect(), this.g, Path.Direction.CCW);
            canvas.clipPath(this.f);
        }
        if (this.b) {
            Bitmap bitmap = this.a;
            if (bitmap != null) {
                int width = bitmap.getWidth();
                int measuredWidth = getMeasuredWidth();
                int i = this.c;
                int i2 = measuredWidth / i;
                if (i != width || bitmap.getHeight() != getMeasuredHeight()) {
                    LIZ(this.c, getMeasuredHeight(), bitmap);
                }
                int i3 = 0;
                for (int i4 = 0; i4 < i2; i4++) {
                    canvas.save();
                    canvas.clipRect(i3, 0, this.c + i3, getMeasuredHeight());
                    canvas.drawBitmap(bitmap, this.h, null);
                    canvas.restore();
                    this.h.postTranslate(this.c, 0.0f);
                    i3 += this.c;
                }
                if (measuredWidth - i3 > 0) {
                    canvas.clipRect(i3, 0, this.c + i3, getMeasuredHeight());
                    canvas.drawBitmap(bitmap, this.h, null);
                    return;
                }
                return;
            }
            return;
        }
        canvas.save();
        if (this.i != getMeasuredWidth() && this.j) {
            canvas.translate(-(this.i - getMeasuredWidth()), 0.0f);
        }
        Bitmap bitmap2 = this.a;
        if (bitmap2 != null) {
            if (bitmap2.getWidth() == this.i && bitmap2.getHeight() == getMeasuredHeight()) {
                canvas.drawBitmap(bitmap2, 0.0f, 0.0f, (Paint) null);
            } else {
                LIZ(this.i, getMeasuredHeight(), bitmap2);
                canvas.drawBitmap(bitmap2, this.h, null);
            }
        }
        canvas.restore();
    }

    public FrameItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        new Rect();
        new RectF();
        this.d = RoundCorner.NONE;
        this.e = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(780));
        this.f = new Path();
        this.g = new float[8];
        this.h = new Matrix();
    }

    public final void LIZIZ(float f, RoundCorner corner) {
        Intrinsics.checkNotNullParameter(corner, "corner");
        this.d = corner;
        int i = C1399970mQS.LIZ[corner.ordinal()];
        int i2 = 0;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        int length = this.g.length;
                        while (i2 < length) {
                            this.g[i2] = f;
                            i2++;
                        }
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                int length2 = this.g.length;
                while (i2 < length2) {
                    this.g[i2] = 0.0f;
                    i2++;
                }
                float[] fArr = this.g;
                fArr[2] = f;
                fArr[3] = f;
                fArr[4] = f;
                fArr[5] = f;
                return;
            }
            int length3 = this.g.length;
            for (int i3 = 0; i3 < length3; i3++) {
                this.g[i3] = 0.0f;
            }
            float[] fArr2 = this.g;
            fArr2[0] = f;
            fArr2[1] = f;
            fArr2[6] = f;
            fArr2[7] = f;
            return;
        }
        int length4 = this.g.length;
        while (i2 < length4) {
            this.g[i2] = 0.0f;
            i2++;
        }
    }

    public final void LIZ(int i, int i2, Bitmap inBitmap) {
        float width;
        float width2;
        Intrinsics.checkNotNullParameter(inBitmap, "inBitmap");
        this.h.reset();
        float height = 0.0f;
        if (inBitmap.getWidth() * i2 > inBitmap.getHeight() * i) {
            width = i2 / inBitmap.getHeight();
            width2 = (i - (inBitmap.getWidth() * width)) * 0.5f;
        } else {
            width = i / inBitmap.getWidth();
            height = (i2 - (inBitmap.getHeight() * width)) * 0.5f;
            width2 = 0.0f;
        }
        this.h.setScale(width, width);
        this.h.postTranslate((int) (width2 + 0.5f), (int) (height + 0.5f));
    }
}
