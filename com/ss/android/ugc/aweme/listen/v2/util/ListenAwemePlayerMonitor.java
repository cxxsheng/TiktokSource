package com.ss.android.ugc.aweme.listen.v2.util;

import X.C783850UiC;
import X.C870170Xy8;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ListenAwemePlayerMonitor {
    public static C783850UiC LIZ;
    public static WeakReference<ListenAwemeNewPlayer> LIZIZ;
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS319S0000000_21.get$arr$(386));

    public static void LIZ(ListenAwemeNewPlayer player) {
        ListenAwemeNewPlayer listenAwemeNewPlayer;
        Intrinsics.checkNotNullParameter(player, "player");
        WeakReference<ListenAwemeNewPlayer> weakReference = LIZIZ;
        if (weakReference != null) {
            listenAwemeNewPlayer = weakReference.get();
        } else {
            listenAwemeNewPlayer = null;
        }
        if (!Intrinsics.areEqual(listenAwemeNewPlayer, player)) {
            return;
        }
        player.LJIIJ((C870170Xy8) LIZJ.getValue());
        LIZIZ = null;
        LIZ = null;
    }

    public static void LIZIZ(ListenAwemeNewPlayer player) {
        ListenAwemeNewPlayer listenAwemeNewPlayer;
        ListenAwemeNewPlayer listenAwemeNewPlayer2;
        Intrinsics.checkNotNullParameter(player, "player");
        WeakReference<ListenAwemeNewPlayer> weakReference = LIZIZ;
        if (weakReference != null) {
            listenAwemeNewPlayer = weakReference.get();
        } else {
            listenAwemeNewPlayer = null;
        }
        if (Intrinsics.areEqual(listenAwemeNewPlayer, player)) {
            return;
        }
        LIZ = null;
        WeakReference<ListenAwemeNewPlayer> weakReference2 = LIZIZ;
        if (weakReference2 != null && (listenAwemeNewPlayer2 = weakReference2.get()) != null) {
            listenAwemeNewPlayer2.LJIIJ((C870170Xy8) LIZJ.getValue());
        }
        LIZIZ = new WeakReference<>(player);
        player.LIZ((C870170Xy8) LIZJ.getValue());
    }
}
