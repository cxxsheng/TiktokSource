package com.bytedance.android.shopping.store.tabkit.cache;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class UrlInfo {
    public final ConcurrentHashMap<String, String> data;
    public final long expires;
    public String path;
    public final Map<String, String> query;

    public final ConcurrentHashMap<String, String> getData() {
        return this.data;
    }

    public final String getPath() {
        return this.path;
    }

    public final Map<String, String> getQuery() {
        return this.query;
    }

    public final boolean hasExpired() {
        if (System.currentTimeMillis() > this.expires) {
            return true;
        }
        return false;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final boolean isSame(UrlInfo urlInfo) {
        if (urlInfo == null) {
            return false;
        }
        for (Map.Entry<String, String> entry : this.query.entrySet()) {
            List<String> list = TabKitRouterCache.LIZ;
            if (!TabKitRouterCache.LIZ.contains(entry.getKey()) && !Intrinsics.areEqual(entry.getValue(), urlInfo.query.get(entry.getKey()))) {
                return false;
            }
        }
        return true;
    }

    public UrlInfo(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.expires = System.currentTimeMillis() + 30000;
        this.query = new LinkedHashMap();
        this.data = new ConcurrentHashMap<>();
        try {
            Uri uri = Uri.parse(url);
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                String queryParameter = uri.getQueryParameter(str);
                if (queryParameter != null) {
                    Map<String, String> map = this.query;
                    Intrinsics.checkNotNull(str);
                    map.put(str, queryParameter);
                }
            }
            Intrinsics.checkNotNull(uri);
            String string = uri.buildUpon().clearQuery().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            this.path = string;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.sto.tab1.ca.UrlInfo", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
