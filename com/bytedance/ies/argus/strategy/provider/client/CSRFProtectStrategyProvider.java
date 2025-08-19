package com.bytedance.ies.argus.strategy.provider.client;

import X.AbstractC1522550pcA;
import X.AbstractC1523690pe0;
import X.C1522580pcD;
import X.C1523700pe1;
import X.C1523720pe3;
import X.C1523790peA;
import X.C1524030peY;
import X.C1524080ped;
import com.bytedance.ies.argus.api.params.BaseAspectParams;
import com.bytedance.ies.argus.api.params.LoaderName;
import com.bytedance.ies.argus.bean.ArgusCSRFProtectVerifyReason;
import com.bytedance.ies.argus.bean.ArgusCommonVerifyReason;
import com.bytedance.ies.argus.bean.ArgusStrategyProviderType;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.ies.argus.bean.AspectContext;
import kotlin.jvm.internal.ALambdaS254S0300000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CSRFProtectStrategyProvider extends AbstractC1522550pcA {
    @Override // X.AbstractC1522550pcA
    public final ArgusStrategyProviderType LIZIZ() {
        return ArgusStrategyProviderType.CSRF_PROTECT;
    }

    @Override // X.AbstractC1522550pcA
    public final void LIZ(C1524080ped rule, C1523700pe1 c1523700pe1, AspectContext<? extends BaseAspectParams<?>, ? extends AbstractC1523690pe0>.a context) {
        C1523720pe3 c1523720pe3LIZ;
        C1523720pe3 c1523720pe3LIZ2;
        Intrinsics.checkNotNullParameter(rule, "rule");
        Intrinsics.checkNotNullParameter(context, "context");
        PARAMS params = context.LIZJ.LIZIZ;
        C1524030peY<REWRITE_PAYLOAD> c1524030peY = context.LIZIZ;
        REWRITE_PAYLOAD rewrite_payload = c1524030peY.LIZIZ;
        if ((params instanceof C1523790peA) && (rewrite_payload instanceof C1522580pcD)) {
            LoaderName loaderName = ((C1523790peA) params).LJ;
            if (loaderName == LoaderName.ResourceLoader && (c1523700pe1 == null || (c1523720pe3LIZ2 = c1523700pe1.LIZ()) == null || !Intrinsics.areEqual(c1523720pe3LIZ2.LIZIZ(), Boolean.TRUE))) {
                C1524030peY.LJFF(c1524030peY, ArgusCSRFProtectVerifyReason.DISABLE_RESOURCE_LOADER, null, 6);
                return;
            }
            if (loaderName == LoaderName.Forest && (c1523700pe1 == null || (c1523720pe3LIZ = c1523700pe1.LIZ()) == null || !Intrinsics.areEqual(c1523720pe3LIZ.LIZ(), Boolean.TRUE))) {
                C1524030peY.LJFF(c1524030peY, ArgusCSRFProtectVerifyReason.DISABLE_FOREST, null, 6);
                return;
            }
            ArgusCSRFProtectVerifyReason reason = ArgusCSRFProtectVerifyReason.REWRITE_HEADER;
            ALambdaS254S0300000_31 aLambdaS254S0300000_31 = new ALambdaS254S0300000_31((BaseAspectParams) params, (BaseAspectParams<?>) loaderName, (LoaderName) rewrite_payload, (AbstractC1523690pe0) 10);
            Intrinsics.checkNotNullParameter(reason, "reason");
            c1524030peY.LJII(ArgusVerifyAction.REWRITE, reason, null, null);
            Object obj = c1524030peY.LIZIZ;
            if (obj != null) {
                aLambdaS254S0300000_31.invoke(obj);
                return;
            }
            return;
        }
        C1524030peY.LJ(c1524030peY, ArgusCommonVerifyReason.MISMATCH_PARAMS_TYPE, null, 6);
    }
}
