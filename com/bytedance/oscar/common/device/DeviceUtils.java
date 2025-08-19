package com.bytedance.oscar.common.device;

import X.C0G0J;
import X.C0WE2;
import android.content.Context;
import android.content.res.Resources;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class DeviceUtils {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Context LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final DeviceUtils LJI;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeviceUtils.class), "osVersion", "getOsVersion()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeviceUtils.class), "deviceType", "getDeviceType()Ljava/lang/String;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeviceUtils.class), "isFirstLaunch2", "isFirstLaunch2()Z");
        Reflection.property1(propertyReference1Impl3);
        PropertyReference1Impl propertyReference1Impl4 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(DeviceUtils.class), "deviceFreshRate", "getDeviceFreshRate()F");
        Reflection.property1(propertyReference1Impl4);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3, propertyReference1Impl4};
        LJI = new DeviceUtils();
        Intrinsics.checkExpressionValueIsNotNull(Locale.getDefault(), "Locale.getDefault()");
        Context context = C0WE2.LIZIZ;
        if (context == null) {
            Intrinsics.throwNpe();
        }
        LIZIZ = context;
        LIZJ = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(105));
        LIZLLL = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(104));
        Resources resources = context.getResources();
        if (resources != null) {
            resources.getDisplayMetrics();
        }
        LJ = C0G0J.LIZ(AFLambdaS306S0000000_10.get$arr$(88));
        LJFF = C0G0J.LIZ(AFLambdaS318S0000000_20.get$arr$(103));
    }
}
