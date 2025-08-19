package com.bytedance.bdp.serviceapi.defaults.network;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class BdpNetHeaders {
    public static final Companion Companion = new Companion();
    public static final BdpNetHeaders empty = new Builder().build();
    public final List<Header> headers;

    public static final BdpNetHeaders getEmpty() {
        return Companion.getEmpty();
    }

    public static final class Companion {
        @JvmStatic
        public static /* synthetic */ void getEmpty$annotations() {
        }

        public final BdpNetHeaders getEmpty() {
            return BdpNetHeaders.empty;
        }
    }

    public static final class Header {
        public final String name;
        public final String value;

        public final Header copy(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            return new Header(name, value);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Header)) {
                return false;
            }
            Header header = (Header) obj;
            return Intrinsics.areEqual(this.name, header.name) && Intrinsics.areEqual(this.value, header.value);
        }

        public int hashCode() {
            return (this.name.hashCode() * 31) + this.value.hashCode();
        }

        public final String getName() {
            return this.name;
        }

        public final String getValue() {
            return this.value;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.name);
            sb.append(": ");
            sb.append(this.value);
            return StringBuilderCache.release(sb);
        }

        public Header(String name, String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            this.name = name;
            this.value = value;
        }
    }

    public final List<Header> getHeaderList() {
        return this.headers;
    }

    public static final class Builder {
        public final List<Header> headers;

        public final BdpNetHeaders build() {
            return new BdpNetHeaders(this.headers);
        }

        public Builder() {
            this.headers = new ArrayList();
        }

        public final Builder setHeaders(List<Header> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.headers.clear();
            this.headers.addAll(map);
            return this;
        }

        public Builder(BdpNetHeaders headers) {
            Intrinsics.checkNotNullParameter(headers, "headers");
            this.headers = new ArrayList(headers.headers);
        }

        public final Builder addHeader(Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.headers.add(new Header(entry.getKey(), entry.getValue()));
            }
            return this;
        }

        public final Builder removeHeader(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            Iterator<Header> it = this.headers.iterator();
            while (it.hasNext()) {
                if (StringsKt__StringsJVMKt.equals(it.next().getName(), key, true)) {
                    it.remove();
                }
            }
            return this;
        }

        public final Builder setHeaders(Map<String, String> map) {
            Intrinsics.checkNotNullParameter(map, "map");
            this.headers.clear();
            Iterator<T> it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                addHeader((String) entry.getKey(), (String) entry.getValue());
            }
            return this;
        }

        public final List<String> getHeader(String key) {
            Intrinsics.checkNotNullParameter(key, "key");
            List<Header> list = this.headers;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (StringsKt__StringsJVMKt.equals(((Header) obj).getName(), key, true)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                arrayList2.add(((Header) it.next()).getValue());
            }
            return arrayList2;
        }

        public final Builder setHeaders(JSONObject json) {
            Intrinsics.checkNotNullParameter(json, "json");
            this.headers.clear();
            Iterator<String> itKeys = json.keys();
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                String strOptString = json.optString(key);
                if (strOptString != null) {
                    List<Header> list = this.headers;
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    list.add(new Header(key, strOptString));
                }
            }
            return this;
        }

        public final Builder addHeader(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.headers.add(new Header(key, value));
            return this;
        }

        public final Builder addHeaderIfNotNull(String str, String str2) {
            if (str != null && str.length() != 0 && str2 != null && str2.length() != 0) {
                this.headers.add(new Header(str, str2));
            }
            return this;
        }

        public final Builder replaceHeader(String key, String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            removeHeader(key);
            addHeader(key, value);
            return this;
        }

        public final Builder addHeader(String key, List<String> value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                this.headers.add(new Header(key, (String) it.next()));
            }
            return this;
        }
    }

    public final List<String> getCookies() {
        return getHeaderList("Cookie");
    }

    public final int size() {
        return this.headers.size();
    }

    public String toString() {
        return this.headers.toString();
    }

    public final Long getContentLength() {
        String strFirstHeaderString = firstHeaderString("Content-Length");
        if (strFirstHeaderString != null) {
            return StringsKt__StringNumberConversionsKt.toLongOrNull(strFirstHeaderString);
        }
        return null;
    }

    public final List<String> getSetCookies() {
        List<Header> headerList = getHeaderList();
        ArrayList arrayList = new ArrayList();
        for (Object obj : headerList) {
            Header header = (Header) obj;
            if (StringsKt__StringsJVMKt.equals(header.getName(), "Set-cookie2", true) || StringsKt__StringsJVMKt.equals(header.getName(), "Set-cookie", true)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Header) it.next()).getValue());
        }
        return arrayList2;
    }

    public BdpNetHeaders(List<Header> list) {
        this.headers = list;
    }

    public final String firstHeaderString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return (String) CollectionsKt___CollectionsKt.firstOrNull((List) getHeaderList(key));
    }

    public final boolean isExist(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return !getHeaderList(key).isEmpty();
    }

    public final String getHeaderString(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return CollectionsKt___CollectionsKt.joinToString$default(getHeaderList(key), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
    }

    public final List<String> getHeaderList(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        List<Header> list = this.headers;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (StringsKt__StringsJVMKt.equals(((Header) obj).getName(), key, true)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((Header) it.next()).getValue());
        }
        return arrayList2;
    }

    public final JSONObject toJson(boolean z) {
        String lowerCase;
        String value;
        boolean z2;
        JSONObject jSONObject = new JSONObject();
        for (Header header : this.headers) {
            try {
                String name = header.getName();
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                lowerCase = name.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                value = jSONObject.optString(lowerCase);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.bd.ser2.def.n.bdp49", "tj", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (z) {
                Intrinsics.checkNotNullExpressionValue(value, "value");
                if (value.length() > 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    jSONObject.put(lowerCase, value + ',' + header.getValue());
                }
            }
            jSONObject.put(lowerCase, header.getValue());
        }
        return jSONObject;
    }

    public final Map<String, String> toMap(boolean z, boolean z2) {
        HashMap map = new HashMap();
        for (Header header : this.headers) {
            String name = header.getName();
            if (z2) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                name = name.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(name, "toLowerCase(...)");
            }
            String str = (String) map.get(name);
            if (z && str != null && str.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(',');
                sb.append(header.getValue());
                map.put(name, StringBuilderCache.release(sb));
            } else {
                map.put(name, header.getValue());
            }
        }
        return map;
    }
}
