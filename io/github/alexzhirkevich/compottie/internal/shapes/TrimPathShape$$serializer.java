package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ES2;
import X.C0ETL;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.helpers.TrimPathType;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.UnknownFieldException;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Decoder;
import kotlinx.serialization.internal.BooleanSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonClassDiscriminator;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes54.dex */
public /* synthetic */ class TrimPathShape$$serializer implements GeneratedSerializer<TrimPathShape> {
    public static final TrimPathShape$$serializer LIZ;
    public static final PluginGeneratedSerialDescriptor LIZIZ;

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public final SerialDescriptor getDescriptor() {
        return LIZIZ;
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] typeParametersSerializers() {
        return GeneratedSerializer.DefaultImpls.typeParametersSerializers(this);
    }

    @Override // kotlinx.serialization.internal.GeneratedSerializer
    public final KSerializer<?>[] childSerializers() {
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        C0ES2 c0es2 = C0ES2.LIZ;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BooleanSerializer.INSTANCE, c0es2, c0es2, c0es2, C0ETL.LIZ};
    }

    static {
        TrimPathShape$$serializer trimPathShape$$serializer = new TrimPathShape$$serializer();
        LIZ = trimPathShape$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("tm", trimPathShape$$serializer, 7);
        pluginGeneratedSerialDescriptor.addElement("n", true);
        pluginGeneratedSerialDescriptor.addElement("mn", true);
        pluginGeneratedSerialDescriptor.addElement("hd", true);
        pluginGeneratedSerialDescriptor.addElement("s", false);
        pluginGeneratedSerialDescriptor.addElement("e", false);
        pluginGeneratedSerialDescriptor.addElement("o", false);
        pluginGeneratedSerialDescriptor.addElement("m", true);
        final String str = "ty";
        pluginGeneratedSerialDescriptor.pushClassAnnotation(new JsonClassDiscriminator(str) { // from class: io.github.alexzhirkevich.compottie.internal.shapes.TrimPathShape$$serializer$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0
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

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        boolean zDecodeBooleanElement;
        String str;
        String str2;
        AnimatedNumber animatedNumber;
        AnimatedNumber animatedNumber2;
        AnimatedNumber animatedNumber3;
        int i;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        int i2 = 2;
        TrimPathType trimPathType = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, stringSerializer, null);
            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, stringSerializer, null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 2);
            C0ES2 c0es2 = C0ES2.LIZ;
            animatedNumber2 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, c0es2, null);
            animatedNumber3 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 4, c0es2, null);
            animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 5, c0es2, null);
            trimPathType = (TrimPathType) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 6, C0ETL.LIZ, null);
            i = NitaOptAB.OPEN_ALL;
        } else {
            zDecodeBooleanElement = false;
            str = null;
            str2 = null;
            animatedNumber = null;
            animatedNumber2 = null;
            animatedNumber3 = null;
            i = 0;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        break;
                    case 0:
                        str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, StringSerializer.INSTANCE, str);
                        i |= 1;
                        break;
                    case 1:
                        str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, StringSerializer.INSTANCE, str2);
                        i |= 2;
                        i2 = 2;
                        continue;
                    case 2:
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, i2);
                        i |= 4;
                        break;
                    case 3:
                        animatedNumber2 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, C0ES2.LIZ, animatedNumber2);
                        i |= 8;
                        break;
                    case 4:
                        animatedNumber3 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 4, C0ES2.LIZ, animatedNumber3);
                        i |= 16;
                        break;
                    case 5:
                        animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 5, C0ES2.LIZ, animatedNumber);
                        i |= 32;
                        break;
                    case 6:
                        trimPathType = (TrimPathType) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 6, C0ETL.LIZ, trimPathType);
                        i |= 64;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                i2 = 2;
                if (1 != 0) {
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new TrimPathShape(i, str, str2, zDecodeBooleanElement, animatedNumber2, animatedNumber3, animatedNumber, trimPathType);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    @Override // kotlinx.serialization.SerializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void serialize(kotlinx.serialization.encoding.Encoder r7, java.lang.Object r8) {
        /*
            r6 = this;
            io.github.alexzhirkevich.compottie.internal.shapes.TrimPathShape r8 = (io.github.alexzhirkevich.compottie.internal.shapes.TrimPathShape) r8
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlinx.serialization.internal.PluginGeneratedSerialDescriptor r4 = io.github.alexzhirkevich.compottie.internal.shapes.TrimPathShape$$serializer.LIZIZ
            kotlinx.serialization.encoding.CompositeEncoder r5 = r7.beginStructure(r4)
            r3 = 0
            boolean r0 = r5.shouldEncodeElementDefault(r4, r3)
            r2 = 1
            if (r0 != 0) goto L1e
            java.lang.String r0 = r8.LIZ
            if (r0 == 0) goto L25
        L1e:
            kotlinx.serialization.internal.StringSerializer r1 = kotlinx.serialization.internal.StringSerializer.INSTANCE
            java.lang.String r0 = r8.LIZ
            r5.encodeNullableSerializableElement(r4, r3, r1, r0)
        L25:
            boolean r0 = r5.shouldEncodeElementDefault(r4, r2)
            if (r0 != 0) goto L2f
            java.lang.String r0 = r8.LIZIZ
            if (r0 == 0) goto L36
        L2f:
            kotlinx.serialization.internal.StringSerializer r1 = kotlinx.serialization.internal.StringSerializer.INSTANCE
            java.lang.String r0 = r8.LIZIZ
            r5.encodeNullableSerializableElement(r4, r2, r1, r0)
        L36:
            r1 = 2
            boolean r0 = r5.shouldEncodeElementDefault(r4, r1)
            if (r0 != 0) goto L41
            boolean r0 = r8.LIZJ
            if (r0 == 0) goto L46
        L41:
            boolean r0 = r8.LIZJ
            r5.encodeBooleanElement(r4, r1, r0)
        L46:
            X.0ES2 r2 = X.C0ES2.LIZ
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r1 = r8.LIZLLL
            r0 = 3
            r5.encodeSerializableElement(r4, r0, r2, r1)
            r1 = 4
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r0 = r8.LJ
            r5.encodeSerializableElement(r4, r1, r2, r0)
            r1 = 5
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r0 = r8.LJFF
            r5.encodeSerializableElement(r4, r1, r2, r0)
            r3 = 6
            boolean r0 = r5.shouldEncodeElementDefault(r4, r3)
            if (r0 != 0) goto L70
            byte r1 = r8.LJI
            io.github.alexzhirkevich.compottie.internal.helpers.TrimPathType$Companion r0 = io.github.alexzhirkevich.compottie.internal.helpers.TrimPathType.Companion
            r0.getClass()
            byte r0 = io.github.alexzhirkevich.compottie.internal.helpers.TrimPathType.LIZIZ
            if (r1 != r0) goto L70
        L6c:
            r5.endStructure(r4)
            return
        L70:
            X.0ETL r2 = X.C0ETL.LIZ
            byte r1 = r8.LJI
            io.github.alexzhirkevich.compottie.internal.helpers.TrimPathType r0 = new io.github.alexzhirkevich.compottie.internal.helpers.TrimPathType
            r0.<init>(r1)
            r5.encodeSerializableElement(r4, r3, r2, r0)
            goto L6c
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.shapes.TrimPathShape$$serializer.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
