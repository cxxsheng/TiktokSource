package com.ss.android.ugc.aweme.editSticker.text.template;

import X.C0S4R;
import X.C733290Siq;
import X.C734710Sl8;
import X.C734720Sl9;
import X.C734750SlC;
import X.C737430SpW;
import Y.AComparatorS70S0000000_17;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.utils.UIUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class TextTemplateStickerDrawHandler {
    public final Context LIZ;
    public TextTemplateStickerModel LIZIZ;
    public final C733290Siq LIZJ;
    public final C734710Sl8 LIZLLL;
    public final float LJ;
    public final float LJFF;
    public float LJI;
    public final float LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public boolean LJIIZILJ;
    public final Rect LJIJ;
    public final Rect LJIJI;
    public final RectF LJIJJ;
    public final Rect LJIJJLI;
    public final Rect LJIL;
    public final RectF LJJ;
    public final Rect LJJI;
    public final Rect LJJIFFI;
    public final RectF LJJII;
    public final Rect LJJIII;
    public final Rect LJJIIJ;
    public final RectF LJJIIJZLJL;
    public final Lazy LJJIIZ;
    public final Lazy LJJIIZI;
    public final Lazy LJJIJ;
    public final Lazy LJJIJIIJI;
    public String LJJIJIIJIL;
    public final Rect LJJIJIL;
    public final Lazy LJJIJL;
    public final Lazy LJJIJLIJ;
    public final ArrayList<RectF> LJJIL;

    public final Paint LIZLLL() {
        return (Paint) this.LJJIJ.getValue();
    }

    public final Paint LJI() {
        return (Paint) this.LJJIIZ.getValue();
    }

    public final RectF LJII() {
        return (RectF) this.LJJIJLIJ.getValue();
    }

    public final Pair<Float, Float> LJ() {
        int i = BaseSticker.H;
        float f = 2;
        return TuplesKt.to(Float.valueOf(BaseSticker.I + (this.LJII * f)), Float.valueOf(BaseSticker.I + (this.LJII * f)));
    }

    public final void LJIIJJI(TextTemplateStickerModel model) {
        boolean z;
        Pair pair;
        C734710Sl8 c734710Sl8;
        Intrinsics.checkNotNullParameter(model, "model");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[TextTemplateStickerDrawHandler:updateHelpBox] ");
        sb.append(model.getCenterX());
        sb.append(", ");
        sb.append(model.getCenterY());
        sb.append(", ");
        sb.append(model.getWidth());
        sb.append(", ");
        sb.append(model.getHeight());
        sb.append(", ");
        sb.append(model.getScale());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[TextTemplateStickerDrawHandler:updateHelpBox] before ");
        sb2.append(LJII());
        C737430SpW.LIZ(StringBuilderCache.release(sb2));
        float scale = model.getScale();
        if (Intrinsics.areEqual(model.getNeedExtraBoundingBoxPadding(), Boolean.TRUE) && !LJII().isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        RectF rectFLJFF = LJFF(model, scale, z);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("[TextTemplateStickerDrawHandler:updateHelpBox] after ");
        sb3.append(rectFLJFF);
        C737430SpW.LIZ(StringBuilderCache.release(sb3));
        LJII().set(rectFLJFF);
        LJI().setStrokeWidth(BaseSticker.f14093J);
        ((Paint) this.LJJIIZI.getValue()).setStrokeWidth(BaseSticker.f14093J);
        LIZLLL().setStrokeWidth(BaseSticker.f14093J);
        ((Paint) this.LJJIJIIJI.getValue()).setStrokeWidth(BaseSticker.f14093J);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("StickerHelpBoxView, transformRect: ");
        sb4.append(LJII());
        C737430SpW.LIZ(StringBuilderCache.release(sb4));
        PointF pointFLJIIIZ = LJIIIZ(LJII().left, LJII().top, -this.LIZIZ.getRotation(), LJII().centerX(), LJII().centerY());
        float f = 2;
        float f2 = BaseSticker.I / f;
        Rect rect = this.LJIJ;
        float f3 = pointFLJIIIZ.x;
        float f4 = pointFLJIIIZ.y;
        rect.set((int) (f3 - f2), (int) (f4 - f2), (int) (f3 + f2), (int) (f4 + f2));
        LJIIJ(this.LJIJ, this.LJIJJ);
        PointF pointFLJIIIZ2 = LJIIIZ(LJII().right, LJII().top, -this.LIZIZ.getRotation(), LJII().centerX(), LJII().centerY());
        float f5 = BaseSticker.I / f;
        Rect rect2 = this.LJIJJLI;
        float f6 = pointFLJIIIZ2.x;
        float f7 = pointFLJIIIZ2.y;
        rect2.set((int) (f6 - f5), (int) (f7 - f5), (int) (f6 + f5), (int) (f7 + f5));
        LJIIJ(this.LJIJJLI, this.LJJ);
        PointF pointFLJIIIZ3 = LJIIIZ(LJII().left, LJII().bottom, -this.LIZIZ.getRotation(), LJII().centerX(), LJII().centerY());
        float f8 = BaseSticker.I / f;
        Rect rect3 = this.LJJIII;
        float f9 = pointFLJIIIZ3.x;
        float f10 = pointFLJIIIZ3.y;
        rect3.set((int) (f9 - f8), (int) (f10 - f8), (int) (f9 + f8), (int) (f10 + f8));
        LJIIJ(this.LJJIII, this.LJJIIJZLJL);
        PointF pointFLJIIIZ4 = LJIIIZ(LJII().right, LJII().bottom, -this.LIZIZ.getRotation(), LJII().centerX(), LJII().centerY());
        float f11 = BaseSticker.I / f;
        Rect rect4 = this.LJJI;
        float f12 = pointFLJIIIZ4.x;
        float f13 = pointFLJIIIZ4.y;
        rect4.set((int) (f12 - f11), (int) (f13 - f11), (int) (f12 + f11), (int) (f13 + f11));
        LJIIJ(this.LJJI, this.LJJII);
        List<TextContent> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(model.getTextList(), new AComparatorS70S0000000_17(3));
        this.LJJIL.clear();
        float f14 = 0.0f;
        if (C0S4R.LIZ() && (c734710Sl8 = this.LIZLLL) != null) {
            Float fValueOf = Float.valueOf(c734710Sl8.LJ());
            C734720Sl9 c734720Sl9 = this.LIZLLL.LIZIZ;
            if (c734720Sl9 != null) {
                float f15 = c734720Sl9.LIZIZ;
                float f16 = c734720Sl9.LIZLLL;
                if (f15 != f16) {
                    f14 = (f15 - f16) / 2.0f;
                }
            }
            pair = TuplesKt.to(fValueOf, Float.valueOf(f14));
        } else {
            pair = TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(0.0f));
        }
        float fFloatValue = ((Number) pair.getFirst()).floatValue();
        float fFloatValue2 = ((Number) pair.getSecond()).floatValue();
        for (TextContent textContent : listSortedWith) {
            RectF rectF = new RectF(((model.getCenterX() + fFloatValue) - (((model.getWidth() / f) - textContent.getMarginLeft()) * model.getScale())) - TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), ((model.getCenterY() + fFloatValue2) - (((model.getHeight() / f) - textContent.getMarginTop()) * model.getScale())) - TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), ((model.getCenterX() + fFloatValue) - ((((model.getWidth() / f) - textContent.getMarginLeft()) - textContent.getWidth()) * model.getScale())) + TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()), ((model.getCenterY() + fFloatValue2) - ((((model.getHeight() / f) - textContent.getMarginTop()) - textContent.getHeight()) * model.getScale())) + TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            if (rectF.width() < TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) {
                rectF.inset(-UIUtils.dip2Px(30.0f), -UIUtils.dip2Px(30.0f));
            }
            this.LJJIL.add(rectF);
        }
    }

    public final void LJIIJ(Rect rect, RectF rectF) {
        float f = rect.left;
        float f2 = this.LJII;
        rectF.set(f - f2, rect.top - f2, rect.right + f2, rect.bottom + f2);
    }

    public static Bitmap LJIIIIZZ(Bitmap source, float f) {
        Intrinsics.checkNotNullParameter(source, "source");
        Matrix matrix = new Matrix();
        matrix.postRotate(f);
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(source, 0, 0, source.getWidth(), source.getHeight(), matrix, true);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public final void LIZ(Canvas canvas, TextTemplateStickerModel textTemplateStickerModel) {
        canvas.save();
        PointF pointFLJIIIZ = LJIIIZ(LJII().left, LJII().top, -textTemplateStickerModel.getRotation(), LJII().centerX(), LJII().centerY());
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.LIZ.getResources(), R.drawable.__res_0x7f085c92);
        Intrinsics.checkNotNull(bitmapDecodeResource);
        Bitmap bitmapLJIIIIZZ = LJIIIIZZ(bitmapDecodeResource, -textTemplateStickerModel.getRotation());
        float f = BaseSticker.I / 2;
        float width = (bitmapLJIIIIZZ.getWidth() / bitmapDecodeResource.getWidth()) * f;
        Rect rect = this.LJIJ;
        float f2 = pointFLJIIIZ.x;
        float f3 = pointFLJIIIZ.y;
        rect.set((int) (f2 - f), (int) (f3 - f), (int) (f2 + f), (int) (f3 + f));
        Rect rect2 = this.LJIJI;
        float f4 = pointFLJIIIZ.x;
        float f5 = pointFLJIIIZ.y;
        rect2.set((int) (f4 - width), (int) (f5 - width), (int) (f4 + width), (int) (f5 + width));
        canvas.drawBitmap(bitmapLJIIIIZZ, (Rect) null, this.LJIJI, LJI());
        LJIIJ(this.LJIJ, this.LJIJJ);
        if (C734750SlC.LIZ) {
            LIZLLL().setColor(-65536);
            canvas.drawRect(this.LJIJJ, LIZLLL());
        }
        canvas.restore();
    }

    public final void LIZIZ(Canvas canvas, TextTemplateStickerModel textTemplateStickerModel) {
        canvas.save();
        PointF pointFLJIIIZ = LJIIIZ(LJII().right, LJII().top, -textTemplateStickerModel.getRotation(), LJII().centerX(), LJII().centerY());
        Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(this.LIZ.getResources(), R.drawable.__res_0x7f085c93);
        Intrinsics.checkNotNull(bitmapDecodeResource);
        Bitmap bitmapLJIIIIZZ = LJIIIIZZ(bitmapDecodeResource, -textTemplateStickerModel.getRotation());
        float f = BaseSticker.I / 2;
        float width = (bitmapLJIIIIZZ.getWidth() / bitmapDecodeResource.getWidth()) * f;
        Rect rect = this.LJIJJLI;
        float f2 = pointFLJIIIZ.x;
        float f3 = pointFLJIIIZ.y;
        rect.set((int) (f2 - f), (int) (f3 - f), (int) (f2 + f), (int) (f3 + f));
        Rect rect2 = this.LJIL;
        float f4 = pointFLJIIIZ.x;
        float f5 = pointFLJIIIZ.y;
        rect2.set((int) (f4 - width), (int) (f5 - width), (int) (f4 + width), (int) (f5 + width));
        canvas.drawBitmap(bitmapLJIIIIZZ, (Rect) null, this.LJIL, LJI());
        LJIIJ(this.LJIJJLI, this.LJJ);
        if (C734750SlC.LIZ) {
            LIZLLL().setColor(-65536);
            canvas.drawRect(this.LJJ, LIZLLL());
        }
        canvas.restore();
    }

    public final void LIZJ(Canvas canvas, TextTemplateStickerModel textTemplateStickerModel) {
        if (this.LJJIL.size() < 2) {
            return;
        }
        canvas.save();
        canvas.rotate(-textTemplateStickerModel.getRotation(), LJII().centerX(), LJII().centerY());
        if (textTemplateStickerModel.isUseNewTextTemplate()) {
            Iterator<RectF> it = this.LJJIL.iterator();
            while (it.hasNext()) {
                RectF next = it.next();
                float f = this.LJ;
                canvas.drawRoundRect(next, f, f, (Paint) this.LJJIIZI.getValue());
            }
        } else {
            ArrayList<RectF> arrayList = this.LJJIL;
            ArrayList arrayList2 = new ArrayList();
            Iterator<RectF> it2 = arrayList.iterator();
            while (it2.hasNext()) {
                RectF next2 = it2.next();
                if (next2.width() > TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) {
                    arrayList2.add(next2);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                RectF rectF = (RectF) it3.next();
                float f2 = this.LJ;
                canvas.drawRoundRect(rectF, f2, f2, (Paint) this.LJJIIZI.getValue());
            }
        }
        canvas.restore();
    }

    public final RectF LJFF(TextTemplateStickerModel model, float f, boolean z) {
        Intrinsics.checkNotNullParameter(model, "model");
        RectF rectF = new RectF();
        float f2 = 2;
        rectF.set(model.getCenterX() - ((model.getWidth() / f2) * f), model.getCenterY() - ((model.getHeight() / f2) * f), model.getCenterX() + ((model.getWidth() / f2) * f), model.getCenterY() + ((model.getHeight() / f2) * f));
        if (z) {
            return rectF;
        }
        float f3 = this.LJI;
        rectF.inset(-f3, -f3);
        return rectF;
    }

    public TextTemplateStickerDrawHandler(Context context, TextTemplateStickerModel model, C733290Siq c733290Siq, C734710Sl8 c734710Sl8) {
        float fDip2Px;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = context;
        this.LIZIZ = model;
        this.LIZJ = c733290Siq;
        this.LIZLLL = c734710Sl8;
        this.LJ = UIUtils.dip2Px(context, 2.0f);
        if (Intrinsics.areEqual(this.LIZIZ.getNeedExtraBoundingBoxPadding(), Boolean.TRUE)) {
            fDip2Px = UIUtils.dip2Px(context, 12.0f);
        } else {
            fDip2Px = 0.0f;
        }
        this.LJFF = fDip2Px;
        this.LJI = fDip2Px;
        this.LJII = UIUtils.dip2Px(context, 2.0f);
        this.LJIILJJIL = true;
        this.LJIJ = new Rect();
        this.LJIJI = new Rect();
        this.LJIJJ = new RectF();
        this.LJIJJLI = new Rect();
        this.LJIL = new Rect();
        this.LJJ = new RectF();
        this.LJJI = new Rect();
        this.LJJIFFI = new Rect();
        this.LJJII = new RectF();
        this.LJJIII = new Rect();
        this.LJJIIJ = new Rect();
        this.LJJIIJZLJL = new RectF();
        this.LJJIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(40));
        this.LJJIIZI = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(41));
        this.LJJIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(37));
        this.LJJIJIIJI = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(38));
        this.LJJIJIL = new Rect();
        this.LJJIJL = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(39));
        this.LJJIJLIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 77));
        this.LJJIL = new ArrayList<>();
    }

    public static PointF LJIIIZ(float f, float f2, float f3, float f4, float f5) {
        double radians = Math.toRadians(f3);
        double dCos = Math.cos(radians);
        double dSin = Math.sin(radians);
        double d = f - f4;
        double d2 = f2 - f5;
        return new PointF((float) (((dCos * d) - (dSin * d2)) + f4), (float) ((dSin * d) + (dCos * d2) + f5));
    }
}
