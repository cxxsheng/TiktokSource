package com.ss.android.ugc.aweme.aigc.net.server;

import X.C0GH8;
import X.C0GH9;
import com.bytedance.kmp.aweme.AwemeCreationAigcApiApi;
import com.ss.android.ugc.aweme.aigc.ab.AigcRequestUseKmp;
import com.ss.android.ugc.aweme.aigc.net.AigcCoreNetInterface;
import com.ss.android.ugc.aweme.aigc.net.base.AIGCCommonTimeOutInterceptor;
import com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest;
import com.ss.android.ugc.aweme.shortvideo.network.factory.CreativeNetworkFactory;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

/* loaded from: classes2.dex */
public final class AigcProcessServerImpl {
    public static final AigcProcessServerImpl LIZ = new AigcProcessServerImpl();

    public static final class InnerAigcCommonProcessServerApi {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(118));
        public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(119));
        public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(120));
        public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(BuildConfig.VERSION_CODE));

        public static Object LIZ(AigcProcessRequest aigcProcessRequest, long j, Continuation continuation) {
            Object objAiProcess;
            if (j > 0) {
                if (AigcRequestUseKmp.LIZ()) {
                    C0GH9 c0gh9 = new C0GH9();
                    c0gh9.LIZ = "https://aweme-aigc.zijieapi.com";
                    c0gh9.LIZIZ = true;
                    c0gh9.LIZJ = j;
                    c0gh9.LJI = j;
                    c0gh9.LJII = j;
                    c0gh9.LJIIIIZZ = j;
                    return AwemeCreationAigcApiApi.LJI(aigcProcessRequest, CreativeNetworkFactory.LIZIZ(1888, c0gh9), continuation);
                }
                C0GH8 c0gh8 = new C0GH8(0);
                c0gh8.LIZ = true;
                c0gh8.LIZIZ = CollectionsKt__CollectionsJVMKt.listOf(new AIGCCommonTimeOutInterceptor(Long.valueOf(j)));
                objAiProcess = ((AigcCoreNetInterface) CreativeNetworkFactory.LIZ("https://aweme-aigc.zijieapi.com", AigcCoreNetInterface.class, 1888, c0gh8)).aiProcess(aigcProcessRequest, continuation);
                if (objAiProcess == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objAiProcess;
                }
            } else {
                if (AigcRequestUseKmp.LIZ()) {
                    return AwemeCreationAigcApiApi.LJI(aigcProcessRequest, (C0GH9) LIZLLL.getValue(), continuation);
                }
                objAiProcess = ((AigcCoreNetInterface) LIZJ.getValue()).aiProcess(aigcProcessRequest, continuation);
                if (objAiProcess == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    return objAiProcess;
                }
            }
            return objAiProcess;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest r11, X.C0GFD r12, kotlin.coroutines.Continuation<? super com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessResponse> r13) {
        /*
            Method dump skipped, instructions count: 239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.aigc.net.server.AigcProcessServerImpl.LIZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcProcessRequest, X.0GFD, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
