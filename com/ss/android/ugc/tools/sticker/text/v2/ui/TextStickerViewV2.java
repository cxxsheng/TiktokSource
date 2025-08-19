package com.ss.android.ugc.tools.sticker.text.v2.ui;

import X.C0S4R;
import X.C0SFP;
import X.C0XNL;
import X.C734270SkQ;
import X.C734310SkU;
import X.C734370Ska;
import X.C734710Sl8;
import X.C734750SlC;
import X.C734770SlE;
import X.C735010Slc;
import X.C736350Snm;
import X.C737430SpW;
import X.InterfaceC735000Slb;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes10.dex */
public class TextStickerViewV2 extends View implements InterfaceC735000Slb {
    public static final /* synthetic */ int i = 0;
    public final C0SFP a;
    public final C734710Sl8 b;
    public float c;
    public float d;
    public boolean e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;

    public boolean LJII() {
        return false;
    }

    public final C734710Sl8 getCoordinateTransformer() {
        return this.b;
    }

    public final C0SFP getModel() {
        return this.a;
    }

    @Override // X.InterfaceC735000Slb
    public final boolean LJ() {
        return getMDrawHandler().LJJI;
    }

    public float getCoreAlpha() {
        return getTextDrawConfig().LJIIJJI;
    }

    public float getCoreRotation() {
        return getTextDrawConfig().LIZ;
    }

    public float getCoreScale() {
        return getTextDrawConfig().LIZIZ;
    }

    @Override // X.InterfaceC735000Slb
    public float getHelpBoxDefaultPadding() {
        return getMDrawHandler().LJ;
    }

    public final float getTextSize() {
        return getTextDrawConfig().LJIIIIZZ;
    }

    private final C734310SkU getMAnimateHandler() {
        return (C734310SkU) this.h.getValue();
    }

    private final C734270SkQ getTextDrawConfig() {
        return (C734270SkQ) this.f.getValue();
    }

    @Override // X.InterfaceC735000Slb
    public final void LIZ() {
        TextStickerDrawHandlerV2 mDrawHandler = getMDrawHandler();
        mDrawHandler.LJIILJJIL = false;
        mDrawHandler.LJIILIIL = true;
        invalidate();
    }

    @Override // X.InterfaceC735000Slb
    public final void LJI() {
        TextStickerDrawHandlerV2 mDrawHandler = getMDrawHandler();
        mDrawHandler.LJJJJJ = "点击调整模板素材";
        mDrawHandler.LJIILJJIL = true;
    }

    @Override // X.InterfaceC735000Slb
    public Pair<Float, Float> getHelpBoxBtnSize() {
        return getMDrawHandler().LJ();
    }

    public TextStickerDrawHandlerV2 getMDrawHandler() {
        return (TextStickerDrawHandlerV2) this.g.getValue();
    }

    public final int getTextNumbers() {
        return getTextDrawConfig().LIZJ.size();
    }

    @Override // X.InterfaceC735000Slb
    public final boolean LJFF() {
        TextStickerDrawHandlerV2 mDrawHandler = getMDrawHandler();
        if (!mDrawHandler.LJIILIIL && !mDrawHandler.LJIILLIIL && !mDrawHandler.LJIIZILJ) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC735000Slb
    public final void LJJIJLIJ() {
        TextStickerDrawHandlerV2 mDrawHandler = getMDrawHandler();
        mDrawHandler.LJIILIIL = false;
        mDrawHandler.LJIILLIIL = false;
        mDrawHandler.LJIIZILJ = false;
        mDrawHandler.LJIILJJIL = false;
        mDrawHandler.LJIILL = false;
        mDrawHandler.LJIJ = false;
        invalidate();
    }

    @Override // X.InterfaceC735000Slb
    public RectF getHelpBoxRectF() {
        RectF rectFLJI = getMDrawHandler().LJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerViewV2 getHelpBoxRectF: ");
        sb.append(rectFLJI);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        return rectFLJI;
    }

    @Override // X.InterfaceC735000Slb
    public final boolean LIZIZ() {
        TextStickerDrawHandlerV2 mDrawHandler = getMDrawHandler();
        if (mDrawHandler.LJI().width() > mDrawHandler.LJ().getFirst().floatValue() && mDrawHandler.LJI().height() > mDrawHandler.LJ().getSecond().floatValue()) {
            return false;
        }
        return true;
    }

    public final int getBottomY() {
        TextStickerDrawHandlerV2 mDrawHandler = getMDrawHandler();
        return RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(mDrawHandler.LJJIIJ.bottom, mDrawHandler.LJJIFFI.bottom), mDrawHandler.LJJIIZI.bottom), mDrawHandler.LJJIJLIJ.bottom);
    }

    public float getCenterX() {
        ViewGroup viewGroup;
        if (C0S4R.LIZ()) {
            return this.b.LJIILL(this.c);
        }
        float f = this.c;
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        return C734770SlE.LIZIZ(f, viewGroup);
    }

    public final int getLeftX() {
        TextStickerDrawHandlerV2 mDrawHandler = getMDrawHandler();
        return RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtMost(mDrawHandler.LJJIIJ.left, mDrawHandler.LJJIFFI.left), mDrawHandler.LJJIIZI.left), mDrawHandler.LJJIJLIJ.left);
    }

    public final int getMaxTextLength() {
        int length = 0;
        for (String str : getTextDrawConfig().LIZJ) {
            if (str.length() > length) {
                length = str.length();
            }
        }
        return length;
    }

    public final float getNormalizedHeight() {
        ViewGroup viewGroup;
        if (C0S4R.LIZ()) {
            return this.b.LJIILIIL(getHelpBoxRectF().height());
        }
        float fHeight = getHelpBoxRectF().height();
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        return C734770SlE.LJ(fHeight, viewGroup);
    }

    public final float getNormalizedWidth() {
        ViewGroup viewGroup;
        if (C0S4R.LIZ()) {
            return this.b.LJIILL(getHelpBoxRectF().width());
        }
        float fWidth = getHelpBoxRectF().width();
        ViewParent parent = getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        return C734770SlE.LIZIZ(fWidth, viewGroup);
    }

    public final int getRightX() {
        TextStickerDrawHandlerV2 mDrawHandler = getMDrawHandler();
        return RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(mDrawHandler.LJJIIJ.right, mDrawHandler.LJJIFFI.right), mDrawHandler.LJJIIZI.right), mDrawHandler.LJJIJLIJ.right);
    }

    public final int getTopY() {
        TextStickerDrawHandlerV2 mDrawHandler = getMDrawHandler();
        return RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtMost(mDrawHandler.LJJIIJ.top, mDrawHandler.LJJIFFI.top), mDrawHandler.LJJIIZI.top), mDrawHandler.LJJIJLIJ.top);
    }

    public float getCenterY() {
        if (C0S4R.LIZ()) {
            return this.b.LJIILIIL(this.d);
        }
        ViewGroup viewGroup = null;
        if (LJII()) {
            float f = this.d;
            ViewParent parent = getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            }
            C736350Snm.LIZ.getClass();
            return (f - C736350Snm.LJIILIIL(viewGroup)) / C736350Snm.LIZJ(viewGroup);
        }
        float f2 = this.d;
        ViewParent parent2 = getParent();
        if (parent2 instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent2;
        }
        return C734770SlE.LJ(f2, viewGroup);
    }

    public final void LJIIJJI() {
        boolean z;
        C734270SkQ textDrawConfig = getTextDrawConfig();
        TextStickerModel model = this.a.LIZIZ;
        Intrinsics.checkNotNullParameter(textDrawConfig, "<this>");
        Intrinsics.checkNotNullParameter(model, "model");
        List<String> textList = model.getTextList();
        textDrawConfig.getClass();
        Intrinsics.checkNotNullParameter(textList, "<set-?>");
        textDrawConfig.LIZJ = textList;
        textDrawConfig.LIZLLL = model.getTextMode();
        textDrawConfig.LJ = model.getTextColor();
        textDrawConfig.LJFF = model.getApplyShadow();
        textDrawConfig.LJI = model.getAlignMode();
        Typeface typeface = model.getTypeface();
        Intrinsics.checkNotNullParameter(typeface, "<set-?>");
        textDrawConfig.LJII = typeface;
        textDrawConfig.LJIIIIZZ = model.getFontSize();
        textDrawConfig.LJIIIZ = model.getStrokeWidth();
        textDrawConfig.LJIIJ = model.getTextExtraList();
        textDrawConfig.LJIIJJI = model.getAlpha();
        textDrawConfig.LJIIL = model.getExtraLineSpacing();
        textDrawConfig.LJIILIIL = model.getYOffset();
        textDrawConfig.LJIILJJIL = model.isLeftAxis();
        textDrawConfig.LJIILL = model.getMaxTBPadding();
        textDrawConfig.LJIILLIIL = model.getTextLabelDrawableResId();
        textDrawConfig.LJIIZILJ = model.getTextLabelHeightInPx();
        int i2 = 2;
        if (C734370Ska.LIZ) {
            setLayerType(2, null);
        } else {
            if (this.a.LIZIZ.getTextMode() == 4) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                int width = getWidth();
                int height = getHeight();
                long j = width * height * 4;
                long scaledMaximumDrawingCacheSize = ViewConfiguration.get(context).getScaledMaximumDrawingCacheSize();
                if (width > 0 && height > 0 && j <= scaledMaximumDrawingCacheSize) {
                    i2 = 1;
                }
            }
            setLayerType(i2, null);
        }
        invalidate();
    }

    @Override // X.InterfaceC735000Slb
    public void setHelpBoxPadding(float f) {
        getMDrawHandler().LJFF = f;
    }

    @Override // X.InterfaceC735000Slb
    public void setGuideHelpBoxVisibility(boolean z) {
        getMDrawHandler().LJJI = z;
        invalidate();
    }

    public final void setTextPaintAlpha(int i2) {
        TextStickerDrawHandlerV2 mDrawHandler = getMDrawHandler();
        if (mDrawHandler.LJJIZ != i2) {
            mDrawHandler.LJJIZ = i2;
            invalidate();
        }
    }

    @Override // X.InterfaceC735000Slb
    public final RectF LIZJ(float f) {
        return new RectF(getMDrawHandler().LIZIZ(this.c, this.d, getTextDrawConfig(), f, 0.0f, false));
    }

    public final RectF LIZLLL(C734270SkQ c734270SkQ) {
        TextStickerDrawHandlerV2 mDrawHandler = getMDrawHandler();
        float f = this.c;
        float f2 = this.d;
        if (c734270SkQ == null) {
            c734270SkQ = getTextDrawConfig();
        }
        return mDrawHandler.LIZ(f, f2, getTextDrawConfig().LIZIZ, c734270SkQ).getSecond();
    }

    public final void LJIIIIZZ(float f) {
        getTextDrawConfig().LJIIJJI = f;
        this.a.LIZIZ.setAlpha(f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerViewV2 updateAlpha: ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        invalidate();
    }

    public final void LJIILIIL(float f) {
        getTextDrawConfig().LIZ = f;
        this.a.LIZIZ.setRotation(f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerViewV2 updateRotation: ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        invalidate();
    }

    public final void LJIILJJIL(float f) {
        getTextDrawConfig().LIZIZ = f;
        this.a.LIZIZ.setScale(f);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerViewV2 updateScale: ");
        sb.append(f);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        invalidate();
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.st.tex.v2.ui.TextStickerViewV2", "com_ss_android_ugc_tools_sticker_text_v2_ui_TextStickerViewV2_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIIIZ(float f) {
        ViewGroup viewGroup;
        float fLIZ;
        if (C0S4R.LIZ()) {
            fLIZ = this.b.LJIIJJI(f);
        } else {
            ViewParent parent = getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            } else {
                viewGroup = null;
            }
            fLIZ = C734770SlE.LIZ(f, viewGroup);
        }
        this.c = fLIZ;
        this.a.LIZIZ.setCenterX(fLIZ);
        this.a.LIZIZ.setNormalizedCenterX(f);
        C737430SpW.LIZ("TextStickerViewV2 updateCenterX: " + f + ", " + this.c);
        invalidate();
    }

    public final void LJIIJ(float f) {
        float fLIZLLL;
        if (C0S4R.LIZ()) {
            fLIZLLL = this.b.LJIIIZ(f);
        } else {
            ViewGroup viewGroup = null;
            if (LJII()) {
                ViewParent parent = getParent();
                if (parent instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent;
                }
                C736350Snm.LIZ.getClass();
                fLIZLLL = (C736350Snm.LIZJ(viewGroup) * f) + C736350Snm.LJIILIIL(viewGroup);
            } else {
                ViewParent parent2 = getParent();
                if (parent2 instanceof ViewGroup) {
                    viewGroup = (ViewGroup) parent2;
                }
                fLIZLLL = C734770SlE.LIZLLL(f, viewGroup);
            }
        }
        this.d = fLIZLLL;
        this.a.LIZIZ.setCenterY(fLIZLLL);
        this.a.LIZIZ.setNormalizedCenterY(f);
        C737430SpW.LIZ("TextStickerViewV2 updateCenterY: " + f + ", " + this.d);
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        int length;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        TextStickerDrawHandlerV2 mDrawHandler = getMDrawHandler();
        getTextDrawConfig();
        mDrawHandler.getClass();
        if (getTextDrawConfig().LJIILL > 0.0f) {
            getMDrawHandler().LIZJ = getTextDrawConfig().LJIILL;
        }
        TextStickerDrawHandlerV2 mDrawHandler2 = getMDrawHandler();
        float f = this.c;
        float f2 = this.d;
        C734270SkQ model = getTextDrawConfig();
        mDrawHandler2.getClass();
        Intrinsics.checkNotNullParameter(model, "model");
        mDrawHandler2.LJIIJJI(f, f2, model);
        if (mDrawHandler2.LJIIJJI) {
            canvas.save();
            canvas.rotate(model.LIZ, mDrawHandler2.LJI().centerX(), mDrawHandler2.LJI().centerY());
            canvas.drawPath((Path) mDrawHandler2.LJJJI.getValue(), (Paint) mDrawHandler2.LJJJ.getValue());
            canvas.restore();
        }
        mDrawHandler2.LIZJ(canvas, model);
        if (C734750SlC.LIZ) {
            canvas.save();
            canvas.rotate(model.LIZ, mDrawHandler2.LJI().centerX(), mDrawHandler2.LJI().centerY());
            canvas.drawRect(mDrawHandler2.LJI(), mDrawHandler2.LIZLLL());
            canvas.restore();
        }
        if (mDrawHandler2.LJIILJJIL && mDrawHandler2.LJJI) {
            canvas.save();
            canvas.rotate(-model.LIZ, mDrawHandler2.LJI().centerX(), mDrawHandler2.LJI().centerY());
            canvas.drawRect(mDrawHandler2.LJI(), (Paint) mDrawHandler2.LJJJJIZL.getValue());
            String str = mDrawHandler2.LJJJJJ;
            if (str != null && !TextUtils.isEmpty(str)) {
                Paint paint = (Paint) mDrawHandler2.LJJJJL.getValue();
                String str2 = mDrawHandler2.LJJJJJ;
                if (str2 != null) {
                    length = str2.length();
                } else {
                    length = 0;
                }
                paint.getTextBounds(str2, 0, length, mDrawHandler2.LJJJJJL);
                String str3 = mDrawHandler2.LJJJJJ;
                Intrinsics.checkNotNull(str3);
                canvas.drawText(str3, (((mDrawHandler2.LJI().right - mDrawHandler2.LJI().left) - mDrawHandler2.LJJJJJL.width()) / 2) + mDrawHandler2.LJI().left, mDrawHandler2.LJI().bottom + mDrawHandler2.LJJJJJL.height() + UIUtils.dip2Px(2.0f), (Paint) mDrawHandler2.LJJJJL.getValue());
            }
            canvas.restore();
        } else if ((mDrawHandler2.LJIILIIL || mDrawHandler2.LJIILLIIL || mDrawHandler2.LJIIZILJ) && !C0S4R.LIZ()) {
            canvas.save();
            canvas.rotate(model.LIZ, mDrawHandler2.LJI().centerX(), mDrawHandler2.LJI().centerY());
            canvas.drawRoundRect(mDrawHandler2.LJI(), ((Number) mDrawHandler2.LIZLLL.getValue()).floatValue(), ((Number) mDrawHandler2.LIZLLL.getValue()).floatValue(), mDrawHandler2.LJFF());
            canvas.restore();
            if (mDrawHandler2.LJIILLIIL) {
                PointF pointFLJIIIZ = TextStickerDrawHandlerV2.LJIIIZ(mDrawHandler2.LJI().left, mDrawHandler2.LJI().bottom, model.LIZ, mDrawHandler2.LJI().centerX(), mDrawHandler2.LJI().centerY());
                float f3 = 2;
                float f4 = BaseSticker.I / f3;
                Rect rect = mDrawHandler2.LJJIFFI;
                float f5 = pointFLJIIIZ.x;
                float f6 = pointFLJIIIZ.y;
                rect.set((int) (f5 - f4), (int) (f6 - f4), (int) (f5 + f4), (int) (f6 + f4));
                canvas.save();
                PointF pointFLJIIIZ2 = TextStickerDrawHandlerV2.LJIIIZ(mDrawHandler2.LJI().left, mDrawHandler2.LJI().top, model.LIZ, mDrawHandler2.LJI().centerX(), mDrawHandler2.LJI().centerY());
                Bitmap bitmapDecodeResource = BitmapFactory.decodeResource(mDrawHandler2.LIZ.getResources(), R.drawable.__res_0x7f085c92);
                Intrinsics.checkNotNull(bitmapDecodeResource);
                Bitmap bitmapLJIIIIZZ = TextStickerDrawHandlerV2.LJIIIIZZ(bitmapDecodeResource, model.LIZ);
                float f7 = BaseSticker.I / f3;
                float width = (bitmapLJIIIIZZ.getWidth() / bitmapDecodeResource.getWidth()) * f7;
                Rect rect2 = mDrawHandler2.LJJIFFI;
                float f8 = pointFLJIIIZ2.x;
                float f9 = pointFLJIIIZ2.y;
                rect2.set((int) (f8 - f7), (int) (f9 - f7), (int) (f8 + f7), (int) (f9 + f7));
                Rect rect3 = mDrawHandler2.LJJII;
                float f10 = pointFLJIIIZ2.x;
                float f11 = pointFLJIIIZ2.y;
                rect3.set((int) (f10 - width), (int) (f11 - width), (int) (f10 + width), (int) (f11 + width));
                canvas.drawBitmap(bitmapLJIIIIZZ, (Rect) null, mDrawHandler2.LJJII, mDrawHandler2.LJFF());
                mDrawHandler2.LJIIJ(mDrawHandler2.LJJIFFI, mDrawHandler2.LJJIII);
                if (C734750SlC.LIZ) {
                    mDrawHandler2.LIZLLL().setColor(-65536);
                    canvas.drawRect(mDrawHandler2.LJJIII, mDrawHandler2.LIZLLL());
                }
                canvas.restore();
            }
            if (mDrawHandler2.LJIIZILJ) {
                canvas.save();
                PointF pointFLJIIIZ3 = TextStickerDrawHandlerV2.LJIIIZ(mDrawHandler2.LJI().right, mDrawHandler2.LJI().bottom, model.LIZ, mDrawHandler2.LJI().centerX(), mDrawHandler2.LJI().centerY());
                Bitmap bitmapDecodeResource2 = BitmapFactory.decodeResource(mDrawHandler2.LIZ.getResources(), R.drawable.__res_0x7f085c96);
                Intrinsics.checkNotNull(bitmapDecodeResource2);
                Bitmap bitmapLJIIIIZZ2 = TextStickerDrawHandlerV2.LJIIIIZZ(bitmapDecodeResource2, model.LIZ);
                float f12 = 2;
                float f13 = BaseSticker.I / f12;
                float width2 = (bitmapLJIIIIZZ2.getWidth() / bitmapDecodeResource2.getWidth()) * f13;
                Rect rect4 = mDrawHandler2.LJJIIZI;
                float f14 = pointFLJIIIZ3.x;
                float f15 = pointFLJIIIZ3.y;
                rect4.set((int) (f14 - f13), (int) (f15 - f13), (int) (f14 + f13), (int) (f15 + f13));
                Rect rect5 = mDrawHandler2.LJJIJ;
                float f16 = pointFLJIIIZ3.x;
                float f17 = pointFLJIIIZ3.y;
                rect5.set((int) (f16 - width2), (int) (f17 - width2), (int) (f16 + width2), (int) (f17 + width2));
                canvas.drawBitmap(bitmapLJIIIIZZ2, (Rect) null, mDrawHandler2.LJJIJ, mDrawHandler2.LJFF());
                mDrawHandler2.LJIIJ(mDrawHandler2.LJJIIZI, mDrawHandler2.LJJIJIIJI);
                if (C734750SlC.LIZ) {
                    mDrawHandler2.LIZLLL().setColor(-65536);
                    canvas.drawRect(mDrawHandler2.LJJIJIIJI, mDrawHandler2.LIZLLL());
                }
                canvas.restore();
                if (!mDrawHandler2.LJIILL) {
                    canvas.save();
                    PointF pointFLJIIIZ4 = TextStickerDrawHandlerV2.LJIIIZ(mDrawHandler2.LJI().right, mDrawHandler2.LJI().top, model.LIZ, mDrawHandler2.LJI().centerX(), mDrawHandler2.LJI().centerY());
                    Bitmap bitmapDecodeResource3 = BitmapFactory.decodeResource(mDrawHandler2.LIZ.getResources(), R.drawable.__res_0x7f085c93);
                    Intrinsics.checkNotNull(bitmapDecodeResource3);
                    Bitmap bitmapLJIIIIZZ3 = TextStickerDrawHandlerV2.LJIIIIZZ(bitmapDecodeResource3, model.LIZ);
                    float f18 = BaseSticker.I / f12;
                    float width3 = (bitmapLJIIIIZZ3.getWidth() / bitmapDecodeResource3.getWidth()) * f18;
                    Rect rect6 = mDrawHandler2.LJJIIJ;
                    float f19 = pointFLJIIIZ4.x;
                    float f20 = pointFLJIIIZ4.y;
                    rect6.set((int) (f19 - f18), (int) (f20 - f18), (int) (f19 + f18), (int) (f20 + f18));
                    Rect rect7 = mDrawHandler2.LJJIIJZLJL;
                    float f21 = pointFLJIIIZ4.x;
                    float f22 = pointFLJIIIZ4.y;
                    rect7.set((int) (f21 - width3), (int) (f22 - width3), (int) (f21 + width3), (int) (f22 + width3));
                    canvas.drawBitmap(bitmapLJIIIIZZ3, (Rect) null, mDrawHandler2.LJJIIJZLJL, mDrawHandler2.LJFF());
                    mDrawHandler2.LJIIJ(mDrawHandler2.LJJIIJ, mDrawHandler2.LJJIIZ);
                    if (C734750SlC.LIZ) {
                        mDrawHandler2.LIZLLL().setColor(-65536);
                        canvas.drawRect(mDrawHandler2.LJJIIZ, mDrawHandler2.LIZLLL());
                    }
                    canvas.restore();
                }
            }
            if (mDrawHandler2.LJIJ) {
                canvas.save();
                PointF pointFLJIIIZ5 = TextStickerDrawHandlerV2.LJIIIZ(mDrawHandler2.LJI().left, mDrawHandler2.LJI().bottom, model.LIZ, mDrawHandler2.LJI().centerX(), mDrawHandler2.LJI().centerY());
                Bitmap bitmapDecodeResource4 = BitmapFactory.decodeResource(mDrawHandler2.LIZ.getResources(), R.drawable.__res_0x7f085c91);
                Intrinsics.checkNotNull(bitmapDecodeResource4);
                Bitmap bitmapLJIIIIZZ4 = TextStickerDrawHandlerV2.LJIIIIZZ(bitmapDecodeResource4, model.LIZ);
                float f23 = BaseSticker.I / 2;
                float width4 = (bitmapLJIIIIZZ4.getWidth() / bitmapDecodeResource4.getWidth()) * f23;
                Rect rect8 = mDrawHandler2.LJJIJIIJIL;
                float f24 = pointFLJIIIZ5.x;
                float f25 = pointFLJIIIZ5.y;
                rect8.set((int) (f24 - f23), (int) (f25 - f23), (int) (f24 + f23), (int) (f25 + f23));
                Rect rect9 = mDrawHandler2.LJJIJIL;
                float f26 = pointFLJIIIZ5.x;
                float f27 = pointFLJIIIZ5.y;
                rect9.set((int) (f26 - width4), (int) (f27 - width4), (int) (f26 + width4), (int) (f27 + width4));
                canvas.drawBitmap(bitmapLJIIIIZZ4, (Rect) null, mDrawHandler2.LJJIJIL, mDrawHandler2.LJFF());
                mDrawHandler2.LJIIJ(mDrawHandler2.LJJIJIIJIL, mDrawHandler2.LJJIJL);
                canvas.restore();
            }
        }
        C734310SkU mAnimateHandler = getMAnimateHandler();
        getTextDrawConfig();
        getTextDrawConfig();
        mAnimateHandler.getClass();
        C734310SkU mAnimateHandler2 = getMAnimateHandler();
        getTextDrawConfig();
        getTextDrawConfig();
        mAnimateHandler2.getClass();
    }

    public final void LJIIL(float f, float f2) {
        float f3 = this.c + f;
        this.c = f3;
        this.d += f2;
        this.a.LIZIZ.setCenterX(f3);
        this.a.LIZIZ.setCenterY(this.d);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextStickerViewV2 onMove: ");
        sb.append(this.c);
        sb.append(", ");
        sb.append(this.d);
        sb.append(", ");
        sb.append(f);
        sb.append(", ");
        sb.append(f2);
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        invalidate();
    }

    public /* synthetic */ TextStickerViewV2(Context context, C0SFP c0sfp, C734710Sl8 c734710Sl8) {
        this(context, null, 0, c0sfp, c734710Sl8);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextStickerViewV2(Context context, AttributeSet attributeSet, int i2, C0SFP model, C734710Sl8 coordinateTransformer) {
        super(context, attributeSet, i2);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(coordinateTransformer, "coordinateTransformer");
        this.a = model;
        this.b = coordinateTransformer;
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1342));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(context, 1341));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1340));
    }

    @Override // android.view.View
    public final void onLayout(boolean z, int i2, int i3, int i4, int i5) {
        float fFloatValue;
        super.onLayout(z, i2, i3, i4, i5);
        if (!this.e) {
            this.e = true;
            LJIIIIZZ(this.a.LIZ.LJIIJJI);
            LJIIIZ(this.a.LIZ.LIZ);
            LJIIJ(this.a.LIZ.LIZIZ);
            LJIILJJIL(this.a.LIZ.LJIIIIZZ);
            LJIILIIL(this.a.LIZ.LJII);
            Float fValueOf = Float.valueOf(this.a.LIZ.LJIIJ);
            if (fValueOf.floatValue() > 0.0f) {
                fFloatValue = fValueOf.floatValue();
            } else {
                fFloatValue = 0.4f;
            }
            C735010Slc.LIZ(this, fFloatValue);
        }
    }
}
