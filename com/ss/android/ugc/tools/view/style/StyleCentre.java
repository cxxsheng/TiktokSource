package com.ss.android.ugc.tools.view.style;

import X.C1257840ijD;
import X.InterfaceC831610Wd2;
import android.graphics.Typeface;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes14.dex */
public final class StyleCentre {
    public static final StyleCentre LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;
    public static final C1257840ijD LIZLLL;
    public static final C1257840ijD LJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(StyleCentre.class, "fontSource", "getFontSource()Lcom/ss/android/ugc/tools/view/style/IFontSource;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(StyleCentre.class, "defaultFontProvider", "getDefaultFontProvider()Lkotlin/jvm/functions/Function0;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(StyleCentre.class, "styleLaunchHandler", "getStyleLaunchHandler()Lcom/ss/android/ugc/tools/launcher/IStyleLaunchHandler;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        LIZ = new StyleCentre();
        LIZJ = new C1257840ijD(AFLambdaS318S0000000_20.get$arr$(680));
        LIZLLL = new C1257840ijD(AFLambdaS318S0000000_20.get$arr$(679));
        LJ = new C1257840ijD(AFLambdaS348S0000000_50.get$arr$(710));
    }

    @JvmStatic
    public static final Typeface LIZ(String fontName) {
        Intrinsics.checkNotNullParameter(fontName, "fontName");
        StyleCentre styleCentre = LIZ;
        styleCentre.getClass();
        InterfaceC831610Wd2 interfaceC831610Wd2 = (InterfaceC831610Wd2) LIZJ.getValue(styleCentre, LIZIZ[0]);
        if (interfaceC831610Wd2 != null) {
            return interfaceC831610Wd2.getFont(fontName);
        }
        return null;
    }
}
