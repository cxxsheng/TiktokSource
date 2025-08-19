package com.bytedance.kmp.live.bean;

import X.C372970Ed2;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class EpisodeExtraInfo {
    public static final Companion Companion = new Companion();
    public final EpisodeMod LIZ;

    public static final class Companion {
        public final KSerializer<EpisodeExtraInfo> serializer() {
            return C372970Ed2.LIZ;
        }
    }

    public EpisodeExtraInfo() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EpisodeExtraInfo(episodeModel=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly", replaceWith = @ReplaceWith(expression = "", imports = {}))
    public EpisodeExtraInfo(int i, EpisodeMod episodeMod) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C372970Ed2.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = episodeMod;
        }
    }
}
