package com.bytedance.timon.bpea.hybrid;

import com.bytedance.bpea.cert.token.PageContext;
import com.bytedance.bpea.cert.token.UrlFormatUtils;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public final class PageContainer {
    public String LIZIZ;
    public final ConcurrentHashMap<String, PageContext> LIZ = new ConcurrentHashMap<>();
    public long LIZJ = Long.MAX_VALUE;

    public final synchronized void loadNewUrl(String str) {
        this.LIZIZ = str;
        String url = UrlFormatUtils.formatUrl(str);
        if (url != null && url.length() > 0 && !this.LIZ.containsKey(url)) {
            PageContext pageContext = new PageContext(url, PageContext.Type.Lynx, UUID.randomUUID().toString());
            this.LIZ.put(url, pageContext);
            pageContext.onPageStart();
        }
    }
}
