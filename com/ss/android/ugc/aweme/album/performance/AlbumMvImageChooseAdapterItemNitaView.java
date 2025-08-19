package com.ss.android.ugc.aweme.album.performance;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;

/* loaded from: classes9.dex */
public final class AlbumMvImageChooseAdapterItemNitaView extends AbsGlobalNitaView {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(122));

    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return 0;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "AlbumMvImageChooseAdapterItem";
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return (int[]) this.a.getValue();
    }
}
