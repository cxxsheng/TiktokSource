package com.bytedance.android.shopping.anchorv4.leftpan;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class LeftPanGuideDisplay implements Serializable {

    @SerializedName("action")
    public final Action action;

    @SerializedName("icon")
    public final ImageModel icon;

    @SerializedName("show_event")
    public final List<ShowEvent> showEvent;

    @SerializedName("text")
    public final String text;

    public final LeftPanGuideDisplay copy(Action action, String str, ImageModel imageModel, List<ShowEvent> list) {
        return new LeftPanGuideDisplay(action, str, imageModel, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LeftPanGuideDisplay)) {
            return false;
        }
        LeftPanGuideDisplay leftPanGuideDisplay = (LeftPanGuideDisplay) obj;
        return Intrinsics.areEqual(this.action, leftPanGuideDisplay.action) && Intrinsics.areEqual(this.text, leftPanGuideDisplay.text) && Intrinsics.areEqual(this.icon, leftPanGuideDisplay.icon) && Intrinsics.areEqual(this.showEvent, leftPanGuideDisplay.showEvent);
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        String str = this.text;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        ImageModel imageModel = this.icon;
        int iHashCode3 = (iHashCode2 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        List<ShowEvent> list = this.showEvent;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LeftPanGuideDisplay(action=");
        sb.append(this.action);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", icon=");
        sb.append(this.icon);
        sb.append(", showEvent=");
        sb.append(this.showEvent);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Action getAction() {
        return this.action;
    }

    public final ImageModel getIcon() {
        return this.icon;
    }

    public final List<ShowEvent> getShowEvent() {
        return this.showEvent;
    }

    public final String getText() {
        return this.text;
    }

    public LeftPanGuideDisplay() {
        this(null, null, null, null);
    }

    public LeftPanGuideDisplay(Action action, String str, ImageModel imageModel, List<ShowEvent> list) {
        this.action = action;
        this.text = str;
        this.icon = imageModel;
        this.showEvent = list;
    }
}
