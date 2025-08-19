package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.music.model.Music;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class TemplateResponseItem implements Serializable, Parcelable {
    public static final Parcelable.Creator<TemplateResponseItem> CREATOR = new C445510HSg(TemplateResponseItem.class);

    @SerializedName("fragment_count")
    public final int fragmentCount;

    @SerializedName("template_id")
    public final long id;

    @SerializedName("music")
    public final Music music;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("usage_amount")
    public final long usageAmount;

    @SerializedName(UGCMonitor.TYPE_VIDEO)
    public final Video video;

    public final TemplateResponseItem copy(long j, Music music, Video video, String str, int i, long j2) {
        return new TemplateResponseItem(j, music, video, str, i, j2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TemplateResponseItem)) {
            return false;
        }
        TemplateResponseItem templateResponseItem = (TemplateResponseItem) obj;
        return this.id == templateResponseItem.id && Intrinsics.areEqual(this.music, templateResponseItem.music) && Intrinsics.areEqual(this.video, templateResponseItem.video) && Intrinsics.areEqual(this.title, templateResponseItem.title) && this.fragmentCount == templateResponseItem.fragmentCount && this.usageAmount == templateResponseItem.usageAmount;
    }

    public int hashCode() {
        long j = this.id;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        Music music = this.music;
        int iHashCode = (i + (music == null ? 0 : music.hashCode())) * 31;
        Video video = this.video;
        int iHashCode2 = (iHashCode + (video == null ? 0 : video.hashCode())) * 31;
        String str = this.title;
        int iHashCode3 = (((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.fragmentCount) * 31;
        long j2 = this.usageAmount;
        return iHashCode3 + ((int) ((j2 >>> 32) ^ j2));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TemplateResponseItem(id=");
        sb.append(this.id);
        sb.append(", music=");
        sb.append(this.music);
        sb.append(", video=");
        sb.append(this.video);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", fragmentCount=");
        sb.append(this.fragmentCount);
        sb.append(", usageAmount=");
        sb.append(this.usageAmount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeParcelable(this.music, i);
        parcel.writeParcelable(this.video, i);
        parcel.writeString(this.title);
        parcel.writeInt(this.fragmentCount);
        parcel.writeLong(this.usageAmount);
    }

    public final int getFragmentCount() {
        return this.fragmentCount;
    }

    public final long getId() {
        return this.id;
    }

    public final Music getMusic() {
        return this.music;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getUsageAmount() {
        return this.usageAmount;
    }

    public final Video getVideo() {
        return this.video;
    }

    public TemplateResponseItem() {
        this(-1L, null, null, "", 0, 0L);
    }

    public TemplateResponseItem(Parcel parcel) {
        this(-1L, null, null, "", 0, 0L);
        this.id = parcel.readLong();
        this.music = (Music) parcel.readParcelable(Music.class.getClassLoader());
        this.video = (Video) parcel.readParcelable(Video.class.getClassLoader());
        this.title = parcel.readString();
        this.fragmentCount = parcel.readInt();
        this.usageAmount = parcel.readLong();
    }

    public TemplateResponseItem(long j, Music music, Video video, String str, int i, long j2) {
        this.id = j;
        this.music = music;
        this.video = video;
        this.title = str;
        this.fragmentCount = i;
        this.usageAmount = j2;
    }
}
