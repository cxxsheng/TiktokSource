package com.bytedance.android.livesdk.player;

import X.C0ZWS;
import X.C0ZZ2;
import com.bytedance.android.livesdk.player.LivePlayerNpthCrashTagReporter;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.crash.CrashType;
import com.bytedance.crash.ICrashCallback;
import com.bytedance.crash.Npth;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlayerNpthCrashTagReporter {
    public static final HashMap<String, String> LIZ = new HashMap<>();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(521));

    public static void LIZ(LivePlayerService playerService) {
        Intrinsics.checkNotNullParameter(playerService, "playerService");
        PlayerMonitorConfig playerMonitorConfig = (PlayerMonitorConfig) playerService.getConfig(PlayerMonitorConfig.class);
        if (playerMonitorConfig != null && !playerMonitorConfig.getEnableNpthLogger()) {
            return;
        }
        C0ZZ2.LIZIZ("init npth crash tag report");
        playerService.registerPlayerEventObserver((C0ZWS) LIZIZ.getValue());
        Npth.registerCrashCallback(new ICrashCallback() { // from class: X.0ZZS
            @Override // com.bytedance.crash.ICrashCallback
            public final void onCrash(CrashType crashType, String str, Thread thread) {
                Intrinsics.checkNotNullParameter(crashType, "<unused var>");
                HashMap<String, String> map = LivePlayerNpthCrashTagReporter.LIZ;
                if (!map.isEmpty()) {
                    Npth.addTags(map);
                }
            }
        }, CrashType.ALL);
    }
}
