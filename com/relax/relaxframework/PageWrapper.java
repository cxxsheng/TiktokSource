package com.relax.relaxframework;

import X.C949590ai2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class PageWrapper {
    public C949590ai2 listenerMap;
    public long rawPtr = 0;

    public long getRawPtr() {
        return this.rawPtr;
    }

    public long rawRelaxPage() {
        return getRawPtr();
    }

    public void destroy() {
        C949590ai2 c949590ai2 = this.listenerMap;
        if (c949590ai2 != null) {
            Intrinsics.checkNotNull(c949590ai2);
            c949590ai2.LIZJ.invoke();
        }
    }

    public void enterBackground() {
        C949590ai2 c949590ai2 = this.listenerMap;
        if (c949590ai2 != null) {
            Intrinsics.checkNotNull(c949590ai2);
            c949590ai2.LIZIZ.invoke();
        }
    }

    public void enterForeground() {
        C949590ai2 c949590ai2 = this.listenerMap;
        if (c949590ai2 != null) {
            Intrinsics.checkNotNull(c949590ai2);
            c949590ai2.LIZ.invoke();
        }
    }

    public void setRawPtr(long j) {
        this.rawPtr = j;
    }

    public void setPagePhaseListener(C949590ai2 listenerMap) {
        Intrinsics.checkNotNullParameter(listenerMap, "listenerMap");
        this.listenerMap = listenerMap;
    }

    public PageWrapper(long j) {
        setRawPtr(j);
    }
}
