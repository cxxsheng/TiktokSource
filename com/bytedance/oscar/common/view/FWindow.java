package com.bytedance.oscar.common.view;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class FWindow {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final FWindow LJI;

    public static Class LIZJ() {
        Lazy lazy = LIZIZ;
        KProperty[] kPropertyArr = LIZ;
        return (Class) lazy.getValue();
    }

    public static List LIZ() {
        try {
            Lazy lazy = LIZJ;
            KProperty[] kPropertyArr = LIZ;
            Object value = lazy.getValue();
            if (value != null) {
                LJI.getClass();
                Field field = (Field) LJ.getValue();
                if (field != null) {
                    Object obj = field.get(value);
                    if (obj != null) {
                        return (ArrayList) obj;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<android.view.WindowManager.LayoutParams> /* = java.util.ArrayList<android.view.WindowManager.LayoutParams> */");
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.com.v.FWindow", "gp", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return new ArrayList();
    }

    public static List LIZIZ() {
        try {
            Lazy lazy = LIZJ;
            KProperty[] kPropertyArr = LIZ;
            Object value = lazy.getValue();
            if (value != null) {
                LJI.getClass();
                Field field = (Field) LIZLLL.getValue();
                if (field != null) {
                    Object obj = field.get(value);
                    if (obj != null) {
                        return (ArrayList) obj;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.ArrayList<android.view.View> /* = java.util.ArrayList<android.view.View> */");
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.os.com.v.FWindow", "getViews", "java/lang/Throwable", ProfileManager.VERSION);
        }
        return new ArrayList();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FWindow.class), "windowManagerClass", "getWindowManagerClass()Ljava/lang/Class;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FWindow.class), "windowManagerInstance", "getWindowManagerInstance()Ljava/lang/Object;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FWindow.class), "mViewsField", "getMViewsField()Ljava/lang/reflect/Field;");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FWindow.class), "mParams", "getMParams()Ljava/lang/reflect/Field;");
        Reflection.property1(propertyReference1Impl4);
        PropertyReference1Impl propertyReference1Impl5 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(FWindow.class), "mRoots", "getMRoots()Ljava/lang/reflect/Field;");
        Reflection.property1(propertyReference1Impl5);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4, propertyReference1Impl5};
        LJI = new FWindow();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        LIZIZ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS318S0000000_20.get$arr$(117));
        LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS318S0000000_20.get$arr$(118));
        LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS318S0000000_20.get$arr$(116));
        LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS318S0000000_20.get$arr$(114));
        LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS318S0000000_20.get$arr$(115));
    }
}
