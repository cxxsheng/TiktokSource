package com.ss.android.ugc.gamora.editor.sticker.texttemplate;

import X.AbstractC737950SqM;
import X.C732290ShE;
import X.C733600SjL;
import X.C734030Sk2;
import X.C759160TjT;
import X.InterfaceC1360550lOs;
import X.InterfaceC709600Rlj;
import X.InterfaceC737490Spc;
import Y.AComparatorS70S0000000_17;
import android.graphics.Point;
import android.graphics.RectF;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.BaseTextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.text.TextStickerInputLayoutV3;
import com.ss.android.ugc.aweme.sticker.text.VideoTextStickerInputLayoutV3;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS174S0400000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ITextTemplateStickerController$initLayout$1 implements InterfaceC1360550lOs {
    public Effect LIZ;
    public final /* synthetic */ AbstractC737950SqM LIZIZ;
    public final /* synthetic */ TextStickerInputLayoutV3 LIZJ;

    @Override // X.InterfaceC1360550lOs
    public final void LJ() {
        this.LIZIZ.LIZJ();
        this.LIZJ.setCurEffect(null);
        this.LIZJ.LJJIJIIJIL();
        this.LIZJ.LJJIL(true);
    }

    @Override // X.InterfaceC1360550lOs
    public final void LJFF() {
        this.LIZIZ.LIZJ();
        this.LIZJ.setCurEffect(null);
        this.LIZJ.LJJIJIIJIL();
        this.LIZJ.LJJIL(true);
    }

    @Override // X.InterfaceC1360550lOs
    public final void LIZLLL(boolean z) {
        this.LIZIZ.LJIIJ(z);
    }

    @Override // X.InterfaceC1360550lOs
    public final void LIZJ(Point center) {
        Intrinsics.checkNotNullParameter(center, "center");
        AbstractC737950SqM abstractC737950SqM = this.LIZIZ;
        abstractC737950SqM.getClass();
        abstractC737950SqM.LJIIIIZZ();
        abstractC737950SqM.LJIIIZ();
    }

    public ITextTemplateStickerController$initLayout$1(AbstractC737950SqM abstractC737950SqM, VideoTextStickerInputLayoutV3 videoTextStickerInputLayoutV3) {
        this.LIZIZ = abstractC737950SqM;
        this.LIZJ = videoTextStickerInputLayoutV3;
    }

    @Override // X.InterfaceC1360550lOs
    public final void LIZIZ(int i, String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZIZ.LJIIJJI(i, content);
    }

    @Override // X.InterfaceC1360550lOs
    public final void LIZ(final Effect effect, final EffectCategoryModel category, final Map<Integer, String> content) {
        int i;
        C732290ShE c732290ShE;
        Object obj;
        Intrinsics.checkNotNullParameter(effect, "effect");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(content, "content");
        C733600SjL c733600SjL = this.LIZIZ.LIZLLL;
        if (c733600SjL != null) {
            Intrinsics.checkNotNull(c733600SjL);
            if (Intrinsics.areEqual(c733600SjL.L.LIZIZ.getEffectID(), effect.getEffectId())) {
                InterfaceC709600Rlj interfaceC709600Rlj = this.LIZIZ.LJFF;
                String str = ProfileManager.VERSION;
                if (interfaceC709600Rlj != null) {
                    Pair[] pairArr = new Pair[2];
                    pairArr[0] = TuplesKt.to("cancel_method", "click_template");
                    if (!Intrinsics.areEqual(this.LIZIZ.LJFF(), Boolean.TRUE)) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    pairArr[1] = TuplesKt.to("is_multi_lines_template", obj);
                    i = 2;
                    interfaceC709600Rlj.onTextTemplateEvent("text_template_cancel", effect, category, MapsKt__MapsKt.mapOf(pairArr), null);
                } else {
                    i = 2;
                }
                AbstractC737950SqM abstractC737950SqM = this.LIZIZ;
                C733600SjL c733600SjL2 = abstractC737950SqM.LIZLLL;
                if (c733600SjL2 != null && (c732290ShE = c733600SjL2.L) != null && c732290ShE.LIZIZ != null) {
                    abstractC737950SqM.LIZJ();
                }
                this.LIZJ.setCurEffect(null);
                this.LIZJ.LJJIJIIJIL();
                this.LIZJ.LJJIL(true);
                InterfaceC709600Rlj interfaceC709600Rlj2 = this.LIZIZ.LJFF;
                if (interfaceC709600Rlj2 != null) {
                    Pair[] pairArr2 = new Pair[i];
                    pairArr2[0] = TuplesKt.to("cancel_method", "click_template");
                    if (!Intrinsics.areEqual(this.LIZIZ.LJFF(), Boolean.TRUE)) {
                        str = "0";
                    }
                    pairArr2[1] = TuplesKt.to("is_multi_lines_template", str);
                    interfaceC709600Rlj2.onTextTemplateEvent("text_template_cancel", effect, category, MapsKt__MapsKt.mapOf(pairArr2), null);
                    return;
                }
                return;
            }
        }
        this.LIZJ.LJJJI(1, effect);
        this.LIZ = effect;
        TextTemplateEffectHelper textTemplateEffectHelper = (TextTemplateEffectHelper) this.LIZIZ.LJ.getValue();
        ALambdaS174S0400000_17 aLambdaS174S0400000_17 = new ALambdaS174S0400000_17(this.LIZJ, effect, this.LIZIZ, category, 6);
        ALambdaS490S0200000_17 aLambdaS490S0200000_17 = new ALambdaS490S0200000_17(this.LIZJ, effect, 423);
        final TextStickerInputLayoutV3 textStickerInputLayoutV3 = this.LIZJ;
        final AbstractC737950SqM abstractC737950SqM2 = this.LIZIZ;
        textTemplateEffectHelper.LIZIZ(effect, aLambdaS174S0400000_17, aLambdaS490S0200000_17, new Function4<Effect, String, List<String>, List<String>, Unit>() { // from class: com.ss.android.ugc.gamora.editor.sticker.texttemplate.ITextTemplateStickerController$initLayout$1$onClickTemplate$4
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(Effect effect2, String str2, List<String> list, List<String> list2) {
                String presetUUIDs;
                String str3;
                C732290ShE c732290ShE2;
                TextTemplateStickerModel textTemplateStickerModel;
                InterfaceC737490Spc interfaceC737490Spc;
                C732290ShE c732290ShE3;
                TextTemplateStickerModel textTemplateStickerModel2;
                String dependString = str2;
                List<String> resId = list;
                List<String> resPath = list2;
                Intrinsics.checkNotNullParameter(effect2, "<unused var>");
                Intrinsics.checkNotNullParameter(dependString, "dependString");
                Intrinsics.checkNotNullParameter(resId, "resId");
                Intrinsics.checkNotNullParameter(resPath, "resPath");
                if (textStickerInputLayoutV3.getTabState() == BaseTextStickerInputLayoutV3.TabState.TEMPLATE && Intrinsics.areEqual(this.LIZ, effect)) {
                    C733600SjL c733600SjL3 = abstractC737950SqM2.LIZLLL;
                    Boolean boolValueOf = null;
                    if (c733600SjL3 != null && (c732290ShE3 = c733600SjL3.L) != null && (textTemplateStickerModel2 = c732290ShE3.LIZIZ) != null) {
                        presetUUIDs = textTemplateStickerModel2.getPresetUUIDs();
                    } else {
                        presetUUIDs = null;
                    }
                    AbstractC737950SqM abstractC737950SqM3 = abstractC737950SqM2;
                    if (abstractC737950SqM3.LIZLLL != null) {
                        abstractC737950SqM3.LIZJ();
                    }
                    abstractC737950SqM2.LJII(textStickerInputLayoutV3.getEditTextSticker());
                    C734030Sk2 c734030Sk2 = new C734030Sk2(effect, category, dependString, resId, resPath, content, presetUUIDs);
                    c734030Sk2.LJII = textStickerInputLayoutV3.getOriginLayer();
                    AbstractC737950SqM abstractC737950SqM4 = abstractC737950SqM2;
                    abstractC737950SqM4.getClass();
                    if (!abstractC737950SqM4.LIZ.invoke().booleanValue()) {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114e59, abstractC737950SqM4.LIZIZ);
                    } else {
                        abstractC737950SqM4.LIZLLL(c734030Sk2);
                    }
                    textStickerInputLayoutV3.setCurEffect(effect);
                    textStickerInputLayoutV3.setCurrentCategoryResponse(category);
                    textStickerInputLayoutV3.LJJIL(false);
                    AbstractC737950SqM abstractC737950SqM5 = abstractC737950SqM2;
                    C733600SjL c733600SjL4 = abstractC737950SqM5.LIZLLL;
                    if (c733600SjL4 != null) {
                        EffectCategoryModel effectCategoryModel = category;
                        TextStickerInputLayoutV3 textStickerInputLayoutV32 = textStickerInputLayoutV3;
                        Map<Integer, String> map = content;
                        c733600SjL4.L.LIZIZ.setTabId(effectCategoryModel.getId());
                        RectF rectFLJJJJIZL = c733600SjL4.LJJJJIZL();
                        InterfaceC737490Spc interfaceC737490Spc2 = abstractC737950SqM5.LIZJ;
                        if (interfaceC737490Spc2 != null) {
                            boolValueOf = Boolean.valueOf(interfaceC737490Spc2.LIZJ());
                        }
                        if (C759160TjT.LIZLLL(boolValueOf) && ((interfaceC737490Spc = abstractC737950SqM5.LIZJ) == null || (rectFLJJJJIZL = interfaceC737490Spc.LIZ(c733600SjL4)) == null)) {
                            rectFLJJJJIZL = c733600SjL4.LJJJJIZL();
                        }
                        textStickerInputLayoutV32.LJJIIZ(rectFLJJJJIZL);
                        List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(c733600SjL4.L.LIZIZ.getTextList(), new AComparatorS70S0000000_17(34));
                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSortedWith, 10));
                        Iterator it = listSortedWith.iterator();
                        while (it.hasNext()) {
                            arrayList.add(((TextContent) it.next()).getBoundingBox());
                        }
                        textStickerInputLayoutV32.LJJIIZI(rectFLJJJJIZL, arrayList);
                        String str4 = map.get(0);
                        if (str4 == null) {
                            str4 = c733600SjL4.L.LIZIZ.getTextMap().get(0);
                        }
                        textStickerInputLayoutV32.LJJIJ(str4);
                    }
                    C733600SjL c733600SjL5 = abstractC737950SqM2.LIZLLL;
                    if (c733600SjL5 != null && (c732290ShE2 = c733600SjL5.L) != null && (textTemplateStickerModel = c732290ShE2.LIZIZ) != null) {
                        textStickerInputLayoutV3.LJJIJIL(textTemplateStickerModel.getTemplateAlignModes().get(0), textTemplateStickerModel.getTemplateTextColors().get(0), textTemplateStickerModel.getTemplateTextModes().get(0), textTemplateStickerModel.getTemplateFontTypes().get(0));
                    }
                    AbstractC737950SqM abstractC737950SqM6 = abstractC737950SqM2;
                    InterfaceC709600Rlj interfaceC709600Rlj3 = abstractC737950SqM6.LJFF;
                    if (interfaceC709600Rlj3 != null) {
                        Effect effect3 = effect;
                        EffectCategoryModel effectCategoryModel2 = category;
                        if (Intrinsics.areEqual(abstractC737950SqM6.LJFF(), Boolean.TRUE)) {
                            str3 = ProfileManager.VERSION;
                        } else {
                            str3 = "0";
                        }
                        interfaceC709600Rlj3.onTextTemplateEvent("click_text_template", effect3, effectCategoryModel2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("is_multi_lines_template", str3)), null);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }
}
