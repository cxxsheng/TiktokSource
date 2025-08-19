package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business;

import X.C0XC3;
import X.C0XC4;
import X.InterfaceC532020Kmz;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes14.dex */
public final class OfficialIconCell extends C0XC3 {
    public static final /* synthetic */ KProperty<Object>[] LJIILIIL;
    public Bitmap LJII;
    public final C0XC4 LJIIIIZZ = C0XC3.LJI(this, AFLambdaS318S0000000_20.get$arr$(345));
    public final Rect LJIIIZ = new Rect();
    public final Rect LJIIJ = new Rect();
    public Job LJIIJJI;
    public InterfaceC532020Kmz LJIIL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(OfficialIconCell.class, "alphaPaint", "getAlphaPaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl);
        LJIILIIL = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C0XC3
    public final void LIZ() {
        this.LJIIJJI = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new OfficialIconCell$buildCache$1(this, null), 3, null);
    }

    @Override // X.C0XC3
    public final void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.LJII;
        if (bitmap != null) {
            canvas.drawBitmap(bitmap, this.LJIIIZ, this.LJIIJ, this.LJIIIIZZ.getValue(this, LJIILIIL[0]));
        }
    }

    @Override // X.C0XC3
    public final void LJFF(int i, int i2) {
        super.LJFF(i2, i2);
        this.LJIIJ.set(0, 0, this.LIZIZ, this.LIZJ);
    }
}
