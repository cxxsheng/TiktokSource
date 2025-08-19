package com.ss.android.ugc.aweme.service;

import X.C856570XcC;
import X.InterfaceC856580XcD;
import com.ss.android.ugc.aweme.popview.IPopViewService;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PopViewService implements IPopViewService {
    public static volatile PopViewService LIZIZ;
    public final CopyOnWriteArrayList<InterfaceC856580XcD> LIZ = new CopyOnWriteArrayList<>();

    public static PopViewService LIZJ() {
        if (LIZIZ == null) {
            synchronized (PopViewService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PopViewService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.popview.IPopViewService
    public final List<InterfaceC856580XcD> LIZ() {
        return this.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.popview.IPopViewService
    public final void LIZIZ(C856570XcC listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.LIZ.contains(listener)) {
            this.LIZ.add(listener);
        }
    }
}
