package com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes24.dex */
public final class MemoriesSkylight implements Parcelable {
    public static final Parcelable.Creator<MemoriesSkylight> CREATOR = new C445510HSg(MemoriesSkylight.class);

    @SerializedName("background_url")
    public String backgroundUrl;

    @SerializedName("background_url_dark")
    public String backgroundUrlDark;

    @SerializedName("click_times")
    public int clickTimes;

    @SerializedName("icon_url")
    public String cover;

    @SerializedName("icon_url_dark")
    public String coverDark;

    @SerializedName("theme_id")
    public String generalPostThemeId;

    @SerializedName("long_press")
    public List<LongPressConfData> longPressConf;

    @SerializedName("schema")
    public String schema;

    @SerializedName("show_days")
    public int showDays;

    @SerializedName("sub_title")
    public String subTitle;

    @SerializedName("past_memory_type")
    public Integer subtype;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("version")
    public Integer version;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.subtype == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.subtype.intValue());
        }
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.cover);
        parcel.writeString(this.coverDark);
        if (this.version == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.version.intValue());
        }
        parcel.writeInt(this.clickTimes);
        parcel.writeInt(this.showDays);
        parcel.writeString(this.schema);
        parcel.writeTypedList(this.longPressConf);
        parcel.writeString(this.backgroundUrl);
        parcel.writeString(this.backgroundUrlDark);
        parcel.writeString(this.generalPostThemeId);
    }

    public MemoriesSkylight() {
    }

    public final String getBackgroundUrl() {
        return this.backgroundUrl;
    }

    public final String getBackgroundUrlDark() {
        return this.backgroundUrlDark;
    }

    public final int getClickTimes() {
        return this.clickTimes;
    }

    public final String getCover() {
        return this.cover;
    }

    public final String getCoverDark() {
        return this.coverDark;
    }

    public final String getGeneralPostThemeId() {
        return this.generalPostThemeId;
    }

    public final List<LongPressConfData> getLongPressConf() {
        return this.longPressConf;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final int getShowDays() {
        return this.showDays;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final Integer getSubtype() {
        return this.subtype;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Integer getVersion() {
        return this.version;
    }

    public final void setBackgroundUrl(String str) {
        this.backgroundUrl = str;
    }

    public final void setBackgroundUrlDark(String str) {
        this.backgroundUrlDark = str;
    }

    public final void setClickTimes(int i) {
        this.clickTimes = i;
    }

    public final void setCover(String str) {
        this.cover = str;
    }

    public final void setCoverDark(String str) {
        this.coverDark = str;
    }

    public final void setGeneralPostThemeId(String str) {
        this.generalPostThemeId = str;
    }

    public final void setLongPressConf(List<LongPressConfData> list) {
        this.longPressConf = list;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setShowDays(int i) {
        this.showDays = i;
    }

    public final void setSubTitle(String str) {
        this.subTitle = str;
    }

    public final void setSubtype(Integer num) {
        this.subtype = num;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVersion(Integer num) {
        this.version = num;
    }

    public MemoriesSkylight(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.subtype = null;
        } else {
            this.subtype = Integer.valueOf(parcel.readInt());
        }
        this.title = parcel.readString();
        this.subTitle = parcel.readString();
        this.cover = parcel.readString();
        this.coverDark = parcel.readString();
        if (parcel.readByte() == 0) {
            this.version = null;
        } else {
            this.version = Integer.valueOf(parcel.readInt());
        }
        this.clickTimes = parcel.readInt();
        this.showDays = parcel.readInt();
        this.schema = parcel.readString();
        this.longPressConf = parcel.createTypedArrayList(LongPressConfData.CREATOR);
        this.backgroundUrl = parcel.readString();
        this.backgroundUrlDark = parcel.readString();
        this.generalPostThemeId = parcel.readString();
    }
}
