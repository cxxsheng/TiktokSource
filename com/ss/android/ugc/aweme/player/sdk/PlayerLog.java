package com.ss.android.ugc.aweme.player.sdk;

import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes36.dex */
public class PlayerLog {
    public static boolean LIZ;
    public static PlayerLogCallback LIZIZ = (PlayerLogCallback) InjectedConfigManager.getConfig(PlayerLogCallback.class, PlayerLogCallback.DEF);

    public interface PlayerLogCallback {
        public static final PlayerLogCallback DEF = new PlayerLogCallback() { // from class: com.ss.android.ugc.aweme.player.sdk.PlayerLog.PlayerLogCallback.1
            @Override // com.ss.android.ugc.aweme.player.sdk.PlayerLog.PlayerLogCallback
            public final /* synthetic */ void ensureNotReachHere(Throwable th, String str) {
                CC.$default$ensureNotReachHere(this, th, str);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.PlayerLog.PlayerLogCallback
            public final /* synthetic */ void onLog(String str, String str2) {
                CC.$default$onLog(this, str, str2);
            }
        };

        /* renamed from: com.ss.android.ugc.aweme.player.sdk.PlayerLog$PlayerLogCallback$-CC, reason: invalid class name */
        public final /* synthetic */ class CC {
            public static void $default$ensureNotReachHere(PlayerLogCallback playerLogCallback, Throwable th, String str) {
            }

            public static void $default$onLog(PlayerLogCallback playerLogCallback, String str, String str2) {
            }
        }

        void ensureNotReachHere(Throwable th, String str);

        void onLog(String str, String str2);
    }

    public static void LIZ(String str) {
        PlayerLogCallback playerLogCallback = LIZIZ;
        if (playerLogCallback != null) {
            playerLogCallback.onLog("PlayerLog", str);
        }
    }

    public static void LIZJ(String str) {
        PlayerLogCallback playerLogCallback = LIZIZ;
        if (playerLogCallback != null) {
            playerLogCallback.onLog("PlayerLog", str);
        }
    }

    public static void ensureNotReachHere(Throwable th, String str) {
        PlayerLogCallback playerLogCallback = LIZIZ;
        if (playerLogCallback != null) {
            playerLogCallback.ensureNotReachHere(th, str);
        }
    }

    public static void LIZIZ(String str, String str2) {
        if (LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            LIZ(StringBuilderCache.release(sb));
        }
    }

    public static void LIZLLL(String str, String str2) {
        if (LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(", ");
            sb.append(str2);
            LIZJ(StringBuilderCache.release(sb));
        }
    }

    public static void LJ(String str, String str2, Throwable th) {
        if (LIZ) {
            if (th != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(", ");
                sb.append(str2);
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                sb.append(Log.getStackTraceString(th));
                LIZJ(StringBuilderCache.release(sb));
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append(", ");
            sb2.append(str2);
            LIZJ(StringBuilderCache.release(sb2));
        }
    }
}
