package com.ss.android.ugc.aweme.feed.model.playable;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class AudioInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AudioInfo> CREATOR = new C445510HSg(AudioInfo.class);

    @SerializedName("audio_url")
    public final String audioUrl;

    @SerializedName("should_mute_video")
    public final Boolean shouldMuteVideo;

    public final AudioInfo copy(Boolean bool, String str) {
        return new AudioInfo(bool, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AudioInfo)) {
            return false;
        }
        AudioInfo audioInfo = (AudioInfo) obj;
        return Intrinsics.areEqual(this.shouldMuteVideo, audioInfo.shouldMuteVideo) && Intrinsics.areEqual(this.audioUrl, audioInfo.audioUrl);
    }

    public int hashCode() {
        Boolean bool = this.shouldMuteVideo;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.audioUrl;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioInfo(shouldMuteVideo=");
        sb.append(this.shouldMuteVideo);
        sb.append(", audioUrl=");
        sb.append(this.audioUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        byte b;
        if (this.shouldMuteVideo == null) {
            b = 0;
        } else {
            parcel.writeByte((byte) 1);
            b = this.shouldMuteVideo.booleanValue() ? (byte) 1 : (byte) 0;
        }
        parcel.writeByte(b);
        parcel.writeString(this.audioUrl);
    }

    public final String getAudioUrl() {
        return this.audioUrl;
    }

    public final Boolean getShouldMuteVideo() {
        return this.shouldMuteVideo;
    }

    public AudioInfo() {
        this(null, null);
    }

    public AudioInfo(Parcel parcel) {
        boolean z;
        this(null, null);
        if (parcel.readByte() == 0) {
            this.shouldMuteVideo = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.shouldMuteVideo = Boolean.valueOf(z);
        }
        this.audioUrl = parcel.readString();
    }

    public AudioInfo(Boolean bool, String str) {
        this.shouldMuteVideo = bool;
        this.audioUrl = str;
    }
}
