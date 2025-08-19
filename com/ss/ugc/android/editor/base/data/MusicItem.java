package com.ss.ugc.android.editor.base.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.android.editor.base.data.CoverUrl;
import com.ss.ugc.android.editor.base.data.MusicItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class MusicItem implements Parcelable {
    public static final Parcelable.Creator<MusicItem> CREATOR = new Parcelable.Creator<MusicItem>() { // from class: X.0Fuc
        @Override // android.os.Parcelable.Creator
        public final MusicItem[] newArray(int i) {
            return new MusicItem[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MusicItem createFromParcel(Parcel parcel) {
            CoverUrl coverUrlCreateFromParcel;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            long j = parcel.readLong();
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i = parcel.readInt();
            String string4 = parcel.readString();
            if (parcel.readInt() == 0) {
                coverUrlCreateFromParcel = null;
            } else {
                coverUrlCreateFromParcel = CoverUrl.CREATOR.createFromParcel(parcel);
            }
            return new MusicItem(j, string, string2, string3, i, string4, coverUrlCreateFromParcel);
        }
    };
    public String author;
    public CoverUrl coverUrl;
    public int duration;
    public long id;
    public String previewUrl;
    public String title;
    public String uri;

    public final long component1() {
        return this.id;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.author;
    }

    public final String component4() {
        return this.uri;
    }

    public final int component5() {
        return this.duration;
    }

    public final String component6() {
        return this.previewUrl;
    }

    public final CoverUrl component7() {
        return this.coverUrl;
    }

    public final MusicItem copy(long j, String title, String author, String uri, int i, String str, CoverUrl coverUrl) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(uri, "uri");
        return new MusicItem(j, title, author, uri, i, str, coverUrl);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicItem)) {
            return false;
        }
        MusicItem musicItem = (MusicItem) obj;
        return this.id == musicItem.id && Intrinsics.areEqual(this.title, musicItem.title) && Intrinsics.areEqual(this.author, musicItem.author) && Intrinsics.areEqual(this.uri, musicItem.uri) && this.duration == musicItem.duration && Intrinsics.areEqual(this.previewUrl, musicItem.previewUrl) && Intrinsics.areEqual(this.coverUrl, musicItem.coverUrl);
    }

    public int hashCode() {
        long j = this.id;
        int iHashCode = ((((((((((int) (j ^ (j >>> 32))) * 31) + this.title.hashCode()) * 31) + this.author.hashCode()) * 31) + this.uri.hashCode()) * 31) + this.duration) * 31;
        String str = this.previewUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        CoverUrl coverUrl = this.coverUrl;
        return iHashCode2 + (coverUrl != null ? coverUrl.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicItem(id=");
        sb.append(this.id);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", author=");
        sb.append(this.author);
        sb.append(", uri=");
        sb.append(this.uri);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", previewUrl=");
        sb.append(this.previewUrl);
        sb.append(", coverUrl=");
        sb.append(this.coverUrl);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.id);
        dest.writeString(this.title);
        dest.writeString(this.author);
        dest.writeString(this.uri);
        dest.writeInt(this.duration);
        dest.writeString(this.previewUrl);
        CoverUrl coverUrl = this.coverUrl;
        if (coverUrl == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            coverUrl.writeToParcel(dest, i);
        }
    }

    public MusicItem() {
        this(0L, "", "", "", 0, "", null);
    }

    public MusicItem(long j, String title, String author, String uri, int i, String str, CoverUrl coverUrl) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(author, "author");
        Intrinsics.checkNotNullParameter(uri, "uri");
        this.id = j;
        this.title = title;
        this.author = author;
        this.uri = uri;
        this.duration = i;
        this.previewUrl = str;
        this.coverUrl = coverUrl;
    }
}
