package io.github.alexzhirkevich.compottie.internal.helpers;

import X.C369170ESq;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class Marker {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    public static final class Companion {
        public final KSerializer<Marker> serializer() {
            return C369170ESq.LIZ;
        }
    }

    public Marker(int i, String str, float f, float f2) {
        if (6 != (i & 6)) {
            PluginExceptionsKt.throwMissingFieldException(i, 6, C369170ESq.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
