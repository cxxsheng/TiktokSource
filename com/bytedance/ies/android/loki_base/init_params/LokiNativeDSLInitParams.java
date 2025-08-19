package com.bytedance.ies.android.loki_base.init_params;

import X.C1565490qjQ;
import X.C1574080qxH;
import com.bytedance.ies.android.loki_api.component.config.LokiNativeDSLComponentConfig;
import com.bytedance.ies.android.loki_api.host.IHostResourceLoadDepend;
import com.bytedance.ies.android.loki_base.LokiComponentContextHolder;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes26.dex */
public final class LokiNativeDSLInitParams {
    public C1565490qjQ LIZ;
    public boolean LIZIZ;
    public final LokiComponentContextHolder LIZJ;
    public final String LIZLLL;
    public final IHostResourceLoadDepend LJ;
    public final LokiNativeDSLComponentConfig LJFF;

    public final Object[] LIZ() {
        return new Object[]{this.LIZJ, this.LIZLLL, this.LJ, this.LJFF};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LokiNativeDSLInitParams) {
            return CheckNpe.checkEqual(((LokiNativeDSLInitParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LokiNativeDSLInitParams:%s,%s,%s,%s", LIZ());
    }

    public final LokiComponentContextHolder getContextHolder() {
        return this.LIZJ;
    }

    public final IHostResourceLoadDepend getHostResourceLoadDepend() {
        return this.LJ;
    }

    public final LokiNativeDSLComponentConfig getNativeDslComponentConfig() {
        return this.LJFF;
    }

    public final String getTemplateUrl() {
        return this.LIZLLL;
    }

    public LokiNativeDSLInitParams(LokiComponentContextHolder lokiComponentContextHolder, String str, IHostResourceLoadDepend iHostResourceLoadDepend) {
        LokiNativeDSLComponentConfig lokiNativeDSLComponentConfig;
        C1574080qxH c1574080qxHLJIIJJI = lokiComponentContextHolder.LJ.LJIIJJI();
        if (c1574080qxHLJIIJJI != null) {
            lokiNativeDSLComponentConfig = c1574080qxHLJIIJJI.LJFF;
        } else {
            lokiNativeDSLComponentConfig = null;
        }
        this.LIZJ = lokiComponentContextHolder;
        this.LIZLLL = str;
        this.LJ = iHostResourceLoadDepend;
        this.LJFF = lokiNativeDSLComponentConfig;
    }
}
