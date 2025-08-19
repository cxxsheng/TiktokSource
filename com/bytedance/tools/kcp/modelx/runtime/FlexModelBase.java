package com.bytedance.tools.kcp.modelx.runtime;

import X.C17P4;
import X.C21247417yf;
import X.C21248417yp;
import X.C21249917z4;
import X.InterfaceC21248017yl;
import X.InterfaceC21248117ym;
import X.InterfaceC21248217yn;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes39.dex */
public abstract class FlexModelBase<SELF extends FlexModel<SELF>> extends SerializableObjectBase<SELF> implements FlexModel<SELF> {
    public static final C21248417yp Companion = new Object() { // from class: X.17yp
    };
    public static final ConcurrentHashMap<Class<?>, Constructor<?>> constructorCache = new ConcurrentHashMap<>();
    public final transient ConcurrentHashMap<Class<?>, InterfaceC21248217yn<?>> extensionCache;
    public final transient C21249917z4<Map<Class<?>, Object>> extensionValues;
    public final transient Map<String, Object> extraMaps;
    public final transient Class<SELF> flexInterfaceType;

    public final void setThreadSafe(boolean z) {
        this.extensionValues.LIZIZ = z;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public FlexModelBase(KClass<SELF> flexInterfaceType) {
        this(JvmClassMappingKt.getJavaClass((KClass) flexInterfaceType));
        Intrinsics.checkNotNullParameter(flexInterfaceType, "flexInterfaceType");
    }

    public final <T> T get(C17P4<T> key) {
        Intrinsics.checkNotNullParameter(key, "key");
        T t2 = (T) this.extraMaps.get(key.getName());
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public FlexModelBase(Class<SELF> flexInterfaceType) {
        Intrinsics.checkNotNullParameter(flexInterfaceType, "flexInterfaceType");
        this.flexInterfaceType = flexInterfaceType;
        this.extensionCache = new ConcurrentHashMap<>(0);
        this.extensionValues = new C21249917z4<>();
        this.extraMaps = new LinkedHashMap();
    }

    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public final <R extends InterfaceC21248217yn<SELF>> R castTo(Class<R> type) {
        Intrinsics.checkNotNullParameter(type, "type");
        R r = (R) castToOrNull(type);
        if (r != null) {
            return r;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed to cast from ");
        sb.append(getClass());
        sb.append(" to ");
        sb.append(type);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.tools.kcp.modelx.runtime.FlexModel, com.bytedance.kmp.gamecp.base.message.model.ITeamPlayApplyListChangeMessage
    public final <R extends InterfaceC21248217yn<SELF>> R castToOrNull(Class<R> type) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Object obj;
        Constructor<?> constructorPutIfAbsent;
        Intrinsics.checkNotNullParameter(type, "type");
        if (this instanceof InterfaceC21248217yn) {
            Object flexInstance = ((InterfaceC21248217yn) this).getFlexInstance();
            Intrinsics.checkNotNull(flexInstance, "null cannot be cast to non-null type SELF of com.bytedance.tools.kcp.modelx.runtime.FlexModelBase");
            return (R) ((FlexModel) flexInstance).castToOrNull(type);
        }
        R r = (R) this.extensionCache.get(type);
        if (r != null) {
            return r;
        }
        InterfaceC21248117ym interfaceC21248117ymLIZ = C21247417yf.LIZ.LIZ(type);
        if (interfaceC21248117ymLIZ == null) {
            return null;
        }
        if ((interfaceC21248117ymLIZ instanceof InterfaceC21248017yl) && Intrinsics.areEqual(((InterfaceC21248017yl) interfaceC21248117ymLIZ).getType().LIZ, getDataNode().requireMetaForSerialization$lib_modelx(this).getType().LIZ)) {
            if (this instanceof FlexModelDelegate) {
                obj = ((FlexModelDelegate) this).actualModel;
            } else {
                obj = this;
            }
            ConcurrentHashMap<Class<?>, Constructor<?>> concurrentHashMap = constructorCache;
            Class<?> clsLIZ = interfaceC21248117ymLIZ.LIZ();
            Constructor<?> constructor = concurrentHashMap.get(clsLIZ);
            if (constructor == null && (constructorPutIfAbsent = concurrentHashMap.putIfAbsent(clsLIZ, (constructor = interfaceC21248117ymLIZ.LIZ().getConstructor(this.flexInterfaceType)))) != null) {
                constructor = constructorPutIfAbsent;
            }
            Object objNewInstance = constructor.newInstance(obj);
            Intrinsics.checkNotNull(objNewInstance, "null cannot be cast to non-null type R of com.bytedance.tools.kcp.modelx.runtime.FlexModelBase.castToOrNull");
            R r2 = (R) objNewInstance;
            if (!(r2 instanceof ModelExtensionBase)) {
                ((SerializableObjectBase) r2).getDataNode().initWith(getDataNode(), r2);
            }
            this.extensionCache.put(type, r2);
            return r2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("different proto name found, this: ");
        sb.append(getDataNode().requireMetaForSerialization$lib_modelx(this).getType().LIZ);
        sb.append(", incoming: ");
        sb.append(((InterfaceC21248017yl) interfaceC21248117ymLIZ).getType().LIZ);
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalStateException(strRelease);
    }

    public final <T> void set(C17P4<T> key, T t2) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (t2 != null) {
            this.extraMaps.put(key.getName(), t2);
        }
    }
}
