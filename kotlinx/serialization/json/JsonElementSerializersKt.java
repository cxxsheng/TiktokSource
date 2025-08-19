package kotlinx.serialization.json;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.encoding.Encoder;

/* loaded from: classes17.dex */
public final class JsonElementSerializersKt {
    public static final void verify(Encoder encoder) {
        asJsonEncoder(encoder);
    }

    public static final SerialDescriptor defer(Function0<? extends SerialDescriptor> function0) {
        return new SerialDescriptor(function0) { // from class: kotlinx.serialization.json.JsonElementSerializersKt.defer.1
            public final Lazy original$delegate;

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public List<Annotation> getAnnotations() {
                return SerialDescriptor.DefaultImpls.getAnnotations(this);
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public boolean isInline() {
                return SerialDescriptor.DefaultImpls.isInline(this);
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public boolean isNullable() {
                return SerialDescriptor.DefaultImpls.isNullable(this);
            }

            private final SerialDescriptor getOriginal() {
                return (SerialDescriptor) this.original$delegate.getValue();
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public int getElementsCount() {
                return getOriginal().getElementsCount();
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public SerialKind getKind() {
                return getOriginal().getKind();
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public String getSerialName() {
                return getOriginal().getSerialName();
            }

            {
                this.original$delegate = LazyKt__LazyJVMKt.lazy(function0);
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public List<Annotation> getElementAnnotations(int i) {
                return getOriginal().getElementAnnotations(i);
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public SerialDescriptor getElementDescriptor(int i) {
                return getOriginal().getElementDescriptor(i);
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public int getElementIndex(String name) {
                Intrinsics.checkNotNullParameter(name, "name");
                return getOriginal().getElementIndex(name);
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public String getElementName(int i) {
                return getOriginal().getElementName(i);
            }

            @Override // kotlinx.serialization.descriptors.SerialDescriptor
            public boolean isElementOptional(int i) {
                return getOriginal().isElementOptional(i);
            }
        };
    }

    public static final void verify(Decoder decoder) {
        asJsonDecoder(decoder);
    }

    public static final JsonDecoder asJsonDecoder(Decoder decoder) {
        JsonDecoder jsonDecoder;
        Intrinsics.checkNotNullParameter(decoder, "<this>");
        if ((decoder instanceof JsonDecoder) && (jsonDecoder = (JsonDecoder) decoder) != null) {
            return jsonDecoder;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("This serializer can be used only with Json format.Expected Decoder to be JsonDecoder, got ");
        sb.append(Reflection.getOrCreateKotlinClass(decoder.getClass()));
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static final JsonEncoder asJsonEncoder(Encoder encoder) {
        JsonEncoder jsonEncoder;
        Intrinsics.checkNotNullParameter(encoder, "<this>");
        if ((encoder instanceof JsonEncoder) && (jsonEncoder = (JsonEncoder) encoder) != null) {
            return jsonEncoder;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("This serializer can be used only with Json format.Expected Encoder to be JsonEncoder, got ");
        sb.append(Reflection.getOrCreateKotlinClass(encoder.getClass()));
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }
}
