package com.ss.android.ugc.aweme.tools.infini.cover.template;

import X.C0SMR;
import X.C0T5S;
import X.C0TEI;
import X.C0U7V;
import X.C0U7W;
import X.C0U83;
import X.C0U9G;
import X.C0U9H;
import X.C1883160yzn;
import X.C2268221DjV;
import X.C2274291DtI;
import X.C738060SqX;
import X.C760580Tll;
import X.C767190TwQ;
import X.C771720U8x;
import X.InterfaceC679930Qey;
import X.InterfaceC741680SwN;
import X.InterfaceC766270Tuw;
import X.InterfaceC769390Tzy;
import X.InterfaceC771440U7v;
import Y.ACListenerS17S0300000_16;
import android.app.Activity;
import android.content.Context;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.note.NoteMobUtils;
import com.ss.android.ugc.aweme.property.VideoCoverEditCoverTemplateHistoryAB;
import com.ss.android.ugc.aweme.publish.settingsmanager.bean.RequestToken;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.slideslip.ApplyEffectConfig;
import com.ss.android.ugc.aweme.sticker.template.GenericTemplate;
import com.ss.android.ugc.aweme.sticker.util.GenericTemplateExtKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.NLEStickerEditorImpl;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.IUndoEditor;
import com.ss.android.ugc.aweme.tools.infini.cover.CoverExtKt;
import com.ss.android.ugc.aweme.tools.infini.cover.selector.utils.CoverTemplateExpandState;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.gamora.editor.effectsticker.ab.EnableEditSlideApplyPreviewFPSMonitorImage;
import com.ss.android.ugc.gamora.editor.effectsticker.mob.EditEffectPanelPerfMonitor;
import com.ss.android.ugc.gamora.editor.effectsticker.utils.AppGenericTemplateService;
import com.ss.ugc.android.editor.core.listener.ActionType;
import com.ss.ugc.android.editor.core.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS122S0101000_18;
import kotlin.jvm.internal.ALambdaS7S0002000_18;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public /* synthetic */ class CoverTemplateComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function3<C0U9G, Integer, Integer, Unit> {
    public CoverTemplateComponent$sceneActions$1$2(Object obj) {
        super(3, obj, CoverTemplateComponent.class, "templateItemClick", "templateItemClick(Lcom/ss/android/ugc/aweme/tools/infini/imagetemplate/bean/Template;II)V", 0);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Unit invoke(C0U9G c0u9g, Integer num, Integer num2) {
        invoke(c0u9g, num.intValue(), num2.intValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void invoke(final C0U9G c0u9g, int i, final int i2) {
        C0U9H c0u9h;
        String template_id;
        String title;
        boolean zIsPixelImageTemplateTypeOfGeneric;
        GenericTemplate genericTemplate;
        GenericTemplate genericTemplate2;
        GenericTemplate genericTemplate3;
        CKGenericTemplateModel genericTemplateModel;
        GenericTemplate genericTemplate4;
        CKGenericTemplateModel genericTemplateModel2;
        final boolean z;
        boolean zIsGenericTemplateReady;
        Float fValueOf;
        CKGenericTemplateModel genericTemplateModel3;
        C0T5S c0t5s;
        InterfaceC679930Qey interfaceC679930Qey;
        String template_id2;
        GenericTemplate genericTemplate5;
        CKGenericTemplateModel genericTemplateModel4;
        List<C0U9H> list;
        String str;
        List<C0U9G> list2;
        List<C0U9H> list3;
        Object next;
        final CoverTemplateComponent coverTemplateComponent = (CoverTemplateComponent) this.receiver;
        InterfaceC769390Tzy interfaceC769390Tzy = (InterfaceC769390Tzy) coverTemplateComponent.h.getValue(coverTemplateComponent, CoverTemplateComponent.z[4]);
        if (interfaceC769390Tzy != null) {
            interfaceC769390Tzy.wm(true);
        }
        if (c0u9g != null && !c0u9g.LIZJ && c0u9g.LIZLLL != null) {
            final InterfaceC741680SwN interfaceC741680SwNRA = coverTemplateComponent.D0().RA();
            C771720U8x c771720U8x = coverTemplateComponent.f13254m;
            String strLJIIIIZZ = null;
            if (c771720U8x != null && (list3 = c771720U8x.LIZ) != null) {
                Iterator<T> it = list3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C0U9H) next).LIZ, c0u9g.LIZ)) {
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
            C771720U8x c771720U8x2 = coverTemplateComponent.f13254m;
            if (c771720U8x2 != null && (list = c771720U8x2.LIZ) != null) {
                for (C0U9H c0u9h2 : list) {
                    String str2 = c0u9h2.LIZ;
                    if (c0u9h != null) {
                        str = c0u9h.LIZ;
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.areEqual(str2, str) && (list2 = c0u9h2.LIZJ) != null) {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            ((C0U9G) it2.next()).LIZJ = false;
                        }
                    }
                }
            }
            final C0U9G c0u9g2 = coverTemplateComponent.n;
            coverTemplateComponent.n = c0u9g;
            if (coverTemplateComponent.I0()) {
                CreationData creationData = coverTemplateComponent.getCreationData();
                Effect effect = c0u9g.LIZLLL;
                if (effect == null || (genericTemplate5 = GenericTemplateExtKt.toGenericTemplate(effect)) == null || (genericTemplateModel4 = genericTemplate5.getGenericTemplateModel()) == null || (template_id2 = genericTemplateModel4.getTemplate_id()) == null) {
                    template_id2 = GeckoXAdapter.INVALID_BUCKET_ID;
                }
                String str3 = c0u9g.LIZIZ;
                if (str3 == null) {
                    str3 = "";
                }
                NoteMobUtils.LJJIJL(creationData, template_id2, str3, Intrinsics.areEqual(c0u9g.LJIIIIZZ, "recommend"));
            } else {
                CreationData creationData2 = coverTemplateComponent.getCreationData();
                Effect effect2 = c0u9g.LIZLLL;
                if (effect2 != null && (genericTemplate4 = GenericTemplateExtKt.toGenericTemplate(effect2)) != null && (genericTemplateModel2 = genericTemplate4.getGenericTemplateModel()) != null) {
                    template_id = genericTemplateModel2.getTemplate_id();
                } else {
                    template_id = null;
                }
                String str4 = c0u9g.LIZIZ;
                Effect effect3 = c0u9g.LIZLLL;
                if (effect3 != null && (genericTemplate3 = GenericTemplateExtKt.toGenericTemplate(effect3)) != null && (genericTemplateModel = genericTemplate3.getGenericTemplateModel()) != null) {
                    title = genericTemplateModel.getTitle();
                } else {
                    title = null;
                }
                Effect effect4 = c0u9g.LIZLLL;
                if (effect4 != null && (genericTemplate2 = GenericTemplateExtKt.toGenericTemplate(effect4)) != null) {
                    zIsPixelImageTemplateTypeOfGeneric = GenericTemplateExtKt.isPixelImageTemplateTypeOfGeneric(genericTemplate2);
                } else {
                    zIsPixelImageTemplateTypeOfGeneric = false;
                }
                Effect effect5 = c0u9g.LIZLLL;
                if (effect5 != null) {
                    genericTemplate = GenericTemplateExtKt.toGenericTemplate(effect5);
                } else {
                    genericTemplate = null;
                }
                NoteMobUtils.LJJL(creationData2, "cover_edit_page", template_id, str4, title, null, zIsPixelImageTemplateTypeOfGeneric, true, "cover_editor", genericTemplate, 64);
            }
            InterfaceC679930Qey interfaceC679930Qey2 = coverTemplateComponent.q;
            if (interfaceC679930Qey2 != null && interfaceC679930Qey2.isShowing() && (interfaceC679930Qey = coverTemplateComponent.q) != null) {
                interfaceC679930Qey.dismiss();
            }
            Activity activityLJ = C2274291DtI.LJ(coverTemplateComponent);
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            creativeStyleProgressBuilder.LIZ.LIZIZ = true;
            String string = activityLJ.getString(R.string.__res_0x7f11717e);
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZJ = string;
            c1883160yzn.LIZLLL = false;
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.VISIBLE);
            creativeStyleProgressBuilder.LIZ.LJII = new ACListenerS17S0300000_16(c0u9g2, c0u9g, coverTemplateComponent, 18);
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(activityLJ, 1532, creativeStyleProgressBuilder);
            coverTemplateComponent.q = interfaceC679930QeyLIZ;
            interfaceC679930QeyLIZ.show();
            Effect effect6 = c0u9g.LIZLLL;
            if (effect6 != null) {
                GenericTemplate genericTemplate6 = GenericTemplateExtKt.toGenericTemplate(effect6);
                if (genericTemplate6 != null) {
                    C2268221DjV.LIZ().LJJJLZIJ();
                    zIsGenericTemplateReady = AppGenericTemplateService.LIZ.isGenericTemplateReady(genericTemplate6);
                } else {
                    zIsGenericTemplateReady = false;
                }
                EditEffectPanelPerfMonitor editEffectPanelPerfMonitorZ0 = coverTemplateComponent.z0();
                long jCurrentTimeMillis = System.currentTimeMillis();
                ApplyEffectConfig applyEffectConfig = new ApplyEffectConfig("click", coverTemplateComponent.getCreationData().getEditReportModel().getEnterMethod(), i2, false, 0L, 0, false, 192);
                GenericTemplate genericTemplateLJIILLIIL = C760580Tll.LJIILLIIL(interfaceC741680SwNRA);
                if (EnableEditSlideApplyPreviewFPSMonitorImage.LIZ() && (c0t5s = (C0T5S) coverTemplateComponent.A0().oP0().getValue()) != null) {
                    fValueOf = Float.valueOf(c0t5s.LIZ);
                } else {
                    fValueOf = null;
                }
                String strLJJIJIL = coverTemplateComponent.A0().r5().getEditor().LJIJJ.invoke().LJ().LJJIJIL();
                GenericTemplate genericTemplate7 = GenericTemplateExtKt.toGenericTemplate(effect6);
                if (genericTemplate7 != null && (genericTemplateModel3 = genericTemplate7.getGenericTemplateModel()) != null) {
                    strLJIIIIZZ = C0U83.LJIIIIZZ(genericTemplateModel3);
                }
                editEffectPanelPerfMonitorZ0.LJIILLIIL(effect6, jCurrentTimeMillis, applyEffectConfig, genericTemplateLJIILLIIL, zIsGenericTemplateReady, "pixel_mix_cover_image_template_list", strLJIIIIZZ, fValueOf, strLJJIJIL);
            }
            coverTemplateComponent.z0().LJJII(c0u9g.LIZLLL, System.currentTimeMillis());
            Integer requestCode = coverTemplateComponent.getCreationData().getEditReportModel().getRequestCode();
            int uniqueCode = RequestToken.MIDDLE_VIDEO_CHOOSE_COVER_NEW.getUniqueCode();
            if (requestCode != null && requestCode.intValue() == uniqueCode) {
                z = true;
            } else {
                z = false;
            }
            coverTemplateComponent.D0().zh1(c0u9g, new C0U7W() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateComponent$templateItemClick$3
                @Override // X.C0U7W
                public final void onSuccess() {
                    InterfaceC679930Qey interfaceC679930Qey3;
                    InterfaceC679930Qey interfaceC679930Qey4 = coverTemplateComponent.q;
                    if (interfaceC679930Qey4 != null && interfaceC679930Qey4.isShowing() && (interfaceC679930Qey3 = coverTemplateComponent.q) != null) {
                        interfaceC679930Qey3.dismiss();
                    }
                    coverTemplateComponent.z0().LJJIFFI(c0u9g.LIZLLL, System.currentTimeMillis());
                    if (Intrinsics.areEqual(interfaceC741680SwNRA, coverTemplateComponent.D0().RA())) {
                        if (!Intrinsics.areEqual(c0u9g, coverTemplateComponent.n)) {
                            return;
                        }
                        InterfaceC771440U7v interfaceC771440U7vD0 = coverTemplateComponent.D0();
                        final InterfaceC741680SwN interfaceC741680SwN = interfaceC741680SwNRA;
                        final C0U9G c0u9g3 = c0u9g;
                        final CoverTemplateComponent coverTemplateComponent2 = coverTemplateComponent;
                        final boolean z2 = z;
                        final C0U9G c0u9g4 = c0u9g2;
                        final int i3 = i2;
                        interfaceC771440U7vD0.Eo(interfaceC741680SwN, c0u9g3, new C0U7V() { // from class: com.ss.android.ugc.aweme.tools.infini.cover.template.CoverTemplateComponent$templateItemClick$3$onSuccess$1
                            @Override // X.C0U7V
                            public final void LIZ(InterfaceC741680SwN interfaceC741680SwN2) {
                                String str5;
                                NLEStickerEditorImpl nLEStickerEditorImpl;
                                HashMap<String, TextTemplateParams> map;
                                String effectId;
                                String template_id3;
                                Effect effect7;
                                GenericTemplate genericTemplate8;
                                CKGenericTemplateModel genericTemplateModel5;
                                Effect effect8;
                                GenericTemplate genericTemplate9;
                                int iIndexOf;
                                List<C0U9H> list4;
                                String str6;
                                Context contextLJFF = C2274291DtI.LJFF(coverTemplateComponent2);
                                CreationData creationData3 = coverTemplateComponent2.getCreationData();
                                InterfaceC741680SwN interfaceC741680SwN3 = interfaceC741680SwN;
                                CoverTemplateComponent coverTemplateComponent3 = coverTemplateComponent2;
                                C767190TwQ c767190TwQLIZIZ = CoverExtKt.LIZIZ(contextLJFF, creationData3, interfaceC741680SwN3, (C738060SqX) coverTemplateComponent3.f.getValue(coverTemplateComponent3, CoverTemplateComponent.z[2]));
                                if (c767190TwQLIZIZ != null) {
                                    C0U9G c0u9g5 = c0u9g3;
                                    CoverTemplateComponent coverTemplateComponent4 = coverTemplateComponent2;
                                    C0U9G c0u9g6 = c0u9g4;
                                    int i4 = i3;
                                    if (!Intrinsics.areEqual(c0u9g5, coverTemplateComponent4.n)) {
                                        return;
                                    }
                                    if (c0u9g6 != null) {
                                        c0u9g6.LIZJ = false;
                                    }
                                    if (c0u9g5 != null) {
                                        c0u9g5.LIZJ = true;
                                    }
                                    C771720U8x c771720U8x3 = coverTemplateComponent4.f13254m;
                                    if (c771720U8x3 != null && (list4 = c771720U8x3.LIZ) != null) {
                                        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list4, 10));
                                        Iterator<T> it3 = list4.iterator();
                                        while (it3.hasNext()) {
                                            arrayList.add(((C0U9H) it3.next()).LIZ);
                                        }
                                        if (c0u9g5 != null) {
                                            str6 = c0u9g5.LIZ;
                                        } else {
                                            str6 = null;
                                        }
                                        iIndexOf = arrayList.indexOf(str6);
                                    } else {
                                        iIndexOf = -1;
                                    }
                                    if (VideoCoverEditCoverTemplateHistoryAB.LIZ() && coverTemplateComponent4.N0()) {
                                        coverTemplateComponent4.setState(new ALambdaS7S0002000_18(iIndexOf, i4, 2));
                                    } else {
                                        coverTemplateComponent4.setState(new ALambdaS122S0101000_18(iIndexOf, c0u9g5, 9));
                                    }
                                    coverTemplateComponent4.A0().rL(null, c767190TwQLIZIZ, true, null);
                                    ((InterfaceC766270Tuw) coverTemplateComponent4.e.getValue(coverTemplateComponent4, CoverTemplateComponent.z[1])).Nj0(CoverTemplateExpandState.COLLAPSE);
                                }
                                EditEffectPanelPerfMonitor editEffectPanelPerfMonitorZ02 = coverTemplateComponent2.z0();
                                Effect effect9 = c0u9g3.LIZLLL;
                                System.currentTimeMillis();
                                if (!z2) {
                                    str5 = "0";
                                } else if (coverTemplateComponent2.O0()) {
                                    str5 = ProfileManager.VERSION;
                                } else {
                                    str5 = "2";
                                }
                                editEffectPanelPerfMonitorZ02.LJIJ(effect9, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("video_cover_type", str5)));
                                C0SMR c0smr = new C0SMR(ActionType.EDIT_OR_PROCESS_COVER_TEMPLATE.getNameId());
                                IUndoEditor iUndoEditorLJIIZILJ = coverTemplateComponent2.A0().r5().getEditor().LJIIZILJ();
                                String strLIZIZ = GsonUtil.LIZIZ(c0smr);
                                Intrinsics.checkNotNullExpressionValue(strLIZIZ, "toJson(...)");
                                iUndoEditorLJIIZILJ.LJLZ(null, null, strLIZIZ);
                                INLEStickerEditor iNLEStickerEditorLJIILJJIL = coverTemplateComponent2.A0().r5().getEditor().LJIILJJIL();
                                if ((iNLEStickerEditorLJIILJJIL instanceof NLEStickerEditorImpl) && (nLEStickerEditorImpl = (NLEStickerEditorImpl) iNLEStickerEditorLJIILJJIL) != null && (map = nLEStickerEditorImpl.LJI) != null) {
                                    CoverTemplateComponent coverTemplateComponent5 = coverTemplateComponent2;
                                    for (Map.Entry<String, TextTemplateParams> entry : map.entrySet()) {
                                        String presetUUIDs = entry.getValue().getPresetUUIDs();
                                        if (presetUUIDs != null) {
                                            C0U9G c0u9g7 = coverTemplateComponent5.n;
                                            if (c0u9g7 != null && (effect8 = c0u9g7.LIZLLL) != null && (genericTemplate9 = GenericTemplateExtKt.toGenericTemplate(effect8)) != null) {
                                                effectId = genericTemplate9.getEffectId();
                                            } else {
                                                effectId = null;
                                            }
                                            if (Intrinsics.areEqual(presetUUIDs, effectId)) {
                                                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) entry.getValue().b.values());
                                                CreationData creationData4 = coverTemplateComponent5.getCreationData();
                                                C0U9G c0u9g8 = coverTemplateComponent5.n;
                                                if (c0u9g8 == null || (effect7 = c0u9g8.LIZLLL) == null || (genericTemplate8 = GenericTemplateExtKt.toGenericTemplate(effect7)) == null || (genericTemplateModel5 = genericTemplate8.getGenericTemplateModel()) == null || (template_id3 = genericTemplateModel5.getTemplate_id()) == null) {
                                                    template_id3 = GeckoXAdapter.INVALID_BUCKET_ID;
                                                }
                                                String strLIZ = C0TEI.LIZ(mutableList);
                                                if (strLIZ == null) {
                                                    strLIZ = "";
                                                }
                                                NoteMobUtils.LJIIL(creationData4, "", template_id3, strLIZ, "cover_template", "cover_template");
                                            }
                                        }
                                    }
                                }
                            }

                            @Override // X.C0U7V
                            public final void onFail(Integer num, String msg) {
                                String str5;
                                Intrinsics.checkNotNullParameter(msg, "msg");
                                CoverTemplateComponent coverTemplateComponent3 = coverTemplateComponent2;
                                coverTemplateComponent3.n = c0u9g4;
                                EditEffectPanelPerfMonitor editEffectPanelPerfMonitorZ02 = coverTemplateComponent3.z0();
                                Effect effect7 = c0u9g3.LIZLLL;
                                long jCurrentTimeMillis2 = System.currentTimeMillis();
                                if (!z2) {
                                    str5 = "0";
                                } else if (coverTemplateComponent2.O0()) {
                                    str5 = ProfileManager.VERSION;
                                } else {
                                    str5 = "2";
                                }
                                EditEffectPanelPerfMonitor.LJIL(editEffectPanelPerfMonitorZ02, effect7, jCurrentTimeMillis2, num, msg, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("video_cover_type", str5)), 16);
                            }
                        });
                        return;
                    }
                    InterfaceC771440U7v interfaceC771440U7vD02 = coverTemplateComponent.D0();
                    InterfaceC741680SwN interfaceC741680SwN2 = interfaceC741680SwNRA;
                    final C0U9G c0u9g5 = c0u9g;
                    interfaceC771440U7vD02.Eo(interfaceC741680SwN2, c0u9g5, new C0U7V() { // from class: X.0U9K
                        @Override // X.C0U7V
                        public final void onFail(Integer num, String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                        }

                        @Override // X.C0U7V
                        public final void LIZ(InterfaceC741680SwN interfaceC741680SwN3) {
                            c0u9g5.LIZJ = false;
                        }
                    });
                }

                @Override // X.C0U7W
                public final void onProgress(float f) {
                    if (!Intrinsics.areEqual(c0u9g, coverTemplateComponent.n)) {
                        return;
                    }
                    c0u9g.LJ = f;
                    InterfaceC679930Qey interfaceC679930Qey3 = coverTemplateComponent.q;
                    if (interfaceC679930Qey3 != null) {
                        interfaceC679930Qey3.T1((int) f);
                    }
                }

                @Override // X.C0U7W
                public final void onFail(String msg, int i3) {
                    InterfaceC679930Qey interfaceC679930Qey3;
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC679930Qey interfaceC679930Qey4 = coverTemplateComponent.q;
                    if (interfaceC679930Qey4 != null && interfaceC679930Qey4.isShowing() && (interfaceC679930Qey3 = coverTemplateComponent.q) != null) {
                        interfaceC679930Qey3.dismiss();
                    }
                    if (!Intrinsics.areEqual(c0u9g, coverTemplateComponent.n)) {
                        return;
                    }
                    CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f118ab5, C2274291DtI.LJ(coverTemplateComponent));
                }
            }, false);
        }
    }
}
