package com.bytedance.kmp.image.painter;

import X.C0FB8;
import X.C0FD9;
import X.C385960Exz;
import X.C387000Ezf;
import X.C388910F6o;
import X.C389420F8n;
import X.InterfaceC2386311IMw;
import X.InterfaceC372460EcD;
import X.InterfaceC388360F4l;
import android.graphics.ColorFilter;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import androidx.compose.runtime.ParcelableSnapshotMutableState;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes54.dex */
public final class DrawablePainter extends Painter implements InterfaceC2386311IMw {
    public final Drawable f;
    public final ParcelableSnapshotMutableState g;
    public final ParcelableSnapshotMutableState h;
    public final Lazy i;

    @Override // X.InterfaceC2386311IMw
    public final void LIZJ() {
        LIZIZ();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.graphics.painter.Painter
    public final long LJII() {
        return ((C387000Ezf) this.h.getValue()).LIZ;
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZIZ() {
        Object obj = this.f;
        if (obj instanceof Animatable) {
            ((Animatable) obj).stop();
        }
        this.f.setVisible(false, false);
        this.f.setCallback(null);
    }

    @Override // X.InterfaceC2386311IMw
    public final void LIZLLL() {
        this.f.setCallback((Drawable.Callback) this.i.getValue());
        this.f.setVisible(true, true);
        Object obj = this.f;
        if (obj instanceof Animatable) {
            ((Animatable) obj).start();
        }
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean LJ(C0FD9 c0fd9) {
        ColorFilter colorFilter;
        Drawable drawable = this.f;
        if (c0fd9 != null) {
            colorFilter = c0fd9.LIZ;
        } else {
            colorFilter = null;
        }
        drawable.setColorFilter(colorFilter);
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean LIZ(float f) {
        this.f.setAlpha(RangesKt___RangesKt.coerceIn(MathKt__MathJVMKt.roundToInt(f * 255), 0, 255));
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void LJFF(LayoutDirection layoutDirection) {
        Intrinsics.checkNotNullParameter(layoutDirection, "layoutDirection");
        Drawable drawable = this.f;
        int i = C389420F8n.LIZ[layoutDirection.ordinal()];
        int i2 = 1;
        if (i != 1) {
            if (i != 2) {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            i2 = 0;
        }
        drawable.setLayoutDirection(i2);
    }

    public DrawablePainter(Drawable drawable) {
        Intrinsics.checkNotNullParameter(drawable, "drawable");
        this.f = drawable;
        C388910F6o.LJIILIIL();
        this.g = C388910F6o.LJ(0, C385960Exz.LIZ);
        C387000Ezf c387000Ezf = new C387000Ezf(DrawablePainterKt.LIZ(drawable));
        C388910F6o.LJIILIIL();
        this.h = C388910F6o.LJ(c387000Ezf, C385960Exz.LIZ);
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8(this, 78));
        if (drawable.getIntrinsicWidth() >= 0 && drawable.getIntrinsicHeight() >= 0) {
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.compose.ui.graphics.painter.Painter
    public final void LJIIIIZZ(InterfaceC388360F4l interfaceC388360F4l) {
        Intrinsics.checkNotNullParameter(interfaceC388360F4l, "<this>");
        InterfaceC372460EcD canvas = interfaceC388360F4l.LJJIJ().getCanvas();
        ((Number) this.g.getValue()).intValue();
        this.f.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZLLL(interfaceC388360F4l.LIZIZ())), MathKt__MathJVMKt.roundToInt(C387000Ezf.LIZIZ(interfaceC388360F4l.LIZIZ())));
        try {
            canvas.save();
            this.f.draw(C0FB8.LIZ(canvas));
        } finally {
            canvas.restore();
        }
    }
}
