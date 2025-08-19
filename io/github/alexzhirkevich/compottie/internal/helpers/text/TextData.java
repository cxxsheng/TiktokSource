package io.github.alexzhirkevich.compottie.internal.helpers.text;

import X.C369610EUi;
import X.C369670EUo;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedTextDocument;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes54.dex */
public final class TextData {
    public static final Companion Companion = new Companion();
    public static final KSerializer<Object>[] LIZLLL = {new ArrayListSerializer(C369670EUo.LIZ), null, null};
    public final List<TextRange> LIZ;
    public final AnimatedTextDocument LIZIZ;
    public final TextAlignment LIZJ;

    public static final class Companion {
        public final KSerializer<TextData> serializer() {
            return C369610EUi.LIZ;
        }
    }

    public TextData(List<TextRange> ranges, AnimatedTextDocument document, TextAlignment alignment) {
        Intrinsics.checkNotNullParameter(ranges, "ranges");
        Intrinsics.checkNotNullParameter(document, "document");
        Intrinsics.checkNotNullParameter(alignment, "alignment");
        this.LIZ = ranges;
        this.LIZIZ = document;
        this.LIZJ = alignment;
    }

    public TextData(int i, List list, AnimatedTextDocument animatedTextDocument, TextAlignment textAlignment) {
        if (7 != (i & 7)) {
            PluginExceptionsKt.throwMissingFieldException(i, 7, C369610EUi.LIZIZ);
        }
        this.LIZ = list;
        this.LIZIZ = animatedTextDocument;
        this.LIZJ = textAlignment;
    }
}
