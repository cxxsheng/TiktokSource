package com.minigame.merge.miniapp.livecast;

import X.C488370Iym;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniGameLiveCastController {
    public static final MiniGameLiveCastController LIZ = new MiniGameLiveCastController();
    public static final ConcurrentHashMap<String, MiniGameLiveCastWrapper> LIZIZ = new ConcurrentHashMap<>();
    public static final List<C488370Iym> LIZJ = new ArrayList();
    public static String LIZLLL = "0";
    public static final List<String> LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"command_live_cast_start", "command_live_cast_stop", "command_live_cast_set_fps", "command_update_live_cast_surface", "command_live_cast_update_message", "command_live_cast_audience_message", "command_live_cast_camera_capture_switch"});

    public static final class UnsupportedOsVersionException extends IllegalStateException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnsupportedOsVersionException(String s) {
            super(s);
            Intrinsics.checkNotNullParameter(s, "s");
        }
    }
}
