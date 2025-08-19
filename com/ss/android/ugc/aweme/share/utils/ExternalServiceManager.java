package com.ss.android.ugc.aweme.share.utils;

import X.C20707215tj;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.services.IExternalService;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes38.dex */
public final class ExternalServiceManager {
    public static final /* synthetic */ int LIZ = 0;

    public static final class Companion {
        public static IExternalService LIZ() {
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
            if (iExternalService == null) {
                IExternalService.Companion.loadPlugin();
            }
            return iExternalService;
        }

        public static void LIZIZ(C20707215tj c20707215tj) {
            IExternalService.Companion.loadPlugin().then(new ALambdaS926S0100000_42(c20707215tj, 483)).onFailure(new ALambdaS926S0100000_42(c20707215tj, 484));
        }
    }
}
