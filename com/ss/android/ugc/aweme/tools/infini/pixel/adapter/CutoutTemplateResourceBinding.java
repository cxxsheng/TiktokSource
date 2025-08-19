package com.ss.android.ugc.aweme.tools.infini.pixel.adapter;

import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C713980Rsn;
import X.InterfaceC718610S0q;
import X.InterfaceC730710Seg;
import X.InterfaceC737140Sp3;
import X.InterfaceC741680SwN;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.editSticker.model.StickerMobParams;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.cutout.CutoutTemplateFetcher;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import com.ss.android.ugc.tools.utils.MobUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class CutoutTemplateResourceBinding extends BaseDataBinding {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final DataBindingBizType b;
    public final C680160QfL c;
    public final C680150QfK d;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void GK(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void wS(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final DataBindingBizType getBizType() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(CutoutTemplateResourceBinding.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(CutoutTemplateResourceBinding.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public CutoutTemplateResourceBinding(ObjectContainer diContainer) {
        DataBindingBizType bizType = DataBindingBizType.TYPE_CUTOUT_TEMPLATE;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.a = diContainer;
        this.b = bizType;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void ZI0(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        float rotation;
        Intrinsics.checkNotNullParameter(pack, "pack");
        CutoutTemplateFetcher cutoutTemplateFetcher = new CutoutTemplateFetcher(AFLambdaS373S0000000_17.get$arr$(237));
        NLEModel nLEModelLJIIIZ = pack.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        LinkedList<C713980Rsn> linkedListLIZIZ = cutoutTemplateFetcher.LIZIZ(nLEModelLJIIIZ);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(linkedListLIZIZ, 10));
        Iterator<C713980Rsn> it = linkedListLIZIZ.iterator();
        while (it.hasNext()) {
            C713980Rsn next = it.next();
            CreationData creationData = (CreationData) this.d.getValue(this, e[1]);
            Intrinsics.checkNotNullParameter(next, "<this>");
            Intrinsics.checkNotNullParameter(creationData, "creationData");
            StickerItemModel stickerItemModel = new StickerItemModel("", "", null, -next.getLayer(), true, (int) next.getStartTime(), (int) next.getEndTime(), 30);
            stickerItemModel.uuid = next.getUuid();
            stickerItemModel.deletable = false;
            stickerItemModel.currentOffsetX = next.a;
            stickerItemModel.currentOffsetY = next.b;
            stickerItemModel.scale = next.getScale();
            if (next.getRotation() == 0.0f) {
                rotation = next.getRotation();
            } else {
                rotation = -next.getRotation();
            }
            stickerItemModel.rotateAngle = rotation;
            stickerItemModel.uiStartTime = (int) next.getStartTime();
            stickerItemModel.uiEndTime = (int) next.getEndTime();
            stickerItemModel.startTime = (int) next.getStartTime();
            stickerItemModel.endTime = (int) next.getEndTime();
            stickerItemModel.isPin = false;
            stickerItemModel.maxScale = 3.0f;
            stickerItemModel.minScale = 0.001f;
            stickerItemModel.inPixelTemplate = true;
            stickerItemModel.x = next.getX();
            stickerItemModel.y = next.getY();
            stickerItemModel.ratio = next.getRotation();
            Pair<String, String> pairLJJJJL = MobUtilsKt.LJJJJL(creationData);
            stickerItemModel.stickerMobParams = new StickerMobParams("mv_auto", "pixel_template", -1, "", "", "", "", "", false, false, "", -1, 0, "", "", false, false, false, false, true, pairLJJJJL.getFirst(), pairLJJJJL.getSecond());
            arrayList.add(stickerItemModel);
        }
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.c.getValue(this, e[0]);
        if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null) {
            interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC718610S0q.class, new ALambdaS490S0200000_17((List) arrayList, (List<? extends StickerItemModel>) pack, (InterfaceC741680SwN) 365));
        }
    }
}
