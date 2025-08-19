package com.ss.android.ugc.aweme.editSticker.text.template.v2.render;

import X.AbstractC733370Siy;
import X.C0S4R;
import X.C732290ShE;
import X.C733290Siq;
import X.C733600SjL;
import X.C733960Sjv;
import X.C734400Skd;
import X.C734700Sl7;
import X.C734710Sl8;
import X.C734770SlE;
import X.C735010Slc;
import X.C736350Snm;
import X.C737430SpW;
import X.C741020SvJ;
import X.InterfaceC733660SjR;
import X.InterfaceC733730SjY;
import X.RunnableC734780SlF;
import Y.AConsumerS104S0100000_17;
import android.content.Context;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.io.IOUtils;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateParam;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.tools.sticker.helper.border.StickerBorderHelper;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS542S0200000_17;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.ALambdaS901S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class TextTemplateStickerRenderV2 extends AbstractC733370Siy {
    public final C732290ShE LIZ;
    public final InterfaceC733660SjR LIZIZ;
    public final C733600SjL LIZJ;
    public final Lazy LIZLLL;
    public boolean LJ;
    public final PublishSubject<Pair<C733600SjL, Float>> LJFF;
    public final PublishSubject<C733600SjL> LJI;
    public final PublishSubject<C733600SjL> LJII;
    public InterfaceC733730SjY<C733600SjL> LJIIIIZZ;
    public final Lazy LJIIIZ;

    @Override // X.InterfaceC733390Sj0
    public final boolean LJIIJ() {
        return this.LJ;
    }

    @Override // X.InterfaceC733390Sj0
    public final View getContentView() {
        return LJJIII();
    }

    @Override // X.InterfaceC733390Sj0
    public final boolean LIZIZ() {
        return LJJII().LIZJ.LIZIZ();
    }

    @Override // X.InterfaceC733390Sj0
    public final boolean LJIIIIZZ() {
        return LJJII().LIZJ.LJFF();
    }

    @Override // X.AbstractC733370Siy
    public final float LJIJ() {
        return LJJIII().getHelpBoxRectF().centerX();
    }

    @Override // X.AbstractC733370Siy
    public final float LJIJI() {
        return LJJIII().getHelpBoxRectF().centerY();
    }

    @Override // X.AbstractC733370Siy
    public final void LJJ() {
        LJJII().LIZJ.LJI();
    }

    @Override // X.AbstractC733370Siy
    public final void LJJIFFI() {
        InterfaceC733660SjR interfaceC733660SjR = this.LIZIZ;
        if (interfaceC733660SjR == null) {
            return;
        }
        interfaceC733660SjR.LIZ().invoke(this.LIZJ);
    }

    public final StickerBorderHelper LJJII() {
        return (StickerBorderHelper) this.LJIIIZ.getValue();
    }

    public final C734700Sl7 LJJIII() {
        return (C734700Sl7) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getAlpha() {
        return LJJIII().getAlpha();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getHeight() {
        return LJJIII().getNormalizedHeight();
    }

    @Override // X.InterfaceC733390Sj0
    public final RectF getRegion() {
        return LJJIII().getHelpBoxRectF();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getRotation() {
        return this.LIZ.LIZIZ.getRotation();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getScale() {
        return this.LIZ.LIZIZ.getScale();
    }

    @Override // X.InterfaceC733390Sj0
    public final boolean getVisible() {
        if (LJJIII().getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC733390Sj0
    public final float getWidth() {
        return LJJIII().getNormalizedWidth();
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJFF() {
        C734700Sl7 c734700Sl7LJJIII = LJJIII();
        c734700Sl7LJJIII.getClass();
        C735010Slc.LIZ(c734700Sl7LJJIII, 0.4f);
        LJJIII().invalidate();
    }

    @Override // X.InterfaceC733390Sj0
    public final void hideBubble() {
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.LJIIIIZZ;
        if (interfaceC733730SjY != null && interfaceC733730SjY.L9()) {
            return;
        }
        this.LJ = false;
        LJJII().LIZ();
    }

    @Override // X.InterfaceC733390Sj0
    public final float getCenterX() {
        ViewGroup viewGroup;
        C733600SjL sticker = this.LIZJ;
        float centerX = this.LIZ.LIZIZ.getCenterX();
        ViewParent parent = LJJIII().getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = sticker.g;
            if (c734710Sl8 != null) {
                return c734710Sl8.LJIILJJIL(centerX);
            }
            return 0.0f;
        }
        C736350Snm.LIZ.getClass();
        return centerX / C736350Snm.LJ(viewGroup);
    }

    @Override // X.InterfaceC733390Sj0
    public final float getCenterY() {
        ViewGroup viewGroup;
        C733600SjL sticker = this.LIZJ;
        float centerY = this.LIZ.LIZIZ.getCenterY();
        ViewParent parent = LJJIII().getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = sticker.g;
            if (c734710Sl8 != null) {
                return c734710Sl8.LJIIL(centerY);
            }
            return 0.0f;
        }
        C736350Snm.LIZ.getClass();
        return centerY / C736350Snm.LIZJ(viewGroup);
    }

    @Override // X.InterfaceC733390Sj0
    public final void setGuideHelpBoxVisibility(boolean z) {
        LJJII().LIZJ.setGuideHelpBoxVisibility(z);
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJI(boolean z) {
        StickerBorderHelper stickerBorderHelperLJJII = LJJII();
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.LJIIIIZZ;
        boolean z2 = false;
        if (interfaceC733730SjY != null && interfaceC733730SjY.LIZIZ()) {
            z2 = true;
        }
        stickerBorderHelperLJJII.LIZIZ(z, z2);
    }

    @Override // X.InterfaceC733390Sj0
    public final void setAlpha(float f) {
        LJJIII().setAlpha(f);
        this.LIZ.LIZIZ.setAlpha(f);
        InterfaceC733660SjR interfaceC733660SjR = this.LIZIZ;
        if (interfaceC733660SjR != null) {
            interfaceC733660SjR.LJIIJ(this.LIZ.LIZIZ, this.LIZJ.j);
        }
    }

    @Override // X.InterfaceC733390Sj0
    public final void setVisible(boolean z) {
        int i;
        if (z) {
            i = 0;
        } else {
            i = 4;
        }
        LJJIII().setVisibility(i);
        if (!z) {
            LJJIII().LJJIJLIJ();
            hideBubble();
        }
    }

    @Override // X.InterfaceC733390Sj0
    public final void LIZJ(RectF rectF) {
        InterfaceC733730SjY<C733600SjL> interfaceC733730SjY = this.LJIIIIZZ;
        if (interfaceC733730SjY != null && interfaceC733730SjY.L9()) {
            return;
        }
        this.LJ = true;
        StickerBorderHelper stickerBorderHelperLJJII = LJJII();
        float rotation = getRotation();
        stickerBorderHelperLJJII.getClass();
        if (C0S4R.LIZ()) {
            return;
        }
        TimonTransmit.android_view_View_post(stickerBorderHelperLJJII.LIZ, new RunnableC734780SlF(stickerBorderHelperLJJII, rectF, rotation, PageSessionHandleDelay.DEFAULT));
    }

    @Override // X.InterfaceC733390Sj0
    public final void LIZLLL(float f) {
        ViewGroup viewGroup;
        float fLIZ;
        TextTemplateStickerModel textTemplateStickerModel = this.LIZ.LIZIZ;
        C733600SjL sticker = this.LIZJ;
        ViewParent parent = LJJIII().getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = sticker.g;
            if (c734710Sl8 != null) {
                fLIZ = c734710Sl8.LJIIJ(f);
            } else {
                fLIZ = 0.5f;
            }
        } else {
            fLIZ = C734770SlE.LIZ(f, viewGroup);
        }
        textTemplateStickerModel.setCenterX(fLIZ);
        LJJIII().LJIJJ();
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJ(float f) {
        ViewGroup viewGroup;
        float fLIZLLL;
        TextTemplateStickerModel textTemplateStickerModel = this.LIZ.LIZIZ;
        C733600SjL sticker = this.LIZJ;
        ViewParent parent = LJJIII().getParent();
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = sticker.g;
            if (c734710Sl8 != null) {
                fLIZLLL = c734710Sl8.LJIIIIZZ(f);
            } else {
                fLIZLLL = 0.5f;
            }
        } else {
            fLIZLLL = C734770SlE.LIZLLL(f, viewGroup);
        }
        textTemplateStickerModel.setCenterY(fLIZLLL);
        LJJIII().LJIJJ();
    }

    public final void LJJIIZ(Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (this.LIZIZ == null) {
            return;
        }
        TextTemplateStickerModel textTemplateStickerModel = this.LIZ.LIZIZ;
        if (textTemplateStickerModel.isUseNewTextTemplate()) {
            this.LIZIZ.LJI(textTemplateStickerModel.getUuid(), this.LIZJ.j, new ALambdaS240S0300000_17(textTemplateStickerModel, (TextTemplateStickerModel) this, (TextTemplateStickerRenderV2) callback, (Function0<Unit>) 2));
        }
    }

    @Override // X.InterfaceC733390Sj0
    public final void LIZ(float f) {
        InterfaceC733660SjR interfaceC733660SjR = this.LIZIZ;
        if (interfaceC733660SjR == null) {
            return;
        }
        TextTemplateStickerModel textTemplateStickerModel = this.LIZ.LIZIZ;
        if (!interfaceC733660SjR.LJIIL().invoke(Integer.valueOf(textTemplateStickerModel.getIndex()), textTemplateStickerModel).booleanValue()) {
            return;
        }
        textTemplateStickerModel.setRotation(f);
        LJJIII().LJIJJ();
        this.LIZIZ.LJIIJJI().invoke(Integer.valueOf(textTemplateStickerModel.getIndex()), textTemplateStickerModel, Boolean.FALSE, this.LIZJ.j, Boolean.valueOf(!this.LIZ.LIZ.LJJIJLIJ));
    }

    @Override // X.InterfaceC733390Sj0
    public final void setScale(float f) {
        InterfaceC733660SjR interfaceC733660SjR = this.LIZIZ;
        if (interfaceC733660SjR == null) {
            return;
        }
        TextTemplateStickerModel textTemplateStickerModel = this.LIZ.LIZIZ;
        if (!interfaceC733660SjR.LJIIL().invoke(Integer.valueOf(textTemplateStickerModel.getIndex()), textTemplateStickerModel).booleanValue()) {
            return;
        }
        textTemplateStickerModel.setScale(textTemplateStickerModel.getScale() * f);
        LJJIII().LJIJJ();
        this.LIZIZ.LJIIJJI().invoke(Integer.valueOf(textTemplateStickerModel.getIndex()), textTemplateStickerModel, Boolean.FALSE, this.LIZJ.j, Boolean.valueOf(!this.LIZ.LIZ.LJJIJLIJ));
    }

    @Override // X.AbstractC733370Siy
    public final boolean LJIIJJI(float f, float f2) {
        return LJJIII().LJII(f, f2);
    }

    @Override // X.AbstractC733370Siy
    public final boolean LJIIL(float f, float f2) {
        return LJJIII().LJIIIIZZ(f, f2);
    }

    @Override // X.AbstractC733370Siy
    public final boolean LJIILIIL(float f, float f2) {
        return LJJIII().LJIIIZ(f, f2);
    }

    @Override // X.AbstractC733370Siy
    public final boolean LJIILL(float f, float f2) {
        return LJJIII().LJIIJ(f, f2);
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJII(float f, float f2) {
        ViewGroup viewGroup;
        float fLIZ;
        TextTemplateStickerModel textTemplateStickerModel = this.LIZ.LIZIZ;
        C733600SjL sticker = this.LIZJ;
        ViewParent parent = LJJIII().getParent();
        ViewGroup viewGroup2 = null;
        if (parent instanceof ViewGroup) {
            viewGroup = (ViewGroup) parent;
        } else {
            viewGroup = null;
        }
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        float fLIZLLL = 0.5f;
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = sticker.g;
            if (c734710Sl8 != null) {
                fLIZ = c734710Sl8.LJIIJ(f);
            } else {
                fLIZ = 0.5f;
            }
        } else {
            fLIZ = C734770SlE.LIZ(f, viewGroup);
        }
        textTemplateStickerModel.setCenterX(fLIZ);
        TextTemplateStickerModel textTemplateStickerModel2 = this.LIZ.LIZIZ;
        C733600SjL sticker2 = this.LIZJ;
        ViewParent parent2 = LJJIII().getParent();
        if (parent2 instanceof ViewGroup) {
            viewGroup2 = (ViewGroup) parent2;
        }
        Intrinsics.checkNotNullParameter(sticker2, "sticker");
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl82 = sticker2.g;
            if (c734710Sl82 != null) {
                fLIZLLL = c734710Sl82.LJIIIIZZ(f2);
            }
        } else {
            fLIZLLL = C734770SlE.LIZLLL(f2, viewGroup2);
        }
        textTemplateStickerModel2.setCenterY(fLIZLLL);
        LJJIII().LJIJJ();
    }

    @Override // X.InterfaceC733390Sj0
    public final void LJIIIZ(float f, float f2) {
        int iLIZJ;
        InterfaceC733660SjR interfaceC733660SjR = this.LIZIZ;
        if (interfaceC733660SjR == null) {
            return;
        }
        TextTemplateStickerModel textTemplateStickerModel = this.LIZ.LIZIZ;
        if (!interfaceC733660SjR.LJIIL().invoke(Integer.valueOf(textTemplateStickerModel.getIndex()), textTemplateStickerModel).booleanValue()) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextTemplateStickerRenderV2 setMove: ");
        sb.append(f);
        sb.append(", ");
        sb.append(f2);
        sb.append(", ");
        sb.append(textTemplateStickerModel.getCenterX());
        sb.append(", ");
        sb.append(textTemplateStickerModel.getCenterY());
        C737430SpW.LIZ(StringBuilderCache.release(sb));
        textTemplateStickerModel.setCenterX(textTemplateStickerModel.getCenterX() + f);
        textTemplateStickerModel.setCenterY(textTemplateStickerModel.getCenterY() + f2);
        LJJIII().LJIJJ();
        if (C0S4R.LIZ()) {
            C734710Sl8 c734710Sl8 = this.LIZJ.g;
            if (c734710Sl8 != null) {
                iLIZJ = c734710Sl8.LIZ();
            } else {
                iLIZJ = 0;
            }
        } else if (LJJIII().getParent() instanceof ViewGroup) {
            C736350Snm c736350Snm = C736350Snm.LIZ;
            ViewParent parent = LJJIII().getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
            c736350Snm.getClass();
            iLIZJ = C736350Snm.LIZJ((ViewGroup) parent);
        } else {
            C736350Snm.LIZ.getClass();
            iLIZJ = C736350Snm.LIZJ(null);
        }
        this.LIZIZ.LJIILL().invoke(Integer.valueOf(textTemplateStickerModel.getIndex()), textTemplateStickerModel, Boolean.FALSE, this.LIZJ.j, Integer.valueOf(iLIZJ), Boolean.valueOf(!this.LIZ.LIZ.LJJIJLIJ));
        this.LJII.onNext(this.LIZJ);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TextTemplateStickerRenderV2(Context context, C732290ShE model, InterfaceC733660SjR interfaceC733660SjR, C733600SjL sticker) {
        super(model.LIZ);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.LIZ = model;
        this.LIZIZ = interfaceC733660SjR;
        this.LIZJ = sticker;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS542S0200000_17(context, this, 8));
        PublishSubject<Pair<C733600SjL, Float>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJFF = publishSubjectCreate;
        PublishSubject<C733600SjL> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJI = publishSubjectCreate2;
        PublishSubject<C733600SjL> publishSubjectCreate3 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate3, "create(...)");
        this.LJII = publishSubjectCreate3;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        publishSubjectCreate.throttleWithTimeout(1L, timeUnit).observeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 62), 2));
        publishSubjectCreate2.throttleWithTimeout(1L, timeUnit).observeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 63), 2));
        publishSubjectCreate3.throttleWithTimeout(1L, timeUnit).observeOn(Schedulers.io()).subscribe(new AConsumerS104S0100000_17(new ALambdaS901S0100000_17(this, 64), 2));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 79));
    }

    public final void LJJIIJ(int i, int i2, Pair<Integer, Integer> surfaceSize, boolean z, boolean z2) {
        float fLIZJ;
        Intrinsics.checkNotNullParameter(surfaceSize, "surfaceSize");
        if (this.LIZIZ == null) {
            return;
        }
        TextTemplateStickerModel textTemplateStickerModel = this.LIZ.LIZIZ;
        if (textTemplateStickerModel.isNormalTextSticker()) {
            int iIntValue = surfaceSize.getFirst().intValue();
            int iIntValue2 = surfaceSize.getSecond().intValue();
            float[] fArrLJFF = this.LIZIZ.LJFF(textTemplateStickerModel.getUuid(), this.LIZJ.j);
            float fLIZIZ = this.LIZIZ.LIZIZ(textTemplateStickerModel.getUuid(), this.LIZJ.j);
            if (fLIZIZ <= 0.0f) {
                fLIZIZ = 1.0f;
            }
            float f = 2;
            List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf((fArrLJFF[2] + fArrLJFF[0]) / f), Float.valueOf((fArrLJFF[3] + fArrLJFF[1]) / f)});
            this.LIZ.LIZIZ.setWidth(((fArrLJFF[2] - fArrLJFF[0]) * surfaceSize.getFirst().floatValue()) / fLIZIZ);
            float f2 = i2;
            this.LIZ.LIZIZ.setHeight(((fArrLJFF[1] - fArrLJFF[3]) * f2) / fLIZIZ);
            this.LIZ.LIZIZ.setCenterX(((Number) listListOf.get(0)).floatValue() * iIntValue);
            TextTemplateStickerModel textTemplateStickerModel2 = this.LIZ.LIZIZ;
            if (z) {
                fLIZJ = ((Number) listListOf.get(1)).floatValue() * f2;
            } else {
                float fFloatValue = ((Number) listListOf.get(1)).floatValue();
                C736350Snm.LIZ.getClass();
                fLIZJ = fFloatValue * C736350Snm.LIZJ(null);
            }
            textTemplateStickerModel2.setCenterY(fLIZJ + ((iIntValue2 - i2) / 2.0f));
            this.LIZ.LIZIZ.setOffsetX((((Number) listListOf.get(0)).floatValue() * 2.0f) - 1);
            this.LIZ.LIZIZ.setOffsetY(C733960Sjv.LJFF(((Number) listListOf.get(1)).floatValue()));
            this.LIZ.LIZIZ.setScale(fLIZIZ);
            LJJIII().LJIJJ();
            return;
        }
        if (C0S4R.LIZ()) {
            LJJIIZI(this.LIZIZ, textTemplateStickerModel, TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)), i2, z, i, z2);
        } else {
            LJJIIZI(this.LIZIZ, textTemplateStickerModel, surfaceSize, i2, z, i, z2);
        }
    }

    @Override // X.AbstractC733370Siy
    public final void LJIJJLI(float f, float f2, float f3, float f4, float f5, float f6, boolean z) {
        InterfaceC733660SjR interfaceC733660SjR = this.LIZIZ;
        if (interfaceC733660SjR == null) {
            return;
        }
        TextTemplateStickerModel textTemplateStickerModel = this.LIZ.LIZIZ;
        if (!interfaceC733660SjR.LJIIL().invoke(Integer.valueOf(textTemplateStickerModel.getIndex()), textTemplateStickerModel).booleanValue()) {
            return;
        }
        textTemplateStickerModel.setCenterX(textTemplateStickerModel.getCenterX() + f3);
        textTemplateStickerModel.setCenterY(textTemplateStickerModel.getCenterY() + f4);
        textTemplateStickerModel.setScale(textTemplateStickerModel.getScale() * f6);
        textTemplateStickerModel.setRotation(textTemplateStickerModel.getRotation() - f5);
        LJJIII().LJIJJ();
        this.LIZIZ.LJIIJJI().invoke(Integer.valueOf(textTemplateStickerModel.getIndex()), textTemplateStickerModel, Boolean.valueOf(z), this.LIZJ.j, Boolean.valueOf(!this.LIZ.LIZ.LJJIJLIJ));
        this.LJI.onNext(this.LIZJ);
        this.LJFF.onNext(TuplesKt.to(this.LIZJ, Float.valueOf(f6)));
        this.LJII.onNext(this.LIZJ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJIIZI(InterfaceC733660SjR interfaceC733660SjR, TextTemplateStickerModel textTemplateStickerModel, Pair<Integer, Integer> pair, int i, boolean z, int i2, boolean z2) {
        TextTemplateParam textTemplateParamLIZIZ;
        String value;
        C734400Skd textParams;
        Number numberValueOf;
        String str;
        String str2;
        JsonObject jsonObject;
        JsonArray asJsonArray;
        int i3 = 1;
        if (textTemplateStickerModel.isUseNewTextTemplate()) {
            Map<String, String> mapLIZLLL = interfaceC733660SjR.LIZLLL(textTemplateStickerModel.getUuid(), this.LIZJ.j);
            if (mapLIZLLL != null && (str = mapLIZLLL.get("rootWidget")) != null) {
                try {
                    JsonObject jsonObject2 = (JsonObject) new Gson().fromJson(str, JsonObject.class);
                    if (jsonObject2 != null) {
                        JsonArray asJsonArray2 = jsonObject2.getAsJsonArray("scale");
                        if (asJsonArray2 != null) {
                            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray2, 10));
                            Iterator<JsonElement> it = asJsonArray2.iterator();
                            while (it.hasNext()) {
                                arrayList.add(Float.valueOf(it.next().getAsFloat()));
                            }
                            this.LIZ.LIZIZ.setScale(((Number) arrayList.get(0)).floatValue());
                        }
                        JsonArray asJsonArray3 = jsonObject2.getAsJsonArray("bounding_box");
                        if (asJsonArray3 != null) {
                            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray3, 10));
                            Iterator<JsonElement> it2 = asJsonArray3.iterator();
                            while (it2.hasNext()) {
                                arrayList2.add(Float.valueOf(it2.next().getAsFloat()));
                            }
                            textTemplateStickerModel.setWidth(Math.abs(((Number) arrayList2.get(2)).floatValue() - ((Number) arrayList2.get(0)).floatValue()) / textTemplateStickerModel.getScale());
                            textTemplateStickerModel.setHeight(Math.abs(((Number) arrayList2.get(1)).floatValue() - ((Number) arrayList2.get(3)).floatValue()) / textTemplateStickerModel.getScale());
                            for (TextContent textContent : textTemplateStickerModel.getTextList()) {
                                String widgetName = textContent.getWidgetName();
                                if (widgetName != null && widgetName.length() > 0 && (str2 = mapLIZLLL.get(textContent.getWidgetName())) != null && (jsonObject = (JsonObject) new Gson().fromJson(str2, JsonObject.class)) != null && (asJsonArray = jsonObject.getAsJsonArray("bounding_box")) != null) {
                                    ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray, 10));
                                    Iterator<JsonElement> it3 = asJsonArray.iterator();
                                    while (it3.hasNext()) {
                                        arrayList3.add(Float.valueOf(it3.next().getAsFloat()));
                                    }
                                    textContent.setBoundingBox(CollectionsKt__CollectionsKt.mutableListOf(arrayList3.get(0), arrayList3.get(1), arrayList3.get(2), arrayList3.get(3)));
                                    textContent.setWidth(Math.abs(textContent.getBoundingBox().get(2).floatValue() - textContent.getBoundingBox().get(0).floatValue()) / textTemplateStickerModel.getScale());
                                    textContent.setHeight(Math.abs(textContent.getBoundingBox().get(1).floatValue() - textContent.getBoundingBox().get(3).floatValue()) / textTemplateStickerModel.getScale());
                                    textContent.setMarginTop((int) ((textContent.getBoundingBox().get(1).floatValue() - ((Number) arrayList2.get(1)).floatValue()) / textTemplateStickerModel.getScale()));
                                    textContent.setMarginLeft((int) ((textContent.getBoundingBox().get(0).floatValue() - ((Number) arrayList2.get(0)).floatValue()) / textTemplateStickerModel.getScale()));
                                }
                                i3 = 1;
                            }
                        }
                        JsonArray asJsonArray4 = jsonObject2.getAsJsonArray("position");
                        if (asJsonArray4 != null) {
                            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray4, 10));
                            Iterator<JsonElement> it4 = asJsonArray4.iterator();
                            while (it4.hasNext()) {
                                arrayList4.add(Float.valueOf(it4.next().getAsFloat()));
                            }
                            this.LIZ.LIZIZ.setCenterX(C733960Sjv.LIZJ(((Number) arrayList4.get(0)).floatValue(), i2, z) + ((pair.getFirst().intValue() - i2) / 2.0f));
                            this.LIZ.LIZIZ.setCenterY(C733960Sjv.LIZLLL(((Number) arrayList4.get(i3)).floatValue(), i, z) + ((pair.getSecond().intValue() - i) / 2.0f));
                            this.LIZ.LIZIZ.setOffsetX(((Number) arrayList4.get(0)).floatValue());
                            this.LIZ.LIZIZ.setOffsetY(((Number) arrayList4.get(i3)).floatValue());
                        }
                        JsonArray asJsonArray5 = jsonObject2.getAsJsonArray("rotation");
                        if (asJsonArray5 != null) {
                            ArrayList arrayList5 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(asJsonArray5, 10));
                            Iterator<JsonElement> it5 = asJsonArray5.iterator();
                            while (it5.hasNext()) {
                                arrayList5.add(Float.valueOf(it5.next().getAsFloat()));
                            }
                            if (arrayList5.size() >= 3) {
                                this.LIZ.LIZIZ.setRotation(((Number) arrayList5.get(2)).floatValue());
                            }
                        }
                    }
                    C733600SjL c733600SjL = this.LIZJ;
                    if (c733600SjL != null) {
                        c733600SjL.LLILII();
                        return;
                    }
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.tem.v2.ren.TextTemplateStickerRenderV2", "updateTemplateParams", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
            return;
        }
        String strLIZJ = interfaceC733660SjR.LIZJ(textTemplateStickerModel.getUuid());
        if (strLIZJ != null && (textTemplateParamLIZIZ = C741020SvJ.LIZIZ(strLIZJ)) != null) {
            int iIntValue = pair.getFirst().intValue();
            int iIntValue2 = pair.getSecond().intValue();
            float f = i2;
            this.LIZ.LIZIZ.setWidth((((textTemplateParamLIZIZ.getBoundingBox().get(2).floatValue() - textTemplateParamLIZIZ.getBoundingBox().get(0).floatValue()) * f) * 0.5f) / textTemplateParamLIZIZ.getScale().get(0).floatValue());
            float f2 = i;
            this.LIZ.LIZIZ.setHeight((((textTemplateParamLIZIZ.getBoundingBox().get(3).floatValue() - textTemplateParamLIZIZ.getBoundingBox().get(1).floatValue()) * f2) * 0.5f) / textTemplateParamLIZIZ.getScale().get(1).floatValue());
            if (C0S4R.LIZ()) {
                this.LIZ.LIZIZ.setCenterX(C733960Sjv.LIZJ(textTemplateParamLIZIZ.getPosition().get(0).floatValue(), i2, true));
                this.LIZ.LIZIZ.setCenterY(C733960Sjv.LIZLLL(textTemplateParamLIZIZ.getPosition().get(1).floatValue(), i, true));
            } else if (z) {
                this.LIZ.LIZIZ.setCenterX(C733960Sjv.LIZJ(textTemplateParamLIZIZ.getPosition().get(0).floatValue(), i2, z) + ((iIntValue - i2) / 2.0f));
                this.LIZ.LIZIZ.setCenterY(C733960Sjv.LIZLLL(textTemplateParamLIZIZ.getPosition().get(1).floatValue(), i, z) + ((iIntValue2 - i) / 2.0f));
            } else {
                this.LIZ.LIZIZ.setCenterX(C733960Sjv.LIZ(textTemplateParamLIZIZ.getPosition().get(0).floatValue(), i2) + ((iIntValue - i2) / 2.0f));
                this.LIZ.LIZIZ.setCenterY(C733960Sjv.LIZIZ(textTemplateParamLIZIZ.getPosition().get(1).floatValue(), i) + ((iIntValue2 - i) / 2.0f));
            }
            this.LIZ.LIZIZ.setOffsetX(textTemplateParamLIZIZ.getPosition().get(0).floatValue());
            this.LIZ.LIZIZ.setOffsetY(textTemplateParamLIZIZ.getPosition().get(1).floatValue());
            this.LIZ.LIZIZ.setScale(textTemplateParamLIZIZ.getScale().get(0).floatValue());
            this.LIZ.LIZIZ.setTextList(textTemplateParamLIZIZ.getTextList());
            TextTemplateStickerModel textTemplateStickerModel2 = this.LIZ.LIZIZ;
            TextContent textContent2 = (TextContent) CollectionsKt___CollectionsKt.firstOrNull((List) textTemplateParamLIZIZ.getTextList());
            if (textContent2 != null) {
                value = textContent2.getValue();
            } else {
                value = null;
            }
            textTemplateStickerModel2.setTemplateText(value);
            if (z2) {
                this.LIZ.LIZIZ.setRotation(textTemplateParamLIZIZ.getRotation());
            }
            for (TextContent textContent3 : textTemplateParamLIZIZ.getTextList()) {
                if ((this.LIZ.LIZIZ.getTemplateTextModes().get(Integer.valueOf(textContent3.getIndex())) == null || z2) && (textParams = textTemplateParamLIZIZ.getTextList().get(textContent3.getIndex()).getTextParams()) != null) {
                    Integer numLIZ = textParams.LIZ();
                    if (numLIZ != null) {
                        this.LIZ.LIZIZ.getTemplateAlignModes().put(Integer.valueOf(textContent3.getIndex()), Integer.valueOf(numLIZ.intValue()));
                    }
                    String strLIZLLL = textParams.LIZLLL();
                    if (strLIZLLL != null) {
                        this.LIZ.LIZIZ.getTemplateFontTypes().put(Integer.valueOf(textContent3.getIndex()), IOUtils.getFileName(strLIZLLL));
                    }
                    ArrayList<Float> arrayListLJFF = textParams.LJFF();
                    if (arrayListLJFF != null) {
                        this.LIZ.LIZIZ.getTemplateTextColors().put(Integer.valueOf(textContent3.getIndex()), Integer.valueOf((int) NLEEditorJniJNI.NLEStyText_RGBA2ARGB(arrayListLJFF)));
                    }
                }
                textContent3.setWidth((((textContent3.getBoundingBox().get(2).floatValue() - textContent3.getBoundingBox().get(0).floatValue()) * f) * 0.5f) / textTemplateParamLIZIZ.getScale().get(0).floatValue());
                textContent3.setHeight((((textContent3.getBoundingBox().get(3).floatValue() - textContent3.getBoundingBox().get(1).floatValue()) * f2) * 0.5f) / textTemplateParamLIZIZ.getScale().get(1).floatValue());
                textContent3.setMarginTop((int) ((C733960Sjv.LIZIZ(textContent3.getBoundingBox().get(3).floatValue(), i) - C733960Sjv.LIZIZ(textTemplateParamLIZIZ.getBoundingBox().get(3).floatValue(), i)) / textTemplateParamLIZIZ.getScale().get(1).floatValue()));
                if (C0S4R.LIZ()) {
                    int iLIZ = (int) ((C733960Sjv.LIZ(textContent3.getBoundingBox().get(0).floatValue(), iIntValue) - C733960Sjv.LIZ(textTemplateParamLIZIZ.getBoundingBox().get(0).floatValue(), iIntValue)) / textTemplateParamLIZIZ.getScale().get(0).floatValue());
                    C734710Sl8 c734710Sl8 = this.LIZJ.g;
                    if (c734710Sl8 != null) {
                        numberValueOf = Float.valueOf(c734710Sl8.LJ());
                    } else {
                        numberValueOf = 0;
                    }
                    textContent3.setMarginLeft(iLIZ - numberValueOf.intValue());
                } else {
                    textContent3.setMarginLeft((int) ((C733960Sjv.LIZ(textContent3.getBoundingBox().get(0).floatValue(), iIntValue) - C733960Sjv.LIZ(textTemplateParamLIZIZ.getBoundingBox().get(0).floatValue(), iIntValue)) / textTemplateParamLIZIZ.getScale().get(0).floatValue()));
                }
            }
            LJJIII().LJIJJ();
            return;
        }
        this.LIZ.LIZIZ.setWidth(0.0f);
        this.LIZ.LIZIZ.setHeight(0.0f);
        LJJIII().LJIJJ();
    }

    @Override // X.AbstractC733370Siy
    public final void LJIJJ(float f, float f2, float f3, float f4, boolean z, boolean z2, float f5, float f6) {
        C733290Siq c733290Siq = this.LIZ.LIZ;
        if (!c733290Siq.LJJIIJZLJL || !z2) {
            f3 = 0.0f;
        }
        if (!c733290Siq.LJJIIZ || !z2) {
            f4 = 0.0f;
        }
        if (z && C0S4R.LIZ()) {
            if (this.LIZIZ == null) {
                return;
            }
            TextTemplateStickerModel textTemplateStickerModel = this.LIZ.LIZIZ;
            textTemplateStickerModel.setScale(textTemplateStickerModel.getScale() * f6);
            textTemplateStickerModel.setRotation(textTemplateStickerModel.getRotation() - f5);
            LJJIII().LJIJJ();
            this.LIZIZ.LJIIJJI().invoke(Integer.valueOf(textTemplateStickerModel.getIndex()), textTemplateStickerModel, Boolean.valueOf(z), this.LIZJ.j, Boolean.valueOf(!this.LIZ.LIZ.LJJIJLIJ));
        } else if (z2) {
            LJIIIZ(f3, f4);
        } else {
            if (this.LIZIZ == null) {
                return;
            }
            TextTemplateStickerModel textTemplateStickerModel2 = this.LIZ.LIZIZ;
            textTemplateStickerModel2.setScale(textTemplateStickerModel2.getScale() * f6);
            textTemplateStickerModel2.setRotation(textTemplateStickerModel2.getRotation() - f5);
            LJJIII().LJIJJ();
            this.LIZIZ.LJIIJJI().invoke(Integer.valueOf(textTemplateStickerModel2.getIndex()), textTemplateStickerModel2, Boolean.valueOf(z), this.LIZJ.j, Boolean.valueOf(!this.LIZ.LIZ.LJJIJLIJ));
        }
        this.LJII.onNext(this.LIZJ);
    }
}
