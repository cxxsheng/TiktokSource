package com.ss.android.ugc.aweme.emoji.emojichoose.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes29.dex */
public final class AudioEmojiResource implements Serializable, Parcelable {
    public static final Parcelable.Creator<AudioEmojiResource> CREATOR = new C445510HSg(AudioEmojiResource.class);

    @SerializedName("display_name")
    public String displayName;

    @SerializedName("height")
    public Integer height;

    @SerializedName("id")
    public Long id;

    @SerializedName("id_str")
    public String idStr;

    @SerializedName("static_emoji_type")
    public String staticEmojiType;

    @SerializedName("static_emoji_url")
    public String staticEmojiUrl;

    @SerializedName("voice_duration")
    public Long voiceDuration;

    @SerializedName("voice_file_type")
    public String voiceFileType;

    @SerializedName("voice_md5")
    public String voiceMd5;

    @SerializedName("voice_url")
    public String voiceUrl;

    @SerializedName("width")
    public Integer width;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeString(this.idStr);
        parcel.writeString(this.displayName);
        parcel.writeString(this.staticEmojiUrl);
        parcel.writeString(this.staticEmojiType);
        if (this.width == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.width.intValue());
        }
        if (this.height == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.height.intValue());
        }
        parcel.writeString(this.voiceUrl);
        parcel.writeString(this.voiceMd5);
        parcel.writeString(this.voiceFileType);
        if (this.voiceDuration == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.voiceDuration.longValue());
        }
    }

    public AudioEmojiResource() {
    }

    public final String getDisplayName() {
        return this.displayName;
    }

    public final Integer getHeight() {
        return this.height;
    }

    public final Long getId() {
        return this.id;
    }

    public final String getIdStr() {
        return this.idStr;
    }

    public final String getStaticEmojiType() {
        return this.staticEmojiType;
    }

    public final String getStaticEmojiUrl() {
        return this.staticEmojiUrl;
    }

    public final Long getVoiceDuration() {
        return this.voiceDuration;
    }

    public final String getVoiceFileType() {
        return this.voiceFileType;
    }

    public final String getVoiceMd5() {
        return this.voiceMd5;
    }

    public final String getVoiceUrl() {
        return this.voiceUrl;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final void setDisplayName(String str) {
        this.displayName = str;
    }

    public final void setHeight(Integer num) {
        this.height = num;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setIdStr(String str) {
        this.idStr = str;
    }

    public final void setStaticEmojiType(String str) {
        this.staticEmojiType = str;
    }

    public final void setStaticEmojiUrl(String str) {
        this.staticEmojiUrl = str;
    }

    public final void setVoiceDuration(Long l) {
        this.voiceDuration = l;
    }

    public final void setVoiceFileType(String str) {
        this.voiceFileType = str;
    }

    public final void setVoiceMd5(String str) {
        this.voiceMd5 = str;
    }

    public final void setVoiceUrl(String str) {
        this.voiceUrl = str;
    }

    public final void setWidth(Integer num) {
        this.width = num;
    }

    public AudioEmojiResource(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.idStr = parcel.readString();
        this.displayName = parcel.readString();
        this.staticEmojiUrl = parcel.readString();
        this.staticEmojiType = parcel.readString();
        if (parcel.readByte() == 0) {
            this.width = null;
        } else {
            this.width = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.height = null;
        } else {
            this.height = Integer.valueOf(parcel.readInt());
        }
        this.voiceUrl = parcel.readString();
        this.voiceMd5 = parcel.readString();
        this.voiceFileType = parcel.readString();
        if (parcel.readByte() == 0) {
            this.voiceDuration = null;
        } else {
            this.voiceDuration = Long.valueOf(parcel.readLong());
        }
    }
}
