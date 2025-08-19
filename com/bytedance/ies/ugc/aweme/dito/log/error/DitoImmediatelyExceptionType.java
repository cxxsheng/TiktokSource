package com.bytedance.ies.ugc.aweme.dito.log.error;

import X.C1913590zms;
import X.InterfaceC1913570zmq;
import com.bytedance.ies.ugc.aweme.dito.log.ReportType;

/* loaded from: classes32.dex */
public abstract class DitoImmediatelyExceptionType implements InterfaceC1913570zmq {
    @Override // X.InterfaceC1913570zmq
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC1913570zmq
    public final ReportType LIZIZ() {
        return ReportType.IMMEDIATELY;
    }

    @Override // X.InterfaceC1913570zmq
    public final String getType() {
        return C1913590zms.LIZ(this);
    }
}
