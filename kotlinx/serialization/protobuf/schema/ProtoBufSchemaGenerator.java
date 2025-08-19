package kotlinx.serialization.protobuf.schema;

import com.bytedance.memoryx.StringBuilderCache;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArrayDeque;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ByteCompanionObject;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.serialization.builtins.BuiltinSerializersKt;
import kotlinx.serialization.descriptors.ClassSerialDescriptorBuilder;
import kotlinx.serialization.descriptors.PolymorphicKind;
import kotlinx.serialization.descriptors.PrimitiveKind;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.descriptors.SerialDescriptorKt;
import kotlinx.serialization.descriptors.SerialDescriptorsKt;
import kotlinx.serialization.descriptors.SerialKind;
import kotlinx.serialization.descriptors.StructureKind;
import kotlinx.serialization.protobuf.ProtoIntegerType;
import kotlinx.serialization.protobuf.ProtoNumber;
import kotlinx.serialization.protobuf.ProtoOneOf;
import kotlinx.serialization.protobuf.ProtoPacked;
import kotlinx.serialization.protobuf.ProtoType;
import kotlinx.serialization.protobuf.internal.HelpersKt;
import kotlinx.serialization.protobuf.schema.ProtoBufSchemaGenerator;

/* loaded from: classes17.dex */
public final class ProtoBufSchemaGenerator {
    public static final ProtoBufSchemaGenerator INSTANCE = new ProtoBufSchemaGenerator();
    public static final TypeDefinition SyntheticPolymorphicType = new TypeDefinition(SerialDescriptorsKt.buildClassSerialDescriptor("KotlinxSerializationPolymorphic", new SerialDescriptor[0], new Function1() { // from class: X.0bI1
        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ProtoBufSchemaGenerator.SyntheticPolymorphicType$lambda$30((ClassSerialDescriptorBuilder) obj);
        }
    }), true, "polymorphic types", null, 0 == true ? 1 : 0, 24, 0 == true ? 1 : 0);
    public static final Regex IDENTIFIER_REGEX = new Regex("[A-Za-z][A-Za-z0-9_]*");

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ProtoIntegerType.values().length];
            try {
                iArr[ProtoIntegerType.DEFAULT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ProtoIntegerType.SIGNED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ProtoIntegerType.FIXED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public static final class NotNullSerialDescriptor implements SerialDescriptor {
        public final boolean isNullable;
        public final SerialDescriptor original;

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public List<Annotation> getAnnotations() {
            return this.original.getAnnotations();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public List<Annotation> getElementAnnotations(int i) {
            return this.original.getElementAnnotations(i);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public SerialDescriptor getElementDescriptor(int i) {
            return this.original.getElementDescriptor(i);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public int getElementIndex(String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.original.getElementIndex(name);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public String getElementName(int i) {
            return this.original.getElementName(i);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public int getElementsCount() {
            return this.original.getElementsCount();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public SerialKind getKind() {
            return this.original.getKind();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public String getSerialName() {
            return this.original.getSerialName();
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public boolean isElementOptional(int i) {
            return this.original.isElementOptional(i);
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public boolean isInline() {
            return this.original.isInline();
        }

        public final SerialDescriptor getOriginal() {
            return this.original;
        }

        @Override // kotlinx.serialization.descriptors.SerialDescriptor
        public boolean isNullable() {
            return this.isNullable;
        }

        public NotNullSerialDescriptor(SerialDescriptor original) {
            Intrinsics.checkNotNullParameter(original, "original");
            this.original = original;
        }
    }

    public static final class TypeDefinition {
        public final String ability;
        public final String containingMessageName;
        public final SerialDescriptor descriptor;
        public final String fieldName;
        public final boolean isSynthetic;

        public static /* synthetic */ TypeDefinition copy$default(TypeDefinition typeDefinition, SerialDescriptor serialDescriptor, boolean z, String str, String str2, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                serialDescriptor = typeDefinition.descriptor;
            }
            if ((i & 2) != 0) {
                z = typeDefinition.isSynthetic;
            }
            if ((i & 4) != 0) {
                str = typeDefinition.ability;
            }
            if ((i & 8) != 0) {
                str2 = typeDefinition.containingMessageName;
            }
            if ((i & 16) != 0) {
                str3 = typeDefinition.fieldName;
            }
            return typeDefinition.copy(serialDescriptor, z, str, str2, str3);
        }

        public final TypeDefinition copy(SerialDescriptor descriptor, boolean z, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            return new TypeDefinition(descriptor, z, str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TypeDefinition)) {
                return false;
            }
            TypeDefinition typeDefinition = (TypeDefinition) obj;
            return Intrinsics.areEqual(this.descriptor, typeDefinition.descriptor) && this.isSynthetic == typeDefinition.isSynthetic && Intrinsics.areEqual(this.ability, typeDefinition.ability) && Intrinsics.areEqual(this.containingMessageName, typeDefinition.containingMessageName) && Intrinsics.areEqual(this.fieldName, typeDefinition.fieldName);
        }

        public int hashCode() {
            int iHashCode = ((this.descriptor.hashCode() * 31) + (this.isSynthetic ? 1231 : 1237)) * 31;
            String str = this.ability;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.containingMessageName;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.fieldName;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TypeDefinition(descriptor=");
            sb.append(this.descriptor);
            sb.append(", isSynthetic=");
            sb.append(this.isSynthetic);
            sb.append(", ability=");
            sb.append(this.ability);
            sb.append(", containingMessageName=");
            sb.append(this.containingMessageName);
            sb.append(", fieldName=");
            sb.append(this.fieldName);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getAbility() {
            return this.ability;
        }

        public final String getContainingMessageName() {
            return this.containingMessageName;
        }

        public final SerialDescriptor getDescriptor() {
            return this.descriptor;
        }

        public final String getFieldName() {
            return this.fieldName;
        }

        public final boolean isSynthetic() {
            return this.isSynthetic;
        }

        public TypeDefinition(SerialDescriptor descriptor, boolean z, String str, String str2, String str3) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            this.descriptor = descriptor;
            this.isSynthetic = z;
            this.ability = str;
            this.containingMessageName = str2;
            this.fieldName = str3;
        }

        public /* synthetic */ TypeDefinition(SerialDescriptor serialDescriptor, boolean z, String str, String str2, String str3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(serialDescriptor, (i & 2) != 0 ? false : z, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : str2, (i & 16) == 0 ? str3 : null);
        }
    }

    private final NotNullSerialDescriptor getNotNull(SerialDescriptor serialDescriptor) {
        return new NotNullSerialDescriptor(serialDescriptor);
    }

    private final String getProtobufEnumElementName(SerialDescriptor serialDescriptor) {
        return StringsKt__StringsKt.substringAfterLast(serialDescriptor.getSerialName(), '.', serialDescriptor.getSerialName());
    }

    private final boolean isOpenPolymorphic(SerialDescriptor serialDescriptor) {
        return Intrinsics.areEqual(serialDescriptor.getKind(), PolymorphicKind.OPEN.INSTANCE);
    }

    private final boolean isProtobufCollection(SerialDescriptor serialDescriptor) {
        if (!isProtobufRepeated(serialDescriptor) && !isProtobufMap(serialDescriptor)) {
            return false;
        }
        return true;
    }

    private final boolean isProtobufEnum(SerialDescriptor serialDescriptor) {
        return Intrinsics.areEqual(serialDescriptor.getKind(), SerialKind.ENUM.INSTANCE);
    }

    private final boolean isProtobufMessageOrEnum(SerialDescriptor serialDescriptor) {
        if (!isProtobufMessage(serialDescriptor) && !isProtobufEnum(serialDescriptor)) {
            return false;
        }
        return true;
    }

    private final boolean isProtobufNamedType(SerialDescriptor serialDescriptor) {
        if (!isProtobufMessageOrEnum(serialDescriptor) && !isProtobufScalar(serialDescriptor)) {
            return false;
        }
        return true;
    }

    private final boolean isSealedPolymorphic(SerialDescriptor serialDescriptor) {
        return Intrinsics.areEqual(serialDescriptor.getKind(), PolymorphicKind.SEALED.INSTANCE);
    }

    public static final Unit SyntheticPolymorphicType$lambda$30$lambda$29(ClassSerialDescriptorBuilder buildSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildSerialDescriptor, "$this$buildSerialDescriptor");
        ClassSerialDescriptorBuilder.element$default(buildSerialDescriptor, "0", BuiltinSerializersKt.serializer(ByteCompanionObject.INSTANCE).getDescriptor(), null, false, 12, null);
        return Unit.INSTANCE;
    }

    public static final String generateProto2SchemaText$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid option name '");
        sb.append(it);
        sb.append('\'');
        return StringBuilderCache.release(sb);
    }

    public static final String generateSchemaText$lambda$1$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Incorrect protobuf package name '");
        sb.append(it);
        sb.append('\'');
        return StringBuilderCache.release(sb);
    }

    private final String getMessageOrEnumName(SerialDescriptor serialDescriptor) {
        return StringsKt__StringsKt.removeSuffix(StringsKt__StringsKt.substringAfterLast(serialDescriptor.getSerialName(), '.', serialDescriptor.getSerialName()), (CharSequence) "?");
    }

    private final boolean isProtobufMap(SerialDescriptor serialDescriptor) {
        if (!Intrinsics.areEqual(serialDescriptor.getKind(), StructureKind.MAP.INSTANCE) || !isValidMapKey(serialDescriptor.getElementDescriptor(0))) {
            return false;
        }
        return true;
    }

    private final String removeLineBreaks(String str) {
        return StringsKt__StringsJVMKt.replace$default(StringsKt__StringsJVMKt.replace$default(str, '\n', ' ', false, 4, (Object) null), '\r', ' ', false, 4, (Object) null);
    }

    public static final Unit SyntheticPolymorphicType$lambda$30(ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "type", SerialDescriptorsKt.PrimitiveSerialDescriptor("typeDescriptor", PrimitiveKind.STRING.INSTANCE), null, false, 12, null);
        ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "value", SerialDescriptorsKt.buildSerialDescriptor("valueDescriptor", StructureKind.LIST.INSTANCE, new SerialDescriptor[0], new Function1() { // from class: X.0bI0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProtoBufSchemaGenerator.SyntheticPolymorphicType$lambda$30$lambda$29((ClassSerialDescriptorBuilder) obj);
            }
        }), null, false, 12, null);
        return Unit.INSTANCE;
    }

    private final boolean isProtobufMessage(SerialDescriptor serialDescriptor) {
        if (!Intrinsics.areEqual(serialDescriptor.getKind(), StructureKind.CLASS.INSTANCE) && !Intrinsics.areEqual(serialDescriptor.getKind(), StructureKind.OBJECT.INSTANCE) && !Intrinsics.areEqual(serialDescriptor.getKind(), PolymorphicKind.SEALED.INSTANCE) && !Intrinsics.areEqual(serialDescriptor.getKind(), PolymorphicKind.OPEN.INSTANCE)) {
            return false;
        }
        return true;
    }

    private final boolean isProtobufRepeated(SerialDescriptor serialDescriptor) {
        if ((!Intrinsics.areEqual(serialDescriptor.getKind(), StructureKind.LIST.INSTANCE) || Intrinsics.areEqual(serialDescriptor.getElementDescriptor(0).getKind(), PrimitiveKind.BYTE.INSTANCE)) && (!Intrinsics.areEqual(serialDescriptor.getKind(), StructureKind.MAP.INSTANCE) || isValidMapKey(serialDescriptor.getElementDescriptor(0)))) {
            return false;
        }
        return true;
    }

    private final boolean isProtobufScalar(SerialDescriptor serialDescriptor) {
        if (!(serialDescriptor.getKind() instanceof PrimitiveKind) && ((!(serialDescriptor.getKind() instanceof StructureKind.LIST) || serialDescriptor.getElementDescriptor(0).getKind() != PrimitiveKind.BYTE.INSTANCE) && !Intrinsics.areEqual(serialDescriptor.getKind(), SerialKind.CONTEXTUAL.INSTANCE))) {
            return false;
        }
        return true;
    }

    private final boolean isValidMapKey(SerialDescriptor serialDescriptor) {
        if (!Intrinsics.areEqual(serialDescriptor.getKind(), PrimitiveKind.INT.INSTANCE) && !Intrinsics.areEqual(serialDescriptor.getKind(), PrimitiveKind.LONG.INSTANCE) && !Intrinsics.areEqual(serialDescriptor.getKind(), PrimitiveKind.BOOLEAN.INSTANCE) && !Intrinsics.areEqual(serialDescriptor.getKind(), PrimitiveKind.STRING.INSTANCE)) {
            return false;
        }
        return true;
    }

    private final void checkDoubles(List<? extends SerialDescriptor> list) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList2.add(INSTANCE.getMessageOrEnumName((SerialDescriptor) it.next()));
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            if (!linkedHashSet.add(next)) {
                arrayList.add(next);
            }
        }
        if (!(!arrayList.isEmpty())) {
            return;
        }
        throw new IllegalArgumentException("Serial names of the following types are duplicated: " + arrayList);
    }

    public static final String generateMessageField$lambda$13(TypeDefinition parentType, int i) {
        Intrinsics.checkNotNullParameter(parentType, "$parentType");
        return parentType.getDescriptor().getElementName(i);
    }

    public static final List generateMessageField$lambda$22$lambda$17(SerialDescriptor desc, int i) {
        Intrinsics.checkNotNullParameter(desc, "$desc");
        return desc.getAnnotations();
    }

    public static final String generateMessageField$lambda$22$lambda$21(SerialDescriptor desc, int i) {
        Intrinsics.checkNotNullParameter(desc, "$desc");
        return desc.getElementName(0);
    }

    public static final List generateMessageField$lambda$9(TypeDefinition parentType, int i) {
        Intrinsics.checkNotNullParameter(parentType, "$parentType");
        return parentType.getDescriptor().getElementAnnotations(i);
    }

    private final String protobufTypeName(SerialDescriptor serialDescriptor, List<? extends Annotation> list) {
        if (isProtobufScalar(serialDescriptor)) {
            return scalarTypeName(serialDescriptor, list);
        }
        return getMessageOrEnumName(serialDescriptor);
    }

    private final void checkIsValidIdentifier(String str, Function0<String> function0) {
        if (IDENTIFIER_REGEX.matches(str)) {
        } else {
            throw new IllegalArgumentException(function0.invoke());
        }
    }

    public static final Unit createNestedCollectionType$lambda$32(SerialDescriptor elementDescriptor, ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
        Intrinsics.checkNotNullParameter(elementDescriptor, "$elementDescriptor");
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "value", INSTANCE.getNotNull(elementDescriptor), null, false, 12, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final TypeDefinition generateMessageField$lambda$11(TypeDefinition parentType, int i) {
        Intrinsics.checkNotNullParameter(parentType, "$parentType");
        return new TypeDefinition(parentType.getDescriptor().getElementDescriptor(i), false, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 30, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final TypeDefinition generateMessageField$lambda$22$lambda$19(SerialDescriptor desc, int i) {
        Intrinsics.checkNotNullParameter(desc, "$desc");
        return new TypeDefinition((SerialDescriptor) CollectionsKt___CollectionsKt.single(SerialDescriptorKt.getElementDescriptors(desc)), false, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 30, 0 == true ? 1 : 0);
    }

    public static final Unit createLegacyMapType$lambda$31(SerialDescriptor fieldDescriptor, ClassSerialDescriptorBuilder buildClassSerialDescriptor) {
        Intrinsics.checkNotNullParameter(fieldDescriptor, "$fieldDescriptor");
        Intrinsics.checkNotNullParameter(buildClassSerialDescriptor, "$this$buildClassSerialDescriptor");
        ProtoBufSchemaGenerator protoBufSchemaGenerator = INSTANCE;
        ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "key", protoBufSchemaGenerator.getNotNull(fieldDescriptor.getElementDescriptor(0)), null, false, 12, null);
        ClassSerialDescriptorBuilder.element$default(buildClassSerialDescriptor, "value", protoBufSchemaGenerator.getNotNull(fieldDescriptor.getElementDescriptor(1)), null, false, 12, null);
        return Unit.INSTANCE;
    }

    public static final String generateEnum$lambda$25(String enumName, SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(enumName, "$enumName");
        Intrinsics.checkNotNullParameter(enumDescriptor, "$enumDescriptor");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid name for the enum in protobuf schema '");
        sb.append(enumName);
        sb.append("'. Serial name of the enum class '");
        sb.append(enumDescriptor.getSerialName());
        sb.append('\'');
        return StringBuilderCache.release(sb);
    }

    public static final String generateEnum$lambda$27$lambda$26(String elementName, SerialDescriptor enumDescriptor) {
        Intrinsics.checkNotNullParameter(elementName, "$elementName");
        Intrinsics.checkNotNullParameter(enumDescriptor, "$enumDescriptor");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The enum element name '");
        sb.append(elementName);
        sb.append("' is invalid in the protobuf schema. Serial name of the enum class '");
        sb.append(enumDescriptor.getSerialName());
        sb.append('\'');
        return StringBuilderCache.release(sb);
    }

    public static final String generateMessage$lambda$8(String messageName, SerialDescriptor messageDescriptor) {
        Intrinsics.checkNotNullParameter(messageName, "$messageName");
        Intrinsics.checkNotNullParameter(messageDescriptor, "$messageDescriptor");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid name for the message in protobuf schema '");
        sb.append(messageName);
        sb.append("'. Serial name of the class '");
        sb.append(messageDescriptor.getSerialName());
        sb.append('\'');
        return StringBuilderCache.release(sb);
    }

    public static final int generateMessageField$lambda$12(TypeDefinition parentType, int i) {
        Intrinsics.checkNotNullParameter(parentType, "$parentType");
        List<Annotation> elementAnnotations = parentType.getDescriptor().getElementAnnotations(i);
        ArrayList arrayList = new ArrayList();
        for (Object obj : elementAnnotations) {
            if (obj instanceof ProtoNumber) {
                arrayList.add(obj);
            }
        }
        ProtoNumber protoNumber = (ProtoNumber) CollectionsKt___CollectionsKt.singleOrNull((List) arrayList);
        if (protoNumber != null) {
            return protoNumber.number();
        }
        return i + 1;
    }

    public static final int generateMessageField$lambda$22$lambda$20(SerialDescriptor desc, int i) {
        Intrinsics.checkNotNullParameter(desc, "$desc");
        List<Annotation> elementAnnotations = desc.getElementAnnotations(0);
        ArrayList arrayList = new ArrayList();
        for (Object obj : elementAnnotations) {
            if (obj instanceof ProtoNumber) {
                arrayList.add(obj);
            }
        }
        ProtoNumber protoNumber = (ProtoNumber) CollectionsKt___CollectionsKt.singleOrNull((List) arrayList);
        if (protoNumber != null) {
            return protoNumber.number();
        }
        return i + 1;
    }

    private final boolean isChildOneOfMessage(SerialDescriptor serialDescriptor, int i) {
        if (isSealedPolymorphic(serialDescriptor.getElementDescriptor(i))) {
            List<Annotation> elementAnnotations = serialDescriptor.getElementAnnotations(i);
            if (!(elementAnnotations instanceof Collection) || !elementAnnotations.isEmpty()) {
                Iterator<T> it = elementAnnotations.iterator();
                while (it.hasNext()) {
                    if (it.next() instanceof ProtoOneOf) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final void checkIsValidFullIdentifier(String str, Function1<? super String, String> function1) {
        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new char[]{'.'}, false, 0, 6, (Object) null);
        if ((listSplit$default instanceof Collection) && listSplit$default.isEmpty()) {
            return;
        }
        Iterator it = listSplit$default.iterator();
        while (it.hasNext()) {
            if (!IDENTIFIER_REGEX.matches((String) it.next())) {
                throw new IllegalArgumentException(function1.invoke(str));
            }
        }
    }

    private final void generateEnum(StringBuilder sb, TypeDefinition typeDefinition) {
        final SerialDescriptor descriptor = typeDefinition.getDescriptor();
        final String messageOrEnumName = getMessageOrEnumName(descriptor);
        checkIsValidIdentifier(messageOrEnumName, new Function0() { // from class: X.0bHx
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ProtoBufSchemaGenerator.generateEnum$lambda$25(messageOrEnumName, descriptor);
            }
        });
        String strRemoveLineBreaks = removeLineBreaks(descriptor.getSerialName());
        if (!Intrinsics.areEqual(strRemoveLineBreaks, messageOrEnumName)) {
            sb.append("// serial name '");
            sb.append(strRemoveLineBreaks);
            sb.append('\'');
            sb.append('\n');
        }
        sb.append("enum ");
        sb.append(messageOrEnumName);
        sb.append(" {");
        sb.append('\n');
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        int iNumber = 0;
        for (SerialDescriptor serialDescriptor : SerialDescriptorKt.getElementDescriptors(descriptor)) {
            int i = iNumber + 1;
            if (iNumber < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ProtoBufSchemaGenerator protoBufSchemaGenerator = INSTANCE;
            final String protobufEnumElementName = protoBufSchemaGenerator.getProtobufEnumElementName(serialDescriptor);
            protoBufSchemaGenerator.checkIsValidIdentifier(protobufEnumElementName, new Function0() { // from class: X.0bHy
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProtoBufSchemaGenerator.generateEnum$lambda$27$lambda$26(protobufEnumElementName, descriptor);
                }
            });
            List<Annotation> elementAnnotations = descriptor.getElementAnnotations(iNumber);
            ArrayList arrayList = new ArrayList();
            for (Object obj : elementAnnotations) {
                if (obj instanceof ProtoNumber) {
                    arrayList.add(obj);
                }
            }
            ProtoNumber protoNumber = (ProtoNumber) CollectionsKt___CollectionsKt.singleOrNull((List) arrayList);
            if (protoNumber != null) {
                iNumber = protoNumber.number();
            }
            if (!linkedHashSet.add(Integer.valueOf(iNumber))) {
                linkedHashSet2.add(Integer.valueOf(iNumber));
            }
            sb.append("  ");
            sb.append(protobufEnumElementName);
            sb.append(" = ");
            sb.append(iNumber);
            sb.append(';');
            sb.append('\n');
            iNumber = i;
        }
        if (!(!linkedHashSet2.isEmpty())) {
            sb.append('}');
            sb.append('\n');
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("The class with serial name ");
        sb2.append(descriptor.getSerialName());
        sb2.append(" has duplicate elements with numbers ");
        sb2.append(linkedHashSet2);
        throw new IllegalArgumentException(StringBuilderCache.release(sb2));
    }

    private final List<TypeDefinition> generateMessage(StringBuilder sb, TypeDefinition typeDefinition) {
        final String messageOrEnumName;
        final SerialDescriptor descriptor = typeDefinition.getDescriptor();
        if (typeDefinition.isSynthetic()) {
            sb.append("// This message was generated to support ");
            sb.append(typeDefinition.getAbility());
            sb.append(" and does not present in Kotlin.");
            sb.append('\n');
            messageOrEnumName = descriptor.getSerialName();
            if (typeDefinition.getContainingMessageName() != null) {
                sb.append("// Containing message '");
                sb.append(typeDefinition.getContainingMessageName());
                sb.append("', field '");
                sb.append(typeDefinition.getFieldName());
                sb.append('\'');
                sb.append('\n');
            }
        } else {
            messageOrEnumName = getMessageOrEnumName(descriptor);
            checkIsValidIdentifier(messageOrEnumName, new Function0() { // from class: X.0bHz
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProtoBufSchemaGenerator.generateMessage$lambda$8(messageOrEnumName, descriptor);
                }
            });
            String strRemoveLineBreaks = removeLineBreaks(descriptor.getSerialName());
            if (!Intrinsics.areEqual(strRemoveLineBreaks, messageOrEnumName)) {
                sb.append("// serial name '");
                sb.append(strRemoveLineBreaks);
                sb.append('\'');
                sb.append('\n');
            }
        }
        sb.append("message ");
        sb.append(messageOrEnumName);
        sb.append(" {");
        sb.append('\n');
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList = new ArrayList();
        generateMessageField$default(this, sb, messageOrEnumName, typeDefinition, arrayList, linkedHashSet, 0, null, null, null, null, false, 1008, null);
        sb.append('}');
        sb.append('\n');
        return arrayList;
    }

    private final String scalarTypeName(SerialDescriptor serialDescriptor, List<? extends Annotation> list) {
        ProtoIntegerType protoIntegerTypeType;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (obj instanceof ProtoType) {
                arrayList.add(obj);
            }
        }
        ProtoType protoType = (ProtoType) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        if (protoType == null || (protoIntegerTypeType = protoType.type()) == null) {
            protoIntegerTypeType = ProtoIntegerType.DEFAULT;
        }
        if (Intrinsics.areEqual(serialDescriptor.getKind(), SerialKind.CONTEXTUAL.INSTANCE)) {
            return "bytes";
        }
        if ((serialDescriptor.getKind() instanceof StructureKind.LIST) && Intrinsics.areEqual(serialDescriptor.getElementDescriptor(0).getKind(), PrimitiveKind.BYTE.INSTANCE)) {
            return "bytes";
        }
        SerialKind kind = serialDescriptor.getKind();
        Intrinsics.checkNotNull(kind, "null cannot be cast to non-null type kotlinx.serialization.descriptors.PrimitiveKind");
        if (Intrinsics.areEqual(kind, PrimitiveKind.BOOLEAN.INSTANCE)) {
            return "bool";
        }
        if (!Intrinsics.areEqual(kind, PrimitiveKind.BYTE.INSTANCE) && !Intrinsics.areEqual(kind, PrimitiveKind.CHAR.INSTANCE) && !Intrinsics.areEqual(kind, PrimitiveKind.SHORT.INSTANCE) && !Intrinsics.areEqual(kind, PrimitiveKind.INT.INSTANCE)) {
            if (Intrinsics.areEqual(kind, PrimitiveKind.LONG.INSTANCE)) {
                int i = WhenMappings.$EnumSwitchMapping$0[protoIntegerTypeType.ordinal()];
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            return "fixed64";
                        }
                        throw new NoWhenBranchMatchedException();
                    }
                    return "sint64";
                }
                return "int64";
            }
            if (Intrinsics.areEqual(kind, PrimitiveKind.FLOAT.INSTANCE)) {
                return "float";
            }
            if (Intrinsics.areEqual(kind, PrimitiveKind.DOUBLE.INSTANCE)) {
                return "double";
            }
            if (Intrinsics.areEqual(kind, PrimitiveKind.STRING.INSTANCE)) {
                return "string";
            }
            throw new NoWhenBranchMatchedException();
        }
        int i2 = WhenMappings.$EnumSwitchMapping$0[protoIntegerTypeType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    return "fixed32";
                }
                throw new NoWhenBranchMatchedException();
            }
            return "sint32";
        }
        return "int32";
    }

    public final String generateSchemaText(SerialDescriptor rootDescriptor, String str, Map<String, String> options) {
        Intrinsics.checkNotNullParameter(rootDescriptor, "rootDescriptor");
        Intrinsics.checkNotNullParameter(options, "options");
        return generateSchemaText(CollectionsKt__CollectionsJVMKt.listOf(rootDescriptor), str, options);
    }

    public final String generateSchemaText(List<? extends SerialDescriptor> descriptors, String str, Map<String, String> options) {
        Intrinsics.checkNotNullParameter(descriptors, "descriptors");
        Intrinsics.checkNotNullParameter(options, "options");
        if (str != null) {
            INSTANCE.checkIsValidFullIdentifier(str, new Function1() { // from class: X.0bI2
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProtoBufSchemaGenerator.generateSchemaText$lambda$1$lambda$0((String) obj);
                }
            });
        }
        checkDoubles(descriptors);
        StringBuilder sb = new StringBuilder();
        generateProto2SchemaText(sb, descriptors, str, options);
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    private final TypeDefinition createLegacyMapType(TypeDefinition typeDefinition, int i, String str) {
        SerialDescriptor descriptor = typeDefinition.getDescriptor();
        final SerialDescriptor elementDescriptor = descriptor.getElementDescriptor(i);
        String elementName = descriptor.getElementName(i);
        String messageOrEnumName = getMessageOrEnumName(descriptor);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(messageOrEnumName);
        sb.append('_');
        sb.append(elementName);
        SerialDescriptor serialDescriptorBuildClassSerialDescriptor = SerialDescriptorsKt.buildClassSerialDescriptor(StringBuilderCache.release(sb), new SerialDescriptor[0], new Function1() { // from class: X.0bHu
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProtoBufSchemaGenerator.createLegacyMapType$lambda$31(elementDescriptor, (ClassSerialDescriptorBuilder) obj);
            }
        });
        String containingMessageName = typeDefinition.getContainingMessageName();
        if (containingMessageName != null) {
            messageOrEnumName = containingMessageName;
        }
        String fieldName = typeDefinition.getFieldName();
        if (fieldName != null) {
            elementName = fieldName;
        }
        return new TypeDefinition(serialDescriptorBuildClassSerialDescriptor, true, str, messageOrEnumName, elementName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<TypeDefinition> generateListType(StringBuilder sb, TypeDefinition typeDefinition, int i) {
        TypeDefinition typeDefinitionCreateLegacyMapType;
        SerialDescriptor descriptor = typeDefinition.getDescriptor();
        SerialDescriptor elementDescriptor = descriptor.getElementDescriptor(i);
        SerialDescriptor elementDescriptor2 = elementDescriptor.getElementDescriptor(0);
        if (Intrinsics.areEqual(elementDescriptor.getKind(), StructureKind.LIST.INSTANCE)) {
            if (isProtobufCollection(elementDescriptor2)) {
                typeDefinitionCreateLegacyMapType = createNestedCollectionType(typeDefinition, i, elementDescriptor2, "nested collection in list");
            } else {
                typeDefinitionCreateLegacyMapType = new TypeDefinition(elementDescriptor2, false, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 30, 0 == true ? 1 : 0);
            }
        } else {
            typeDefinitionCreateLegacyMapType = createLegacyMapType(typeDefinition, i, "legacy map");
        }
        SerialDescriptor descriptor2 = typeDefinitionCreateLegacyMapType.getDescriptor();
        if (descriptor2.isNullable()) {
            sb.append("  // WARNING: nullable elements of collections can not be represented in protobuf");
            sb.append('\n');
        }
        generateCollectionAbsenceComment(sb, descriptor, elementDescriptor, i);
        String strProtobufTypeName = protobufTypeName(descriptor2, descriptor.getElementAnnotations(i));
        sb.append("  repeated ");
        sb.append(strProtobufTypeName);
        if (isProtobufMessageOrEnum(descriptor2)) {
            return CollectionsKt__CollectionsJVMKt.listOf(typeDefinitionCreateLegacyMapType);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<TypeDefinition> generateMapType(StringBuilder sb, TypeDefinition typeDefinition, int i) {
        TypeDefinition typeDefinition2;
        SerialDescriptor descriptor = typeDefinition.getDescriptor();
        SerialDescriptor elementDescriptor = descriptor.getElementDescriptor(i);
        SerialDescriptor elementDescriptor2 = elementDescriptor.getElementDescriptor(1);
        if (isProtobufCollection(elementDescriptor2)) {
            typeDefinition2 = createNestedCollectionType(typeDefinition, i, elementDescriptor2, "nested collection in map value");
        } else {
            typeDefinition2 = new TypeDefinition(elementDescriptor2, false, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 30, 0 == true ? 1 : 0);
        }
        SerialDescriptor descriptor2 = typeDefinition2.getDescriptor();
        if (elementDescriptor2.isNullable()) {
            sb.append("  // WARNING: nullable map values can not be represented in protobuf");
            sb.append('\n');
        }
        generateCollectionAbsenceComment(sb, descriptor, elementDescriptor, i);
        String strScalarTypeName = scalarTypeName(elementDescriptor.getElementDescriptor(0), elementDescriptor.getElementAnnotations(0));
        String strProtobufTypeName = protobufTypeName(descriptor2, elementDescriptor.getElementAnnotations(1));
        sb.append("  map<");
        sb.append(strScalarTypeName);
        sb.append(", ");
        sb.append(strProtobufTypeName);
        sb.append(">");
        if (isProtobufMessageOrEnum(descriptor2)) {
            return CollectionsKt__CollectionsJVMKt.listOf(typeDefinition2);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    private final void generateCollectionAbsenceComment(StringBuilder sb, SerialDescriptor serialDescriptor, SerialDescriptor serialDescriptor2, int i) {
        if (!serialDescriptor2.isNullable() && serialDescriptor.isElementOptional(i)) {
            sb.append("  // WARNING: a default value decoded when value is missing");
            sb.append('\n');
        } else if (serialDescriptor2.isNullable() && !serialDescriptor.isElementOptional(i)) {
            sb.append("  // WARNING: an empty collection decoded when a value is missing");
            sb.append('\n');
        } else {
            if (!serialDescriptor2.isNullable() || !serialDescriptor.isElementOptional(i)) {
                return;
            }
            sb.append("  // WARNING: a default value decoded when value is missing");
            sb.append('\n');
        }
    }

    private final TypeDefinition createNestedCollectionType(TypeDefinition typeDefinition, int i, final SerialDescriptor serialDescriptor, String str) {
        SerialDescriptor descriptor = typeDefinition.getDescriptor();
        String elementName = descriptor.getElementName(i);
        String messageOrEnumName = getMessageOrEnumName(descriptor);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(messageOrEnumName);
        sb.append('_');
        sb.append(elementName);
        SerialDescriptor serialDescriptorBuildClassSerialDescriptor = SerialDescriptorsKt.buildClassSerialDescriptor(StringBuilderCache.release(sb), new SerialDescriptor[0], new Function1() { // from class: X.0bHv
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ProtoBufSchemaGenerator.createNestedCollectionType$lambda$32(serialDescriptor, (ClassSerialDescriptorBuilder) obj);
            }
        });
        String containingMessageName = typeDefinition.getContainingMessageName();
        if (containingMessageName != null) {
            messageOrEnumName = containingMessageName;
        }
        String fieldName = typeDefinition.getFieldName();
        if (fieldName != null) {
            elementName = fieldName;
        }
        return new TypeDefinition(serialDescriptorBuildClassSerialDescriptor, true, str, messageOrEnumName, elementName);
    }

    public static final String generateMessageField$lambda$14(String fieldName, boolean z, String messageName, SerialDescriptor messageDescriptor) {
        String str;
        Intrinsics.checkNotNullParameter(fieldName, "$fieldName");
        Intrinsics.checkNotNullParameter(messageName, "$messageName");
        Intrinsics.checkNotNullParameter(messageDescriptor, "$messageDescriptor");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Invalid name of the field '");
        sb.append(fieldName);
        sb.append("' in ");
        if (z) {
            str = "oneof";
        } else {
            str = "";
        }
        sb.append(str);
        sb.append(" message '");
        sb.append(messageName);
        sb.append("' for class with serial name '");
        sb.append(messageDescriptor.getSerialName());
        sb.append('\'');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void generateProto2SchemaText(StringBuilder sb, List<? extends SerialDescriptor> list, String str, Map<String, String> map) {
        sb.append("syntax = \"proto2\";");
        sb.append('\n');
        sb.append('\n');
        if (str != null) {
            sb.append("package ");
            sb.append(str);
            sb.append(';');
            sb.append('\n');
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            String strRemoveLineBreaks = removeLineBreaks(key);
            String strRemoveLineBreaks2 = removeLineBreaks(value);
            checkIsValidFullIdentifier(strRemoveLineBreaks, new Function1() { // from class: X.0bI3
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ProtoBufSchemaGenerator.generateProto2SchemaText$lambda$5((String) obj);
                }
            });
            sb.append("option ");
            sb.append(strRemoveLineBreaks);
            sb.append(" = \"");
            sb.append(strRemoveLineBreaks2);
            sb.append("\";");
            sb.append('\n');
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayDeque arrayDeque = new ArrayDeque();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new TypeDefinition((SerialDescriptor) it.next(), false, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 30, 0 == true ? 1 : 0));
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            arrayDeque.add(it2.next());
        }
        while (!arrayDeque.isEmpty()) {
            TypeDefinition typeDefinition = (TypeDefinition) arrayDeque.removeFirst();
            SerialDescriptor descriptor = typeDefinition.getDescriptor();
            if (linkedHashSet.add(getMessageOrEnumName(descriptor))) {
                sb.append('\n');
                if (isProtobufMessage(descriptor)) {
                    arrayDeque.addAll(generateMessage(sb, typeDefinition));
                } else if (isProtobufEnum(descriptor)) {
                    generateEnum(sb, typeDefinition);
                } else {
                    throw new IllegalStateException("Unrecognized custom type with serial name '" + descriptor.getSerialName() + "' and kind '" + descriptor.getKind() + '\'');
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String protobufTypeName$default(ProtoBufSchemaGenerator protoBufSchemaGenerator, SerialDescriptor serialDescriptor, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        return protoBufSchemaGenerator.protobufTypeName(serialDescriptor, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String scalarTypeName$default(ProtoBufSchemaGenerator protoBufSchemaGenerator, SerialDescriptor serialDescriptor, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            list = CollectionsKt__CollectionsKt.emptyList();
        }
        return protoBufSchemaGenerator.scalarTypeName(serialDescriptor, list);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String generateSchemaText$default(ProtoBufSchemaGenerator protoBufSchemaGenerator, List list, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        return protoBufSchemaGenerator.generateSchemaText((List<? extends SerialDescriptor>) list, str, (Map<String, String>) map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ String generateSchemaText$default(ProtoBufSchemaGenerator protoBufSchemaGenerator, SerialDescriptor serialDescriptor, String str, Map map, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        if ((i & 4) != 0) {
            map = MapsKt__MapsKt.emptyMap();
        }
        return protoBufSchemaGenerator.generateSchemaText(serialDescriptor, str, (Map<String, String>) map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final List<TypeDefinition> generateNamedType(StringBuilder sb, SerialDescriptor serialDescriptor, List<? extends Annotation> list, boolean z, boolean z2, boolean z3, int i) {
        boolean z4;
        List<TypeDefinition> listListOf;
        String messageOrEnumName;
        String str;
        SerialDescriptor elementDescriptor = serialDescriptor;
        while (true) {
            z4 = false;
            if (!elementDescriptor.isInline()) {
                break;
            }
            elementDescriptor = elementDescriptor.getElementDescriptor(0);
        }
        if (z) {
            int i2 = i * 2;
            sb.append(StringsKt__StringsJVMKt.repeat(" ", i2));
            sb.append("// decoded as message with one of these types:");
            sb.append('\n');
            Iterable<SerialDescriptor> elementDescriptors = SerialDescriptorKt.getElementDescriptors(elementDescriptor);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(elementDescriptors, 10));
            Iterator<SerialDescriptor> it = elementDescriptors.iterator();
            while (it.hasNext()) {
                arrayList.add(new TypeDefinition(it.next(), z4, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 30, 0 == true ? 1 : 0));
            }
            listListOf = CollectionsKt___CollectionsKt.toList(arrayList);
            int i3 = 0;
            for (Object obj : listListOf) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                TypeDefinition typeDefinition = (TypeDefinition) obj;
                sb.append(StringsKt__StringsJVMKt.repeat(" ", i2));
                sb.append("//   message ");
                ProtoBufSchemaGenerator protoBufSchemaGenerator = INSTANCE;
                sb.append(protoBufSchemaGenerator.getMessageOrEnumName(typeDefinition.getDescriptor()));
                sb.append(", serial name '");
                sb.append(protoBufSchemaGenerator.removeLineBreaks(typeDefinition.getDescriptor().getSerialName()));
                sb.append('\'');
                sb.append('\n');
                i3 = i4;
            }
            messageOrEnumName = scalarTypeName$default(this, elementDescriptor, null, 1, null);
        } else if (isProtobufScalar(elementDescriptor)) {
            listListOf = CollectionsKt__CollectionsKt.emptyList();
            messageOrEnumName = scalarTypeName(elementDescriptor, list);
        } else if (isOpenPolymorphic(elementDescriptor)) {
            TypeDefinition typeDefinition2 = SyntheticPolymorphicType;
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(typeDefinition2);
            messageOrEnumName = typeDefinition2.getDescriptor().getSerialName();
        } else {
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new TypeDefinition(elementDescriptor, z4, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 30, 0 == true ? 1 : 0));
            messageOrEnumName = getMessageOrEnumName(elementDescriptor);
        }
        if (z2) {
            sb.append(StringsKt__StringsJVMKt.repeat(" ", i * 2));
            sb.append("// WARNING: a default value decoded when value is missing");
            sb.append('\n');
        }
        if (serialDescriptor.isNullable() || z2) {
            z4 = true;
        }
        sb.append(StringsKt__StringsJVMKt.repeat(" ", i * 2));
        if (z3) {
            str = "";
        } else if (z4) {
            str = "optional ";
        } else {
            str = "required ";
        }
        sb.append(str);
        sb.append(messageOrEnumName);
        return listListOf;
    }

    public static /* synthetic */ List generateNamedType$default(ProtoBufSchemaGenerator protoBufSchemaGenerator, StringBuilder sb, SerialDescriptor serialDescriptor, List list, boolean z, boolean z2, boolean z3, int i, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            z3 = false;
        }
        if ((i2 & 32) != 0) {
            i = 1;
        }
        return protoBufSchemaGenerator.generateNamedType(sb, serialDescriptor, list, z, z2, z3, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final void generateMessageField(StringBuilder sb, final String str, TypeDefinition typeDefinition, List<TypeDefinition> list, Set<Integer> set, int i, Function1<? super Integer, ? extends List<? extends Annotation>> function1, Function1<? super Integer, TypeDefinition> function12, Function1<? super Integer, Integer> function13, Function1<? super Integer, String> function14, final boolean z) {
        List<TypeDefinition> listGenerateMapType;
        boolean z2;
        int i2;
        final SerialDescriptor descriptor = typeDefinition.getDescriptor();
        for (int i3 = 0; i3 < i; i3++) {
            final String strInvoke = function14.invoke(Integer.valueOf(i3));
            checkIsValidIdentifier(strInvoke, new Function0() { // from class: X.0bHw
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return ProtoBufSchemaGenerator.generateMessageField$lambda$14(strInvoke, z, str, descriptor);
                }
            });
            SerialDescriptor descriptor2 = function12.invoke(Integer.valueOf(i3)).getDescriptor();
            int iIntValue = function13.invoke(Integer.valueOf(i3)).intValue();
            int i4 = 1;
            if (isChildOneOfMessage(descriptor, i3)) {
                if (!z) {
                    List<SerialDescriptor> list2 = CollectionsKt___CollectionsKt.toList(SerialDescriptorKt.getElementDescriptors(descriptor2.getElementDescriptor(1)));
                    sb.append("  ");
                    sb.append("oneof");
                    sb.append(' ');
                    sb.append(strInvoke);
                    sb.append(" {");
                    sb.append('\n');
                    for (final SerialDescriptor serialDescriptor : list2) {
                        if (serialDescriptor.getElementsCount() == i4) {
                            INSTANCE.generateMessageField(sb, str, new TypeDefinition(serialDescriptor, false, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 30, 0 == true ? 1 : 0), list, set, serialDescriptor.getElementsCount(), new Function1() { // from class: X.0bHp
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ProtoBufSchemaGenerator.generateMessageField$lambda$22$lambda$17(serialDescriptor, ((Integer) obj).intValue());
                                }
                            }, new Function1() { // from class: X.0bHm
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ProtoBufSchemaGenerator.generateMessageField$lambda$22$lambda$19(serialDescriptor, ((Integer) obj).intValue());
                                }
                            }, new Function1() { // from class: X.0bHn
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return Integer.valueOf(ProtoBufSchemaGenerator.generateMessageField$lambda$22$lambda$20(serialDescriptor, ((Integer) obj).intValue()));
                                }
                            }, new Function1() { // from class: X.0bHq
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ProtoBufSchemaGenerator.generateMessageField$lambda$22$lambda$21(serialDescriptor, ((Integer) obj).intValue());
                                }
                            }, true);
                            i4 = 1;
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Implementation of oneOf type ");
                            sb2.append(serialDescriptor.getSerialName());
                            sb2.append(" should contain only 1 element, but get ");
                            sb2.append(serialDescriptor.getElementsCount());
                            String strRelease = StringBuilderCache.release(sb2);
                            strRelease.toString();
                            throw new IllegalArgumentException(strRelease);
                        }
                    }
                    sb.append("  }");
                    sb.append('\n');
                } else {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Cannot have nested oneof in oneof struct: ");
                    sb3.append(str);
                    sb3.append('.');
                    sb3.append(strInvoke);
                    String strRelease2 = StringBuilderCache.release(sb3);
                    strRelease2.toString();
                    throw new IllegalArgumentException(strRelease2);
                }
            } else {
                List<? extends Annotation> listInvoke = function1.invoke(Integer.valueOf(i3));
                boolean zIsProtobufRepeated = isProtobufRepeated(descriptor2);
                if (isProtobufNamedType(descriptor2)) {
                    SerialDescriptor elementDescriptor = descriptor.getElementDescriptor(i3);
                    List<Annotation> elementAnnotations = descriptor.getElementAnnotations(i3);
                    if (isSealedPolymorphic(descriptor) && i3 == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    boolean zIsElementOptional = descriptor.isElementOptional(i3);
                    if (z) {
                        i2 = 2;
                    } else {
                        i2 = 1;
                    }
                    listGenerateMapType = generateNamedType(sb, elementDescriptor, elementAnnotations, z2, zIsElementOptional, z, i2);
                } else if (zIsProtobufRepeated) {
                    listGenerateMapType = generateListType(sb, typeDefinition, i3);
                } else if (isProtobufMap(descriptor2)) {
                    listGenerateMapType = generateMapType(sb, typeDefinition, i3);
                } else {
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Unprocessed message field type with serial name '");
                    sb4.append(descriptor2.getSerialName());
                    sb4.append("' and kind '");
                    sb4.append(descriptor2.getKind());
                    sb4.append('\'');
                    throw new IllegalStateException(StringBuilderCache.release(sb4));
                }
                CollectionsKt__MutableCollectionsKt.addAll(list, listGenerateMapType);
                if (set.add(Integer.valueOf(iIntValue))) {
                    sb.append(' ');
                    sb.append(strInvoke);
                    sb.append(" = ");
                    sb.append(iIntValue);
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : listInvoke) {
                        if (obj instanceof ProtoPacked) {
                            arrayList.add(obj);
                        }
                    }
                    if (CollectionsKt___CollectionsKt.singleOrNull((List) arrayList) != null && zIsProtobufRepeated && HelpersKt.isPackable(descriptor2.getElementDescriptor(0))) {
                        sb.append(" [packed=true];");
                        sb.append('\n');
                    } else {
                        sb.append(';');
                        sb.append('\n');
                    }
                } else {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Field number ");
                    sb5.append(iIntValue);
                    sb5.append(" is repeated in the class with serial name ");
                    sb5.append(descriptor.getSerialName());
                    throw new IllegalArgumentException(StringBuilderCache.release(sb5));
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void generateMessageField$default(ProtoBufSchemaGenerator protoBufSchemaGenerator, StringBuilder sb, String str, final TypeDefinition typeDefinition, List list, Set set, int i, Function1 function1, Function1 function12, Function1 function13, Function1 function14, boolean z, int i2, Object obj) {
        if ((i2 & 16) != 0) {
            i = typeDefinition.getDescriptor().getElementsCount();
        }
        if ((i2 & 32) != 0) {
            function1 = new Function1() { // from class: X.0bHr
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ProtoBufSchemaGenerator.generateMessageField$lambda$9(typeDefinition, ((Integer) obj2).intValue());
                }
            };
        }
        if ((i2 & 64) != 0) {
            function12 = new Function1() { // from class: X.0bHs
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ProtoBufSchemaGenerator.generateMessageField$lambda$11(typeDefinition, ((Integer) obj2).intValue());
                }
            };
        }
        if ((i2 & 128) != 0) {
            function13 = new Function1() { // from class: X.0bHo
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return Integer.valueOf(ProtoBufSchemaGenerator.generateMessageField$lambda$12(typeDefinition, ((Integer) obj2).intValue()));
                }
            };
        }
        if ((i2 & 256) != 0) {
            function14 = new Function1() { // from class: X.0bHt
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ProtoBufSchemaGenerator.generateMessageField$lambda$13(typeDefinition, ((Integer) obj2).intValue());
                }
            };
        }
        if ((i2 & 512) != 0) {
            z = false;
        }
        protoBufSchemaGenerator.generateMessageField(sb, str, typeDefinition, list, set, i, function1, function12, function13, function14, z);
    }
}
