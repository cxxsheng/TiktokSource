package com.relax.embedding.module;

import X.C1780420wK5;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.HashMap;

/* loaded from: classes30.dex */
public class NativeModuleStateful extends NativeModule {
    public Class<?> statefulClazz;
    public Method statefulMethod;
    public String statefulMethodName;
    public static HashMap<String, Object> registry = new HashMap<>();
    public static final Object lock = new Object();

    @Override // com.relax.embedding.module.NativeModule
    public String getName() {
        return this.statefulMethodName;
    }

    public NativeModuleStateful(Class<?> cls, Method method, String str) {
        this.statefulMethod = method;
        this.statefulMethodName = str;
        this.statefulClazz = cls;
    }

    @Override // com.relax.embedding.module.NativeModule
    public void invokeNoCodec(String str, Object obj, NativeModuleCallback nativeModuleCallback) throws IllegalAccessException, InstantiationException {
        try {
            Object objNewInstance = registry.get(this.statefulClazz.getCanonicalName());
            if (objNewInstance == null) {
                objNewInstance = this.statefulClazz.newInstance();
                registry.put(this.statefulClazz.getCanonicalName(), objNewInstance);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.statefulMethod, objNewInstance, new Object[]{str, obj, nativeModuleCallback});
        } catch (Exception e) {
            throw new RuntimeException("Error invoking static method", e);
        }
    }

    @Override // com.relax.embedding.module.NativeModule
    public void invoke(String str, byte[] bArr, NativeModuleCallback nativeModuleCallback) throws IllegalAccessException, InstantiationException {
        try {
            boolean z = C1780420wK5.LIZ;
            Object objLIZ = C1780420wK5.LIZ(ByteBuffer.wrap(bArr));
            Object objNewInstance = registry.get(this.statefulClazz.getCanonicalName());
            if (objNewInstance == null) {
                objNewInstance = this.statefulClazz.newInstance();
                registry.put(this.statefulClazz.getCanonicalName(), objNewInstance);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.statefulMethod, objNewInstance, new Object[]{str, objLIZ, nativeModuleCallback});
        } catch (Exception e) {
            throw new RuntimeException("Error invoking static method", e);
        }
    }
}
