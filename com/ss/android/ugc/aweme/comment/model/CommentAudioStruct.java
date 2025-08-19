package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.apple.AppleWaveBox;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentAudioStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<CommentAudioStruct> CREATOR = new C445510HSg(CommentAudioStruct.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("duration")
    public final Long duration;
    public boolean isLocal;

    @SerializedName("vid")
    public final String vid;

    @SerializedName(AppleWaveBox.TYPE)
    public final String wave;

    public final CommentAudioStruct copy(String str, String str2, String str3, Long l) {
        return new CommentAudioStruct(str, str2, str3, l);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommentAudioStruct)) {
            return false;
        }
        CommentAudioStruct commentAudioStruct = (CommentAudioStruct) obj;
        return Intrinsics.areEqual(this.vid, commentAudioStruct.vid) && Intrinsics.areEqual(this.content, commentAudioStruct.content) && Intrinsics.areEqual(this.wave, commentAudioStruct.wave) && Intrinsics.areEqual(this.duration, commentAudioStruct.duration);
    }

    public int hashCode() {
        String str = this.vid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.content;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.wave;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.duration;
        return iHashCode3 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentAudioStruct(vid=");
        sb.append(this.vid);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(", wave=");
        sb.append(this.wave);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.vid);
        parcel.writeString(this.content);
        parcel.writeString(this.wave);
        if (this.duration == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.duration.longValue());
        }
        parcel.writeByte(this.isLocal ? (byte) 1 : (byte) 0);
    }

    public final String getContent() {
        return this.content;
    }

    public final Long getDuration() {
        return this.duration;
    }

    public final String getVid() {
        return this.vid;
    }

    public final String getWave() {
        return this.wave;
    }

    public final boolean isLocal() {
        return this.isLocal;
    }

    public CommentAudioStruct() {
        this(null, null, null, null);
    }

    public final void setLocal(boolean z) {
        this.isLocal = z;
    }

    public CommentAudioStruct(Parcel parcel) {
        Long lValueOf;
        boolean z;
        this(null, null, null, null);
        this.vid = parcel.readString();
        this.content = parcel.readString();
        this.wave = parcel.readString();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.duration = lValueOf;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isLocal = z;
    }

    public CommentAudioStruct(String str, String str2, String str3, Long l) {
        this.vid = str;
        this.content = str2;
        this.wave = str3;
        this.duration = l;
    }
}
