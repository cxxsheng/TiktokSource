package com.ss.android.ugc.aweme.music.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes22.dex */
public class MatchedPGCSoundInfo implements Serializable, Parcelable {

    @SerializedName("author")
    public String author;

    @SerializedName("cover_medium")
    public UrlModel coverMedium;

    @SerializedName("id")
    public long id;

    @SerializedName("mixed_author")
    public String mixedAuthor;

    @SerializedName("mixed_title")
    public String mixedTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;
    public static final Parcelable.Creator<MatchedPGCSoundInfo> CREATOR = new C445510HSg(MatchedPGCSoundInfo.class);
    public static final ProtoAdapter<MatchedPGCSoundInfo> ADAPTER = new ProtobufMatchedPGCSoundStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.id);
        parcel.writeString(this.author);
        parcel.writeString(this.title);
        parcel.writeString(this.mixedTitle);
        parcel.writeString(this.mixedAuthor);
        parcel.writeParcelable(this.coverMedium, i);
    }

    public MatchedPGCSoundInfo() {
    }

    public String getAuthor() {
        return this.author;
    }

    public UrlModel getCoverMedium() {
        return this.coverMedium;
    }

    public String getMixedAuthor() {
        return this.mixedAuthor;
    }

    public String getMixedTitle() {
        return this.mixedTitle;
    }

    public String getTitle() {
        return this.title;
    }

    public String getId() {
        long j = this.id;
        if (j == 0) {
            return "";
        }
        return String.valueOf(j);
    }

    public String getShowInfo() {
        if (TextUtils.isEmpty(this.title) && TextUtils.isEmpty(this.author)) {
            return "";
        }
        if (TextUtils.isEmpty(this.title)) {
            return this.author;
        }
        if (TextUtils.isEmpty(this.author)) {
            return this.title;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.title);
        sb.append(" - ");
        sb.append(this.author);
        return StringBuilderCache.release(sb);
    }

    public MatchedPGCSoundInfo(Parcel parcel) {
        this.id = parcel.readLong();
        this.author = parcel.readString();
        this.title = parcel.readString();
        this.mixedTitle = parcel.readString();
        this.mixedAuthor = parcel.readString();
        this.coverMedium = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }
}
