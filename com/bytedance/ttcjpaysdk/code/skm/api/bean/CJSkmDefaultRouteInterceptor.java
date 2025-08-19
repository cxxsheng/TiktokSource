package com.bytedance.ttcjpaysdk.code.skm.api.bean;

import com.bytedance.ttcjpaysdk.code.common.route.DefaultRouteInterceptor;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes35.dex */
public final class CJSkmDefaultRouteInterceptor extends DefaultRouteInterceptor {
    @Override // com.bytedance.ttcjpaysdk.code.common.route.DefaultRouteInterceptor, com.bytedance.ttcjpaysdk.code.common.route.RouteInterceptor
    public final List<String> getInterceptPath() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"/skm_main_page", "/skm_payment"});
    }
}
