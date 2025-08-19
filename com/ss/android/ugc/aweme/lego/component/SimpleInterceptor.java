package com.ss.android.ugc.aweme.lego.component;

import com.ss.android.ugc.aweme.lego.LegoComponent;
import com.ss.android.ugc.aweme.lego.common.LegoInterceptor;
import com.ss.android.ugc.aweme.lego.component.MetricsLogger;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SimpleInterceptor implements LegoInterceptor {
    public final MetricsLogger<LegoResult> logger;

    @Override // com.ss.android.ugc.aweme.lego.common.LegoInterceptor
    public void error(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
    }

    public final MetricsLogger<LegoResult> getLogger() {
        return this.logger;
    }

    public SimpleInterceptor(MetricsLogger<LegoResult> metricsLogger) {
        this.logger = metricsLogger;
    }

    @Override // com.ss.android.ugc.aweme.lego.common.LegoInterceptor
    public void begin(LegoComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        MetricsLogger<LegoResult> metricsLogger = this.logger;
        if (metricsLogger != null) {
            MetricsLogger.DefaultImpls.start$default(metricsLogger, null, 1, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.lego.common.LegoInterceptor
    public void end(LegoComponent component) {
        Intrinsics.checkNotNullParameter(component, "component");
        MetricsLogger<LegoResult> metricsLogger = this.logger;
        if (metricsLogger != null) {
            MetricsLogger.DefaultImpls.end$default(metricsLogger, null, 1, null);
        }
    }
}
