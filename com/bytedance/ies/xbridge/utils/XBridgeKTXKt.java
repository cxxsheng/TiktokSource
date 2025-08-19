package com.bytedance.ies.xbridge.utils;

import X.C970760bGB;
import X.InterfaceC970740bG9;
import com.bytedance.ies.xbridge.model.idl.XBaseModel;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes17.dex */
public final class XBridgeKTXKt {
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0bGB] */
    public static final C970760bGB LIZ(final Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return new InterfaceC970740bG9<Object>() { // from class: X.0bGB
            @Override // X.InterfaceC970740bG9
            public final Object getValue() {
                return obj;
            }
        };
    }

    public static final <T extends XBaseModel> T createXModel(KClass<T> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return (T) XBridgeResultModelArguments.INSTANCE.createModel(JvmClassMappingKt.getJavaClass((KClass) kClass));
    }

    public static final <T extends XBaseModel> T createXModel(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "<this>");
        return (T) XBridgeResultModelArguments.INSTANCE.createModel(cls);
    }
}
