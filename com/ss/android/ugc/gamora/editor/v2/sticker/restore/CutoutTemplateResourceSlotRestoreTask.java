package com.ss.android.ugc.gamora.editor.v2.sticker.restore;

import X.InterfaceC419010GOi;
import X.InterfaceC680210QfQ;
import X.InterfaceC730710Seg;
import X.InterfaceC737680Spv;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import kotlin.jvm.internal.ALambdaS142S1100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class CutoutTemplateResourceSlotRestoreTask implements InterfaceC737680Spv, InterfaceC680210QfQ {
    public final StickerItemModel a;
    public final ObjectContainer b;

    @Override // X.InterfaceC737680Spv
    public final void LIZ() {
    }

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC737680Spv
    public final void LIZIZ(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        Object objLJII = this.b.LJII(null, InterfaceC419010GOi.class);
        Intrinsics.checkNotNullExpressionValue(objLJII, "this.get(ALSInternalLazy…ApiComponent::class.java)");
        ((InterfaceC419010GOi) objLJII).IE0(InterfaceC730710Seg.class, new ALambdaS142S1100000_17(this, packUuid, 66));
    }

    public CutoutTemplateResourceSlotRestoreTask(StickerItemModel stickerItemModel, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "stickerItemModel");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = stickerItemModel;
        this.b = diContainer;
    }
}
