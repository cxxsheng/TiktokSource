package com.relax.embedding.module;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.relax.embedding.InvokeMethod;
import com.relax.embedding.LLog;
import com.relax.embedding.module.NativeModuleCallback;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.ArrayList;

/* loaded from: classes30.dex */
public class NativeModuleRegistry {
    public static native void nativeRegisterObject(long j, String str, Object[] objArr);

    public static native void nativeUnregisterObject(long j, String str);

    public static void unregisterFunction(long j, String str) {
        try {
            nativeUnregisterObject(j, str);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("unregisterFunction error: ");
            sb.append(str);
            sb.append(" , exception: ");
            sb.append(e);
            LLog.e(StringBuilderCache.release(sb));
        }
    }

    public static void registerFunction(String str, Class<?> cls) throws SecurityException {
        Method[] methods = cls.getMethods();
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < methods.length; i++) {
            try {
                String name = methods[i].getName();
                if (methods[i].isAnnotationPresent(InvokeMethod.class)) {
                    arrayList.add(new NativeModuleStateful(cls, methods[i], name));
                }
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerFunction error: ");
                sb.append(str);
                sb.append(" , exception: ");
                sb.append(e);
                LLog.e(StringBuilderCache.release(sb));
                return;
            }
        }
        nativeRegisterObject(0L, str, arrayList.toArray());
    }

    public static void registerObject(long j, String str, final Object obj) throws SecurityException {
        ArrayList arrayList = new ArrayList();
        Method[] methods = obj.getClass().getMethods();
        for (int i = 0; i < methods.length; i++) {
            try {
                final String name = methods[i].getName();
                if (methods[i].isAnnotationPresent(InvokeMethod.class)) {
                    final Method method = methods[i];
                    arrayList.add(new NativeModule(obj, method, name) { // from class: X.0wK7
                        public final Object LIZ;
                        public final String LIZIZ;
                        public final Method LIZJ;

                        @Override // com.relax.embedding.module.NativeModule
                        public final String getName() {
                            return this.LIZIZ;
                        }

                        {
                            this.LIZ = obj;
                            this.LIZIZ = name;
                            this.LIZJ = method;
                        }

                        @Override // com.relax.embedding.module.NativeModule
                        public final void invoke(String str2, byte[] bArr, NativeModuleCallback nativeModuleCallback) {
                            try {
                                boolean z = C1780420wK5.LIZ;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZJ, this.LIZ, new Object[]{str2, C1780420wK5.LIZ(ByteBuffer.wrap(bArr)), nativeModuleCallback});
                            } catch (Exception e) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Error invoking proxy method: ");
                                sb.append(str2);
                                LLog.e(StringBuilderCache.release(sb));
                                throw new RuntimeException("Error invoking proxy method", e);
                            }
                        }

                        @Override // com.relax.embedding.module.NativeModule
                        public final void invokeNoCodec(String str2, Object obj2, NativeModuleCallback nativeModuleCallback) {
                            try {
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.LIZJ, this.LIZ, new Object[]{str2, obj2, nativeModuleCallback});
                            } catch (Exception e) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("Error invoking proxy method: ");
                                sb.append(str2);
                                LLog.e(StringBuilderCache.release(sb));
                                throw new RuntimeException("Error invoking proxy method", e);
                            }
                        }
                    });
                }
            } catch (Exception e) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerFunction error: ");
                sb.append(str);
                sb.append(" , exception: ");
                sb.append(e);
                LLog.e(StringBuilderCache.release(sb));
                return;
            }
        }
        nativeRegisterObject(j, str, arrayList.toArray());
    }
}
