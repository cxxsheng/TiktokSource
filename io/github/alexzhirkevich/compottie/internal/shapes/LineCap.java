package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C369270ETa;
import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class LineCap {
    public static final Companion Companion = new Companion();
    public static final byte LIZIZ = 1;
    public static final byte LIZJ = 2;
    public static final byte LIZLLL = 3;
    public final byte LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public static final class Companion {
        public final KSerializer<LineCap> serializer() {
            return C369270ETa.LIZ;
        }
    }

    public final String toString() {
        byte b = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LineCap(type=");
        sb.append((int) b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        byte b = this.LIZ;
        if (!(obj instanceof LineCap) || b != ((LineCap) obj).LIZ) {
            return false;
        }
        return true;
    }
}
