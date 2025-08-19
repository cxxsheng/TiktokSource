package com.ss.android.ugc.aweme.share.qrcode.loop;

import X.AbstractC1069140dor;
import X.InterfaceC1081140e8D;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LoopItemModel extends AbstractC1069140dor {
    public final InterfaceC1081140e8D j;

    @Override // X.AbstractC1069140dor
    public final InterfaceC1081140e8D LJIIJ() {
        return this.j;
    }

    @Override // X.AbstractC1069140dor
    public final Class<? extends LoopItem> LJIILIIL() {
        return LoopItem.class;
    }

    public LoopItemModel(InterfaceC1081140e8D key) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.j = key;
    }
}
