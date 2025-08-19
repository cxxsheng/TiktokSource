package io.github.alexzhirkevich.compottie.internal.shapes;

import X.C0EUD;
import com.bytedance.memoryx.StringBuilderCache;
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
public /* synthetic */ class MergePathsShape$$serializer implements GeneratedSerializer<MergePathsShape> {
    public static final MergePathsShape$$serializer LIZ;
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
        return new KSerializer[]{BuiltinSerializersKt.getNullable(stringSerializer), BuiltinSerializersKt.getNullable(stringSerializer), BooleanSerializer.INSTANCE, C0EUD.LIZ};
    }

    static {
        MergePathsShape$$serializer mergePathsShape$$serializer = new MergePathsShape$$serializer();
        LIZ = mergePathsShape$$serializer;
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = new PluginGeneratedSerialDescriptor("mm", mergePathsShape$$serializer, 4);
        pluginGeneratedSerialDescriptor.addElement("mn", true);
        pluginGeneratedSerialDescriptor.addElement("nm", true);
        pluginGeneratedSerialDescriptor.addElement("hd", true);
        pluginGeneratedSerialDescriptor.addElement("mm", true);
        final String str = "ty";
        pluginGeneratedSerialDescriptor.pushClassAnnotation(new JsonClassDiscriminator(str) { // from class: io.github.alexzhirkevich.compottie.internal.shapes.MergePathsShape$$serializer$annotationImpl$kotlinx_serialization_json_JsonClassDiscriminator$0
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
        MergeMode mergeMode;
        int i;
        String str2;
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        PluginGeneratedSerialDescriptor pluginGeneratedSerialDescriptor = LIZIZ;
        CompositeDecoder compositeDecoderBeginStructure = decoder.beginStructure(pluginGeneratedSerialDescriptor);
        String str3 = null;
        if (compositeDecoderBeginStructure.decodeSequentially()) {
            StringSerializer stringSerializer = StringSerializer.INSTANCE;
            str2 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, stringSerializer, null);
            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, stringSerializer, null);
            zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 2);
            mergeMode = (MergeMode) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, C0EUD.LIZ, null);
            i = 15;
        } else {
            zDecodeBooleanElement = false;
            str = null;
            mergeMode = null;
            i = 0;
            while (true) {
                int iDecodeElementIndex = compositeDecoderBeginStructure.decodeElementIndex(pluginGeneratedSerialDescriptor);
                if (iDecodeElementIndex != -1) {
                    if (iDecodeElementIndex != 0) {
                        if (iDecodeElementIndex != 1) {
                            if (iDecodeElementIndex != 2) {
                                if (iDecodeElementIndex == 3) {
                                    mergeMode = (MergeMode) compositeDecoderBeginStructure.decodeSerializableElement(pluginGeneratedSerialDescriptor, 3, C0EUD.LIZ, mergeMode);
                                    i |= 8;
                                } else {
                                    throw new UnknownFieldException(iDecodeElementIndex);
                                }
                            } else {
                                zDecodeBooleanElement = compositeDecoderBeginStructure.decodeBooleanElement(pluginGeneratedSerialDescriptor, 2);
                                i |= 4;
                            }
                        } else {
                            str = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 1, StringSerializer.INSTANCE, str);
                            i |= 2;
                        }
                    } else {
                        str3 = (String) compositeDecoderBeginStructure.decodeNullableSerializableElement(pluginGeneratedSerialDescriptor, 0, StringSerializer.INSTANCE, str3);
                        i |= 1;
                    }
                } else {
                    str2 = str3;
                    break;
                }
            }
        }
        compositeDecoderBeginStructure.endStructure(pluginGeneratedSerialDescriptor);
        return new MergePathsShape(i, str2, str, zDecodeBooleanElement, mergeMode);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005c  */
    @Override // kotlinx.serialization.SerializationStrategy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void serialize(kotlinx.serialization.encoding.Encoder r7, java.lang.Object r8) {
        /*
            r6 = this;
            io.github.alexzhirkevich.compottie.internal.shapes.MergePathsShape r8 = (io.github.alexzhirkevich.compottie.internal.shapes.MergePathsShape) r8
            java.lang.String r0 = "encoder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "value"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlinx.serialization.internal.PluginGeneratedSerialDescriptor r4 = io.github.alexzhirkevich.compottie.internal.shapes.MergePathsShape$$serializer.LIZIZ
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
            r3 = 3
            boolean r0 = r5.shouldEncodeElementDefault(r4, r3)
            if (r0 != 0) goto L5c
            byte r1 = r8.LIZLLL
            io.github.alexzhirkevich.compottie.internal.shapes.MergeMode$Companion r0 = io.github.alexzhirkevich.compottie.internal.shapes.MergeMode.Companion
            r0.getClass()
            byte r0 = io.github.alexzhirkevich.compottie.internal.shapes.MergeMode.LIZIZ
            if (r1 != r0) goto L5c
        L58:
            r5.endStructure(r4)
            return
        L5c:
            X.0EUD r2 = X.C0EUD.LIZ
            byte r1 = r8.LIZLLL
            io.github.alexzhirkevich.compottie.internal.shapes.MergeMode r0 = new io.github.alexzhirkevich.compottie.internal.shapes.MergeMode
            r0.<init>(r1)
            r5.encodeSerializableElement(r4, r3, r2, r0)
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: io.github.alexzhirkevich.compottie.internal.shapes.MergePathsShape$$serializer.serialize(kotlinx.serialization.encoding.Encoder, java.lang.Object):void");
    }
}
