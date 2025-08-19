package com.bytedance.android.shopping.commentv3.data.interfaces;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes13.dex */
public final class CommentGroup implements Serializable {

    @SerializedName("lynx")
    public CommentLynxComponent lynx;

    /* renamed from: native, reason: not valid java name */
    @SerializedName("native")
    public CommentNativeComponent f8native;

    @SerializedName("slice_id")
    public String sliceId;

    @SerializedName("slices")
    public List<CommentSliceComponent> slices;

    @SerializedName("view_type")
    public String viewType;

    public final CommentLynxComponent getLynx() {
        return this.lynx;
    }

    public final CommentNativeComponent getNative() {
        return this.f8native;
    }

    public final String getSliceId() {
        return this.sliceId;
    }

    public final List<CommentSliceComponent> getSlices() {
        return this.slices;
    }

    public final String getViewType() {
        return this.viewType;
    }

    public final void setLynx(CommentLynxComponent commentLynxComponent) {
        this.lynx = commentLynxComponent;
    }

    public final void setNative(CommentNativeComponent commentNativeComponent) {
        this.f8native = commentNativeComponent;
    }

    public final void setSliceId(String str) {
        this.sliceId = str;
    }

    public final void setSlices(List<CommentSliceComponent> list) {
        this.slices = list;
    }

    public final void setViewType(String str) {
        this.viewType = str;
    }
}
