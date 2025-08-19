package com.bytedance.locallife.dito.log.error;

import X.C1913600zmt;
import X.InterfaceC1913580zmr;
import com.bytedance.locallife.dito.log.ReportType;

/* loaded from: classes32.dex */
public abstract class DitoImmediatelyExceptionType implements InterfaceC1913580zmr {
    @Override // X.InterfaceC1913580zmr
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1913580zmr
    public final ReportType LIZIZ() {
        return ReportType.IMMEDIATELY;
    }

    @Override // X.InterfaceC1913580zmr
    public final String getType() {
        return C1913600zmt.LIZ(this);
    }
}
