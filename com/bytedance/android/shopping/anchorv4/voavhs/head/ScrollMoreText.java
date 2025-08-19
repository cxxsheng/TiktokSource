package com.bytedance.android.shopping.anchorv4.voavhs.head;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ScrollMoreText implements Serializable {

    @SerializedName("action")
    public final Action action;

    @SerializedName("entrance_location")
    public final String entranceLocation;

    @SerializedName("find_same_type")
    public final Integer findSameType;

    @SerializedName("icon")
    public final ImageModel icon;

    @SerializedName("jump_schema")
    public final String schema;

    @SerializedName("show_event")
    public final List<ShowEvent> showEvent;

    public final ScrollMoreText copy(ImageModel imageModel, String str, Action action, List<ShowEvent> list, String str2, Integer num) {
        return new ScrollMoreText(imageModel, str, action, list, str2, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollMoreText)) {
            return false;
        }
        ScrollMoreText scrollMoreText = (ScrollMoreText) obj;
        return Intrinsics.areEqual(this.icon, scrollMoreText.icon) && Intrinsics.areEqual(this.schema, scrollMoreText.schema) && Intrinsics.areEqual(this.action, scrollMoreText.action) && Intrinsics.areEqual(this.showEvent, scrollMoreText.showEvent) && Intrinsics.areEqual(this.entranceLocation, scrollMoreText.entranceLocation) && Intrinsics.areEqual(this.findSameType, scrollMoreText.findSameType);
    }

    public int hashCode() {
        ImageModel imageModel = this.icon;
        int iHashCode = (imageModel == null ? 0 : imageModel.hashCode()) * 31;
        String str = this.schema;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Action action = this.action;
        int iHashCode3 = (iHashCode2 + (action == null ? 0 : action.hashCode())) * 31;
        List<ShowEvent> list = this.showEvent;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.entranceLocation;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.findSameType;
        return iHashCode5 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScrollMoreText(icon=");
        sb.append(this.icon);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", action=");
        sb.append(this.action);
        sb.append(", showEvent=");
        sb.append(this.showEvent);
        sb.append(", entranceLocation=");
        sb.append(this.entranceLocation);
        sb.append(", findSameType=");
        sb.append(this.findSameType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Action getAction() {
        return this.action;
    }

    public final String getEntranceLocation() {
        return this.entranceLocation;
    }

    public final Integer getFindSameType() {
        return this.findSameType;
    }

    public final ImageModel getIcon() {
        return this.icon;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final List<ShowEvent> getShowEvent() {
        return this.showEvent;
    }

    public ScrollMoreText() {
        this(null, null, null, null, null, null);
    }

    public ScrollMoreText(ImageModel imageModel, String str, Action action, List<ShowEvent> list, String str2, Integer num) {
        this.icon = imageModel;
        this.schema = str;
        this.action = action;
        this.showEvent = list;
        this.entranceLocation = str2;
        this.findSameType = num;
    }
}
