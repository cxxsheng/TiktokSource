package com.ss.android.ugc.aweme.memory;

import X.C1262350iqU;
import X.InterfaceC1262360iqV;
import com.ss.android.ugc.aweme.interfaces.IMemoryMonitor;

/* loaded from: classes21.dex */
public final class MemoryMonitorImpl implements IMemoryMonitor {
    public static volatile MemoryMonitorImpl LIZIZ;
    public final C1262350iqU LIZ = C1262350iqU.LIZIZ();

    public static MemoryMonitorImpl LIZ() {
        if (LIZIZ == null) {
            synchronized (MemoryMonitorImpl.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MemoryMonitorImpl();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IMemoryMonitor
    public final IMemoryMonitor.Type start(String str) {
        return this.LIZ.LIZLLL(str);
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IMemoryMonitor
    public final void stop(IMemoryMonitor.Type type) {
        this.LIZ.LJ(type);
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IMemoryMonitor
    public final IMemoryMonitor.Type startForce(String str, IMemoryMonitor.Type type) {
        C1262350iqU c1262350iqU = this.LIZ;
        if (type == null) {
            c1262350iqU.getClass();
        } else {
            InterfaceC1262360iqV interfaceC1262360iqV = c1262350iqU.LIZ.get(type);
            if (interfaceC1262360iqV != null) {
                interfaceC1262360iqV.start(str);
                return type;
            }
        }
        return null;
    }
}
