package com.ss.android.ugc.aweme.tools.infini.cover.newtext;

import X.C1372660liP;
import X.C2274291DtI;
import X.C732290ShE;
import X.C733600SjL;
import X.C734010Sk0;
import X.C741000SvH;
import X.C762210ToO;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class NewCoverTextRootComponent$sceneActions$1$8 extends FunctionReferenceImpl implements Function6<Integer, Integer, Integer, String, String, String, Unit> {
    public NewCoverTextRootComponent$sceneActions$1$8(Object obj) {
        super(6, obj, NewCoverTextRootComponent.class, "changeTextStyle", "changeTextStyle(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function6
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3, String str, String str2, String str3) {
        invoke2(num, num2, num3, str, str2, str3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Integer num, Integer num2, Integer num3, String str, String str2, String str3) {
        TextTemplateStickerModel textTemplateStickerModel;
        C734010Sk0 c734010Sk0E0;
        Integer num4;
        Integer num5;
        Integer num6;
        String str4;
        Effect effect;
        C734010Sk0 c734010Sk0E02;
        Integer num7;
        Integer num8;
        Integer num9;
        String str5;
        Map<Integer, String> templateFontTypes;
        Map<Integer, Integer> templateTextColors;
        Map<Integer, Integer> templateAlignModes;
        Map<Integer, Integer> templateTextModes;
        Integer num10;
        Integer num11;
        C732290ShE c732290ShE;
        NewCoverTextRootComponent newCoverTextRootComponent = (NewCoverTextRootComponent) this.receiver;
        C733600SjL c733600SjL = newCoverTextRootComponent.x;
        if (c733600SjL != null && (c732290ShE = c733600SjL.L) != null) {
            textTemplateStickerModel = c732290ShE.LIZIZ;
        } else {
            textTemplateStickerModel = null;
        }
        if (ADVEditorExtKt.LJ(c733600SjL) && num3 != null) {
            INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = newCoverTextRootComponent.A0().r5().getEditor().LJIILJJIL();
            C733600SjL c733600SjL2 = newCoverTextRootComponent.x;
            Intrinsics.checkNotNull(c733600SjL2);
            BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(c733600SjL2.L.LIZIZ.getUuid());
            if ((baseStickerParamsLJIJI instanceof TextTemplateParams) && Intrinsics.areEqual(((TextTemplateParams) baseStickerParamsLJIJI).p.get(0), Boolean.TRUE) && (newCoverTextRootComponent.C.isEmpty() || (((num10 = (Integer) newCoverTextRootComponent.C.get(0)) != null && num10.intValue() == 0) || ((num11 = (Integer) newCoverTextRootComponent.C.get(0)) != null && num11.intValue() == 3)))) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118afd, C2274291DtI.LJFF(newCoverTextRootComponent));
            }
        }
        if (num != null) {
            int iIntValue = num.intValue();
            newCoverTextRootComponent.C.put(0, Integer.valueOf(iIntValue));
            if (textTemplateStickerModel != null && (templateTextModes = textTemplateStickerModel.getTemplateTextModes()) != null) {
                templateTextModes.put(0, Integer.valueOf(iIntValue));
            }
            newCoverTextRootComponent.f13246J.LIZ.storeInt("last_cover_edit_last_style", C741000SvH.LIZJ[iIntValue].getFlag());
        }
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            newCoverTextRootComponent.E.put(0, Integer.valueOf(iIntValue2));
            if (textTemplateStickerModel != null && (templateAlignModes = textTemplateStickerModel.getTemplateAlignModes()) != null) {
                templateAlignModes.put(0, Integer.valueOf(iIntValue2));
            }
            newCoverTextRootComponent.f13246J.LIZ.storeInt("last_cover_edit_last_align", C741000SvH.LIZLLL[iIntValue2].intValue());
        }
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            newCoverTextRootComponent.D.put(0, Integer.valueOf(iIntValue3));
            if (textTemplateStickerModel != null && (templateTextColors = textTemplateStickerModel.getTemplateTextColors()) != null) {
                templateTextColors.put(0, Integer.valueOf(iIntValue3));
            }
            newCoverTextRootComponent.f13246J.LIZ.storeInt("last_cover_edit_last_color", iIntValue3);
        }
        if (str != null) {
            newCoverTextRootComponent.F.put(0, str);
            if (textTemplateStickerModel != null && (templateFontTypes = textTemplateStickerModel.getTemplateFontTypes()) != null) {
                templateFontTypes.put(0, str);
            }
        }
        if (str2 != null) {
            newCoverTextRootComponent.H = str2;
        }
        if (str3 != null) {
            newCoverTextRootComponent.I = str3;
        }
        C1372660liP c1372660liP = newCoverTextRootComponent.z;
        if (c1372660liP != null && (effect = c1372660liP.LIZ) != null && C762210ToO.LIZ(effect)) {
            C733600SjL c733600SjL3 = newCoverTextRootComponent.x;
            if (c733600SjL3 != null && (c734010Sk0E02 = newCoverTextRootComponent.E0()) != null) {
                if (!newCoverTextRootComponent.C.isEmpty()) {
                    num7 = (Integer) newCoverTextRootComponent.C.get(0);
                } else {
                    num7 = null;
                }
                if (!newCoverTextRootComponent.D.isEmpty()) {
                    num8 = (Integer) newCoverTextRootComponent.D.get(0);
                } else {
                    num8 = null;
                }
                if (!newCoverTextRootComponent.E.isEmpty()) {
                    num9 = (Integer) newCoverTextRootComponent.E.get(0);
                } else {
                    num9 = null;
                }
                if (!newCoverTextRootComponent.F.isEmpty()) {
                    str5 = (String) newCoverTextRootComponent.F.get(0);
                } else {
                    str5 = null;
                }
                c734010Sk0E02.t0(c733600SjL3, num7, num8, num9, str5);
            }
        } else {
            C733600SjL c733600SjL4 = newCoverTextRootComponent.x;
            if (c733600SjL4 != null && (c734010Sk0E0 = newCoverTextRootComponent.E0()) != null) {
                if (!newCoverTextRootComponent.C.isEmpty()) {
                    num4 = (Integer) newCoverTextRootComponent.C.get(0);
                } else {
                    num4 = null;
                }
                if (!newCoverTextRootComponent.D.isEmpty()) {
                    num5 = (Integer) newCoverTextRootComponent.D.get(0);
                } else {
                    num5 = null;
                }
                if (!newCoverTextRootComponent.E.isEmpty()) {
                    num6 = (Integer) newCoverTextRootComponent.E.get(0);
                } else {
                    num6 = null;
                }
                if (true ^ newCoverTextRootComponent.F.isEmpty()) {
                    str4 = (String) newCoverTextRootComponent.F.get(0);
                } else {
                    str4 = null;
                }
                c734010Sk0E0.sm0(c733600SjL4, 0, num4, num5, num6, str4);
            }
        }
        if (newCoverTextRootComponent.x == null && num == null && num2 == null && num3 == null && str != null && str2 != null && str3 != null) {
            String string = C2274291DtI.LJFF(newCoverTextRootComponent).getString(R.string.__res_0x7f11719a);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = C2274291DtI.LJFF(newCoverTextRootComponent).getString(R.string.__res_0x7f11719a);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            newCoverTextRootComponent.Q0(null, null, string, string2);
        }
    }
}
