package com.lynx.skity;

import X.C2349191Gqo;
import X.C2353731Gy8;
import android.graphics.Paint;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.animax.util.AnimaX;
import com.lynx.animax.util.AnimaXLog;
import com.lynx.skity.SkityPaint;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes48.dex */
public class SkityPaint {
    public static boolean LIZIZ;
    public long LIZ;

    private native void nativeClearColorFilter(long j);

    private native long nativeCreatePaint();

    public static native void nativeDestroyPaint(long j);

    private native void nativeGetFontMetrics(long j, Paint.FontMetrics fontMetrics);

    private native float nativeMeasureText(long j, String str);

    private native void nativeReset(long j);

    private native void nativeSetAdjustStroke(long j, boolean z);

    private native void nativeSetAlpha(long j, int i);

    private native void nativeSetAntiAlias(long j, boolean z);

    private native void nativeSetColor(long j, int i);

    private native void nativeSetColorFilter(long j, int i, int i2);

    private native void nativeSetDefaultTypeface(long j);

    private native void nativeSetFillColor(long j, int i);

    private native void nativeSetShader(long j, long j2);

    private native void nativeSetStrokeColor(long j, int i);

    private native void nativeSetStrokeJoin(long j, int i);

    private native void nativeSetStrokeWidth(long j, float f);

    private native void nativeSetStyle(long j, int i);

    private native void nativeSetTextSize(long j, float f);

    private native void nativeSetXfermode(long j, int i);

    public SkityPaint() {
        boolean z;
        if (!LIZIZ) {
            if (C2349191Gqo.LIZ == null) {
                synchronized (C2349191Gqo.class) {
                    if (C2349191Gqo.LIZ == null) {
                        C2349191Gqo.LIZ = new C2349191Gqo();
                    }
                }
            }
            C2349191Gqo.LIZ.getClass();
            AnimaX animaXLIZJ = AnimaX.LIZJ();
            if (animaXLIZJ.LIZ && animaXLIZJ.LIZLLL) {
                z = true;
            } else {
                z = false;
            }
            LIZIZ = z;
        }
        if (LIZIZ) {
            if (this.LIZ == 0) {
                this.LIZ = nativeCreatePaint();
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[Skity]");
                sb.append("SkityPaint");
                AnimaXLog.LIZ(StringBuilderCache.release(sb), "SkityPaint has already init");
            }
        }
        final long j = this.LIZ;
        new C2353731Gy8(this, new Runnable(j) { // from class: X.1Gqk
            public CallbackRunnable _d_p;
            public long a;

            @Override // java.lang.Runnable
            public final void run() {
                long j2 = this.a;
                if (j2 == 0) {
                    return;
                }
                SkityPaint.nativeDestroyPaint(j2);
                this.a = 0L;
            }

            {
                this.a = j;
            }
        }, false);
    }
}
