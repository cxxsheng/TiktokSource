package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes15.dex */
public final class SearchPrefetchResource {

    @SerializedName("prefetch_image")
    public final List<PrefetchImageItem> LIZ;

    @SerializedName("dynamic_component")
    public final List<DynamicComponentItem> LIZIZ;

    public static final class DynamicComponentItem {

        @SerializedName("url")
        public final String LIZ;

        @SerializedName("enable_memory")
        public final Boolean LIZIZ;

        @SerializedName("max_age")
        public final Integer LIZJ;

        @SerializedName("process_type")
        public final String LIZLLL;

        public final Boolean getEnableMemory() {
            return this.LIZIZ;
        }

        public final Integer getMaxAge() {
            return this.LIZJ;
        }

        public final String getProcessType() {
            return this.LIZLLL;
        }

        public final String getUrl() {
            return this.LIZ;
        }

        public DynamicComponentItem() {
            this(null, null, null, null);
        }

        public DynamicComponentItem(String str, Boolean bool, Integer num, String str2) {
            this.LIZ = str;
            this.LIZIZ = bool;
            this.LIZJ = num;
            this.LIZLLL = str2;
        }
    }

    public static final class PrefetchImageItem {

        @SerializedName("uri")
        public final String LIZ;

        @SerializedName("url_list")
        public final List<String> LIZIZ;

        public final List<String> getUrlList() {
            return this.LIZIZ;
        }

        public PrefetchImageItem() {
            this(null, null);
        }

        public PrefetchImageItem(String str, List<String> list) {
            this.LIZ = str;
            this.LIZIZ = list;
        }
    }

    public final List<DynamicComponentItem> getDynamicComponent() {
        return this.LIZIZ;
    }

    public final List<PrefetchImageItem> getPrefetchImage() {
        return this.LIZ;
    }

    public SearchPrefetchResource() {
        this(null, null);
    }

    public SearchPrefetchResource(List<PrefetchImageItem> list, List<DynamicComponentItem> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
