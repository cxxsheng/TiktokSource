package com.bytedance.gamecp.cloudgame_impl.providerv2;

import X.C123Y;
import X.C124V;
import X.C129P;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.IGameCloudGameStatusListener;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameProviderMethodPriority;
import com.bytedance.gamecp.cloudgame_impl.providerv2.base.CloudGameRuntimeProvider;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

@CloudGameRuntimeProvider(isLazyInit = false, priority = -2147483646)
/* loaded from: classes35.dex */
public final class CGRuntimeContextProvider extends C123Y implements C129P {
    public CloudGameStartParam b;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(251));
    public final Set<Function0<Unit>> d = new LinkedHashSet();

    @Override // X.C123Y, com.bytedance.gamecp.cloudgame_impl.providerv2.base.ICloudGameRuntimeProvider
    @CloudGameProviderMethodPriority(priority = UserPublishActiveness.INVALID_VALUE)
    public final void onRemove() {
        this.a = null;
    }

    public final String LJJJJZI() {
        CloudGameStartParam cloudGameStartParam = this.b;
        if (cloudGameStartParam != null) {
            return cloudGameStartParam.LIZLLL;
        }
        return null;
    }

    public final C124V LJJJLIIL() {
        return (C124V) this.c.getValue();
    }

    @Override // X.C129P
    public final void LJJIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
    }

    @Override // X.C129P
    public final void LJJJIL(String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    @Override // X.C129P
    public final void onGameClose(CloudGameCloseReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
    }

    public final void LJJJLL(CloudGameStartParam startParam, IGameCloudGameStatusListener iGameCloudGameStatusListener) {
        Intrinsics.checkNotNullParameter(startParam, "startParam");
        this.b = startParam;
        Iterator<Function0<Unit>> it = this.d.iterator();
        while (it.hasNext()) {
            it.next().invoke();
        }
        this.d.clear();
        C124V c124vLJJJLIIL = LJJJLIIL();
        c124vLJJJLIIL.getClass();
        if (iGameCloudGameStatusListener == null) {
            c124vLJJJLIIL.LIZIZ.remove("cg_outter_launch_listener");
        } else {
            c124vLJJJLIIL.LIZIZ.put("cg_outter_launch_listener", iGameCloudGameStatusListener);
        }
    }
}
