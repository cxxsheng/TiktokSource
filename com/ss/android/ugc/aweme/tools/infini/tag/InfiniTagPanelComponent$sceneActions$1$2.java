package com.ss.android.ugc.aweme.tools.infini.tag;

import X.C2274291DtI;
import X.C23659098s;
import X.C728400Sax;
import X.C736220SnZ;
import X.C736230Sna;
import X.C736240Snb;
import X.C736840SoZ;
import X.C740200Stz;
import X.C901003Xh;
import X.InterfaceC732660Shp;
import X.InterfaceC733950Sju;
import X.InterfaceC738620SrR;
import X.InterfaceC741680SwN;
import android.app.Activity;
import android.graphics.Rect;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.TagMaxCountForImage;
import com.ss.android.ugc.aweme.setting.TagMaxCountForPerImage;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationReviewerExtKt;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackStickerData;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.sticker.data.InteractStickerStruct;
import com.ss.android.ugc.aweme.sticker.model.InteractStickerData;
import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import com.ss.ugc.aweme.TagInteractionStickerStruct;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniTagPanelComponent$sceneActions$1$2 extends FunctionReferenceImpl implements Function1<TagInteractionStickerStruct, C736840SoZ> {
    public InfiniTagPanelComponent$sceneActions$1$2(Object obj) {
        super(1, obj, InfiniTagPanelComponent.class, "onAddTag", "onAddTag(Lcom/ss/ugc/aweme/TagInteractionStickerStruct;)Lcom/ss/android/ugc/gamora/editor/v2/sticker/interact2/runtime/sticker/tag/TagSticker;", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v7, types: [T, X.0SoZ] */
    @Override // kotlin.jvm.functions.Function1
    public final C736840SoZ invoke(TagInteractionStickerStruct p0) {
        int i;
        List<InterfaceC733950Sju> listAM;
        int i2;
        InterfaceC733950Sju interfaceC733950SjuM6;
        float fFloatValue;
        int i3;
        int i4;
        InteractStickerData interactStickerData;
        List<InteractStickerStruct> pluginStickerStructs;
        InterfaceC738620SrR tagStickerApi;
        Intrinsics.checkNotNullParameter(p0, "p0");
        InfiniTagPanelComponent infiniTagPanelComponent = (InfiniTagPanelComponent) this.receiver;
        InterfaceC741680SwN interfaceC741680SwNR5 = infiniTagPanelComponent.u0().r5();
        C736840SoZ c736840SoZ = (C736840SoZ) infiniTagPanelComponent.get(new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.tools.infini.tag.InfiniTagPanelComponent$onAddTag$sticker$1
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((C740200Stz) obj).LIZIZ;
            }
        }).getValue();
        if (c736840SoZ != null && (tagStickerApi = infiniTagPanelComponent.s0().hf0().getTagStickerApi()) != null) {
            tagStickerApi.mA(c736840SoZ, c736840SoZ.j);
        }
        boolean z = true;
        if (((Boolean) EnableFixTagCountAB.LIZ.getValue()).booleanValue()) {
            Iterator<T> it = infiniTagPanelComponent.u0().Ae().LJJIJLIJ().iterator();
            i = 0;
            while (it.hasNext()) {
                InfiniPackStickerData infiniPackStickerDataLIZLLL = infiniTagPanelComponent.s0().jy().LIZLLL().LJZ().LIZLLL(((InterfaceC741680SwN) it.next()).getData().getUuid());
                if (infiniPackStickerDataLIZLLL == null || (interactStickerData = infiniPackStickerDataLIZLLL.getInteractStickerData()) == null || (pluginStickerStructs = interactStickerData.getPluginStickerStructs()) == null || ((pluginStickerStructs instanceof Collection) && pluginStickerStructs.isEmpty())) {
                    i4 = 0;
                } else {
                    Iterator<T> it2 = pluginStickerStructs.iterator();
                    i4 = 0;
                    while (it2.hasNext()) {
                        if (((InteractStickerStruct) it2.next()).getType() == 19 && (i4 = i4 + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                i += i4;
            }
        } else {
            InterfaceC732660Shp editStickerServiceApi = infiniTagPanelComponent.s0().hf0().getEditStickerServiceApi();
            if (editStickerServiceApi != null && (listAM = editStickerServiceApi.AM()) != null) {
                Iterator<T> it3 = listAM.iterator();
                i = 0;
                while (it3.hasNext()) {
                    List<BaseSticker> listLJLLI = ((InterfaceC733950Sju) it3.next()).LJLLI();
                    if ((listLJLLI instanceof Collection) && listLJLLI.isEmpty()) {
                        i2 = 0;
                    } else {
                        Iterator<T> it4 = listLJLLI.iterator();
                        i2 = 0;
                        while (it4.hasNext()) {
                            if (((BaseSticker) it4.next()).LJJLI() == 2019 && (i2 = i2 + 1) < 0) {
                                CollectionsKt__CollectionsKt.throwCountOverflow();
                            }
                        }
                    }
                    i += i2;
                }
            } else {
                i = 0;
            }
        }
        if (i >= TagMaxCountForImage.get()) {
            Activity activityLJ = C2274291DtI.LJ(infiniTagPanelComponent);
            String string = C2274291DtI.LJ(infiniTagPanelComponent).getString(R.string.__res_0x7f1187a2);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String str = String.format(string, Arrays.copyOf(new Object[]{Integer.valueOf(TagMaxCountForImage.get())}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            CreativeStyleToastFactory.LIZJ(activityLJ, str);
            return null;
        }
        InterfaceC732660Shp editStickerServiceApi2 = infiniTagPanelComponent.s0().hf0().getEditStickerServiceApi();
        if (editStickerServiceApi2 == null || (interfaceC733950SjuM6 = editStickerServiceApi2.M6(interfaceC741680SwNR5.getData().getUuid())) == null) {
            return null;
        }
        if (interfaceC733950SjuM6.LJJIIJZLJL(2019).size() >= TagMaxCountForPerImage.get()) {
            if (CreationReviewerExtKt.j(infiniTagPanelComponent.getCreationData())) {
                i3 = R.string.__res_0x7f1187a4;
            } else {
                i3 = R.string.__res_0x7f1187a3;
            }
            Activity activityLJ2 = C2274291DtI.LJ(infiniTagPanelComponent);
            String string2 = C2274291DtI.LJ(infiniTagPanelComponent).getString(i3);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            String str2 = String.format(string2, Arrays.copyOf(new Object[]{Integer.valueOf(TagMaxCountForPerImage.get())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            CreativeStyleToastFactory.LIZJ(activityLJ2, str2);
            return null;
        }
        C736220SnZ c736220SnZLIZIZ = C736230Sna.LIZIZ(p0, C2274291DtI.LJ(infiniTagPanelComponent));
        Ref.FloatRef floatRef = new Ref.FloatRef();
        floatRef.element = 0.5f;
        Ref.FloatRef floatRef2 = new Ref.FloatRef();
        floatRef2.element = 0.5f;
        if (c736840SoZ != null) {
            floatRef2.element = c736840SoZ.LJJ();
            p0.orientation = c736840SoZ.L.LIZIZ.LIZJ().orientation;
            Rect rectK20 = infiniTagPanelComponent.u0().k20();
            float f = C728400Sax.F;
            float fWidth = rectK20.width() - C728400Sax.E;
            if (p0.orientation == 0) {
                z = false;
            }
            Object objLIZ = C23659098s.LIZ(Boolean.valueOf(z), Float.valueOf(c736220SnZLIZIZ.LIZ - C901003Xh.LIZ(5.0f)));
            Float fValueOf = Float.valueOf(C901003Xh.LIZ(5.0f));
            if (objLIZ == null) {
                objLIZ = fValueOf;
            }
            float fFloatValue2 = ((Number) objLIZ).floatValue();
            float fLIZ = (c736840SoZ.L.LIZIZ.LIZ() - (fFloatValue2 / rectK20.width())) + ((c736220SnZLIZIZ.LIZ * 0.5f) / rectK20.width());
            floatRef.element = fLIZ;
            float fWidth2 = (fLIZ * rectK20.width()) - (c736220SnZLIZIZ.LIZ * 0.5f);
            if (fWidth2 - f < 0.0f) {
                floatRef.element += ((f - fWidth2) + C728400Sax.G) / rectK20.width();
            }
            float f2 = c736220SnZLIZIZ.LIZ;
            if ((fWidth2 + f2) - fWidth > 0.0f) {
                floatRef.element += (((fWidth - f2) - fWidth2) - C728400Sax.G) / rectK20.width();
            }
            fFloatValue = (floatRef.element + (fFloatValue2 / rectK20.width())) - ((c736220SnZLIZIZ.LIZ * 0.5f) / rectK20.width());
        } else {
            Rect rectK202 = infiniTagPanelComponent.u0().k20();
            if (p0.orientation == 0) {
                z = false;
            }
            Object objLIZ2 = C23659098s.LIZ(Boolean.valueOf(z), Float.valueOf(c736220SnZLIZIZ.LIZ - C901003Xh.LIZ(5.0f)));
            Float fValueOf2 = Float.valueOf(C901003Xh.LIZ(5.0f));
            if (objLIZ2 == null) {
                objLIZ2 = fValueOf2;
            }
            fFloatValue = (floatRef.element + (((Number) objLIZ2).floatValue() / rectK202.width())) - ((c736220SnZLIZIZ.LIZ * 0.5f) / rectK202.width());
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        InterfaceC738620SrR tagStickerApi2 = infiniTagPanelComponent.s0().hf0().getTagStickerApi();
        if (tagStickerApi2 != null) {
            ?? QD = tagStickerApi2.qD(C2274291DtI.LJFF(infiniTagPanelComponent), p0, interfaceC741680SwNR5.getData().getUuid(), new ALambdaS490S0200000_17(floatRef, floatRef2, 382));
            C736240Snb c736240Snb = QD.L.LIZIZ;
            c736240Snb.LIZLLL(fFloatValue);
            c736240Snb.LJ(floatRef2.element);
            objectRef.element = QD;
        }
        infiniTagPanelComponent.setState(AFLambdaS373S0000000_17.get$arr$(246));
        return (C736840SoZ) objectRef.element;
    }
}
