package com.bytedance.android.shopping.anchorv4.floatwidget.replay;

import X.C320600Cal;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.shopping.anchorv4.dto.base.ImageModel;
import com.bytedance.android.shopping.anchorv4.dto.base.Link;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PlayBackEntryVO implements Serializable {
    public static final C320600Cal Companion = new C320600Cal();
    public final ECUrlModel bottomPrefixIcon;
    public final String entryText;
    public final boolean fullscreenMode;
    public final Integer initPosition;
    public Integer initState;
    public final boolean isFromCache;
    public boolean isFromLive;
    public final Boolean isHeadAreaLengthened;
    public final Boolean isHeadHasScrollMore;
    public final boolean isHeadV2;
    public final Link livingLink;
    public final ImageModel lottie;
    public final ImageModel playBackIcon;
    public final Link replayLink;
    public final Integer showStyle;
    public final Map<String, String> trackExtra;
    public final long transformAnimStartTime;
    public final ECUrlModel videoCoverImage;

    public final PlayBackEntryVO copy(Integer num, Integer num2, String str, Boolean bool, Boolean bool2, ImageModel imageModel, Link link, Link link2, ECUrlModel eCUrlModel, boolean z, long j, ImageModel imageModel2, Map<String, String> map, ECUrlModel eCUrlModel2, Integer num3, boolean z2, boolean z3, boolean z4) {
        return new PlayBackEntryVO(num, num2, str, bool, bool2, imageModel, link, link2, eCUrlModel, z, j, imageModel2, map, eCUrlModel2, num3, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PlayBackEntryVO)) {
            return false;
        }
        PlayBackEntryVO playBackEntryVO = (PlayBackEntryVO) obj;
        return Intrinsics.areEqual(this.showStyle, playBackEntryVO.showStyle) && Intrinsics.areEqual(this.initState, playBackEntryVO.initState) && Intrinsics.areEqual(this.entryText, playBackEntryVO.entryText) && Intrinsics.areEqual(this.isHeadHasScrollMore, playBackEntryVO.isHeadHasScrollMore) && Intrinsics.areEqual(this.isHeadAreaLengthened, playBackEntryVO.isHeadAreaLengthened) && Intrinsics.areEqual(this.playBackIcon, playBackEntryVO.playBackIcon) && Intrinsics.areEqual(this.replayLink, playBackEntryVO.replayLink) && Intrinsics.areEqual(this.livingLink, playBackEntryVO.livingLink) && Intrinsics.areEqual(this.bottomPrefixIcon, playBackEntryVO.bottomPrefixIcon) && this.fullscreenMode == playBackEntryVO.fullscreenMode && this.transformAnimStartTime == playBackEntryVO.transformAnimStartTime && Intrinsics.areEqual(this.lottie, playBackEntryVO.lottie) && Intrinsics.areEqual(this.trackExtra, playBackEntryVO.trackExtra) && Intrinsics.areEqual(this.videoCoverImage, playBackEntryVO.videoCoverImage) && Intrinsics.areEqual(this.initPosition, playBackEntryVO.initPosition) && this.isHeadV2 == playBackEntryVO.isHeadV2 && this.isFromCache == playBackEntryVO.isFromCache && this.isFromLive == playBackEntryVO.isFromLive;
    }

    public int hashCode() {
        Integer num = this.showStyle;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.initState;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.entryText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.isHeadHasScrollMore;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.isHeadAreaLengthened;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        ImageModel imageModel = this.playBackIcon;
        int iHashCode6 = (iHashCode5 + (imageModel == null ? 0 : imageModel.hashCode())) * 31;
        Link link = this.replayLink;
        int iHashCode7 = (iHashCode6 + (link == null ? 0 : link.hashCode())) * 31;
        Link link2 = this.livingLink;
        int iHashCode8 = (iHashCode7 + (link2 == null ? 0 : link2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.bottomPrefixIcon;
        int iHashCode9 = (iHashCode8 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        int i = this.fullscreenMode ? 1231 : 1237;
        long j = this.transformAnimStartTime;
        int i2 = (((iHashCode9 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        ImageModel imageModel2 = this.lottie;
        int iHashCode10 = (i2 + (imageModel2 == null ? 0 : imageModel2.hashCode())) * 31;
        Map<String, String> map = this.trackExtra;
        int iHashCode11 = (iHashCode10 + (map == null ? 0 : map.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.videoCoverImage;
        int iHashCode12 = (iHashCode11 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        Integer num3 = this.initPosition;
        return ((((((iHashCode12 + (num3 != null ? num3.hashCode() : 0)) * 31) + (this.isHeadV2 ? 1231 : 1237)) * 31) + (this.isFromCache ? 1231 : 1237)) * 31) + (this.isFromLive ? 1231 : 1237);
    }

    public String toString() {
        return "PlayBackEntryVO(showStyle=" + this.showStyle + ", initState=" + this.initState + ", entryText=" + this.entryText + ", isHeadHasScrollMore=" + this.isHeadHasScrollMore + ", isHeadAreaLengthened=" + this.isHeadAreaLengthened + ", playBackIcon=" + this.playBackIcon + ", replayLink=" + this.replayLink + ", livingLink=" + this.livingLink + ", bottomPrefixIcon=" + this.bottomPrefixIcon + ", fullscreenMode=" + this.fullscreenMode + ", transformAnimStartTime=" + this.transformAnimStartTime + ", lottie=" + this.lottie + ", trackExtra=" + this.trackExtra + ", videoCoverImage=" + this.videoCoverImage + ", initPosition=" + this.initPosition + ", isHeadV2=" + this.isHeadV2 + ", isFromCache=" + this.isFromCache + ", isFromLive=" + this.isFromLive + ')';
    }

    public final ECUrlModel getBottomPrefixIcon() {
        return this.bottomPrefixIcon;
    }

    public final String getEntryText() {
        return this.entryText;
    }

    public final boolean getFullscreenMode() {
        return this.fullscreenMode;
    }

    public final Integer getInitPosition() {
        return this.initPosition;
    }

    public final Integer getInitState() {
        return this.initState;
    }

    public final Link getLivingLink() {
        return this.livingLink;
    }

    public final ImageModel getLottie() {
        return this.lottie;
    }

    public final ImageModel getPlayBackIcon() {
        return this.playBackIcon;
    }

    public final Link getReplayLink() {
        return this.replayLink;
    }

    public final Integer getShowStyle() {
        return this.showStyle;
    }

    public final Map<String, String> getTrackExtra() {
        return this.trackExtra;
    }

    public final long getTransformAnimStartTime() {
        return this.transformAnimStartTime;
    }

    public final ECUrlModel getVideoCoverImage() {
        return this.videoCoverImage;
    }

    public final boolean isFromCache() {
        return this.isFromCache;
    }

    public final boolean isFromLive() {
        return this.isFromLive;
    }

    public final Boolean isHeadAreaLengthened() {
        return this.isHeadAreaLengthened;
    }

    public final Boolean isHeadHasScrollMore() {
        return this.isHeadHasScrollMore;
    }

    public final boolean isHeadV2() {
        return this.isHeadV2;
    }

    public final boolean LIZ() {
        Integer num = this.initState;
        if (num != null && num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public final boolean enablePlayBackEntryAlphaTrans() {
        Integer num = this.showStyle;
        if (num != null && num.intValue() == 5) {
            return true;
        }
        return false;
    }

    public final boolean isFloatEntryVisible() {
        Integer num;
        Integer num2 = this.showStyle;
        if (((num2 != null && num2.intValue() == 0) || ((num = this.showStyle) != null && num.intValue() == 5)) && !isShowLiveIcon()) {
            return false;
        }
        return true;
    }

    public final boolean isShowLiveIcon() {
        Integer num = this.initState;
        if (num != null && num.intValue() == 1 && this.isHeadV2) {
            if ((this.fullscreenMode || !this.isFromLive) && this.livingLink != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean repositionEntryPosition() {
        Integer num = this.initPosition;
        if (num == null || num.intValue() != 4) {
            Integer num2 = this.initPosition;
            if (num2 != null && num2.intValue() == 5) {
                return true;
            }
            return false;
        }
        return true;
    }

    public final boolean shouldGoneWithHead() {
        Integer num;
        if (isFloatEntryVisible() && (num = this.showStyle) != null && num.intValue() == 3) {
            return true;
        }
        return false;
    }

    public final boolean showLottie() {
        Integer num;
        if (this.fullscreenMode && (num = this.showStyle) != null && num.intValue() == 2 && !LIZ()) {
            return true;
        }
        return false;
    }

    public final boolean enableIconSlideAnimation() {
        Integer num;
        Integer num2;
        if (this.fullscreenMode) {
            Integer num3 = this.showStyle;
            if (((num3 != null && num3.intValue() == 2) || (((num = this.showStyle) != null && num.intValue() == 3) || ((num2 = this.showStyle) != null && num2.intValue() == 4))) && !LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean enablePlayBackEntryDraggable() {
        Integer num;
        if (this.fullscreenMode) {
            Integer num2 = this.showStyle;
            if (((num2 != null && num2.intValue() == 3) || ((num = this.showStyle) != null && num.intValue() == 4)) && !LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean showNewStylePlayBackEntry() {
        Integer num;
        Integer num2;
        if (this.fullscreenMode) {
            Integer num3 = this.showStyle;
            if (((num3 != null && num3.intValue() == 2) || (((num = this.showStyle) != null && num.intValue() == 3) || ((num2 = this.showStyle) != null && num2.intValue() == 4))) && !LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean showNewStylePlayBackEntryInComponent() {
        Integer num;
        Integer num2;
        Integer num3;
        if (this.fullscreenMode) {
            Integer num4 = this.showStyle;
            if (((num4 != null && num4.intValue() == 2) || (((num = this.showStyle) != null && num.intValue() == 6) || (((num2 = this.showStyle) != null && num2.intValue() == 3) || ((num3 = this.showStyle) != null && num3.intValue() == 4)))) && !LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void setFromLive(boolean z) {
        this.isFromLive = z;
    }

    public final void setInitState(Integer num) {
        this.initState = num;
    }

    public PlayBackEntryVO(Integer num, Integer num2, String str, Boolean bool, Boolean bool2, ImageModel imageModel, Link link, Link link2, ECUrlModel eCUrlModel, boolean z, long j, ImageModel imageModel2, Map<String, String> map, ECUrlModel eCUrlModel2, Integer num3, boolean z2, boolean z3, boolean z4) {
        this.showStyle = num;
        this.initState = num2;
        this.entryText = str;
        this.isHeadHasScrollMore = bool;
        this.isHeadAreaLengthened = bool2;
        this.playBackIcon = imageModel;
        this.replayLink = link;
        this.livingLink = link2;
        this.bottomPrefixIcon = eCUrlModel;
        this.fullscreenMode = z;
        this.transformAnimStartTime = j;
        this.lottie = imageModel2;
        this.trackExtra = map;
        this.videoCoverImage = eCUrlModel2;
        this.initPosition = num3;
        this.isHeadV2 = z2;
        this.isFromCache = z3;
        this.isFromLive = z4;
    }
}
