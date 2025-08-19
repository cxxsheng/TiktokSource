package kotlinx.serialization.json.internal;

import java.util.Iterator;
import kotlin.KotlinNothingValueException;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.DeserializationStrategy;
import kotlinx.serialization.json.DecodeSequenceMode;
import kotlinx.serialization.json.Json;

/* loaded from: classes17.dex */
public final class JsonIteratorKt {

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[DecodeSequenceMode.values().length];
            try {
                iArr[DecodeSequenceMode.WHITESPACE_SEPARATED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[DecodeSequenceMode.ARRAY_WRAPPED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[DecodeSequenceMode.AUTO_DETECT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final boolean tryConsumeStartArray(AbstractJsonLexer abstractJsonLexer) {
        if (abstractJsonLexer.peekNextToken() == 8) {
            abstractJsonLexer.consumeNextToken((byte) 8);
            return true;
        }
        return false;
    }

    public static final DecodeSequenceMode determineFormat(AbstractJsonLexer abstractJsonLexer, DecodeSequenceMode decodeSequenceMode) {
        int i = WhenMappings.$EnumSwitchMapping$0[decodeSequenceMode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    if (tryConsumeStartArray(abstractJsonLexer)) {
                        return DecodeSequenceMode.ARRAY_WRAPPED;
                    }
                    return DecodeSequenceMode.WHITESPACE_SEPARATED;
                }
                throw new NoWhenBranchMatchedException();
            }
            if (tryConsumeStartArray(abstractJsonLexer)) {
                return DecodeSequenceMode.ARRAY_WRAPPED;
            }
            AbstractJsonLexer.fail$kotlinx_serialization_json$default(abstractJsonLexer, (byte) 8, false, 2, null);
            throw new KotlinNothingValueException();
        }
        return DecodeSequenceMode.WHITESPACE_SEPARATED;
    }

    public static final <T> Iterator<T> JsonIterator(DecodeSequenceMode mode, Json json, ReaderJsonLexer lexer, DeserializationStrategy<? extends T> deserializer) {
        Intrinsics.checkNotNullParameter(mode, "mode");
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(deserializer, "deserializer");
        int i = WhenMappings.$EnumSwitchMapping$0[determineFormat(lexer, mode).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                "AbstractJsonLexer.determineFormat must be called beforehand.".toString();
                throw new IllegalStateException("AbstractJsonLexer.determineFormat must be called beforehand.");
            }
            return new JsonIteratorArrayWrapped(json, lexer, deserializer);
        }
        return new JsonIteratorWsSeparated(json, lexer, deserializer);
    }
}
