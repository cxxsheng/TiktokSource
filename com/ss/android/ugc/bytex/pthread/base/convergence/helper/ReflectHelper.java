package com.ss.android.ugc.bytex.pthread.base.convergence.helper;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.concurrent.ThreadPoolExecutor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes.dex */
public final class ReflectHelper {
    public static final /* synthetic */ KProperty[] $$delegatedProperties;
    public static final ReflectHelper INSTANCE;
    public static final Lazy workQueueField$delegate;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ReflectHelper.class), "workQueueField", "getWorkQueueField()Ljava/lang/reflect/Field;");
        Reflection.property1(propertyReference1Impl);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl};
        INSTANCE = new ReflectHelper();
        workQueueField$delegate = LazyKt__LazyJVMKt.lazy((ReflectHelper$workQueueField$2) new Function0<Field>() { // from class: com.ss.android.ugc.bytex.pthread.base.convergence.helper.ReflectHelper$workQueueField$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Field invoke() throws NoSuchFieldException, SecurityException {
                try {
                    Field it = ThreadPoolExecutor.class.getDeclaredField("workQueue");
                    Intrinsics.checkExpressionValueIsNotNull(it, "it");
                    it.setAccessible(true);
                    return it;
                } catch (NoSuchFieldException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.byt9.pt.ba.convergence.h.ReflectHelper$workQueueField$2", "inv1", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                    return null;
                }
            }
        });
    }

    public final Field getWorkQueueField() {
        Lazy lazy = workQueueField$delegate;
        KProperty[] kPropertyArr = $$delegatedProperties;
        return (Field) lazy.getValue();
    }

    public final void setFieldLongValue(Class<?> cls, Object obj, String str, long j) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field field = cls.getDeclaredField(str);
        Intrinsics.checkExpressionValueIsNotNull(field, "field");
        field.setAccessible(true);
        field.set(obj, Long.valueOf(j));
    }

    public final void setFieldValue(Object obj, String str, Object obj2, Class<?> cls) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        if (cls == null) {
            cls = obj.getClass();
        }
        Field field = cls.getDeclaredField(str);
        Intrinsics.checkExpressionValueIsNotNull(field, "field");
        field.setAccessible(true);
        field.set(obj, obj2);
    }
}
