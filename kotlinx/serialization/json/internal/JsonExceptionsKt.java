package kotlinx.serialization.json.internal;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.KotlinNothingValueException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.serialization.descriptors.SerialDescriptor;

/* loaded from: classes17.dex */
public final class JsonExceptionsKt {
    public static final JsonEncodingException InvalidKeyKindException(SerialDescriptor keyDescriptor) {
        Intrinsics.checkNotNullParameter(keyDescriptor, "keyDescriptor");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Value of type '");
        sb.append(keyDescriptor.getSerialName());
        sb.append("' can't be used in JSON as a key in the map. It should have either primitive or enum kind, but its kind is '");
        sb.append(keyDescriptor.getKind());
        sb.append("'.\nUse 'allowStructuredMapKeys = true' in 'Json {}' builder to convert such maps to [key1, value1, key2, value2,...] arrays.");
        return new JsonEncodingException(StringBuilderCache.release(sb));
    }

    public static final JsonEncodingException InvalidFloatingPointEncoded(Number value, String output) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(output, "output");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected special floating-point value ");
        sb.append(value);
        sb.append(". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: ");
        sb.append((Object) minify$default(output, 0, 1, null));
        return new JsonEncodingException(StringBuilderCache.release(sb));
    }

    public static final JsonDecodingException UnknownKeyException(String key, String input) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(input, "input");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Encountered an unknown key '");
        sb.append(key);
        sb.append("'.\nUse 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.\nCurrent input: ");
        sb.append((Object) minify$default(input, 0, 1, null));
        return JsonDecodingException(-1, StringBuilderCache.release(sb));
    }

    public static final Void invalidTrailingComma(AbstractJsonLexer abstractJsonLexer, String entity) {
        Intrinsics.checkNotNullParameter(abstractJsonLexer, "<this>");
        Intrinsics.checkNotNullParameter(entity, "entity");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Trailing comma before the end of JSON ");
        sb.append(entity);
        abstractJsonLexer.fail(StringBuilderCache.release(sb), abstractJsonLexer.currentPosition - 1, "Trailing commas are non-complaint JSON and not allowed by default. Use 'allowTrailingCommas = true' in 'Json {}' builder to support them.");
        throw new KotlinNothingValueException();
    }

    public static final Void throwInvalidFloatingPointDecoded(AbstractJsonLexer abstractJsonLexer, Number result) {
        Intrinsics.checkNotNullParameter(abstractJsonLexer, "<this>");
        Intrinsics.checkNotNullParameter(result, "result");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected special floating-point value ");
        sb.append(result);
        sb.append(". By default, non-finite floating point values are prohibited because they do not conform JSON specification");
        AbstractJsonLexer.fail$default(abstractJsonLexer, StringBuilderCache.release(sb), 0, "It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'", 2, null);
        throw new KotlinNothingValueException();
    }

    public static final JsonDecodingException JsonDecodingException(int i, String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (i >= 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unexpected JSON token at offset ");
            sb.append(i);
            sb.append(": ");
            sb.append(message);
            message = StringBuilderCache.release(sb);
        }
        return new JsonDecodingException(message);
    }

    public static final CharSequence minify(CharSequence charSequence, int i) {
        String str;
        Intrinsics.checkNotNullParameter(charSequence, "<this>");
        if (charSequence.length() < 200) {
            return charSequence;
        }
        String str2 = ".....";
        if (i == -1) {
            int length = charSequence.length() - 60;
            if (length <= 0) {
                return charSequence;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(".....");
            sb.append(charSequence.subSequence(length, charSequence.length()).toString());
            return StringBuilderCache.release(sb);
        }
        int i2 = i - 30;
        int i3 = i + 30;
        if (i2 > 0) {
            str = ".....";
        } else {
            str = "";
        }
        if (i3 >= charSequence.length()) {
            str2 = "";
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(charSequence.subSequence(RangesKt___RangesKt.coerceAtLeast(i2, 0), RangesKt___RangesKt.coerceAtMost(i3, charSequence.length())).toString());
        sb2.append(str2);
        return StringBuilderCache.release(sb2);
    }

    public static final JsonDecodingException InvalidFloatingPointDecoded(Number value, String key, String output) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(output, "output");
        return JsonDecodingException(-1, unexpectedFpErrorMessage(value, key, output));
    }

    public static final JsonEncodingException InvalidFloatingPointEncoded(Number value, String key, String output) {
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(output, "output");
        return new JsonEncodingException(unexpectedFpErrorMessage(value, key, output));
    }

    public static final JsonDecodingException JsonDecodingException(int i, String message, CharSequence input) {
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(input, "input");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(message);
        sb.append("\nJSON input: ");
        sb.append((Object) minify(input, i));
        return JsonDecodingException(i, StringBuilderCache.release(sb));
    }

    public static final String unexpectedFpErrorMessage(Number number, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Unexpected special floating-point value ");
        sb.append(number);
        sb.append(" with key ");
        sb.append(str);
        sb.append(". By default, non-finite floating point values are prohibited because they do not conform JSON specification. It is possible to deserialize them using 'JsonBuilder.allowSpecialFloatingPointValues = true'\nCurrent output: ");
        sb.append((Object) minify$default(str2, 0, 1, null));
        return StringBuilderCache.release(sb);
    }

    public static /* synthetic */ Void invalidTrailingComma$default(AbstractJsonLexer abstractJsonLexer, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "object";
        }
        return invalidTrailingComma(abstractJsonLexer, str);
    }

    public static /* synthetic */ CharSequence minify$default(CharSequence charSequence, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = -1;
        }
        return minify(charSequence, i);
    }
}
