package com.bytedance.android.shopping.anchorv4.dto.components;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.ShowEvent;
import com.bytedance.android.shopping.anchorv4.dto.elements.MediaBoxElement;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MediaScrollBoxComponent implements Serializable {

    @SerializedName("action")
    public final Action action;

    @SerializedName("align_strategy")
    public final int alignStrategy;

    @SerializedName("edge_percent")
    public final float edgePercent;

    @SerializedName("medias")
    public final List<MediaBoxElement> medias;

    @SerializedName("scrollable")
    public final boolean scrollable;

    @SerializedName("show_event")
    public final List<ShowEvent> showEvent;

    @SerializedName("space")
    public final int space;

    @SerializedName("states")
    public final List<MediaScrollBoxComponent> states;

    @SerializedName("status_id")
    public final String statusId;

    public final MediaScrollBoxComponent copy(Action action, List<MediaBoxElement> list, int i, boolean z, float f, int i2, String str, List<MediaScrollBoxComponent> list2, List<ShowEvent> list3) {
        return new MediaScrollBoxComponent(action, list, i, z, f, i2, str, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaScrollBoxComponent)) {
            return false;
        }
        MediaScrollBoxComponent mediaScrollBoxComponent = (MediaScrollBoxComponent) obj;
        return Intrinsics.areEqual(this.action, mediaScrollBoxComponent.action) && Intrinsics.areEqual(this.medias, mediaScrollBoxComponent.medias) && this.space == mediaScrollBoxComponent.space && this.scrollable == mediaScrollBoxComponent.scrollable && Float.compare(this.edgePercent, mediaScrollBoxComponent.edgePercent) == 0 && this.alignStrategy == mediaScrollBoxComponent.alignStrategy && Intrinsics.areEqual(this.statusId, mediaScrollBoxComponent.statusId) && Intrinsics.areEqual(this.states, mediaScrollBoxComponent.states) && Intrinsics.areEqual(this.showEvent, mediaScrollBoxComponent.showEvent);
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        List<MediaBoxElement> list = this.medias;
        int iHashCode2 = (((((((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.space) * 31) + (this.scrollable ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.edgePercent)) * 31) + this.alignStrategy) * 31;
        String str = this.statusId;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        List<MediaScrollBoxComponent> list2 = this.states;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<ShowEvent> list3 = this.showEvent;
        return iHashCode4 + (list3 != null ? list3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MediaScrollBoxComponent(action=");
        sb.append(this.action);
        sb.append(", medias=");
        sb.append(this.medias);
        sb.append(", space=");
        sb.append(this.space);
        sb.append(", scrollable=");
        sb.append(this.scrollable);
        sb.append(", edgePercent=");
        sb.append(this.edgePercent);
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

    public final float getEdgePercent() {
        return this.edgePercent;
    }

    public final List<MediaBoxElement> getMedias() {
        return this.medias;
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

    public final List<MediaScrollBoxComponent> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public MediaScrollBoxComponent() {
        this(null, null, 0, false, 0.25f, 0, null, null, null);
    }

    public MediaScrollBoxComponent(Action action, List<MediaBoxElement> list, int i, boolean z, float f, int i2, String str, List<MediaScrollBoxComponent> list2, List<ShowEvent> list3) {
        this.action = action;
        this.medias = list;
        this.space = i;
        this.scrollable = z;
        this.edgePercent = f;
        this.alignStrategy = i2;
        this.statusId = str;
        this.states = list2;
        this.showEvent = list3;
    }
}
