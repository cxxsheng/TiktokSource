package com.ss.ugc.android.editor.track.widget;

import X.C0SO6;
import X.C0SW1;
import X.C0XNL;
import X.C721270SAw;
import X.C726000STb;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.ugc.android.editor.core.settings.SettingsKey;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes10.dex */
public final class TrackFlexibleRuler extends View {
    public final List<Float> a;
    public final float b;
    public final int c;
    public final int d;
    public final Paint e;
    public EditScroller f;
    public final float g;
    public float h;
    public float i;
    public float j;
    public int k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public int f14175m;
    public float n;
    public final int o;
    public int p;
    public long q;
    public String r;
    public boolean s;

    public final long getDurationTime() {
        return this.q;
    }

    public final String getExceedLimitTextHint() {
        return this.r;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ViewParent parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.ss.ugc.android.editor.track.widget.EditScroller");
        EditScroller editScroller = (EditScroller) parent;
        this.f = editScroller;
        if (editScroller != null) {
            editScroller.setScrollChangeListener(new ALambdaS954S0100000_17(this, 187));
        }
    }

    public final void setExceedLimitTextHint(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.r = str;
    }

    private final void setDurationWidth(int i) {
        if (this.p != i && i > 0) {
            this.p = i;
            LIZJ(false);
        }
    }

    public static int LIZIZ(Integer num) {
        if (num != null) {
            num.intValue();
            Integer numValueOf = Integer.valueOf((num.intValue() / 1000) / 60);
            if (numValueOf.intValue() > 0) {
                return numValueOf.intValue();
            }
            return 15;
        }
        return 15;
    }

    public final void setDurationTime(long j) {
        if (this.q != j && j > 0) {
            this.q = j;
            LIZJ(true);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.u.a.ed.tr.w.TrackFlexibleRuler", "com_ss_ugc_android_editor_track_widget_TrackFlexibleRuler_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZJ(boolean z) {
        HashMap<String, Object> map = C0SO6.LIZ;
        if (((Boolean) C0SO6.LIZ(SettingsKey.DOUYIN_EDIT_MODE, Boolean.FALSE)).booleanValue() && z && this.q > this.o) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("超出");
            sb.append(LIZIZ(Integer.valueOf(this.o)));
            sb.append("分钟的视频将被裁减");
            this.l = this.e.measureText(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("limitTextHintWidth=");
            sb2.append(this.l);
            C721270SAw.LIZIZ("TrackRuler", StringBuilderCache.release(sb2));
        }
        Iterator<Float> it = this.a.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            float fFloatValue = it.next().floatValue();
            float f = this.p / ((this.q / fFloatValue) / 1000);
            this.i = f;
            if (f > this.c) {
                this.h = fFloatValue;
                break;
            }
        }
        requestLayout();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        int scrollX;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (this.p > 0 && this.q > 0 && this.i >= this.c) {
            int i = this.d / 2;
            EditScroller editScroller = this.f;
            int i2 = 0;
            if (editScroller != null) {
                scrollX = editScroller.getScrollX();
            } else {
                scrollX = 0;
            }
            int i3 = (int) (scrollX + (this.d * 1.5d));
            this.f14175m = i3;
            int i4 = this.p + i;
            if (i3 >= i4) {
                i3 = i4;
            }
            this.f14175m = i3;
            if (scrollX > i) {
                i2 = (int) ((scrollX - i) / this.i);
            }
            this.k = i2;
            this.j = i + (i2 * this.i);
            while (true) {
                float f = this.j;
                if (f < this.f14175m) {
                    int i5 = this.k;
                    int i6 = (int) (i5 * this.h);
                    if (i5 % 2 == 0) {
                        if (i6 * 1000 <= this.o) {
                            LIZ(canvas, i5, f);
                            this.j += this.i;
                        } else {
                            LIZ(canvas, i5, f);
                            this.j += this.i + this.l;
                            if (!this.s) {
                                this.s = true;
                            }
                        }
                    } else {
                        canvas.drawCircle(f, this.n, this.b, this.e);
                        this.j += this.i;
                    }
                    this.k++;
                } else {
                    return;
                }
            }
        }
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        setDurationWidth((int) (this.q * C726000STb.LIZIZ()));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMeasure::durationWidth = ");
        sb.append(this.p);
        C721270SAw.LIZIZ("TrackRuler", StringBuilderCache.release(sb));
        setMeasuredDimension(this.p + ((this.d / 2) * 2), View.MeasureSpec.getSize(i2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrackFlexibleRuler(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        List<Float> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf(0.033334f), Float.valueOf(0.05f), Float.valueOf(0.083334f), Float.valueOf(0.166667f), Float.valueOf(0.25f), Float.valueOf(0.5f), Float.valueOf(1.0f), Float.valueOf(1.5f), Float.valueOf(2.5f), Float.valueOf(5.0f), Float.valueOf(10.0f), Float.valueOf(15.0f), Float.valueOf(30.0f), Float.valueOf(60.0f), Float.valueOf(90.0f), Float.valueOf(150.0f), Float.valueOf(300.0f), Float.valueOf(600.0f), Float.valueOf(900.0f)});
        this.a = listListOf;
        this.b = C0SW1.LIZ(1.0f);
        float fLIZ = C0SW1.LIZ(9.0f);
        this.c = C726000STb.LIZIZ / 2;
        this.d = C0SW1.LIZJ(context);
        Paint paint = new Paint(1);
        this.e = paint;
        this.h = ((Number) CollectionsKt___CollectionsKt.first((List) listListOf)).floatValue();
        HashMap<String, Object> map = C0SO6.LIZ;
        this.o = ((Number) C0SO6.LIZ(SettingsKey.MAX_EDIT_VIDEO_LIMIT_TIME_MILLIS, Integer.valueOf(UserPublishActiveness.INVALID_VALUE))).intValue();
        this.r = "";
        paint.setColor(-1);
        paint.setTextSize(fLIZ);
        paint.setAlpha(128);
        this.g = (paint.ascent() + paint.descent()) / 2;
    }

    public final void LIZ(Canvas canvas, int i, float f) {
        String strValueOf;
        String strValueOf2;
        String strRelease;
        float f2 = i * this.h;
        int i2 = (int) f2;
        int iRoundToInt = MathKt__MathJVMKt.roundToInt((f2 - i2) / 0.033333335f);
        if (iRoundToInt == 0) {
            HashMap<String, Object> map = C0SO6.LIZ;
            if (((Boolean) C0SO6.LIZ(SettingsKey.DOUYIN_EDIT_MODE, Boolean.FALSE)).booleanValue() && i2 > this.o / 1000) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("超出");
                sb.append(LIZIZ(Integer.valueOf(this.o)));
                sb.append("分钟的视频将被裁减");
                strRelease = StringBuilderCache.release(sb);
            } else {
                int i3 = i2 / 60;
                int i4 = i2 % 60;
                if (i3 < 10) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('0');
                    sb2.append(i3);
                    strValueOf = StringBuilderCache.release(sb2);
                } else {
                    strValueOf = String.valueOf(i3);
                }
                if (i4 < 10) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('0');
                    sb3.append(i4);
                    strValueOf2 = StringBuilderCache.release(sb3);
                } else {
                    strValueOf2 = String.valueOf(i4);
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(strValueOf);
                sb4.append(':');
                sb4.append(strValueOf2);
                strRelease = StringBuilderCache.release(sb4);
            }
            if (i2 * 1000 <= this.o) {
                if (canvas != null) {
                    canvas.drawText(strRelease, f - (this.e.measureText(strRelease) / 2), this.n - this.g, this.e);
                    return;
                }
                return;
            } else {
                if (canvas == null) {
                    return;
                }
                canvas.drawText(strRelease, f, this.n - this.g, this.e);
                return;
            }
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(iRoundToInt);
        sb5.append('f');
        String strRelease2 = StringBuilderCache.release(sb5);
        if (canvas == null) {
            return;
        }
        canvas.drawText(strRelease2, f - (this.e.measureText(strRelease2) / 2), this.n - this.g, this.e);
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.n = i2 / 2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSizeChanged::viewCenterY = ");
        sb.append(this.n);
        C721270SAw.LIZIZ("TrackRuler", StringBuilderCache.release(sb));
    }
}
