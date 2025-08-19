package com.ss.android.ugc.aweme.mute.mutebusiness.manager;

import X.C0H3C;
import X.C0HU0;
import X.InterfaceC2249851Cuy;
import com.ss.android.ugc.aweme.mute.mutebusiness.manager.MuteVolumeObserverManager;
import com.ss.android.ugc.aweme.mute.mutebusiness.utils.VolumeChangeObserver;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class MuteVolumeObserverManager implements InterfaceC2249851Cuy {
    public static final MuteVolumeObserverManager a = new MuteVolumeObserverManager();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(233));
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(232));

    public static VolumeChangeObserver LIZLLL() {
        return (VolumeChangeObserver) b.getValue();
    }

    public static Integer LIZJ() {
        VolumeChangeObserver volumeChangeObserverLIZLLL = LIZLLL();
        if (volumeChangeObserverLIZLLL != null) {
            return Integer.valueOf(volumeChangeObserverLIZLLL.LIZIZ());
        }
        return null;
    }

    @Override // X.InterfaceC2249851Cuy
    public final void LIZ(int i) {
        VolumeChangeObserver volumeChangeObserverLIZLLL;
        if (C0HU0.LIZ && (volumeChangeObserverLIZLLL = LIZLLL()) != null) {
            int iLIZIZ = volumeChangeObserverLIZLLL.LIZIZ();
            C0H3C c0h3c = volumeChangeObserverLIZLLL.LIZIZ;
            if (c0h3c != null) {
                c0h3c.LIZ(iLIZIZ);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0H3F] */
    public static void LIZIZ(C0H3C... listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        for (C0H3C c0h3c : listener) {
            Lazy lazy = c;
            if (!((List) lazy.getValue()).contains(c0h3c)) {
                ((List) lazy.getValue()).add(c0h3c);
            }
        }
        VolumeChangeObserver volumeChangeObserverLIZLLL = LIZLLL();
        if (volumeChangeObserverLIZLLL != 0) {
            volumeChangeObserverLIZLLL.LIZJ(new C0H3C() { // from class: X.0H3F
                @Override // X.C0H3C
                public final void LIZ(int i) {
                    MuteVolumeObserverManager muteVolumeObserverManager = MuteVolumeObserverManager.a;
                    Iterator it = ((List) MuteVolumeObserverManager.c.getValue()).iterator();
                    while (it.hasNext()) {
                        ((C0H3C) it.next()).LIZ(i);
                    }
                }
            });
        }
    }
}
