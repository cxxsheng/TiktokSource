package io.github.alexzhirkevich.compottie.internal.assets;

import X.C0ETK;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.assets.LottieFontSpec;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class FontOrigin {
    public static final Companion Companion = new Companion();
    public static final byte LIZIZ = 1;
    public static final byte LIZJ = 2;
    public static final byte LIZLLL = 3;
    public final byte LIZ;

    public final int hashCode() {
        return this.LIZ;
    }

    public static final class Companion {
        public final KSerializer<FontOrigin> serializer() {
            return C0ETK.LIZ;
        }
    }

    public final String toString() {
        byte b = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FontOrigin(type=");
        sb.append((int) b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        byte b = this.LIZ;
        if (!(obj instanceof FontOrigin) || b != ((FontOrigin) obj).LIZ) {
            return false;
        }
        return true;
    }

    public static final LottieFontSpec.FontOrigin LIZ(byte b) {
        if (b == 0) {
            return LottieFontSpec.FontOrigin.Local;
        }
        if (b == LIZIZ) {
            return LottieFontSpec.FontOrigin.CssUrl;
        }
        if (b == LIZJ) {
            return LottieFontSpec.FontOrigin.ScriptUrl;
        }
        if (b == LIZLLL) {
            return LottieFontSpec.FontOrigin.FontUrl;
        }
        return LottieFontSpec.FontOrigin.Unknown;
    }
}
