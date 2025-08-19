package com.ss.android.ugc.aweme.tools.infini.utils;

import com.bytedance.nita.api.AbsGlobalNitaView;
import com.bytedance.nita.api.NitaSchdulerType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

/* loaded from: classes11.dex */
public final class EditNitaView extends AbsGlobalNitaView {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(689));

    @Override // com.bytedance.nita.api.INitaView
    public final int theme() {
        return 0;
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "EditNitaViewTag";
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
