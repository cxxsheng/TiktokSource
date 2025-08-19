package com.ss.android.ugc.aweme.player.plugin.event;

import X.C2195101Aor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class AudioEventContext {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(758));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(516));

    public final C2195101Aor LIZIZ() {
        return (C2195101Aor) this.LIZIZ.getValue();
    }

    public final GlobalInfo LIZJ() {
        return (GlobalInfo) this.LIZ.getValue();
    }

    public final void LIZ(Map<String, String> eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        LIZJ().LIZIZ.putAll(eventData);
    }

    public final void LIZLLL(Map<String, String> eventData) {
        Intrinsics.checkNotNullParameter(eventData, "eventData");
        LIZJ().LIZIZ.clear();
        LIZJ().LIZIZ.putAll(eventData);
        String str = LIZJ().LIZIZ.get("is_progress_bar_move");
        if (str != null && Boolean.parseBoolean(str)) {
            LIZIZ().LJ = true;
        }
        String str2 = LIZJ().LIZIZ.get("is_lyrics_move");
        if (str2 != null && Boolean.parseBoolean(str2)) {
            LIZIZ().LJII = true;
        }
    }
}
