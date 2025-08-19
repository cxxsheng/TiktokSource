package com.ss.android.ugc.aweme.notification.general.utils;

import X.InterfaceC525700Kcn;
import com.bytedance.sdk.xbridge.cn.storage.utils.INativeStorage;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class StorageUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(527));

    public static INativeStorage LIZ() {
        return (INativeStorage) LIZ.getValue();
    }

    public static void LIZIZ(Boolean bool) {
        if (LIZ() instanceof InterfaceC525700Kcn) {
            INativeStorage iNativeStorageLIZ = LIZ();
            Intrinsics.checkNotNull(iNativeStorageLIZ, "null cannot be cast to non-null type com.bytedance.sdk.xbridge.cn.storage.utils.IBizNativeStorage");
            ((InterfaceC525700Kcn) iNativeStorageLIZ).LIZIZ("aweme_notice", "should_refresh_on_resume", bool, "x.setStorageItem", null);
            return;
        }
        LIZ().setStorageItem("should_refresh_on_resume", bool, null, "x.setStorageItem", null);
    }
}
