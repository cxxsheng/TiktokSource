package com.google.common.reflect;

import X.AbstractC212719186g;
import X.AbstractC212738186z;
import X.AnonymousClass1869;
import X.C11IO;
import X.C11IP;
import X.C186H;
import X.C212720186h;
import X.C212723186k;
import X.C212735186w;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.Objects;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.base.Predicates;
import com.google.common.collect.AbstractIterator;
import com.google.common.collect.ImmutableList;
import com.google.common.reflect.Types;
import java.io.Serializable;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.atomic.AtomicReference;

/* loaded from: classes39.dex */
public final class Types {
    public static final C212723186k LIZ = new Function<Type, String>() { // from class: X.186k
        @Override // com.google.common.base.Function
        public final String apply(Type type) {
            return Types.JavaVersion.CURRENT.typeName(type);
        }
    };
    public static final Joiner LIZIZ = Joiner.on(", ").useForNull("null");

    public static final class GenericArrayTypeImpl implements GenericArrayType, Serializable {
        public static final long serialVersionUID = 0;
        public final Type componentType;

        @Override // java.lang.reflect.GenericArrayType
        public Type getGenericComponentType() {
            return this.componentType;
        }

        public int hashCode() {
            return this.componentType.hashCode();
        }

        public String toString() {
            String string;
            StringBuilder sb = StringBuilderCache.get();
            Type type = this.componentType;
            C212723186k c212723186k = Types.LIZ;
            if (type instanceof Class) {
                string = ((Class) type).getName();
            } else {
                string = type.toString();
            }
            sb.append(string);
            sb.append("[]");
            return StringBuilderCache.release(sb);
        }

        public GenericArrayTypeImpl(Type type) {
            this.componentType = JavaVersion.CURRENT.usedInGenericType(type);
        }

        public boolean equals(Object obj) {
            if (obj instanceof GenericArrayType) {
                return Objects.equal(getGenericComponentType(), ((GenericArrayType) obj).getGenericComponentType());
            }
            return false;
        }
    }

    public static final class ParameterizedTypeImpl implements ParameterizedType, Serializable {
        public static final long serialVersionUID = 0;
        public final ImmutableList<Type> argumentsList;
        public final Type ownerType;
        public final Class<?> rawType;

        @Override // java.lang.reflect.ParameterizedType
        public Type getOwnerType() {
            return this.ownerType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type getRawType() {
            return this.rawType;
        }

        @Override // java.lang.reflect.ParameterizedType
        public Type[] getActualTypeArguments() {
            ImmutableList<Type> immutableList = this.argumentsList;
            C212723186k c212723186k = Types.LIZ;
            return (Type[]) immutableList.toArray(new Type[immutableList.size()]);
        }

        public int hashCode() {
            int iHashCode;
            Type type = this.ownerType;
            if (type == null) {
                iHashCode = 0;
            } else {
                iHashCode = type.hashCode();
            }
            return (iHashCode ^ this.argumentsList.hashCode()) ^ this.rawType.hashCode();
        }

        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (this.ownerType != null) {
                JavaVersion javaVersion = JavaVersion.CURRENT;
                if (javaVersion.jdkTypeDuplicatesOwnerName()) {
                    sb.append(javaVersion.typeName(this.ownerType));
                    sb.append('.');
                }
            }
            sb.append(this.rawType.getName());
            sb.append('<');
            Joiner joiner = Types.LIZIZ;
            final ImmutableList<Type> immutableList = this.argumentsList;
            C212723186k c212723186k = Types.LIZ;
            Preconditions.checkNotNull(immutableList);
            Preconditions.checkNotNull(c212723186k);
            sb.append(joiner.join(new AbstractC212719186g<Object>() { // from class: X.186i
                public final /* synthetic */ Function c = Types.LIZ;

                @Override // java.lang.Iterable
                public final Iterator<Object> iterator() {
                    Iterator it = immutableList.iterator();
                    Function function = this.c;
                    Preconditions.checkNotNull(function);
                    return new C185W(it, function);
                }
            }));
            sb.append('>');
            return sb.toString();
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof ParameterizedType)) {
                return false;
            }
            ParameterizedType parameterizedType = (ParameterizedType) obj;
            if (!getRawType().equals(parameterizedType.getRawType()) || !Objects.equal(getOwnerType(), parameterizedType.getOwnerType()) || !Arrays.equals(getActualTypeArguments(), parameterizedType.getActualTypeArguments())) {
                return false;
            }
            return true;
        }

        public ParameterizedTypeImpl(Type type, Class<?> cls, Type[] typeArr) {
            boolean z;
            Preconditions.checkNotNull(cls);
            if (typeArr.length == cls.getTypeParameters().length) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkArgument(z);
            Types.LIZ("type parameter", typeArr);
            this.ownerType = type;
            this.rawType = cls;
            this.argumentsList = JavaVersion.CURRENT.usedInGenericType(typeArr);
        }
    }

    /* JADX WARN: Enum visitor error
    jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'OWNED_BY_ENCLOSING_CLASS' uses external variables
    	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
    	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
    	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
    	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
    	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
     */
    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    public static abstract class ClassOwnership {
        public static final /* synthetic */ ClassOwnership[] $VALUES;
        public static final ClassOwnership JVM_BEHAVIOR;
        public static final ClassOwnership LOCAL_CLASS_HAS_NO_OWNER;
        public static final ClassOwnership OWNED_BY_ENCLOSING_CLASS;

        public ClassOwnership() {
            throw null;
        }

        public abstract Class<?> getOwnerType(Class<?> cls);

        public static ClassOwnership[] values() {
            return (ClassOwnership[]) $VALUES.clone();
        }

        static {
            int i = 0;
            ClassOwnership classOwnership = new ClassOwnership("OWNED_BY_ENCLOSING_CLASS", i) { // from class: com.google.common.reflect.Types.ClassOwnership.1
                @Override // com.google.common.reflect.Types.ClassOwnership
                public Class<?> getOwnerType(Class<?> cls) {
                    return cls.getEnclosingClass();
                }
            };
            OWNED_BY_ENCLOSING_CLASS = classOwnership;
            ClassOwnership classOwnership2 = new ClassOwnership("LOCAL_CLASS_HAS_NO_OWNER", 1) { // from class: com.google.common.reflect.Types.ClassOwnership.2
                @Override // com.google.common.reflect.Types.ClassOwnership
                public Class<?> getOwnerType(Class<?> cls) {
                    if (cls.isLocalClass()) {
                        return null;
                    }
                    return cls.getEnclosingClass();
                }
            };
            LOCAL_CLASS_HAS_NO_OWNER = classOwnership2;
            $VALUES = new ClassOwnership[]{classOwnership, classOwnership2};
            new C11IO<String>() { // from class: X.11IP
            };
            ParameterizedType parameterizedType = (ParameterizedType) C11IP.class.getGenericSuperclass();
            ClassOwnership[] classOwnershipArrValues = values();
            int length = classOwnershipArrValues.length;
            while (i < length) {
                ClassOwnership classOwnership3 = classOwnershipArrValues[i];
                if (classOwnership3.getOwnerType(C11IO.class) == parameterizedType.getOwnerType()) {
                    JVM_BEHAVIOR = classOwnership3;
                    return;
                }
                i++;
            }
            throw new AssertionError();
        }

        public static ClassOwnership valueOf(String str) {
            return (ClassOwnership) Enum.valueOf(ClassOwnership.class, str);
        }

        public ClassOwnership(String str, int i, C212723186k c212723186k) {
        }
    }

    public static final class WildcardTypeImpl implements WildcardType, Serializable {
        public static final long serialVersionUID = 0;
        public final ImmutableList<Type> lowerBounds;
        public final ImmutableList<Type> upperBounds;

        public int hashCode() {
            return this.lowerBounds.hashCode() ^ this.upperBounds.hashCode();
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getLowerBounds() {
            ImmutableList<Type> immutableList = this.lowerBounds;
            C212723186k c212723186k = Types.LIZ;
            return (Type[]) immutableList.toArray(new Type[immutableList.size()]);
        }

        @Override // java.lang.reflect.WildcardType
        public Type[] getUpperBounds() {
            ImmutableList<Type> immutableList = this.upperBounds;
            C212723186k c212723186k = Types.LIZ;
            return (Type[]) immutableList.toArray(new Type[immutableList.size()]);
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("?");
            AnonymousClass1869<Type> it = this.lowerBounds.iterator();
            while (it.hasNext()) {
                Type next = it.next();
                sb.append(" super ");
                sb.append(JavaVersion.CURRENT.typeName(next));
            }
            ImmutableList<Type> immutableList = this.upperBounds;
            C212723186k c212723186k = Types.LIZ;
            Predicate predicateNot = Predicates.not(Predicates.equalTo(Object.class));
            Preconditions.checkNotNull(immutableList);
            Preconditions.checkNotNull(predicateNot);
            Iterator<Object> it2 = new C212720186h(immutableList, predicateNot).iterator();
            while (true) {
                AbstractIterator abstractIterator = (AbstractIterator) it2;
                if (abstractIterator.hasNext()) {
                    Type type = (Type) abstractIterator.next();
                    sb.append(" extends ");
                    sb.append(JavaVersion.CURRENT.typeName(type));
                } else {
                    return sb.toString();
                }
            }
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof WildcardType)) {
                return false;
            }
            WildcardType wildcardType = (WildcardType) obj;
            if (!this.lowerBounds.equals(Arrays.asList(wildcardType.getLowerBounds())) || !this.upperBounds.equals(Arrays.asList(wildcardType.getUpperBounds()))) {
                return false;
            }
            return true;
        }

        public WildcardTypeImpl(Type[] typeArr, Type[] typeArr2) {
            Types.LIZ("lower bound for wildcard", typeArr);
            Types.LIZ("upper bound for wildcard", typeArr2);
            JavaVersion javaVersion = JavaVersion.CURRENT;
            this.lowerBounds = javaVersion.usedInGenericType(typeArr);
            this.upperBounds = javaVersion.usedInGenericType(typeArr2);
        }
    }

    public enum JavaVersion {
        JAVA6 { // from class: com.google.common.reflect.Types.JavaVersion.1
            @Override // com.google.common.reflect.Types.JavaVersion
            public GenericArrayType newArrayType(Type type) {
                return new GenericArrayTypeImpl(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type usedInGenericType(Type type) {
                Preconditions.checkNotNull(type);
                if (type instanceof Class) {
                    Class cls = (Class) type;
                    if (cls.isArray()) {
                        return new GenericArrayTypeImpl(cls.getComponentType());
                    }
                    return type;
                }
                return type;
            }
        },
        JAVA7 { // from class: com.google.common.reflect.Types.JavaVersion.2
            @Override // com.google.common.reflect.Types.JavaVersion
            public Type usedInGenericType(Type type) {
                Preconditions.checkNotNull(type);
                return type;
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type newArrayType(Type type) {
                if (type instanceof Class) {
                    C212723186k c212723186k = Types.LIZ;
                    return Array.newInstance((Class<?>) type, 0).getClass();
                }
                return new GenericArrayTypeImpl(type);
            }
        },
        JAVA8 { // from class: com.google.common.reflect.Types.JavaVersion.3
            @Override // com.google.common.reflect.Types.JavaVersion
            public Type newArrayType(Type type) {
                return JavaVersion.JAVA7.newArrayType(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type usedInGenericType(Type type) {
                return JavaVersion.JAVA7.usedInGenericType(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public String typeName(Type type) {
                try {
                    return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(Type.class.getMethod("getTypeName", new Class[0]), type, new Object[0]);
                } catch (IllegalAccessException e) {
                    e = e;
                    throw new RuntimeException(e);
                } catch (NoSuchMethodException unused) {
                    throw new AssertionError("Type.getTypeName should be available in Java 8");
                } catch (InvocationTargetException e2) {
                    e = e2;
                    throw new RuntimeException(e);
                }
            }
        },
        JAVA9 { // from class: com.google.common.reflect.Types.JavaVersion.4
            @Override // com.google.common.reflect.Types.JavaVersion
            public boolean jdkTypeDuplicatesOwnerName() {
                return false;
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type newArrayType(Type type) {
                return JavaVersion.JAVA8.newArrayType(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public String typeName(Type type) {
                return JavaVersion.JAVA8.typeName(type);
            }

            @Override // com.google.common.reflect.Types.JavaVersion
            public Type usedInGenericType(Type type) {
                return JavaVersion.JAVA8.usedInGenericType(type);
            }
        };

        public static final JavaVersion CURRENT;

        JavaVersion() {
            throw null;
        }

        public boolean jdkTypeDuplicatesOwnerName() {
            return true;
        }

        public abstract Type newArrayType(Type type);

        public abstract Type usedInGenericType(Type type);

        static {
            JavaVersion javaVersion = JAVA6;
            JavaVersion javaVersion2 = JAVA7;
            JavaVersion javaVersion3 = JAVA8;
            JavaVersion javaVersion4 = JAVA9;
            if (AnnotatedElement.class.isAssignableFrom(TypeVariable.class)) {
                if (new TypeCapture<Map.Entry<String, int[][]>>() { // from class: X.1875
                }.capture().toString().contains("java.util.Map.java.util.Map")) {
                    CURRENT = javaVersion3;
                    return;
                } else {
                    CURRENT = javaVersion4;
                    return;
                }
            }
            if (new TypeCapture<int[]>() { // from class: X.1877
            }.capture() instanceof Class) {
                CURRENT = javaVersion2;
            } else {
                CURRENT = javaVersion;
            }
        }

        public String typeName(Type type) {
            C212723186k c212723186k = Types.LIZ;
            if (type instanceof Class) {
                return ((Class) type).getName();
            }
            return type.toString();
        }

        public final ImmutableList<Type> usedInGenericType(Type[] typeArr) {
            C186H c186hBuilder = ImmutableList.builder();
            for (Type type : typeArr) {
                c186hBuilder.LIZIZ(usedInGenericType(type));
            }
            return c186hBuilder.LJ();
        }

        JavaVersion(C212723186k c212723186k) {
        }
    }

    public static Type LIZIZ(Type type) {
        Preconditions.checkNotNull(type);
        final AtomicReference atomicReference = new AtomicReference();
        new AbstractC212738186z() { // from class: X.1871
            @Override // X.AbstractC212738186z
            public final void LIZIZ(Class<?> cls) {
                atomicReference.set(cls.getComponentType());
            }

            @Override // X.AbstractC212738186z
            public final void LIZJ(GenericArrayType genericArrayType) {
                atomicReference.set(genericArrayType.getGenericComponentType());
            }

            @Override // X.AbstractC212738186z
            public final void LJ(TypeVariable<?> typeVariable) {
                atomicReference.set(Types.LJFF(typeVariable.getBounds()));
            }

            @Override // X.AbstractC212738186z
            public final void LJFF(WildcardType wildcardType) {
                atomicReference.set(Types.LJFF(wildcardType.getUpperBounds()));
            }
        }.LIZ(type);
        return (Type) atomicReference.get();
    }

    public static Type LJFF(Type[] typeArr) {
        for (Type type : typeArr) {
            Type typeLIZIZ = LIZIZ(type);
            if (typeLIZIZ != null) {
                if (typeLIZIZ instanceof Class) {
                    Class cls = (Class) typeLIZIZ;
                    if (cls.isPrimitive()) {
                        return cls;
                    }
                }
                return new WildcardTypeImpl(new Type[0], new Type[]{typeLIZIZ});
            }
        }
        return null;
    }

    public static Type LIZJ(Type type) {
        boolean z;
        boolean z2;
        if (type instanceof WildcardType) {
            WildcardType wildcardType = (WildcardType) type;
            Type[] lowerBounds = wildcardType.getLowerBounds();
            if (lowerBounds.length <= 1) {
                z = true;
            } else {
                z = false;
            }
            Preconditions.checkArgument(z, "Wildcard cannot have more than one lower bounds.");
            if (lowerBounds.length == 1) {
                return new WildcardTypeImpl(new Type[]{LIZJ(lowerBounds[0])}, new Type[]{Object.class});
            }
            Type[] upperBounds = wildcardType.getUpperBounds();
            if (upperBounds.length == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            Preconditions.checkArgument(z2, "Wildcard should have only one upper bound.");
            return new WildcardTypeImpl(new Type[0], new Type[]{LIZJ(upperBounds[0])});
        }
        return JavaVersion.CURRENT.newArrayType(type);
    }

    public static void LIZ(String str, Type[] typeArr) {
        for (Type type : typeArr) {
            if (type instanceof Class) {
                Preconditions.checkArgument(!r2.isPrimitive(), "Primitive type '%s' used as %s", (Class) type, str);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.186v] */
    public static <D extends GenericDeclaration> TypeVariable<D> LIZLLL(final D d, final String str, final Type... typeArr) {
        if (typeArr.length == 0) {
            typeArr = new Type[]{Object.class};
        }
        C212735186w c212735186w = new C212735186w(new Object(d, str, typeArr) { // from class: X.186v
            public final D LIZ;
            public final String LIZIZ;
            public final ImmutableList<Type> LIZJ;

            public final String toString() {
                return this.LIZIZ;
            }

            public final int hashCode() {
                return this.LIZ.hashCode() ^ this.LIZIZ.hashCode();
            }

            public final boolean equals(Object obj) {
                if (AnonymousClass1872.LIZ) {
                    if (obj == null || !Proxy.isProxyClass(obj.getClass()) || !(Proxy.getInvocationHandler(obj) instanceof C212735186w)) {
                        return false;
                    }
                    C212734186v<?> c212734186v = ((C212735186w) Proxy.getInvocationHandler(obj)).a;
                    if (this.LIZIZ.equals(c212734186v.LIZIZ) && this.LIZ.equals(c212734186v.LIZ) && this.LIZJ.equals(c212734186v.LIZJ)) {
                        return true;
                    }
                    return false;
                }
                if (!(obj instanceof TypeVariable)) {
                    return false;
                }
                TypeVariable typeVariable = (TypeVariable) obj;
                if (this.LIZIZ.equals(typeVariable.getName()) && this.LIZ.equals(typeVariable.getGenericDeclaration())) {
                    return true;
                }
                return false;
            }

            {
                Types.LIZ("bound for type variable", typeArr);
                Preconditions.checkNotNull(d);
                this.LIZ = d;
                Preconditions.checkNotNull(str);
                this.LIZIZ = str;
                this.LIZJ = ImmutableList.copyOf(typeArr);
            }
        });
        Preconditions.checkNotNull(c212735186w);
        Preconditions.checkArgument(TypeVariable.class.isInterface(), "%s is not an interface", TypeVariable.class);
        return (TypeVariable) TypeVariable.class.cast(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(TypeVariable.class.getClassLoader(), new Class[]{TypeVariable.class}, c212735186w));
    }

    public static ParameterizedType LJ(Type type, Class<?> cls, Type... typeArr) {
        boolean z;
        if (type == null) {
            return new ParameterizedTypeImpl(ClassOwnership.JVM_BEHAVIOR.getOwnerType(cls), cls, typeArr);
        }
        Preconditions.checkNotNull(typeArr);
        if (cls.getEnclosingClass() != null) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z, "Owner type for unenclosed %s", cls);
        return new ParameterizedTypeImpl(type, cls, typeArr);
    }
}
