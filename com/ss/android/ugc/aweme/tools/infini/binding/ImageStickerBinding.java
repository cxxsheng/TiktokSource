package com.ss.android.ugc.aweme.tools.infini.binding;

import X.C0S4R;
import X.C0SZ4;
import X.C680160QfL;
import X.C680170QfM;
import X.C718590S0o;
import X.C733480Sj9;
import X.InterfaceC730710Seg;
import X.InterfaceC731620Sg9;
import X.InterfaceC732920SiF;
import X.InterfaceC737140Sp3;
import X.InterfaceC741680SwN;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.BaseStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.sticker.bean.ImageStickerParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.ALambdaS240S0300000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class ImageStickerBinding extends BaseDataBinding {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final ObjectContainer a;
    public final DataBindingBizType b;
    public final C680160QfL c;

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final DataBindingBizType getBizType() {
        return this.b;
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.a;
    }

    public final InterfaceC730710Seg LIZLLL() {
        return (InterfaceC730710Seg) this.c.getValue(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(ImageStickerBinding.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public ImageStickerBinding(ObjectContainer diContainer) {
        DataBindingBizType bizType = DataBindingBizType.TYPE_INFO_IMAGE;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.a = diContainer;
        this.b = bizType;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    public final void LIZIZ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = pack.getEditor().LJIILJJIL();
        NLEModel nLEModelLJIIIZ = pack.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        iNLEStickerEditorRuntimeLJIILJJIL.LJFF(nLEModelLJIIIZ);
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
            interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC731620Sg9.class, new ALambdaS490S0200000_17((List) list, (List<VeDiffInfo>) this, (ImageStickerBinding) 166));
        }
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void ZI0(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        Intrinsics.checkNotNullParameter(pack, "pack");
        ArrayList arrayList = null;
        if (list != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                BaseStickerParams baseStickerParamsLJIJI = pack.getEditor().LJIILJJIL().LJIJI(((VeDiffInfo) it.next()).getSlotId());
                if (baseStickerParamsLJIJI != null) {
                    arrayList2.add(baseStickerParamsLJIJI);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                if (next instanceof ImageStickerParams) {
                    arrayList3.add(next);
                }
            }
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                arrayList.add(C718590S0o.LIZ((ImageStickerParams) it3.next()));
            }
        }
        InterfaceC730710Seg interfaceC730710SegLIZLLL = LIZLLL();
        if (interfaceC730710SegLIZLLL != null && (interfaceC737140Sp3Hf0 = interfaceC730710SegLIZLLL.hf0()) != null) {
            interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC732920SiF.class, new ALambdaS240S0300000_17((List) arrayList, (List<? extends StickerItemModel>) this, (ImageStickerBinding) pack, (InterfaceC741680SwN) 58));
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
                if (next2 instanceof ImageStickerParams) {
                    arrayList2.add(next2);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                arrayList3.add(C718590S0o.LIZ((ImageStickerParams) it3.next()));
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
                    }
                }
            }
        }
    }
}
