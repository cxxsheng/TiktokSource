package com.bytedance.ttcjpaysdk.code.common.api;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SchemeParams {
    public final RouteAnimation LIZ;
    public final Uri uri;
    public final String url;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SchemeParams)) {
            return false;
        }
        SchemeParams schemeParams = (SchemeParams) obj;
        return Intrinsics.areEqual(this.url, schemeParams.url) && Intrinsics.areEqual(this.LIZ, schemeParams.LIZ);
    }

    public final int hashCode() {
        int iHashCode = this.url.hashCode() * 31;
        RouteAnimation routeAnimation = this.LIZ;
        return iHashCode + (routeAnimation == null ? 0 : routeAnimation.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SchemeParams(url=");
        sb.append(this.url);
        sb.append(", anim=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final String getUrl() {
        return this.url;
    }

    public SchemeParams(String url, RouteAnimation routeAnimation) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.url = url;
        this.LIZ = routeAnimation;
        Uri uri = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        this.uri = uri;
    }

    public static SchemeParams copy$default(SchemeParams schemeParams, String url, RouteAnimation routeAnimation, int i, Object obj) {
        if ((i & 1) != 0) {
            url = schemeParams.url;
        }
        if ((i & 2) != 0) {
            routeAnimation = schemeParams.LIZ;
        }
        schemeParams.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        return new SchemeParams(url, routeAnimation);
    }
}
