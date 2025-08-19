package com.ss.android.ugc.aweme.share.qrcode.loop.land;

import X.AbstractC1069140dor;
import X.InterfaceC1081140e8D;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LoopItemLandModel extends AbstractC1069140dor {
    public final InterfaceC1081140e8D j;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.j;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends LoopLandItem> LJIILIIL() {
        return LoopLandItem.class;
    }

    public LoopItemLandModel(InterfaceC1081140e8D key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.j = key;
    }
}
