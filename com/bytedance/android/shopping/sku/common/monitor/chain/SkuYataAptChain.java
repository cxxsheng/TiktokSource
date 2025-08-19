package com.bytedance.android.shopping.sku.common.monitor.chain;

import X.C349790Dgk;
import X.C349810Dgm;
import X.C349820Dgn;
import X.C350140DhJ;
import X.C351390DjK;
import X.InterfaceC335580Cyv;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.outer.business.cart.repo.SkuOuterAddToCartResponse;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataAptChain {
    public final SkuParams LIZ;

    public final void LIZ() {
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataAptChain", AFLambdaS303S0000000_7.get$arr$(662));
        Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
        ECParamTrackerCenter.LIZ(this.LIZ.getUniqueId());
    }

    public SkuYataAptChain(SkuParams skuParams) {
        Intrinsics.checkNotNullParameter(skuParams, "skuParams");
        this.LIZ = skuParams;
    }

    public final void LIZLLL(C350140DhJ request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
        InterfaceC335580Cyv interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(this.LIZ.getUniqueId());
        if (interfaceC335580CyvLIZJ != null) {
            interfaceC335580CyvLIZJ.LJ("aweme/v2/sku/yata/query", new ALambdaS838S0100000_7(request, 947));
        }
    }

    public final void LJ(C351390DjK response) {
        Intrinsics.checkNotNullParameter(response, "response");
        Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
        InterfaceC335580Cyv interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(this.LIZ.getUniqueId());
        if (interfaceC335580CyvLIZJ != null) {
            interfaceC335580CyvLIZJ.LJ("aweme/v2/sku/yata/query", new ALambdaS838S0100000_7(response, 948));
        }
    }

    public final void LIZIZ(C349820Dgn request, C349810Dgm response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataAptChain", AFLambdaS303S0000000_7.get$arr$(663));
        Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
        InterfaceC335580Cyv interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(this.LIZ.getUniqueId());
        if (interfaceC335580CyvLIZJ != null) {
            interfaceC335580CyvLIZJ.LJ("/cart/cartAdd_new", new ALambdaS532S0200000_7(request, response, 187));
        }
    }

    public final void LIZJ(C349790Dgk request, SkuOuterAddToCartResponse response) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(response, "response");
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataAptChain", AFLambdaS303S0000000_7.get$arr$(664));
        Map<String, ECParamTracker> map = ECParamTrackerCenter.LIZ;
        InterfaceC335580Cyv interfaceC335580CyvLIZJ = ECParamTrackerCenter.LIZJ(this.LIZ.getUniqueId());
        if (interfaceC335580CyvLIZJ != null) {
            interfaceC335580CyvLIZJ.LJ("/cart/cartAdd", new ALambdaS532S0200000_7(request, response, 188));
        }
    }
}
