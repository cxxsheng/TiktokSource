package com.bytedance.android.livesdk.utils.ab;

import X.C1133504Os;
import android.os.Build;
import com.bytedance.android.livesdk.config.LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class PlayerTextureRenderConfigHelper {
    public static final PlayerTextureRenderConfigHelper INSTANCE = new PlayerTextureRenderConfigHelper();

    @JvmStatic
    public static final boolean canDisableInnerNormal() {
        INSTANCE.getClass();
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        return LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG.INSTANCE.getValue().LJI;
    }

    @JvmStatic
    public static final boolean canDisableInnerPrePull() {
        INSTANCE.getClass();
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        return LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG.INSTANCE.getValue().LJII;
    }

    public final boolean canDisableInShared() {
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        return LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG.INSTANCE.getValue().LJIIIZ;
    }

    @JvmStatic
    public static final boolean canDisableByRoom(boolean z, LiveMode liveMode) {
        Intrinsics.checkNotNullParameter(liveMode, "liveMode");
        INSTANCE.getClass();
        if (Build.VERSION.SDK_INT < 24) {
            return false;
        }
        if (z) {
            return LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG.INSTANCE.getValue().LIZJ;
        }
        int i = C1133504Os.LIZ[liveMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG.INSTANCE.getValue().LJFF;
                    }
                    return LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG.INSTANCE.getValue().LJ;
                }
                return LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG.INSTANCE.getValue().LIZLLL;
            }
            return LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG.INSTANCE.getValue().LIZ;
        }
        return LIVE_PLAYER_DISABLE_TEXTURE_RENDER_CONFIG.INSTANCE.getValue().LIZIZ;
    }
}
