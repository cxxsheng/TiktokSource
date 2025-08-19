package com.ss.android.ugc.aweme.mediachoose;

import X.C0RYG;
import X.C1257840ijD;
import X.C677870Qbe;
import X.C703580Rc1;
import X.InterfaceC2313501FaL;
import android.content.Context;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes47.dex */
public final class MediaQueryBusinessManager {
    public static final C677870Qbe LIZIZ;
    public static final /* synthetic */ KProperty<Object>[] LIZJ;
    public static final Lazy<MediaQueryBusinessManager> LIZLLL;
    public final C1257840ijD LIZ = new C1257840ijD(AFLambdaS335S0000000_37.get$arr$(559));

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(MediaQueryBusinessManager.class, "queryDataCallback", "getQueryDataCallback()Lcom/ss/android/ugc/aweme/mediachoose/MediaQueryBusinessManager$QueryDataCallback;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZJ = new KProperty[]{mutablePropertyReference1Impl};
        LIZIZ = new C677870Qbe();
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS348S0000000_50.get$arr$(380));
    }

    public final void LIZJ(int i, int i2) {
        InterfaceC2313501FaL interfaceC2313501FaL = (InterfaceC2313501FaL) this.LIZ.getValue(this, LIZJ[0]);
        if (interfaceC2313501FaL != null) {
            interfaceC2313501FaL.LIZ(i, i2);
        }
    }

    public final List<MediaModel> LIZ(Context context, int i, int i2, C0RYG c0ryg, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZJ(i3, 2);
        return C703580Rc1.LJ(context, i, i2, c0ryg);
    }

    public final List<MediaModel> LIZIZ(Context context, int i, int i2, C0RYG c0ryg, int i3) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZJ(i3, 1);
        return C703580Rc1.LJIIJJI(context, i, i2, c0ryg);
    }
}
