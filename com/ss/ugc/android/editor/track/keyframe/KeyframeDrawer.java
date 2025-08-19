package com.ss.ugc.android.editor.track.keyframe;

import X.C0SZH;
import X.C726000STb;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class KeyframeDrawer {
    public static boolean LJIIIZ;
    public static final Lazy<Bitmap> LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(448));
    public static final Lazy<Bitmap> LJIIJJI = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(449));
    public final C0SZH LIZ;
    public final Rect LIZIZ;
    public final Rect LIZJ;
    public final Paint LIZLLL;
    public String LJ;
    public int LJFF;
    public int LJI;
    public long LJII;
    public Function0<Integer> LJIIIIZZ;

    public KeyframeDrawer(C0SZH frameView) {
        Intrinsics.checkNotNullParameter(frameView, "frameView");
        this.LIZ = frameView;
        this.LIZIZ = new Rect();
        this.LIZJ = new Rect();
        this.LIZLLL = new Paint(1);
        this.LJ = "";
        this.LJII = -1L;
        this.LJIIIIZZ = AFLambdaS315S0000000_17.get$arr$(450);
    }

    public static long LIZIZ(NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2) {
        long j = 1000;
        return (nLETrackSlot.LJIIJJI() / j) + (nLETrackSlot2.LJIIJJI() / j);
    }

    public final void LIZ(Bitmap bitmap, Canvas canvas, NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2, float f) {
        this.LIZJ.set(0, 0, bitmap.getWidth(), bitmap.getHeight());
        int iLIZIZ = (int) (((LIZIZ(nLETrackSlot2, nLETrackSlot) - (nLETrackSlot.LJIIJJI() / 1000)) * C726000STb.LIZIZ()) - this.LJI);
        int itemHeight = (int) (this.LIZ.getItemHeight() / 2.0f);
        this.LIZIZ.set(iLIZIZ - (this.LIZJ.width() / 2), itemHeight - (this.LIZJ.height() / 2), iLIZIZ + (this.LIZJ.width() / 2), itemHeight + (this.LIZJ.height() / 2));
        Rect rect = this.LIZJ;
        Rect rect2 = this.LIZIZ;
        Intrinsics.checkNotNullParameter(rect2, "<this>");
        if (f > 0.0f && f != 1.0f) {
            float f2 = f - 1;
            float fWidth = rect2.width() * f2;
            float fHeight = rect2.height() * f2;
            float f3 = 2;
            float f4 = rect2.left - (fWidth / f3);
            float f5 = rect2.top - (fHeight / f3);
            rect2 = new Rect((int) f4, (int) f5, (int) (f4 + (rect2.width() * f)), (int) (f5 + (f * rect2.height())));
        }
        canvas.drawBitmap(bitmap, rect, rect2, this.LIZLLL);
    }
}
