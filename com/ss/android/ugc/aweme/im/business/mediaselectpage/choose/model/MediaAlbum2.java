package com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model;

import android.content.Context;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.abtest.ImAlbumRefactorExp;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.model.MediaAlbum2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class MediaAlbum2 implements Parcelable {
    public static final Parcelable.Creator<MediaAlbum2> CREATOR;
    public static final String h;
    public static final String i;
    public static final String j;
    public static final int k;
    public final int a;
    public String b;
    public Uri c;
    public long d;
    public String e;
    public long f;
    public int g;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public MediaAlbum2() {
        this.a = 0;
        this.g = -1;
    }

    public final boolean LIZIZ() {
        return Intrinsics.areEqual(h, this.b);
    }

    static {
        String str;
        if (ImAlbumRefactorExp.LIZ()) {
            str = "-147258369041";
        } else {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        h = str;
        i = "All";
        j = "-2147483648";
        k = 1;
        CREATOR = new Parcelable.Creator<MediaAlbum2>() { // from class: X.0M63
            @Override // android.os.Parcelable.Creator
            public final MediaAlbum2[] newArray(int i2) {
                return new MediaAlbum2[i2];
            }

            @Override // android.os.Parcelable.Creator
            public final MediaAlbum2 createFromParcel(Parcel source) {
                Intrinsics.checkNotNullParameter(source, "source");
                return new MediaAlbum2(source);
            }
        };
    }

    public final int hashCode() {
        int iHashCode;
        if (ImAlbumRefactorExp.LIZ()) {
            String str = this.e;
            int iHashCode2 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode * 31;
            String str2 = this.b;
            if (str2 != null) {
                iHashCode2 = str2.hashCode();
            }
            return i2 + iHashCode2;
        }
        return super.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.b);
        sb.append(", ");
        sb.append(this.c);
        sb.append(", ");
        sb.append(this.e);
        sb.append(", ");
        sb.append(this.f);
        sb.append(", ");
        sb.append(this.g);
        return StringBuilderCache.release(sb);
    }

    public MediaAlbum2(Parcel parcel) {
        this.a = 0;
        this.g = -1;
        this.a = parcel.readInt();
        this.b = parcel.readString();
        this.c = (Uri) parcel.readParcelable(Uri.class.getClassLoader());
        this.e = parcel.readString();
        this.f = parcel.readLong();
    }

    public final String LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZIZ()) {
            return context.getString(R.string.__res_0x7f113b2c);
        }
        if (Intrinsics.areEqual("-2", this.b)) {
            return context.getString(R.string.__res_0x7f113b2f);
        }
        return this.e;
    }

    public final boolean equals(Object obj) {
        if (ImAlbumRefactorExp.LIZ()) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MediaAlbum2)) {
                return false;
            }
            MediaAlbum2 mediaAlbum2 = (MediaAlbum2) obj;
            if (Intrinsics.areEqual(this.e, mediaAlbum2.e) && Intrinsics.areEqual(this.b, mediaAlbum2.b)) {
                return true;
            }
            return false;
        }
        return super.equals(obj);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i2) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeString(this.b);
        dest.writeParcelable(this.c, 0);
        dest.writeString(this.e);
        dest.writeLong(this.f);
    }

    public MediaAlbum2(int i2, String str, Uri uri, String str2, long j2) {
        this.a = 0;
        this.g = -1;
        this.a = i2;
        this.b = str;
        this.c = uri;
        this.e = str2;
        this.f = j2;
    }
}
