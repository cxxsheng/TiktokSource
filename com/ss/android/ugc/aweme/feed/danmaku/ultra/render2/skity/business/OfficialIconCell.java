package com.ss.android.ugc.aweme.feed.danmaku.ultra.render2.skity.business;

import X.C848720XBb;
import X.C848740XBd;
import X.InterfaceC532020Kmz;
import android.graphics.Bitmap;
import android.graphics.Rect;
import com.bytedance.skity.graphics.Canvas;
import com.bytedance.skity.graphics.Image;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes14.dex */
public final class OfficialIconCell extends C848720XBb {
    public static final /* synthetic */ KProperty<Object>[] LJIILJJIL;
    public Bitmap LJII;
    public Image LJIIIIZZ;
    public final C848740XBd LJIIIZ = C848720XBb.LJI(AFLambdaS318S0000000_20.get$arr$(357));
    public final Rect LJIIJ = new Rect();
    public final Rect LJIIJJI = new Rect();
    public Job LJIIL;
    public InterfaceC532020Kmz LJIILIIL;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(OfficialIconCell.class, "alphaPaint", "getAlphaPaint()Lcom/bytedance/skity/graphics/Paint;", 0);
        Reflection.property1(propertyReference1Impl);
        LJIILJJIL = new KProperty[]{propertyReference1Impl};
    }

    @Override // X.C848720XBb
    public final void LIZ() {
        this.LJIIL = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, null, null, new OfficialIconCell$buildCache$1(this, null), 3, null);
    }

    @Override // X.C848720XBb
    public final void LJIIIIZZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Image image = this.LJIIIIZZ;
        if (image != null) {
            canvas.drawImage(image, this.LJIIJ, this.LJIIJJI, this.LJIIIZ.getValue(this, LJIILJJIL[0]));
        }
    }

    @Override // X.C848720XBb
    public final void LJFF(int i, int i2) {
        super.LJFF(i2, i2);
        this.LJIIJJI.set(0, 0, this.LIZIZ, this.LIZJ);
    }
}
