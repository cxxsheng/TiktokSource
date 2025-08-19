package com.bytedance.android.shopping.anchorv4.dto.elements;

import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.base.Background;
import com.bytedance.android.shopping.anchorv4.dto.base.Border;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.Link;
import com.bytedance.android.shopping.anchorv4.dto.base.Radius;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class MediaBoxElement implements Serializable {

    @SerializedName("action")
    public final Action action;

    @SerializedName("background")
    public final Background background;

    @SerializedName("default_in_border")
    public final Border defaultInBorder;

    @SerializedName("image")
    public final ImageModel imageModel;

    @SerializedName("link")
    public final Link link;

    @SerializedName("border")
    public final Border outBorder;

    @SerializedName("radius")
    public final Radius radius;

    @SerializedName("select_in_border")
    public final Border selectInBorder;

    @SerializedName("states")
    public final List<MediaBoxElement> states;

    @SerializedName("status_id")
    public final String statusId;

    @SerializedName("thumbnail")
    public final ImageModel thumbnail;

    @SerializedName("type")
    public final int type;

    @SerializedName("use_placeholder")
    public final boolean usePlaceholder;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final VideoModel video;

    public final MediaBoxElement copy(Action action, Link link, Radius radius, Border border, Border border2, Border border3, VideoModel videoModel, ImageModel imageModel, boolean z, ImageModel imageModel2, Background background, int i, String str, List<MediaBoxElement> list) {
        return new MediaBoxElement(action, link, radius, border, border2, border3, videoModel, imageModel, z, imageModel2, background, i, str, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediaBoxElement)) {
            return false;
        }
        MediaBoxElement mediaBoxElement = (MediaBoxElement) obj;
        return Intrinsics.areEqual(this.action, mediaBoxElement.action) && Intrinsics.areEqual(this.link, mediaBoxElement.link) && Intrinsics.areEqual(this.radius, mediaBoxElement.radius) && Intrinsics.areEqual(this.outBorder, mediaBoxElement.outBorder) && Intrinsics.areEqual(this.selectInBorder, mediaBoxElement.selectInBorder) && Intrinsics.areEqual(this.defaultInBorder, mediaBoxElement.defaultInBorder) && Intrinsics.areEqual(this.video, mediaBoxElement.video) && Intrinsics.areEqual(this.imageModel, mediaBoxElement.imageModel) && this.usePlaceholder == mediaBoxElement.usePlaceholder && Intrinsics.areEqual(this.thumbnail, mediaBoxElement.thumbnail) && Intrinsics.areEqual(this.background, mediaBoxElement.background) && this.type == mediaBoxElement.type && Intrinsics.areEqual(this.statusId, mediaBoxElement.statusId) && Intrinsics.areEqual(this.states, mediaBoxElement.states);
    }

    public int hashCode() {
        Action action = this.action;
        int iHashCode = (action == null ? 0 : action.hashCode()) * 31;
        Link link = this.link;
        int iHashCode2 = (iHashCode + (link == null ? 0 : link.hashCode())) * 31;
        Radius radius = this.radius;
        int iHashCode3 = (iHashCode2 + (radius == null ? 0 : radius.hashCode())) * 31;
        Border border = this.outBorder;
        int iHashCode4 = (iHashCode3 + (border == null ? 0 : border.hashCode())) * 31;
        Border border2 = this.selectInBorder;
        int iHashCode5 = (iHashCode4 + (border2 == null ? 0 : border2.hashCode())) * 31;
        Border border3 = this.defaultInBorder;
        int iHashCode6 = (iHashCode5 + (border3 == null ? 0 : border3.hashCode())) * 31;
        VideoModel videoModel = this.video;
        int iHashCode7 = (iHashCode6 + (videoModel == null ? 0 : videoModel.hashCode())) * 31;
        ImageModel imageModel = this.imageModel;
        int iHashCode8 = (((iHashCode7 + (imageModel == null ? 0 : imageModel.hashCode())) * 31) + (this.usePlaceholder ? 1231 : 1237)) * 31;
        ImageModel imageModel2 = this.thumbnail;
        int iHashCode9 = (iHashCode8 + (imageModel2 == null ? 0 : imageModel2.hashCode())) * 31;
        Background background = this.background;
        int iHashCode10 = (((iHashCode9 + (background == null ? 0 : background.hashCode())) * 31) + this.type) * 31;
        String str = this.statusId;
        int iHashCode11 = (iHashCode10 + (str == null ? 0 : str.hashCode())) * 31;
        List<MediaBoxElement> list = this.states;
        return iHashCode11 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "MediaBoxElement(action=" + this.action + ", link=" + this.link + ", radius=" + this.radius + ", outBorder=" + this.outBorder + ", selectInBorder=" + this.selectInBorder + ", defaultInBorder=" + this.defaultInBorder + ", video=" + this.video + ", imageModel=" + this.imageModel + ", usePlaceholder=" + this.usePlaceholder + ", thumbnail=" + this.thumbnail + ", background=" + this.background + ", type=" + this.type + ", statusId=" + this.statusId + ", states=" + this.states + ')';
    }

    public final Action getAction() {
        return this.action;
    }

    public final Background getBackground() {
        return this.background;
    }

    public final Border getDefaultInBorder() {
        return this.defaultInBorder;
    }

    public final ImageModel getImageModel() {
        return this.imageModel;
    }

    public final Link getLink() {
        return this.link;
    }

    public final Border getOutBorder() {
        return this.outBorder;
    }

    public final Radius getRadius() {
        return this.radius;
    }

    public final Border getSelectInBorder() {
        return this.selectInBorder;
    }

    public final List<MediaBoxElement> getStates() {
        return this.states;
    }

    public final String getStatusId() {
        return this.statusId;
    }

    public final ImageModel getThumbnail() {
        return this.thumbnail;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean getUsePlaceholder() {
        return this.usePlaceholder;
    }

    public final VideoModel getVideo() {
        return this.video;
    }

    public MediaBoxElement() {
        this(null, null, null, null, null, null, null, null, true, null, null, 0, null, null);
    }

    public MediaBoxElement(Action action, Link link, Radius radius, Border border, Border border2, Border border3, VideoModel videoModel, ImageModel imageModel, boolean z, ImageModel imageModel2, Background background, int i, String str, List<MediaBoxElement> list) {
        this.action = action;
        this.link = link;
        this.radius = radius;
        this.outBorder = border;
        this.selectInBorder = border2;
        this.defaultInBorder = border3;
        this.video = videoModel;
        this.imageModel = imageModel;
        this.usePlaceholder = z;
        this.thumbnail = imageModel2;
        this.background = background;
        this.type = i;
        this.statusId = str;
        this.states = list;
    }
}
