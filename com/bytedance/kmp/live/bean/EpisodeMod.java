package com.bytedance.kmp.live.bean;

import X.C372960Ed1;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EpisodeMod {
    public static final Companion Companion = new Companion();
    public final int LIZ;

    public static final class Companion {
        public final KSerializer<EpisodeMod> serializer() {
            return C372960Ed1.LIZ;
        }
    }

    public EpisodeMod() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EpisodeMod(episodeStage=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public EpisodeMod(int i, int i2) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372960Ed1.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = 0;
        } else {
            this.LIZ = i2;
        }
    }
}
