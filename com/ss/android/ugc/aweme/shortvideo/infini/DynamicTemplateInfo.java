package com.ss.android.ugc.aweme.shortvideo.infini;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.infini.DynamicTemplateInfo;
import com.ss.android.ugc.aweme.shortvideo.infini.draft.CCG;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class DynamicTemplateInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<DynamicTemplateInfo> CREATOR = new Parcelable.Creator<DynamicTemplateInfo>() { // from class: X.0GmB
        @Override // android.os.Parcelable.Creator
        public final DynamicTemplateInfo[] newArray(int i) {
            return new DynamicTemplateInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final DynamicTemplateInfo createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            AVMusic aVMusic = (AVMusic) parcel.readSerializable();
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            String string = parcel.readString();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new DynamicTemplateInfo(aVMusic, j, j2, string, z);
        }
    };

    @CCG(draftName = "dynamic_template_music", owner = "fanxiafei")
    public AVMusic dynamicTemplateMusic;

    @CCG(draftName = "dynamic_template_transition", owner = "fanxiafei")
    public String dynamicTemplateTransition;

    @CCG(draftName = "is_using_dynamic_template", owner = "fanxiafei")
    public boolean isUsingDynamicTemplate;

    @CCG(draftName = "music_end_time", owner = "fanxiafei")
    public long musicDuration;

    @CCG(draftName = "music_start_time", owner = "fanxiafei")
    public long musicStartTime;

    public final DynamicTemplateInfo copy(AVMusic aVMusic, long j, long j2, String str, boolean z) {
        return new DynamicTemplateInfo(aVMusic, j, j2, str, z);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicTemplateInfo)) {
            return false;
        }
        DynamicTemplateInfo dynamicTemplateInfo = (DynamicTemplateInfo) obj;
        return Intrinsics.areEqual(this.dynamicTemplateMusic, dynamicTemplateInfo.dynamicTemplateMusic) && this.musicStartTime == dynamicTemplateInfo.musicStartTime && this.musicDuration == dynamicTemplateInfo.musicDuration && Intrinsics.areEqual(this.dynamicTemplateTransition, dynamicTemplateInfo.dynamicTemplateTransition) && this.isUsingDynamicTemplate == dynamicTemplateInfo.isUsingDynamicTemplate;
    }

    public int hashCode() {
        AVMusic aVMusic = this.dynamicTemplateMusic;
        int iHashCode = aVMusic == null ? 0 : aVMusic.hashCode();
        long j = this.musicStartTime;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.musicDuration;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str = this.dynamicTemplateTransition;
        return ((i2 + (str != null ? str.hashCode() : 0)) * 31) + (this.isUsingDynamicTemplate ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicTemplateInfo(dynamicTemplateMusic=");
        sb.append(this.dynamicTemplateMusic);
        sb.append(", musicStartTime=");
        sb.append(this.musicStartTime);
        sb.append(", musicDuration=");
        sb.append(this.musicDuration);
        sb.append(", dynamicTemplateTransition=");
        sb.append(this.dynamicTemplateTransition);
        sb.append(", isUsingDynamicTemplate=");
        sb.append(this.isUsingDynamicTemplate);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeSerializable(this.dynamicTemplateMusic);
        dest.writeLong(this.musicStartTime);
        dest.writeLong(this.musicDuration);
        dest.writeString(this.dynamicTemplateTransition);
        dest.writeInt(this.isUsingDynamicTemplate ? 1 : 0);
    }

    public final AVMusic getDynamicTemplateMusic() {
        return this.dynamicTemplateMusic;
    }

    public final String getDynamicTemplateTransition() {
        return this.dynamicTemplateTransition;
    }

    public final long getMusicDuration() {
        return this.musicDuration;
    }

    public final long getMusicStartTime() {
        return this.musicStartTime;
    }

    public final boolean isUsingDynamicTemplate() {
        return this.isUsingDynamicTemplate;
    }

    public final long getMusicEndTime() {
        return this.musicStartTime + this.musicDuration;
    }

    public DynamicTemplateInfo() {
        this(null, 0L, -1L, null, false);
    }

    public final void setDynamicTemplateMusic(AVMusic aVMusic) {
        this.dynamicTemplateMusic = aVMusic;
    }

    public final void setDynamicTemplateTransition(String str) {
        this.dynamicTemplateTransition = str;
    }

    public final void setMusicDuration(long j) {
        this.musicDuration = j;
    }

    public final void setMusicStartTime(long j) {
        this.musicStartTime = j;
    }

    public final void setUsingDynamicTemplate(boolean z) {
        this.isUsingDynamicTemplate = z;
    }

    public DynamicTemplateInfo(AVMusic aVMusic, long j, long j2, String str, boolean z) {
        this.dynamicTemplateMusic = aVMusic;
        this.musicStartTime = j;
        this.musicDuration = j2;
        this.dynamicTemplateTransition = str;
        this.isUsingDynamicTemplate = z;
    }
}
