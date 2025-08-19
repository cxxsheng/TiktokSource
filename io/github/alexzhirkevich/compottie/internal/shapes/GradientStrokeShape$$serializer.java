package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ES2;
import X.C0ES4;
import X.C0ESB;
import X.C0ETZ;
import X.C369270ETa;
import X.C369280ETb;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonClassDiscriminator;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes54.dex */
public /* synthetic */ class GradientStrokeShape$$serializer implements GeneratedSerializer<GradientStrokeShape> {
    public static final GradientStrokeShape$$serializer LIZ;
    public static final PluginGeneratedSerialDescriptor LIZIZ;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    static {
        GradientStrokeShape$$serializer gradientStrokeShape$$serializer = new GradientStrokeShape$$serializer();
        LIZ = gradientStrokeShape$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("gs", gradientStrokeShape$$serializer, 15);
        pluginGeneratedSerialDescriptor.addElement("mn", true);
        pluginGeneratedSerialDescriptor.addElement("nm", true);
        pluginGeneratedSerialDescriptor.addElement("hd", true);
        pluginGeneratedSerialDescriptor.addElement("lc", true);
        pluginGeneratedSerialDescriptor.addElement("lj", true);
        pluginGeneratedSerialDescriptor.addElement("ml", true);
        pluginGeneratedSerialDescriptor.addElement("o", true);
        pluginGeneratedSerialDescriptor.addElement("w", false);
        pluginGeneratedSerialDescriptor.addElement("d", true);
        pluginGeneratedSerialDescriptor.addElement("s", false);
        pluginGeneratedSerialDescriptor.addElement("e", false);
        pluginGeneratedSerialDescriptor.addElement("h", true);
        pluginGeneratedSerialDescriptor.addElement("a", true);
        pluginGeneratedSerialDescriptor.addElement("g", false);
        pluginGeneratedSerialDescriptor.addElement("t", true);
        final String str = "ty";
        pluginGeneratedSerialDescriptor.pushClassAnnotation(new JsonClassDiscriminator(str) { // from class: io.github.alexzhirkevich.compottie.internal.shapes.GradientStrokeShape$$serializer$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0
            public final /* synthetic */ String discriminator;

            {
                Intrinsics.checkNotNullParameter(str, "discriminator");
                this.discriminator = str;
            }

            @Override // java.lang.annotation.Annotation
            public final /* synthetic */ Class annotationType() {
                return JsonClassDiscriminator.class;
            }

            @Override // kotlinx.serialization.json.JsonClassDiscriminator
            public final /* synthetic */ String discriminator() {
                return this.discriminator;
            }

            @Override // java.lang.annotation.Annotation
            public final boolean equals(Object obj) {
                return (obj instanceof JsonClassDiscriminator) && Intrinsics.areEqual(discriminator(), ((JsonClassDiscriminator) obj).discriminator());
            }

            @Override // java.lang.annotation.Annotation
            public final int hashCode() {
                return this.discriminator.hashCode() ^ 707790692;
            }

            @Override // java.lang.annotation.Annotation
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("@kotlinx.serialization.json.JsonClassDiscriminator(discriminator=");
                sb.append(this.discriminator);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }
        });
        LIZIZ = pluginGeneratedSerialDescriptor;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        KSerializer<Object>[] kSerializerArr = GradientStrokeShape.LJJIIJ;
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        C0ES2 c0es2 = C0ES2.LIZ;
        C0ES4 c0es4 = C0ES4.LIZ;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BooleanSerializer.INSTANCE, C369270ETa.LIZ, C369280ETb.LIZ, FloatSerializer.INSTANCE, c0es2, c0es2, BuiltinSerializersKt.getNullable(kSerializerArr[8]), c0es4, c0es4, BuiltinSerializersKt.getNullable(c0es2), BuiltinSerializersKt.getNullable(c0es2), C0ESB.LIZ, C0ETZ.LIZ};
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x01d9 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00df A[SYNTHETIC] */
    @Override // kotlinx.serialization.DeserializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object deserialize(kotlinx.serialization.encoding.Decoder r38) {
        /*
            Method dump skipped, instructions count: 512
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.shapes.GradientStrokeShape$$serializer.deserialize(kotlinx.serialization.encoding.Decoder):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x010a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0125  */
    @Override // kotlinx.serialization.SerializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void serialize(kotlinx.serialization.encoding.Encoder r8, java.lang.Object r9) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.shapes.GradientStrokeShape$$serializer.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
