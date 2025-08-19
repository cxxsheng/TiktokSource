package com.tt.miniapp.debug.devtool;

import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes40.dex */
public final class BdpDebugHttpRequest {
    public final Map<String, String> headers;
    public final String method;
    public final String protocol;
    public final Uri uri;
    public static final Companion Companion = new Companion();
    public static final int HTTP_SWITCHING_PROTOCOLS = 101;
    public static final int HTTP_OK = CameraPositionSearchWaitTime.DEFAULT;
    public static final int HTTP_NOT_FOUND = 404;
    public static final int HTTP_INTERNAL_SERVER_ERROR = LivePhotoEditExperiments.DEFAULT;
    public static final int HTTP_NOT_IMPLEMENTED = 501;

    public static final class Companion {
        public final int getHTTP_INTERNAL_SERVER_ERROR() {
            return BdpDebugHttpRequest.HTTP_INTERNAL_SERVER_ERROR;
        }

        public final int getHTTP_NOT_FOUND() {
            return BdpDebugHttpRequest.HTTP_NOT_FOUND;
        }

        public final int getHTTP_NOT_IMPLEMENTED() {
            return BdpDebugHttpRequest.HTTP_NOT_IMPLEMENTED;
        }

        public final int getHTTP_OK() {
            return BdpDebugHttpRequest.HTTP_OK;
        }

        public final int getHTTP_SWITCHING_PROTOCOLS() {
            return BdpDebugHttpRequest.HTTP_SWITCHING_PROTOCOLS;
        }
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getProtocol() {
        return this.protocol;
    }

    public final Uri getUri() {
        return this.uri;
    }

    public final long getContentLength() {
        String strFirstHeader = firstHeader("Content-Length");
        if (strFirstHeader != null) {
            return Long.parseLong(strFirstHeader);
        }
        return 0L;
    }

    public final String getContentType() {
        String strFirstHeader = firstHeader("Content-Type");
        if (strFirstHeader == null) {
            return "";
        }
        return strFirstHeader;
    }

    public final boolean isKeepAlive() {
        return StringsKt__StringsJVMKt.equals(firstHeader("Connection"), "keep-alive", true);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BdpDebugHttpRequest(uri=");
        sb.append(this.uri);
        sb.append(", method='");
        sb.append(this.method);
        sb.append("', protocol='");
        sb.append(this.protocol);
        sb.append("', headers=");
        sb.append(this.headers);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String firstHeader(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        return (String) CollectionsKt___CollectionsKt.firstOrNull((List) header(s));
    }

    public final List<String> header(String s) {
        Intrinsics.checkNotNullParameter(s, "s");
        Set<Map.Entry<String, String>> setEntrySet = this.headers.entrySet();
        ArrayList arrayList = new ArrayList();
        for (Object obj : setEntrySet) {
            if (StringsKt__StringsJVMKt.equals((String) ((Map.Entry) obj).getKey(), s, true)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Map.Entry) it.next()).getValue());
        }
        return arrayList2;
    }

    public final String toString(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, String> entry : map.entrySet()) {
            sb.append(entry.getKey());
            sb.append("=");
            sb.append(entry.getValue());
            sb.append("\n");
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "builder.toString()");
        return string;
    }

    public BdpDebugHttpRequest(Uri uri, String method, String protocol, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(protocol, "protocol");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.uri = uri;
        this.method = method;
        this.protocol = protocol;
        this.headers = headers;
    }
}
