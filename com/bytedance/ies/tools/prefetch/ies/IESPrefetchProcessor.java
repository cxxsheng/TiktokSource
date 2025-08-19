package com.bytedance.ies.tools.prefetch.ies;

import X.C02LB;
import X.InterfaceC1161400gDf;
import com.bytedance.ies.tools.prefetch.BaseEnvConfigurator;
import com.bytedance.ies.tools.prefetch.BasePrefetchProcessor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class IESPrefetchProcessor extends BasePrefetchProcessor {
    public static IESPrefetchProcessor LIZ;

    public static final class EnvConfigurator extends BaseEnvConfigurator<IESPrefetchProcessor> {
        public EnvConfigurator(String str) {
            super(str);
        }

        @Override // com.bytedance.ies.tools.prefetch.BaseEnvConfigurator
        public final BasePrefetchProcessor create(String str, InterfaceC1161400gDf interfaceC1161400gDf, C02LB c02lb) {
            IESPrefetchProcessor iESPrefetchProcessor = new IESPrefetchProcessor(str, interfaceC1161400gDf, c02lb);
            if (Intrinsics.areEqual(iESPrefetchProcessor.getBusiness(), "default_business")) {
                IESPrefetchProcessor.LIZ = iESPrefetchProcessor;
            }
            return iESPrefetchProcessor;
        }
    }

    public IESPrefetchProcessor(String str, InterfaceC1161400gDf interfaceC1161400gDf, C02LB c02lb) {
        super(str, interfaceC1161400gDf, c02lb);
    }
}
