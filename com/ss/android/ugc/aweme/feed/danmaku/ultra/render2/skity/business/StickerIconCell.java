package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business;

import X.C0XBT;
import X.C848720XBb;
import X.C848740XBd;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Image;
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
public final class StickerIconCell extends C848720XBb {
    public static final /* synthetic */ KProperty<Object>[] LJIILJJIL;
    public C0XBT LJII;
    public Job LJIIIIZZ;
    public Bitmap LJIIIZ;
    public Image LJIIJ;
    public final Rect LJIIJJI = new Rect();
    public final Rect LJIIL = new Rect();
    public final C848740XBd LJIILIIL = C848720XBb.LJI(AFLambdaS318S0000000_20.get$arr$(358));

    @Override // X.C848720XBb
    public final void LJII() {
        Job job = this.LJIIIIZZ;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.LJIIIIZZ = null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(StickerIconCell.class, "alphaPaint", "getAlphaPaint()Lcom/bytedance/skity/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl);
        LJIILJJIL = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C848720XBb
    public final void LIZ() {
        this.LJIIIIZZ = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new StickerIconCell$buildCache$1(this, null), 3, null);
    }

    @Override // X.C848720XBb
    public final void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Image image = this.LJIIJ;
        if (image == null) {
            return;
        }
        canvas.drawImage(image, this.LJIIJJI, this.LJIIL, this.LJIILIIL.getValue(this, LJIILJJIL[0]));
    }

    @Override // X.C848720XBb
    public final void LJFF(int i, int i2) {
        float fLIZIZ;
        C0XBT c0xbt = this.LJII;
        if (c0xbt != null) {
            fLIZIZ = c0xbt.LIZIZ();
        } else {
            fLIZIZ = 1.0f;
        }
        super.LJFF((int) (fLIZIZ * i2), i2);
        this.LJIIL.set(0, 0, this.LIZIZ, this.LIZJ);
    }
}
