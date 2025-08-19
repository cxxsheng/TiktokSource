package io.github.alexzhirkevich.compottie.internal.helpers;

import X.C0ETZ;
import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class GradientType {
    public static final Companion Companion = new Companion();
    public static final byte LIZIZ = 1;
    public final byte LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public static final class Companion {
        public final KSerializer<GradientType> serializer() {
            return C0ETZ.LIZ;
        }
    }

    public final String toString() {
        byte b = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GradientType(type=");
        sb.append((int) b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        byte b = this.LIZ;
        if (!(obj instanceof GradientType) || b != ((GradientType) obj).LIZ) {
            return false;
        }
        return true;
    }
}
