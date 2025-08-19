package com.bytedance.timon.log.system;

import X.C1245370iP6;
import X.InterfaceC1245120iOh;
import android.content.Context;
import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;
import kotlin.jvm.internal.ALambdaS552S0200000_27;

/* loaded from: classes21.dex */
public final class ApiStatisticSystemV2 implements TimonSystem {
    public final Context LIZ;
    public final InterfaceC1245120iOh LIZIZ;

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ApiStatisticSystemV2";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean postInvoke(TimonEntity timonEntity) {
        return true;
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        this.LIZIZ.LIZ(new ALambdaS552S0200000_27(this, timonEntity, 17));
        return true;
    }

    public ApiStatisticSystemV2(Context context, C1245370iP6 c1245370iP6) {
        this.LIZ = context;
        this.LIZIZ = c1245370iP6;
    }
}
