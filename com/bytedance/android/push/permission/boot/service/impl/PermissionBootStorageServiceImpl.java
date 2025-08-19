package com.bytedance.android.push.permission.boot.service.impl;

import X.C2033907rC;
import X.C451110Hfm;
import com.bytedance.push.settings.PushOnlineSettings;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes3.dex */
public final class PermissionBootStorageServiceImpl {
    public static final /* synthetic */ KProperty[] LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final PermissionBootStorageServiceImpl LJ;

    public static PushOnlineSettings LIZ() {
        Lazy lazy = LIZLLL;
        KProperty[] kPropertyArr = LIZ;
        return (PushOnlineSettings) lazy.getValue();
    }

    public static C2033907rC LIZJ() {
        Lazy lazy = LIZJ;
        KProperty[] kPropertyArr = LIZ;
        return (C2033907rC) lazy.getValue();
    }

    public final C451110Hfm LIZIZ() {
        C451110Hfm c451110HfmLJLZ = LIZ().LJLZ();
        Intrinsics.checkExpressionValueIsNotNull(c451110HfmLJLZ, "onlineSettings.permissionBootSettings()");
        return c451110HfmLJLZ;
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PermissionBootStorageServiceImpl.class), "storage", "getStorage()Lcom/bytedance/push/settings/storage/SingleProcessStorage;");
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PermissionBootStorageServiceImpl.class), "pushPermissionBootHistory", "getPushPermissionBootHistory()Lcom/bytedance/android/push/permission/boot/model/PushPermissionBootHistory;");
        Reflection.property1(propertyReference1Impl2);
        PropertyReference1Impl propertyReference1Impl3 = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(PermissionBootStorageServiceImpl.class), "onlineSettings", "getOnlineSettings()Lcom/bytedance/push/settings/PushOnlineSettings;");
        Reflection.property1(propertyReference1Impl3);
        LIZ = new KProperty[]{propertyReference1Impl, propertyReference1Impl2, propertyReference1Impl3};
        LJ = new PermissionBootStorageServiceImpl();
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(22));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(21));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(20));
    }
}
