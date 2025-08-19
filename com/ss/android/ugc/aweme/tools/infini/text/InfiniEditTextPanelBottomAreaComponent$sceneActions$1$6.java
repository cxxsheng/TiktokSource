package com.ss.android.ugc.aweme.tools.infini.text;

import X.C098S;
import X.C0S4R;
import X.C0SFP;
import X.C0SIO;
import X.C0SPH;
import X.C0T2U;
import X.C0T36;
import X.C1371380lgL;
import X.C2274291DtI;
import X.C2311791FUg;
import X.C2311811FUi;
import X.C692300Qyv;
import X.C724810SOm;
import X.C727510SYw;
import X.C732290ShE;
import X.C733600SjL;
import X.C734130SkC;
import X.C736350Snm;
import X.C738060SqX;
import X.C739640St5;
import X.C744450T2a;
import X.InterfaceC679790Qek;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC738050SqW;
import X.InterfaceC740560SuZ;
import com.bytedance.ies.nle.editor_jni.INLEStickerRuntime;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.adveditor.ADVEditorExtKt;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.template.v2.render.TextTemplateStickerRenderV2;
import com.ss.android.ugc.aweme.services.composer.feature.settings.ISettingsItem;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.text.util.TextMobUtilKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.tools.sticker.container.StickerContainer;
import com.ss.android.ugc.tools.sticker.text.TextStickerModel;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import com.ss.ugc.aweme.creation.settings.CameraSettingsKey;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniEditTextPanelBottomAreaComponent$sceneActions$1$6 extends FunctionReferenceImpl implements Function4<Integer, Integer, Integer, String, Unit> {
    public InfiniEditTextPanelBottomAreaComponent$sceneActions$1$6(Object obj) {
        super(4, obj, InfiniEditTextPanelBottomAreaComponent.class, "changeTextStyle", "changeTextStyle(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", 0);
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
        InterfaceC679790Qek interfaceC679790QekI0;
        C692300Qyv c692300QyvY6;
        C733600SjL c733600SjL;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV2;
        C733600SjL c733600SjL2;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV22;
        StickerContainer container;
        StickerContainer container2;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        InterfaceC733950Sju interfaceC733950SjuXw02;
        TextTemplateStickerRenderV2 textTemplateStickerRenderV23;
        Integer num4;
        Integer num5;
        Integer num6;
        String str2;
        Integer num7;
        C0SFP c0sfpLLIILII;
        TextStickerModel textStickerModel;
        C692300Qyv c692300QyvY62;
        String resourceId;
        String resourceId2;
        Map<Integer, String> templateFontTypes;
        String str3;
        C0SFP c0sfpLLIILII2;
        TextStickerModel textStickerModel2;
        C692300Qyv c692300QyvY63;
        ISettingsItem settingItem;
        Map<Integer, Integer> templateTextColors;
        String str4;
        C0SFP c0sfpLLIILII3;
        TextStickerModel textStickerModel3;
        C692300Qyv c692300QyvY64;
        Map<Integer, Integer> templateAlignModes;
        String str5;
        C0SFP c0sfpLLIILII4;
        TextStickerModel textStickerModel4;
        C692300Qyv c692300QyvY65;
        Map<Integer, Integer> templateTextModes;
        C732290ShE c732290ShE;
        Integer num8;
        Integer num9;
        InfiniEditTextPanelBottomAreaComponent infiniEditTextPanelBottomAreaComponent = (InfiniEditTextPanelBottomAreaComponent) this.receiver;
        if (ADVEditorExtKt.LJ(infiniEditTextPanelBottomAreaComponent.G) && num3 != null) {
            INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = infiniEditTextPanelBottomAreaComponent.V0().r5().getEditor().LJIILJJIL();
            C733600SjL c733600SjL3 = infiniEditTextPanelBottomAreaComponent.G;
            Intrinsics.checkNotNull(c733600SjL3);
            BaseStickerParams baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(c733600SjL3.L.LIZIZ.getUuid());
            if ((baseStickerParamsLJIJI instanceof TextTemplateParams) && Intrinsics.areEqual(((TextTemplateParams) baseStickerParamsLJIJI).p.get(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N)), Boolean.TRUE) && (infiniEditTextPanelBottomAreaComponent.I.isEmpty() || (((num8 = (Integer) infiniEditTextPanelBottomAreaComponent.I.get(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N))) != null && num8.intValue() == 0) || ((num9 = (Integer) infiniEditTextPanelBottomAreaComponent.I.get(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N))) != null && num9.intValue() == 3)))) {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118afd, C2274291DtI.LJFF(infiniEditTextPanelBottomAreaComponent));
            }
        }
        C733600SjL c733600SjL4 = infiniEditTextPanelBottomAreaComponent.G;
        Boolean bool = null;
        if (c733600SjL4 != null && (c732290ShE = c733600SjL4.L) != null) {
            textTemplateStickerModel = c732290ShE.LIZIZ;
        } else {
            textTemplateStickerModel = null;
        }
        String str6 = "clip_edit_page";
        if (num != null) {
            int iIntValue = num.intValue();
            infiniEditTextPanelBottomAreaComponent.I.put(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N), Integer.valueOf(iIntValue));
            if (textTemplateStickerModel != null && (templateTextModes = textTemplateStickerModel.getTemplateTextModes()) != null) {
                templateTextModes.put(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N), Integer.valueOf(iIntValue));
            }
            infiniEditTextPanelBottomAreaComponent.i.LIZ.storeInt("last_selected_font_shade_edit", C0T2U.LIZ[iIntValue].getFlag());
            C0SPH c0sphB0 = infiniEditTextPanelBottomAreaComponent.B0();
            if (c0sphB0 != null && (c692300QyvY65 = c0sphB0.Y6()) != null && Intrinsics.areEqual(c692300QyvY65.getValue(), Boolean.TRUE)) {
                str5 = "clip_edit_page";
            } else {
                str5 = "video_edit_page";
            }
            TextMobUtilKt.LJIILIIL(infiniEditTextPanelBottomAreaComponent.getCreationData(), str5, iIntValue, infiniEditTextPanelBottomAreaComponent.w1(), ADVEditorExtKt.LJ(infiniEditTextPanelBottomAreaComponent.G));
            TextStickerV2 textStickerV2 = infiniEditTextPanelBottomAreaComponent.H;
            if (textStickerV2 != null && (c0sfpLLIILII4 = textStickerV2.LLIILII()) != null && (textStickerModel4 = c0sfpLLIILII4.LIZIZ) != null) {
                textStickerModel4.setTextMode(infiniEditTextPanelBottomAreaComponent.m1().getFlag());
            }
        }
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            infiniEditTextPanelBottomAreaComponent.K.put(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N), Integer.valueOf(iIntValue2));
            if (textTemplateStickerModel != null && (templateAlignModes = textTemplateStickerModel.getTemplateAlignModes()) != null) {
                templateAlignModes.put(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N), Integer.valueOf(iIntValue2));
            }
            infiniEditTextPanelBottomAreaComponent.i.LIZ.storeInt("last_selected_font_align_edit", C744450T2a.LIZIZ[iIntValue2].intValue());
            C0SPH c0sphB02 = infiniEditTextPanelBottomAreaComponent.B0();
            if (c0sphB02 != null && (c692300QyvY64 = c0sphB02.Y6()) != null && Intrinsics.areEqual(c692300QyvY64.getValue(), Boolean.TRUE)) {
                str4 = "clip_edit_page";
            } else {
                str4 = "video_edit_page";
            }
            TextMobUtilKt.LJIIJJI(infiniEditTextPanelBottomAreaComponent.getCreationData(), str4, iIntValue2, infiniEditTextPanelBottomAreaComponent.w1(), ADVEditorExtKt.LJ(infiniEditTextPanelBottomAreaComponent.G));
            TextStickerV2 textStickerV22 = infiniEditTextPanelBottomAreaComponent.H;
            if (textStickerV22 != null && (c0sfpLLIILII3 = textStickerV22.LLIILII()) != null && (textStickerModel3 = c0sfpLLIILII3.LIZIZ) != null) {
                textStickerModel3.setAlignMode(infiniEditTextPanelBottomAreaComponent.h1());
            }
        }
        if (num3 != null) {
            int iIntValue3 = num3.intValue();
            infiniEditTextPanelBottomAreaComponent.f13529J.put(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N), Integer.valueOf(iIntValue3));
            if (textTemplateStickerModel != null && (templateTextColors = textTemplateStickerModel.getTemplateTextColors()) != null) {
                templateTextColors.put(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N), Integer.valueOf(iIntValue3));
            }
            C2311811FUi c2311811FUi = C2311791FUg.LIZIZ;
            if (c2311811FUi != null && (settingItem = c2311811FUi.getSettingItem(CameraSettingsKey.TextStickerColor)) != null) {
                ISettingsItem.DefaultImpls.saveValue$default(settingItem, Integer.valueOf(iIntValue3), null, 2, null);
            }
            C0SPH c0sphB03 = infiniEditTextPanelBottomAreaComponent.B0();
            if (c0sphB03 != null && (c692300QyvY63 = c0sphB03.Y6()) != null && Intrinsics.areEqual(c692300QyvY63.getValue(), Boolean.TRUE)) {
                str3 = "clip_edit_page";
            } else {
                str3 = "video_edit_page";
            }
            TextMobUtilKt.LJIIIIZZ(infiniEditTextPanelBottomAreaComponent.getCreationData(), str3, infiniEditTextPanelBottomAreaComponent.w1(), ADVEditorExtKt.LJ(infiniEditTextPanelBottomAreaComponent.G));
            TextStickerV2 textStickerV23 = infiniEditTextPanelBottomAreaComponent.H;
            if (textStickerV23 != null && (c0sfpLLIILII2 = textStickerV23.LLIILII()) != null && (textStickerModel2 = c0sfpLLIILII2.LIZIZ) != null) {
                textStickerModel2.setTextColor(infiniEditTextPanelBottomAreaComponent.k1());
            }
        }
        if (str != null) {
            infiniEditTextPanelBottomAreaComponent.L.put(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N), str);
            if (C0SIO.LIZ()) {
                C738060SqX c738060SqX = infiniEditTextPanelBottomAreaComponent.i;
                c738060SqX.getClass();
                c738060SqX.LIZ.storeString("last_selected_font_type", str);
            }
            if (textTemplateStickerModel != null && (templateFontTypes = textTemplateStickerModel.getTemplateFontTypes()) != null) {
                templateFontTypes.put(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N), str);
            }
            if (C724810SOm.LIZ()) {
                C0T36.LJIIIIZZ().getClass();
                C1371380lgL c1371380lgLLJ = C0T36.LJ(str);
                if (c1371380lgLLJ != null) {
                    String str7 = "";
                    if (textTemplateStickerModel != null) {
                        List<String> dependResPathList = textTemplateStickerModel.getDependResPathList();
                        if (dependResPathList != null) {
                            if (dependResPathList.size() == infiniEditTextPanelBottomAreaComponent.N) {
                                String str8 = c1371380lgLLJ.LJIIJJI;
                                if (str8 == null) {
                                    str8 = "";
                                }
                                dependResPathList.add(str8);
                            } else {
                                int size = dependResPathList.size();
                                int i = infiniEditTextPanelBottomAreaComponent.N;
                                if (size > i) {
                                    String str9 = c1371380lgLLJ.LJIIJJI;
                                    if (str9 == null) {
                                        str9 = "";
                                    }
                                    dependResPathList.set(i, str9);
                                }
                            }
                        }
                        List<String> dependResIDList = textTemplateStickerModel.getDependResIDList();
                        if (dependResIDList != null) {
                            if (dependResIDList.size() == infiniEditTextPanelBottomAreaComponent.N) {
                                Effect effect = c1371380lgLLJ.LJIILIIL;
                                if (effect != null && (resourceId2 = effect.getResourceId()) != null) {
                                    str7 = resourceId2;
                                }
                                dependResIDList.add(str7);
                            } else {
                                int size2 = dependResIDList.size();
                                int i2 = infiniEditTextPanelBottomAreaComponent.N;
                                if (size2 > i2) {
                                    Effect effect2 = c1371380lgLLJ.LJIILIIL;
                                    if (effect2 != null && (resourceId = effect2.getResourceId()) != null) {
                                        str7 = resourceId;
                                    }
                                    dependResIDList.set(i2, str7);
                                }
                            }
                        }
                    }
                }
            }
            C0SPH c0sphB04 = infiniEditTextPanelBottomAreaComponent.B0();
            if (c0sphB04 == null || (c692300QyvY62 = c0sphB04.Y6()) == null || !Intrinsics.areEqual(c692300QyvY62.getValue(), Boolean.TRUE)) {
                str6 = "video_edit_page";
            }
            TextMobUtilKt.LJIIJ(infiniEditTextPanelBottomAreaComponent.getCreationData(), str6, str, infiniEditTextPanelBottomAreaComponent.w1(), ADVEditorExtKt.LJ(infiniEditTextPanelBottomAreaComponent.G));
            TextStickerV2 textStickerV24 = infiniEditTextPanelBottomAreaComponent.H;
            if (textStickerV24 != null && (c0sfpLLIILII = textStickerV24.LLIILII()) != null && (textStickerModel = c0sfpLLIILII.LIZIZ) != null) {
                textStickerModel.setFontType(str);
                C734130SkC.LIZIZ(textStickerModel);
            }
        }
        infiniEditTextPanelBottomAreaComponent.N0().nv(infiniEditTextPanelBottomAreaComponent.k1(), infiniEditTextPanelBottomAreaComponent.m1());
        infiniEditTextPanelBottomAreaComponent.N0().hV(infiniEditTextPanelBottomAreaComponent.h1());
        if (infiniEditTextPanelBottomAreaComponent.G != null) {
            InterfaceC740560SuZ interfaceC740560SuZO0 = infiniEditTextPanelBottomAreaComponent.O0();
            if (interfaceC740560SuZO0 != null) {
                C733600SjL c733600SjL5 = infiniEditTextPanelBottomAreaComponent.G;
                Intrinsics.checkNotNull(c733600SjL5);
                int i3 = infiniEditTextPanelBottomAreaComponent.N;
                if (!infiniEditTextPanelBottomAreaComponent.I.isEmpty()) {
                    num4 = (Integer) infiniEditTextPanelBottomAreaComponent.I.get(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N));
                } else {
                    num4 = null;
                }
                if ((!infiniEditTextPanelBottomAreaComponent.f13529J.isEmpty()) && ((num7 = (Integer) infiniEditTextPanelBottomAreaComponent.f13529J.get(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N))) == null || num7.intValue() != -1)) {
                    num5 = (Integer) infiniEditTextPanelBottomAreaComponent.f13529J.get(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N));
                } else {
                    num5 = null;
                }
                if (!infiniEditTextPanelBottomAreaComponent.K.isEmpty()) {
                    num6 = (Integer) infiniEditTextPanelBottomAreaComponent.K.get(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N));
                } else {
                    num6 = null;
                }
                if (!infiniEditTextPanelBottomAreaComponent.L.isEmpty()) {
                    str2 = (String) infiniEditTextPanelBottomAreaComponent.L.get(Integer.valueOf(infiniEditTextPanelBottomAreaComponent.N));
                } else {
                    str2 = null;
                }
                interfaceC740560SuZO0.sm0(c733600SjL5, i3, num4, num5, num6, str2);
            }
            if (C724810SOm.LIZ()) {
                if (ADVEditorExtKt.LJ(infiniEditTextPanelBottomAreaComponent.G)) {
                    INLEStickerRuntime iNLEStickerRuntimeLJIIIZ = infiniEditTextPanelBottomAreaComponent.V0().r5().getEditor().LJIJJ.invoke().LJIIIZ();
                    if (iNLEStickerRuntimeLJIIIZ != null) {
                        C733600SjL c733600SjL6 = infiniEditTextPanelBottomAreaComponent.G;
                        Intrinsics.checkNotNull(c733600SjL6);
                        iNLEStickerRuntimeLJIIIZ.LJJJJZI(c733600SjL6.L.LIZIZ.getUuid());
                    }
                    infiniEditTextPanelBottomAreaComponent.V0().LLIL();
                    C733600SjL c733600SjL7 = infiniEditTextPanelBottomAreaComponent.G;
                    if (c733600SjL7 != null && (textTemplateStickerRenderV23 = c733600SjL7.L0) != null) {
                        textTemplateStickerRenderV23.LJJIIZ(AFLambdaS315S0000000_17.get$arr$(337));
                    }
                } else {
                    INLEStickerRuntime iNLEStickerRuntimeLJIIIZ2 = infiniEditTextPanelBottomAreaComponent.V0().r5().getEditor().LJIJJ.invoke().LJIIIZ();
                    if (iNLEStickerRuntimeLJIIIZ2 != null) {
                        C733600SjL c733600SjL8 = infiniEditTextPanelBottomAreaComponent.G;
                        Intrinsics.checkNotNull(c733600SjL8);
                        iNLEStickerRuntimeLJIIIZ2.LJJJJZI(c733600SjL8.L.LIZIZ.getUuid());
                    }
                    infiniEditTextPanelBottomAreaComponent.V0().LLIL();
                    if (!C0S4R.LIZ() && (c733600SjL2 = infiniEditTextPanelBottomAreaComponent.G) != null && (textTemplateStickerRenderV22 = c733600SjL2.L0) != null) {
                        C736350Snm c736350Snm = C736350Snm.LIZ;
                        InterfaceC732660Shp editStickerServiceApi = infiniEditTextPanelBottomAreaComponent.D0().hf0().getEditStickerServiceApi();
                        if (editStickerServiceApi != null && (interfaceC733950SjuXw02 = editStickerServiceApi.Xw0()) != null) {
                            container = interfaceC733950SjuXw02.getContainer();
                        } else {
                            container = null;
                        }
                        c736350Snm.getClass();
                        int iLJ = C736350Snm.LJ(container);
                        InterfaceC732660Shp editStickerServiceApi2 = infiniEditTextPanelBottomAreaComponent.D0().hf0().getEditStickerServiceApi();
                        if (editStickerServiceApi2 != null && (interfaceC733950SjuXw0 = editStickerServiceApi2.Xw0()) != null) {
                            container2 = interfaceC733950SjuXw0.getContainer();
                        } else {
                            container2 = null;
                        }
                        textTemplateStickerRenderV22.LJJIIJ(iLJ, C736350Snm.LIZJ(container2), infiniEditTextPanelBottomAreaComponent.g1(), true, false);
                    }
                    if (C0S4R.LIZ() && (c733600SjL = infiniEditTextPanelBottomAreaComponent.G) != null && (textTemplateStickerRenderV2 = c733600SjL.L0) != null) {
                        textTemplateStickerRenderV2.LJJIIJ(infiniEditTextPanelBottomAreaComponent.c1().LJJIIZI().LIZJ(), infiniEditTextPanelBottomAreaComponent.c1().LJJIIZI().LIZ(), infiniEditTextPanelBottomAreaComponent.g1(), true, false);
                    }
                }
            }
        } else if (infiniEditTextPanelBottomAreaComponent.H != null && (interfaceC679790QekI0 = infiniEditTextPanelBottomAreaComponent.I0()) != null) {
            TextStickerV2 textStickerV25 = infiniEditTextPanelBottomAreaComponent.H;
            Intrinsics.checkNotNull(textStickerV25);
            interfaceC679790QekI0.Bg(textStickerV25);
        }
        if (num2 != null) {
            CreationData creationData = infiniEditTextPanelBottomAreaComponent.getCreationData();
            C0SPH c0sphB05 = infiniEditTextPanelBottomAreaComponent.B0();
            if (c0sphB05 != null && (c692300QyvY6 = c0sphB05.Y6()) != null) {
                bool = (Boolean) c692300QyvY6.getValue();
            }
            if (!C739640St5.LIZ(creationData, C098S.LIZIZ(bool))) {
                infiniEditTextPanelBottomAreaComponent.N0().gP0();
            }
        }
        InterfaceC738050SqW value = infiniEditTextPanelBottomAreaComponent.b.getValue();
        if (value != null) {
            infiniEditTextPanelBottomAreaComponent.d.LJI(new C727510SYw(value));
        }
    }
}
