package com.bytedance.bpea.cert.token;

import android.text.TextUtils;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PageContext {
    public final ConcurrentHashMap<String, ApiContext> apiContexts;
    public long endTime;
    public final String formattedIdentifier;
    public final String identifier;
    public final String session;
    public long startTime;
    public final Type type;

    private final String component1() {
        return this.identifier;
    }

    private Object[] getObjects() {
        return new Object[]{this.identifier, this.type, this.session};
    }

    public final PageContext copy(String str, Type type, String str2) {
        return new PageContext(str, type, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PageContext) {
            return CheckNpe.checkEqual(((PageContext) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PageContext:%s,%s,%s", getObjects());
    }

    public enum Type {
        Lynx("lynxview"),
        WebView("webview");

        public final String str;

        public final String getStr() {
            return this.str;
        }

        Type(String str) {
            this.str = str;
        }
    }

    public final ConcurrentHashMap<String, ApiContext> getApiContexts() {
        return this.apiContexts;
    }

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getFormattedIdentifier() {
        return this.formattedIdentifier;
    }

    public final String getSession() {
        return this.session;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final Type getType() {
        return this.type;
    }

    public final void onPageStart() {
        this.startTime = System.currentTimeMillis();
    }

    public final void onPageEnd() {
        this.endTime = System.currentTimeMillis();
        Iterator<Map.Entry<String, ApiContext>> it = this.apiContexts.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onApiEnd();
        }
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final boolean fullMatch(PageContext pageContext) {
        if (TextUtils.equals(this.formattedIdentifier, pageContext.formattedIdentifier) && this.type == pageContext.type && TextUtils.equals(this.session, pageContext.session)) {
            return true;
        }
        return false;
    }

    public final boolean identifierMatch(PageContext pageContext) {
        if (!TextUtils.isEmpty(this.formattedIdentifier) && TextUtils.equals(this.formattedIdentifier, pageContext.formattedIdentifier)) {
            return true;
        }
        return false;
    }

    public final void onApiEnd(String str) {
        ApiContext apiContext;
        String str2 = this.session;
        if (str2 != null && str2.length() > 0 && (apiContext = this.apiContexts.get(str)) != null) {
            apiContext.onApiEnd();
        }
    }

    public final boolean sessionMatch(PageContext pageContext) {
        if (!TextUtils.isEmpty(this.session) && TextUtils.equals(this.session, pageContext.session)) {
            return true;
        }
        return false;
    }

    public final ApiContext findApiContextByName(ApiContext apiContext) {
        ApiContext value = null;
        for (Map.Entry<String, ApiContext> entry : this.apiContexts.entrySet()) {
            if (entry.getValue().nameMatch(apiContext) && (value == null || entry.getValue().getEndTime() > value.getEndTime())) {
                value = entry.getValue();
            }
        }
        return value;
    }

    public final void onApiStart(ApiContext apiContext) throws HybridBPEAException {
        String session = apiContext.getSession();
        if (session != null && session.length() != 0) {
            this.apiContexts.put(apiContext.getSession(), apiContext);
            apiContext.onApiStart();
            return;
        }
        throw new HybridBPEAException(-1, "Session id in ApiContext must be a not null value.");
    }

    public PageContext(String str, Type type, String str2) {
        this.identifier = str;
        this.type = type;
        this.session = str2;
        String url = UrlFormatUtils.formatUrl(str);
        if (url == null) {
            Intrinsics.throwNpe();
        }
        this.formattedIdentifier = url;
        this.apiContexts = new ConcurrentHashMap<>();
        this.startTime = -1L;
        this.endTime = Long.MAX_VALUE;
    }
}
