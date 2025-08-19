package com.ss.android.ugc.aweme.shortvideo.uikit.factory;

import X.C0TTA;
import X.C1257840ijD;
import X.C2285151EPu;
import X.InterfaceC2285161EPv;
import android.app.Activity;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class CreativeStyleSnackBarFactory {
    public static final CreativeStyleSnackBarFactory LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CreativeStyleSnackBarFactory.class, "styleSnackBarService", "getStyleSnackBarService()Lcom/ss/android/ugc/aweme/shortvideo/uikit/ICreativeStyleSnackBarService;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new CreativeStyleSnackBarFactory();
        LIZJ = new C1257840ijD(AFLambdaS348S0000000_50.get$arr$(455));
    }

    @JvmStatic
    public static final C0TTA LIZ(Activity activity, C2285151EPu config) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(config, "config");
        CreativeStyleSnackBarFactory creativeStyleSnackBarFactory = LIZ;
        creativeStyleSnackBarFactory.getClass();
        InterfaceC2285161EPv interfaceC2285161EPv = (InterfaceC2285161EPv) LIZJ.getValue(creativeStyleSnackBarFactory, LIZIZ[0]);
        if (interfaceC2285161EPv != null) {
            return interfaceC2285161EPv.LIZ(activity, config);
        }
        return null;
    }
}
