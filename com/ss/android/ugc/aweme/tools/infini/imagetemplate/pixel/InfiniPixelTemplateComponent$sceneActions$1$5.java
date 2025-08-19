package com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel;

import X.C0T5S;
import X.C0U7W;
import X.C0U83;
import X.C0U9G;
import X.C0U9H;
import X.C2268221DjV;
import X.C760580Tll;
import X.C771720U8x;
import X.InterfaceC741680SwN;
import android.app.Activity;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.note.TemplateStage;
import com.ss.android.ugc.aweme.property.CreatePicTempApplyLimitCount;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideGenericTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniEditEffectData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.template.TaskStatus;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.pixel.InfiniPixelTemplateComponent;
import com.ss.android.ugc.aweme.tools.infini.imagetemplate.ui.InfiniTemplateListScene;
import com.ss.android.ugc.aweme.tools.infini.progressbar.InfiniProgressBarApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.EditSlideSlipBottomStickerApi;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EnableEditSlideApplyPreviewFPSMonitorImage;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.vivo.push.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS28S0010000_18;
import kotlin.jvm.internal.ALambdaS7S0002000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class InfiniPixelTemplateComponent$sceneActions$1$5 extends FunctionReferenceImpl implements Function2<Integer, C0U9G, Unit> {
    public InfiniPixelTemplateComponent$sceneActions$1$5(Object obj) {
        super(2, obj, InfiniPixelTemplateComponent.class, "templateItemClick", "templateItemClick(ILcom/ss/android/ugc/aweme/tools/infini/imagetemplate/bean/Template;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Unit invoke(Integer num, C0U9G c0u9g) {
        invoke(num.intValue(), c0u9g);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(final int i, final C0U9G p1) {
        String template_id;
        String template_id2;
        String title;
        boolean zIsPixelImageTemplateTypeOfGeneric;
        GenericTemplate genericTemplate;
        C0U9H c0u9h;
        int i2;
        String title2;
        String template_id3;
        GenericTemplate genericTemplate2;
        CKGenericTemplateModel genericTemplateModel;
        GenericTemplate genericTemplate3;
        CKGenericTemplateModel genericTemplateModel2;
        GenericTemplate genericTemplate4;
        CKGenericTemplateModel genericTemplateModel3;
        boolean zIsGenericTemplateReady;
        Float fValueOf;
        String strLJIIIIZZ;
        CKGenericTemplateModel genericTemplateModel4;
        C0T5S c0t5s;
        List<C0U9G> list;
        List<C0U9H> list2;
        String str;
        List<C0U9G> list3;
        List<C0U9H> list4;
        Object next;
        GenericTemplate genericTemplate5;
        CKGenericTemplateModel genericTemplateModel5;
        GenericTemplate genericTemplate6;
        CKGenericTemplateModel genericTemplateModel6;
        String template_id4;
        GenericTemplate genericTemplate7;
        CKGenericTemplateModel genericTemplateModel7;
        String effect_id;
        GenericTemplate genericTemplate8;
        CKGenericTemplateModel genericTemplateModel8;
        String downloadingImageTemplate;
        TaskStatus taskStatus;
        Intrinsics.checkNotNullParameter(p1, "p1");
        final InfiniPixelTemplateComponent infiniPixelTemplateComponent = (InfiniPixelTemplateComponent) this.receiver;
        infiniPixelTemplateComponent.getClass();
        if ((!p1.LIZJ || ((taskStatus = p1.LJII) != null && taskStatus.LJFF())) && p1.LIZLLL != null) {
            final InterfaceC741680SwN interfaceC741680SwNRA = infiniPixelTemplateComponent.T0().RA();
            String template_id5 = null;
            if (interfaceC741680SwNRA != null) {
                InfiniEditEffectData editPageEffectData = interfaceC741680SwNRA.getData().getEditPageEffectData();
                if (editPageEffectData != null) {
                    downloadingImageTemplate = editPageEffectData.getDownloadingImageTemplate();
                } else {
                    downloadingImageTemplate = null;
                }
                if (StringExtKt.isNotNullOrEmpty(downloadingImageTemplate)) {
                    return;
                }
            }
            TemplateStage templateStage = TemplateStage.CHOOSE;
            Effect effect = p1.LIZLLL;
            if (effect != null && (genericTemplate8 = GenericTemplateExtKt.toGenericTemplate(effect)) != null && (genericTemplateModel8 = genericTemplate8.getGenericTemplateModel()) != null) {
                template_id = genericTemplateModel8.getTemplate_id();
            } else {
                template_id = null;
            }
            NoteMobUtils.LJJJJLL(templateStage, template_id, false, 0, false, false, null, 508);
            InfiniEditEffectData editPageEffectData2 = interfaceC741680SwNRA.getData().getEditPageEffectData();
            if (editPageEffectData2 != null) {
                Effect effect2 = p1.LIZLLL;
                if (effect2 != null) {
                    effect_id = effect2.getEffect_id();
                } else {
                    effect_id = null;
                }
                editPageEffectData2.setDownloadingImageTemplate(effect_id);
            }
            SlideGenericTemplateModel slideGenericTemplateModelLJIIL = C760580Tll.LJIIL(interfaceC741680SwNRA);
            if (slideGenericTemplateModelLJIIL != null) {
                slideGenericTemplateModelLJIIL.setLastSelectCategoryId(p1.LIZ);
            }
            SlideGenericTemplateModel slideGenericTemplateModelLJIIL2 = C760580Tll.LJIIL(interfaceC741680SwNRA);
            if (slideGenericTemplateModelLJIIL2 != null) {
                Effect effect3 = p1.LIZLLL;
                if (effect3 != null && (genericTemplate7 = GenericTemplateExtKt.toGenericTemplate(effect3)) != null && (genericTemplateModel7 = genericTemplate7.getGenericTemplateModel()) != null) {
                    template_id4 = genericTemplateModel7.getTemplate_id();
                } else {
                    template_id4 = null;
                }
                slideGenericTemplateModelLJIIL2.setLastSelectTemplateId(template_id4);
            }
            CreationData creationData = infiniPixelTemplateComponent.getCreationData();
            Effect effect4 = p1.LIZLLL;
            if (effect4 != null && (genericTemplate6 = GenericTemplateExtKt.toGenericTemplate(effect4)) != null && (genericTemplateModel6 = genericTemplate6.getGenericTemplateModel()) != null) {
                template_id2 = genericTemplateModel6.getTemplate_id();
            } else {
                template_id2 = null;
            }
            String str2 = p1.LIZIZ;
            Effect effect5 = p1.LIZLLL;
            if (effect5 != null && (genericTemplate5 = GenericTemplateExtKt.toGenericTemplate(effect5)) != null && (genericTemplateModel5 = genericTemplate5.getGenericTemplateModel()) != null) {
                title = genericTemplateModel5.getTitle();
            } else {
                title = null;
            }
            Boolean bool = Boolean.FALSE;
            Effect effect6 = p1.LIZLLL;
            if (effect6 != null) {
                zIsPixelImageTemplateTypeOfGeneric = GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(effect6);
            } else {
                zIsPixelImageTemplateTypeOfGeneric = false;
            }
            Effect effect7 = p1.LIZLLL;
            if (effect7 != null) {
                genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect7);
            } else {
                genericTemplate = null;
            }
            NoteMobUtils.LJJL(creationData, "template_detail_page", template_id2, str2, title, bool, zIsPixelImageTemplateTypeOfGeneric, true, null, genericTemplate, 512);
            if (C760580Tll.LJIIIZ(interfaceC741680SwNRA)) {
                infiniPixelTemplateComponent.T0().OG0(interfaceC741680SwNRA);
            }
            C771720U8x c771720U8x = infiniPixelTemplateComponent.z;
            if (c771720U8x != null && (list4 = c771720U8x.LIZ) != null) {
                Iterator<T> it = list4.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C0U9H) next).LIZ, p1.LIZ)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                c0u9h = (C0U9H) next;
            } else {
                c0u9h = null;
            }
            C771720U8x c771720U8x2 = infiniPixelTemplateComponent.z;
            if (c771720U8x2 != null && (list2 = c771720U8x2.LIZ) != null) {
                for (C0U9H c0u9h2 : list2) {
                    String str3 = c0u9h2.LIZ;
                    if (c0u9h != null) {
                        str = c0u9h.LIZ;
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.areEqual(str3, str) && (list3 = c0u9h2.LIZJ) != null) {
                        Iterator<T> it2 = list3.iterator();
                        while (it2.hasNext()) {
                            ((C0U9G) it2.next()).LIZJ = false;
                        }
                    }
                }
            }
            if (c0u9h != null && (list = c0u9h.LIZJ) != null) {
                i2 = 0;
                for (C0U9G c0u9g : list) {
                    if (c0u9g.LIZJ) {
                        c0u9g.LIZJ = false;
                        break;
                    }
                    i2++;
                }
                i2 = -1;
            } else {
                i2 = -1;
            }
            p1.LIZJ = true;
            infiniPixelTemplateComponent.setState(new ALambdaS7S0002000_18(i2, i, 3));
            infiniPixelTemplateComponent.A = p1;
            Effect effect8 = p1.LIZLLL;
            if (effect8 != null) {
                GenericTemplate genericTemplate9 = GenericTemplateExtKt.toGenericTemplate(effect8);
                if (genericTemplate9 != null) {
                    C2268221DjV.LIZ().LJJJLZIJ();
                    zIsGenericTemplateReady = AppGenericTemplateService.LIZ.isGenericTemplateReady(genericTemplate9);
                } else {
                    zIsGenericTemplateReady = false;
                }
                EditEffectPanelPerfMonitor editEffectPanelPerfMonitorD0 = infiniPixelTemplateComponent.D0();
                long jCurrentTimeMillis = System.currentTimeMillis();
                ApplyEffectConfig applyEffectConfig = new ApplyEffectConfig("click", infiniPixelTemplateComponent.getCreationData().getEditReportModel().getEnterMethod(), i, false, 0L, 0, false, 192);
                GenericTemplate genericTemplateLJIILLIIL = C760580Tll.LJIILLIIL(interfaceC741680SwNRA);
                if (EnableEditSlideApplyPreviewFPSMonitorImage.LIZ() && (c0t5s = (C0T5S) infiniPixelTemplateComponent.U0().oP0().getValue()) != null) {
                    fValueOf = Float.valueOf(c0t5s.LIZ);
                } else {
                    fValueOf = null;
                }
                String strLJJIJIL = infiniPixelTemplateComponent.U0().r5().getEditor().LJIJJ.invoke().LJ().LJJIJIL();
                GenericTemplate genericTemplate10 = GenericTemplateExtKt.toGenericTemplate(effect8);
                if (genericTemplate10 != null && (genericTemplateModel4 = genericTemplate10.getGenericTemplateModel()) != null) {
                    strLJIIIIZZ = C0U83.LJIIIIZZ(genericTemplateModel4);
                } else {
                    strLJIIIIZZ = null;
                }
                editEffectPanelPerfMonitorD0.LJIILLIIL(effect8, jCurrentTimeMillis, applyEffectConfig, genericTemplateLJIILLIIL, zIsGenericTemplateReady, "pixel_mix_image_template_list", strLJIIIIZZ, fValueOf, strLJJIJIL);
            }
            CreationData creationData2 = infiniPixelTemplateComponent.getCreationData();
            Effect effect9 = p1.LIZLLL;
            if (effect9 != null && (genericTemplate4 = GenericTemplateExtKt.toGenericTemplate(effect9)) != null && (genericTemplateModel3 = genericTemplate4.getGenericTemplateModel()) != null) {
                title2 = genericTemplateModel3.getTitle();
            } else {
                title2 = null;
            }
            Effect effect10 = p1.LIZLLL;
            if (effect10 != null && (genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect10)) != null && (genericTemplateModel2 = genericTemplate3.getGenericTemplateModel()) != null) {
                template_id3 = genericTemplateModel2.getTemplate_id();
            } else {
                template_id3 = null;
            }
            NoteMobUtils.LJJJJZ(creationData2, title2, template_id3);
            final long jCurrentTimeMillis2 = System.currentTimeMillis();
            infiniPixelTemplateComponent.D0().LJJII(p1.LIZLLL, System.currentTimeMillis());
            TemplateStage templateStage2 = TemplateStage.START_DOWNLOAD_TEMPLATE;
            Effect effect11 = p1.LIZLLL;
            if (effect11 != null && (genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect11)) != null && (genericTemplateModel = genericTemplate2.getGenericTemplateModel()) != null) {
                template_id5 = genericTemplateModel.getTemplate_id();
            }
            NoteMobUtils.LJJJJLL(templateStage2, template_id5, true, 0, false, false, null, BuildConfig.VERSION_CODE);
            infiniPixelTemplateComponent.T0().zh1(p1, new C0U7W() { // from class: X.0U84
                @Override // X.C0U7W
                public final void onSuccess() {
                    String template_id6;
                    String title3;
                    GenericTemplate genericTemplate11;
                    SlideGenericTemplateModel slideGenericTemplateModel;
                    String templateId;
                    GenericTemplate genericTemplate12;
                    CKGenericTemplateModel genericTemplateModel9;
                    GenericTemplate genericTemplate13;
                    CKGenericTemplateModel genericTemplateModel10;
                    GenericTemplate genericTemplate14;
                    CKGenericTemplateModel genericTemplateModel11;
                    InfiniEditEffectData editPageEffectData3 = interfaceC741680SwNRA.getData().getEditPageEffectData();
                    String template_id7 = null;
                    if (editPageEffectData3 != null) {
                        editPageEffectData3.setDownloadingImageTemplate(null);
                    }
                    InfiniPixelTemplateComponent infiniPixelTemplateComponent2 = infiniPixelTemplateComponent;
                    if (!infiniPixelTemplateComponent2.b.isShowing(infiniPixelTemplateComponent2.Q0()) || !Intrinsics.areEqual(p1, infiniPixelTemplateComponent.A)) {
                        return;
                    }
                    infiniPixelTemplateComponent.D0().LJJIFFI(p1.LIZLLL, System.currentTimeMillis());
                    TemplateStage templateStage3 = TemplateStage.DOWNLOAD_TEMPLATE_FINISH;
                    Effect effect12 = p1.LIZLLL;
                    if (effect12 != null && (genericTemplate14 = GenericTemplateExtKt.toGenericTemplate(effect12)) != null && (genericTemplateModel11 = genericTemplate14.getGenericTemplateModel()) != null) {
                        template_id6 = genericTemplateModel11.getTemplate_id();
                    } else {
                        template_id6 = null;
                    }
                    NoteMobUtils.LJJJJLL(templateStage3, template_id6, true, 0, true, false, null, 488);
                    CreationData creationData3 = infiniPixelTemplateComponent.getCreationData();
                    Effect effect13 = p1.LIZLLL;
                    if (effect13 != null && (genericTemplate13 = GenericTemplateExtKt.toGenericTemplate(effect13)) != null && (genericTemplateModel10 = genericTemplate13.getGenericTemplateModel()) != null) {
                        title3 = genericTemplateModel10.getTitle();
                    } else {
                        title3 = null;
                    }
                    Effect effect14 = p1.LIZLLL;
                    if (effect14 != null && (genericTemplate12 = GenericTemplateExtKt.toGenericTemplate(effect14)) != null && (genericTemplateModel9 = genericTemplate12.getGenericTemplateModel()) != null) {
                        template_id7 = genericTemplateModel9.getTemplate_id();
                    }
                    NoteMobUtils.LJJJLIIL(creationData3, title3, template_id7, System.currentTimeMillis() - jCurrentTimeMillis2);
                    InfiniPixelTemplateComponent infiniPixelTemplateComponent3 = infiniPixelTemplateComponent;
                    infiniPixelTemplateComponent3.getClass();
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it3 = infiniPixelTemplateComponent3.getCreationData().getEditorData().getPackData().iterator();
                    while (it3.hasNext()) {
                        InfiniEditEffectData editPageEffectData4 = ((InfiniPackData) it3.next()).getEditPageEffectData();
                        if (editPageEffectData4 != null && (slideGenericTemplateModel = editPageEffectData4.getSlideGenericTemplateModel()) != null && (templateId = slideGenericTemplateModel.getTemplateId()) != null && templateId.length() != 0 && !arrayList.contains(templateId)) {
                            arrayList.add(templateId);
                        }
                    }
                    if (arrayList.size() >= ((Number) CreatePicTempApplyLimitCount.LIZ.getValue()).intValue()) {
                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118aae, C2274291DtI.LJ(infiniPixelTemplateComponent));
                        return;
                    }
                    if (Intrinsics.areEqual(interfaceC741680SwNRA, infiniPixelTemplateComponent.T0().RA())) {
                        if (!Intrinsics.areEqual(p1, infiniPixelTemplateComponent.A)) {
                            return;
                        }
                        InterfaceC771440U7v interfaceC771440U7vT0 = infiniPixelTemplateComponent.T0();
                        final InterfaceC741680SwN interfaceC741680SwN = interfaceC741680SwNRA;
                        final C0U9G c0u9g2 = p1;
                        final InfiniPixelTemplateComponent infiniPixelTemplateComponent4 = infiniPixelTemplateComponent;
                        interfaceC771440U7vT0.Eo(interfaceC741680SwN, c0u9g2, new C0U7V() { // from class: X.0U85
                            @Override // X.C0U7V
                            public final void LIZ(InterfaceC741680SwN interfaceC741680SwN2) {
                                C0UCH c0uchN0;
                                int size;
                                InfiniPixelTemplateComponent infiniPixelTemplateComponent5 = infiniPixelTemplateComponent4;
                                C0U9G c0u9g3 = c0u9g2;
                                Effect effect15 = c0u9g3.LIZLLL;
                                c0u9g3.LIZ();
                                InterfaceC741680SwN interfaceC741680SwN3 = interfaceC741680SwN;
                                infiniPixelTemplateComponent5.getClass();
                                if (effect15 != null && interfaceC741680SwN2 != null) {
                                    int i3 = 0;
                                    for (Object obj : infiniPixelTemplateComponent5.vd0().LJJIJLIJ()) {
                                        int i4 = i3 + 1;
                                        if (i3 < 0) {
                                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                                        }
                                        InterfaceC741680SwN interfaceC741680SwN4 = (InterfaceC741680SwN) obj;
                                        if (Intrinsics.areEqual(interfaceC741680SwN4, interfaceC741680SwN2)) {
                                            C0U87 c0u87 = new C0U87(interfaceC741680SwN4, Intrinsics.areEqual(interfaceC741680SwN4, infiniPixelTemplateComponent5.T0().RA()));
                                            List<C0U87> list5 = infiniPixelTemplateComponent5.x;
                                            if (list5 != null) {
                                                size = list5.size();
                                            } else {
                                                size = 0;
                                            }
                                            if (i3 >= 0 && i3 <= size) {
                                                List<C0U87> list6 = infiniPixelTemplateComponent5.x;
                                                if (list6 != null) {
                                                    list6.add(i3, c0u87);
                                                }
                                            } else {
                                                List<C0U87> list7 = infiniPixelTemplateComponent5.x;
                                                if (list7 != null) {
                                                    list7.add(c0u87);
                                                }
                                            }
                                            infiniPixelTemplateComponent5.x0(c0u87, true, interfaceC741680SwN3);
                                        }
                                        i3 = i4;
                                    }
                                    infiniPixelTemplateComponent5.U0().Mc0(infiniPixelTemplateComponent5.U0().YT(), "add_new_pack");
                                    infiniPixelTemplateComponent5.setState(new ALambdaS902S0100000_18(infiniPixelTemplateComponent5, 683));
                                }
                                InfiniPixelTemplateComponent infiniPixelTemplateComponent6 = infiniPixelTemplateComponent4;
                                C0U9G c0u9g4 = c0u9g2;
                                Effect effect16 = c0u9g4.LIZLLL;
                                boolean zLIZ = c0u9g4.LIZ();
                                infiniPixelTemplateComponent6.getClass();
                                if (effect16 != null) {
                                    if (!C0U81.LIZLLL(effect16)) {
                                        infiniPixelTemplateComponent6.setState(new ALambdaS28S0010000_18(zLIZ, 12));
                                    } else if (interfaceC741680SwN2 == null) {
                                        infiniPixelTemplateComponent6.setState(AFLambdaS375S0000000_18.get$arr$(254));
                                    }
                                    if (!infiniPixelTemplateComponent6.b.isShowing(infiniPixelTemplateComponent6.Q0())) {
                                        C0UCH c0uchN02 = infiniPixelTemplateComponent6.N0();
                                        if (c0uchN02 != null) {
                                            c0uchN02.Ne();
                                        }
                                        if (interfaceC741680SwN2 != null && (c0uchN0 = infiniPixelTemplateComponent6.N0()) != null && !c0uchN0.isShowing()) {
                                            InfiniProgressBarApi infiniProgressBarApiI0 = infiniPixelTemplateComponent6.I0();
                                            if (infiniProgressBarApiI0 != null) {
                                                infiniProgressBarApiI0.show();
                                            }
                                            EditSlideSlipBottomStickerApi editSlideSlipBottomStickerApi = (EditSlideSlipBottomStickerApi) infiniPixelTemplateComponent6.s.getValue(infiniPixelTemplateComponent6, InfiniPixelTemplateComponent.L0[13]);
                                            if (editSlideSlipBottomStickerApi != null) {
                                                editSlideSlipBottomStickerApi.LLLLLLLZIL("", false, false, true, -1);
                                            }
                                        }
                                    }
                                }
                            }

                            @Override // X.C0U7V
                            public final void onFail(Integer num, String msg) {
                                GenericTemplate genericTemplate15;
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                Activity activityLJ = C2274291DtI.LJ(infiniPixelTemplateComponent4);
                                C0U9G c0u9g3 = c0u9g2;
                                InfiniPixelTemplateComponent infiniPixelTemplateComponent5 = infiniPixelTemplateComponent4;
                                InterfaceC741680SwN interfaceC741680SwN2 = interfaceC741680SwN;
                                if (num != null) {
                                    if (num.intValue() == 1000) {
                                        CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11673c, activityLJ);
                                        return;
                                    } else if (num.intValue() == -10001 || num.intValue() == -1000) {
                                        return;
                                    }
                                }
                                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11673a, activityLJ);
                                Effect effect15 = c0u9g3.LIZLLL;
                                if (effect15 == null || (genericTemplate15 = GenericTemplateExtKt.toGenericTemplate(effect15)) == null) {
                                    return;
                                }
                                infiniPixelTemplateComponent5.Ge(genericTemplate15, interfaceC741680SwN2);
                            }
                        });
                        return;
                    }
                    if (!C0U81.LIZLLL(p1.LIZLLL)) {
                        InterfaceC771440U7v interfaceC771440U7vT02 = infiniPixelTemplateComponent.T0();
                        final InterfaceC741680SwN interfaceC741680SwN2 = interfaceC741680SwNRA;
                        final C0U9G c0u9g3 = p1;
                        final InfiniPixelTemplateComponent infiniPixelTemplateComponent5 = infiniPixelTemplateComponent;
                        final int i3 = i;
                        interfaceC771440U7vT02.Eo(interfaceC741680SwN2, c0u9g3, new C0U7V() { // from class: X.0U86
                            @Override // X.C0U7V
                            public final void LIZ(InterfaceC741680SwN interfaceC741680SwN3) {
                                c0u9g3.LIZJ = false;
                                InfiniTemplateListScene infiniTemplateListSceneQ0 = infiniPixelTemplateComponent5.Q0();
                                int i4 = i3;
                                if (i4 >= 0) {
                                    C772210UAu c772210UAu = infiniTemplateListSceneQ0.f13404t;
                                    if (c772210UAu != null) {
                                        c772210UAu.notifyItemChanged(i4);
                                        return;
                                    }
                                    return;
                                }
                                infiniTemplateListSceneQ0.getClass();
                            }

                            @Override // X.C0U7V
                            public final void onFail(Integer num, String msg) {
                                GenericTemplate genericTemplate15;
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                Activity activityLJ = C2274291DtI.LJ(infiniPixelTemplateComponent5);
                                C0U9G c0u9g4 = c0u9g3;
                                InfiniPixelTemplateComponent infiniPixelTemplateComponent6 = infiniPixelTemplateComponent5;
                                InterfaceC741680SwN interfaceC741680SwN3 = interfaceC741680SwN2;
                                if (num == null || (num.intValue() != -10001 && num.intValue() != -1000)) {
                                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11673a, activityLJ);
                                    Effect effect15 = c0u9g4.LIZLLL;
                                    if (effect15 != null && (genericTemplate15 = GenericTemplateExtKt.toGenericTemplate(effect15)) != null) {
                                        infiniPixelTemplateComponent6.Ge(genericTemplate15, interfaceC741680SwN3);
                                    }
                                }
                            }
                        });
                        return;
                    }
                    Effect effect15 = p1.LIZLLL;
                    if (effect15 == null || (genericTemplate11 = GenericTemplateExtKt.toGenericTemplate(effect15)) == null) {
                        return;
                    }
                    infiniPixelTemplateComponent.Ge(genericTemplate11, interfaceC741680SwNRA);
                }

                @Override // X.C0U7W
                public final void onProgress(float f) {
                    if (!Intrinsics.areEqual(p1, infiniPixelTemplateComponent.A)) {
                        return;
                    }
                    p1.LJ = f;
                    InfiniTemplateListScene infiniTemplateListSceneQ0 = infiniPixelTemplateComponent.Q0();
                    int i3 = i;
                    if (i3 >= 0) {
                        C772210UAu c772210UAu = infiniTemplateListSceneQ0.f13404t;
                        if (c772210UAu != null) {
                            c772210UAu.notifyItemChanged(i3);
                            return;
                        }
                        return;
                    }
                    infiniTemplateListSceneQ0.getClass();
                }

                @Override // X.C0U7W
                public final void onFail(String msg, int i3) {
                    String title3;
                    String template_id6;
                    String template_id7;
                    GenericTemplate genericTemplate11;
                    GenericTemplate genericTemplate12;
                    CKGenericTemplateModel genericTemplateModel9;
                    GenericTemplate genericTemplate13;
                    CKGenericTemplateModel genericTemplateModel10;
                    GenericTemplate genericTemplate14;
                    CKGenericTemplateModel genericTemplateModel11;
                    GenericTemplate genericTemplate15;
                    CKGenericTemplateModel genericTemplateModel12;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InfiniEditEffectData editPageEffectData3 = interfaceC741680SwNRA.getData().getEditPageEffectData();
                    String title4 = null;
                    if (editPageEffectData3 != null) {
                        editPageEffectData3.setDownloadingImageTemplate(null);
                    }
                    InfiniPixelTemplateComponent infiniPixelTemplateComponent2 = infiniPixelTemplateComponent;
                    if (!infiniPixelTemplateComponent2.b.isShowing(infiniPixelTemplateComponent2.Q0()) || !Intrinsics.areEqual(p1, infiniPixelTemplateComponent.A)) {
                        return;
                    }
                    if (i3 == -108) {
                        infiniPixelTemplateComponent.D0().LJIJJ(p1.LIZLLL, System.currentTimeMillis(), Integer.valueOf(i3), msg, msg, false);
                        return;
                    }
                    EditEffectPanelPerfMonitor.LJIL(infiniPixelTemplateComponent.D0(), p1.LIZLLL, System.currentTimeMillis(), Integer.valueOf(i3), msg, null, null, 48);
                    CreationData creationData3 = infiniPixelTemplateComponent.getCreationData();
                    Effect effect12 = p1.LIZLLL;
                    if (effect12 != null && (genericTemplate15 = GenericTemplateExtKt.toGenericTemplate(effect12)) != null && (genericTemplateModel12 = genericTemplate15.getGenericTemplateModel()) != null) {
                        title3 = genericTemplateModel12.getTitle();
                    } else {
                        title3 = null;
                    }
                    Effect effect13 = p1.LIZLLL;
                    if (effect13 != null && (genericTemplate14 = GenericTemplateExtKt.toGenericTemplate(effect13)) != null && (genericTemplateModel11 = genericTemplate14.getGenericTemplateModel()) != null) {
                        template_id6 = genericTemplateModel11.getTemplate_id();
                    } else {
                        template_id6 = null;
                    }
                    NoteMobUtils.LJJJJZI(creationData3, title3, i3, template_id6, msg, System.currentTimeMillis() - jCurrentTimeMillis2);
                    TemplateStage templateStage3 = TemplateStage.DOWNLOAD_TEMPLATE_FINISH;
                    Effect effect14 = p1.LIZLLL;
                    if (effect14 != null && (genericTemplate13 = GenericTemplateExtKt.toGenericTemplate(effect14)) != null && (genericTemplateModel10 = genericTemplate13.getGenericTemplateModel()) != null) {
                        template_id7 = genericTemplateModel10.getTemplate_id();
                    } else {
                        template_id7 = null;
                    }
                    Effect effect15 = p1.LIZLLL;
                    if (effect15 != null && (genericTemplate12 = GenericTemplateExtKt.toGenericTemplate(effect15)) != null && (genericTemplateModel9 = genericTemplate12.getGenericTemplateModel()) != null) {
                        title4 = genericTemplateModel9.getTitle();
                    }
                    NoteMobUtils.LJJJJLL(templateStage3, template_id7, false, 0, false, false, title4, 364);
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f11673b, C2274291DtI.LJ(infiniPixelTemplateComponent));
                    Effect effect16 = p1.LIZLLL;
                    if (effect16 != null && (genericTemplate11 = GenericTemplateExtKt.toGenericTemplate(effect16)) != null) {
                        infiniPixelTemplateComponent.Ge(genericTemplate11, interfaceC741680SwNRA);
                    }
                }
            }, false);
        }
    }
}
