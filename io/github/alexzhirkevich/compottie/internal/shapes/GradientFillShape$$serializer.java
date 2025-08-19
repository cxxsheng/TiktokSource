package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ES2;
import X.C0ES4;
import X.C0ESB;
import X.C0ETZ;
import X.C369440ETr;
import X.InterfaceC369350ETi;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2;
import io.github.alexzhirkevich.compottie.internal.helpers.FillRule;
import io.github.alexzhirkevich.compottie.internal.helpers.GradientColors;
import io.github.alexzhirkevich.compottie.internal.helpers.GradientType;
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
public /* synthetic */ class GradientFillShape$$serializer implements GeneratedSerializer<GradientFillShape> {
    public static final GradientFillShape$$serializer LIZ;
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
        GradientFillShape$$serializer gradientFillShape$$serializer = new GradientFillShape$$serializer();
        LIZ = gradientFillShape$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("gf", gradientFillShape$$serializer, 10);
        pluginGeneratedSerialDescriptor.addElement("mn", true);
        pluginGeneratedSerialDescriptor.addElement("nm", true);
        pluginGeneratedSerialDescriptor.addElement("hd", true);
        pluginGeneratedSerialDescriptor.addElement("o", true);
        pluginGeneratedSerialDescriptor.addElement("s", false);
        pluginGeneratedSerialDescriptor.addElement("e", false);
        pluginGeneratedSerialDescriptor.addElement("t", false);
        pluginGeneratedSerialDescriptor.addElement("g", false);
        pluginGeneratedSerialDescriptor.addElement("r", true);
        pluginGeneratedSerialDescriptor.addElement("paint", true);
        final String str = "ty";
        pluginGeneratedSerialDescriptor.pushClassAnnotation(new JsonClassDiscriminator(str) { // from class: io.github.alexzhirkevich.compottie.internal.shapes.GradientFillShape$$serializer$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0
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
        KSerializer<?>[] kSerializerArr = GradientFillShape.LJIJ;
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        C0ES4 c0es4 = C0ES4.LIZ;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BooleanSerializer.INSTANCE, C0ES2.LIZ, c0es4, c0es4, C0ETZ.LIZ, C0ESB.LIZ, BuiltinSerializersKt.getNullable(C369440ETr.LIZ), kSerializerArr[9]};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        int i;
        InterfaceC369350ETi interfaceC369350ETi;
        AnimatedNumber animatedNumber;
        GradientType gradientType;
        GradientColors gradientColors;
        String str;
        String str2;
        AnimatedVector2 animatedVector2;
        AnimatedVector2 animatedVector22;
        boolean zDecodeBooleanElement;
        FillRule fillRule;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = GradientFillShape.LJIJ;
        int i2 = 9;
        int i3 = 7;
        int i4 = 8;
        FillRule fillRule2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, stringSerializer, null);
            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, stringSerializer, null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 2);
            animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, C0ES2.LIZ, null);
            C0ES4 c0es4 = C0ES4.LIZ;
            animatedVector22 = (AnimatedVector2) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 4, c0es4, null);
            animatedVector2 = (AnimatedVector2) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 5, c0es4, null);
            gradientType = (GradientType) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 6, C0ETZ.LIZ, null);
            gradientColors = (GradientColors) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 7, C0ESB.LIZ, null);
            fillRule = (FillRule) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, C369440ETr.LIZ, null);
            interfaceC369350ETi = (InterfaceC369350ETi) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 9, kSerializerArr[9], null);
            i = 1023;
        } else {
            i = 0;
            boolean z = true;
            interfaceC369350ETi = null;
            animatedNumber = null;
            gradientType = null;
            gradientColors = null;
            str = null;
            str2 = null;
            animatedVector2 = null;
            animatedVector22 = null;
            zDecodeBooleanElement = false;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                switch (iDecodeElementIndex) {
                    case -1:
                        z = false;
                        break;
                    case 0:
                        str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, StringSerializer.INSTANCE, str);
                        i |= 1;
                        break;
                    case 1:
                        str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, StringSerializer.INSTANCE, str2);
                        i |= 2;
                        break;
                    case 2:
                        zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 2);
                        i |= 4;
                        break;
                    case 3:
                        animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, C0ES2.LIZ, animatedNumber);
                        i |= 8;
                        break;
                    case 4:
                        animatedVector22 = (AnimatedVector2) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 4, C0ES4.LIZ, animatedVector22);
                        i |= 16;
                        break;
                    case 5:
                        animatedVector2 = (AnimatedVector2) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 5, C0ES4.LIZ, animatedVector2);
                        i |= 32;
                        break;
                    case 6:
                        gradientType = (GradientType) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 6, C0ETZ.LIZ, gradientType);
                        i |= 64;
                        break;
                    case 7:
                        gradientColors = (GradientColors) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, i3, C0ESB.LIZ, gradientColors);
                        i |= 128;
                        break;
                    case 8:
                        fillRule2 = (FillRule) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, i4, C369440ETr.LIZ, fillRule2);
                        i |= 256;
                        break;
                    case 9:
                        interfaceC369350ETi = (InterfaceC369350ETi) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, i2, kSerializerArr[i2], interfaceC369350ETi);
                        i |= 512;
                        continue;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                i2 = 9;
                i3 = 7;
                i4 = 8;
                if (!z) {
                    fillRule = fillRule2;
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new GradientFillShape(i, str, str2, zDecodeBooleanElement, animatedNumber, animatedVector22, animatedVector2, gradientType, gradientColors, fillRule, interfaceC369350ETi);
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b1  */
    @Override // kotlinx.serialization.SerializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void serialize(kotlinx.serialization.encoding.Encoder r8, java.lang.Object r9) {
        /*
            r7 = this;
            io.github.alexzhirkevich.compottie.internal.shapes.GradientFillShape r9 = (io.github.alexzhirkevich.compottie.internal.shapes.GradientFillShape) r9
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            kotlinx.serialization.internal.PluginGeneratedSerialDescriptor r2 = io.github.alexzhirkevich.compottie.internal.shapes.GradientFillShape$$serializer.LIZIZ
            kotlinx.serialization.encoding.CompositeEncoder r3 = r8.beginStructure(r2)
            kotlinx.serialization.KSerializer<java.lang.Object>[] r6 = io.github.alexzhirkevich.compottie.internal.shapes.GradientFillShape.LJIJ
            r5 = 0
            boolean r0 = r3.shouldEncodeElementDefault(r2, r5)
            r4 = 1
            if (r0 != 0) goto L20
            java.lang.String r0 = r9.LIZ
            if (r0 == 0) goto L27
        L20:
            kotlinx.serialization.internal.StringSerializer r1 = kotlinx.serialization.internal.StringSerializer.INSTANCE
            java.lang.String r0 = r9.LIZ
            r3.encodeNullableSerializableElement(r2, r5, r1, r0)
        L27:
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L31
            java.lang.String r0 = r9.LIZIZ
            if (r0 == 0) goto L38
        L31:
            kotlinx.serialization.internal.StringSerializer r1 = kotlinx.serialization.internal.StringSerializer.INSTANCE
            java.lang.String r0 = r9.LIZIZ
            r3.encodeNullableSerializableElement(r2, r4, r1, r0)
        L38:
            r1 = 2
            boolean r0 = r3.shouldEncodeElementDefault(r2, r1)
            if (r0 != 0) goto L43
            boolean r0 = r9.LIZJ
            if (r0 == 0) goto L48
        L43:
            boolean r0 = r9.LIZJ
            r3.encodeBooleanElement(r2, r1, r0)
        L48:
            r4 = 3
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L5d
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r1 = r9.LIZLLL
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber$Companion r0 = io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber.Companion
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber$Default r0 = X.C0EU7.LIZ(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L64
        L5d:
            X.0ES2 r1 = X.C0ES2.LIZ
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r0 = r9.LIZLLL
            r3.encodeSerializableElement(r2, r4, r1, r0)
        L64:
            X.0ES4 r4 = X.C0ES4.LIZ
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2 r1 = r9.LJ
            r0 = 4
            r3.encodeSerializableElement(r2, r0, r4, r1)
            r1 = 5
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedVector2 r0 = r9.LJFF
            r3.encodeSerializableElement(r2, r1, r4, r0)
            X.0ETZ r4 = X.C0ETZ.LIZ
            byte r0 = r9.LJI
            io.github.alexzhirkevich.compottie.internal.helpers.GradientType r1 = new io.github.alexzhirkevich.compottie.internal.helpers.GradientType
            r1.<init>(r0)
            r0 = 6
            r3.encodeSerializableElement(r2, r0, r4, r1)
            X.0ESB r4 = X.C0ESB.LIZ
            io.github.alexzhirkevich.compottie.internal.helpers.GradientColors r1 = r9.LJII
            r0 = 7
            r3.encodeSerializableElement(r2, r0, r4, r1)
            r4 = 8
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L93
            io.github.alexzhirkevich.compottie.internal.helpers.FillRule r0 = r9.LJIIIIZZ
            if (r0 == 0) goto L9a
        L93:
            X.0ETr r1 = X.C369440ETr.LIZ
            io.github.alexzhirkevich.compottie.internal.helpers.FillRule r0 = r9.LJIIIIZZ
            r3.encodeNullableSerializableElement(r2, r4, r1, r0)
        L9a:
            r4 = 9
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto Lb1
            X.0ETi r1 = r9.LJIILIIL
            X.0FJN r0 = X.C0FEF.LIZ()
            r0.LJIIJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lb8
        Lb1:
            r1 = r6[r4]
            X.0ETi r0 = r9.LJIILIIL
            r3.encodeSerializableElement(r2, r4, r1, r0)
        Lb8:
            r3.endStructure(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.shapes.GradientFillShape$$serializer.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
