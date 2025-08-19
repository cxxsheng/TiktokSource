package com.google.gson.internal;

import com.google.gson.ExclusionStrategy;
import com.google.gson.TypeAdapterFactory;
import com.google.gson.annotations.Since;
import com.google.gson.annotations.Until;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes21.dex */
public final class Excluder implements TypeAdapterFactory, Cloneable {
    public static final Excluder DEFAULT = new Excluder();
    public boolean requireExpose;
    public double version = -1.0d;
    public int modifiers = 136;
    public boolean serializeInnerClasses = true;
    public List<ExclusionStrategy> serializationStrategies = Collections.emptyList();
    public List<ExclusionStrategy> deserializationStrategies = Collections.emptyList();

    public Excluder disableInnerClassSerialization() {
        Excluder excluderM683clone = m683clone();
        excluderM683clone.serializeInnerClasses = false;
        return excluderM683clone;
    }

    public Excluder excludeFieldsWithoutExposeAnnotation() {
        Excluder excluderM683clone = m683clone();
        excluderM683clone.requireExpose = true;
        return excluderM683clone;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public Excluder m683clone() {
        try {
            return (Excluder) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public Excluder withVersion(double d) {
        Excluder excluderM683clone = m683clone();
        excluderM683clone.version = d;
        return excluderM683clone;
    }

    private boolean isInnerClass(Class<?> cls) {
        if (cls.isMemberClass() && !isStatic(cls)) {
            return true;
        }
        return false;
    }

    private boolean isStatic(Class<?> cls) {
        if ((cls.getModifiers() & 8) != 0) {
            return true;
        }
        return false;
    }

    private boolean isValidSince(Since since) {
        if (since != null && since.value() > this.version) {
            return false;
        }
        return true;
    }

    private boolean isValidUntil(Until until) {
        if (until != null && until.value() <= this.version) {
            return false;
        }
        return true;
    }

    private boolean isAnonymousOrLocal(Class<?> cls) {
        if (!Enum.class.isAssignableFrom(cls)) {
            if (cls.isAnonymousClass() || cls.isLocalClass()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public Excluder withModifiers(int... iArr) {
        Excluder excluderM683clone = m683clone();
        excluderM683clone.modifiers = 0;
        for (int i : iArr) {
            excluderM683clone.modifiers = i | excluderM683clone.modifiers;
        }
        return excluderM683clone;
    }

    private boolean excludeClassChecks(Class<?> cls) {
        if (this.version != -1.0d && !isValidVersion((Since) cls.getAnnotation(Since.class), (Until) cls.getAnnotation(Until.class))) {
            return true;
        }
        if ((!this.serializeInnerClasses && isInnerClass(cls)) || isAnonymousOrLocal(cls)) {
            return true;
        }
        return false;
    }

    private boolean isValidVersion(Since since, Until until) {
        if (isValidSince(since) && isValidUntil(until)) {
            return true;
        }
        return false;
    }

    public boolean excludeClass(Class<?> cls, boolean z) {
        if (!excludeClassChecks(cls) && !excludeClassInStrategy(cls, z)) {
            return false;
        }
        return true;
    }

    private boolean excludeClassInStrategy(Class<?> cls, boolean z) {
        List<ExclusionStrategy> list;
        if (z) {
            list = this.serializationStrategies;
        } else {
            list = this.deserializationStrategies;
        }
        Iterator<ExclusionStrategy> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().shouldSkipClass(cls)) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0026 A[PHI: r6
      0x0026: PHI (r6v1 boolean) = (r6v0 boolean), (r6v3 boolean) binds: [B:15:0x0023, B:8:0x0019] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.google.gson.TypeAdapterFactory
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public <T> com.google.gson.TypeAdapter<T> create(final com.google.gson.Gson r10, final com.google.gson.reflect.TypeToken<T> r11) {
        /*
            r9 = this;
            r8 = r11
            java.lang.Class r3 = r8.getRawType()
            r4 = r9
            boolean r2 = r4.excludeClassChecks(r3)
            r1 = 0
            r0 = 1
            if (r2 != 0) goto L22
            boolean r0 = r4.excludeClassInStrategy(r3, r0)
            if (r0 != 0) goto L22
            r6 = 0
        L15:
            boolean r0 = r4.excludeClassInStrategy(r3, r1)
            if (r0 != 0) goto L26
            r5 = 0
        L1c:
            if (r6 != 0) goto L28
            if (r5 != 0) goto L28
            r0 = 0
            return r0
        L22:
            r6 = 1
            if (r2 != 0) goto L26
            goto L15
        L26:
            r5 = 1
            goto L1c
        L28:
            com.google.gson.internal.Excluder$1 r3 = new com.google.gson.internal.Excluder$1
            r7 = r10
            r3.<init>()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.Excluder.create(com.google.gson.Gson, com.google.gson.reflect.TypeToken):com.google.gson.TypeAdapter");
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0045, code lost:
    
        if (r0.serialize() == false) goto L20;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean excludeField(java.lang.reflect.Field r7, boolean r8) {
        /*
            r6 = this;
            int r1 = r6.modifiers
            int r0 = r7.getModifiers()
            r1 = r1 & r0
            r5 = 1
            if (r1 == 0) goto Lb
            return r5
        Lb:
            double r3 = r6.version
            r1 = -4616189618054758400(0xbff0000000000000, double:-1.0)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto L2a
            java.lang.Class<com.google.gson.annotations.Since> r0 = com.google.gson.annotations.Since.class
            java.lang.annotation.Annotation r1 = r7.getAnnotation(r0)
            com.google.gson.annotations.Since r1 = (com.google.gson.annotations.Since) r1
            java.lang.Class<com.google.gson.annotations.Until> r0 = com.google.gson.annotations.Until.class
            java.lang.annotation.Annotation r0 = r7.getAnnotation(r0)
            com.google.gson.annotations.Until r0 = (com.google.gson.annotations.Until) r0
            boolean r0 = r6.isValidVersion(r1, r0)
            if (r0 != 0) goto L2a
            return r5
        L2a:
            boolean r0 = r7.isSynthetic()
            if (r0 == 0) goto L31
            return r5
        L31:
            boolean r0 = r6.requireExpose
            if (r0 == 0) goto L4f
            java.lang.Class<com.google.gson.annotations.Expose> r0 = com.google.gson.annotations.Expose.class
            java.lang.annotation.Annotation r0 = r7.getAnnotation(r0)
            com.google.gson.annotations.Expose r0 = (com.google.gson.annotations.Expose) r0
            if (r0 == 0) goto L47
            if (r8 == 0) goto L48
            boolean r0 = r0.serialize()
            if (r0 != 0) goto L4f
        L47:
            return r5
        L48:
            boolean r0 = r0.deserialize()
            if (r0 != 0) goto L4f
            return r5
        L4f:
            boolean r0 = r6.serializeInnerClasses
            if (r0 != 0) goto L5e
            java.lang.Class r0 = r7.getType()
            boolean r0 = r6.isInnerClass(r0)
            if (r0 == 0) goto L5e
            return r5
        L5e:
            java.lang.Class r0 = r7.getType()
            boolean r0 = r6.isAnonymousOrLocal(r0)
            if (r0 == 0) goto L69
            return r5
        L69:
            if (r8 == 0) goto L8f
            java.util.List<com.google.gson.ExclusionStrategy> r1 = r6.serializationStrategies
        L6d:
            boolean r0 = r1.isEmpty()
            if (r0 != 0) goto L92
            com.google.gson.FieldAttributes r2 = new com.google.gson.FieldAttributes
            r2.<init>(r7)
            java.util.Iterator r1 = r1.iterator()
        L7c:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L92
            java.lang.Object r0 = r1.next()
            com.google.gson.ExclusionStrategy r0 = (com.google.gson.ExclusionStrategy) r0
            boolean r0 = r0.shouldSkipField(r2)
            if (r0 == 0) goto L7c
            return r5
        L8f:
            java.util.List<com.google.gson.ExclusionStrategy> r1 = r6.deserializationStrategies
            goto L6d
        L92:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.gson.internal.Excluder.excludeField(java.lang.reflect.Field, boolean):boolean");
    }

    public Excluder withExclusionStrategy(ExclusionStrategy exclusionStrategy, boolean z, boolean z2) {
        Excluder excluderM683clone = m683clone();
        if (z) {
            ArrayList arrayList = new ArrayList(this.serializationStrategies);
            excluderM683clone.serializationStrategies = arrayList;
            arrayList.add(exclusionStrategy);
        }
        if (z2) {
            ArrayList arrayList2 = new ArrayList(this.deserializationStrategies);
            excluderM683clone.deserializationStrategies = arrayList2;
            arrayList2.add(exclusionStrategy);
        }
        return excluderM683clone;
    }
}
