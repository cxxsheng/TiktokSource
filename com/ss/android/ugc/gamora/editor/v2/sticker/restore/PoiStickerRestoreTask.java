package com.ss.android.ugc.gamora.editor.v2.sticker.restore;

import X.InterfaceC680210QfQ;
import X.InterfaceC737540Sph;
import X.InterfaceC737680Spv;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.GamoraAlsExtKt;
import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.aweme.editSticker.model.StickerItemModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS848S0100000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class PoiStickerRestoreTask implements InterfaceC737680Spv, InterfaceC680210QfQ {
    public final StickerItemModel a;
    public final ObjectContainer b;
    public final Lazy c;
    public final Lazy d;

    @Override // X.InterfaceC680210QfQ
    public final ObjectContainer getDiContainer() {
        return this.b;
    }

    @Override // X.InterfaceC737680Spv
    public final void LIZ() {
        ((InterfaceC737540Sph) this.c.getValue()).On0((FragmentActivity) this.d.getValue(), this.a);
    }

    @Override // X.InterfaceC737680Spv
    public final void LIZIZ(String packUuid) {
        Intrinsics.checkNotNullParameter(packUuid, "packUuid");
        ((InterfaceC737540Sph) this.c.getValue()).Cx0((FragmentActivity) this.d.getValue(), this.a, packUuid);
    }

    public PoiStickerRestoreTask(StickerItemModel stickerItemModel, ObjectContainer diContainer) {
        Intrinsics.checkNotNullParameter(stickerItemModel, "stickerItemModel");
        Intrinsics.checkNotNullParameter(diContainer, "diContainer");
        this.a = stickerItemModel;
        this.b = diContainer;
        this.c = GamoraAlsExtKt.LIZ(this, InterfaceC737540Sph.class);
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS848S0100000_17(this, 1267));
    }
}
