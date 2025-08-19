package kotlinx.serialization.json.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.UStringsKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.AbstractDecoder;
import kotlinx.serialization.json.Json;
import kotlinx.serialization.modules.SerializersModule;

/* loaded from: classes17.dex */
public final class JsonDecoderForUnsignedTypes extends AbstractDecoder {
    public final AbstractJsonLexer lexer;
    public final SerializersModule serializersModule;

    @Override // kotlinx.serialization.encoding.Decoder, kotlinx.serialization.encoding.CompositeDecoder
    public SerializersModule getSerializersModule() {
        return this.serializersModule;
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public byte decodeByte() {
        AbstractJsonLexer abstractJsonLexer = this.lexer;
        String strConsumeStringLenient = abstractJsonLexer.consumeStringLenient();
        try {
            return UStringsKt.toUByte(strConsumeStringLenient);
        } catch (IllegalArgumentException unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to parse type '");
            sb.append("UByte");
            sb.append("' for input '");
            sb.append(strConsumeStringLenient);
            sb.append('\'');
            AbstractJsonLexer.fail$default(abstractJsonLexer, StringBuilderCache.release(sb), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public int decodeInt() {
        AbstractJsonLexer abstractJsonLexer = this.lexer;
        String strConsumeStringLenient = abstractJsonLexer.consumeStringLenient();
        try {
            return UStringsKt.toUInt(strConsumeStringLenient);
        } catch (IllegalArgumentException unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to parse type '");
            sb.append("UInt");
            sb.append("' for input '");
            sb.append(strConsumeStringLenient);
            sb.append('\'');
            AbstractJsonLexer.fail$default(abstractJsonLexer, StringBuilderCache.release(sb), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public long decodeLong() {
        AbstractJsonLexer abstractJsonLexer = this.lexer;
        String strConsumeStringLenient = abstractJsonLexer.consumeStringLenient();
        try {
            return UStringsKt.toULong(strConsumeStringLenient);
        } catch (IllegalArgumentException unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to parse type '");
            sb.append("ULong");
            sb.append("' for input '");
            sb.append(strConsumeStringLenient);
            sb.append('\'');
            AbstractJsonLexer.fail$default(abstractJsonLexer, StringBuilderCache.release(sb), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.AbstractDecoder, kotlinx.serialization.encoding.Decoder
    public short decodeShort() {
        AbstractJsonLexer abstractJsonLexer = this.lexer;
        String strConsumeStringLenient = abstractJsonLexer.consumeStringLenient();
        try {
            return UStringsKt.toUShort(strConsumeStringLenient);
        } catch (IllegalArgumentException unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Failed to parse type '");
            sb.append("UShort");
            sb.append("' for input '");
            sb.append(strConsumeStringLenient);
            sb.append('\'');
            AbstractJsonLexer.fail$default(abstractJsonLexer, StringBuilderCache.release(sb), 0, null, 6, null);
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.serialization.encoding.CompositeDecoder
    public int decodeElementIndex(SerialDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        "unsupported".toString();
        throw new IllegalStateException("unsupported");
    }

    public JsonDecoderForUnsignedTypes(AbstractJsonLexer lexer, Json json) {
        Intrinsics.checkNotNullParameter(lexer, "lexer");
        Intrinsics.checkNotNullParameter(json, "json");
        this.lexer = lexer;
        this.serializersModule = json.getSerializersModule();
    }
}
