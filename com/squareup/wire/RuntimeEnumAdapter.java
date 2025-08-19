package com.squareup.wire;

import com.GlobalProxyLancet;
import com.squareup.wire.WireEnum;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes21.dex */
public final class RuntimeEnumAdapter<E extends WireEnum> extends EnumAdapter<E> {
    public Method fromValueMethod;
    public final Class<E> type;

    public int hashCode() {
        return this.type.hashCode();
    }

    private Method getFromValueMethod() throws NoSuchMethodException, SecurityException {
        Method method = this.fromValueMethod;
        if (method != null) {
            return method;
        }
        try {
            Method method2 = this.type.getMethod("fromValue", Integer.TYPE);
            this.fromValueMethod = method2;
            return method2;
        } catch (NoSuchMethodException e) {
            throw new AssertionError(e);
        }
    }

    public RuntimeEnumAdapter(Class<E> cls) {
        super(cls);
        this.type = cls;
    }

    public boolean equals(Object obj) {
        if ((obj instanceof RuntimeEnumAdapter) && ((RuntimeEnumAdapter) obj).type == this.type) {
            return true;
        }
        return false;
    }

    @Override // com.squareup.wire.EnumAdapter
    public E fromValue(int i) {
        try {
            return (E) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(getFromValueMethod(), null, new Object[]{Integer.valueOf(i)});
        } catch (IllegalAccessException | InvocationTargetException e) {
            throw new AssertionError(e);
        }
    }
}
