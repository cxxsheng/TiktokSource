package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.normal.business;

import X.C0XBT;
import X.C0XC3;
import X.C0XC4;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes14.dex */
public final class StickerIconCell extends C0XC3 {
    public static final /* synthetic */ KProperty<Object>[] LJIILIIL;
    public C0XBT LJII;
    public Job LJIIIIZZ;
    public Bitmap LJIIIZ;
    public final Rect LJIIJ = new Rect();
    public final Rect LJIIJJI = new Rect();
    public final C0XC4 LJIIL = C0XC3.LJI(this, AFLambdaS318S0000000_20.get$arr$(346));

    @Override // X.C0XC3
    public final void LJII() {
        Job job = this.LJIIIIZZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.LJIIIIZZ = null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerIconCell.class, "alphaPaint", "getAlphaPaint()Landroid/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl);
        LJIILIIL = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C0XC3
    public final void LIZ() {
        this.LJIIIIZZ = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new StickerIconCell$buildCache$1(this, null), 3, null);
    }

    @Override // X.C0XC3
    public final void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Bitmap bitmap = this.LJIIIZ;
        if (bitmap == null) {
            return;
        }
        canvas.drawBitmap(bitmap, this.LJIIJ, this.LJIIJJI, this.LJIIL.getValue(this, LJIILIIL[0]));
    }

    @Override // X.C0XC3
    public final void LJFF(int i, int i2) {
        float fLIZIZ;
        C0XBT c0xbt = this.LJII;
        if (c0xbt != null) {
            fLIZIZ = c0xbt.LIZIZ();
        } else {
            fLIZIZ = 1.0f;
        }
        super.LJFF((int) (fLIZIZ * i2), i2);
        this.LJIIJJI.set(0, 0, this.LIZIZ, this.LIZJ);
    }
}
