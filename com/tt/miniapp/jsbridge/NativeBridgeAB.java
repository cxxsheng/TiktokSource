package com.tt.miniapp.jsbridge;

import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleModel;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class NativeBridgeAB {
    public static final NativeBridgeAB INSTANCE = new NativeBridgeAB();
    public static final Lazy minBaseBundleVersion$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(545));

    @JvmStatic
    public static /* synthetic */ void getMinBaseBundleVersion$annotations() {
    }

    public final long getMinBaseBundleVersionForTest() {
        return getMinBaseBundleVersion();
    }

    public static final long getMinBaseBundleVersion() {
        return ((Number) minBaseBundleVersion$delegate.getValue()).longValue();
    }

    @JvmStatic
    public static final boolean available(IBaseBundleModel baseBundleModel) {
        Intrinsics.checkNotNullParameter(baseBundleModel, "baseBundleModel");
        long minBaseBundleVersion = getMinBaseBundleVersion();
        if (minBaseBundleVersion != 0 && baseBundleModel.getVersionInfo().getUpdateVersionInt() >= minBaseBundleVersion) {
            return true;
        }
        return false;
    }
}
