package io.github.alexzhirkevich.compottie.internal.helpers.text;

import X.C369670EUo;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TextRange {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final TextStyle LIZIZ;

    public static final class Companion {
        public final KSerializer<TextRange> serializer() {
            return C369670EUo.LIZ;
        }
    }

    public TextRange() {
        this(null, null);
    }

    public TextRange(String str, TextStyle textStyle) {
        this.LIZ = str;
        this.LIZIZ = textStyle;
    }

    public TextRange(int i, String str, TextStyle textStyle) {
        if (0 != 0) {
            PluginExceptionsKt.throwMissingFieldException(i, 0, C369670EUo.LIZIZ);
        }
        if ((i & 1) == 0) {
            this.LIZ = null;
        } else {
            this.LIZ = str;
        }
        if ((i & 2) == 0) {
            this.LIZIZ = null;
        } else {
            this.LIZIZ = textStyle;
        }
    }
}
