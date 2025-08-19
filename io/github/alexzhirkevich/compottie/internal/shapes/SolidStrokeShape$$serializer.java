package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0ES1;
import X.C0ES2;
import X.C369270ETa;
import X.C369280ETb;
import com.bytedance.memoryx.StringBuilderCache;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor;
import io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber;
import java.util.List;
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
import kotlinx.serialization.internal.FloatSerializer;
import kotlinx.serialization.internal.GeneratedSerializer;
import kotlinx.serialization.internal.PluginGeneratedSerialDescriptor;
import kotlinx.serialization.internal.StringSerializer;
import kotlinx.serialization.json.JsonClassDiscriminator;

@Deprecated(level = DeprecationLevel.HIDDEN, message = "This synthesized declaration should not be used directly")
/* loaded from: classes54.dex */
public /* synthetic */ class SolidStrokeShape$$serializer implements GeneratedSerializer<SolidStrokeShape> {
    public static final SolidStrokeShape$$serializer LIZ;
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
        SolidStrokeShape$$serializer solidStrokeShape$$serializer = new SolidStrokeShape$$serializer();
        LIZ = solidStrokeShape$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("st", solidStrokeShape$$serializer, 10);
        pluginGeneratedSerialDescriptor.addElement("mn", true);
        pluginGeneratedSerialDescriptor.addElement("nm", true);
        pluginGeneratedSerialDescriptor.addElement("hd", true);
        pluginGeneratedSerialDescriptor.addElement("lc", true);
        pluginGeneratedSerialDescriptor.addElement("lj", true);
        pluginGeneratedSerialDescriptor.addElement("ml", true);
        pluginGeneratedSerialDescriptor.addElement("o", true);
        pluginGeneratedSerialDescriptor.addElement("w", false);
        pluginGeneratedSerialDescriptor.addElement("d", true);
        pluginGeneratedSerialDescriptor.addElement("c", false);
        final String str = "ty";
        pluginGeneratedSerialDescriptor.pushClassAnnotation(new JsonClassDiscriminator(str) { // from class: io.github.alexzhirkevich.compottie.internal.shapes.SolidStrokeShape$$serializer$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0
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
        KSerializer<Object>[] kSerializerArr = SolidStrokeShape.LJJ;
        StringSerializer stringSerializer = StringSerializer.INSTANCE;
        C0ES2 c0es2 = C0ES2.LIZ;
        return new KSerializer[]{BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BooleanSerializer.INSTANCE, C369270ETa.LIZ, C369280ETb.LIZ, FloatSerializer.INSTANCE, c0es2, c0es2, BuiltinSerializersKt.getNullable(kSerializerArr[8]), C0ES1.LIZ};
    }

    @Override // kotlinx.serialization.DeserializationStrategy
    public final Object deserialize(Decoder decoder) {
        float fDecodeFloatElement;
        int i;
        AnimatedColor animatedColor;
        List list;
        AnimatedNumber animatedNumber;
        String str;
        String str2;
        LineCap lineCap;
        LineJoin lineJoin;
        boolean zDecodeBooleanElement;
        AnimatedNumber animatedNumber2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        KSerializer<Object>[] kSerializerArr = SolidStrokeShape.LJJ;
        int i2 = 6;
        int i3 = 7;
        int i4 = 9;
        int i5 = 8;
        AnimatedNumber animatedNumber3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, stringSerializer, null);
            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, stringSerializer, null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 2);
            lineCap = (LineCap) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, C369270ETa.LIZ, null);
            lineJoin = (LineJoin) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 4, C369280ETb.LIZ, null);
            fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 5);
            C0ES2 c0es2 = C0ES2.LIZ;
            animatedNumber2 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 6, c0es2, null);
            animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 7, c0es2, null);
            list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 8, kSerializerArr[8], null);
            animatedColor = (AnimatedColor) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 9, C0ES1.LIZ, null);
            i = 1023;
        } else {
            fDecodeFloatElement = 0.0f;
            i = 0;
            boolean z = true;
            animatedColor = null;
            list = null;
            animatedNumber = null;
            str = null;
            str2 = null;
            lineCap = null;
            lineJoin = null;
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
                        lineCap = (LineCap) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, C369270ETa.LIZ, lineCap);
                        i |= 8;
                        break;
                    case 4:
                        lineJoin = (LineJoin) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 4, C369280ETb.LIZ, lineJoin);
                        i |= 16;
                        break;
                    case 5:
                        fDecodeFloatElement = compositeDecoderBeginStructure.decodeFloatElement(pluginGeneratedSerialDescriptor, 5);
                        i |= 32;
                        continue;
                    case 6:
                        animatedNumber3 = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, i2, C0ES2.LIZ, animatedNumber3);
                        i |= 64;
                        continue;
                    case 7:
                        animatedNumber = (AnimatedNumber) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, i3, C0ES2.LIZ, animatedNumber);
                        i |= 128;
                        continue;
                    case 8:
                        list = (List) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, i5, kSerializerArr[i5], list);
                        i |= 256;
                        continue;
                    case 9:
                        animatedColor = (AnimatedColor) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, i4, C0ES1.LIZ, animatedColor);
                        i |= 512;
                        continue;
                    default:
                        throw new UnknownFieldException(iDecodeElementIndex);
                }
                i2 = 6;
                i3 = 7;
                i4 = 9;
                i5 = 8;
                if (!z) {
                    animatedNumber2 = animatedNumber3;
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new SolidStrokeShape(i, str, str2, zDecodeBooleanElement, lineCap, lineJoin, fDecodeFloatElement, animatedNumber2, animatedNumber, list, animatedColor);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c5  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d2  */
    @Override // kotlinx.serialization.SerializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void serialize(kotlinx.serialization.encoding.Encoder r8, java.lang.Object r9) {
        /*
            r7 = this;
            io.github.alexzhirkevich.compottie.internal.shapes.SolidStrokeShape r9 = (io.github.alexzhirkevich.compottie.internal.shapes.SolidStrokeShape) r9
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            kotlinx.serialization.internal.PluginGeneratedSerialDescriptor r2 = io.github.alexzhirkevich.compottie.internal.shapes.SolidStrokeShape$$serializer.LIZIZ
            kotlinx.serialization.encoding.CompositeEncoder r3 = r8.beginStructure(r2)
            kotlinx.serialization.KSerializer<java.lang.Object>[] r6 = io.github.alexzhirkevich.compottie.internal.shapes.SolidStrokeShape.LJJ
            r5 = 0
            boolean r0 = r3.shouldEncodeElementDefault(r2, r5)
            r4 = 1
            if (r0 != 0) goto L20
            java.lang.String r0 = r9.LJIILIIL
            if (r0 == 0) goto L27
        L20:
            kotlinx.serialization.internal.StringSerializer r1 = kotlinx.serialization.internal.StringSerializer.INSTANCE
            java.lang.String r0 = r9.LJIILIIL
            r3.encodeNullableSerializableElement(r2, r5, r1, r0)
        L27:
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L31
            java.lang.String r0 = r9.LJIILJJIL
            if (r0 == 0) goto L38
        L31:
            kotlinx.serialization.internal.StringSerializer r1 = kotlinx.serialization.internal.StringSerializer.INSTANCE
            java.lang.String r0 = r9.LJIILJJIL
            r3.encodeNullableSerializableElement(r2, r4, r1, r0)
        L38:
            r1 = 2
            boolean r0 = r3.shouldEncodeElementDefault(r2, r1)
            if (r0 != 0) goto L43
            boolean r0 = r9.LJIILL
            if (r0 == 0) goto L48
        L43:
            boolean r0 = r9.LJIILL
            r3.encodeBooleanElement(r2, r1, r0)
        L48:
            r5 = 3
            boolean r0 = r3.shouldEncodeElementDefault(r2, r5)
            if (r0 != 0) goto Ld2
            byte r1 = r9.LJIILLIIL
            io.github.alexzhirkevich.compottie.internal.shapes.LineCap$Companion r0 = io.github.alexzhirkevich.compottie.internal.shapes.LineCap.Companion
            r0.getClass()
            byte r0 = io.github.alexzhirkevich.compottie.internal.shapes.LineCap.LIZJ
            if (r1 != r0) goto Ld2
        L5a:
            r5 = 4
            boolean r0 = r3.shouldEncodeElementDefault(r2, r5)
            if (r0 != 0) goto Lc5
            byte r1 = r9.LJIIZILJ
            io.github.alexzhirkevich.compottie.internal.shapes.LineJoin$Companion r0 = io.github.alexzhirkevich.compottie.internal.shapes.LineJoin.Companion
            r0.getClass()
            byte r0 = io.github.alexzhirkevich.compottie.internal.shapes.LineJoin.LIZJ
            if (r1 != r0) goto Lc5
        L6c:
            r4 = 5
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L7c
            float r1 = r9.LJIJ
            r0 = 0
            int r0 = java.lang.Float.compare(r1, r0)
            if (r0 == 0) goto L81
        L7c:
            float r0 = r9.LJIJ
            r3.encodeFloatElement(r2, r4, r0)
        L81:
            r4 = 6
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto L96
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r1 = r9.LJIJI
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber$Companion r0 = io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber.Companion
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber$Default r0 = X.C0EU7.LIZ(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L9d
        L96:
            X.0ES2 r1 = X.C0ES2.LIZ
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r0 = r9.LJIJI
            r3.encodeSerializableElement(r2, r4, r1, r0)
        L9d:
            X.0ES2 r4 = X.C0ES2.LIZ
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedNumber r1 = r9.LJIJJ
            r0 = 7
            r3.encodeSerializableElement(r2, r0, r4, r1)
            r4 = 8
            boolean r0 = r3.shouldEncodeElementDefault(r2, r4)
            if (r0 != 0) goto Lb1
            java.util.List<io.github.alexzhirkevich.compottie.internal.helpers.StrokeDash> r0 = r9.LJIJJLI
            if (r0 == 0) goto Lb8
        Lb1:
            r1 = r6[r4]
            java.util.List<io.github.alexzhirkevich.compottie.internal.helpers.StrokeDash> r0 = r9.LJIJJLI
            r3.encodeNullableSerializableElement(r2, r4, r1, r0)
        Lb8:
            X.0ES1 r4 = X.C0ES1.LIZ
            io.github.alexzhirkevich.compottie.internal.animation.AnimatedColor r1 = r9.LJIL
            r0 = 9
            r3.encodeSerializableElement(r2, r0, r4, r1)
            r3.endStructure(r2)
            return
        Lc5:
            X.0ETb r4 = X.C369280ETb.LIZ
            byte r1 = r9.LJIIZILJ
            io.github.alexzhirkevich.compottie.internal.shapes.LineJoin r0 = new io.github.alexzhirkevich.compottie.internal.shapes.LineJoin
            r0.<init>(r1)
            r3.encodeSerializableElement(r2, r5, r4, r0)
            goto L6c
        Ld2:
            X.0ETa r4 = X.C369270ETa.LIZ
            byte r1 = r9.LJIILLIIL
            io.github.alexzhirkevich.compottie.internal.shapes.LineCap r0 = new io.github.alexzhirkevich.compottie.internal.shapes.LineCap
            r0.<init>(r1)
            r3.encodeSerializableElement(r2, r5, r4, r0)
            goto L5a
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.shapes.SolidStrokeShape$$serializer.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
