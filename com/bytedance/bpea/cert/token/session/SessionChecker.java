package com.bytedance.bpea.cert.token.session;

import com.bytedance.bpea.cert.token.ApiContext;
import com.bytedance.bpea.cert.token.PageContext;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.functions.Function2;

/* loaded from: classes21.dex */
public final class SessionChecker implements IPageContextProvider, IApiContextProvider {
    public static boolean enableSessionCheck;
    public static Function2<? super PageContext.Type, Object, String> latestUrlGetter;
    public static final SessionChecker INSTANCE = new SessionChecker();
    public static HashSet<IPageContextProvider> pageContextProviders = new HashSet<>();
    public static HashSet<IApiContextProvider> apiContextProviders = new HashSet<>();

    public final boolean getEnableSessionCheck() {
        return enableSessionCheck;
    }

    public final Function2<PageContext.Type, Object, String> getLatestUrlGetter() {
        return latestUrlGetter;
    }

    public final void setEnableSessionCheck(boolean z) {
        enableSessionCheck = z;
    }

    public final void setLatestUrlGetter(Function2<? super PageContext.Type, Object, String> function2) {
        latestUrlGetter = function2;
    }

    public final void addApiContextProvider(IApiContextProvider iApiContextProvider) {
        apiContextProviders.add(iApiContextProvider);
    }

    public final void addPageContextProviders(IPageContextProvider iPageContextProvider) {
        pageContextProviders.add(iPageContextProvider);
    }

    public final void removeApiContextProvider(IApiContextProvider iApiContextProvider) {
        apiContextProviders.remove(iApiContextProvider);
    }

    public final void removePageContextProvider(IPageContextProvider iPageContextProvider) {
        pageContextProviders.remove(iPageContextProvider);
    }

    @Override // com.bytedance.bpea.cert.token.session.IApiContextProvider
    public ApiContextSearchResult searchApiContextByApiName(ApiContext apiContext) {
        Iterator<IApiContextProvider> it = apiContextProviders.iterator();
        while (it.hasNext()) {
            ApiContextSearchResult apiContextSearchResultSearchApiContextByApiName = it.next().searchApiContextByApiName(apiContext);
            if (apiContextSearchResultSearchApiContextByApiName != null) {
                return apiContextSearchResultSearchApiContextByApiName;
            }
        }
        return null;
    }

    @Override // com.bytedance.bpea.cert.token.session.IApiContextProvider
    public ApiContextSearchResult searchApiContextBySessionId(ApiContext apiContext) {
        Iterator<IApiContextProvider> it = apiContextProviders.iterator();
        while (it.hasNext()) {
            ApiContextSearchResult apiContextSearchResultSearchApiContextBySessionId = it.next().searchApiContextBySessionId(apiContext);
            if (apiContextSearchResultSearchApiContextBySessionId != null) {
                return apiContextSearchResultSearchApiContextBySessionId;
            }
        }
        return null;
    }

    @Override // com.bytedance.bpea.cert.token.session.IPageContextProvider
    public PageContextSearchResult searchPageContextByIdentifier(PageContext pageContext) {
        Iterator<IPageContextProvider> it = pageContextProviders.iterator();
        while (it.hasNext()) {
            PageContextSearchResult pageContextSearchResultSearchPageContextByIdentifier = it.next().searchPageContextByIdentifier(pageContext);
            if (pageContextSearchResultSearchPageContextByIdentifier != null) {
                return pageContextSearchResultSearchPageContextByIdentifier;
            }
        }
        return null;
    }

    @Override // com.bytedance.bpea.cert.token.session.IPageContextProvider
    public PageContextSearchResult searchPageContextBySessionId(PageContext pageContext) {
        Iterator<IPageContextProvider> it = pageContextProviders.iterator();
        while (it.hasNext()) {
            PageContextSearchResult pageContextSearchResultSearchPageContextBySessionId = it.next().searchPageContextBySessionId(pageContext);
            if (pageContextSearchResultSearchPageContextBySessionId != null) {
                return pageContextSearchResultSearchPageContextBySessionId;
            }
        }
        return null;
    }

    public final String getLatestUrl(PageContext.Type type, Object obj) {
        Function2<? super PageContext.Type, Object, String> function2;
        if (obj == null || (function2 = latestUrlGetter) == null) {
            return null;
        }
        return function2.invoke(type, obj);
    }
}
