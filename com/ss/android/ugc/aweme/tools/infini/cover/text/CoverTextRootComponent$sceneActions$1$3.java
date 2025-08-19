package com.ss.android.ugc.aweme.tools.infini.cover.text;

import X.C0T36;
import X.C1371380lgL;
import X.C1372660liP;
import X.C2274291DtI;
import X.C724810SOm;
import X.C732290ShE;
import X.C733600SjL;
import X.C734010Sk0;
import X.C734700Sl7;
import X.C736350Snm;
import X.C744450T2a;
import X.C762210ToO;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.template.v2.render.TextTemplateStickerRenderV2;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class CoverTextRootComponent$sceneActions$1$3 extends FunctionReferenceImpl implements Function4<Integer, Integer, Integer, String, Unit> {
    public CoverTextRootComponent$sceneActions$1$3(Object obj) {
        super(4, obj, CoverTextRootComponent.class, "changeTextStyle", "changeTextStyle(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function4
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, Integer num2, Integer num3, String str) {
        invoke2(num, num2, num3, str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Integer num, Integer num2, Integer num3, String str) {
        TextTemplateStickerModel textTemplateStickerModel;
        boolean z;
        C734010Sk0 c734010Sk0I0;
        Integer num4;
        Integer num5;
        Integer num6;
        String str2;
        Integer num7;
        C1372660liP c1372660liP;
        Effect effect;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV2;
        C734700Sl7 c734700Sl7LJJIII;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV22;
        ViewGroup viewGroupLJIJJ;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        InterfaceC733950Sju interfaceC733950SjuXw02;
        C734010Sk0 c734010Sk0I02;
        Integer num8;
        Integer num9;
        Integer num10;
        String str3;
        Integer num11;
        Effect effect2;
        String resourceId;
        String resourceId2;
        Map<Integer, String> templateFontTypes;
        Map<Integer, Integer> templateTextColors;
        Map<Integer, Integer> templateAlignModes;
        Map<Integer, Integer> templateTextModes;
        Integer num12;
        Integer num13;
        C732290ShE c732290ShE;
        CoverTextRootComponent coverTextRootComponent = (CoverTextRootComponent) this.receiver;
        C733600SjL c733600SjL = coverTextRootComponent.r;
        ViewGroup viewGroupLJIJJ2 = null;
        if (c733600SjL != null && (c732290ShE = c733600SjL.L) != null) {
            textTemplateStickerModel = c732290ShE.LIZIZ;
        } else {
            textTemplateStickerModel = null;
        }
        if (ADVEditorExtKt.LJ(c733600SjL) && num3 != null) {
            INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = coverTextRootComponent.B0().r5().getEditor().LJIILJJIL();
            C733600SjL c733600SjL2 = coverTextRootComponent.r;
            Intrinsics.checkNotNull(c733600SjL2);
            BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(c733600SjL2.L.LIZIZ.getUuid());
            if ((baseStickerParamsLJIJI instanceof TextTemplateParams) && Intrinsics.areEqual(((TextTemplateParams) baseStickerParamsLJIJI).p.get(0), Boolean.TRUE) && (coverTextRootComponent.v.isEmpty() || (((num12 = (Integer) coverTextRootComponent.v.get(0)) != null && num12.intValue() == 0) || ((num13 = (Integer) coverTextRootComponent.v.get(0)) != null && num13.intValue() == 3)))) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118afd, C2274291DtI.LJFF(coverTextRootComponent));
            }
        }
        if (num != null) {
            int iIntValue = num.intValue();
            coverTextRootComponent.v.put(0, Integer.valueOf(iIntValue));
            if (textTemplateStickerModel != null && (templateTextModes = textTemplateStickerModel.getTemplateTextModes()) != null) {
                templateTextModes.put(0, Integer.valueOf(iIntValue));
            }
            coverTextRootComponent.A.LIZ.storeInt("last_cover_edit_last_style", C744450T2a.LIZ[iIntValue].getFlag());
        }
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            coverTextRootComponent.x.put(0, Integer.valueOf(iIntValue2));
            if (textTemplateStickerModel != null && (templateAlignModes = textTemplateStickerModel.getTemplateAlignModes()) != null) {
                templateAlignModes.put(0, Integer.valueOf(iIntValue2));
            }
            coverTextRootComponent.A.LIZ.storeInt("last_cover_edit_last_align", C744450T2a.LIZIZ[iIntValue2].intValue());
        }
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            coverTextRootComponent.w.put(0, Integer.valueOf(iIntValue3));
            if (textTemplateStickerModel != null && (templateTextColors = textTemplateStickerModel.getTemplateTextColors()) != null) {
                templateTextColors.put(0, Integer.valueOf(iIntValue3));
            }
            coverTextRootComponent.A.LIZ.storeInt("last_cover_edit_last_color", iIntValue3);
        }
        if (str != null) {
            coverTextRootComponent.y.put(0, str);
            if (textTemplateStickerModel != null && (templateFontTypes = textTemplateStickerModel.getTemplateFontTypes()) != null) {
                templateFontTypes.put(0, str);
            }
            if (C724810SOm.LIZ()) {
                C0T36.LJIIIIZZ().getClass();
                C1371380lgL c1371380lgLLJ = C0T36.LJ(str);
                if (c1371380lgLLJ != null) {
                    String str4 = "";
                    if (textTemplateStickerModel != null) {
                        List<String> dependResPathList = textTemplateStickerModel.getDependResPathList();
                        if (dependResPathList != null) {
                            if (dependResPathList.size() == 0) {
                                String str5 = c1371380lgLLJ.LJIIJJI;
                                if (str5 == null) {
                                    str5 = "";
                                }
                                dependResPathList.add(str5);
                            } else {
                                String str6 = c1371380lgLLJ.LJIIJJI;
                                if (str6 == null) {
                                    str6 = "";
                                }
                                dependResPathList.set(0, str6);
                            }
                        }
                        List<String> dependResIDList = textTemplateStickerModel.getDependResIDList();
                        if (dependResIDList != null) {
                            if (dependResIDList.size() == 0) {
                                Effect effect3 = c1371380lgLLJ.LJIILIIL;
                                if (effect3 != null && (resourceId2 = effect3.getResourceId()) != null) {
                                    str4 = resourceId2;
                                }
                                dependResIDList.add(str4);
                            } else {
                                Effect effect4 = c1371380lgLLJ.LJIILIIL;
                                if (effect4 != null && (resourceId = effect4.getResourceId()) != null) {
                                    str4 = resourceId;
                                }
                                dependResIDList.set(0, str4);
                            }
                        }
                    }
                }
            }
        }
        C1372660liP c1372660liP2 = coverTextRootComponent.f13258t;
        if (c1372660liP2 != null && (effect2 = c1372660liP2.LIZ) != null && C762210ToO.LIZ(effect2)) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            C733600SjL c733600SjL3 = coverTextRootComponent.r;
            if (c733600SjL3 != null && (c734010Sk0I02 = coverTextRootComponent.I0()) != null) {
                if (!coverTextRootComponent.v.isEmpty()) {
                    num8 = (Integer) coverTextRootComponent.v.get(0);
                } else {
                    num8 = null;
                }
                if ((!coverTextRootComponent.w.isEmpty()) && ((num11 = (Integer) coverTextRootComponent.w.get(0)) == null || num11.intValue() != -1)) {
                    num9 = (Integer) coverTextRootComponent.w.get(0);
                } else {
                    num9 = null;
                }
                if (!coverTextRootComponent.x.isEmpty()) {
                    num10 = (Integer) coverTextRootComponent.x.get(0);
                } else {
                    num10 = null;
                }
                if (!coverTextRootComponent.y.isEmpty()) {
                    str3 = (String) coverTextRootComponent.y.get(0);
                } else {
                    str3 = null;
                }
                c734010Sk0I02.t0(c733600SjL3, num8, num9, num10, str3);
            }
        } else {
            C733600SjL c733600SjL4 = coverTextRootComponent.r;
            if (c733600SjL4 != null && (c734010Sk0I0 = coverTextRootComponent.I0()) != null) {
                if (!coverTextRootComponent.x.isEmpty()) {
                    num4 = (Integer) coverTextRootComponent.v.get(0);
                } else {
                    num4 = null;
                }
                if ((!coverTextRootComponent.w.isEmpty()) && ((num7 = (Integer) coverTextRootComponent.w.get(0)) == null || num7.intValue() != -1)) {
                    num5 = (Integer) coverTextRootComponent.w.get(0);
                } else {
                    num5 = null;
                }
                if (!coverTextRootComponent.x.isEmpty()) {
                    num6 = (Integer) coverTextRootComponent.x.get(0);
                } else {
                    num6 = null;
                }
                if (!coverTextRootComponent.y.isEmpty()) {
                    str2 = (String) coverTextRootComponent.y.get(0);
                } else {
                    str2 = null;
                }
                c734010Sk0I0.sm0(c733600SjL4, 0, num4, num5, num6, str2);
            }
        }
        C733600SjL c733600SjL5 = coverTextRootComponent.r;
        if ((c733600SjL5 != null && CoverExtKt.LJIIL(c733600SjL5)) || ((c1372660liP = coverTextRootComponent.f13258t) != null && (effect = c1372660liP.LIZ) != null && C762210ToO.LIZ(effect))) {
            C733600SjL c733600SjL6 = coverTextRootComponent.r;
            if (c733600SjL6 != null && (textTemplateStickerRenderV22 = c733600SjL6.L0) != null) {
                C736350Snm c736350Snm = C736350Snm.LIZ;
                InterfaceC732660Shp editStickerServiceApi = coverTextRootComponent.z0().hf0().getEditStickerServiceApi();
                if (editStickerServiceApi != null && (interfaceC733950SjuXw02 = editStickerServiceApi.Xw0()) != null) {
                    viewGroupLJIJJ = interfaceC733950SjuXw02.LJIJJ();
                } else {
                    viewGroupLJIJJ = null;
                }
                c736350Snm.getClass();
                int iLJ = C736350Snm.LJ(viewGroupLJIJJ);
                InterfaceC732660Shp editStickerServiceApi2 = coverTextRootComponent.z0().hf0().getEditStickerServiceApi();
                if (editStickerServiceApi2 != null && (interfaceC733950SjuXw0 = editStickerServiceApi2.Xw0()) != null) {
                    viewGroupLJIJJ2 = interfaceC733950SjuXw0.LJIJJ();
                }
                textTemplateStickerRenderV22.LJJIIJ(iLJ, C736350Snm.LIZJ(viewGroupLJIJJ2), coverTextRootComponent.E0(), TextTemplateStickerTransformOpt.LIZ(), false);
            }
            C733600SjL c733600SjL7 = coverTextRootComponent.r;
            if (c733600SjL7 != null && (textTemplateStickerRenderV2 = c733600SjL7.L0) != null && (c734700Sl7LJJIII = textTemplateStickerRenderV2.LJJIII()) != null) {
                c734700Sl7LJJIII.invalidate();
            }
        }
    }
}
