package com.bytedance.sdk.xbridge.cn.protocol;

import X.C1430050nCy;
import X.C1430060nCz;
import X.C704702iI;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class MethodFinder {
    public static final C1430050nCy Companion = new Object() { // from class: X.0nCy
    };
    public static final Class<Object> LOAD_FAILED_CLASS = Object.class;
    public final Lazy creatorClassCache$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(126));
    public final Lazy statefulMethodCache$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(470));

    public boolean canLoadWithBiz(String bizId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        return true;
    }

    public abstract String getPrefix();

    public abstract IDLXBridgeMethod loadMethod(String str);

    public void release() {
        getStatefulMethodCache().release();
    }

    private final ConcurrentHashMap<String, Class<?>> getCreatorClassCache() {
        return (ConcurrentHashMap) this.creatorClassCache$delegate.getValue();
    }

    public final StatefulMethodRepository getStatefulMethodCache() {
        return (StatefulMethodRepository) this.statefulMethodCache$delegate.getValue();
    }

    public final void registerStatefulMethod(IDLXBridgeMethod method) {
        Intrinsics.checkNotNullParameter(method, "method");
        if (!(method instanceof StatefulMethod)) {
            return;
        }
        getStatefulMethodCache().put("", method);
    }

    public final Class<?> findCreatorClass(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Class<?> cls = getCreatorClassCache().get(methodName);
        if (cls == null) {
            try {
                Class<?> creatorClassLoaded = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(C704702iI.LIZ(methodName, getPrefix()));
                ConcurrentHashMap<String, Class<?>> creatorClassCache = getCreatorClassCache();
                Intrinsics.checkNotNullExpressionValue(creatorClassLoaded, "creatorClassLoaded");
                creatorClassCache.put(methodName, creatorClassLoaded);
                return creatorClassLoaded;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.pro12.met17", "fincre2cla", "java/lang/Throwable", ProfileManager.VERSION);
                getCreatorClassCache().put(methodName, LOAD_FAILED_CLASS);
                return null;
            }
        }
        if (Intrinsics.areEqual(cls, LOAD_FAILED_CLASS)) {
            return null;
        }
        return cls;
    }

    public IDLXBridgeMethod loadMethodWithNamespace(String namespace, String methodName) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return loadMethod(methodName);
    }

    public IDLXBridgeMethod findMethod(String bizId, String methodName) {
        IDLXBridgeMethod iDLXBridgeMethodLoadMethodWithNamespace;
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        IDLXBridgeMethod iDLXBridgeMethod = getStatefulMethodCache().get(bizId, methodName);
        if (iDLXBridgeMethod != null) {
            return iDLXBridgeMethod;
        }
        if (!canLoadWithBiz(bizId) || (iDLXBridgeMethodLoadMethodWithNamespace = loadMethodWithNamespace(bizId, methodName)) == null) {
            return null;
        }
        if (iDLXBridgeMethodLoadMethodWithNamespace instanceof StatefulMethod) {
            getStatefulMethodCache().put(bizId, iDLXBridgeMethodLoadMethodWithNamespace);
            return iDLXBridgeMethodLoadMethodWithNamespace;
        }
        C1430060nCz.LIZJ.put(bizId, iDLXBridgeMethodLoadMethodWithNamespace);
        return iDLXBridgeMethodLoadMethodWithNamespace;
    }

    public static /* synthetic */ IDLXBridgeMethod findMethod$default(MethodFinder methodFinder, String str, String str2, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                str = "";
            }
            return methodFinder.findMethod(str, str2);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findMethod");
    }
}
