package com.bytedance.android.shopping.commentv3.data.interfaces;

import com.google.gson.annotations.SerializedName;
import java.util.Map;

/* loaded from: classes13.dex */
public final class CommentLynxComponent extends ICommentComponent {

    @SerializedName("data")
    public Map<String, ? extends Object> data;

    @SerializedName("style")
    public Map<String, ? extends Object> style;

    @SerializedName("template")
    public CommentTemplate template;

    public final Map<String, Object> getData() {
        return this.data;
    }

    public final Map<String, Object> getStyle() {
        return this.style;
    }

    public final CommentTemplate getTemplate() {
        return this.template;
    }

    public final void setData(Map<String, ? extends Object> map) {
        this.data = map;
    }

    public final void setStyle(Map<String, ? extends Object> map) {
        this.style = map;
    }

    public final void setTemplate(CommentTemplate commentTemplate) {
        this.template = commentTemplate;
    }
}
