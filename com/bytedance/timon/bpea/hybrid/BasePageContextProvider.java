package com.bytedance.timon.bpea.hybrid;

import android.text.TextUtils;
import com.bytedance.bpea.cert.token.PageContext;
import com.bytedance.bpea.cert.token.UrlFormatUtils;
import com.bytedance.bpea.cert.token.session.IPageContextProvider;
import com.bytedance.bpea.cert.token.session.PageContextSearchResult;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public abstract class BasePageContextProvider implements IPageContextProvider {
    public final ConcurrentHashMap<Object, PageContainer> LIZ = new ConcurrentHashMap<>();
    public long LIZIZ = 60000;

    public abstract PageContext.Type LIZ();

    public final synchronized void LIZIZ() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator<Map.Entry<Object, PageContainer>> it = this.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            if (jCurrentTimeMillis - it.next().getValue().LIZJ > this.LIZIZ) {
                it.remove();
            }
        }
    }

    public final synchronized void removePageContainer(Object obj) {
        PageContainer pageContainer = this.LIZ.get(Integer.valueOf(obj.hashCode()));
        if (pageContainer != null) {
            pageContainer.LIZJ = System.currentTimeMillis();
            Iterator<Map.Entry<String, PageContext>> it = pageContainer.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().onPageEnd();
            }
        }
    }

    public final synchronized PageContainer getAndAddPageContainer(Object obj) {
        PageContainer pageContainer;
        int iHashCode = obj.hashCode();
        if (!this.LIZ.containsKey(Integer.valueOf(iHashCode))) {
            LIZ();
            PageContainer pageContainer2 = new PageContainer();
            this.LIZ.put(Integer.valueOf(iHashCode), pageContainer2);
            System.currentTimeMillis();
            pageContainer2.LIZJ = Long.MAX_VALUE;
        }
        pageContainer = this.LIZ.get(Integer.valueOf(iHashCode));
        if (pageContainer == null) {
            Intrinsics.throwNpe();
        }
        return pageContainer;
    }

    @Override // com.bytedance.bpea.cert.token.session.IPageContextProvider
    public final PageContextSearchResult searchPageContextByIdentifier(PageContext pageContext) {
        PageContext pageContext2;
        if (pageContext.getType() == LIZ()) {
            Iterator<Map.Entry<Object, PageContainer>> it = this.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                PageContainer value = it.next().getValue();
                String formattedIdentifier = pageContext.getFormattedIdentifier();
                value.getClass();
                String url = UrlFormatUtils.formatUrl(formattedIdentifier);
                if (url != null && url.length() > 0 && (pageContext2 = value.LIZ.get(url)) != null) {
                    return new PageContextSearchResult(pageContext2, "empty msg");
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.bpea.cert.token.session.IPageContextProvider
    public final PageContextSearchResult searchPageContextBySessionId(PageContext pageContext) {
        if (pageContext.getType() == LIZ() && !TextUtils.isEmpty(pageContext.getSession())) {
            Iterator<Map.Entry<Object, PageContainer>> it = this.LIZ.entrySet().iterator();
            while (it.hasNext()) {
                PageContainer value = it.next().getValue();
                String session = pageContext.getSession();
                if (session == null) {
                    Intrinsics.throwNpe();
                }
                Iterator<Map.Entry<String, PageContext>> it2 = value.LIZ.entrySet().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        Map.Entry<String, PageContext> next = it2.next();
                        if (TextUtils.equals(session, next.getValue().getSession())) {
                            PageContext value2 = next.getValue();
                            if (value2 != null) {
                                return new PageContextSearchResult(value2, "empty msg");
                            }
                        }
                    }
                }
            }
        }
        return null;
    }
}
