package kotlinx.serialization.encoding;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes.dex */
public interface ChunkedDecoder {
    void decodeStringChunked(Function1<? super String, Unit> function1);
}
