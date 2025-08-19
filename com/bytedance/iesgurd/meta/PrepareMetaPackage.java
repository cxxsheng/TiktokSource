package com.bytedance.iesgurd.meta;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class PrepareMetaPackage {

    @SerializedName("decompress_md5")
    public final String decompressMd5;

    @SerializedName("domains")
    public final List<String> domains;

    @SerializedName("id")
    public final long id;

    @SerializedName("size")
    public final long length;

    @SerializedName("md5")
    public final String md5;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("ultra_update_resource")
    public final UltraUpdateResource ultraUpdateResource;

    @SerializedName("uri")
    public final String uri;
    public List<String> urlList;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.id), this.schema, this.domains, this.uri, this.md5, this.decompressMd5, Long.valueOf(this.length), this.ultraUpdateResource};
    }

    public final PrepareMetaPackage copy(long j, String str, List<String> list, String str2, String str3, String str4, long j2, UltraUpdateResource ultraUpdateResource) {
        return new PrepareMetaPackage(j, str, list, str2, str3, str4, j2, ultraUpdateResource);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PrepareMetaPackage) {
            return CheckNpe.checkEqual(((PrepareMetaPackage) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PrepareMetaPackage:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getDecompressMd5() {
        return this.decompressMd5;
    }

    public final List<String> getDomains() {
        return this.domains;
    }

    public final long getId() {
        return this.id;
    }

    public final long getLength() {
        return this.length;
    }

    public final String getMd5() {
        return this.md5;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final UltraUpdateResource getUltraUpdateResource() {
        return this.ultraUpdateResource;
    }

    public final String getUri() {
        return this.uri;
    }

    public final boolean checkValid() {
        String str;
        List<String> list;
        String str2;
        String str3;
        if (this.id < 0 || (str = this.schema) == null || str.length() == 0 || (list = this.domains) == null || list.isEmpty() || (str2 = this.uri) == null || str2.length() == 0 || (str3 = this.md5) == null || str3.length() == 0 || this.length <= 0) {
            return false;
        }
        return true;
    }

    public PrepareMetaPackage() {
        this(0L, "", CollectionsKt__CollectionsKt.emptyList(), "", "", "", 0L, null);
    }

    public final List<String> getUrlList() {
        if (this.urlList == null) {
            this.urlList = new ArrayList();
            for (String str : this.domains) {
                List<String> list = this.urlList;
                if (list == null) {
                    Intrinsics.throwNpe();
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.schema);
                sb.append("://");
                sb.append(str);
                sb.append(this.uri);
                list.add(StringBuilderCache.release(sb));
            }
        }
        List<String> list2 = this.urlList;
        if (list2 == null) {
            Intrinsics.throwNpe();
        }
        return list2;
    }

    public PrepareMetaPackage(long j, String str, long j2, String str2) {
        this(j, "", CollectionsKt__CollectionsKt.emptyList(), "", str, "", j2, null);
        ArrayList arrayList = new ArrayList();
        this.urlList = arrayList;
        arrayList.add(str2);
    }

    public PrepareMetaPackage(long j, String str, List<String> list, String str2, String str3, String str4, long j2, UltraUpdateResource ultraUpdateResource) {
        this.id = j;
        this.schema = str;
        this.domains = list;
        this.uri = str2;
        this.md5 = str3;
        this.decompressMd5 = str4;
        this.length = j2;
        this.ultraUpdateResource = ultraUpdateResource;
    }
}
