package com.ss.android.ugc.aweme.tools.infini.binding;

import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C713940Rsj;
import X.C731630SgA;
import X.C731660SgD;
import X.C733600SjL;
import X.InterfaceC730710Seg;
import X.InterfaceC731620Sg9;
import X.InterfaceC734140SkD;
import X.InterfaceC737140Sp3;
import X.InterfaceC741680SwN;
import X.InterfaceC766270Tuw;
import android.graphics.Rect;
import com.bytedance.creationkit.jni.NPNLEExtraKeyDefinition;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.text.template.TextContent;
import com.ss.android.ugc.aweme.editSticker.text.template.TextTemplateStickerModel;
import com.ss.android.ugc.aweme.property.TextTemplateStickerTransformOpt;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.template.ExtensionKt;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.TextTemplateParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class NewTextTemplateBinding extends BaseDataBinding {
    public static final /* synthetic */ KProperty<Object>[] g;
    public final ObjectContainer a;
    public final DataBindingBizType b;
    public final C680160QfL c;
    public final C680150QfK d;
    public final C680160QfL e;
    public final C680160QfL f;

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

    public final InterfaceC730710Seg LIZLLL() {
        return (InterfaceC730710Seg) this.c.getValue(this, g[0]);
    }

    public final Pair<Integer, Integer> LJ() {
        Rect rectK20;
        InfiniWindowsPreviewApi infiniWindowsPreviewApi = (InfiniWindowsPreviewApi) this.e.getValue(this, g[2]);
        if (infiniWindowsPreviewApi != null && (rectK20 = infiniWindowsPreviewApi.k20()) != null) {
            return TuplesKt.to(Integer.valueOf(rectK20.width()), Integer.valueOf(rectK20.height()));
        }
        return null;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NewTextTemplateBinding.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(NewTextTemplateBinding.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(NewTextTemplateBinding.class, "infiniWindowsPreviewApi", "getInfiniWindowsPreviewApi()Lcom/ss/android/ugc/aweme/tools/infini/core/window/InfiniWindowsPreviewApi;", 0);
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(NewTextTemplateBinding.class, "coverPanelRootApi", "getCoverPanelRootApi()Lcom/ss/android/ugc/aweme/tools/infini/cover/CoverPanelRootApi;", 0);
        Reflection.property1(propertyReference1Impl4);
        g = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    public final void LIZIZ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = pack.getEditor().LJIILJJIL();
        NLEModel nLEModelLJIIIZ = pack.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        iNLEStickerEditorRuntimeLJIILJJIL.LJFF(nLEModelLJIIIZ);
    }

    public NewTextTemplateBinding(ObjectContainer diContainer) {
        DataBindingBizType bizType = DataBindingBizType.TYPE_NEW_TEXT_TEMPLATE;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.a = diContainer;
        this.b = bizType;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
        this.e = C680170QfM.LIZIZ(diContainer, InfiniWindowsPreviewApi.class);
        this.f = C680170QfM.LIZIZ(diContainer, InterfaceC766270Tuw.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void GK(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        Intrinsics.checkNotNullParameter(pack, "pack");
        C731630SgA.LIZJ.LIZ("NewTextTemplateBinding onDelete");
        InterfaceC730710Seg interfaceC730710SegLIZLLL = LIZLLL();
        if (interfaceC730710SegLIZLLL != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLIZLLL.hf0()) != null) {
            interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC731620Sg9.class, new ALambdaS490S0200000_17((List) list, (List<VeDiffInfo>) this, (NewTextTemplateBinding) 168));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void ZI0(final InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        InterfaceC730710Seg interfaceC730710SegLIZLLL;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        float duration;
        StickerItemModel stickerItemModelLIZ;
        String extra;
        Intrinsics.checkNotNullParameter(pack, "pack");
        C731630SgA.LIZJ.LIZ("NewTextTemplateBinding onAdd");
        final Pair<Integer, Integer> pairLJ = LJ();
        if (pairLJ == null) {
            return;
        }
        PackEditorRuntime editor = pack.getEditor();
        final int canvasWidthOnSurface = editor.LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface();
        final int canvasHeightOnSurface = editor.LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
        if (list != null) {
            ArrayList arrayList = new ArrayList();
            for (VeDiffInfo veDiffInfo : list) {
                BaseStickerParams baseStickerParamsLJIJI = pack.getEditor().LJIILJJIL().LJIJI(veDiffInfo.getSlotId());
                if (baseStickerParamsLJIJI != null) {
                    baseStickerParamsLJIJI.setUuid(veDiffInfo.getSlotId());
                    arrayList.add(baseStickerParamsLJIJI);
                }
            }
            final ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!((BaseStickerParams) next).getHasKeyFrames()) {
                    arrayList2.add(next);
                }
            }
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                BaseStickerParams baseStickerParams = (BaseStickerParams) it2.next();
                NLETrackSlot slot = baseStickerParams.getSlot();
                if (slot != null) {
                    extra = slot.getExtra(NPNLEExtraKeyDefinition.CUSTOM_INFO_NOT_EDITABLE());
                } else {
                    extra = null;
                }
                if (StringExtKt.isNotNullOrEmpty(extra)) {
                    baseStickerParams.setEditable(false);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                if (next2 instanceof TextTemplateParams) {
                    arrayList3.add(next2);
                }
            }
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                TextTemplateParams textTemplateParams = (TextTemplateParams) it4.next();
                if (ExtensionKt.LJIIJ()) {
                    duration = textTemplateParams.getEndTime() - textTemplateParams.getStartTime();
                } else {
                    duration = editor.LJIIJ().getDuration();
                }
                float f = duration / 1000.0f;
                if (!textTemplateParams.getHasKeyFrames()) {
                    stickerItemModelLIZ = C731660SgD.LIZ(textTemplateParams, f, canvasWidthOnSurface, canvasHeightOnSurface, (CreationData) this.d.getValue(this, g[1]));
                } else {
                    stickerItemModelLIZ = null;
                }
                arrayList4.add(stickerItemModelLIZ);
            }
            final List listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList4);
            if (listFilterNotNull != null && (interfaceC730710SegLIZLLL = LIZLLL()) != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLIZLLL.hf0()) != null) {
                interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC731620Sg9.class, new Function1<InterfaceC731620Sg9, Unit>() { // from class: com.ss.android.ugc.aweme.tools.infini.binding.NewTextTemplateBinding$onAdd$2$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC731620Sg9 interfaceC731620Sg9) {
                        InterfaceC737140Sp3 interfaceC737140Sp3Hf02;
                        InterfaceC734140SkD textStickerApi;
                        List<C733600SjL> listTG;
                        InterfaceC731620Sg9 it5 = interfaceC731620Sg9;
                        Intrinsics.checkNotNullParameter(it5, "it");
                        it5.c6(pack.getData().getUuid(), listFilterNotNull);
                        InterfaceC730710Seg interfaceC730710SegLIZLLL2 = this.LIZLLL();
                        if (interfaceC730710SegLIZLLL2 != null && (interfaceC737140Sp3Hf02 = interfaceC730710SegLIZLLL2.hf0()) != null && (textStickerApi = interfaceC737140Sp3Hf02.getTextStickerApi()) != null && (listTG = textStickerApi.TG()) != null) {
                            List<BaseStickerParams> list2 = arrayList2;
                            int i = canvasWidthOnSurface;
                            int i2 = canvasHeightOnSurface;
                            Pair<Integer, Integer> pair = pairLJ;
                            for (C733600SjL c733600SjL : listTG) {
                                Iterator<T> it6 = list2.iterator();
                                while (true) {
                                    if (it6.hasNext()) {
                                        Object next3 = it6.next();
                                        if (Intrinsics.areEqual(((BaseStickerParams) next3).getUuid(), c733600SjL.L.LIZIZ.getUuid())) {
                                            if (next3 != null) {
                                                if (((Boolean) FixTextTemplateBBox.LIZ.getValue()).booleanValue()) {
                                                    c733600SjL.L0.LJJIIZ(AFLambdaS315S0000000_17.get$arr$(281));
                                                } else {
                                                    c733600SjL.L0.LJJIIJ(i, i2, pair, TextTemplateStickerTransformOpt.LIZ(), true);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        NewTextTemplateBinding newTextTemplateBinding = this;
                        InterfaceC766270Tuw interfaceC766270Tuw = (InterfaceC766270Tuw) newTextTemplateBinding.f.getValue(newTextTemplateBinding, NewTextTemplateBinding.g[3]);
                        if (interfaceC766270Tuw != null) {
                            interfaceC766270Tuw.Og1();
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void wS(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC734140SkD textStickerApi;
        List<C733600SjL> listTG;
        Object next;
        Intrinsics.checkNotNullParameter(pack, "pack");
        C731630SgA.LIZJ.LIZ("NewTextTemplateBinding onUpdate");
        Pair<Integer, Integer> pairLJ = LJ();
        if (pairLJ == null) {
            return;
        }
        int canvasWidthOnSurface = pack.getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasWidthOnSurface();
        int canvasHeightOnSurface = pack.getEditor().LJIIJ().LJJIII().getPreviewInfo().getCanvasHeightOnSurface();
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
                Object next2 = it2.next();
                if (next2 instanceof TextTemplateParams) {
                    arrayList2.add(next2);
                }
            }
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                TextTemplateParams textTemplateParams = (TextTemplateParams) it3.next();
                InterfaceC730710Seg interfaceC730710SegLIZLLL = LIZLLL();
                if (interfaceC730710SegLIZLLL != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLIZLLL.hf0()) != null && (textStickerApi = interfaceC737140Sp3Hf0.getTextStickerApi()) != null && (listTG = textStickerApi.TG()) != null) {
                    Iterator<T> it4 = listTG.iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            next = it4.next();
                            if (Intrinsics.areEqual(((C733600SjL) next).L.LIZIZ.getUuid(), textTemplateParams.getUuid())) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C733600SjL c733600SjL = (C733600SjL) next;
                    if (c733600SjL != null) {
                        c733600SjL.LLIIIILZ((int) textTemplateParams.getStartTime());
                        c733600SjL.LLI((int) textTemplateParams.getEndTime());
                        c733600SjL.L.LIZIZ.getTemplateTextColors().clear();
                        c733600SjL.L.LIZIZ.getTemplateTextModes().clear();
                        c733600SjL.L.LIZIZ.getTemplateAlignModes().clear();
                        Iterator it5 = textTemplateParams.o.keySet().iterator();
                        while (it5.hasNext()) {
                            int iIntValue = ((Number) it5.next()).intValue();
                            C713940Rsj c713940Rsj = (C713940Rsj) textTemplateParams.o.get(Integer.valueOf(iIntValue));
                            if (c713940Rsj != null) {
                                Integer num = c713940Rsj.LIZ;
                                if (num != null) {
                                    c733600SjL.L.LIZIZ.getTemplateTextColors().put(Integer.valueOf(iIntValue), Integer.valueOf(num.intValue()));
                                }
                                Integer num2 = c713940Rsj.LIZIZ;
                                if (num2 != null) {
                                    c733600SjL.L.LIZIZ.getTemplateTextModes().put(Integer.valueOf(iIntValue), Integer.valueOf(num2.intValue()));
                                }
                                Integer num3 = c713940Rsj.LIZJ;
                                if (num3 != null) {
                                    c733600SjL.L.LIZIZ.getTemplateAlignModes().put(Integer.valueOf(iIntValue), Integer.valueOf(num3.intValue()));
                                }
                                String str = c713940Rsj.LIZLLL;
                                if (str != null) {
                                    c733600SjL.L.LIZIZ.getTemplateFontTypes().put(Integer.valueOf(iIntValue), str);
                                }
                            }
                        }
                        TextTemplateStickerModel textTemplateStickerModel = c733600SjL.L.LIZIZ;
                        Set<Integer> setKeySet = textTemplateParams.b.keySet();
                        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setKeySet, 10));
                        Iterator<T> it6 = setKeySet.iterator();
                        while (it6.hasNext()) {
                            int iIntValue2 = ((Number) it6.next()).intValue();
                            String str2 = textTemplateParams.b.get(Integer.valueOf(iIntValue2));
                            if (str2 == null) {
                                str2 = "";
                            }
                            arrayList3.add(new TextContent(iIntValue2, str2, 0.0f, 0.0f, CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f)), null, 0.0f, 0.0f, 0, 0, false, null, null, textTemplateParams.d.get(Integer.valueOf(iIntValue2))));
                        }
                        textTemplateStickerModel.setTextList(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList3));
                        if (((Boolean) FixTextTemplateBBox.LIZ.getValue()).booleanValue()) {
                            c733600SjL.L0.LJJIIZ(AFLambdaS315S0000000_17.get$arr$(282));
                        } else {
                            c733600SjL.L0.LJJIIJ(canvasWidthOnSurface, canvasHeightOnSurface, pairLJ, TextTemplateStickerTransformOpt.LIZ(), true);
                        }
                        InterfaceC766270Tuw interfaceC766270Tuw = (InterfaceC766270Tuw) this.f.getValue(this, g[3]);
                        if (interfaceC766270Tuw != null) {
                            interfaceC766270Tuw.Og1();
                        }
                    }
                }
            }
        }
    }
}
