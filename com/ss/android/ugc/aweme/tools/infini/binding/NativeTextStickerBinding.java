package com.ss.android.ugc.aweme.tools.infini.binding;

import X.C1146840fqB;
import X.C680160QfL;
import X.C680170QfM;
import X.InterfaceC730710Seg;
import X.InterfaceC734140SkD;
import X.InterfaceC737140Sp3;
import X.InterfaceC741680SwN;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio.INLEMusicEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.sticker.INLEStickerEditorRuntime;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DataBindingBizType;
import com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding;
import com.ss.android.ugc.aweme.utils.VeDiffInfo;
import com.ss.android.ugc.tools.sticker.text.v2.TextStickerV2;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS593S0200000_17;
import kotlin.jvm.internal.ALambdaS68S1000000_17;
import kotlin.jvm.internal.ALambdaS954S0100000_17;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes10.dex */
public final class NativeTextStickerBinding extends BaseDataBinding {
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

    public final InterfaceC730710Seg LJ() {
        return (InterfaceC730710Seg) this.c.getValue(this, d[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(NativeTextStickerBinding.class, "stickerApi", "getStickerApi()Lcom/ss/android/ugc/gamora/editor/v2/sticker/core/EditStickerApiV2;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    public NativeTextStickerBinding(ObjectContainer diContainer) {
        DataBindingBizType bizType = DataBindingBizType.TYPE_NATIVE_TEXT_STICKER;
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        Intrinsics.checkNotNullParameter(bizType, "bizType");
        this.a = diContainer;
        this.b = bizType;
        this.c = C680170QfM.LIZIZ(diContainer, InterfaceC730710Seg.class);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.BaseDataBinding
    public final void LIZIZ(InterfaceC741680SwN pack) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        INLEMusicEditorRuntime iNLEMusicEditorRuntimeLJIIJJI = pack.getEditor().LJIIJJI();
        NLEModel nLEModelLJIIIZ = pack.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
        iNLEMusicEditorRuntimeLJIIJJI.LJFF(nLEModelLJIIIZ);
        INLEStickerEditorRuntime iNLEStickerEditorRuntimeLJIILJJIL = pack.getEditor().LJIILJJIL();
        NLEModel nLEModelLJIIIZ2 = pack.getEditor().LIZ.LJIIIZ();
        Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ2, "getModel(...)");
        iNLEStickerEditorRuntimeLJIILJJIL.LJFF(nLEModelLJIIIZ2);
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void GK(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        LIZLLL(pack, list, new ALambdaS593S0200000_17(this, pack, 5));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void ZI0(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        LIZLLL(pack, list, new ALambdaS954S0100000_17(this, 82));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.core.databinding.DataBinding
    public final void wS(InterfaceC741680SwN pack, List<VeDiffInfo> list) {
        Intrinsics.checkNotNullParameter(pack, "pack");
        LIZLLL(pack, list, new ALambdaS593S0200000_17(this, pack, 6));
    }

    public final TextStickerV2 LJFF(InterfaceC741680SwN interfaceC741680SwN, String str) {
        InterfaceC737140Sp3 interfaceC737140Sp3Hf0;
        InterfaceC734140SkD textStickerApi;
        InterfaceC730710Seg interfaceC730710SegLJ = LJ();
        if (interfaceC730710SegLJ == null || (interfaceC737140Sp3Hf0 = interfaceC730710SegLJ.hf0()) == null || (textStickerApi = interfaceC737140Sp3Hf0.getTextStickerApi()) == null) {
            return null;
        }
        return textStickerApi.yk(new ALambdaS68S1000000_17(str, 8), interfaceC741680SwN.getData().getUuid(), null);
    }

    public static void LIZLLL(InterfaceC741680SwN interfaceC741680SwN, List list, Function2 function2) {
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            VeDiffInfo veDiffInfo = (VeDiffInfo) it.next();
            String slotId = veDiffInfo.getSlotId();
            NLEModel nLEModelLJIIIZ = interfaceC741680SwN.getEditor().LIZ.LJIIIZ();
            Intrinsics.checkNotNullExpressionValue(nLEModelLJIIIZ, "getModel(...)");
            function2.invoke(slotId, C1146840fqB.LIZ(nLEModelLJIIIZ, veDiffInfo.getSlotId()));
        }
    }
}
