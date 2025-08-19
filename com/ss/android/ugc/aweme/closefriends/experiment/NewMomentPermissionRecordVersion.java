package com.ss.android.ugc.aweme.closefriends.experiment;

import X.C434701fq;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

@ABKey("new_moment_publish_permission_cache_version")
/* loaded from: classes.dex */
public final class NewMomentPermissionRecordVersion {
    public static final NewMomentPermissionRecordVersion INSTANCE;
    public static final /* synthetic */ KProperty<Object>[] LIZ;
    public static final C434701fq LIZIZ;
    public static final Lazy LIZJ;

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(NewMomentPermissionRecordVersion.class, "cachedPermissionVersion", "getCachedPermissionVersion()I", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZ = new KProperty[]{mutablePropertyReference1Impl};
        INSTANCE = new NewMomentPermissionRecordVersion();
        LIZIZ = new C434701fq();
        LIZJ = LazyKt__LazyJVMKt.lazy((NewMomentPermissionRecordVersion$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.closefriends.experiment.NewMomentPermissionRecordVersion$value$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                return Integer.valueOf(ABManager.getInstance().getIntValue(true, "new_moment_publish_permission_cache_version", 31744, 0));
            }
        });
    }

    public final boolean needClearPermissionRecord() {
        int iIntValue;
        Lazy lazy = LIZJ;
        int iIntValue2 = ((Number) lazy.getValue()).intValue();
        C434701fq c434701fq = LIZIZ;
        KProperty<Object>[] kPropertyArr = LIZ;
        KProperty<Object> property = kPropertyArr[0];
        c434701fq.getClass();
        Intrinsics.checkNotNullParameter(this, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Function0<Integer> function0 = c434701fq.LIZLLL;
        if (function0 != null) {
            iIntValue = function0.invoke().intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue2 <= c434701fq.LIZ().getInt(c434701fq.LIZ, iIntValue)) {
            return false;
        }
        int iIntValue3 = ((Number) lazy.getValue()).intValue();
        KProperty<Object> property2 = kPropertyArr[0];
        Intrinsics.checkNotNullParameter(property2, "property");
        c434701fq.LIZ().storeInt(c434701fq.LIZ, iIntValue3);
        return true;
    }
}
