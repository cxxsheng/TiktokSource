package com.ss.android.ugc.aweme.search.vision.result.settings;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes20.dex */
public final class PhotoSearchUIRefactorModel {

    @SerializedName("header_refactor_unsupported")
    public List<String> headerRefactorUnSupported;

    public final List<String> getHeaderRefactorUnSupported() {
        return this.headerRefactorUnSupported;
    }

    public PhotoSearchUIRefactorModel() {
        this(CollectionsKt__CollectionsKt.mutableListOf("video_to_mall_find_same_bubble", "video_to_mall_find_same_single", "video_to_mall_find_same_multi", "video_to_mall_find_same_loading"));
    }

    public final void setHeaderRefactorUnSupported(List<String> list) {
        this.headerRefactorUnSupported = list;
    }

    public PhotoSearchUIRefactorModel(List<String> list) {
        this.headerRefactorUnSupported = list;
    }
}
