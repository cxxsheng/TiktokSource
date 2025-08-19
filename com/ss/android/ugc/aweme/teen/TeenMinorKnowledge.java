package com.ss.android.ugc.aweme.teen;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class TeenMinorKnowledge implements Serializable, Parcelable {
    public static final Parcelable.Creator<TeenMinorKnowledge> CREATOR = new C445510HSg(TeenMinorKnowledge.class);

    /* renamed from: abstract, reason: not valid java name */
    @SerializedName("abstract")
    public String f72abstract;

    @SerializedName("head_image")
    public final UrlModel headImage;

    @SerializedName("is_new_wiki")
    public final boolean isNewWiki;

    @SerializedName("new_wiki_id")
    public Long newWikiId;

    @SerializedName("open_url")
    public final String openUrl;

    @SerializedName("point_id")
    public final Long pointId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    @SerializedName("wiki_id")
    public final Long wikiId;

    public final TeenMinorKnowledge copy(Long l, Long l2, String str, String str2, UrlModel urlModel, String str3, boolean z, Long l3) {
        return new TeenMinorKnowledge(l, l2, str, str2, urlModel, str3, z, l3);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TeenMinorKnowledge)) {
            return false;
        }
        TeenMinorKnowledge teenMinorKnowledge = (TeenMinorKnowledge) obj;
        return Intrinsics.areEqual(this.pointId, teenMinorKnowledge.pointId) && Intrinsics.areEqual(this.wikiId, teenMinorKnowledge.wikiId) && Intrinsics.areEqual(this.title, teenMinorKnowledge.title) && Intrinsics.areEqual(this.openUrl, teenMinorKnowledge.openUrl) && Intrinsics.areEqual(this.headImage, teenMinorKnowledge.headImage) && Intrinsics.areEqual(this.f72abstract, teenMinorKnowledge.f72abstract) && this.isNewWiki == teenMinorKnowledge.isNewWiki && Intrinsics.areEqual(this.newWikiId, teenMinorKnowledge.newWikiId);
    }

    public int hashCode() {
        Long l = this.pointId;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.wikiId;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.title;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.openUrl;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.headImage;
        int iHashCode5 = (iHashCode4 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str3 = this.f72abstract;
        int iHashCode6 = (((iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.isNewWiki ? 1231 : 1237)) * 31;
        Long l3 = this.newWikiId;
        return iHashCode6 + (l3 != null ? l3.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TeenMinorKnowledge(pointId=");
        sb.append(this.pointId);
        sb.append(", wikiId=");
        sb.append(this.wikiId);
        sb.append(", title=");
        sb.append(this.title);
        sb.append(", openUrl=");
        sb.append(this.openUrl);
        sb.append(", headImage=");
        sb.append(this.headImage);
        sb.append(", abstract=");
        sb.append(this.f72abstract);
        sb.append(", isNewWiki=");
        sb.append(this.isNewWiki);
        sb.append(", newWikiId=");
        sb.append(this.newWikiId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.pointId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.pointId.longValue());
        }
        if (this.wikiId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.wikiId.longValue());
        }
        parcel.writeString(this.title);
        parcel.writeString(this.openUrl);
        parcel.writeParcelable(this.headImage, i);
        parcel.writeString(this.f72abstract);
        parcel.writeByte(this.isNewWiki ? (byte) 1 : (byte) 0);
        if (this.newWikiId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.newWikiId.longValue());
        }
    }

    public final String getAbstract() {
        return this.f72abstract;
    }

    public final UrlModel getHeadImage() {
        return this.headImage;
    }

    public final Long getNewWikiId() {
        return this.newWikiId;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final Long getPointId() {
        return this.pointId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getWikiId() {
        return this.wikiId;
    }

    public final boolean isNewWiki() {
        return this.isNewWiki;
    }

    public TeenMinorKnowledge() {
        this(0L, 0L, "", "", null, "", false, 0L);
    }

    public final void setAbstract(String str) {
        this.f72abstract = str;
    }

    public final void setNewWikiId(Long l) {
        this.newWikiId = l;
    }

    public TeenMinorKnowledge(Parcel parcel) {
        boolean z;
        this(0L, 0L, "", "", null, "", false, 0L);
        if (parcel.readByte() == 0) {
            this.pointId = null;
        } else {
            this.pointId = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.wikiId = null;
        } else {
            this.wikiId = Long.valueOf(parcel.readLong());
        }
        this.title = parcel.readString();
        this.openUrl = parcel.readString();
        this.headImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.f72abstract = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isNewWiki = z;
        if (parcel.readByte() == 0) {
            this.newWikiId = null;
        } else {
            this.newWikiId = Long.valueOf(parcel.readLong());
        }
    }

    public TeenMinorKnowledge(Long l, Long l2, String str, String str2, UrlModel urlModel, String str3, boolean z, Long l3) {
        this.pointId = l;
        this.wikiId = l2;
        this.title = str;
        this.openUrl = str2;
        this.headImage = urlModel;
        this.f72abstract = str3;
        this.isNewWiki = z;
        this.newWikiId = l3;
    }
}
