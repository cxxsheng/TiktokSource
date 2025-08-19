package com.ss.android.ugc.aweme.homepage.tab.ui.inflate;

import X.C1BGJ;
import X.C2208731BPw;
import com.bytedance.nita.view.NitaViewFactory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

/* loaded from: classes42.dex */
public final class HomeBottomTabNitaView extends C1BGJ {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(498));

    @Override // com.bytedance.nita.api.INitaView
    public final int[] layoutResIds() {
        return new int[]{0};
    }

    @Override // com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final String viewTag() {
        return "HomeBottomTabNitaView";
    }

    @Override // X.C1BGJ, com.bytedance.nita.api.AbsNitaView, com.bytedance.nita.api.INitaView
    public final NitaViewFactory viewFactory() {
        return C2208731BPw.LIZ;
    }
}
