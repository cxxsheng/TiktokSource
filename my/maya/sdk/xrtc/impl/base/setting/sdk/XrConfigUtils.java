package my.maya.sdk.xrtc.impl.base.setting.sdk;

import X.C1820620xMv;
import com.bytedance.android.xr.xrsdk_api.base.setting.IXrConfigFetchApi;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;

/* loaded from: classes31.dex */
public final class XrConfigUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(840));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS334S0000000_36.get$arr$(839));

    public static C1820620xMv LIZ() {
        C1820620xMv c1820620xMvLJJIFFI;
        IXrConfigFetchApi iXrConfigFetchApi = (IXrConfigFetchApi) LIZ.getValue();
        if (iXrConfigFetchApi == null || (c1820620xMvLJJIFFI = iXrConfigFetchApi.LJJIFFI()) == null) {
            return (C1820620xMv) LIZIZ.getValue();
        }
        return c1820620xMvLJJIFFI;
    }
}
