package com.bytedance.android.shopping.anchorv3.commentv2.abtest;

import X.C1896870zLu;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes32.dex */
public final class CommentSlicePreloadInfo implements Serializable {

    @SerializedName("preload_list")
    public List<SlcTemplatePreloadInfo> preloadList;

    public final List<SlcTemplatePreloadInfo> getPreloadList() {
        return this.preloadList;
    }

    public CommentSlicePreloadInfo() {
        CommentSlicePreloadInfo commentSlicePreloadInfo = C1896870zLu.LIZ;
        this.preloadList = C1896870zLu.LIZIZ;
    }

    public final void setPreloadList(List<SlcTemplatePreloadInfo> list) {
        this.preloadList = list;
    }
}
