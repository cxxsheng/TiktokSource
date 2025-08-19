package com.bytedance.kmp.live.livedriver;

import X.C0EL1;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class SceneIdConfig {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SceneIdConfig)) {
            return false;
        }
        SceneIdConfig sceneIdConfig = (SceneIdConfig) obj;
        return Intrinsics.areEqual(this.LIZ, sceneIdConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, sceneIdConfig.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public static final class Companion {
        public final KSerializer<SceneIdConfig> serializer() {
            return C0EL1.LIZ;
        }
    }

    public SceneIdConfig() {
        this.LIZ = null;
        this.LIZIZ = null;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneIdConfig(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", style=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public SceneIdConfig(int i, Integer num, String str) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C0EL1.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = num;
        }
    }
}
