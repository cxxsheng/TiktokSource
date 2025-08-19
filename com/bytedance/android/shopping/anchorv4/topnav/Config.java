package com.bytedance.android.shopping.anchorv4.topnav;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class Config implements Serializable {

    @SerializedName("scroll_nodes")
    public final List<TransitionNode> scrollNodes;

    @SerializedName("special_scroll_nodes")
    public final List<TransitionNode> specialScrollNodes;

    @SerializedName("transition_nodes")
    public final List<TransitionNode> transitionNodes;

    public final List<TransitionNode> getScrollNodes() {
        return this.scrollNodes;
    }

    public final List<TransitionNode> getSpecialScrollNodes() {
        return this.specialScrollNodes;
    }

    public final List<TransitionNode> getTransitionNodes() {
        return this.transitionNodes;
    }

    public Config() {
        this(null, null, null);
    }

    public Config(List<TransitionNode> list, List<TransitionNode> list2, List<TransitionNode> list3) {
        this.scrollNodes = list;
        this.transitionNodes = list2;
        this.specialScrollNodes = list3;
    }
}
