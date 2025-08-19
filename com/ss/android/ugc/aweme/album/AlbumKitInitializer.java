package com.ss.android.ugc.aweme.album;

import X.C0I35;
import X.C0M9X;
import X.C568030M9m;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class AlbumKitInitializer {
    public static final AlbumKitInitializer LIZ = new AlbumKitInitializer();
    public static volatile boolean LIZIZ;

    @JvmStatic
    public static final void LIZ() {
        if (LIZIZ) {
            return;
        }
        synchronized (LIZ) {
            if (LIZIZ) {
                return;
            }
            LIZIZ = true;
            AlbumKitInitializer$initAlbumKit$1$1 applicationProvider = AlbumKitInitializer$initAlbumKit$1$1.INSTANCE;
            Intrinsics.checkNotNullParameter(applicationProvider, "applicationProvider");
            C0M9X.LIZ = applicationProvider;
            AFLambdaS335S0000000_37 config = AFLambdaS335S0000000_37.get$arr$(423);
            Intrinsics.checkNotNullParameter(config, "config");
            C0M9X.LIZJ = (C568030M9m) config.invoke();
            AFLambdaS335S0000000_37 loggerProvider = AFLambdaS335S0000000_37.get$arr$(424);
            Intrinsics.checkNotNullParameter(loggerProvider, "loggerProvider");
            C0M9X.LIZIZ = (C0I35) loggerProvider.invoke();
        }
    }
}
