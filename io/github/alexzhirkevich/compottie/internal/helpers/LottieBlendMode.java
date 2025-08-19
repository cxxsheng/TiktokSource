package io.github.alexzhirkevich.compottie.internal.helpers;

import X.C369380ETl;
import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class LottieBlendMode {
    public static final Companion Companion = new Companion();
    public static final byte LIZIZ = 1;
    public static final byte LIZJ = 2;
    public static final byte LIZLLL = 3;
    public static final byte LJ = 4;
    public static final byte LJFF = 5;
    public static final byte LJI = 6;
    public static final byte LJII = 7;
    public static final byte LJIIIIZZ = 8;
    public static final byte LJIIIZ = 9;
    public static final byte LJIIJ = 10;
    public static final byte LJIIJJI = 11;
    public static final byte LJIIL = 12;
    public static final byte LJIILIIL = 13;
    public static final byte LJIILJJIL = 14;
    public static final byte LJIILL = 15;
    public final byte LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public static final class Companion {
        public final KSerializer<LottieBlendMode> serializer() {
            return C369380ETl.LIZ;
        }
    }

    public final String toString() {
        byte b = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LottieBlendMode(type=");
        sb.append((int) b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        byte b = this.LIZ;
        if (!(obj instanceof LottieBlendMode) || b != ((LottieBlendMode) obj).LIZ) {
            return false;
        }
        return true;
    }
}
