package com.bytedance.android.shopping.anchorv4.voavhs.headv2;

import X.C330560Cqp;
import X.C330960CrT;
import X.C331000CrX;
import X.C331010CrY;
import X.C331490CsK;
import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.android.shopping.anchorv4.voavhs.ComponentIDs;
import com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4HeadV2VO extends VOIdentifier implements Serializable {

    @SerializedName("action_meta")
    public final Map<String, String> actionMeta;

    @SerializedName("bottom_height")
    public final Integer bottomHeight;

    @SerializedName("cells")
    public final List<HeaderContentModel> cells;

    @SerializedName("change_key_position")
    public final int changeKeyPosition;

    @SerializedName("container_config")
    public final C330560Cqp containerConfig;

    @SerializedName("enable_ai_video")
    public final boolean enableAIVideo;

    @SerializedName("enable_bottom_fill_blur")
    public final boolean enableBottomFillBlur;

    @SerializedName("enable_video_collection")
    public final boolean enableVideoCollection;

    @SerializedName("footer")
    public final ScrollContainerFooter footer;
    public boolean localIsFromJisoo;
    public Integer localLastScaleCellIndex;

    @SerializedName("need_sort_preview")
    public final boolean needSortPreview;

    @SerializedName("pendants")
    public final List<HeaderPendantModel> pendants;

    @SerializedName("preview_meta")
    public final HeaderPreviewMeta previewMeta;

    @SerializedName("size_type")
    public final int sizeType;

    @SerializedName("track_meta")
    public final Map<String, String> trackMeta;

    public final AnchorV4HeadV2VO copy(int i, List<HeaderPendantModel> list, List<HeaderContentModel> list2, HeaderPreviewMeta headerPreviewMeta, ScrollContainerFooter scrollContainerFooter, Map<String, String> map, Map<String, String> map2, Integer num, boolean z, boolean z2, boolean z3, boolean z4, int i2, C330560Cqp c330560Cqp) {
        return new AnchorV4HeadV2VO(i, list, list2, headerPreviewMeta, scrollContainerFooter, map, map2, num, z, z2, z3, z4, i2, c330560Cqp);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4HeadV2VO)) {
            return false;
        }
        AnchorV4HeadV2VO anchorV4HeadV2VO = (AnchorV4HeadV2VO) obj;
        return this.sizeType == anchorV4HeadV2VO.sizeType && Intrinsics.areEqual(this.pendants, anchorV4HeadV2VO.pendants) && Intrinsics.areEqual(this.cells, anchorV4HeadV2VO.cells) && Intrinsics.areEqual(this.previewMeta, anchorV4HeadV2VO.previewMeta) && Intrinsics.areEqual(this.footer, anchorV4HeadV2VO.footer) && Intrinsics.areEqual(this.trackMeta, anchorV4HeadV2VO.trackMeta) && Intrinsics.areEqual(this.actionMeta, anchorV4HeadV2VO.actionMeta) && Intrinsics.areEqual(this.bottomHeight, anchorV4HeadV2VO.bottomHeight) && this.enableBottomFillBlur == anchorV4HeadV2VO.enableBottomFillBlur && this.needSortPreview == anchorV4HeadV2VO.needSortPreview && this.enableVideoCollection == anchorV4HeadV2VO.enableVideoCollection && this.enableAIVideo == anchorV4HeadV2VO.enableAIVideo && this.changeKeyPosition == anchorV4HeadV2VO.changeKeyPosition && Intrinsics.areEqual(this.containerConfig, anchorV4HeadV2VO.containerConfig);
    }

    public int hashCode() {
        int i = this.sizeType * 31;
        List<HeaderPendantModel> list = this.pendants;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<HeaderContentModel> list2 = this.cells;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        HeaderPreviewMeta headerPreviewMeta = this.previewMeta;
        int iHashCode3 = (iHashCode2 + (headerPreviewMeta == null ? 0 : headerPreviewMeta.hashCode())) * 31;
        ScrollContainerFooter scrollContainerFooter = this.footer;
        int iHashCode4 = (iHashCode3 + (scrollContainerFooter == null ? 0 : scrollContainerFooter.hashCode())) * 31;
        Map<String, String> map = this.trackMeta;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.actionMeta;
        int iHashCode6 = (iHashCode5 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Integer num = this.bottomHeight;
        int iHashCode7 = (((((((((((iHashCode6 + (num == null ? 0 : num.hashCode())) * 31) + (this.enableBottomFillBlur ? 1231 : 1237)) * 31) + (this.needSortPreview ? 1231 : 1237)) * 31) + (this.enableVideoCollection ? 1231 : 1237)) * 31) + (this.enableAIVideo ? 1231 : 1237)) * 31) + this.changeKeyPosition) * 31;
        C330560Cqp c330560Cqp = this.containerConfig;
        return iHashCode7 + (c330560Cqp != null ? c330560Cqp.hashCode() : 0);
    }

    public String toString() {
        return "AnchorV4HeadV2VO(sizeType=" + this.sizeType + ", pendants=" + this.pendants + ", cells=" + this.cells + ", previewMeta=" + this.previewMeta + ", footer=" + this.footer + ", trackMeta=" + this.trackMeta + ", actionMeta=" + this.actionMeta + ", bottomHeight=" + this.bottomHeight + ", enableBottomFillBlur=" + this.enableBottomFillBlur + ", needSortPreview=" + this.needSortPreview + ", enableVideoCollection=" + this.enableVideoCollection + ", enableAIVideo=" + this.enableAIVideo + ", changeKeyPosition=" + this.changeKeyPosition + ", containerConfig=" + this.containerConfig + ')';
    }

    public final Map<String, String> getActionMeta() {
        return this.actionMeta;
    }

    public final Integer getBottomHeight() {
        return this.bottomHeight;
    }

    public final List<HeaderContentModel> getCells() {
        return this.cells;
    }

    public final int getChangeKeyPosition() {
        return this.changeKeyPosition;
    }

    public final C330560Cqp getContainerConfig() {
        return this.containerConfig;
    }

    public final boolean getEnableAIVideo() {
        return this.enableAIVideo;
    }

    public final boolean getEnableBottomFillBlur() {
        return this.enableBottomFillBlur;
    }

    public final boolean getEnableVideoCollection() {
        return this.enableVideoCollection;
    }

    public final ScrollContainerFooter getFooter() {
        return this.footer;
    }

    public final boolean getLocalIsFromJisoo() {
        return this.localIsFromJisoo;
    }

    public final boolean getNeedSortPreview() {
        return this.needSortPreview;
    }

    public final List<HeaderPendantModel> getPendants() {
        return this.pendants;
    }

    public final HeaderPreviewMeta getPreviewMeta() {
        return this.previewMeta;
    }

    public final int getSizeType() {
        return this.sizeType;
    }

    public final Map<String, String> getTrackMeta() {
        return this.trackMeta;
    }

    @Override // com.bytedance.android.shopping.anchorv4.voavhs.VOIdentifier
    public String identifier() {
        return ComponentIDs.HEAD_SLIDES.getId();
    }

    public AnchorV4HeadV2VO() {
        this(0, null, null, null, null, null, null, null, true, false, false, false, 0, null);
    }

    public final List<C331490CsK> getHeaderTabs() {
        Object next;
        HeaderPendantNative headerPendantNative;
        List<HeaderPendantModel> list = this.pendants;
        if (list == null) {
            return null;
        }
        Iterator<T> it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((HeaderPendantModel) next).getId(), "tab")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        HeaderPendantModel headerPendantModel = (HeaderPendantModel) next;
        if (headerPendantModel == null || (headerPendantNative = headerPendantModel.getNative()) == null) {
            return null;
        }
        return headerPendantNative.getHeaderTabs();
    }

    public final int getLastScaleIndex() {
        HeaderContentModel headerContentModel;
        C331010CrY style;
        Float fLIZ;
        if (this.localLastScaleCellIndex == null) {
            this.localLastScaleCellIndex = -1;
            List<HeaderContentModel> list = this.cells;
            if (list != null) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    List<HeaderContentModel> list2 = this.cells;
                    if (list2 == null || (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(list2, i)) == null || (style = headerContentModel.getStyle()) == null || (fLIZ = style.LIZ()) == null || fLIZ.floatValue() >= 1.0f) {
                        break;
                    }
                    this.localLastScaleCellIndex = Integer.valueOf(i);
                }
            }
        }
        Integer num = this.localLastScaleCellIndex;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }

    public final void setLocalIsFromJisoo(boolean z) {
        this.localIsFromJisoo = z;
    }

    public final C331010CrY getCellStyle(int i) {
        HeaderContentModel headerContentModel;
        List<HeaderContentModel> list = this.cells;
        if (list != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null) {
            return headerContentModel.getStyle();
        }
        return null;
    }

    public final HeaderContentModel getMultiPreviewCell(int i, int i2) {
        HeaderContentModel headerContentModel;
        C331000CrX multiPreview;
        List<C330960CrT> listLIZ;
        C330960CrT c330960CrT;
        List<HeaderContentModel> list = this.cells;
        if (list != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (multiPreview = headerContentModel.getMultiPreview()) != null && (listLIZ = multiPreview.LIZ()) != null && (c330960CrT = (C330960CrT) CollectionsKt___CollectionsKt.getOrNull(listLIZ, i2)) != null) {
            return c330960CrT.LIZ();
        }
        return null;
    }

    public final VideoModel getVideoData(int i, Integer num) {
        HeaderMediaModel media;
        HeaderContentModel headerContentModel;
        HeaderMediaModel media2;
        HeaderMediaModel media3;
        HeaderContentModel headerContentModel2;
        HeaderMediaModel media4;
        VideoModel video;
        if (num == null) {
            List<HeaderContentModel> list = this.cells;
            if (list != null && (headerContentModel2 = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(list, i)) != null && (media4 = headerContentModel2.getMedia()) != null && (video = media4.getVideo()) != null) {
                return video;
            }
            HeaderContentModel multiPreviewCell = getMultiPreviewCell(i, 0);
            if (multiPreviewCell != null && (media3 = multiPreviewCell.getMedia()) != null) {
                return media3.getVideo();
            }
        } else if (num.intValue() < 0) {
            List<HeaderContentModel> list2 = this.cells;
            if (list2 != null && (headerContentModel = (HeaderContentModel) CollectionsKt___CollectionsKt.getOrNull(list2, i)) != null && (media2 = headerContentModel.getMedia()) != null) {
                return media2.getVideo();
            }
        } else {
            HeaderContentModel multiPreviewCell2 = getMultiPreviewCell(i, num.intValue());
            if (multiPreviewCell2 != null && (media = multiPreviewCell2.getMedia()) != null) {
                return media.getVideo();
            }
        }
        return null;
    }

    public AnchorV4HeadV2VO(int i, List<HeaderPendantModel> list, List<HeaderContentModel> list2, HeaderPreviewMeta headerPreviewMeta, ScrollContainerFooter scrollContainerFooter, Map<String, String> map, Map<String, String> map2, Integer num, boolean z, boolean z2, boolean z3, boolean z4, int i2, C330560Cqp c330560Cqp) {
        this.sizeType = i;
        this.pendants = list;
        this.cells = list2;
        this.previewMeta = headerPreviewMeta;
        this.footer = scrollContainerFooter;
        this.trackMeta = map;
        this.actionMeta = map2;
        this.bottomHeight = num;
        this.enableBottomFillBlur = z;
        this.needSortPreview = z2;
        this.enableVideoCollection = z3;
        this.enableAIVideo = z4;
        this.changeKeyPosition = i2;
        this.containerConfig = c330560Cqp;
        VOIdentifier.scrollConfig$default(this, ComponentIDs.HEAD_SLIDES.getId(), 0, 2, null);
    }
}
