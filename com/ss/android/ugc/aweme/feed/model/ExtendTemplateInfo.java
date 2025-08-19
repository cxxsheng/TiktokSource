package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class ExtendTemplateInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ExtendTemplateInfo> CREATOR = new C445510HSg(ExtendTemplateInfo.class);

    @SerializedName("extend_template_cover")
    public final String extendTemplateCover;

    @SerializedName("extend_template_id")
    public final String extendTemplateId;

    @SerializedName("extend_template_title")
    public final String extendTemplateTitle;

    @SerializedName("music_begin_time")
    public final Long musicBeginTime;

    @SerializedName("music_id")
    public final String musicId;

    public final ExtendTemplateInfo copy(String str, String str2, Long l, String str3, String str4) {
        return new ExtendTemplateInfo(str, str2, l, str3, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ExtendTemplateInfo)) {
            return false;
        }
        ExtendTemplateInfo extendTemplateInfo = (ExtendTemplateInfo) obj;
        return Intrinsics.areEqual(this.extendTemplateId, extendTemplateInfo.extendTemplateId) && Intrinsics.areEqual(this.musicId, extendTemplateInfo.musicId) && Intrinsics.areEqual(this.musicBeginTime, extendTemplateInfo.musicBeginTime) && Intrinsics.areEqual(this.extendTemplateTitle, extendTemplateInfo.extendTemplateTitle) && Intrinsics.areEqual(this.extendTemplateCover, extendTemplateInfo.extendTemplateCover);
    }

    public int hashCode() {
        String str = this.extendTemplateId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.musicId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.musicBeginTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.extendTemplateTitle;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.extendTemplateCover;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtendTemplateInfo(extendTemplateId=");
        sb.append(this.extendTemplateId);
        sb.append(", musicId=");
        sb.append(this.musicId);
        sb.append(", musicBeginTime=");
        sb.append(this.musicBeginTime);
        sb.append(", extendTemplateTitle=");
        sb.append(this.extendTemplateTitle);
        sb.append(", extendTemplateCover=");
        sb.append(this.extendTemplateCover);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.extendTemplateId);
        parcel.writeString(this.musicId);
        if (this.musicBeginTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.musicBeginTime.longValue());
        }
        parcel.writeString(this.extendTemplateTitle);
        parcel.writeString(this.extendTemplateCover);
    }

    public final String getExtendTemplateCover() {
        return this.extendTemplateCover;
    }

    public final String getExtendTemplateId() {
        return this.extendTemplateId;
    }

    public final String getExtendTemplateTitle() {
        return this.extendTemplateTitle;
    }

    public final Long getMusicBeginTime() {
        return this.musicBeginTime;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public ExtendTemplateInfo() {
        this(null, null, null, null, null);
    }

    public ExtendTemplateInfo(Parcel parcel) {
        Long lValueOf;
        this(null, null, null, null, null);
        this.extendTemplateId = parcel.readString();
        this.musicId = parcel.readString();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.musicBeginTime = lValueOf;
        this.extendTemplateTitle = parcel.readString();
        this.extendTemplateCover = parcel.readString();
    }

    public ExtendTemplateInfo(String str, String str2, Long l, String str3, String str4) {
        this.extendTemplateId = str;
        this.musicId = str2;
        this.musicBeginTime = l;
        this.extendTemplateTitle = str3;
        this.extendTemplateCover = str4;
    }
}
