package com.bytedance.android.shopping.anchorv4.dto.components;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.android.shopping.anchorv4.dto.elements.IconsWithSpaceElement;
import com.bytedance.android.shopping.anchorv4.dto.elements.TextElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LongTitleComponent implements Serializable {

    @SerializedName("action")
    public final Action action;

    @SerializedName("align_strategy")
    public final int alignStrategy;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final TextElement content;

    @SerializedName("head_icons")
    public final IconsWithSpaceElement headIcons;

    @SerializedName("inline")
    public boolean inline;

    @SerializedName("show_event")
    public final List<ShowEvent> showEvent;

    @SerializedName("states")
    public final List<LongTitleComponent> states;

    @SerializedName("status_id")
    public final String statusId;

    @SerializedName("tail_icons")
    public final IconsWithSpaceElement tailIcons;

    public final LongTitleComponent copy(Action action, IconsWithSpaceElement iconsWithSpaceElement, TextElement textElement, IconsWithSpaceElement iconsWithSpaceElement2, int i, String str, List<LongTitleComponent> list, boolean z, List<ShowEvent> list2) {
        return new LongTitleComponent(action, iconsWithSpaceElement, textElement, iconsWithSpaceElement2, i, str, list, z, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LongTitleComponent)) {
            return false;
        }
        LongTitleComponent longTitleComponent = (LongTitleComponent) obj;
        return Intrinsics.areEqual(this.action, longTitleComponent.action) && Intrinsics.areEqual(this.headIcons, longTitleComponent.headIcons) && Intrinsics.areEqual(this.content, longTitleComponent.content) && Intrinsics.areEqual(this.tailIcons, longTitleComponent.tailIcons) && this.alignStrategy == longTitleComponent.alignStrategy && Intrinsics.areEqual(this.statusId, longTitleComponent.statusId) && Intrinsics.areEqual(this.states, longTitleComponent.states) && this.inline == longTitleComponent.inline && Intrinsics.areEqual(this.showEvent, longTitleComponent.showEvent);
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        IconsWithSpaceElement iconsWithSpaceElement = this.headIcons;
        int iHashCode2 = (iHashCode + (iconsWithSpaceElement == null ? 0 : iconsWithSpaceElement.hashCode())) * 31;
        TextElement textElement = this.content;
        int iHashCode3 = (iHashCode2 + (textElement == null ? 0 : textElement.hashCode())) * 31;
        IconsWithSpaceElement iconsWithSpaceElement2 = this.tailIcons;
        int iHashCode4 = (((iHashCode3 + (iconsWithSpaceElement2 == null ? 0 : iconsWithSpaceElement2.hashCode())) * 31) + this.alignStrategy) * 31;
        String str = this.statusId;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        List<LongTitleComponent> list = this.states;
        int iHashCode6 = (((iHashCode5 + (list == null ? 0 : list.hashCode())) * 31) + (this.inline ? 1231 : 1237)) * 31;
        List<ShowEvent> list2 = this.showEvent;
        return iHashCode6 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LongTitleComponent(action=");
        sb.append(this.action);
        sb.append(", headIcons=");
        sb.append(this.headIcons);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", tailIcons=");
        sb.append(this.tailIcons);
        sb.append(", alignStrategy=");
        sb.append(this.alignStrategy);
        sb.append(", statusId=");
        sb.append(this.statusId);
        sb.append(", states=");
        sb.append(this.states);
        sb.append(", inline=");
        sb.append(this.inline);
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

    public final TextElement getContent() {
        return this.content;
    }

    public final IconsWithSpaceElement getHeadIcons() {
        return this.headIcons;
    }

    public final boolean getInline() {
        return this.inline;
    }

    public final List<ShowEvent> getShowEvent() {
        return this.showEvent;
    }

    public final List<LongTitleComponent> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public final IconsWithSpaceElement getTailIcons() {
        return this.tailIcons;
    }

    public LongTitleComponent() {
        this(null, null, null, null, 0, null, null, false, null);
    }

    public final void setInline(boolean z) {
        this.inline = z;
    }

    public LongTitleComponent(Action action, IconsWithSpaceElement iconsWithSpaceElement, TextElement textElement, IconsWithSpaceElement iconsWithSpaceElement2, int i, String str, List<LongTitleComponent> list, boolean z, List<ShowEvent> list2) {
        this.action = action;
        this.headIcons = iconsWithSpaceElement;
        this.content = textElement;
        this.tailIcons = iconsWithSpaceElement2;
        this.alignStrategy = i;
        this.statusId = str;
        this.states = list;
        this.inline = z;
        this.showEvent = list2;
    }
}
