package com.bytedance.ttcjpaysdk.code.fkm.bean;

import com.bytedance.ttcjpaysdk.code.common.route.DefaultRouteInterceptor;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* loaded from: classes35.dex */
public final class CJFkmDefaultRouteInterceptor extends DefaultRouteInterceptor {
    @Override // com.bytedance.ttcjpaysdk.code.common.route.DefaultRouteInterceptor, com.bytedance.ttcjpaysdk.code.common.route.RouteInterceptor
    public final List<String> getInterceptPath() {
        return CollectionsKt__CollectionsJVMKt.listOf("/fkm");
    }
}
