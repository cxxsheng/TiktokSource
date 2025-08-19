package com.ss.android.ugc.aweme.tools.infini.binding;

import X.C1G59;
import X.C2268221DjV;
import X.C3072010x;
import X.C433200Grz;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C724810SOm;
import X.C727670SZm;
import X.C731480Sfv;
import X.C731660SgD;
import X.C731830SgU;
import X.C732290ShE;
import X.C733600SjL;
import X.C733610SjM;
import X.C759160TjT;
import X.InterfaceC719600S4l;
import X.InterfaceC730710Seg;
import X.InterfaceC731620Sg9;
import X.InterfaceC734140SkD;
import X.InterfaceC737140Sp3;
import X.InterfaceC741680SwN;
import X.InterfaceC766270Tuw;
import android.graphics.Rect;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.objectcontainer.ObjectContainer;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.InfiniSubtitlesTemplateData;
import com.ss.android.ugc.aweme.shortvideo.infini.infini.subtitle.SubtitlesTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.subtitle.LanguageData;
import com.ss.android.ugc.aweme.shortvideo.subtitle.UtteranceWithWords;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.binding.TextTemplateBinding;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.tools.infini.subtitle.InfiniSubtitleApi;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS8S0202000_17;
import kotlin.jvm.internal.ALambdaS95S0400000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import t.TimonTransmit;

/* loaded from: classes10.dex */
public final class TextTemplateBinding extends BaseDataBinding {
    public static final /* synthetic */ KProperty<Object>[] h;
    public final ObjectContainer a;
    public final DataBindingBizType b;
    public final C680160QfL c;
    public final C680160QfL d;
    public final C680150QfK e;
    public final C680160QfL f;
    public final C680160QfL g;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    public final void LIZ(InterfaceC741680SwN pack, String scene) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final DataBindingBizType getBizType() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InfiniWindowsPreviewApi LIZLLL() {
        return (InfiniWindowsPreviewApi) this.f.getValue(this, h[3]);
    }

    public final InterfaceC730710Seg LJ() {
        return (InterfaceC730710Seg) this.c.getValue(this, h[0]);
    }

    public final Pair<Integer, Integer> LJFF() {
        Rect rectK20;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL = LIZLLL();
        if (infiniWindowsPreviewApiLIZLLL != null && (rectK20 = infiniWindowsPreviewApiLIZLLL.k20()) != null) {
            return TuplesKt.to(Integer.valueOf(rectK20.width()), Integer.valueOf(rectK20.height()));
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(TextTemplateBinding.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(TextTemplateBinding.class, "subtitleApi", "getSubtitleApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitleApi;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(TextTemplateBinding.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(TextTemplateBinding.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(TextTemplateBinding.class, "coverPanelRootApi", "getCoverPanelRootApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverPanelRootApi;", 0);
        Reflection.property1(propertyReference1Impl5);
        PropertyReference1Impl propertyReference1Impl6 = new PropertyReference1Impl(TextTemplateBinding.class, "subtitleStickerApi", "getSubtitleStickerApi()Lcom/ss/android/ugc/aweme/tools/infini/subtitle/InfiniSubtitlesStickerApi;", 0);
        Reflection.property1(propertyReference1Impl6);
        h = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5, propertyReference1Impl6};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    public final void LIZIZ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = pack.getEditor().LJIILJJIL();
        NLEModel nLEModelLJIIIZ = pack.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        iNLEStickerEditorRuntimeLJIILJJIL.LJFF(nLEModelLJIIIZ);
    }

    public TextTemplateBinding(ObjectContainer diContainer) {
        DataBindingBizType bizType = DataBindingBizType.TYPE_TEXT_TEMPLATE;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.a = diContainer;
        this.b = bizType;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.d = C680170QfM.LIZIZ(diContainer, InfiniSubtitleApi.class);
        this.e = C680170QfM.LIZ(diContainer, CreationData.class);
        this.f = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.g = C680170QfM.LIZIZ(diContainer, InterfaceC766270Tuw.class);
        C680170QfM.LIZIZ(diContainer, InterfaceC719600S4l.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void GK(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        InterfaceC730710Seg interfaceC730710SegLJ;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        Intrinsics.checkNotNullParameter(pack, "pack");
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL = LIZLLL();
        if (infiniWindowsPreviewApiLIZLLL != null && (interfaceC730710SegLJ = LJ()) != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLJ.hf0()) != null) {
            interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC731620Sg9.class, new ALambdaS95S0400000_17((List) list, (List<VeDiffInfo>) this, (TextTemplateBinding) pack, (InterfaceC741680SwN) infiniWindowsPreviewApiLIZLLL, (InfiniWindowsPreviewApi) 7));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void ZI0(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        ArrayList arrayList;
        InfiniSubtitlesTemplateData subtitlesTemplate;
        InfiniSubtitlesTemplateData subtitlesTemplate2;
        InterfaceC741680SwN interfaceC741680SwNR5;
        InfiniPackData data;
        InfiniSubtitlesTemplateData subtitlesTemplate3;
        InterfaceC731620Sg9 stickerRestoreApi;
        InterfaceC730710Seg interfaceC730710SegLJ;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf02;
        boolean z;
        Object objCreateFailure;
        String uuid;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf03;
        float duration;
        StickerItemModel stickerItemModelLIZ;
        InterfaceC741680SwN interfaceC741680SwNR52;
        InfiniPackData data2;
        InfiniSubtitlesTemplateData subtitlesTemplate4;
        InfiniSubtitlesTemplateData subtitlesTemplate5;
        InterfaceC741680SwN interfaceC741680SwNR53;
        InfiniPackData data3;
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL;
        InterfaceC741680SwN interfaceC741680SwNR54;
        InfiniPackData data4;
        InterfaceC741680SwN interfaceC741680SwNR55;
        InfiniPackData data5;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (list != null) {
            arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                BaseStickerParams baseStickerParamsLJIJI = pack.getEditor().LJIILJJIL().LJIJI(((VeDiffInfo) it.next()).getSlotId());
                if (baseStickerParamsLJIJI != null) {
                    arrayList.add(baseStickerParamsLJIJI);
                }
            }
        } else {
            arrayList = null;
        }
        InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL2 = LIZLLL();
        if (infiniWindowsPreviewApiLIZLLL2 != null && (interfaceC741680SwNR55 = infiniWindowsPreviewApiLIZLLL2.r5()) != null && (data5 = interfaceC741680SwNR55.getData()) != null) {
            subtitlesTemplate = data5.getSubtitlesTemplate();
        } else {
            subtitlesTemplate = null;
        }
        if (subtitlesTemplate == null) {
            String extra = pack.getEditor().LIZ.LJIIIZ().getExtra("subtitle_template_model");
            if (extra != null && extra.length() != 0) {
                InfiniSubtitlesTemplateData infiniSubtitlesTemplateData = (InfiniSubtitlesTemplateData) GsonUtil.fromJson(extra, InfiniSubtitlesTemplateData.class);
                if (infiniSubtitlesTemplateData != null && (infiniWindowsPreviewApiLIZLLL = LIZLLL()) != null && (interfaceC741680SwNR54 = infiniWindowsPreviewApiLIZLLL.r5()) != null && (data4 = interfaceC741680SwNR54.getData()) != null) {
                    data4.setSubtitlesTemplate(infiniSubtitlesTemplateData);
                }
            } else {
                InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL3 = LIZLLL();
                if (infiniWindowsPreviewApiLIZLLL3 != null && (interfaceC741680SwNR53 = infiniWindowsPreviewApiLIZLLL3.r5()) != null && (data3 = interfaceC741680SwNR53.getData()) != null) {
                    data3.setSubtitlesTemplate(new InfiniSubtitlesTemplateData(null, null, null, null, new ConcurrentHashMap(), new ConcurrentHashMap(), new ConcurrentHashMap(), null, new ConcurrentHashMap()));
                }
            }
        }
        if (StringExtKt.isNotNullOrEmpty(pack.getEditor().LIZ.LJIIIZ().getExtra("currentSlotsType"))) {
            String extra2 = pack.getEditor().LIZ.LJIIIZ().getExtra("currentSlotsType");
            if (StringExtKt.isNotNullOrEmpty(extra2) && (subtitlesTemplate5 = pack.getData().getSubtitlesTemplate()) != null) {
                subtitlesTemplate5.setCurrentSlotsType(extra2);
            }
            String extra3 = pack.getEditor().LIZ.LJIIIZ().getExtra("slotToLanguage");
            if (StringExtKt.isNotNullOrEmpty(extra3) && !Intrinsics.areEqual(extra3, "null")) {
                Type type = new TypeToken<ConcurrentHashMap<String, LanguageData>>() { // from class: X.0SgE
                }.getType();
                InfiniSubtitlesTemplateData subtitlesTemplate6 = pack.getData().getSubtitlesTemplate();
                if (subtitlesTemplate6 != null) {
                    subtitlesTemplate6.setSlotToLanguage((ConcurrentHashMap) GsonUtil.fromJson(extra3, type));
                }
            }
        } else {
            InfiniSubtitlesTemplateData subtitlesTemplate7 = pack.getData().getSubtitlesTemplate();
            if (subtitlesTemplate7 != null) {
                subtitlesTemplate7.setCurrentSlotsType("ORIGINAL");
            }
            String extra4 = pack.getEditor().LIZ.LJIIIZ().getExtra("currentLanguage");
            String extra5 = pack.getEditor().LIZ.LJIIIZ().getExtra("originalLanguage");
            if (StringExtKt.isNotNullOrEmpty(extra4)) {
                InfiniSubtitlesTemplateData subtitlesTemplate8 = pack.getData().getSubtitlesTemplate();
                if ((subtitlesTemplate8 == null || subtitlesTemplate8.getSlotToLanguage() == null) && (subtitlesTemplate2 = pack.getData().getSubtitlesTemplate()) != null) {
                    subtitlesTemplate2.setSlotToLanguage(new ConcurrentHashMap<>());
                }
                InfiniSubtitlesTemplateData subtitlesTemplate9 = pack.getData().getSubtitlesTemplate();
                if (subtitlesTemplate9 != null) {
                    Intrinsics.checkNotNull(extra4);
                    Intrinsics.checkNotNull(extra5);
                    subtitlesTemplate9.putLanguageData("ORIGINAL", new LanguageData(extra4, extra5));
                }
            }
        }
        String extra6 = pack.getEditor().LIZ.LJIIIZ().getExtra("template");
        if (StringExtKt.isNotNullOrEmpty(extra6) && !Intrinsics.areEqual(extra6, "null")) {
            InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL4 = LIZLLL();
            if (infiniWindowsPreviewApiLIZLLL4 != null && (interfaceC741680SwNR52 = infiniWindowsPreviewApiLIZLLL4.r5()) != null && (data2 = interfaceC741680SwNR52.getData()) != null && (subtitlesTemplate4 = data2.getSubtitlesTemplate()) != null) {
                subtitlesTemplate4.setTemplateInfo((SubtitlesTemplateInfo) GsonUtil.fromJson(extra6, SubtitlesTemplateInfo.class));
            }
        } else {
            InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL5 = LIZLLL();
            if (infiniWindowsPreviewApiLIZLLL5 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiLIZLLL5.r5()) != null && (data = interfaceC741680SwNR5.getData()) != null && (subtitlesTemplate3 = data.getSubtitlesTemplate()) != null) {
                subtitlesTemplate3.setTemplateInfo(null);
            }
        }
        PackEditorRuntime editor = pack.getEditor();
        int canvasWidthOnSurface = editor.LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface();
        int canvasHeightOnSurface = editor.LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next instanceof TextTemplateParams) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                TextTemplateParams textTemplateParams = (TextTemplateParams) it3.next();
                if (ExtensionKt.LJIIJ()) {
                    duration = textTemplateParams.getEndTime() - textTemplateParams.getStartTime();
                } else {
                    duration = editor.LJIIJ().getDuration();
                }
                float f = duration / 1000.0f;
                if (!textTemplateParams.getHasKeyFrames()) {
                    stickerItemModelLIZ = C731660SgD.LIZ(textTemplateParams, f, canvasWidthOnSurface, canvasHeightOnSurface, (CreationData) this.e.getValue(this, h[2]));
                } else {
                    stickerItemModelLIZ = null;
                }
                arrayList3.add(stickerItemModelLIZ);
            }
            List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList3);
            if (listFilterNotNull != null) {
                C731830SgU c731830SgU = C731830SgU.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stickerApi ");
                InterfaceC730710Seg interfaceC730710SegLJ2 = LJ();
                if (interfaceC730710SegLJ2 != null && (interfaceC737140Sp3Hf03 = interfaceC730710SegLJ2.hf0()) != null) {
                    stickerRestoreApi = interfaceC737140Sp3Hf03.getStickerRestoreApi();
                } else {
                    stickerRestoreApi = null;
                }
                sb.append(stickerRestoreApi);
                c731830SgU.LIZ(StringBuilderCache.release(sb));
                ArrayList arrayList4 = new ArrayList();
                for (Object obj : listFilterNotNull) {
                    if (StringExtKt.isNotNullOrEmpty(((StickerItemModel) obj).subtitlesId)) {
                        arrayList4.add(obj);
                    }
                }
                Iterator it4 = arrayList4.iterator();
                while (it4.hasNext()) {
                    StickerItemModel stickerItemModel = (StickerItemModel) it4.next();
                    if (C3072010x.LIZ()) {
                        stickerItemModel.enableRotate = true;
                        stickerItemModel.enableMoveHorizontal = true;
                    } else {
                        if (stickerItemModel.rotateAngle == 0.0f && stickerItemModel.currentOffsetX == 0.5f) {
                            z = false;
                        } else {
                            z = true;
                        }
                        stickerItemModel.enableRotate = z;
                        stickerItemModel.enableMoveHorizontal = z;
                    }
                    InfiniSubtitleApi infiniSubtitleApi = (InfiniSubtitleApi) this.d.getValue(this, h[1]);
                    if (infiniSubtitleApi != null) {
                        infiniSubtitleApi.xa(stickerItemModel);
                    }
                    if (C724810SOm.LIZ()) {
                        try {
                            objCreateFailure = (TextTemplateStickerModel) C2268221DjV.LIZ().LJJLIIIJLJLI().getGson().fromJson(stickerItemModel.extra, TextTemplateStickerModel.class);
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.bin1.TextTemplateBinding", "oa", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (Result.m1872isFailureimpl(objCreateFailure)) {
                            objCreateFailure = null;
                        }
                        TextTemplateStickerModel textTemplateStickerModel = (TextTemplateStickerModel) objCreateFailure;
                        InfiniSubtitleApi infiniSubtitleApi2 = (InfiniSubtitleApi) this.d.getValue(this, h[1]);
                        if (infiniSubtitleApi2 != null) {
                            if (textTemplateStickerModel == null || (uuid = textTemplateStickerModel.getUuid()) == null) {
                                uuid = "";
                            }
                            infiniSubtitleApi2.qL0(new C727670SZm(uuid, InfiniSubtitleApi.UndoRedoType.ADD));
                        }
                    }
                }
                ArrayList arrayList5 = new ArrayList();
                for (Object obj2 : listFilterNotNull) {
                    String str = ((StickerItemModel) obj2).subtitlesId;
                    if (str == null || str.length() == 0) {
                        arrayList5.add(obj2);
                    }
                }
                InterfaceC730710Seg interfaceC730710SegLJ3 = LJ();
                if (interfaceC730710SegLJ3 != null && (interfaceC737140Sp3Hf02 = interfaceC730710SegLJ3.hf0()) != null) {
                    interfaceC737140Sp3Hf02.waitWhenReady(InterfaceC731620Sg9.class, new ALambdaS240S0300000_17((List) arrayList5, (List<? extends StickerItemModel>) pack, (InterfaceC741680SwN) this, (TextTemplateBinding) 62));
                }
                Pair<Integer, Integer> pairLJFF = LJFF();
                if (pairLJFF != null && (interfaceC730710SegLJ = LJ()) != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLJ.hf0()) != null) {
                    interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC734140SkD.class, new ALambdaS8S0202000_17((List) arrayList, (List<? extends BaseStickerParams>) canvasWidthOnSurface, canvasHeightOnSurface, (int) pairLJFF, (Pair<Integer, Integer>) 0));
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void wS(InterfaceC741680SwN pack, List<VeDiffInfo> list) throws NumberFormatException {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC734140SkD textStickerApi;
        List<C733600SjL> listTG;
        Object next;
        Boolean boolValueOf;
        int i;
        InfiniSubtitlesTemplateData subtitlesTemplate;
        String currentSlotsType;
        String currentLanguage;
        String originalLanguage;
        InterfaceC741680SwN interfaceC741680SwNR5;
        InfiniPackData data;
        InfiniSubtitlesTemplateData subtitlesTemplate2;
        InterfaceC741680SwN interfaceC741680SwNR52;
        InfiniPackData data2;
        InfiniSubtitlesTemplateData subtitlesTemplate3;
        InterfaceC741680SwN interfaceC741680SwNR53;
        InfiniPackData data3;
        InfiniSubtitlesTemplateData subtitlesTemplate4;
        ArrayList<UtteranceWithWords> subtitleList;
        UtteranceWithWords next2;
        InterfaceC741680SwN interfaceC741680SwNR54;
        InfiniPackData data4;
        InfiniSubtitlesTemplateData subtitlesTemplate5;
        ArrayList<UtteranceWithWords> subtitleList2;
        UtteranceWithWords next3;
        LanguageData languageData;
        LanguageData languageData2;
        InfiniSubtitlesTemplateData subtitlesTemplate6;
        Intrinsics.checkNotNullParameter(pack, "pack");
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                BaseStickerParams baseStickerParamsLJIJI = pack.getEditor().LJIILJJIL().LJIJI(((VeDiffInfo) it.next()).getSlotId());
                if (baseStickerParamsLJIJI != null) {
                    arrayList.add(baseStickerParamsLJIJI);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next4 = it2.next();
                if (next4 instanceof TextTemplateParams) {
                    arrayList2.add(next4);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                TextTemplateParams textTemplateParams = (TextTemplateParams) it3.next();
                InterfaceC730710Seg interfaceC730710SegLJ = LJ();
                if (interfaceC730710SegLJ != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLJ.hf0()) != null && (textStickerApi = interfaceC737140Sp3Hf0.getTextStickerApi()) != null && (listTG = textStickerApi.TG()) != null) {
                    Iterator<T> it4 = listTG.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next = it4.next();
                            C733600SjL c733600SjL = (C733600SjL) next;
                            if (!Intrinsics.areEqual(c733600SjL.L.LIZIZ.getUuid(), textTemplateParams.getUuid())) {
                                if ((c733600SjL instanceof C733610SjM) && textTemplateParams.getUuid() != null) {
                                    String uuid = textTemplateParams.getUuid();
                                    Intrinsics.checkNotNull(uuid);
                                    if (((C733610SjM) c733600SjL).LLILL(uuid) != null) {
                                    }
                                }
                            }
                        } else {
                            next = null;
                        }
                    }
                    final C733600SjL c733600SjL2 = (C733600SjL) next;
                    if (c733600SjL2 != null) {
                        String str = "";
                        if ((c733600SjL2 instanceof C733610SjM) && StringExtKt.isNotNullOrEmpty(textTemplateParams.u)) {
                            C733610SjM c733610SjM = (C733610SjM) c733600SjL2;
                            String uuid2 = textTemplateParams.getUuid();
                            if (uuid2 == null) {
                                uuid2 = "";
                            }
                            C732290ShE c732290ShELLILL = c733610SjM.LLILL(uuid2);
                            if (c732290ShELLILL != null) {
                                TextTemplateStickerModel textTemplateStickerModel = c732290ShELLILL.LIZIZ;
                                if (textTemplateStickerModel != null) {
                                    textTemplateStickerModel.setStartTime((int) textTemplateParams.getStartTime());
                                }
                                TextTemplateStickerModel textTemplateStickerModel2 = c732290ShELLILL.LIZIZ;
                                if (textTemplateStickerModel2 != null) {
                                    textTemplateStickerModel2.setEndTime((int) textTemplateParams.getEndTime());
                                }
                            }
                            c733600SjL2.L0.LJII(textTemplateParams.getX(), textTemplateParams.getY());
                            float f = 2;
                            c733600SjL2.L.LIZIZ.setOffsetX((textTemplateParams.getX() - 0.5f) * f);
                            c733600SjL2.L.LIZIZ.setOffsetY((0.5f - textTemplateParams.getY()) * f);
                            if (c732290ShELLILL != null) {
                                TextTemplateStickerModel textTemplateStickerModel3 = c732290ShELLILL.LIZIZ;
                                if (textTemplateStickerModel3 != null) {
                                    textTemplateStickerModel3.setOffsetX((textTemplateParams.getX() - 0.5f) * f);
                                }
                                TextTemplateStickerModel textTemplateStickerModel4 = c732290ShELLILL.LIZIZ;
                                if (textTemplateStickerModel4 != null) {
                                    textTemplateStickerModel4.setOffsetY((0.5f - textTemplateParams.getY()) * f);
                                }
                                TextTemplateStickerModel textTemplateStickerModel5 = c732290ShELLILL.LIZIZ;
                                if (textTemplateStickerModel5 != null) {
                                    textTemplateStickerModel5.setSubtitlesId(textTemplateParams.u);
                                }
                                TextTemplateStickerModel textTemplateStickerModel6 = c732290ShELLILL.LIZIZ;
                                if (textTemplateStickerModel6 != null) {
                                    textTemplateStickerModel6.setSubtitlesTemplateId(textTemplateParams.v);
                                }
                                TextTemplateStickerModel textTemplateStickerModel7 = c732290ShELLILL.LIZIZ;
                                if (textTemplateStickerModel7 != null) {
                                    textTemplateStickerModel7.setTextColor(textTemplateParams.w);
                                }
                                TextTemplateStickerModel textTemplateStickerModel8 = c732290ShELLILL.LIZIZ;
                                if (textTemplateStickerModel8 != null) {
                                    textTemplateStickerModel8.setRotation(textTemplateParams.getRotation());
                                }
                                TextTemplateStickerModel textTemplateStickerModel9 = c732290ShELLILL.LIZIZ;
                                if (textTemplateStickerModel9 != null) {
                                    textTemplateStickerModel9.setScale(textTemplateParams.getScale());
                                }
                            }
                            if (StringExtKt.isNotNullOrEmpty(pack.getEditor().LIZ.LJIIIZ().getExtra("currentSlotsType"))) {
                                String extra = pack.getEditor().LIZ.LJIIIZ().getExtra("currentSlotsType");
                                if (StringExtKt.isNotNullOrEmpty(extra) && (subtitlesTemplate6 = pack.getData().getSubtitlesTemplate()) != null) {
                                    subtitlesTemplate6.setCurrentSlotsType(extra);
                                }
                                String extra2 = pack.getEditor().LIZ.LJIIIZ().getExtra("slotToLanguage");
                                if (StringExtKt.isNotNullOrEmpty(extra2) && !Intrinsics.areEqual(extra2, "null")) {
                                    Type type = new TypeToken<ConcurrentHashMap<String, LanguageData>>() { // from class: X.0SgF
                                    }.getType();
                                    InfiniSubtitlesTemplateData subtitlesTemplate7 = pack.getData().getSubtitlesTemplate();
                                    if (subtitlesTemplate7 != null) {
                                        subtitlesTemplate7.setSlotToLanguage((ConcurrentHashMap) GsonUtil.fromJson(extra2, type));
                                    }
                                }
                            } else {
                                InfiniSubtitlesTemplateData subtitlesTemplate8 = pack.getData().getSubtitlesTemplate();
                                if (subtitlesTemplate8 != null) {
                                    subtitlesTemplate8.setCurrentSlotsType("ORIGINAL");
                                }
                                String extra3 = pack.getEditor().LIZ.LJIIIZ().getExtra("currentLanguage");
                                String extra4 = pack.getEditor().LIZ.LJIIIZ().getExtra("originalLanguage");
                                if (StringExtKt.isNotNullOrEmpty(extra3)) {
                                    InfiniSubtitlesTemplateData subtitlesTemplate9 = pack.getData().getSubtitlesTemplate();
                                    if ((subtitlesTemplate9 == null || subtitlesTemplate9.getSlotToLanguage() == null) && (subtitlesTemplate = pack.getData().getSubtitlesTemplate()) != null) {
                                        subtitlesTemplate.setSlotToLanguage(new ConcurrentHashMap<>());
                                    }
                                    InfiniSubtitlesTemplateData subtitlesTemplate10 = pack.getData().getSubtitlesTemplate();
                                    if (subtitlesTemplate10 != null) {
                                        Intrinsics.checkNotNull(extra3);
                                        Intrinsics.checkNotNull(extra4);
                                        subtitlesTemplate10.putLanguageData("ORIGINAL", new LanguageData(extra3, extra4));
                                    }
                                }
                            }
                            InfiniSubtitlesTemplateData subtitlesTemplate11 = pack.getData().getSubtitlesTemplate();
                            if (subtitlesTemplate11 != null) {
                                currentSlotsType = subtitlesTemplate11.getCurrentSlotsType();
                            } else {
                                currentSlotsType = null;
                            }
                            InfiniSubtitlesTemplateData subtitlesTemplate12 = pack.getData().getSubtitlesTemplate();
                            if (subtitlesTemplate12 != null && (languageData2 = subtitlesTemplate12.getLanguageData(currentSlotsType)) != null) {
                                currentLanguage = languageData2.getCurrentLanguage();
                            } else {
                                currentLanguage = null;
                            }
                            InfiniSubtitlesTemplateData subtitlesTemplate13 = pack.getData().getSubtitlesTemplate();
                            if (subtitlesTemplate13 != null && (languageData = subtitlesTemplate13.getLanguageData(currentSlotsType)) != null) {
                                originalLanguage = languageData.getOriginalLanguage();
                            } else {
                                originalLanguage = null;
                            }
                            InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL = LIZLLL();
                            if (infiniWindowsPreviewApiLIZLLL != null && (interfaceC741680SwNR54 = infiniWindowsPreviewApiLIZLLL.r5()) != null && (data4 = interfaceC741680SwNR54.getData()) != null && (subtitlesTemplate5 = data4.getSubtitlesTemplate()) != null && (subtitleList2 = subtitlesTemplate5.getSubtitleList(currentSlotsType, currentLanguage)) != null) {
                                Iterator<UtteranceWithWords> it5 = subtitleList2.iterator();
                                while (true) {
                                    if (it5.hasNext()) {
                                        next3 = it5.next();
                                        if (Intrinsics.areEqual(next3.getStickerUUID(), textTemplateParams.getUuid())) {
                                        }
                                    } else {
                                        next3 = null;
                                    }
                                }
                                UtteranceWithWords utteranceWithWords = next3;
                                if (utteranceWithWords != null) {
                                    String str2 = (String) CollectionsKt___CollectionsKt.firstOrNull(textTemplateParams.b.values());
                                    if (str2 == null) {
                                        str2 = "";
                                    }
                                    utteranceWithWords.setText(str2);
                                }
                            }
                            InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL2 = LIZLLL();
                            if (infiniWindowsPreviewApiLIZLLL2 != null && (interfaceC741680SwNR53 = infiniWindowsPreviewApiLIZLLL2.r5()) != null && (data3 = interfaceC741680SwNR53.getData()) != null && (subtitlesTemplate4 = data3.getSubtitlesTemplate()) != null && (subtitleList = subtitlesTemplate4.getSubtitleList(currentSlotsType, originalLanguage)) != null) {
                                Iterator<UtteranceWithWords> it6 = subtitleList.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        next2 = it6.next();
                                        if (Intrinsics.areEqual(next2.getStickerUUID(), textTemplateParams.getUuid())) {
                                        }
                                    } else {
                                        next2 = null;
                                    }
                                }
                                UtteranceWithWords utteranceWithWords2 = next2;
                                if (utteranceWithWords2 != null) {
                                    String str3 = (String) CollectionsKt___CollectionsKt.firstOrNull(textTemplateParams.b.values());
                                    if (str3 != null) {
                                        str = str3;
                                    }
                                    utteranceWithWords2.setText(str);
                                }
                            }
                            String extra5 = pack.getEditor().LIZ.LJIIIZ().getExtra("template");
                            if (StringExtKt.isNotNullOrEmpty(extra5) && !Intrinsics.areEqual(extra5, "null")) {
                                InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL3 = LIZLLL();
                                if (infiniWindowsPreviewApiLIZLLL3 != null && (interfaceC741680SwNR52 = infiniWindowsPreviewApiLIZLLL3.r5()) != null && (data2 = interfaceC741680SwNR52.getData()) != null && (subtitlesTemplate3 = data2.getSubtitlesTemplate()) != null) {
                                    subtitlesTemplate3.setTemplateInfo((SubtitlesTemplateInfo) GsonUtil.fromJson(extra5, SubtitlesTemplateInfo.class));
                                }
                            } else {
                                InfiniWindowsPreviewApi infiniWindowsPreviewApiLIZLLL4 = LIZLLL();
                                if (infiniWindowsPreviewApiLIZLLL4 != null && (interfaceC741680SwNR5 = infiniWindowsPreviewApiLIZLLL4.r5()) != null && (data = interfaceC741680SwNR5.getData()) != null && (subtitlesTemplate2 = data.getSubtitlesTemplate()) != null) {
                                    subtitlesTemplate2.setTemplateInfo(null);
                                }
                            }
                        } else {
                            c733600SjL2.LLIIIILZ((int) textTemplateParams.getStartTime());
                            c733600SjL2.LLI((int) textTemplateParams.getEndTime());
                            c733600SjL2.LLIIIL((int) textTemplateParams.getStartTime());
                            c733600SjL2.LLIIIJ((int) textTemplateParams.getEndTime());
                            c733600SjL2.L.LIZIZ.setRotation(textTemplateParams.getRotation());
                            c733600SjL2.L.LIZIZ.setScale(textTemplateParams.getScale());
                            for (TextTemplateParams.TextTemplateBizDataKey textTemplateBizDataKey : textTemplateParams.z.keySet()) {
                                switch (C731480Sfv.LIZ[textTemplateBizDataKey.ordinal()]) {
                                    case 1:
                                        TextTemplateStickerModel textTemplateStickerModel10 = c733600SjL2.L.LIZIZ;
                                        String str4 = textTemplateParams.z.get(textTemplateBizDataKey);
                                        if (str4 != null) {
                                            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(str4));
                                        } else {
                                            boolValueOf = null;
                                        }
                                        textTemplateStickerModel10.setHasReadTextAudio(C759160TjT.LIZLLL(boolValueOf));
                                        break;
                                    case 2:
                                        TextTemplateStickerModel textTemplateStickerModel11 = c733600SjL2.L.LIZIZ;
                                        String str5 = textTemplateParams.z.get(textTemplateBizDataKey);
                                        if (str5 == null) {
                                            str5 = "";
                                        }
                                        textTemplateStickerModel11.setNleAudioTrackUuid(str5);
                                        break;
                                    case 3:
                                        TextTemplateStickerModel textTemplateStickerModel12 = c733600SjL2.L.LIZIZ;
                                        String str6 = textTemplateParams.z.get(textTemplateBizDataKey);
                                        if (str6 != null) {
                                            i = Integer.parseInt(str6);
                                        } else {
                                            i = 0;
                                        }
                                        textTemplateStickerModel12.setAudioTrackDuration(i);
                                        break;
                                    case 4:
                                        TextTemplateStickerModel textTemplateStickerModel13 = c733600SjL2.L.LIZIZ;
                                        String str7 = textTemplateParams.z.get(textTemplateBizDataKey);
                                        if (str7 == null) {
                                            str7 = "";
                                        }
                                        textTemplateStickerModel13.setTabId(str7);
                                        break;
                                    case 5:
                                        c733600SjL2.L.LIZIZ.setSpeakerID(textTemplateParams.z.get(textTemplateBizDataKey));
                                        break;
                                    case 6:
                                        c733600SjL2.L.LIZIZ.setVoiceEffectId(textTemplateParams.z.get(textTemplateBizDataKey));
                                        break;
                                    case 7:
                                        C433200Grz c433200Grz = C433200Grz.LIZIZ;
                                        StringBuilder sb = StringBuilderCache.get();
                                        sb.append("it.templateTTSBindId = ");
                                        sb.append(textTemplateParams.z.get(textTemplateBizDataKey));
                                        C1G59.LIZJ(c433200Grz, StringBuilderCache.release(sb));
                                        c733600SjL2.L.LIZIZ.setTemplateTTSBindId(textTemplateParams.z.get(textTemplateBizDataKey));
                                        break;
                                    case 8:
                                        C433200Grz c433200Grz2 = C433200Grz.LIZIZ;
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append("it.templateOriginalSlotId = ");
                                        sb2.append(textTemplateParams.z.get(textTemplateBizDataKey));
                                        C1G59.LIZJ(c433200Grz2, StringBuilderCache.release(sb2));
                                        c733600SjL2.L.LIZIZ.setTemplateOriginalSlotId(textTemplateParams.z.get(textTemplateBizDataKey));
                                        break;
                                    case 9:
                                        C433200Grz c433200Grz3 = C433200Grz.LIZIZ;
                                        StringBuilder sb3 = StringBuilderCache.get();
                                        sb3.append("it.audioTrackFilePath = ");
                                        sb3.append(textTemplateParams.z.get(textTemplateBizDataKey));
                                        C1G59.LIZJ(c433200Grz3, StringBuilderCache.release(sb3));
                                        c733600SjL2.L.LIZIZ.setAudioTrackFilePath(textTemplateParams.z.get(textTemplateBizDataKey));
                                        break;
                                    default:
                                        throw new NoWhenBranchMatchedException();
                                }
                            }
                        }
                        final int canvasWidthOnSurface = pack.getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface();
                        final int canvasHeightOnSurface = pack.getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
                        final Pair<Integer, Integer> pairLJFF = LJFF();
                        if (pairLJFF != null) {
                            TimonTransmit.android_view_View_postDelayed(c733600SjL2.L0.LJJIII(), new Runnable() { // from class: X.0SgC
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c733600SjL2.L0.LJJIIJ(canvasWidthOnSurface, canvasHeightOnSurface, pairLJFF, TextTemplateStickerTransformOpt.LIZ(), true);
                                    TextTemplateBinding textTemplateBinding = this;
                                    InterfaceC766270Tuw interfaceC766270Tuw = (InterfaceC766270Tuw) textTemplateBinding.g.getValue(textTemplateBinding, TextTemplateBinding.h[4]);
                                    if (interfaceC766270Tuw != null) {
                                        interfaceC766270Tuw.Og1();
                                    }
                                }
                            }, 70L);
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }
}
