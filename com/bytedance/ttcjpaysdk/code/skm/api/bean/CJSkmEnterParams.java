package com.bytedance.ttcjpaysdk.code.skm.api.bean;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CJSkmEnterParams {
    public final String codeUrl;
    public final String enterFrom;
    public final Map<String, Object> extParams;
    public final String scanEnterFrom;
    public final String scanFrom;
    public final String source;
    public final String url;

    public final CJSkmEnterParams copy(String enterFrom, String source, String str, String str2, String str3, String str4, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(source, "source");
        return new CJSkmEnterParams(enterFrom, source, str, str2, str3, str4, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CJSkmEnterParams)) {
            return false;
        }
        CJSkmEnterParams cJSkmEnterParams = (CJSkmEnterParams) obj;
        return Intrinsics.areEqual(this.enterFrom, cJSkmEnterParams.enterFrom) && Intrinsics.areEqual(this.source, cJSkmEnterParams.source) && Intrinsics.areEqual(this.url, cJSkmEnterParams.url) && Intrinsics.areEqual(this.codeUrl, cJSkmEnterParams.codeUrl) && Intrinsics.areEqual(this.scanFrom, cJSkmEnterParams.scanFrom) && Intrinsics.areEqual(this.scanEnterFrom, cJSkmEnterParams.scanEnterFrom) && Intrinsics.areEqual(this.extParams, cJSkmEnterParams.extParams);
    }

    public int hashCode() {
        int iHashCode = ((this.enterFrom.hashCode() * 31) + this.source.hashCode()) * 31;
        String str = this.url;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.codeUrl;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.scanFrom;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.scanEnterFrom;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Map<String, Object> map = this.extParams;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CJSkmEnterParams(enterFrom=");
        sb.append(this.enterFrom);
        sb.append(", source=");
        sb.append(this.source);
        sb.append(", url=");
        sb.append(this.url);
        sb.append(", codeUrl=");
        sb.append(this.codeUrl);
        sb.append(", scanFrom=");
        sb.append(this.scanFrom);
        sb.append(", scanEnterFrom=");
        sb.append(this.scanEnterFrom);
        sb.append(", extParams=");
        sb.append(this.extParams);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCodeUrl() {
        return this.codeUrl;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Map<String, Object> getExtParams() {
        return this.extParams;
    }

    public final String getScanEnterFrom() {
        return this.scanEnterFrom;
    }

    public final String getScanFrom() {
        return this.scanFrom;
    }

    public final String getSource() {
        return this.source;
    }

    public final String getUrl() {
        return this.url;
    }

    public CJSkmEnterParams() {
        this("", "", null, null, null, null, null);
    }

    public CJSkmEnterParams(String enterFrom, String source, String str, String str2, String str3, String str4, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(source, "source");
        this.enterFrom = enterFrom;
        this.source = source;
        this.url = str;
        this.codeUrl = str2;
        this.scanFrom = str3;
        this.scanEnterFrom = str4;
        this.extParams = map;
    }
}
