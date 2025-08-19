package com.ss.android.ugc.aweme.tools.infini.text;

import X.C0S4R;
import X.C2274291DtI;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C731840SgV;
import X.C732290ShE;
import X.C733290Siq;
import X.C733600SjL;
import X.C733620SjN;
import X.C733960Sjv;
import X.C736350Snm;
import X.C736360Snn;
import X.C741020SvJ;
import X.InterfaceC1882870yzK;
import X.InterfaceC383470Ety;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC732660Shp;
import X.InterfaceC732900SiD;
import X.InterfaceC733940Sjt;
import X.InterfaceC733950Sju;
import X.InterfaceC734140SkD;
import X.InterfaceC737140Sp3;
import X.InterfaceC740560SuZ;
import X.InterfaceC741680SwN;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.bytedance.als.LogicComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.INLEStickerRuntime;
import com.bytedance.ies.nle.editor_jni.NLENode;
import com.bytedance.ies.nle.editor_jni.NLEStyText;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateParam;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.editSticker.text.view.TextStickerEditText;
import com.ss.android.ugc.aweme.im.service.rips.NoticeSessionUtilsKt;
import com.ss.android.ugc.aweme.property.EnableVideoTemplateProceedEditOfOneClickFilmFix3250;
import com.ss.android.ugc.aweme.property.TextPanelAndAdvanceSupportNewTextTemplate;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.delegate.IEditPageEventsDelegate;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.ui.v2.NewInfiniSubtitleScene;
import com.ss.android.ugc.gamora.editor.v2.sticker.core.EditStickerAdaptApi;
import com.ss.android.ugc.tools.performance.ALSComponentFirstFrameMonitor$MonitorScene;
import com.ss.android.ugc.tools.sticker.ab.FixNewTextTemplateBug;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes10.dex */
public final class InfiniEditTextTemplateLogicComponent extends LogicComponent<InterfaceC740560SuZ> implements InterfaceC740560SuZ, InterfaceC680210QfQ, InterfaceC1882870yzK {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final C680150QfK b;
    public final C680150QfK c;
    public final C680160QfL d;
    public final C680160QfL e;
    public final C680150QfK f;
    public String g;

    @Override // com.bytedance.als.LogicComponent
    public final InterfaceC383470Ety getApiComponent() {
        return this;
    }

    @Override // X.InterfaceC1882870yzK
    public final String getForceComponentName() {
        return "InfiniEditTextTemplateLogicComponent";
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    @Override // X.InterfaceC1882870yzK
    public final ALSComponentFirstFrameMonitor$MonitorScene getForceMonitorScene() {
        return ALSComponentFirstFrameMonitor$MonitorScene.EDIT_PAGE;
    }

    public final IEditPageEventsDelegate jy() {
        return (IEditPageEventsDelegate) this.b.getValue(this, h[0]);
    }

    public final EditStickerAdaptApi s0() {
        return (EditStickerAdaptApi) this.f.getValue(this, h[4]);
    }

    public final InfiniWindowsPreviewApi t0() {
        return (InfiniWindowsPreviewApi) this.c.getValue(this, h[1]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfiniEditTextTemplateLogicComponent.class, "eventsDelegate", "getEventsDelegate()Lcom/ss/android/ugc/aweme/sticker/delegate/IEditPageEventsDelegate;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfiniEditTextTemplateLogicComponent.class, "previewApi", "getPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(InfiniEditTextTemplateLogicComponent.class, "textStickerApi", "getTextStickerApi()Lcom/ss/android/ugc/aweme/sticker/TextStickerApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(InfiniEditTextTemplateLogicComponent.class, "editStickerApi", "getEditStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(InfiniEditTextTemplateLogicComponent.class, "editStickerAdaptApi", "getEditStickerAdaptApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerAdaptApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
    }

    @Override // X.InterfaceC740560SuZ
    public final void Cf1(C733600SjL sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        InterfaceC734140SkD interfaceC734140SkD = (InterfaceC734140SkD) this.d.getValue(this, h[2]);
        if (interfaceC734140SkD != null) {
            interfaceC734140SkD.o71(sticker, 0);
        }
    }

    public InfiniEditTextTemplateLogicComponent(ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = diContainer;
        this.b = C680170QfM.LIZ(diContainer, IEditPageEventsDelegate.class);
        this.c = C680170QfM.LIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.d = C680170QfM.LIZIZ(diContainer, InterfaceC734140SkD.class);
        this.e = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.f = C680170QfM.LIZ(diContainer, EditStickerAdaptApi.class);
        this.g = "";
    }

    @Override // X.InterfaceC740560SuZ
    public final NLETrackSlot Bi1(String stickerUUID, String packUUID) {
        NLENode nLENodeDeepClone;
        Intrinsics.checkNotNullParameter(stickerUUID, "stickerUUID");
        Intrinsics.checkNotNullParameter(packUUID, "packUUID");
        NLETrackSlot nLETrackSlotLJJJJJL = jy().getEditor().LJJJJJL(stickerUUID, packUUID);
        if (nLETrackSlotLJJJJJL != null) {
            nLENodeDeepClone = nLETrackSlotLJJJJJL.deepClone(false);
        } else {
            nLENodeDeepClone = null;
        }
        return NLETrackSlot.LJJJJL(nLENodeDeepClone);
    }

    @Override // X.InterfaceC740560SuZ
    public final void Uq0(C733600SjL sticker, Pair<Integer, Integer> surfaceViewSize) {
        String uuid;
        int layer;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuXw0;
        C736360Snn c736360SnnLJIIIZ;
        InfiniPackData data;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(surfaceViewSize, "surfaceViewSize");
        InterfaceC732900SiD editor = jy().getEditor();
        InterfaceC741680SwN interfaceC741680SwNR5 = t0().r5();
        if (interfaceC741680SwNR5 == null || (data = interfaceC741680SwNR5.getData()) == null || (uuid = data.getUuid()) == null) {
            uuid = "";
        }
        TextTemplateStickerModel textTemplateStickerModel = sticker.L.LIZIZ;
        String uuid2 = textTemplateStickerModel.getUuid();
        float offsetX = textTemplateStickerModel.getOffsetX();
        float offsetY = textTemplateStickerModel.getOffsetY();
        float rotation = textTemplateStickerModel.getRotation();
        float scale = textTemplateStickerModel.getScale();
        if (textTemplateStickerModel.getLayer() == 40001) {
            layer = 4;
        } else if (TextPanelAndAdvanceSupportNewTextTemplate.LIZ() && !sticker.L.LIZIZ.getInPixelTemplate()) {
            layer = C733620SjN.LIZ;
        } else {
            layer = sticker.L.LIZIZ.getLayer();
        }
        editor.LLFZ(uuid2, C733960Sjv.LJIIIIZZ(offsetX), C733960Sjv.LJIIIZ(offsetY), scale, rotation, 1.0f, 0L, -2L, Integer.valueOf(layer), uuid, null);
        if (TextPanelAndAdvanceSupportNewTextTemplate.LIZ()) {
            sticker.Q = layer;
            InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.e.getValue(this, h[3]);
            if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null && (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) != null && (interfaceC733950SjuXw0 = editStickerServiceApi.Xw0()) != null && (c736360SnnLJIIIZ = interfaceC733950SjuXw0.LJIIIZ()) != null) {
                c736360SnnLJIIIZ.LJIIJ(sticker);
            }
        }
        ViewGroup viewGroup = null;
        if (TextPanelAndAdvanceSupportNewTextTemplate.LIZ() && sticker.L.LIZIZ.isUseNewTextTemplate()) {
            sticker.LLFFF(C733960Sjv.LJIIIIZZ(offsetX));
            ViewParent parent = sticker.L0.LJJIII().getParent();
            if (parent instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent;
            }
            C736350Snm.LIZ.getClass();
            sticker.LLFII(((C733960Sjv.LJIIIZ(offsetY) * C736350Snm.LIZJ(viewGroup)) + C736350Snm.LJIILIIL(viewGroup)) / C736350Snm.LJII(viewGroup));
            sticker.LLILII();
            return;
        }
        if (C731840SgV.LIZ(sticker) && !sticker.L.LIZIZ.isUseNewTextTemplate()) {
            sticker.LLFFF(C733960Sjv.LJIIIIZZ(offsetX));
            ViewParent parent2 = sticker.L0.LJJIII().getParent();
            if (parent2 instanceof ViewGroup) {
                viewGroup = (ViewGroup) parent2;
            }
            C736350Snm.LIZ.getClass();
            sticker.LLFII(((C733960Sjv.LJIIIZ(offsetY) * C736350Snm.LIZJ(viewGroup)) + C736350Snm.LJIILIIL(viewGroup)) / C736350Snm.LJII(viewGroup));
            sticker.LLILII();
            return;
        }
        if (sticker.L.LIZIZ.isUseNewTextTemplate()) {
            if (!t0().isPlaying()) {
                t0().Ci0();
            }
            INLEStickerRuntime iNLEStickerRuntimeLJIIIZ = t0().r5().getEditor().LJIJJ.invoke().LJIIIZ();
            if (iNLEStickerRuntimeLJIIIZ != null) {
                iNLEStickerRuntimeLJIIIZ.LJJJJZI(sticker.L.LIZIZ.getUuid());
            }
            t0().LLIL();
        }
        if (sticker.L.LIZIZ.isUseNewTextTemplate()) {
            sticker.L0.LJJIIZ(AFLambdaS315S0000000_17.get$arr$(342));
        } else {
            NoticeSessionUtilsKt.LJ(45L, new ALambdaS291S0300000_17(sticker, (C733600SjL) surfaceViewSize, (Pair<Integer, Integer>) this, (InfiniEditTextTemplateLogicComponent) 21));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v3, types: [X.0Skd, java.lang.String] */
    @Override // X.InterfaceC740560SuZ
    public final C733600SjL Aq(TextTemplateStickerModel model, Pair<Integer, Integer> surfaceViewSize, Function1<? super C733290Siq, C733290Siq> config) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC732660Shp editStickerServiceApi;
        InterfaceC733950Sju interfaceC733950SjuM6;
        boolean z;
        Long lValueOf;
        TextTemplateParam textTemplateParamLIZIZ;
        BaseStickerParams baseStickerParamsLJIJI;
        C733600SjL c733600SjLUn;
        Throwable th;
        Boolean boolValueOf;
        C732290ShE c732290ShE;
        TextTemplateStickerModel textTemplateStickerModel;
        List<TextContent> textList;
        TextContent textContent;
        Iterable asJsonArray;
        boolean z2;
        String asString;
        TextTemplateParams textTemplateParams;
        PackEditorRuntime editor;
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL;
        InterfaceC733940Sjt interfaceC733940SjtLJLJLLL;
        InterfaceC733940Sjt interfaceC733940SjtLJLJLLL2;
        NLETrackSlot segment;
        InfiniPackData data;
        String uuid;
        String uuid2;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf02;
        InterfaceC732660Shp editStickerServiceApi2;
        InterfaceC733950Sju interfaceC733950SjuM62;
        Object next;
        String value;
        boolean zBooleanValue;
        InfiniPackData data2;
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(surfaceViewSize, "surfaceViewSize");
        Intrinsics.checkNotNullParameter(config, "config");
        C733600SjL c733600SjLUn2 = null;
        String str = "";
        if (model.isUseNewTextTemplate()) {
            InterfaceC741680SwN interfaceC741680SwNR5 = t0().r5();
            if (interfaceC741680SwNR5 == null || (data2 = interfaceC741680SwNR5.getData()) == null || (uuid2 = data2.getUuid()) == null) {
                uuid2 = "";
            }
            InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.e.getValue(this, h[3]);
            if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf02 = interfaceC730710Seg.hf0()) != null && (editStickerServiceApi2 = interfaceC737140Sp3Hf02.getEditStickerServiceApi()) != null && (interfaceC733950SjuM62 = editStickerServiceApi2.M6(uuid2)) != null && interfaceC733950SjuM62.LJIILL()) {
                model.setNeedExtraBoundingBoxPadding(Boolean.TRUE);
                InterfaceC732900SiD editor2 = s0().jy().getEditor();
                String path = model.getPath();
                if (path == null) {
                    path = "";
                }
                List<String> dependResIDList = model.getDependResIDList();
                List<String> dependResPathList = model.getDependResPathList();
                float fLJIIIIZZ = C733960Sjv.LJIIIIZZ(model.getOffsetX());
                float fLJIIIZ = C733960Sjv.LJIIIZ(model.getOffsetY());
                Map<Integer, String> textMap = model.getTextMap();
                int layer = model.getLayer();
                float scale = model.getScale();
                float rotation = model.getRotation();
                Object obj = null;
                String str2 = uuid2;
                model.setUuid(editor2.LJJIZ(path, dependResIDList, dependResPathList, fLJIIIIZZ, fLJIIIZ, textMap, layer, str2, Float.valueOf(scale), Float.valueOf(rotation), Long.valueOf(model.getStartTime()), Long.valueOf(model.getEndTime()), model.getHighlightList(), null, model.getSubtitlesId(), model.getSubtitlesTemplateId(), null, model.getTemplateTextModes(), model.getTemplateTextColors(), model.getTemplateAlignModes(), model.getTemplateFontTypes(), null, model.getEffectID(), model.getTabId()));
                List<TextContent> textList2 = model.getTextList();
                model.getTextList().clear();
                TextTemplateParams textTemplateParamsLJLI = jy().getEditor().LJLI(model.getUuid(), uuid2);
                if (textTemplateParamsLJLI != null) {
                    Iterator it = CollectionsKt___CollectionsKt.sorted(textTemplateParamsLJLI.b.keySet()).iterator();
                    while (it.hasNext()) {
                        int iIntValue = ((Number) it.next()).intValue();
                        Iterator<T> it2 = textList2.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (((TextContent) next).getIndex() == iIntValue) {
                                    break;
                                }
                            } else {
                                next = null;
                                break;
                            }
                        }
                        TextContent textContent2 = (TextContent) next;
                        if (textContent2 != null) {
                            value = textContent2.getValue();
                        } else {
                            value = null;
                        }
                        if (value == null && (value = textTemplateParamsLJLI.b.get(Integer.valueOf(iIntValue))) == null) {
                            value = "";
                        }
                        ?? r25 = obj;
                        TextContent textContent3 = new TextContent(iIntValue, value, 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)), r25, 0.0f, 0.0f, 0, 0, false, r25, r25, r25);
                        textContent3.setWidgetName(textTemplateParamsLJLI.d.get(Integer.valueOf(iIntValue)));
                        Boolean bool = (Boolean) textTemplateParamsLJLI.c.get(Integer.valueOf(iIntValue));
                        if (bool != null) {
                            zBooleanValue = bool.booleanValue();
                        } else {
                            zBooleanValue = false;
                        }
                        textContent3.setMainTitle(zBooleanValue);
                        model.getTextList().add(textContent3);
                        obj = r25;
                    }
                }
                InterfaceC734140SkD textStickerApi = s0().hf0().getTextStickerApi();
                if (textStickerApi != null) {
                    return textStickerApi.Un(model, uuid2, AFLambdaS373S0000000_17.get$arr$(71));
                }
            } else {
                CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114e59, C2274291DtI.LJFF(this));
            }
            return null;
        }
        InterfaceC741680SwN interfaceC741680SwNR52 = t0().r5();
        if (interfaceC741680SwNR52 != null && (data = interfaceC741680SwNR52.getData()) != null && (uuid = data.getUuid()) != null) {
            str = uuid;
        }
        C680160QfL c680160QfL = this.e;
        KProperty<?>[] kPropertyArr = h;
        InterfaceC730710Seg interfaceC730710Seg2 = (InterfaceC730710Seg) c680160QfL.getValue(this, kPropertyArr[3]);
        if (interfaceC730710Seg2 != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg2.hf0()) != null && (editStickerServiceApi = interfaceC737140Sp3Hf0.getEditStickerServiceApi()) != null && (interfaceC733950SjuM6 = editStickerServiceApi.M6(str)) != null && interfaceC733950SjuM6.LJIILL()) {
            if (model.getSegment() != null) {
                z = true;
            } else {
                z = false;
            }
            if (z && ((((interfaceC733940SjtLJLJLLL = jy().LIZLLL().LJLJLLL()) != null && interfaceC733940SjtLJLJLLL.LIZIZ(str)) || ((interfaceC733940SjtLJLJLLL2 = jy().LIZLLL().LJLJLLL()) != null && interfaceC733940SjtLJLJLLL2.LIZ(str))) && (segment = model.getSegment()) != null)) {
                jy().getEditor().LJJJJL(segment, model.getPresetUUIDs(), str);
                String uuid3 = segment.getUUID();
                if (uuid3 != null) {
                    model.setUuid(uuid3);
                }
                float offsetX = model.getOffsetX();
                float offsetY = model.getOffsetY();
                float centerX = model.getCenterX();
                float centerY = model.getCenterY();
                InterfaceC734140SkD interfaceC734140SkD = (InterfaceC734140SkD) this.d.getValue(this, kPropertyArr[2]);
                if (interfaceC734140SkD != null && (c733600SjLUn2 = interfaceC734140SkD.Un(model, str, AFLambdaS373S0000000_17.get$arr$(71))) != null) {
                    c733600SjLUn2.L.LIZIZ.setOffsetX(offsetX);
                    c733600SjLUn2.L.LIZIZ.setOffsetY(offsetY);
                    c733600SjLUn2.L.LIZIZ.setCenterX(centerX);
                    c733600SjLUn2.L.LIZIZ.setCenterY(centerY);
                    Uq0(c733600SjLUn2, surfaceViewSize);
                }
                return c733600SjLUn2;
            }
            InterfaceC732900SiD editor3 = jy().getEditor();
            String path2 = model.getPath();
            List<String> dependResIDList2 = model.getDependResIDList();
            List<String> dependResPathList2 = model.getDependResPathList();
            float fLJIIIIZZ2 = C733960Sjv.LJIIIIZZ(model.getOffsetX());
            float fLJIIIZ2 = C733960Sjv.LJIIIZ(model.getOffsetY());
            Map<Integer, String> textMap2 = model.getTextMap();
            int layer2 = model.getLayer();
            Map<Integer, Integer> templateTextModes = model.getTemplateTextModes();
            Map<Integer, Integer> templateTextColors = model.getTemplateTextColors();
            Map<Integer, Integer> templateAlignModes = model.getTemplateAlignModes();
            Map<Integer, String> templateFontTypes = model.getTemplateFontTypes();
            String presetUUIDs = model.getPresetUUIDs();
            List<NLEStyText> style = model.getStyle();
            Float fValueOf = Float.valueOf(model.getScale());
            Float fValueOf2 = Float.valueOf(model.getRotation());
            String effectID = model.getEffectID();
            String tabId = model.getTabId();
            Long lValueOf2 = Long.valueOf(model.getStartTime());
            if (model.getEndTime() > 0) {
                lValueOf = Long.valueOf(model.getEndTime());
            } else {
                lValueOf = null;
            }
            model.setUuid(editor3.LJIJJ(path2, dependResIDList2, dependResPathList2, fLJIIIIZZ2, fLJIIIZ2, textMap2, layer2, templateTextModes, templateTextColors, templateAlignModes, templateFontTypes, presetUUIDs, str, style, fValueOf, fValueOf2, effectID, tabId, lValueOf2, lValueOf));
            String strLJLJI = jy().getEditor().LJLJI(model.getUuid(), str);
            if (strLJLJI != null && (textTemplateParamLIZIZ = C741020SvJ.LIZIZ(strLJLJI)) != null) {
                textTemplateParamLIZIZ.setDuration(jy().getEditor().LJJLIIIJ(str) / 1000.0f);
            } else {
                textTemplateParamLIZIZ = null;
            }
            int canvasWidthOnSurface = t0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface();
            int canvasHeightOnSurface = t0().r5().getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
            if (textTemplateParamLIZIZ != null) {
                if (textTemplateParamLIZIZ.getTextList() != null && (!r1.isEmpty())) {
                    model.getTextList().clear();
                    model.getTextList().addAll(textTemplateParamLIZIZ.getTextList());
                }
                if (C0S4R.LIZ()) {
                    model.setCenterX(C733960Sjv.LIZJ(textTemplateParamLIZIZ.getPosition().get(0).floatValue(), canvasWidthOnSurface, true));
                } else {
                    model.setCenterX(C733960Sjv.LIZJ(textTemplateParamLIZIZ.getPosition().get(0).floatValue(), surfaceViewSize.getFirst().intValue(), true));
                }
                model.setCenterY(C733960Sjv.LIZLLL(textTemplateParamLIZIZ.getPosition().get(1).floatValue(), canvasHeightOnSurface, true));
                model.setWidth((((textTemplateParamLIZIZ.getBoundingBox().get(2).floatValue() - textTemplateParamLIZIZ.getBoundingBox().get(0).floatValue()) * surfaceViewSize.getFirst().floatValue()) * 0.5f) / textTemplateParamLIZIZ.getScale().get(0).floatValue());
                float f = canvasHeightOnSurface;
                model.setHeight((((textTemplateParamLIZIZ.getBoundingBox().get(3).floatValue() - textTemplateParamLIZIZ.getBoundingBox().get(1).floatValue()) * f) * 0.5f) / textTemplateParamLIZIZ.getScale().get(1).floatValue());
                model.setOffsetX(textTemplateParamLIZIZ.getPosition().get(0).floatValue());
                model.setOffsetY(textTemplateParamLIZIZ.getPosition().get(1).floatValue());
                List<TextContent> textList3 = textTemplateParamLIZIZ.getTextList();
                if (textList3 != null) {
                    for (TextContent textContent4 : textList3) {
                        textContent4.setWidth((((textContent4.getBoundingBox().get(2).floatValue() - textContent4.getBoundingBox().get(0).floatValue()) * canvasWidthOnSurface) * 0.5f) / textTemplateParamLIZIZ.getScale().get(0).floatValue());
                        textContent4.setHeight((((textContent4.getBoundingBox().get(3).floatValue() - textContent4.getBoundingBox().get(1).floatValue()) * f) * 0.5f) / textTemplateParamLIZIZ.getScale().get(1).floatValue());
                        textContent4.setMarginTop((int) ((C733960Sjv.LIZIZ(textContent4.getBoundingBox().get(3).floatValue(), canvasHeightOnSurface) - C733960Sjv.LIZIZ(textTemplateParamLIZIZ.getBoundingBox().get(3).floatValue(), canvasHeightOnSurface)) / textTemplateParamLIZIZ.getScale().get(1).floatValue()));
                        textContent4.setMarginLeft((int) ((C733960Sjv.LIZ(textContent4.getBoundingBox().get(0).floatValue(), surfaceViewSize.getFirst().intValue()) - C733960Sjv.LIZ(textTemplateParamLIZIZ.getBoundingBox().get(0).floatValue(), surfaceViewSize.getFirst().intValue())) / textTemplateParamLIZIZ.getScale().get(0).floatValue()));
                    }
                }
            }
            InterfaceC741680SwN interfaceC741680SwNWp0 = t0().wp0(str);
            if (interfaceC741680SwNWp0 != null && (editor = interfaceC741680SwNWp0.getEditor()) != null && (iNLEStickerEditorRuntimeLJIILJJIL = editor.LJIILJJIL()) != null) {
                baseStickerParamsLJIJI = iNLEStickerEditorRuntimeLJIILJJIL.LJIJI(model.getUuid());
            } else {
                baseStickerParamsLJIJI = null;
            }
            if ((baseStickerParamsLJIJI instanceof TextTemplateParams) && (textTemplateParams = (TextTemplateParams) baseStickerParamsLJIJI) != null) {
                model.setStyle(textTemplateParams.j);
            }
            InterfaceC734140SkD interfaceC734140SkD2 = (InterfaceC734140SkD) this.d.getValue(this, h[2]);
            if (interfaceC734140SkD2 != null) {
                c733600SjLUn = interfaceC734140SkD2.Un(model, str, config);
            } else {
                c733600SjLUn = null;
            }
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(model.getPath());
                sb.append("/content.json");
                FileReader fileReader = new FileReader(StringBuilderCache.release(sb));
                try {
                    JsonArray asJsonArray2 = new JsonParser().parse(fileReader).getAsJsonObject().getAsJsonObject("root").getAsJsonArray("children");
                    Intrinsics.checkNotNullExpressionValue(asJsonArray2, "getAsJsonArray(...)");
                    ArrayList arrayList = new ArrayList();
                    Iterator<JsonElement> it3 = asJsonArray2.iterator();
                    while (it3.hasNext()) {
                        try {
                            JsonElement next2 = it3.next();
                            JsonPrimitive asJsonPrimitive = next2.getAsJsonObject().getAsJsonPrimitive("type");
                            if (asJsonPrimitive != null) {
                                asString = asJsonPrimitive.getAsString();
                            } else {
                                asString = null;
                            }
                            if (Intrinsics.areEqual(asString, "text")) {
                                arrayList.add(next2);
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            th = null;
                            try {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.tex.inf62", "addOldTextTemplateSticker", "java/lang/Throwable", ProfileManager.VERSION);
                                try {
                                    throw th;
                                } catch (Throwable th3) {
                                    th = th3;
                                    CloseableKt.closeFinally(fileReader, th);
                                    throw th;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                th = th;
                            }
                        }
                    }
                    Iterator it4 = arrayList.iterator();
                    int i = 0;
                    while (it4.hasNext()) {
                        Object next3 = it4.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        JsonArray asJsonArray3 = ((JsonElement) next3).getAsJsonObject().getAsJsonArray("tags");
                        if (asJsonArray3 != null && (asJsonArray = asJsonArray3.getAsJsonArray()) != null) {
                            if (!(asJsonArray instanceof Collection) || !((Collection) asJsonArray).isEmpty()) {
                                Iterator<JsonElement> it5 = asJsonArray.iterator();
                                while (it5.hasNext()) {
                                    if (Intrinsics.areEqual(it5.next().getAsString(), "main_title")) {
                                        z2 = true;
                                        break;
                                    }
                                }
                            }
                            z2 = false;
                            boolValueOf = Boolean.valueOf(z2);
                        } else {
                            boolValueOf = null;
                        }
                        if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) && c733600SjLUn != null && (c732290ShE = c733600SjLUn.L) != null && (textTemplateStickerModel = c732290ShE.LIZIZ) != null && (textList = textTemplateStickerModel.getTextList()) != null && (textContent = (TextContent) CollectionsKt___CollectionsKt.getOrNull(textList, i)) != null) {
                            textContent.setMainTitle(true);
                        }
                        i = i2;
                    }
                    CloseableKt.closeFinally(fileReader, null);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return c733600SjLUn;
                } catch (Throwable th5) {
                    th = th5;
                    th = null;
                }
            } catch (Throwable th6) {
                CatcherTrace.reportThrowable(th6, "c.s.a.u.aw.t.inf.tex.inf62", "addOldTextTemplateSticker", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th6));
                return c733600SjLUn;
            }
        } else {
            CreativeStyleToastFactory.LIZIZ(R.string.__res_0x7f114e59, C2274291DtI.LJFF(this));
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC740560SuZ
    public final void sm0(C733600SjL sticker, int i, Integer num, Integer num2, Integer num3, String str) {
        String uuid;
        T t2;
        InfiniPackData data;
        Integer num4 = num2;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        InterfaceC741680SwN interfaceC741680SwNR5 = t0().r5();
        if (interfaceC741680SwNR5 == null || (data = interfaceC741680SwNR5.getData()) == null || (uuid = data.getUuid()) == null) {
            uuid = "";
        }
        InterfaceC732900SiD editor = jy().getEditor();
        TextTemplateStickerModel textTemplateStickerModel = sticker.L.LIZIZ;
        String uuid2 = textTemplateStickerModel.getUuid();
        if (sticker.L.LIZIZ.isUseNewTextTemplate()) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            if (str != null) {
                Iterator<T> it = textTemplateStickerModel.getDependResPathList().iterator();
                while (true) {
                    t2 = 0;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (StringsKt__StringsKt.contains$default((CharSequence) next, (CharSequence) str, false, 2, (Object) null)) {
                        t2 = next;
                        break;
                    }
                }
                objectRef.element = t2;
            }
            if (num == null) {
                editor.LJIIZILJ(uuid2, i, num, num4, num3, str, (String) objectRef.element, uuid, 0);
            } else {
                TextStickerEditText.FillMode[] fillModeArr = NewInfiniSubtitleScene.y2;
                TextStickerEditText.FillMode[] fillModeArr2 = NewInfiniSubtitleScene.y2;
                Intrinsics.checkNotNull(num);
                editor.LJIIZILJ(uuid2, i, Integer.valueOf(fillModeArr2[num.intValue() + 1].getFlag()), num4, num3, str, (String) objectRef.element, uuid, 0);
            }
        } else {
            if (num4 == null) {
                num4 = textTemplateStickerModel.getTemplateTextColors().get(0);
            }
            editor.LJJJ(uuid2, i, num, num4, num3, str, uuid);
        }
        s0().onStickerEvent(sticker, t0().r5().getData().getUuid(), EditStickerAdaptApi.StickerEventType.STICKER_UPDATE);
    }

    @Override // X.InterfaceC740560SuZ
    public final void dX0(C733600SjL sticker, int i, String content, int i2, int i3, Pair<Integer, Integer> surfaceViewSize) {
        String uuid;
        Object next;
        InterfaceC733950Sju interfaceC733950SjuM6;
        InfiniPackData data;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(surfaceViewSize, "surfaceViewSize");
        InterfaceC732900SiD editor = jy().getEditor();
        TextTemplateStickerModel textTemplateStickerModel = sticker.L.LIZIZ;
        String uuid2 = textTemplateStickerModel.getUuid();
        InterfaceC741680SwN interfaceC741680SwNR5 = t0().r5();
        if (interfaceC741680SwNR5 == null || (data = interfaceC741680SwNR5.getData()) == null || (uuid = data.getUuid()) == null) {
            uuid = "";
        }
        Iterator<T> it = textTemplateStickerModel.getTextList().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((TextContent) next).getIndex() == i) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TextContent textContent = (TextContent) next;
        if (textContent == null) {
            textTemplateStickerModel.getTextList().add(new TextContent(i, content, 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)), null, 0.0f, 0.0f, 0, 0, false, null, null, null));
        } else {
            textContent.setValue(content);
        }
        if (sticker.L.LIZIZ.isUseNewTextTemplate()) {
            editor.LJLLJ(i, i2, i3, uuid2, content, uuid);
            if (!t0().isPlaying()) {
                t0().Ci0();
            }
            INLEStickerRuntime iNLEStickerRuntimeLJIIIZ = t0().r5().getEditor().LJIJJ.invoke().LJIIIZ();
            if (iNLEStickerRuntimeLJIIIZ != null) {
                iNLEStickerRuntimeLJIIIZ.LJJJJZI(sticker.L.LIZIZ.getUuid());
            }
            t0().LLIL();
        } else {
            editor.LJJIJIIJIL(i, uuid2, content, uuid);
        }
        if ((C731840SgV.LIZ(sticker) || sticker.L.LIZIZ.isUseNewTextTemplate()) && EnableVideoTemplateProceedEditOfOneClickFilmFix3250.LIZ()) {
            if (sticker.L.LIZIZ.isUseNewTextTemplate()) {
                sticker.L0.LJJIIZ(AFLambdaS315S0000000_17.get$arr$(341));
            } else {
                NoticeSessionUtilsKt.LJ(45L, new ALambdaS291S0300000_17(sticker, (C733600SjL) surfaceViewSize, (Pair<Integer, Integer>) this, (InfiniEditTextTemplateLogicComponent) 20));
            }
        }
        s0().onStickerEvent(sticker, t0().r5().getData().getUuid(), EditStickerAdaptApi.StickerEventType.TEXT_CHANGE);
        if (!FixNewTextTemplateBug.LIZ() && (interfaceC733950SjuM6 = s0().M6(uuid)) != null) {
            interfaceC733950SjuM6.LJJJ(sticker);
        }
    }
}
