package com.bytedance.android.shopping.commentv3.ab;

import X.C0E4E;
import com.bytedance.android.ecom.slice.ext.template.gecko.SlcTemplatePreloadInfo;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class CommentSlicePreloadInfo implements Serializable {

    @SerializedName("preload_tmp_list")
    public List<SlcTemplatePreloadInfo> preloadTmpList;

    public final List<SlcTemplatePreloadInfo> getPreloadTmpList() {
        return this.preloadTmpList;
    }

    public CommentSlicePreloadInfo() {
        CommentSlicePreloadInfo commentSlicePreloadInfo = C0E4E.LIZ;
        this.preloadTmpList = C0E4E.LIZIZ;
    }

    public final void setPreloadTmpList(List<SlcTemplatePreloadInfo> list) {
        this.preloadTmpList = list;
    }
}
