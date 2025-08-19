package com.ss.ugc.effectplatform.model.net;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class PreloadResourceList implements Serializable {
    public String block_file_type;
    public List<Block_list> block_list;
    public List<String> cdn_prefix_list;
    public String download_type;
    public String key;
    public String level;
    public String name;
    public String type;
    public String uri;
    public String version;

    public final PreloadResourceList copy(String key, String name, String str, String str2, String type, String uri, List<String> cdn_prefix_list, String download_type, String block_file_type, List<Block_list> list) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(cdn_prefix_list, "cdn_prefix_list");
        Intrinsics.checkNotNullParameter(download_type, "download_type");
        Intrinsics.checkNotNullParameter(block_file_type, "block_file_type");
        return new PreloadResourceList(key, name, str, str2, type, uri, cdn_prefix_list, download_type, block_file_type, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreloadResourceList)) {
            return false;
        }
        PreloadResourceList preloadResourceList = (PreloadResourceList) obj;
        return Intrinsics.areEqual(this.key, preloadResourceList.key) && Intrinsics.areEqual(this.name, preloadResourceList.name) && Intrinsics.areEqual(this.version, preloadResourceList.version) && Intrinsics.areEqual(this.level, preloadResourceList.level) && Intrinsics.areEqual(this.type, preloadResourceList.type) && Intrinsics.areEqual(this.uri, preloadResourceList.uri) && Intrinsics.areEqual(this.cdn_prefix_list, preloadResourceList.cdn_prefix_list) && Intrinsics.areEqual(this.download_type, preloadResourceList.download_type) && Intrinsics.areEqual(this.block_file_type, preloadResourceList.block_file_type) && Intrinsics.areEqual(this.block_list, preloadResourceList.block_list);
    }

    public int hashCode() {
        int iHashCode = ((this.key.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.version;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.level;
        int iHashCode3 = (((((((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.type.hashCode()) * 31) + this.uri.hashCode()) * 31) + this.cdn_prefix_list.hashCode()) * 31) + this.download_type.hashCode()) * 31) + this.block_file_type.hashCode()) * 31;
        List<Block_list> list = this.block_list;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadResourceList(key=");
        sb.append(this.key);
        sb.append(", name=");
        sb.append(this.name);
        sb.append(", version=");
        sb.append((Object) this.version);
        sb.append(", level=");
        sb.append((Object) this.level);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(", cdn_prefix_list=");
        sb.append(this.cdn_prefix_list);
        sb.append(", download_type=");
        sb.append(this.download_type);
        sb.append(", block_file_type=");
        sb.append(this.block_file_type);
        sb.append(", block_list=");
        sb.append(this.block_list);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBlock_file_type() {
        return this.block_file_type;
    }

    public final List<Block_list> getBlock_list() {
        return this.block_list;
    }

    public final List<String> getCdn_prefix_list() {
        return this.cdn_prefix_list;
    }

    public final String getDownload_type() {
        return this.download_type;
    }

    public final String getKey() {
        return this.key;
    }

    public final String getLevel() {
        return this.level;
    }

    public final String getName() {
        return this.name;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getVersion() {
        return this.version;
    }

    public final void setBlock_list(List<Block_list> list) {
        this.block_list = list;
    }

    public final void setLevel(String str) {
        this.level = str;
    }

    public final void setVersion(String str) {
        this.version = str;
    }

    public final void setBlock_file_type(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.block_file_type = str;
    }

    public final void setCdn_prefix_list(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.cdn_prefix_list = list;
    }

    public final void setDownload_type(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.download_type = str;
    }

    public final void setKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.key = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.type = str;
    }

    public final void setUri(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uri = str;
    }

    public PreloadResourceList(String key, String name, String str, String str2, String type, String uri, List<String> cdn_prefix_list, String download_type, String block_file_type, List<Block_list> list) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(cdn_prefix_list, "cdn_prefix_list");
        Intrinsics.checkNotNullParameter(download_type, "download_type");
        Intrinsics.checkNotNullParameter(block_file_type, "block_file_type");
        this.key = key;
        this.name = name;
        this.version = str;
        this.level = str2;
        this.type = type;
        this.uri = uri;
        this.cdn_prefix_list = cdn_prefix_list;
        this.download_type = download_type;
        this.block_file_type = block_file_type;
        this.block_list = list;
    }
}
