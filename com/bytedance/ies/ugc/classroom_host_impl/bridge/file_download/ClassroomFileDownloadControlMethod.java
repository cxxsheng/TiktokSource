package com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download;

import X.AbstractC508601rl;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

/* loaded from: classes5.dex */
public final class ClassroomFileDownloadControlMethod extends AbstractC508601rl {
    public final Lazy<MediaDownloadController> d;
    public final Lazy<MaterialDownloadController> e;
    public final Map<Integer, Lazy<AbsDownloadController>> f;

    public ClassroomFileDownloadControlMethod() {
        Lazy<MediaDownloadController> lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(32));
        this.d = lazy;
        Lazy<MaterialDownloadController> lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(31));
        this.e = lazy2;
        this.f = MapsKt__MapsKt.mapOf(TuplesKt.to(null, lazy2), TuplesKt.to(0, lazy2), TuplesKt.to(1, lazy), TuplesKt.to(2, lazy));
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0095  */
    @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext r11, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel r12, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock r13) {
        /*
            Method dump skipped, instructions count: 270
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.classroom_host_impl.bridge.file_download.ClassroomFileDownloadControlMethod.handle(com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel, com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock):void");
    }
}
