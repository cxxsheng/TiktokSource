package com.ss.android.ugc.aweme.search.ai.specificbiz.service;

import X.C1189260gwb;
import X.C1191840h0l;
import X.C199800j3;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.router.RouteIntent;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiOriginalPageRouterService;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiService;
import com.ss.android.ugc.aweme.search.gson.BusinessTypeAdapterFactoryDelegate;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes20.dex */
public final class SearchAiOriginalPageRouterService implements ISearchAiOriginalPageRouterService {
    public static volatile SearchAiOriginalPageRouterService LIZ;

    public static SearchAiOriginalPageRouterService LIZ() {
        if (LIZ == null) {
            synchronized (SearchAiOriginalPageRouterService.class) {
                if (LIZ == null) {
                    LIZ = new SearchAiOriginalPageRouterService();
                }
            }
        }
        return LIZ;
    }

    public SearchAiOriginalPageRouterService() {
        BusinessTypeAdapterFactoryDelegate.INSTANCE.addFactory("CachalotBusiness", AFLambdaS324S0000000_26.get$arr$(636));
    }

    @Override // com.ss.android.ugc.aweme.search.ai.api.ISearchAiOriginalPageRouterService
    public final void onInterceptRoute(Context context, RouteIntent routeIntent) {
        ArrayList arrayList;
        Bundle extras;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(routeIntent, "routeIntent");
        Intent extra = routeIntent.getExtra();
        if (extra != null && (extras = extra.getExtras()) != null && (string = extras.getString("enter_from")) != null) {
            StringsKt__StringsKt.isBlank(string);
        }
        ISearchAiService iSearchAiServiceLIZ = C1191840h0l.LIZ();
        if (iSearchAiServiceLIZ != null) {
            if (C1189260gwb.LIZ) {
                arrayList = new ArrayList();
            } else {
                arrayList = new ArrayList(C199800j3.LIZIZ);
            }
            iSearchAiServiceLIZ.LIZIZ(arrayList);
        }
    }
}
