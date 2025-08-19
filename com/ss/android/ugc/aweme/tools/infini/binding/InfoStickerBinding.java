package com.ss.android.ugc.aweme.tools.infini.binding;

import X.C0S4R;
import X.C0SZ4;
import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C718590S0o;
import X.C733480Sj9;
import X.InterfaceC730710Seg;
import X.InterfaceC731620Sg9;
import X.InterfaceC737140Sp3;
import X.InterfaceC741680SwN;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.InfoStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class InfoStickerBinding extends BaseDataBinding {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ObjectContainer a;
    public final DataBindingBizType b;
    public final C680160QfL c;
    public final C680150QfK d;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final DataBindingBizType getBizType() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC730710Seg LIZLLL() {
        return (InterfaceC730710Seg) this.c.getValue(this, e[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(InfoStickerBinding.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(InfoStickerBinding.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    public final void LIZIZ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = pack.getEditor().LJIILJJIL();
        NLEModel nLEModelLJIIIZ = pack.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        iNLEStickerEditorRuntimeLJIILJJIL.LJFF(nLEModelLJIIIZ);
    }

    public InfoStickerBinding(ObjectContainer diContainer) {
        DataBindingBizType bizType = DataBindingBizType.TYPE_INFO_STICKER;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.a = diContainer;
        this.b = bizType;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    public final void LIZ(InterfaceC741680SwN pack, String scene) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        Intrinsics.checkNotNullParameter(scene, "scene");
        super.LIZ(pack, scene);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void GK(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        Intrinsics.checkNotNullParameter(pack, "pack");
        InterfaceC730710Seg interfaceC730710SegLIZLLL = LIZLLL();
        if (interfaceC730710SegLIZLLL != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLIZLLL.hf0()) != null) {
            interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC731620Sg9.class, new ALambdaS490S0200000_17((List) list, (List<VeDiffInfo>) this, (InfoStickerBinding) 167));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void ZI0(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        StickerItemModel stickerItemModelLIZIZ;
        Intrinsics.checkNotNullParameter(pack, "pack");
        List listFilterNotNull = null;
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
                Object next = it2.next();
                if (next instanceof InfoStickerParams) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                InfoStickerParams infoStickerParams = (InfoStickerParams) it3.next();
                if (!infoStickerParams.getHasKeyFrames()) {
                    stickerItemModelLIZIZ = C718590S0o.LIZIZ(infoStickerParams, (CreationData) this.d.getValue(this, e[1]));
                } else {
                    stickerItemModelLIZIZ = null;
                }
                arrayList3.add(stickerItemModelLIZIZ);
            }
            listFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(arrayList3);
        }
        InterfaceC730710Seg interfaceC730710SegLIZLLL = LIZLLL();
        if (interfaceC730710SegLIZLLL != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLIZLLL.hf0()) != null) {
            interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC731620Sg9.class, new ALambdaS240S0300000_17(listFilterNotNull, (List<? extends StickerItemModel>) this, (InfoStickerBinding) pack, (InterfaceC741680SwN) 59));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void wS(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        C0SZ4 infoStickerApi;
        List<C733480Sj9> listB60;
        Object next;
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
                Object next2 = it2.next();
                if (next2 instanceof InfoStickerParams) {
                    arrayList2.add(next2);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(C718590S0o.LIZIZ((InfoStickerParams) it3.next(), (CreationData) this.d.getValue(this, e[1])));
            }
            Iterator it4 = arrayList3.iterator();
            while (it4.hasNext()) {
                StickerItemModel stickerItemModel = (StickerItemModel) it4.next();
                InterfaceC730710Seg interfaceC730710SegLIZLLL = LIZLLL();
                if (interfaceC730710SegLIZLLL != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLIZLLL.hf0()) != null && (infoStickerApi = interfaceC737140Sp3Hf0.getInfoStickerApi()) != null && (listB60 = infoStickerApi.b60()) != null) {
                    Iterator<T> it5 = listB60.iterator();
                    while (true) {
                        if (it5.hasNext()) {
                            next = it5.next();
                            if (Intrinsics.areEqual(((C733480Sj9) next).L.LIZIZ.getStickerUuid(), stickerItemModel.uuid)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C733480Sj9 c733480Sj9 = (C733480Sj9) next;
                    if (c733480Sj9 != null) {
                        c733480Sj9.f2231O.LJJIIZ().setInnerScale(stickerItemModel.scale);
                        if (!C0S4R.LIZ()) {
                            c733480Sj9.f2231O.LJJIIZ().getHelpBoxView().setScale(stickerItemModel.scale);
                        }
                        c733480Sj9.f2231O.LIZ(stickerItemModel.rotateAngle);
                        c733480Sj9.f2231O.setAlpha(1.0f);
                        c733480Sj9.f2231O.LJII(stickerItemModel.x, stickerItemModel.y);
                        c733480Sj9.LLIIIILZ(stickerItemModel.startTime);
                        c733480Sj9.LLI(stickerItemModel.endTime);
                        c733480Sj9.x = stickerItemModel.uiStartTime;
                        c733480Sj9.y = stickerItemModel.uiEndTime;
                    }
                }
            }
        }
    }
}
