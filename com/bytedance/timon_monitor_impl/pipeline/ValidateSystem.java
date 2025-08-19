package com.bytedance.timon_monitor_impl.pipeline;

import com.bytedance.timon.pipeline.TimonEntity;
import com.bytedance.timon.pipeline.TimonSystem;

/* loaded from: classes21.dex */
public final class ValidateSystem implements TimonSystem {
    public static final /* synthetic */ int LIZ = 0;

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final String name() {
        return "ValidateSystem";
    }

    @Override // com.bytedance.timon.pipeline.TimonSystem
    public final boolean preInvoke(TimonEntity timonEntity) {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:46:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00d3  */
    @Override // com.bytedance.timon.pipeline.TimonSystem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean postInvoke(com.bytedance.timon.pipeline.TimonEntity r9) {
        /*
            Method dump skipped, instructions count: 261
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.timon_monitor_impl.pipeline.ValidateSystem.postInvoke(com.bytedance.timon.pipeline.TimonEntity):boolean");
    }
}
