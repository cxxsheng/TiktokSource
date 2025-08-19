package com.bytedance.sdk.xbridge.cn.registry.core.utils;

import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseModel;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes26.dex */
public final class XBridgeKTXKt {
    public static final IXAssignDir<Object> assignX(final Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return new IXAssignDir<Object>() { // from class: X.0pF3
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.utils.IXAssignDir
            public final Object getValue() {
                return obj;
            }
        };
    }

    public static final <T extends XBaseModel> T createXModel(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return (T) XBridgeResultModelArguments.INSTANCE.createModel(cls);
    }

    public static final <T extends XBaseModel> T createXModel(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return (T) XBridgeResultModelArguments.INSTANCE.createModel(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }
}
