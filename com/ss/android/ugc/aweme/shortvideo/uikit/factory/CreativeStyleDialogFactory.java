package com.ss.android.ugc.aweme.shortvideo.uikit.factory;

import X.C1257840ijD;
import X.C1DRD;
import X.C2260261DSb;
import X.InterfaceC1388040m7D;
import X.InterfaceC428000Gjb;
import android.content.Context;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes24.dex */
public final class CreativeStyleDialogFactory {
    public static final CreativeStyleDialogFactory LIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZIZ;
    public static final C1257840ijD LIZJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(CreativeStyleDialogFactory.class, "styleDialogService", "getStyleDialogService()Lcom/ss/android/ugc/aweme/shortvideo/uikit/ICreativeStyleDialogService;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZIZ = new KProperty[]{mutablePropertyReference1Impl};
        LIZ = new CreativeStyleDialogFactory();
        LIZJ = new C1257840ijD(AFLambdaS327S0000000_29.get$arr$(538));
    }

    @JvmStatic
    public static final InterfaceC428000Gjb LIZ(Context context, int i, C1DRD dialogBuilder) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dialogBuilder, "dialogBuilder");
        dialogBuilder.LIZ.LJIL = i;
        CreativeStyleDialogFactory creativeStyleDialogFactory = LIZ;
        creativeStyleDialogFactory.getClass();
        InterfaceC1388040m7D c2260261DSb = (InterfaceC1388040m7D) LIZJ.getValue(creativeStyleDialogFactory, LIZIZ[0]);
        if (c2260261DSb == null) {
            c2260261DSb = new C2260261DSb();
        }
        return c2260261DSb.LIZ(context, dialogBuilder);
    }
}
