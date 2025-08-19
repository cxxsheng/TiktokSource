package com.bytedance.bdp.appbase.context.service.base;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AbsContextServiceFetcher {
    public static final Companion Companion = new Companion();
    public static final AbsContextServiceFetcher EMPTY = new AbsContextServiceFetcher() { // from class: X.0JHk
        @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
        public final Class<ContextService<?>> getContextServiceImplClass(String contextServiceClassName) {
            Intrinsics.checkNotNullParameter(contextServiceClassName, "contextServiceClassName");
            return null;
        }

        @Override // com.bytedance.bdp.appbase.context.service.base.AbsContextServiceFetcher
        public final HashMap<Class<?>, Class<ContextService<?>>> getContextServiceImplClassMap() {
            return new HashMap<>();
        }
    };
    public final Lazy mContextServiceImplClassMap$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS842S0100000_11(this, 245));

    public abstract Class<ContextService<?>> getContextServiceImplClass(String str);

    public abstract HashMap<Class<?>, Class<ContextService<?>>> getContextServiceImplClassMap();

    public static final class Companion {
        public final AbsContextServiceFetcher getEMPTY() {
            return AbsContextServiceFetcher.EMPTY;
        }
    }

    public final Map<Class<?>, Class<ContextService<?>>> getAllContextServiceClass() {
        return getMContextServiceImplClassMap();
    }

    private final HashMap<Class<?>, Class<ContextService<?>>> getMContextServiceImplClassMap() {
        return (HashMap) this.mContextServiceImplClassMap$delegate.getValue();
    }

    public final <T extends ContextService<?>> T createContextServiceImpl(BdpAppContext appContext, Class<T> contextServiceClass) {
        Class<ContextService<?>> contextServiceImplClass;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(contextServiceClass, "contextServiceClass");
        if (Intrinsics.areEqual(this, EMPTY)) {
            return null;
        }
        if (ProcessUtil.isMiniGameProcess(appContext.getApplicationContext())) {
            String canonicalName = contextServiceClass.getCanonicalName();
            if ((canonicalName == null || (contextServiceImplClass = getContextServiceImplClass(canonicalName)) == null) && (contextServiceImplClass = getMContextServiceImplClassMap().get(contextServiceClass)) == null) {
                return null;
            }
        } else {
            contextServiceImplClass = getMContextServiceImplClassMap().get(contextServiceClass);
            if (contextServiceImplClass == null) {
                return null;
            }
        }
        return (T) generateContextServiceImpl(appContext, contextServiceImplClass);
    }

    private final ContextService<?> generateContextServiceImpl(BdpAppContext bdpAppContext, Class<ContextService<?>> cls) throws IllegalAccessException, InstantiationException, SecurityException, IllegalArgumentException, InvocationTargetException {
        Constructor<?>[] declaredConstructors = cls.getDeclaredConstructors();
        if (declaredConstructors != null && declaredConstructors.length != 0) {
            int length = declaredConstructors.length;
            int i = 0;
            while (true) {
                ContextService<?> contextService = null;
                if (i < length) {
                    Constructor<?> constructor = declaredConstructors[i];
                    Class<?>[] parameterTypes = constructor.getParameterTypes();
                    if (parameterTypes != null && parameterTypes.length == 1 && parameterTypes[0].isInstance(bdpAppContext)) {
                        constructor.setAccessible(true);
                        Object objNewInstance = constructor.newInstance(bdpAppContext);
                        if (objNewInstance != null && !(objNewInstance instanceof ContextService)) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("not ContextService ");
                            sb.append(cls);
                            BdpLogger.logOrThrow("AbsContextServiceFetcher", new IllegalArgumentException(StringBuilderCache.release(sb)));
                        } else {
                            contextService = (ContextService) objNewInstance;
                            if (contextService != null) {
                                contextService.init$bdp_infrastructure_release();
                                return contextService;
                            }
                        }
                        return contextService;
                    }
                    i++;
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cannot find correct constructor ");
                    sb2.append(cls);
                    BdpLogger.logOrThrow("AbsContextServiceFetcher", new RuntimeException(StringBuilderCache.release(sb2)));
                    return null;
                }
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Can't get even one available constructor for ");
            sb3.append(cls);
            throw new IllegalArgumentException(StringBuilderCache.release(sb3));
        }
    }
}
