package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishNitaView extends AbsGlobalNitaView {
    public final CreationData a;
    public final Lazy b;

    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return 0;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "PublishNitaViewTag";
    }

    @Override // com.bytedance.nita.api.INitaView
    public final NitaSchdulerType schdulerType() {
        return NitaSchdulerType.AT_ONCE;
    }

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return (int[]) this.b.getValue();
    }

    public PublishNitaView(CreationData creationData) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        this.a = creationData;
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 295));
    }
}
