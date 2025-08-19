package kotlinx.serialization;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.reflect.KClass;
import kotlinx.serialization.SealedClassSerializer;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.encoding.CompositeDecoder;
import kotlinx.serialization.encoding.Encoder;
import kotlinx.serialization.internal.AbstractPolymorphicSerializer;

/* loaded from: classes17.dex */
public final class SealedClassSerializer<T> extends AbstractPolymorphicSerializer<T> {
    public List<? extends Annotation> _annotations;
    public final KClass<T> baseClass;
    public final Map<KClass<? extends T>, KSerializer<? extends T>> class2Serializer;
    public final Lazy descriptor$delegate;
    public final Map<String, KSerializer<? extends T>> serialName2Serializer;

    @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
    public KClass<T> getBaseClass() {
        return this.baseClass;
    }

    @Override // kotlinx.serialization.KSerializer, kotlinx.serialization.SerializationStrategy, kotlinx.serialization.DeserializationStrategy
    public SerialDescriptor getDescriptor() {
        return (SerialDescriptor) this.descriptor$delegate.getValue();
    }

    public static final SerialDescriptor descriptor_delegate$lambda$3(String serialName, final SealedClassSerializer this$0) {
        Intrinsics.checkNotNullParameter(serialName, "$serialName");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        return SerialDescriptorsKt.buildSerialDescriptor(serialName, PolymorphicKind.SEALED.INSTANCE, new SerialDescriptor[0], new Function1() { // from class: X.0bHG
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SealedClassSerializer.descriptor_delegate$lambda$3$lambda$2(this.a, (ClassSerialDescriptorBuilder) obj);
            }
        });
    }

    @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
    public DeserializationStrategy<T> findPolymorphicSerializerOrNull(CompositeDecoder decoder, String str) {
        Intrinsics.checkNotNullParameter(decoder, "decoder");
        KSerializer<? extends T> kSerializer = this.serialName2Serializer.get(str);
        if (kSerializer == null) {
            return super.findPolymorphicSerializerOrNull(decoder, str);
        }
        return kSerializer;
    }

    public static final Unit descriptor_delegate$lambda$3$lambda$2$lambda$1(SealedClassSerializer this$0, ClassSerialDescriptorBuilder buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        for (Map.Entry<String, KSerializer<? extends T>> entry : this$0.serialName2Serializer.entrySet()) {
            ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, entry.getKey(), entry.getValue().getDescriptor(), null, false, 12, null);
        }
        return Unit.INSTANCE;
    }

    @Override // kotlinx.serialization.internal.AbstractPolymorphicSerializer
    public SerializationStrategy<T> findPolymorphicSerializerOrNull(Encoder encoder, T value) {
        Intrinsics.checkNotNullParameter(encoder, "encoder");
        Intrinsics.checkNotNullParameter(value, "value");
        KSerializer<? extends T> kSerializer = this.class2Serializer.get(Reflection.getOrCreateKotlinClass(value.getClass()));
        if (kSerializer == null) {
            SerializationStrategy<T> serializationStrategyFindPolymorphicSerializerOrNull = super.findPolymorphicSerializerOrNull(encoder, (Encoder) value);
            if (serializationStrategyFindPolymorphicSerializerOrNull == null) {
                return null;
            }
            return serializationStrategyFindPolymorphicSerializerOrNull;
        }
        return kSerializer;
    }

    public static final Unit descriptor_delegate$lambda$3$lambda$2(final SealedClassSerializer this$0, ClassSerialDescriptorBuilder buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, "type", BuiltinSerializersKt.serializer(StringCompanionObject.INSTANCE).getDescriptor(), null, false, 12, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("kotlinx.serialization.Sealed<");
        sb.append(this$0.getBaseClass().getSimpleName());
        sb.append('>');
        ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, "value", SerialDescriptorsKt.buildSerialDescriptor(StringBuilderCache.release(sb), SerialKind.CONTEXTUAL.INSTANCE, new SerialDescriptor[0], new Function1() { // from class: X.0bHF
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SealedClassSerializer.descriptor_delegate$lambda$3$lambda$2$lambda$1(this.a, (ClassSerialDescriptorBuilder) obj);
            }
        }), null, false, 12, null);
        buildSerialDescriptor.setAnnotations(this$0._annotations);
        return Unit.INSTANCE;
    }

    public SealedClassSerializer(final String serialName, KClass<T> baseClass, KClass<? extends T>[] subclasses, KSerializer<? extends T>[] subclassSerializers) {
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(subclasses, "subclasses");
        Intrinsics.checkNotNullParameter(subclassSerializers, "subclassSerializers");
        this.baseClass = baseClass;
        this._annotations = CollectionsKt__CollectionsKt.emptyList();
        this.descriptor$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: X.0bHH
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return SealedClassSerializer.descriptor_delegate$lambda$3(serialName, this);
            }
        });
        if (subclasses.length == subclassSerializers.length) {
            Map<KClass<? extends T>, KSerializer<? extends T>> map = MapsKt__MapsKt.toMap(ArraysKt___ArraysKt.zip(subclasses, subclassSerializers));
            this.class2Serializer = map;
            final Set<Map.Entry<KClass<? extends T>, KSerializer<? extends T>>> setEntrySet = map.entrySet();
            Grouping<Map.Entry<? extends KClass<? extends T>, ? extends KSerializer<? extends T>>, String> grouping = new Grouping<Map.Entry<? extends KClass<? extends T>, ? extends KSerializer<? extends T>>, String>() { // from class: kotlinx.serialization.SealedClassSerializer$special$$inlined$groupingBy$1
                @Override // kotlin.collections.Grouping
                public Iterator<Map.Entry<? extends KClass<? extends T>, ? extends KSerializer<? extends T>>> sourceIterator() {
                    return setEntrySet.iterator();
                }

                @Override // kotlin.collections.Grouping
                public String keyOf(Map.Entry<? extends KClass<? extends T>, ? extends KSerializer<? extends T>> entry) {
                    return entry.getValue().getDescriptor().getSerialName();
                }
            };
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<Map.Entry<? extends KClass<? extends Map.Entry<? extends KClass<? extends T>, ? extends KSerializer<? extends T>>>, ? extends KSerializer<? extends Map.Entry<? extends KClass<? extends T>, ? extends KSerializer<? extends T>>>>> itSourceIterator = grouping.sourceIterator();
            while (itSourceIterator.hasNext()) {
                Map.Entry<? extends KClass<? extends Map.Entry<? extends KClass<? extends T>, ? extends KSerializer<? extends T>>>, ? extends KSerializer<? extends Map.Entry<? extends KClass<? extends T>, ? extends KSerializer<? extends T>>>> next = itSourceIterator.next();
                Object objKeyOf = grouping.keyOf(next);
                Object obj = linkedHashMap.get(objKeyOf);
                if (obj == null) {
                    linkedHashMap.containsKey(objKeyOf);
                }
                Map.Entry<? extends KClass<? extends Map.Entry<? extends KClass<? extends T>, ? extends KSerializer<? extends T>>>, ? extends KSerializer<? extends Map.Entry<? extends KClass<? extends T>, ? extends KSerializer<? extends T>>>> entry = next;
                Map.Entry entry2 = (Map.Entry) obj;
                String str = (String) objKeyOf;
                if (entry2 == null) {
                    linkedHashMap.put(objKeyOf, entry);
                } else {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Multiple sealed subclasses of '");
                    sb.append(getBaseClass());
                    sb.append("' have the same serial name '");
                    sb.append(str);
                    sb.append("': '");
                    sb.append(entry2.getKey());
                    sb.append("', '");
                    sb.append(entry.getKey());
                    sb.append('\'');
                    String strRelease = StringBuilderCache.release(sb);
                    strRelease.toString();
                    throw new IllegalStateException(strRelease);
                }
            }
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
            for (Map.Entry entry3 : linkedHashMap.entrySet()) {
                linkedHashMap2.put(entry3.getKey(), ((Map.Entry) entry3.getValue()).getValue());
            }
            this.serialName2Serializer = linkedHashMap2;
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("All subclasses of sealed class ");
        sb2.append(getBaseClass().getSimpleName());
        sb2.append(" should be marked @Serializable");
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SealedClassSerializer(String serialName, KClass<T> baseClass, KClass<? extends T>[] subclasses, KSerializer<? extends T>[] subclassSerializers, Annotation[] classAnnotations) {
        this(serialName, baseClass, subclasses, subclassSerializers);
        Intrinsics.checkNotNullParameter(serialName, "serialName");
        Intrinsics.checkNotNullParameter(baseClass, "baseClass");
        Intrinsics.checkNotNullParameter(subclasses, "subclasses");
        Intrinsics.checkNotNullParameter(subclassSerializers, "subclassSerializers");
        Intrinsics.checkNotNullParameter(classAnnotations, "classAnnotations");
        this._annotations = ArraysKt___ArraysJvmKt.asList(classAnnotations);
    }
}
