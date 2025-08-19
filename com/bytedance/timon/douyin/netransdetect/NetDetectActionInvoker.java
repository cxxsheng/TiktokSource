package com.bytedance.timon.douyin.netransdetect;

import X.C1245210iOq;
import X.C1246130iQK;
import X.C1246210iQS;
import X.C1246260iQX;
import com.bytedance.helios.statichook.api.ActionInvoker;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.timon.pipeline.TimonEntity;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

/* loaded from: classes21.dex */
public final class NetDetectActionInvoker implements ActionInvoker {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(291));

    @Override // com.bytedance.helios.statichook.api.ActionInvoker
    public final Result preInvoke(int i, String str, String str2, Object obj, Object[] objArr, String str3, ExtraInfo extraInfo) {
        return new Result(false, null);
    }

    @Override // com.bytedance.helios.statichook.api.ActionInvoker
    public final void postInvoke(int i, String str, String str2, Object obj, Object[] objArr, Object obj2, ExtraInfo extraInfo, boolean z) {
        if (!C1246260iQX.LIZ) {
            return;
        }
        if (i == 104503 && C1246260iQX.LIZIZ) {
            return;
        }
        TimonEntity timonEntityLIZ = C1246210iQS.LIZ(null);
        timonEntityLIZ.LIZ(C1246130iQK.class, new C1246130iQK(i, str, str2, obj, objArr));
        timonEntityLIZ.LIZ(C1245210iOq.class, new C1245210iOq(obj2, false, true));
        ((NetSensitiveContentCacheSystem) this.LIZ.getValue()).postInvoke(timonEntityLIZ);
    }
}
