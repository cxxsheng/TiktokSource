package io.github.alexzhirkevich.compottie.internal.helpers;

import X.C0EUQ;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;

@Serializable
/* loaded from: classes54.dex */
public final class MaskMode {
    public static final Companion Companion = new Companion();
    public static final String LIZIZ = "n";
    public static final String LIZJ = "a";
    public static final String LIZLLL = "s";
    public static final String LJ = "i";
    public static final String LJFF = "l";
    public static final String LJI = "d";
    public static final String LJII = "f";
    public final String LIZ;

    public static final class Companion {
        public final KSerializer<MaskMode> serializer() {
            return C0EUQ.LIZ;
        }
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        String str = this.LIZ;
        if (Intrinsics.areEqual(str, LIZIZ)) {
            return "None";
        }
        if (Intrinsics.areEqual(str, LIZJ)) {
            return "Add";
        }
        if (Intrinsics.areEqual(str, LIZLLL)) {
            return "Subtract";
        }
        if (Intrinsics.areEqual(str, LJ)) {
            return "Intersect";
        }
        if (Intrinsics.areEqual(str, LJFF)) {
            return "Lighten";
        }
        if (Intrinsics.areEqual(str, LJI)) {
            return "Darken";
        }
        if (Intrinsics.areEqual(str, LJII)) {
            return "Difference";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unknown (");
        sb.append(str);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        String str = this.LIZ;
        if (!(obj instanceof MaskMode) || !Intrinsics.areEqual(str, ((MaskMode) obj).LIZ)) {
            return false;
        }
        return true;
    }
}
