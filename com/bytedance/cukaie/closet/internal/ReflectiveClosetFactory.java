package com.bytedance.cukaie.closet.internal;

import X.C1I0N;
import X.InterfaceC841810WtU;
import com.GlobalProxyLancet;
import com.bytedance.cukaie.closet.IllegalInvocationException;
import com.bytedance.cukaie.closet.annotation.Closet;
import com.bytedance.cukaie.closet.annotation.In;
import com.bytedance.cukaie.closet.annotation.Out;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class ReflectiveClosetFactory implements InterfaceC841810WtU {
    public final Class<?> clazz;
    public final Closet closetAnnotation;

    @Override // X.InterfaceC841810WtU
    public String closetName() {
        return this.closetAnnotation.value();
    }

    @Override // X.InterfaceC841810WtU
    public Object createCloset(final C1I0N c1i0n) {
        Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(this.clazz.getClassLoader(), new Class[]{this.clazz}, new InvocationHandler() { // from class: X.1I0M
            @Override // java.lang.reflect.InvocationHandler
            public final Object invoke(Object obj, Method method, Object[] objArr) {
                Object orNull;
                Set<String> stringSet;
                byte[] bytes;
                String string;
                In in = (In) method.getAnnotation(In.class);
                Out out = (Out) method.getAnnotation(Out.class);
                if (in != null) {
                    C1I0N c1i0n2 = c1i0n;
                    if (objArr != null && objArr.length == 1) {
                        Class<?> parameterType = method.getParameterTypes()[0];
                        String strValue = in.value();
                        Object obj2 = objArr[0];
                        Intrinsics.checkExpressionValueIsNotNull(parameterType, "parameterType");
                        if (obj2 == null && (parameterType.isAssignableFrom(Integer.TYPE) || parameterType.isAssignableFrom(Float.TYPE) || parameterType.isAssignableFrom(Boolean.TYPE) || parameterType.isAssignableFrom(Long.TYPE) || parameterType.isAssignableFrom(Long.class) || parameterType.isAssignableFrom(Integer.class) || parameterType.isAssignableFrom(Float.class) || parameterType.isAssignableFrom(Boolean.class) || parameterType.isAssignableFrom(Long.class))) {
                            c1i0n2.remove(strValue);
                        } else {
                            if (!parameterType.isAssignableFrom(Integer.TYPE) && !parameterType.isAssignableFrom(Integer.class)) {
                                if (!parameterType.isAssignableFrom(Float.TYPE) && !parameterType.isAssignableFrom(Float.class)) {
                                    if (!parameterType.isAssignableFrom(Boolean.TYPE) && !parameterType.isAssignableFrom(Boolean.class)) {
                                        if (!parameterType.isAssignableFrom(Long.TYPE) && !parameterType.isAssignableFrom(Long.class)) {
                                            if (parameterType.isAssignableFrom(String.class)) {
                                                if (!(obj2 instanceof String)) {
                                                    obj2 = null;
                                                }
                                                c1i0n2.saveString(strValue, (String) obj2);
                                                return null;
                                            }
                                            if (parameterType.isAssignableFrom(byte[].class)) {
                                                if (!(obj2 instanceof byte[])) {
                                                    obj2 = null;
                                                }
                                                c1i0n2.LIZIZ(strValue, (byte[]) obj2);
                                                return null;
                                            }
                                            if (parameterType.isAssignableFrom(Set.class)) {
                                                if (!(obj2 instanceof Set)) {
                                                    obj2 = null;
                                                }
                                                c1i0n2.LIZ(strValue, (Set) obj2);
                                                return null;
                                            }
                                            StringBuilder sb = StringBuilderCache.get();
                                            sb.append("Method ");
                                            sb.append(method.getName());
                                            sb.append(" with @In annotation has incompatible parameter type ");
                                            sb.append(parameterType.getCanonicalName());
                                            sb.append('.');
                                            throw new IllegalInvocationException(StringBuilderCache.release(sb));
                                        }
                                        if (obj2 != null) {
                                            c1i0n2.saveLong(strValue, ((Long) obj2).longValue());
                                            return null;
                                        }
                                        throw new TypeCastException("null cannot be cast to non-null type kotlin.Long");
                                    }
                                    if (obj2 != null) {
                                        c1i0n2.saveBoolean(strValue, ((Boolean) obj2).booleanValue());
                                        return null;
                                    }
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Boolean");
                                }
                                if (obj2 != null) {
                                    c1i0n2.saveFloat(strValue, ((Float) obj2).floatValue());
                                    return null;
                                }
                                throw new TypeCastException("null cannot be cast to non-null type kotlin.Float");
                            }
                            if (obj2 != null) {
                                c1i0n2.saveInt(strValue, ((Integer) obj2).intValue());
                                return null;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type kotlin.Int");
                        }
                    } else {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Method ");
                        sb2.append(method.getName());
                        sb2.append(" with @In annotation should have at least and only One parameter.");
                        throw new IllegalInvocationException(StringBuilderCache.release(sb2));
                    }
                } else if (out != null) {
                    C1I0N c1i0n3 = c1i0n;
                    if (objArr != null) {
                        if (objArr.length != 0 && objArr.length != 1) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("Method ");
                            sb3.append(method.getName());
                            sb3.append(" with @Out annotation should have One or Zero parameter.");
                            throw new IllegalInvocationException(StringBuilderCache.release(sb3));
                        }
                        orNull = ArraysKt___ArraysKt.getOrNull(objArr, 0);
                    } else {
                        orNull = null;
                    }
                    Class<?> returnType = method.getReturnType();
                    if (!returnType.isAssignableFrom(Integer.TYPE) && !returnType.isAssignableFrom(Integer.class)) {
                        if (!returnType.isAssignableFrom(Float.TYPE) && !returnType.isAssignableFrom(Float.class)) {
                            if (!returnType.isAssignableFrom(Boolean.TYPE) && !returnType.isAssignableFrom(Boolean.class)) {
                                if (!returnType.isAssignableFrom(Long.TYPE) && !returnType.isAssignableFrom(Long.class)) {
                                    if (returnType.isAssignableFrom(String.class)) {
                                        if (orNull != null && (string = c1i0n3.getString(out.value(), (String) orNull)) != null) {
                                            return string;
                                        }
                                        return c1i0n3.getString(out.value(), null);
                                    }
                                    if (returnType.isAssignableFrom(byte[].class)) {
                                        if (orNull != null && (bytes = c1i0n3.getBytes(out.value(), (byte[]) orNull)) != null) {
                                            return bytes;
                                        }
                                        return c1i0n3.getBytes(out.value(), null);
                                    }
                                    if (returnType.isAssignableFrom(Set.class)) {
                                        if (orNull != null && (stringSet = c1i0n3.getStringSet(out.value(), (Set) orNull)) != null) {
                                            return stringSet;
                                        }
                                        return c1i0n3.getStringSet(out.value(), null);
                                    }
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("Method ");
                                    sb4.append(method.getName());
                                    sb4.append(" with @Out annotation has incompatible return type ");
                                    sb4.append(returnType.getCanonicalName());
                                    sb4.append('.');
                                    throw new IllegalInvocationException(StringBuilderCache.release(sb4));
                                }
                                if (orNull != null) {
                                    return Long.valueOf(c1i0n3.getLong(out.value(), ((Long) orNull).longValue()));
                                }
                                return Long.valueOf(c1i0n3.getLong(out.value(), 0L));
                            }
                            if (orNull != null) {
                                return Boolean.valueOf(c1i0n3.getBoolean(out.value(), ((Boolean) orNull).booleanValue()));
                            }
                            return Boolean.valueOf(c1i0n3.getBoolean(out.value(), false));
                        }
                        if (orNull != null) {
                            return Float.valueOf(c1i0n3.getFloat(out.value(), ((Float) orNull).floatValue()));
                        }
                        return Float.valueOf(c1i0n3.getFloat(out.value(), 0.0f));
                    }
                    if (orNull != null) {
                        return Integer.valueOf(c1i0n3.getInt(out.value(), ((Integer) orNull).intValue()));
                    }
                    return Integer.valueOf(c1i0n3.getInt(out.value(), 0));
                }
                return null;
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance, "Proxy.newProxyInstance(c…l\n            }\n        }");
        return objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
    }

    public ReflectiveClosetFactory(Class<?> cls) {
        this.clazz = cls;
        Closet closet = (Closet) cls.getAnnotation(Closet.class);
        if (closet != null) {
            this.closetAnnotation = closet;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Couldn't find @Closet annotation on class ");
        sb.append(cls.getCanonicalName());
        throw new IllegalInvocationException(StringBuilderCache.release(sb));
    }
}
