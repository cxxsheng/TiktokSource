package com.ss.android.ugc.aweme.sticker.repository.params;

/* loaded from: classes24.dex */
public final class GenericTemplateCategoryData {
    public final String app_id;
    public final long category_id;
    public final DataInfos data_infos;
    public final boolean is_default;
    public final String name;
    public final String region_key;

    public final String getApp_id() {
        return this.app_id;
    }

    public final long getCategory_id() {
        return this.category_id;
    }

    public final DataInfos getData_infos() {
        return this.data_infos;
    }

    public final String getName() {
        return this.name;
    }

    public final String getRegion_key() {
        return this.region_key;
    }

    public final boolean is_default() {
        return this.is_default;
    }

    public GenericTemplateCategoryData() {
        this(null, null, 0L, null, null, false);
    }

    public GenericTemplateCategoryData(String str, String str2, long j, String str3, DataInfos dataInfos, boolean z) {
        this.app_id = str;
        this.region_key = str2;
        this.category_id = j;
        this.name = str3;
        this.data_infos = dataInfos;
        this.is_default = z;
    }
}
