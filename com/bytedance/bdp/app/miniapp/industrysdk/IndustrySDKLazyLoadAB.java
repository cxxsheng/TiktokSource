package com.bytedance.bdp.app.miniapp.industrysdk;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class IndustrySDKLazyLoadAB {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(90));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(91));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(85));
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(88));
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(87));
    public static final Lazy LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(89));
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(84));
    public static final Lazy LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(86));

    @JvmStatic
    public static final boolean LIZ(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        if (!((Boolean) LIZIZ.getValue()).booleanValue()) {
            return false;
        }
        return !((HashSet) LIZJ.getValue()).contains(appId);
    }

    @JvmStatic
    public static final boolean LIZIZ(MiniAppMetaInfo miniAppMetaInfo, IBaseBundleVersionInfo baseBundleVersion) {
        Intrinsics.checkNotNullParameter(baseBundleVersion, "baseBundleVersion");
        boolean z = false;
        if (((Boolean) LJ.getValue()).booleanValue() && baseBundleVersion.getUpdateVersionInt() >= ((Number) LJFF.getValue()).intValue()) {
            if (miniAppMetaInfo == null || !miniAppMetaInfo.dependIndustrySdk) {
                return false;
            }
            if (((HashSet) LJII.getValue()).contains(miniAppMetaInfo.appId)) {
                return true;
            }
            if (((Boolean) LJI.getValue()).booleanValue() && miniAppMetaInfo.isUsedIndustrySdkApi()) {
                return true;
            }
            return false;
        }
        if (miniAppMetaInfo != null && !miniAppMetaInfo.dependIndustrySdk) {
            z = true;
        }
        return !z;
    }
}
