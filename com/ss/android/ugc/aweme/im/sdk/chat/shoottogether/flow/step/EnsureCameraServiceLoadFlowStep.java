package com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.step;

import X.AbstractC570130MHo;
import X.C0MHC;
import X.InterfaceC570160MHr;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.im.sdk.chat.shoottogether.flow.base.FlowModuleTag;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class EnsureCameraServiceLoadFlowStep extends AbstractC570130MHo {
    @Override // X.AbstractC570130MHo
    public final FlowModuleTag LIZ() {
        return FlowModuleTag.CAMERA_SERVICE_LOAD;
    }

    @Override // X.AbstractC570130MHo
    public final void LIZIZ(C0MHC flowContext, Object obj) {
        Intrinsics.checkNotNullParameter(flowContext, "flowContext");
        FragmentActivity fragmentActivityLIZ = flowContext.LIZ();
        if (fragmentActivityLIZ == null) {
            IMModuleTag iMModuleTag = IMModuleTag.SHOOT_TOGETHER;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(FlowModuleTag.CAMERA_SERVICE_LOAD.getValue());
            sb.append(", no activity");
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            InterfaceC570160MHr interfaceC570160MHr = this.LIZ;
            if (interfaceC570160MHr != null) {
                interfaceC570160MHr.LIZIZ(this, "no activity");
                return;
            }
            return;
        }
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(fragmentActivityLIZ);
        asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(fragmentActivityLIZ, this, 126));
    }
}
