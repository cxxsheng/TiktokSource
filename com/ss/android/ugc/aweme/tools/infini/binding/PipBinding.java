package com.ss.android.ugc.aweme.tools.infini.binding;

import X.C680150QfK;
import X.C680160QfL;
import X.C680170QfM;
import X.C714020Rsr;
import X.C718600S0p;
import X.InterfaceC718580S0n;
import X.InterfaceC730710Seg;
import X.InterfaceC737140Sp3;
import X.InterfaceC741680SwN;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.PackEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.pip.PipFetcher;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import com.ss.ttm.player.MediaPlayer;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class PipBinding extends BaseDataBinding {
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
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(PipBinding.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(PipBinding.class, "creationData", "getCreationData()Lcom/ss/android/ugc/aweme/shortvideo/infini/CreationData;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    public PipBinding(ObjectContainer diContainer) {
        DataBindingBizType bizType = DataBindingBizType.TYPE_PIP;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.a = diContainer;
        this.b = bizType;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
        this.d = C680170QfM.LIZ(diContainer, CreationData.class);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Collection] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void ZI0(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        ArrayList arrayList;
        ?? EmptyList;
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        Intrinsics.checkNotNullParameter(pack, "pack");
        PackEditorRuntime editor = pack.getEditor();
        if (list != null) {
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                C714020Rsr c714020RsrLLILZLL = editor.LJIILIIL().LLILZLL(((VeDiffInfo) it.next()).getSlotId());
                if (c714020RsrLLILZLL != null) {
                    arrayList.add(c714020RsrLLILZLL);
                }
            }
        } else {
            arrayList = null;
        }
        if (arrayList != null) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                Object next = it2.next();
                C714020Rsr c714020Rsr = (C714020Rsr) next;
                if (c714020Rsr.b != 0 && c714020Rsr.a != 0 && c714020Rsr.i != 0.0f) {
                    arrayList2.add(next);
                }
            }
            EmptyList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it3 = arrayList2.iterator();
            while (it3.hasNext()) {
                EmptyList.add(C718600S0p.LIZ((C714020Rsr) it3.next(), (CreationData) this.d.getValue(this, e[1])));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        PipFetcher pipFetcher = new PipFetcher(AFLambdaS373S0000000_17.get$arr$(MediaPlayer.MEDIA_PLAYER_OPTION_ABR_STREAM_INFO));
        NLEModel nLEModelLJIIIZ = pack.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        LinkedList<C714020Rsr> linkedListLIZIZ = pipFetcher.LIZIZ(nLEModelLJIIIZ);
        ArrayList arrayList3 = new ArrayList();
        Iterator<C714020Rsr> it4 = linkedListLIZIZ.iterator();
        while (it4.hasNext()) {
            C714020Rsr next2 = it4.next();
            C714020Rsr c714020Rsr2 = next2;
            if (c714020Rsr2.b != 0 && c714020Rsr2.a != 0 && c714020Rsr2.i != 0.0f) {
                arrayList3.add(next2);
            }
        }
        ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
        Iterator it5 = arrayList3.iterator();
        while (it5.hasNext()) {
            arrayList4.add(C718600S0p.LIZ((C714020Rsr) it5.next(), (CreationData) this.d.getValue(this, e[1])));
        }
        List listPlus = CollectionsKt___CollectionsKt.plus((Collection) EmptyList, (Iterable) arrayList4);
        InterfaceC730710Seg interfaceC730710Seg = (InterfaceC730710Seg) this.c.getValue(this, e[0]);
        if (interfaceC730710Seg != null && (interfaceC737140Sp3Hf0 = interfaceC730710Seg.hf0()) != null) {
            interfaceC737140Sp3Hf0.waitWhenReady(InterfaceC718580S0n.class, new ALambdaS490S0200000_17(listPlus, (List<? extends StickerItemModel>) pack, (InterfaceC741680SwN) 169));
        }
    }
}
