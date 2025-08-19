package com.ss.android.ugc.aweme.shortvideo.publish;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.shortvideo.publish.PublishMobConfig;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublishMobConfig implements Parcelable, Serializable {
    public static final Parcelable.Creator<PublishMobConfig> CREATOR = new Parcelable.Creator<PublishMobConfig>() { // from class: X.0T55
        @Override // android.os.Parcelable.Creator
        public final PublishMobConfig[] newArray(int i) {
            return new PublishMobConfig[i];
        }

        @Override // android.os.Parcelable.Creator
        public final PublishMobConfig createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            parcel.readInt();
            return new PublishMobConfig();
        }
    };
    public String addLabel;
    public Map<String, String> anchorPublishFinishParams;
    public String enterMusicUsageConfimation;
    public Integer friendLabel;
    public Integer hasGroupBuy;
    public Integer hitCaptionLimit;
    public Integer isKeyboardPullUp;
    public String isLongTitle;
    public Integer musicRecType;
    public HashMap<String, String> poiPublishMobParams;
    public String publishMethod;
    public String tagName;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(1);
    }

    public final String getAddLabel() {
        return this.addLabel;
    }

    public final Map<String, String> getAnchorPublishFinishParams() {
        return this.anchorPublishFinishParams;
    }

    public final String getEnterMusicUsageConfimation() {
        return this.enterMusicUsageConfimation;
    }

    public final Integer getFriendLabel() {
        return this.friendLabel;
    }

    public final Integer getHasGroupBuy() {
        return this.hasGroupBuy;
    }

    public final Integer getHitCaptionLimit() {
        return this.hitCaptionLimit;
    }

    public final Integer getMusicRecType() {
        return this.musicRecType;
    }

    public final HashMap<String, String> getPoiPublishMobParams() {
        return this.poiPublishMobParams;
    }

    public final String getPublishMethod() {
        return this.publishMethod;
    }

    public final String getTagName() {
        return this.tagName;
    }

    public final Integer isKeyboardPullUp() {
        return this.isKeyboardPullUp;
    }

    public final String isLongTitle() {
        return this.isLongTitle;
    }

    public final void setAddLabel(String str) {
        this.addLabel = str;
    }

    public final void setAnchorPublishFinishParams(Map<String, String> map) {
        this.anchorPublishFinishParams = map;
    }

    public final void setEnterMusicUsageConfimation(String str) {
        this.enterMusicUsageConfimation = str;
    }

    public final void setFriendLabel(Integer num) {
        this.friendLabel = num;
    }

    public final void setHasGroupBuy(Integer num) {
        this.hasGroupBuy = num;
    }

    public final void setHitCaptionLimit(Integer num) {
        this.hitCaptionLimit = num;
    }

    public final void setKeyboardPullUp(Integer num) {
        this.isKeyboardPullUp = num;
    }

    public final void setLongTitle(String str) {
        this.isLongTitle = str;
    }

    public final void setMusicRecType(Integer num) {
        this.musicRecType = num;
    }

    public final void setPoiPublishMobParams(HashMap<String, String> map) {
        this.poiPublishMobParams = map;
    }

    public final void setPublishMethod(String str) {
        this.publishMethod = str;
    }

    public final void setTagName(String str) {
        this.tagName = str;
    }
}
