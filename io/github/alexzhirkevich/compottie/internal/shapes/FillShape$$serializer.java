package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ES1;
import X.C0ES2;
import X.C369440ETr;
import X.InterfaceC369350ETi;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import io.github.alexzhirkevich.compottie.internal.helpers.FillRule;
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
import kotlinx.serialization.internal.IntSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonClassDiscriminator;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes54.dex */
public /* synthetic */ class FillShape$$serializer implements GeneratedSerializer<FillShape> {
    public static final FillShape$$serializer LIZ;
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
        KSerializer<?>[] kSerializerArr = FillShape.LJIILL;
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BooleanSerializer.INSTANCE, IntSerializer.INSTANCE, C0ES2.LIZ, C0ES1.LIZ, BuiltinSerializersKt.getNullable(C369440ETr.LIZ), kSerializerArr[7]};
    }

    static {
        FillShape$$serializer fillShape$$serializer = new FillShape$$serializer();
        LIZ = fillShape$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("fl", fillShape$$serializer, 8);
        pluginGeneratedSerialDescriptor.addElement("mn", true);
        pluginGeneratedSerialDescriptor.addElement("nm", true);
        pluginGeneratedSerialDescriptor.addElement("hd", true);
        pluginGeneratedSerialDescriptor.addElement("d", true);
        pluginGeneratedSerialDescriptor.addElement("o", true);
        pluginGeneratedSerialDescriptor.addElement("c", false);
        pluginGeneratedSerialDescriptor.addElement("r", true);
        pluginGeneratedSerialDescriptor.addElement("paint", true);
        final String str = "ty";
        pluginGeneratedSerialDescriptor.pushClassAnnotation(new JsonClassDiscriminator(str) { // from class: io.github.alexzhirkevich.compottie.internal.shapes.FillShape$$serializer$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0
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
        int iDecodeIntElement;
        int i;
        InterfaceC369350ETi interfaceC369350ETi;
        String str;
        AnimatedNumber animatedNumber;
        String str2;
        FillRule fillRule;
        boolean zDecodeBooleanElement;
        AnimatedColor animatedColor;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = FillShape.LJIILL;
        int i2 = 5;
        int i3 = 6;
        AnimatedColor animatedColor2 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, stringSerializer, null);
            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, stringSerializer, null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 2);
            iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 3);
            animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 4, C0ES2.LIZ, null);
            animatedColor = (AnimatedColor) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 5, C0ES1.LIZ, null);
            fillRule = (FillRule) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 6, C369440ETr.LIZ, null);
            interfaceC369350ETi = (InterfaceC369350ETi) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 7, kSerializerArr[7], null);
            i = 255;
        } else {
            iDecodeIntElement = 0;
            i = 0;
            boolean z = true;
            interfaceC369350ETi = null;
            str = null;
            animatedNumber = null;
            str2 = null;
            fillRule = null;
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
                        continue;
                    case 3:
                        iDecodeIntElement = compositeDecoderBeginStructure.decodeIntElement(pluginGeneratedSerialDescriptor, 3);
                        i |= 8;
                        continue;
                    case 4:
                        animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 4, C0ES2.LIZ, animatedNumber);
                        i |= 16;
                        continue;
                    case 5:
                        animatedColor2 = (AnimatedColor) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, i2, C0ES1.LIZ, animatedColor2);
                        i |= 32;
                        break;
                    case 6:
                        fillRule = (FillRule) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, i3, C369440ETr.LIZ, fillRule);
                        i |= 64;
                        break;
                    case 7:
                        interfaceC369350ETi = (InterfaceC369350ETi) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 7, kSerializerArr[7], interfaceC369350ETi);
                        i |= 128;
                        break;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                i2 = 5;
                i3 = 6;
                if (!z) {
                    animatedColor = animatedColor2;
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new FillShape(i, str, str2, zDecodeBooleanElement, iDecodeIntElement, animatedNumber, animatedColor, fillRule, interfaceC369350ETi);
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00a4  */
    @Override // kotlinx.serialization.SerializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void serialize(kotlinx.serialization.encoding.Encoder r8, java.lang.Object r9) {
        /*
            r7 = this;
            io.github.alexzhirkevich.compottie.internal.shapes.FillShape r9 = (io.github.alexzhirkevich.compottie.internal.shapes.FillShape) r9
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            kotlinx.serialization.internal.PluginGeneratedSerialDescriptor r2 = io.github.alexzhirkevich.compottie.internal.shapes.FillShape$$serializer.LIZIZ
            kotlinx.serialization.encoding.CompositeEncoder r3 = r8.beginStructure(r2)
            kotlinx.serialization.KSerializer<java.lang.Object>[] r6 = io.github.alexzhirkevich.compottie.internal.shapes.FillShape.LJIILL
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
            r1 = 3
            boolean r0 = r3.shouldEncodeElementDefault(r2, r1)
            if (r0 != 0) goto L53
            int r0 = r9.LIZLLL
            if (r0 == r4) goto L58
        L53:
            int r0 = r9.LIZLLL
            r3.encodeIntElement(r2, r1, r0)
        L58:
            r4 = 4
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L6d
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r1 = r9.LJ
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber$Companion r0 = io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber.Companion
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber$Default r0 = X.C0EU7.LIZ(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L74
        L6d:
            X.0ES2 r1 = X.C0ES2.LIZ
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r0 = r9.LJ
            r3.encodeSerializableElement(r2, r4, r1, r0)
        L74:
            X.0ES1 r4 = X.C0ES1.LIZ
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor r1 = r9.LJFF
            r0 = 5
            r3.encodeSerializableElement(r2, r0, r4, r1)
            r4 = 6
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L87
            io.github.alexzhirkevich.compottie.internal.helpers.FillRule r0 = r9.LJI
            if (r0 == 0) goto L8e
        L87:
            X.0ETr r1 = X.C369440ETr.LIZ
            io.github.alexzhirkevich.compottie.internal.helpers.FillRule r0 = r9.LJI
            r3.encodeNullableSerializableElement(r2, r4, r1, r0)
        L8e:
            r4 = 7
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto La4
            X.0ETi r1 = r9.LJIIJ
            X.0FJN r0 = X.C0FEF.LIZ()
            r0.LJIIJ()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lab
        La4:
            r1 = r6[r4]
            X.0ETi r0 = r9.LJIIJ
            r3.encodeSerializableElement(r2, r4, r1, r0)
        Lab:
            r3.endStructure(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.shapes.FillShape$$serializer.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
