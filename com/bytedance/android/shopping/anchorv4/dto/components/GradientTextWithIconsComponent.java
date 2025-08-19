package com.bytedance.android.shopping.anchorv4.dto.components;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GradientTextWithIconsComponent implements Serializable {

    @SerializedName("action")
    public final Action action;

    @SerializedName("background")
    public final Background background;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final LongTitleComponent content;

    @SerializedName("show_event")
    public final List<ShowEvent> showEvent;

    @SerializedName("states")
    public final List<GradientTextWithIconsComponent> states;

    @SerializedName("status_id")
    public final String statusId;

    public final GradientTextWithIconsComponent copy(Action action, Background background, LongTitleComponent longTitleComponent, String str, List<GradientTextWithIconsComponent> list, List<ShowEvent> list2) {
        return new GradientTextWithIconsComponent(action, background, longTitleComponent, str, list, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GradientTextWithIconsComponent)) {
            return false;
        }
        GradientTextWithIconsComponent gradientTextWithIconsComponent = (GradientTextWithIconsComponent) obj;
        return Intrinsics.areEqual(this.action, gradientTextWithIconsComponent.action) && Intrinsics.areEqual(this.background, gradientTextWithIconsComponent.background) && Intrinsics.areEqual(this.content, gradientTextWithIconsComponent.content) && Intrinsics.areEqual(this.statusId, gradientTextWithIconsComponent.statusId) && Intrinsics.areEqual(this.states, gradientTextWithIconsComponent.states) && Intrinsics.areEqual(this.showEvent, gradientTextWithIconsComponent.showEvent);
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        Background background = this.background;
        int iHashCode2 = (iHashCode + (background == null ? 0 : background.hashCode())) * 31;
        LongTitleComponent longTitleComponent = this.content;
        int iHashCode3 = (iHashCode2 + (longTitleComponent == null ? 0 : longTitleComponent.hashCode())) * 31;
        String str = this.statusId;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        List<GradientTextWithIconsComponent> list = this.states;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<ShowEvent> list2 = this.showEvent;
        return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GradientTextWithIconsComponent(action=");
        sb.append(this.action);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(", content=");
        sb.append(this.content);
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

    public final Background getBackground() {
        return this.background;
    }

    public final LongTitleComponent getContent() {
        return this.content;
    }

    public final List<ShowEvent> getShowEvent() {
        return this.showEvent;
    }

    public final List<GradientTextWithIconsComponent> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public GradientTextWithIconsComponent() {
        this(null, null, null, null, null, null);
    }

    public GradientTextWithIconsComponent(Action action, Background background, LongTitleComponent longTitleComponent, String str, List<GradientTextWithIconsComponent> list, List<ShowEvent> list2) {
        this.action = action;
        this.background = background;
        this.content = longTitleComponent;
        this.statusId = str;
        this.states = list;
        this.showEvent = list2;
    }
}
