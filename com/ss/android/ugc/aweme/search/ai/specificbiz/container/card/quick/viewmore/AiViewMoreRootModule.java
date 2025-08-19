package com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.viewmore;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.BaseAiCardModule;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.viewmore.presenter.AiViewMoreActionPresenter;
import com.ss.android.ugc.aweme.search.ai.specificbiz.container.card.quick.viewmore.presenter.AiViewMoreMobPresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public final class AiViewMoreRootModule extends BaseAiCardModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "AiViewMoreRootModule";
    }

    public AiViewMoreRootModule() {
        super(0, 3);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        qGroupPresenter2.add(new AiViewMoreActionPresenter());
        qGroupPresenter2.add(new AiViewMoreMobPresenter());
        return qGroupPresenter2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2ede, viewGroup, false);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4pc_res_0x7f0ac713);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            final int[] iArr = {GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061821), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f061820)};
            final int[] iArr2 = {GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06181f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(context.getResources(), R.color.__res_0x7f06181e)};
            final float fRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.75d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            float f = 8;
            final float[] fArr = {MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))};
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundDrawable(new Drawable(iArr, iArr2, fRoundToInt, fArr) { // from class: X.049C
                public final int[] LIZ;
                public final int[] LIZIZ;
                public final float LIZJ;
                public final float[] LIZLLL;
                public final int LJ;
                public final int LJFF;
                public final RectF LJI;
                public final RectF LJII;
                public final Path LJIIIIZZ;
                public final Paint LJIIIZ;
                public final Paint LJIIJ;

                @Override // android.graphics.drawable.Drawable
                public final int getOpacity() {
                    return -2;
                }

                @Override // android.graphics.drawable.Drawable
                public final void setColorFilter(ColorFilter colorFilter) {
                }

                @Override // android.graphics.drawable.Drawable
                public final int getIntrinsicHeight() {
                    return (int) this.LJI.height();
                }

                @Override // android.graphics.drawable.Drawable
                public final int getIntrinsicWidth() {
                    return (int) this.LJI.width();
                }

                @Override // android.graphics.drawable.Drawable
                public final void setAlpha(int i) {
                    this.LJIIIZ.setAlpha(i);
                    this.LJIIJ.setAlpha(i);
                }

                @Override // android.graphics.drawable.Drawable
                public final void onBoundsChange(Rect bounds) {
                    Intrinsics.checkNotNullParameter(bounds, "bounds");
                    super.onBoundsChange(bounds);
                    this.LJI.set(bounds);
                    this.LJIIIZ.setShader(LIZ(this.LJFF, this.LIZIZ));
                    this.LJIIJ.setShader(LIZ(this.LJ, this.LIZ));
                }

                @Override // android.graphics.drawable.Drawable
                public final void draw(Canvas canvas) {
                    Intrinsics.checkNotNullParameter(canvas, "canvas");
                    float f2 = this.LIZJ / 2.0f;
                    this.LJII.set(f2, f2, this.LJI.width() - f2, this.LJI.height() - f2);
                    this.LJIIIIZZ.reset();
                    this.LJIIIIZZ.addRoundRect(this.LJII, this.LIZLLL, Path.Direction.CCW);
                    canvas.drawPath(this.LJIIIIZZ, this.LJIIJ);
                    float f3 = this.LIZJ;
                    float f4 = f3 / 2.0f;
                    this.LJII.set(f3, f3, this.LJI.width() - this.LIZJ, this.LJI.height() - this.LIZJ);
                    this.LJIIIIZZ.reset();
                    int length = this.LIZLLL.length;
                    float[] fArr2 = new float[length];
                    for (int i = 0; i < length; i++) {
                        fArr2[i] = this.LIZLLL[i] - f4;
                    }
                    this.LJIIIIZZ.addRoundRect(this.LJII, fArr2, Path.Direction.CCW);
                    canvas.drawPath(this.LJIIIIZZ, this.LJIIIZ);
                }

                public final LinearGradient LIZ(int i, int[] iArr3) {
                    float fHeight;
                    float fHeight2;
                    float fWidth = this.LJI.width();
                    float f2 = 0.0f;
                    if (i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                fHeight2 = 0.0f;
                                fHeight = 0.0f;
                            } else {
                                fHeight2 = this.LJI.height();
                                fHeight = 0.0f;
                            }
                        } else {
                            fHeight = this.LJI.height();
                            fHeight2 = 0.0f;
                        }
                        f2 = fWidth;
                    } else {
                        fHeight = this.LJI.height();
                        fHeight2 = 0.0f;
                    }
                    return new LinearGradient(0.0f, fHeight2, f2, fHeight, iArr3, (float[]) null, Shader.TileMode.CLAMP);
                }

                {
                    Intrinsics.checkNotNullParameter(iArr, "borderColors");
                    Intrinsics.checkNotNullParameter(iArr2, "bgColors");
                    Intrinsics.checkNotNullParameter(fArr, "radii");
                    this.LIZ = iArr;
                    this.LIZIZ = iArr2;
                    this.LIZJ = fRoundToInt;
                    this.LIZLLL = fArr;
                    this.LJ = 1;
                    this.LJFF = 1;
                    this.LJI = new RectF();
                    this.LJII = new RectF();
                    this.LJIIIIZZ = new Path();
                    Paint paint = new Paint(5);
                    paint.setStyle(Paint.Style.FILL);
                    this.LJIIIZ = paint;
                    Paint paint2 = new Paint(5);
                    paint2.setStyle(Paint.Style.STROKE);
                    this.LJIIJ = paint2;
                    paint2.setStrokeWidth(fRoundToInt);
                    paint.setStrokeWidth(fRoundToInt);
                    paint.setShader(LIZ(1, iArr2));
                    paint2.setShader(LIZ(1, iArr));
                }
            });
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "apply(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
