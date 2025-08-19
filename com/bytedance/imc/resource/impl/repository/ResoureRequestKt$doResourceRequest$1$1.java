package com.bytedance.imc.resource.impl.repository;

import X.C1113420eyH;
import X.C19920112q4;
import X.InterfaceC19929012rV;
import com.bytedance.imc.resource.utils.ThreadUtilsKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.ALambdaS322S0300000_49;
import kotlin.jvm.internal.ALambdaS41S1101000_40;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class ResoureRequestKt$doResourceRequest$1$1 implements InterfaceC19929012rV {
    public final /* synthetic */ ALambdaS322S0300000_49 LIZ;

    public ResoureRequestKt$doResourceRequest$1$1(ALambdaS322S0300000_49 aLambdaS322S0300000_49) {
        this.LIZ = aLambdaS322S0300000_49;
    }

    @Override // X.InterfaceC19929012rV
    public final void onSucceed(List<? extends C1113420eyH> resources) {
        Intrinsics.checkNotNullParameter(resources, "resources");
        ThreadUtilsKt.LIZIZ(new ALambdaS565S0200000_40(this, resources, 7));
    }

    @Override // X.InterfaceC19929012rV
    public final void onFailed(int i, String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        ThreadUtilsKt.LIZIZ(new ALambdaS41S1101000_40(this, i, errorMsg, 0));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("拉取资源位失败,errCode:");
        sb.append(i);
        sb.append(",errMsg:");
        sb.append(errorMsg);
        C19920112q4.LIZ(StringBuilderCache.release(sb));
    }
}
