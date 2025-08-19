package com.lynx.tasm;

import X.C947650aeu;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.provider.LynxProviderRegistry;
import com.lynx.tasm.provider.LynxResourceProvider;
import java.util.Map;

/* loaded from: classes46.dex */
public class LynxContextInitiator {
    private boolean checkEnableGenericResourceFetcher(LynxBooleanOption lynxBooleanOption) {
        if (lynxBooleanOption == LynxBooleanOption.UNSET) {
            return LynxEnv.inst().enableGenericResourceFetcher();
        }
        if (lynxBooleanOption == LynxBooleanOption.TRUE) {
            return true;
        }
        return false;
    }

    public void initLynxContext(LynxContext lynxContext, C947650aeu c947650aeu) {
        lynxContext.setEnableAutoConcurrency(false);
        LynxProviderRegistry lynxProviderRegistry = new LynxProviderRegistry();
        for (Map.Entry<String, LynxResourceProvider> entry : LynxEnv.inst().getResourceProvider().entrySet()) {
            lynxProviderRegistry.addLynxResourceProvider(entry.getKey(), entry.getValue());
        }
        lynxContext.setProviderRegistry(lynxProviderRegistry);
    }
}
