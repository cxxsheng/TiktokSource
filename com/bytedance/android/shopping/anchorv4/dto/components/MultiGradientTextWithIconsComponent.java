package com.bytedance.android.shopping.anchorv4.dto.components;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MultiGradientTextWithIconsComponent implements Serializable {

    @SerializedName("action")
    public final Action action;

    @SerializedName("align_strategy")
    public final int alignStrategy;

    @SerializedName("label_list")
    public final List<GradientTextWithIconsComponent> labelList;

    @SerializedName("left_space")
    public final int leftSpace;

    @SerializedName("show_event")
    public final List<ShowEvent> showEvent;

    @SerializedName("space")
    public final int space;

    @SerializedName("states")
    public final List<MultiGradientTextWithIconsComponent> states;

    @SerializedName("status_id")
    public final String statusId;

    public final MultiGradientTextWithIconsComponent copy(Action action, int i, int i2, List<GradientTextWithIconsComponent> list, int i3, String str, List<MultiGradientTextWithIconsComponent> list2, List<ShowEvent> list3) {
        return new MultiGradientTextWithIconsComponent(action, i, i2, list, i3, str, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MultiGradientTextWithIconsComponent)) {
            return false;
        }
        MultiGradientTextWithIconsComponent multiGradientTextWithIconsComponent = (MultiGradientTextWithIconsComponent) obj;
        return Intrinsics.areEqual(this.action, multiGradientTextWithIconsComponent.action) && this.space == multiGradientTextWithIconsComponent.space && this.leftSpace == multiGradientTextWithIconsComponent.leftSpace && Intrinsics.areEqual(this.labelList, multiGradientTextWithIconsComponent.labelList) && this.alignStrategy == multiGradientTextWithIconsComponent.alignStrategy && Intrinsics.areEqual(this.statusId, multiGradientTextWithIconsComponent.statusId) && Intrinsics.areEqual(this.states, multiGradientTextWithIconsComponent.states) && Intrinsics.areEqual(this.showEvent, multiGradientTextWithIconsComponent.showEvent);
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (((((action == null ? 0 : action.hashCode()) * 31) + this.space) * 31) + this.leftSpace) * 31;
        List<GradientTextWithIconsComponent> list = this.labelList;
        int iHashCode2 = (((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.alignStrategy) * 31;
        String str = this.statusId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<MultiGradientTextWithIconsComponent> list2 = this.states;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ShowEvent> list3 = this.showEvent;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MultiGradientTextWithIconsComponent(action=");
        sb.append(this.action);
        sb.append(", space=");
        sb.append(this.space);
        sb.append(", leftSpace=");
        sb.append(this.leftSpace);
        sb.append(", labelList=");
        sb.append(this.labelList);
        sb.append(", alignStrategy=");
        sb.append(this.alignStrategy);
        sb.append(", statusId=");
        sb.append(this.statusId);
        sb.append(", states=");
        sb.append(this.states);
        sb.append(", showEvent=");
        sb.append(this.showEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Action getAction() {
        return this.action;
    }

    public final int getAlignStrategy() {
        return this.alignStrategy;
    }

    public final List<GradientTextWithIconsComponent> getLabelList() {
        return this.labelList;
    }

    public final int getLeftSpace() {
        return this.leftSpace;
    }

    public final List<ShowEvent> getShowEvent() {
        return this.showEvent;
    }

    public final int getSpace() {
        return this.space;
    }

    public final List<MultiGradientTextWithIconsComponent> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public MultiGradientTextWithIconsComponent() {
        this(null, 0, 0, null, 0, null, null, null);
    }

    public MultiGradientTextWithIconsComponent(Action action, int i, int i2, List<GradientTextWithIconsComponent> list, int i3, String str, List<MultiGradientTextWithIconsComponent> list2, List<ShowEvent> list3) {
        this.action = action;
        this.space = i;
        this.leftSpace = i2;
        this.labelList = list;
        this.alignStrategy = i3;
        this.statusId = str;
        this.states = list2;
        this.showEvent = list3;
    }
}
