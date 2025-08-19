package com.bytedance.kmp.live.bean.live_tab.skylight;

import X.C373890EeW;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class LiveTabComponent {
    public static final Companion Companion = new Companion();
    public static final int LIZJ = 1;
    public static final int LIZLLL = 2;
    public static final int LJ = 3;
    public static final int LJFF = 4;
    public static final int LJI = 5;
    public static final int LJII = 6;
    public final int LIZ;
    public final LiveTabComponentData LIZIZ;

    public static final class Companion {
        public final KSerializer<LiveTabComponent> serializer() {
            return C373890EeW.LIZ;
        }
    }

    public LiveTabComponent() {
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public LiveTabComponent(int i, int i2, LiveTabComponentData liveTabComponentData) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C373890EeW.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0;
        } else {
            this.LIZ = i2;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = liveTabComponentData;
        }
    }
}
