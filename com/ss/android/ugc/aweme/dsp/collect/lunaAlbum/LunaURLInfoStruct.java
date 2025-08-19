package com.ss.android.ugc.aweme.dsp.collect.lunaAlbum;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LunaURLInfoStruct implements Serializable {

    @SerializedName("template")
    public String template;

    @SerializedName("template_prefix")
    public String templatePrefix;

    @SerializedName("uri")
    public String uri;

    @SerializedName("urls")
    public List<String> urls;

    public final LunaURLInfoStruct copy(String str, List<String> list, String str2, String str3) {
        return new LunaURLInfoStruct(str, list, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LunaURLInfoStruct)) {
            return false;
        }
        LunaURLInfoStruct lunaURLInfoStruct = (LunaURLInfoStruct) obj;
        return Intrinsics.areEqual(this.uri, lunaURLInfoStruct.uri) && Intrinsics.areEqual(this.urls, lunaURLInfoStruct.urls) && Intrinsics.areEqual(this.template, lunaURLInfoStruct.template) && Intrinsics.areEqual(this.templatePrefix, lunaURLInfoStruct.templatePrefix);
    }

    public int hashCode() {
        String str = this.uri;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.urls;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.template;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.templatePrefix;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LunaURLInfoStruct(uri=");
        sb.append(this.uri);
        sb.append(", urls=");
        sb.append(this.urls);
        sb.append(", template=");
        sb.append(this.template);
        sb.append(", templatePrefix=");
        sb.append(this.templatePrefix);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTemplate() {
        return this.template;
    }

    public final String getTemplatePrefix() {
        return this.templatePrefix;
    }

    public final String getUri() {
        return this.uri;
    }

    public final List<String> getUrls() {
        return this.urls;
    }

    public LunaURLInfoStruct() {
        this(null, CollectionsKt__CollectionsKt.arrayListOf(""), null, null);
    }

    public final void setTemplate(String str) {
        this.template = str;
    }

    public final void setTemplatePrefix(String str) {
        this.templatePrefix = str;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public final void setUrls(List<String> list) {
        this.urls = list;
    }

    public LunaURLInfoStruct(String str, List<String> list, String str2, String str3) {
        this.uri = str;
        this.urls = list;
        this.template = str2;
        this.templatePrefix = str3;
    }
}
