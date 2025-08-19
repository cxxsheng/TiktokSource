package com.bytedance.android.shopping.anchorv4.dto.components;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextWithOneIconElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class TagsScrollBoxComponent implements Serializable {

    @SerializedName("action")
    public Action action;

    @SerializedName("align_strategy")
    public int alignStrategy;

    @SerializedName("background")
    public final Background background;

    @SerializedName("button_list")
    public List<TextWithOneIconElement> buttonList;

    @SerializedName("left_space")
    public final int leftSpace;

    @SerializedName("scrollable")
    public final boolean scrollable;

    @SerializedName("show_event")
    public final List<ShowEvent> showEvent;

    @SerializedName("space")
    public final int space;

    @SerializedName("states")
    public final List<TagsScrollBoxComponent> states;

    @SerializedName("status_id")
    public final String statusId;

    public final TagsScrollBoxComponent copy(Background background, Action action, int i, int i2, List<TextWithOneIconElement> list, boolean z, int i3, String str, List<TagsScrollBoxComponent> list2, List<ShowEvent> list3) {
        return new TagsScrollBoxComponent(background, action, i, i2, list, z, i3, str, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TagsScrollBoxComponent)) {
            return false;
        }
        TagsScrollBoxComponent tagsScrollBoxComponent = (TagsScrollBoxComponent) obj;
        return Intrinsics.areEqual(this.background, tagsScrollBoxComponent.background) && Intrinsics.areEqual(this.action, tagsScrollBoxComponent.action) && this.space == tagsScrollBoxComponent.space && this.leftSpace == tagsScrollBoxComponent.leftSpace && Intrinsics.areEqual(this.buttonList, tagsScrollBoxComponent.buttonList) && this.scrollable == tagsScrollBoxComponent.scrollable && this.alignStrategy == tagsScrollBoxComponent.alignStrategy && Intrinsics.areEqual(this.statusId, tagsScrollBoxComponent.statusId) && Intrinsics.areEqual(this.states, tagsScrollBoxComponent.states) && Intrinsics.areEqual(this.showEvent, tagsScrollBoxComponent.showEvent);
    }

    public int hashCode() {
        Background background = this.background;
        int iHashCode = (background == null ? 0 : background.hashCode()) * 31;
        Action action = this.action;
        int iHashCode2 = (((((iHashCode + (action == null ? 0 : action.hashCode())) * 31) + this.space) * 31) + this.leftSpace) * 31;
        List<TextWithOneIconElement> list = this.buttonList;
        int iHashCode3 = (((((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + (this.scrollable ? 1231 : 1237)) * 31) + this.alignStrategy) * 31;
        String str = this.statusId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<TagsScrollBoxComponent> list2 = this.states;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ShowEvent> list3 = this.showEvent;
        return iHashCode5 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TagsScrollBoxComponent(background=");
        sb.append(this.background);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", space=");
        sb.append(this.space);
        sb.append(", leftSpace=");
        sb.append(this.leftSpace);
        sb.append(", buttonList=");
        sb.append(this.buttonList);
        sb.append(", scrollable=");
        sb.append(this.scrollable);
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

    public final Background getBackground() {
        return this.background;
    }

    public final List<TextWithOneIconElement> getButtonList() {
        return this.buttonList;
    }

    public final int getLeftSpace() {
        return this.leftSpace;
    }

    public final boolean getScrollable() {
        return this.scrollable;
    }

    public final List<ShowEvent> getShowEvent() {
        return this.showEvent;
    }

    public final int getSpace() {
        return this.space;
    }

    public final List<TagsScrollBoxComponent> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public TagsScrollBoxComponent() {
        this(null, null, 0, 0, null, false, 0, null, null, null);
    }

    public final void setAction(Action action) {
        this.action = action;
    }

    public final void setAlignStrategy(int i) {
        this.alignStrategy = i;
    }

    public final void setButtonList(List<TextWithOneIconElement> list) {
        this.buttonList = list;
    }

    public TagsScrollBoxComponent(Background background, Action action, int i, int i2, List<TextWithOneIconElement> list, boolean z, int i3, String str, List<TagsScrollBoxComponent> list2, List<ShowEvent> list3) {
        this.background = background;
        this.action = action;
        this.space = i;
        this.leftSpace = i2;
        this.buttonList = list;
        this.scrollable = z;
        this.alignStrategy = i3;
        this.statusId = str;
        this.states = list2;
        this.showEvent = list3;
    }
}
