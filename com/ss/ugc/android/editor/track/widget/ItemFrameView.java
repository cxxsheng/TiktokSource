package com.ss.ugc.android.editor.track.widget;

import X.C0SW1;
import X.C0SW2;
import X.C0SYK;
import X.C0XNL;
import X.C726000STb;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.ies.nle.editor_jni.NLEVideoAnimation;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.android.editor.base.theme.ThemeStore;
import com.ss.ugc.android.editor.track.MainTrackBottomRightIconType;
import defpackage.v2;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes10.dex */
public final class ItemFrameView extends View {
    public static Bitmap K;
    public static Bitmap L;
    public static Bitmap M;
    public boolean A;
    public final float B;
    public final Rect C;
    public final Paint D;
    public Bitmap E;
    public final RectF F;
    public Bitmap G;
    public boolean a;
    public MainTrackBottomRightIconType b;
    public boolean c;
    public boolean d;
    public NLETrackSlot e;
    public NLEVideoAnimation f;
    public final Paint g;
    public int h;
    public long i;
    public float j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public String f14164m;
    public final RectF n;
    public final Rect o;
    public TrackStyle p;
    public boolean q;
    public long r;
    public final Path s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f14165t;
    public Function2<? super String, ? super Integer, Bitmap> u;
    public int v;
    public final Integer w;
    public float x;
    public final RectF y;
    public boolean z;
    public static final int H = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#6677fffb");
    public static final int I = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66ff5c8e");

    /* renamed from: J, reason: collision with root package name */
    public static final int f14163J = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66fccf15");
    public static final RectF N = new RectF(C0SW1.LIZ(34.0f), C0SW1.LIZ(34.0f), C0SW1.LIZ(48.0f), C0SW1.LIZ(48.0f));

    public final Integer getCustomRound() {
        return this.w;
    }

    public final Bitmap getDragThumbMask() {
        return this.E;
    }

    public final boolean getEndDivider() {
        return this.A;
    }

    public final Function2<String, Integer, Bitmap> getFrameFetcher() {
        return this.u;
    }

    public final float getHalfDivideWidth() {
        return this.x;
    }

    public final int getRound() {
        return this.v;
    }

    public final RectF getRoundRectF() {
        return this.y;
    }

    public final boolean getStartDivider() {
        return this.z;
    }

    public final void setDragThumbMask(Bitmap bitmap) {
        this.E = bitmap;
    }

    public final void setDrawMyTransitionOverlap(boolean z) {
        postInvalidate();
    }

    public final void setDrawPreTransitionOverlap(boolean z) {
        postInvalidate();
    }

    public final void setEndDivider(boolean z) {
        this.A = z;
    }

    public final void setFrameFetcher(Function2<? super String, ? super Integer, Bitmap> function2) {
        this.u = function2;
    }

    public final void setHalfDivideWidth(float f) {
        this.x = f;
    }

    public final void setRound(int i) {
        this.v = i;
    }

    public final void setStartDivider(boolean z) {
        this.z = z;
    }

    private final void setShouldShowBottomRightIconInDrag(boolean z) {
        if (!z) {
            this.b = null;
        }
        this.a = z;
    }

    public final void setIsFooter(boolean z) {
        this.q = z;
        invalidate();
    }

    public final void setTrackStyle(TrackStyle style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.p = style;
        invalidate();
    }

    public final void LIZIZ(float f) {
        int iRoundToInt;
        if (!Float.isNaN(f)) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(f);
        } else {
            iRoundToInt = (int) f;
        }
        this.h = iRoundToInt;
        getLayoutParams().width = this.h;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, getLayoutParams());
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.ItemFrameView", "com_ss_ugc_android_editor_track_widget_ItemFrameView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:122:0x02f1 A[EDGE_INSN: B:151:0x02f1->B:122:0x02f1 BREAK  A[LOOP:1: B:103:0x029c->B:152:?], PHI: r8
      0x02f1: PHI (r8v10 android.graphics.Bitmap) = (r8v8 android.graphics.Bitmap), (r8v9 android.graphics.Bitmap), (r8v14 android.graphics.Bitmap) binds: [B:121:0x02ef, B:119:0x02eb, B:151:0x02f1] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onDraw(android.graphics.Canvas r18) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 972
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.ugc.android.editor.track.widget.ItemFrameView.onDraw(android.graphics.Canvas):void");
    }

    public final void LIZ(MainTrackBottomRightIconType mainTrackBottomRightIconType, boolean z) {
        this.b = mainTrackBottomRightIconType;
        setShouldShowBottomRightIconInDrag(z);
        invalidate();
    }

    public ItemFrameView(Context context, AttributeSet attributeSet) {
        Integer numValueOf;
        int iLIZ;
        super(context, attributeSet, 0);
        Paint paint = new Paint(1);
        this.g = paint;
        this.h = C726000STb.LIZIZ;
        Context applicationContext = C0SYK.LIZ().getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
        C0SW1.LIZJ(applicationContext);
        this.f14164m = "";
        this.n = new RectF();
        this.o = new Rect();
        this.p = TrackStyle.NONE;
        Paint paint2 = new Paint(1);
        this.s = new Path();
        Integer num = ThemeStore.LJIIJ().LJIL;
        if (num != null) {
            Intrinsics.checkNotNull(num);
            numValueOf = Integer.valueOf(C0SW2.LIZ(num.intValue()));
        } else {
            numValueOf = null;
        }
        this.w = numValueOf;
        this.y = new RectF();
        this.B = getResources().getDimension(R.dimen.__res_0x7f07050b);
        this.C = new Rect();
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setTextSize(C0SW1.LIZLLL(10.0f));
        paint3.setStrokeWidth(C0SW1.LIZ(1.0f));
        paint3.setTextAlign(Paint.Align.LEFT);
        paint3.setColor(-1);
        this.D = paint3;
        Paint paint4 = new Paint();
        Paint paint5 = new Paint();
        this.F = new RectF();
        paint4.setShader(new RadialGradient(0.0f, -C0SW1.LIZ(15.0f), C0SW1.LIZ(35.0f), ViewCompat.MEASURED_STATE_MASK, 0, Shader.TileMode.CLAMP));
        paint5.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#80FFFFFF"));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040ef1, R.attr.__res_0x7f040ef2});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            if (numValueOf != null) {
                iLIZ = numValueOf.intValue();
            } else {
                iLIZ = C0SW1.LIZ(1.0f);
            }
            this.v = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, iLIZ);
            this.x = typedArrayObtainStyledAttributes.getDimension(1, C0SW1.LIZ(1.0f));
            typedArrayObtainStyledAttributes.recycle();
        }
        paint2.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000"));
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
    }
}
