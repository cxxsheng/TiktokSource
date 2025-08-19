package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C369280ETb;
import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class LineJoin {
    public static final Companion Companion = new Companion();
    public static final byte LIZIZ = 1;
    public static final byte LIZJ = 2;
    public static final byte LIZLLL = 3;
    public final byte LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public static final class Companion {
        public final KSerializer<LineJoin> serializer() {
            return C369280ETb.LIZ;
        }
    }

    public final String toString() {
        byte b = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LineJoin(type=");
        sb.append((int) b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        byte b = this.LIZ;
        if (!(obj instanceof LineJoin) || b != ((LineJoin) obj).LIZ) {
            return false;
        }
        return true;
    }
}
