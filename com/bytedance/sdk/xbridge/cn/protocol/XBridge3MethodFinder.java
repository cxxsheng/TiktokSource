package com.bytedance.sdk.xbridge.cn.protocol;

import X.C1019710cX8;
import X.C704702iI;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes25.dex */
public final class XBridge3MethodFinder extends MethodFinder {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(102));

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final String getPrefix() {
        return "xbridge3";
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod loadMethod(String methodName) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        return LIZIZ("", methodName);
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final boolean canLoadWithBiz(String bizId) {
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        if (!Intrinsics.areEqual("webcast", bizId) && !Intrinsics.areEqual("host", bizId)) {
            return C1019710cX8.LIZ.contains(bizId);
        }
        return true;
    }

    public final IDLXBridgeMethod LIZIZ(String namespace, String methodName) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        try {
            Class<?> clsLIZ = LIZ(namespace, methodName);
            if (clsLIZ == null) {
                return null;
            }
            Method declaredMethod = clsLIZ.getDeclaredMethod("create", new Class[0]);
            declaredMethod.setAccessible(true);
            return (IDLXBridgeMethod) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.pro12.xbr16", "loadMethodInternal", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.bytedance.sdk.xbridge.cn.protocol.MethodFinder
    public final IDLXBridgeMethod loadMethodWithNamespace(String namespace, String methodName) {
        Intrinsics.checkNotNullParameter(namespace, "namespace");
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        if (!Intrinsics.areEqual("webcast", namespace) && !Intrinsics.areEqual("host", namespace)) {
            return LIZIZ(namespace, methodName);
        }
        return LIZIZ("", methodName);
    }

    public final Class<?> LIZ(String namespace, String methodName) {
        ConcurrentHashMap concurrentHashMap;
        boolean z;
        String strRelease;
        if (((ConcurrentHashMap) this.LIZ.getValue()).get(namespace) == null) {
            concurrentHashMap = new ConcurrentHashMap(100);
            ((ConcurrentHashMap) this.LIZ.getValue()).put(namespace, concurrentHashMap);
        } else {
            Object obj = ((ConcurrentHashMap) this.LIZ.getValue()).get(namespace);
            Intrinsics.checkNotNull(obj);
            concurrentHashMap = (ConcurrentHashMap) obj;
        }
        Class<?> cls = (Class) concurrentHashMap.get(methodName);
        if (cls == null) {
            if (namespace != null && namespace.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                strRelease = C704702iI.LIZ(methodName, "xbridge3");
            } else {
                Intrinsics.checkNotNullParameter(namespace, "namespace");
                Intrinsics.checkNotNullParameter(methodName, "methodName");
                String strReplace$default = StringsKt__StringsJVMKt.replace$default(methodName, ".", "_", false, 4, (Object) null);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("com.bytedance.xbridge.cn.gen.xbridge3_");
                sb.append(namespace);
                sb.append("_Creator_");
                sb.append(strReplace$default);
                strRelease = StringBuilderCache.release(sb);
            }
            try {
                Class<?> creatorClassLoaded = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(strRelease);
                Intrinsics.checkNotNullExpressionValue(creatorClassLoaded, "creatorClassLoaded");
                concurrentHashMap.put(methodName, creatorClassLoaded);
                return creatorClassLoaded;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.xb.cn.pro12.xbr16", "findCreatorClassWithCache", "java/lang/Throwable", ProfileManager.VERSION);
                MethodFinder.Companion.getClass();
                concurrentHashMap.put(methodName, MethodFinder.LOAD_FAILED_CLASS);
                return null;
            }
        }
        MethodFinder.Companion.getClass();
        if (Intrinsics.areEqual(cls, MethodFinder.LOAD_FAILED_CLASS)) {
            return null;
        }
        return cls;
    }
}
