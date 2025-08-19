package com.google.common.reflect;

import X.AbstractC212700185n;
import X.AbstractC212719186g;
import X.AbstractC212738186z;
import X.AnonymousClass1852;
import X.AnonymousClass1869;
import X.AnonymousClass1876;
import X.AnonymousClass1879;
import X.C02O5;
import X.C186D;
import X.C186E;
import X.C186H;
import X.C187A;
import X.C187C;
import X.C187D;
import X.C212723186k;
import X.C212728186p;
import X.C212730186r;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Joiner;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.base.Predicate;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.ImmutableSet;
import com.google.common.reflect.TypeToken;
import com.google.common.reflect.Types;
import java.io.Serializable;
import java.lang.reflect.Array;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* loaded from: classes39.dex */
public abstract class TypeToken<T> extends TypeCapture<T> implements Serializable {
    public transient C212728186p a;
    public final Type runtimeType;

    public final Type getType() {
        return this.runtimeType;
    }

    public final class ClassSet extends TypeToken<T>.TypeSet {
        public static final long serialVersionUID = 0;
        public transient ImmutableSet<TypeToken<? super T>> b;

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet classes() {
            return this;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, X.AnonymousClass1852, X.AnonymousClass1857, X.AnonymousClass1856
        public /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet interfaces() {
            throw new UnsupportedOperationException("classes().interfaces() not supported.");
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().classes();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, X.AnonymousClass1852, X.AnonymousClass1857, X.AnonymousClass1856
        public /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf((Collection) new C186D(AbstractC212700185n.LIZIZ).LIZIZ(TypeToken.this.getRawTypes()));
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, X.AnonymousClass1852, X.AnonymousClass1857, X.AnonymousClass1856
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.b;
            if (immutableSet == null) {
                AbstractC212719186g abstractC212719186gLIZ = AbstractC212719186g.LIZLLL(new C186D(AbstractC212700185n.LIZ).LIZIZ(ImmutableList.of(TypeToken.this))).LIZ(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD);
                ImmutableSet<TypeToken<? super T>> immutableSetCopyOf = ImmutableSet.copyOf((Iterable) abstractC212719186gLIZ.a.or((Optional<Iterable<E>>) abstractC212719186gLIZ));
                this.b = immutableSetCopyOf;
                return immutableSetCopyOf;
            }
            return immutableSet;
        }

        public ClassSet() {
            super();
        }
    }

    public final class InterfaceSet extends TypeToken<T>.TypeSet {
        public static final long serialVersionUID = 0;
        public final transient TypeToken<T>.TypeSet b;
        public transient ImmutableSet<TypeToken<? super T>> c;

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet interfaces() {
            return this;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public TypeToken<T>.TypeSet classes() {
            throw new UnsupportedOperationException("interfaces().classes() not supported.");
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, X.AnonymousClass1852, X.AnonymousClass1857, X.AnonymousClass1856
        public /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        private Object readResolve() {
            return TypeToken.this.getTypes().interfaces();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, X.AnonymousClass1852, X.AnonymousClass1857, X.AnonymousClass1856
        public /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet, X.AnonymousClass1852, X.AnonymousClass1857, X.AnonymousClass1856
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.c;
            if (immutableSet == null) {
                AbstractC212719186g abstractC212719186gLIZ = AbstractC212719186g.LIZLLL(this.b).LIZ(TypeFilter.INTERFACE_ONLY);
                ImmutableSet<TypeToken<? super T>> immutableSetCopyOf = ImmutableSet.copyOf((Iterable) abstractC212719186gLIZ.a.or((Optional<Iterable<E>>) abstractC212719186gLIZ));
                this.c = immutableSetCopyOf;
                return immutableSetCopyOf;
            }
            return immutableSet;
        }

        @Override // com.google.common.reflect.TypeToken.TypeSet
        public Set<Class<? super T>> rawTypes() {
            AbstractC212719186g abstractC212719186gLIZ = AbstractC212719186g.LIZLLL(AbstractC212700185n.LIZIZ.LIZIZ(TypeToken.this.getRawTypes())).LIZ(new Predicate<Class<?>>() { // from class: X.186X
                @Override // com.google.common.base.Predicate
                public final boolean apply(Class<?> cls) {
                    return cls.isInterface();
                }
            });
            return ImmutableSet.copyOf((Iterable) abstractC212719186gLIZ.a.or((Optional<Iterable<E>>) abstractC212719186gLIZ));
        }

        public InterfaceSet(TypeToken<T>.TypeSet typeSet) {
            super();
            this.b = typeSet;
        }
    }

    public class TypeSet extends AnonymousClass1852<TypeToken<? super T>> implements Serializable {
        public static final long serialVersionUID = 0;
        public transient ImmutableSet<TypeToken<? super T>> a;

        @Override // X.AnonymousClass1852, X.AnonymousClass1857, X.AnonymousClass1856
        public /* bridge */ /* synthetic */ Object delegate() {
            return delegate();
        }

        public TypeToken<T>.TypeSet interfaces() {
            return new InterfaceSet(this);
        }

        public TypeToken<T>.TypeSet classes() {
            return new ClassSet();
        }

        @Override // X.AnonymousClass1852, X.AnonymousClass1857, X.AnonymousClass1856
        public /* bridge */ /* synthetic */ Collection delegate() {
            return delegate();
        }

        public Set<Class<? super T>> rawTypes() {
            return ImmutableSet.copyOf((Collection) AbstractC212700185n.LIZIZ.LIZIZ(TypeToken.this.getRawTypes()));
        }

        @Override // X.AnonymousClass1852, X.AnonymousClass1857, X.AnonymousClass1856
        public Set<TypeToken<? super T>> delegate() {
            ImmutableSet<TypeToken<? super T>> immutableSet = this.a;
            if (immutableSet == null) {
                AbstractC212719186g abstractC212719186gLIZ = AbstractC212719186g.LIZLLL(AbstractC212700185n.LIZ.LIZIZ(ImmutableList.of(TypeToken.this))).LIZ(TypeFilter.IGNORE_TYPE_VARIABLE_OR_WILDCARD);
                ImmutableSet<TypeToken<? super T>> immutableSetCopyOf = ImmutableSet.copyOf((Iterable) abstractC212719186gLIZ.a.or((Optional<Iterable<E>>) abstractC212719186gLIZ));
                this.a = immutableSetCopyOf;
                return immutableSetCopyOf;
            }
            return immutableSet;
        }

        public TypeSet() {
        }
    }

    public final TypeToken<T>.TypeSet getTypes() {
        return new TypeSet();
    }

    public int hashCode() {
        return this.runtimeType.hashCode();
    }

    public final TypeToken<?> getComponentType() {
        Type typeLIZIZ = Types.LIZIZ(this.runtimeType);
        if (typeLIZIZ == null) {
            return null;
        }
        return of(typeLIZIZ);
    }

    public final Class<? super T> getRawType() {
        return getRawTypes().iterator().next();
    }

    public final boolean isArray() {
        if (getComponentType() != null) {
            return true;
        }
        return false;
    }

    public Object writeReplace() {
        return of(new C212728186p().LIZIZ(this.runtimeType));
    }

    public TypeToken() {
        Type typeCapture = capture();
        this.runtimeType = typeCapture;
        Preconditions.checkState(!(typeCapture instanceof TypeVariable), "Cannot construct a TypeToken for a type variable.\nYou probably meant to call new TypeToken<%s>(getClass()) that can resolve the type variable for you.\nIf you do need to create a TypeToken of a type variable, please use TypeToken.of() instead.", typeCapture);
    }

    public ImmutableSet<Class<? super T>> getRawTypes() {
        final C186E c186eBuilder = ImmutableSet.builder();
        new AbstractC212738186z() { // from class: X.186s
            @Override // X.AbstractC212738186z
            public final void LIZIZ(Class<?> cls) {
                c186eBuilder.LIZLLL(cls);
            }

            @Override // X.AbstractC212738186z
            public final void LJ(TypeVariable<?> typeVariable) {
                LIZ(typeVariable.getBounds());
            }

            @Override // X.AbstractC212738186z
            public final void LJFF(WildcardType wildcardType) {
                LIZ(wildcardType.getUpperBounds());
            }

            @Override // X.AbstractC212738186z
            public final void LIZLLL(ParameterizedType parameterizedType) {
                c186eBuilder.LIZLLL(parameterizedType.getRawType());
            }

            @Override // X.AbstractC212738186z
            public final void LIZJ(GenericArrayType genericArrayType) {
                C186E c186e = c186eBuilder;
                Class<? super Object> rawType = TypeToken.of(genericArrayType.getGenericComponentType()).getRawType();
                C212723186k c212723186k = Types.LIZ;
                c186e.LIZLLL(Array.newInstance(rawType, 0).getClass());
            }
        }.LIZ(this.runtimeType);
        return c186eBuilder.LJFF();
    }

    public final boolean isPrimitive() {
        Type type = this.runtimeType;
        if ((type instanceof Class) && ((Class) type).isPrimitive()) {
            return true;
        }
        return false;
    }

    public final TypeToken<T> rejectTypeVariables() {
        new AbstractC212738186z() { // from class: X.186x
            @Override // X.AbstractC212738186z
            public final void LIZJ(GenericArrayType genericArrayType) {
                LIZ(genericArrayType.getGenericComponentType());
            }

            @Override // X.AbstractC212738186z
            public final void LJFF(WildcardType wildcardType) {
                LIZ(wildcardType.getLowerBounds());
                LIZ(wildcardType.getUpperBounds());
            }

            @Override // X.AbstractC212738186z
            public final void LIZLLL(ParameterizedType parameterizedType) {
                LIZ(parameterizedType.getActualTypeArguments());
                LIZ(parameterizedType.getOwnerType());
            }

            @Override // X.AbstractC212738186z
            public final void LJ(TypeVariable<?> typeVariable) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZIZ.runtimeType);
                sb.append("contains a type variable and is not safe for the operation");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }.LIZ(this.runtimeType);
        return this;
    }

    public String toString() {
        Type type = this.runtimeType;
        C212723186k c212723186k = Types.LIZ;
        if (type instanceof Class) {
            return ((Class) type).getName();
        }
        return type.toString();
    }

    public final TypeToken<T> wrap() {
        if (isPrimitive()) {
            Class<?> cls = (Class) this.runtimeType;
            Preconditions.checkNotNull(cls);
            Class<?> cls2 = C02O5.LIZ.get(cls);
            if (cls2 != null) {
                cls = cls2;
            }
            return of((Class) cls);
        }
        return this;
    }

    public final TypeToken<T> unwrap() {
        Map<Class<?>, Class<?>> map = C02O5.LIZIZ;
        if (map.keySet().contains(this.runtimeType)) {
            Class<?> cls = (Class) this.runtimeType;
            Preconditions.checkNotNull(cls);
            Class<?> cls2 = map.get(cls);
            if (cls2 != null) {
                cls = cls2;
            }
            return of((Class) cls);
        }
        return this;
    }

    public final ImmutableList<TypeToken<? super T>> getGenericInterfaces() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return LIZ(((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return LIZ(((WildcardType) type).getUpperBounds());
        }
        C186H c186hBuilder = ImmutableList.builder();
        for (Type type2 : getRawType().getGenericInterfaces()) {
            TypeToken<?> typeTokenResolveType = resolveType(type2);
            typeTokenResolveType.a = this.a;
            c186hBuilder.LIZIZ(typeTokenResolveType);
        }
        return c186hBuilder.LJ();
    }

    public final TypeToken<? super T> getGenericSuperclass() {
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            TypeToken<? super T> typeToken = (TypeToken<? super T>) of(((TypeVariable) type).getBounds()[0]);
            if (typeToken.getRawType().isInterface()) {
                return null;
            }
            return typeToken;
        }
        if (type instanceof WildcardType) {
            TypeToken<? super T> typeToken2 = (TypeToken<? super T>) of(((WildcardType) type).getUpperBounds()[0]);
            if (typeToken2.getRawType().isInterface()) {
                return null;
            }
            return typeToken2;
        }
        Type genericSuperclass = getRawType().getGenericSuperclass();
        if (genericSuperclass == null) {
            return null;
        }
        TypeToken<? super T> typeToken3 = (TypeToken<? super T>) resolveType(genericSuperclass);
        typeToken3.a = this.a;
        return typeToken3;
    }

    public static final class SimpleTypeToken<T> extends TypeToken<T> {
        public static final long serialVersionUID = 0;

        public SimpleTypeToken(Type type) {
            super(type, null);
        }
    }

    public static <T> TypeToken<T> of(Class<T> cls) {
        return new SimpleTypeToken(cls);
    }

    public static TypeToken<?> of(Type type) {
        return new SimpleTypeToken(type);
    }

    public final boolean isSubtypeOf(TypeToken<?> typeToken) {
        return isSubtypeOf(typeToken.getType());
    }

    public final boolean isSupertypeOf(Type type) {
        return of(type).isSubtypeOf(getType());
    }

    public final boolean LIZJ(Class<?> cls) {
        AnonymousClass1869<Class<? super T>> it = getRawTypes().iterator();
        while (it.hasNext()) {
            if (cls.isAssignableFrom(it.next())) {
                return true;
            }
        }
        return false;
    }

    public final C187A<T, T> constructor(final Constructor<?> constructor) {
        boolean z;
        if (constructor.getDeclaringClass() == getRawType()) {
            z = true;
        } else {
            z = false;
        }
        Preconditions.checkArgument(z, "%s not declared by %s", constructor, getRawType());
        return new AnonymousClass1879<T>(constructor) { // from class: X.1878
            @Override // X.C187B
            public final TypeToken<T> LIZ() {
                return this.d;
            }

            @Override // X.C187B
            public final String toString() {
                Method enclosingMethod;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.d);
                sb.append("(");
                Joiner joinerOn = Joiner.on(", ");
                TypeToken typeToken = this.d;
                Type[] genericParameterTypes = this.c.getGenericParameterTypes();
                if (genericParameterTypes.length > 0) {
                    Class<?> declaringClass = this.c.getDeclaringClass();
                    if (declaringClass.getEnclosingConstructor() != null || ((enclosingMethod = declaringClass.getEnclosingMethod()) == null ? !(declaringClass.getEnclosingClass() == null || Modifier.isStatic(declaringClass.getModifiers())) : (!Modifier.isStatic(enclosingMethod.getModifiers())))) {
                        Class<?>[] parameterTypes = this.c.getParameterTypes();
                        if (genericParameterTypes.length == parameterTypes.length && parameterTypes[0] == getDeclaringClass().getEnclosingClass()) {
                            genericParameterTypes = (Type[]) Arrays.copyOfRange(genericParameterTypes, 1, genericParameterTypes.length);
                        }
                    }
                }
                typeToken.resolveInPlace(genericParameterTypes);
                sb.append(joinerOn.join(genericParameterTypes));
                sb.append(")");
                return StringBuilderCache.release(sb);
            }
        };
    }

    public boolean equals(Object obj) {
        if (obj instanceof TypeToken) {
            return this.runtimeType.equals(((TypeToken) obj).runtimeType);
        }
        return false;
    }

    public final boolean isSupertypeOf(TypeToken<?> typeToken) {
        return typeToken.isSubtypeOf(getType());
    }

    public final C187A<T, Object> method(final Method method) {
        Preconditions.checkArgument(LIZJ(method.getDeclaringClass()), "%s not declared by %s", method, this);
        return new C187D<T>(method) { // from class: X.187C
            @Override // X.C187B
            public final TypeToken<T> LIZ() {
                return this.d;
            }

            @Override // X.C187B
            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.d);
                sb.append(".");
                sb.append(super.toString());
                return StringBuilderCache.release(sb);
            }
        };
    }

    public Type[] resolveInPlace(Type[] typeArr) {
        for (int i = 0; i < typeArr.length; i++) {
            typeArr[i] = resolveType(typeArr[i]).getType();
        }
        return typeArr;
    }

    public TypeToken(Class<?> cls) {
        Type typeCapture = capture();
        if (typeCapture instanceof Class) {
            this.runtimeType = typeCapture;
        } else {
            this.runtimeType = of((Class) cls).resolveType(typeCapture).runtimeType;
        }
    }

    public static ImmutableList LIZ(Type[] typeArr) {
        C186H c186hBuilder = ImmutableList.builder();
        for (Type type : typeArr) {
            TypeToken<?> typeTokenOf = of(type);
            if (typeTokenOf.getRawType().isInterface()) {
                c186hBuilder.LIZIZ(typeTokenOf);
            }
        }
        return c186hBuilder.LJ();
    }

    public final TypeToken<?> resolveType(Type type) {
        Preconditions.checkNotNull(type);
        C212728186p c212728186pLIZLLL = this.a;
        if (c212728186pLIZLLL == null) {
            Type type2 = this.runtimeType;
            C212728186p c212728186p = new C212728186p();
            C212730186r c212730186r = new C212730186r();
            c212730186r.LIZ(C212730186r.LIZJ.LIZ(type2));
            c212728186pLIZLLL = c212728186p.LIZLLL(ImmutableMap.copyOf((Map) c212730186r.LIZIZ));
            this.a = c212728186pLIZLLL;
        }
        return of(c212728186pLIZLLL.LIZIZ(type));
    }

    public static <T> TypeToken<? extends T> toGenericType(Class<T> cls) {
        Type type;
        if (cls.isArray()) {
            return (TypeToken<? extends T>) of(Types.LIZJ(toGenericType(cls.getComponentType()).runtimeType));
        }
        TypeVariable<Class<T>>[] typeParameters = cls.getTypeParameters();
        if (cls.isMemberClass() && !Modifier.isStatic(cls.getModifiers())) {
            type = toGenericType(cls.getEnclosingClass()).runtimeType;
        } else {
            type = null;
        }
        if (typeParameters.length > 0 || (type != null && type != cls.getEnclosingClass())) {
            return (TypeToken<? extends T>) of(Types.LJ(type, cls, typeParameters));
        }
        return of((Class) cls);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final TypeToken<? super T> getSupertype(Class<? super T> cls) {
        Preconditions.checkArgument(LIZJ(cls), "%s is not a super class of %s", cls, this);
        Type type = this.runtimeType;
        if (type instanceof TypeVariable) {
            return LIZIZ(cls, ((TypeVariable) type).getBounds());
        }
        if (type instanceof WildcardType) {
            return LIZIZ(cls, ((WildcardType) type).getUpperBounds());
        }
        if (cls.isArray()) {
            TypeCapture componentType = getComponentType();
            Preconditions.checkNotNull(componentType, "%s isn't a super type of %s", cls, this);
            return (TypeToken<? super T>) of(Types.JavaVersion.JAVA7.newArrayType(((TypeToken) componentType).getSupertype(cls.getComponentType()).runtimeType));
        }
        TypeToken<? super T> typeToken = (TypeToken<? super T>) resolveType(toGenericType(cls).runtimeType);
        typeToken.a = this.a;
        return typeToken;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.lang.reflect.Type] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.common.reflect.TypeToken<? extends T> getSubtype(java.lang.Class<?> r6) {
        /*
            r5 = this;
            java.lang.reflect.Type r0 = r5.runtimeType
            boolean r0 = r0 instanceof java.lang.reflect.TypeVariable
            r1 = r0 ^ 1
            java.lang.String r0 = "Cannot get subtype of type variable <%s>"
            com.google.common.base.Preconditions.checkArgument(r1, r0, r5)
            java.lang.reflect.Type r1 = r5.runtimeType
            boolean r0 = r1 instanceof java.lang.reflect.WildcardType
            if (r0 == 0) goto L3f
            java.lang.reflect.WildcardType r1 = (java.lang.reflect.WildcardType) r1
            java.lang.reflect.Type[] r1 = r1.getLowerBounds()
            int r0 = r1.length
            if (r0 <= 0) goto L26
            r0 = 0
            r0 = r1[r0]
            com.google.common.reflect.TypeToken r0 = of(r0)
            com.google.common.reflect.TypeToken r0 = r0.getSubtype(r6)
            return r0
        L26:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r6)
            java.lang.String r0 = " isn't a subclass of "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L3f:
            boolean r0 = r5.isArray()
            if (r0 == 0) goto L5e
            com.google.common.reflect.TypeToken r1 = r5.getComponentType()
            java.lang.Class r0 = r6.getComponentType()
            com.google.common.reflect.TypeToken r0 = r1.getSubtype(r0)
            java.lang.reflect.Type r1 = r0.runtimeType
            com.google.common.reflect.Types$JavaVersion r0 = com.google.common.reflect.Types.JavaVersion.JAVA7
            java.lang.reflect.Type r0 = r0.newArrayType(r1)
            com.google.common.reflect.TypeToken r0 = of(r0)
            return r0
        L5e:
            java.lang.Class r0 = r5.getRawType()
            boolean r1 = r0.isAssignableFrom(r6)
            java.lang.String r0 = "%s isn't a subclass of %s"
            com.google.common.base.Preconditions.checkArgument(r1, r0, r6, r5)
            java.lang.reflect.Type r0 = r5.runtimeType
            boolean r0 = r0 instanceof java.lang.Class
            if (r0 == 0) goto L88
            java.lang.reflect.TypeVariable[] r0 = r6.getTypeParameters()
            int r0 = r0.length
            if (r0 == 0) goto L83
            java.lang.Class r0 = r5.getRawType()
            java.lang.reflect.TypeVariable[] r0 = r0.getTypeParameters()
            int r0 = r0.length
            if (r0 == 0) goto L88
        L83:
            com.google.common.reflect.TypeToken r0 = of(r6)
            return r0
        L88:
            com.google.common.reflect.TypeToken r4 = toGenericType(r6)
            java.lang.Class r0 = r5.getRawType()
            com.google.common.reflect.TypeToken r0 = r4.getSupertype(r0)
            java.lang.reflect.Type r3 = r0.runtimeType
            X.186p r2 = new X.186p
            r2.<init>()
            java.lang.reflect.Type r1 = r5.runtimeType
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            com.google.common.base.Preconditions.checkNotNull(r3)
            java.lang.reflect.Type r3 = (java.lang.reflect.Type) r3
            com.google.common.base.Preconditions.checkNotNull(r1)
            java.lang.reflect.Type r1 = (java.lang.reflect.Type) r1
            X.C212728186p.LIZ(r3, r1, r0)
            X.186p r1 = r2.LIZLLL(r0)
            java.lang.reflect.Type r0 = r4.runtimeType
            java.lang.reflect.Type r6 = r1.LIZIZ(r0)
            goto L83
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.common.reflect.TypeToken.getSubtype(java.lang.Class):com.google.common.reflect.TypeToken");
    }

    /* JADX WARN: Type inference failed for: r0v54, types: [X.1874] */
    /* JADX WARN: Type inference failed for: r0v56, types: [X.1874] */
    /* JADX WARN: Type inference failed for: r1v16, types: [X.1874] */
    /* JADX WARN: Type inference failed for: r1v7, types: [X.1874] */
    /* JADX WARN: Type inference failed for: r1v8, types: [X.1874] */
    public final boolean isSubtypeOf(Type type) {
        Type ownerType;
        Preconditions.checkNotNull(type);
        final boolean z = true;
        if (type instanceof WildcardType) {
            final Type[] lowerBounds = ((WildcardType) type).getLowerBounds();
            return new Object(lowerBounds, z) { // from class: X.1874
                public final Type[] LIZ;
                public final boolean LIZIZ;

                public final boolean LIZ(Type type2) {
                    for (Type type3 : this.LIZ) {
                        boolean zIsSubtypeOf = TypeToken.of(type3).isSubtypeOf(type2);
                        boolean z2 = this.LIZIZ;
                        if (zIsSubtypeOf == z2) {
                            return z2;
                        }
                    }
                    return !this.LIZIZ;
                }

                public final boolean LIZIZ(Type type2) {
                    TypeToken<?> typeTokenOf = TypeToken.of(type2);
                    for (Type type3 : this.LIZ) {
                        boolean zIsSubtypeOf = typeTokenOf.isSubtypeOf(type3);
                        boolean z2 = this.LIZIZ;
                        if (zIsSubtypeOf == z2) {
                            return z2;
                        }
                    }
                    return !this.LIZIZ;
                }

                {
                    this.LIZ = lowerBounds;
                    this.LIZIZ = z;
                }
            }.LIZIZ(this.runtimeType);
        }
        Type type2 = this.runtimeType;
        if (type2 instanceof WildcardType) {
            final Type[] upperBounds = ((WildcardType) type2).getUpperBounds();
            return new Object(upperBounds, z) { // from class: X.1874
                public final Type[] LIZ;
                public final boolean LIZIZ;

                public final boolean LIZ(Type type22) {
                    for (Type type3 : this.LIZ) {
                        boolean zIsSubtypeOf = TypeToken.of(type3).isSubtypeOf(type22);
                        boolean z2 = this.LIZIZ;
                        if (zIsSubtypeOf == z2) {
                            return z2;
                        }
                    }
                    return !this.LIZIZ;
                }

                public final boolean LIZIZ(Type type22) {
                    TypeToken<?> typeTokenOf = TypeToken.of(type22);
                    for (Type type3 : this.LIZ) {
                        boolean zIsSubtypeOf = typeTokenOf.isSubtypeOf(type3);
                        boolean z2 = this.LIZIZ;
                        if (zIsSubtypeOf == z2) {
                            return z2;
                        }
                    }
                    return !this.LIZIZ;
                }

                {
                    this.LIZ = upperBounds;
                    this.LIZIZ = z;
                }
            }.LIZ(type);
        }
        final boolean z2 = false;
        if (type2 instanceof TypeVariable) {
            if (type2.equals(type)) {
                return true;
            }
            final Type[] bounds = ((TypeVariable) this.runtimeType).getBounds();
            if (new Object(bounds, z) { // from class: X.1874
                public final Type[] LIZ;
                public final boolean LIZIZ;

                public final boolean LIZ(Type type22) {
                    for (Type type3 : this.LIZ) {
                        boolean zIsSubtypeOf = TypeToken.of(type3).isSubtypeOf(type22);
                        boolean z22 = this.LIZIZ;
                        if (zIsSubtypeOf == z22) {
                            return z22;
                        }
                    }
                    return !this.LIZIZ;
                }

                public final boolean LIZIZ(Type type22) {
                    TypeToken<?> typeTokenOf = TypeToken.of(type22);
                    for (Type type3 : this.LIZ) {
                        boolean zIsSubtypeOf = typeTokenOf.isSubtypeOf(type3);
                        boolean z22 = this.LIZIZ;
                        if (zIsSubtypeOf == z22) {
                            return z22;
                        }
                    }
                    return !this.LIZIZ;
                }

                {
                    this.LIZ = bounds;
                    this.LIZIZ = z;
                }
            }.LIZ(type)) {
                return true;
            }
            return false;
        }
        if (type2 instanceof GenericArrayType) {
            TypeToken<?> typeTokenOf = of(type);
            GenericArrayType genericArrayType = (GenericArrayType) this.runtimeType;
            Type type3 = typeTokenOf.runtimeType;
            if (type3 instanceof Class) {
                Class cls = (Class) type3;
                if (!cls.isArray()) {
                    return cls.isAssignableFrom(Object[].class);
                }
                return of(genericArrayType.getGenericComponentType()).isSubtypeOf(cls.getComponentType());
            }
            if (!(type3 instanceof GenericArrayType)) {
                return false;
            }
            return of(genericArrayType.getGenericComponentType()).isSubtypeOf(((GenericArrayType) typeTokenOf.runtimeType).getGenericComponentType());
        }
        if (type instanceof Class) {
            return LIZJ((Class) type);
        }
        if (type instanceof ParameterizedType) {
            ParameterizedType parameterizedType = (ParameterizedType) type;
            Class<? super Object> rawType = of(parameterizedType).getRawType();
            if (LIZJ(rawType)) {
                TypeVariable<Class<? super Object>>[] typeParameters = rawType.getTypeParameters();
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                for (int i = 0; i < typeParameters.length; i++) {
                    TypeToken<?> typeTokenResolveType = resolveType(typeParameters[i]);
                    Type type4 = actualTypeArguments[i];
                    if (!typeTokenResolveType.runtimeType.equals(type4)) {
                        if (type4 instanceof WildcardType) {
                            WildcardType wildcardType = (WildcardType) type4;
                            final Type[] upperBounds2 = wildcardType.getUpperBounds();
                            if (new Object(upperBounds2, z2) { // from class: X.1874
                                public final Type[] LIZ;
                                public final boolean LIZIZ;

                                public final boolean LIZ(Type type22) {
                                    for (Type type32 : this.LIZ) {
                                        boolean zIsSubtypeOf = TypeToken.of(type32).isSubtypeOf(type22);
                                        boolean z22 = this.LIZIZ;
                                        if (zIsSubtypeOf == z22) {
                                            return z22;
                                        }
                                    }
                                    return !this.LIZIZ;
                                }

                                public final boolean LIZIZ(Type type22) {
                                    TypeToken<?> typeTokenOf2 = TypeToken.of(type22);
                                    for (Type type32 : this.LIZ) {
                                        boolean zIsSubtypeOf = typeTokenOf2.isSubtypeOf(type32);
                                        boolean z22 = this.LIZIZ;
                                        if (zIsSubtypeOf == z22) {
                                            return z22;
                                        }
                                    }
                                    return !this.LIZIZ;
                                }

                                {
                                    this.LIZ = upperBounds2;
                                    this.LIZIZ = z2;
                                }
                            }.LIZIZ(typeTokenResolveType.runtimeType)) {
                                final Type[] lowerBounds2 = wildcardType.getLowerBounds();
                                if (new Object(lowerBounds2, z2) { // from class: X.1874
                                    public final Type[] LIZ;
                                    public final boolean LIZIZ;

                                    public final boolean LIZ(Type type22) {
                                        for (Type type32 : this.LIZ) {
                                            boolean zIsSubtypeOf = TypeToken.of(type32).isSubtypeOf(type22);
                                            boolean z22 = this.LIZIZ;
                                            if (zIsSubtypeOf == z22) {
                                                return z22;
                                            }
                                        }
                                        return !this.LIZIZ;
                                    }

                                    public final boolean LIZIZ(Type type22) {
                                        TypeToken<?> typeTokenOf2 = TypeToken.of(type22);
                                        for (Type type32 : this.LIZ) {
                                            boolean zIsSubtypeOf = typeTokenOf2.isSubtypeOf(type32);
                                            boolean z22 = this.LIZIZ;
                                            if (zIsSubtypeOf == z22) {
                                                return z22;
                                            }
                                        }
                                        return !this.LIZIZ;
                                    }

                                    {
                                        this.LIZ = lowerBounds2;
                                        this.LIZIZ = z2;
                                    }
                                }.LIZ(typeTokenResolveType.runtimeType)) {
                                }
                            }
                        }
                    }
                }
                if (!Modifier.isStatic(((Class) parameterizedType.getRawType()).getModifiers()) && parameterizedType.getOwnerType() != null) {
                    Type ownerType2 = parameterizedType.getOwnerType();
                    Iterator<TypeToken<? super T>> it = getTypes().iterator();
                    while (it.hasNext()) {
                        Type type5 = it.next().runtimeType;
                        if (type5 instanceof ParameterizedType) {
                            ownerType = ((ParameterizedType) type5).getOwnerType();
                        } else if (type5 instanceof Class) {
                            ownerType = ((Class) type5).getEnclosingClass();
                        } else {
                            continue;
                        }
                        if (ownerType == null || !of(ownerType).isSubtypeOf(ownerType2)) {
                        }
                    }
                    return false;
                }
                return true;
            }
            return false;
        }
        if (!(type instanceof GenericArrayType)) {
            return false;
        }
        GenericArrayType genericArrayType2 = (GenericArrayType) type;
        if (!(type2 instanceof Class)) {
            return false;
        }
        Class cls2 = (Class) type2;
        if (!cls2.isArray()) {
            return false;
        }
        return of((Class) cls2.getComponentType()).isSubtypeOf(genericArrayType2.getGenericComponentType());
    }

    public final <X> TypeToken<T> where(AnonymousClass1876<X> anonymousClass1876, TypeToken<X> typeToken) {
        new C212728186p();
        throw null;
    }

    public TypeToken(Type type, C187C c187c) {
        Preconditions.checkNotNull(type);
        this.runtimeType = type;
    }

    public final <X> TypeToken<T> where(AnonymousClass1876<X> anonymousClass1876, Class<X> cls) {
        return where(anonymousClass1876, of((Class) cls));
    }

    public final TypeToken<? super T> LIZIZ(Class<? super T> cls, Type[] typeArr) {
        for (Type type : typeArr) {
            TypeToken<?> typeTokenOf = of(type);
            if (typeTokenOf.isSubtypeOf(cls)) {
                return (TypeToken<? super T>) typeTokenOf.getSupertype(cls);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(cls);
        sb.append(" isn't a super type of ");
        sb.append(this);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    public enum TypeFilter implements Predicate<TypeToken<?>> {
        IGNORE_TYPE_VARIABLE_OR_WILDCARD { // from class: com.google.common.reflect.TypeToken.TypeFilter.1
            @Override // com.google.common.base.Predicate
            public boolean apply(TypeToken<?> typeToken) {
                Type type = typeToken.runtimeType;
                if (!(type instanceof TypeVariable) && !(type instanceof WildcardType)) {
                    return true;
                }
                return false;
            }
        },
        INTERFACE_ONLY { // from class: com.google.common.reflect.TypeToken.TypeFilter.2
            @Override // com.google.common.base.Predicate
            public boolean apply(TypeToken<?> typeToken) {
                return typeToken.getRawType().isInterface();
            }
        };

        TypeFilter() {
            throw null;
        }

        TypeFilter(C187C c187c) {
        }
    }
}
