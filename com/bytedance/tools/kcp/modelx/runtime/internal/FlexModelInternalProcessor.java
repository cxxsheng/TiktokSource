package com.bytedance.tools.kcp.modelx.runtime.internal;

import X.C21248617yr;
import X.C21250317z8;
import X.C260340A2b;
import X.InterfaceC21250017z5;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Constructor;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FlexModelInternalProcessor {
    public static final Object LIZ = new Object();
    public static final Map<Class<?>, Object> LIZIZ = new ConcurrentHashMap();
    public static final Map<Class<?>, Constructor<?>> LIZJ = new ConcurrentHashMap();
    public static final Map<C260340A2b, InterfaceC21250017z5<?>> LIZLLL = new LinkedHashMap();
    public static final Map<String, Function1<C260340A2b, InterfaceC21250017z5<?>>> LJ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LJ = linkedHashMap;
        LIZLLL(C21250317z8.LIZIZ);
        LIZLLL(C21250317z8.LIZ);
        LIZLLL(C21250317z8.LIZJ);
        LIZLLL(C21250317z8.LIZLLL);
        LIZLLL(C21250317z8.LJ);
        LIZLLL(C21250317z8.LJFF);
        linkedHashMap.put("CustomProtoModel", C21250317z8.LJI);
    }

    public static void LIZLLL(InterfaceC21250017z5 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        C260340A2b type = handler.getType();
        if (type instanceof C260340A2b) {
            LIZLLL.put(type, handler);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("custom type must be created by ");
        sb.append(new FlexModelInternalProcessor$registerCustomPrimitiveHandler$1$1(C21248617yr.LIZ).getName());
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public static Constructor LJFF(Class type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Constructor constructorLIZJ = LIZJ(type);
        if (constructorLIZJ != null) {
            return constructorLIZJ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed to find constructor with ProtoReader with type: ");
        sb.append(type);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }

    public static Constructor LIZ(Class type) throws SecurityException {
        Intrinsics.checkNotNullParameter(type, "type");
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZJ;
        Object obj = concurrentHashMap.get(type);
        if (obj == null) {
            Constructor<?>[] constructors = type.getConstructors();
            Intrinsics.checkNotNullExpressionValue(constructors, "getConstructors(...)");
            obj = null;
            boolean z = false;
            for (Constructor<?> constructor : constructors) {
                if (constructor.getParameterTypes().length == 1) {
                    if (!z) {
                        obj = constructor;
                        z = true;
                    } else {
                        throw new IllegalArgumentException("Array contains more than one matching element.");
                    }
                }
            }
            if (z) {
                Intrinsics.checkNotNullExpressionValue(obj, "single(...)");
                concurrentHashMap.put(type, obj);
            } else {
                throw new NoSuchElementException("Array contains no element matching the predicate.");
            }
        }
        return (Constructor) obj;
    }

    public static Constructor LIZJ(Class cls) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
        Object objCreateFailure = concurrentHashMap.get(cls);
        Object obj = LIZ;
        if (objCreateFailure == null) {
            try {
                objCreateFailure = cls.getConstructor(ProtoReader.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.t.kc.mod28.ru.in.FlexModelInternalProcessor", "findConstructorWithReaderFor", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = obj;
            }
            Intrinsics.checkNotNullExpressionValue(objCreateFailure, "getOrDefault(...)");
            concurrentHashMap.put(cls, objCreateFailure);
        }
        if (objCreateFailure == obj) {
            return null;
        }
        Intrinsics.checkNotNull(objCreateFailure, "null cannot be cast to non-null type java.lang.reflect.Constructor<*>");
        return (Constructor) objCreateFailure;
    }

    public static InterfaceC21250017z5 LJ(C260340A2b type) {
        Intrinsics.checkNotNullParameter(type, "type");
        InterfaceC21250017z5 interfaceC21250017z5 = (InterfaceC21250017z5) ((LinkedHashMap) LIZLLL).get(type);
        if (interfaceC21250017z5 == null) {
            Function1 function1 = (Function1) ((LinkedHashMap) LJ).get(type.LIZ);
            if (function1 == null || (interfaceC21250017z5 = (InterfaceC21250017z5) function1.invoke(type)) == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("failed to require handler by type: ");
                sb.append(type);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalStateException(strRelease);
            }
        }
        return interfaceC21250017z5;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object LIZIZ(com.bytedance.android.tools.pbadapter.runtime.ProtoReader r4, java.lang.Class r5) throws java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            java.lang.String r0 = "type"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "reader"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            boolean r0 = r5.isInterface()
            if (r0 == 0) goto L5e
            X.17ye r0 = X.C21247417yf.LIZ
            X.17ym r0 = r0.LIZ(r5)
            if (r0 == 0) goto L3a
            java.lang.Class r0 = r0.LIZ()
            if (r0 == 0) goto L3a
        L1e:
            java.lang.reflect.Constructor r2 = LIZJ(r0)
            if (r2 == 0) goto L3a
            r0 = 1
            java.lang.Object[] r1 = new java.lang.Object[r0]
            r0 = 0
            r1[r0] = r4
            java.lang.Object r1 = r2.newInstance(r1)
            java.lang.String r0 = "null cannot be cast to non-null type T of com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelInternalProcessor.decodeMessageOrNull"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
        L33:
            if (r1 != 0) goto L39
        L35:
            java.lang.Object r1 = X.C21249117yw.LIZ(r5)
        L39:
            return r1
        L3a:
            X.17ye r3 = X.C21247417yf.LIZ
            X.17ym r2 = r3.LIZ(r5)
            if (r2 == 0) goto L35
            boolean r0 = r2 instanceof X.C21247717yi
            if (r0 == 0) goto L4d
            r0 = r2
            X.17yi r0 = (X.C21247717yi) r0
            boolean r0 = r0.d
            if (r0 != 0) goto L35
        L4d:
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r1 = new com.bytedance.tools.kcp.modelx.runtime.FlexDataNode
            r0 = r2
            X.17yl r0 = (X.InterfaceC21248017yl) r0
            X.17yg r0 = r3.LIZJ(r0)
            r1.<init>(r4, r0)
            java.lang.Object r1 = r2.LIZLLL(r1)
            goto L33
        L5e:
            r0 = r5
            goto L1e
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelInternalProcessor.LIZIZ(com.bytedance.android.tools.pbadapter.runtime.ProtoReader, java.lang.Class):java.lang.Object");
    }
}
