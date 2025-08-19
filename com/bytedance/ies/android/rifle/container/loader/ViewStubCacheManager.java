package com.bytedance.ies.android.rifle.container.loader;

import X.C1542500q8L;
import android.util.SparseArray;
import com.bytedance.ies.android.rifle.container.RifleContainerView;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes26.dex */
public final class ViewStubCacheManager {
    public static final /* synthetic */ KProperty[] LIZIZ;
    public static final Lazy LIZJ;
    public static final C1542500q8L LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(133));

    public final SparseArray<WeakReference<RifleContainerView>> LIZ() {
        Lazy lazy = this.LIZ;
        KProperty[] kPropertyArr = LIZIZ;
        return (SparseArray) lazy.getValue();
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(ViewStubCacheManager.class), "stubInflatedViewMap", "getStubInflatedViewMap()Landroid/util/SparseArray;");
        Reflection.property1(propertyReference1Impl);
        LIZIZ = new KProperty[]{propertyReference1Impl};
        LIZLLL = new C1542500q8L();
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(132));
    }
}
