package com.bytedance.android.livesdk.performance.aapleasure;

import X.C1164704aI;
import X.C282210Av2;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS886S0100000_2;

/* loaded from: classes23.dex */
public final class AtomicAbilityHolder$injectAbility$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C282210Av2 a;
    public final /* synthetic */ Map<String, Object> b;

    public AtomicAbilityHolder$injectAbility$1(C282210Av2 c282210Av2, Map<String, ? extends Object> map) {
        this.a = c282210Av2;
        this.b = map;
    }

    @Override // java.lang.Runnable
    public final void run() {
        LiveData factor$default;
        IStrategyService iStrategyService = (IStrategyService) ServiceManager.getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, this.a.LIZ, this.b, false, false, 12, null)) != null) {
            factor$default.observeForever(new C1164704aI(new ALambdaS886S0100000_2(this.a, 146)));
        }
    }
}
