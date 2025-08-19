package com.ss.android.ugc.aweme.search.interceptor;

import X.AbstractC20793016Ib;
import android.content.Context;
import android.net.Uri;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.search.ISearchService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes20.dex */
public final class SearchSwitchTabInterceptor implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final /* synthetic */ String getName() {
        return getClass().getName();
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    public static final class SearchEmptySwitchTabEvent extends AbstractC20793016Ib<SearchEmptySwitchTabEvent> {
        @Override // X.AbstractC20793016Ib
        public final void LJIIJJI() {
        }

        public SearchEmptySwitchTabEvent() {
            super("search_srp_empty_switch_tab_guide");
        }
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            host = uri.getHost();
        } else {
            host = null;
        }
        return Intrinsics.areEqual(host, "search_srp_switch_tab");
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        String queryParameter;
        Uri uri;
        Uri uri2;
        String queryParameter2;
        Integer intOrNull = null;
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null && (queryParameter2 = uri2.getQueryParameter("tab_index")) != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(queryParameter2);
        }
        if (routeIntent == null || (uri = routeIntent.getUri()) == null || (queryParameter = uri.getQueryParameter("click_type")) == null) {
            queryParameter = "";
        }
        if (intOrNull != null) {
            ISearchService.Companion.LIZ(ISearchService.LIZ).LLZZLLIL(intOrNull.intValue());
            SearchEmptySwitchTabEvent searchEmptySwitchTabEvent = new SearchEmptySwitchTabEvent();
            searchEmptySwitchTabEvent.LIZLLL("tab_index", intOrNull.toString());
            searchEmptySwitchTabEvent.LIZLLL("click_type", queryParameter);
            searchEmptySwitchTabEvent.post();
            return true;
        }
        return true;
    }
}
