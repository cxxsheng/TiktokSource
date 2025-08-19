package com.ss.ugc.android.editor.track.fuctiontrack.video;

import X.C0STW;
import X.C0SU6;
import X.C0SW1;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class VideoLabelPainter {
    public static final int LJII = C0SW1.LIZ(30.0f);
    public static final int LJIIIIZZ = C0SW1.LIZ(12.0f);
    public static final int LJIIIZ = C0SW1.LIZ(24.0f);
    public static final int LJIIJ = C0SW1.LIZ(16.0f);
    public static final int LJIIJJI = C0SW1.LIZ(2.0f);
    public static final int LJIIL = C0SW1.LIZ(4.0f);
    public static final int LJIILIIL = C0SW1.LIZ(2.0f);
    public static final int LJIILJJIL = C0SW1.LIZ(1.0f);
    public static final int LJIILL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66101010");
    public final VideoItemView LIZ;
    public final Context LIZIZ;
    public final Path LIZJ;
    public final Paint LIZLLL;
    public final Paint LJ;
    public final Rect LJFF;
    public NLETrackSlot LJI;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class CornerSide {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ CornerSide[] $VALUES;
        public static final CornerSide LEFT;
        public static final CornerSide RIGHT;

        public static EnumEntries<CornerSide> getEntries() {
            return $ENTRIES;
        }

        public static CornerSide[] values() {
            return (CornerSide[]) $VALUES.clone();
        }

        static {
            CornerSide cornerSide = new CornerSide("LEFT", 0);
            LEFT = cornerSide;
            CornerSide cornerSide2 = new CornerSide("RIGHT", 1);
            RIGHT = cornerSide2;
            CornerSide[] cornerSideArr = {cornerSide, cornerSide2};
            $VALUES = cornerSideArr;
            $ENTRIES = EnumEntriesKt.enumEntries(cornerSideArr);
        }

        public static CornerSide valueOf(String str) {
            return (CornerSide) Enum.valueOf(CornerSide.class, str);
        }

        public CornerSide(String str, int i) {
        }
    }

    public VideoLabelPainter(VideoItemView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        this.LIZIZ = view.getContext();
        this.LIZJ = new Path();
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.LIZLLL = paint;
        Paint paint2 = new Paint();
        paint2.setColor(-1);
        paint2.setAntiAlias(true);
        paint2.setTextSize(C0SW1.LIZ(8.0f));
        paint2.setStyle(Paint.Style.FILL);
        this.LJ = paint2;
        Paint paint3 = new Paint();
        paint3.setAntiAlias(true);
        paint3.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#6603bac8"));
        this.LJFF = new Rect();
    }

    public final void LIZIZ(Canvas canvas, Drawable drawable, String str, float f) {
        float f2 = f;
        float f3 = LJIIJJI;
        float f4 = LJIIJ;
        float f5 = f3 + f4;
        this.LJ.setTypeface(Typeface.DEFAULT);
        float fMeasureText = this.LJ.measureText(str);
        if (!this.LIZ.h) {
            f2 = 0.0f;
        }
        LIZ(canvas, f2, f3, LJIIIZ + f2 + fMeasureText, f5, CornerSide.LEFT);
        canvas.save();
        float f6 = f2 + LJIIL;
        canvas.translate(f6, LJIILIIL + f3);
        drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        drawable.draw(canvas);
        canvas.restore();
        canvas.drawText(str, f6 + drawable.getIntrinsicWidth() + LJIILJJIL, f3 + (((f4 - this.LJ.descent()) - this.LJ.ascent()) / 2.0f), this.LJ);
    }

    public final void LIZ(Canvas canvas, float f, float f2, float f3, float f4, CornerSide cornerSide) {
        float f5;
        if (cornerSide == CornerSide.LEFT) {
            C0STW.U1.getClass();
            f5 = C0SU6.LIZJ;
        } else {
            C0STW.U1.getClass();
            f5 = -C0SU6.LIZJ;
            f3 = f;
            f = f3;
        }
        this.LIZJ.reset();
        this.LIZJ.moveTo(f, f2);
        float f6 = f3 - f5;
        this.LIZJ.lineTo(f6, f2);
        Path path = this.LIZJ;
        C0SU6 c0su6 = C0STW.U1;
        c0su6.getClass();
        float f7 = C0SU6.LIZJ;
        path.quadTo(f3, f2, f3, f2 + f7);
        Path path2 = this.LIZJ;
        c0su6.getClass();
        path2.lineTo(f3, f4 - f7);
        this.LIZJ.quadTo(f3, f4, f6, f4);
        this.LIZJ.lineTo(f, f4);
        this.LIZJ.close();
        this.LIZLLL.setColor(LJIILL);
        canvas.drawPath(this.LIZJ, this.LIZLLL);
        this.LIZJ.reset();
    }
}
