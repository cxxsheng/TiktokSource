package com.bytedance.android.shopping.anchorv4.voavhs.headv2;

import X.C331000CrX;
import X.C331010CrY;
import com.bytedance.android.ecom.arch.slice.action.IAction;
import com.coremedia.iso.boxes.MetaBox;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes53.dex */
public final class HeaderContentModel implements Serializable {

    @SerializedName("click_action")
    public final IAction clickAction;

    @SerializedName("config")
    public final Config config;

    @SerializedName("default_hide")
    public final boolean defaultHide;

    @SerializedName("media")
    public final HeaderMediaModel media;

    @SerializedName(MetaBox.TYPE)
    public final Map<String, String> meta;

    @SerializedName("multi_preview")
    public final C331000CrX multiPreview;

    @SerializedName("need_show_bar")
    public final boolean needShowBar;

    @SerializedName("slice")
    public final HeaderSliceModel slice;

    @SerializedName("style")
    public final C331010CrY style;

    @SerializedName("top_padding")
    public final Float topPadding;

    @SerializedName("top_padding_half")
    public final Float topPaddingHalf;

    @SerializedName("track")
    public final Map<String, String> track;

    @SerializedName("wh_scale")
    public final Float whScale;

    @SerializedName("wh_scale_half")
    public final Float whScaleHalf;

    public final HeaderContentModel copy(HeaderMediaModel headerMediaModel, HeaderSliceModel headerSliceModel, IAction iAction, Map<String, String> map, Map<String, String> map2, Config config, boolean z, Float f, Float f2, Float f3, Float f4, C331010CrY c331010CrY, C331000CrX c331000CrX, boolean z2) {
        return new HeaderContentModel(headerMediaModel, headerSliceModel, iAction, map, map2, config, z, f, f2, f3, f4, c331010CrY, c331000CrX, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HeaderContentModel)) {
            return false;
        }
        HeaderContentModel headerContentModel = (HeaderContentModel) obj;
        return Intrinsics.areEqual(this.media, headerContentModel.media) && Intrinsics.areEqual(this.slice, headerContentModel.slice) && Intrinsics.areEqual(this.clickAction, headerContentModel.clickAction) && Intrinsics.areEqual(this.track, headerContentModel.track) && Intrinsics.areEqual(this.meta, headerContentModel.meta) && Intrinsics.areEqual(this.config, headerContentModel.config) && this.needShowBar == headerContentModel.needShowBar && Intrinsics.areEqual((Object) this.whScale, (Object) headerContentModel.whScale) && Intrinsics.areEqual((Object) this.whScaleHalf, (Object) headerContentModel.whScaleHalf) && Intrinsics.areEqual((Object) this.topPadding, (Object) headerContentModel.topPadding) && Intrinsics.areEqual((Object) this.topPaddingHalf, (Object) headerContentModel.topPaddingHalf) && Intrinsics.areEqual(this.style, headerContentModel.style) && Intrinsics.areEqual(this.multiPreview, headerContentModel.multiPreview) && this.defaultHide == headerContentModel.defaultHide;
    }

    public int hashCode() {
        HeaderMediaModel headerMediaModel = this.media;
        int iHashCode = (headerMediaModel == null ? 0 : headerMediaModel.hashCode()) * 31;
        HeaderSliceModel headerSliceModel = this.slice;
        int iHashCode2 = (iHashCode + (headerSliceModel == null ? 0 : headerSliceModel.hashCode())) * 31;
        IAction iAction = this.clickAction;
        int iHashCode3 = (iHashCode2 + (iAction == null ? 0 : iAction.hashCode())) * 31;
        Map<String, String> map = this.track;
        int iHashCode4 = (iHashCode3 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.meta;
        int iHashCode5 = (iHashCode4 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Config config = this.config;
        int iHashCode6 = (((iHashCode5 + (config == null ? 0 : config.hashCode())) * 31) + (this.needShowBar ? 1231 : 1237)) * 31;
        Float f = this.whScale;
        int iHashCode7 = (iHashCode6 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.whScaleHalf;
        int iHashCode8 = (iHashCode7 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Float f3 = this.topPadding;
        int iHashCode9 = (iHashCode8 + (f3 == null ? 0 : f3.hashCode())) * 31;
        Float f4 = this.topPaddingHalf;
        int iHashCode10 = (iHashCode9 + (f4 == null ? 0 : f4.hashCode())) * 31;
        C331010CrY c331010CrY = this.style;
        int iHashCode11 = (iHashCode10 + (c331010CrY == null ? 0 : c331010CrY.hashCode())) * 31;
        C331000CrX c331000CrX = this.multiPreview;
        return ((iHashCode11 + (c331000CrX != null ? c331000CrX.hashCode() : 0)) * 31) + (this.defaultHide ? 1231 : 1237);
    }

    public String toString() {
        return "HeaderContentModel(media=" + this.media + ", slice=" + this.slice + ", clickAction=" + this.clickAction + ", track=" + this.track + ", meta=" + this.meta + ", config=" + this.config + ", needShowBar=" + this.needShowBar + ", whScale=" + this.whScale + ", whScaleHalf=" + this.whScaleHalf + ", topPadding=" + this.topPadding + ", topPaddingHalf=" + this.topPaddingHalf + ", style=" + this.style + ", multiPreview=" + this.multiPreview + ", defaultHide=" + this.defaultHide + ')';
    }

    public final IAction getClickAction() {
        return this.clickAction;
    }

    public final Config getConfig() {
        return this.config;
    }

    public final boolean getDefaultHide() {
        return this.defaultHide;
    }

    public final HeaderMediaModel getMedia() {
        return this.media;
    }

    public final Map<String, String> getMeta() {
        return this.meta;
    }

    public final C331000CrX getMultiPreview() {
        return this.multiPreview;
    }

    public final boolean getNeedShowBar() {
        return this.needShowBar;
    }

    public final HeaderSliceModel getSlice() {
        return this.slice;
    }

    public final C331010CrY getStyle() {
        return this.style;
    }

    public final Float getTopPadding() {
        return this.topPadding;
    }

    public final Float getTopPaddingHalf() {
        return this.topPaddingHalf;
    }

    public final Map<String, String> getTrack() {
        return this.track;
    }

    public final Float getWhScale() {
        return this.whScale;
    }

    public final Float getWhScaleHalf() {
        return this.whScaleHalf;
    }

    public final String getSkuSpecId() {
        Map<String, String> map = this.meta;
        if (map != null) {
            return map.get("spec_id");
        }
        return null;
    }

    public final String getTrackType() {
        Map<String, String> map = this.track;
        if (map != null) {
            return map.get("type");
        }
        return null;
    }

    public HeaderContentModel() {
        this(null, null, null, null, null, null, false, null, null, null, null, null, null, false);
    }

    public final boolean isCommentTest() {
        if (!Intrinsics.areEqual(getTrackType(), "test") && !Intrinsics.areEqual(getTrackType(), "more_test")) {
            return false;
        }
        return true;
    }

    public final Float getWHScale(boolean z) {
        if (z) {
            Float f = this.whScaleHalf;
            if (f == null) {
                return null;
            }
            return Float.valueOf(RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(f.floatValue(), 0.75f), 2.0f));
        }
        Float f2 = this.whScale;
        if (f2 == null) {
            return null;
        }
        return Float.valueOf(RangesKt___RangesKt.coerceAtMost(RangesKt___RangesKt.coerceAtLeast(f2.floatValue(), 0.75f), 2.0f));
    }

    public HeaderContentModel(HeaderMediaModel headerMediaModel, HeaderSliceModel headerSliceModel, IAction iAction, Map<String, String> map, Map<String, String> map2, Config config, boolean z, Float f, Float f2, Float f3, Float f4, C331010CrY c331010CrY, C331000CrX c331000CrX, boolean z2) {
        this.media = headerMediaModel;
        this.slice = headerSliceModel;
        this.clickAction = iAction;
        this.track = map;
        this.meta = map2;
        this.config = config;
        this.needShowBar = z;
        this.whScale = f;
        this.whScaleHalf = f2;
        this.topPadding = f3;
        this.topPaddingHalf = f4;
        this.style = c331010CrY;
        this.multiPreview = c331000CrX;
        this.defaultHide = z2;
    }
}
