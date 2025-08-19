package com.im.platform.aweme.moment.wrapper;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class NotesInfoStub implements Serializable, Parcelable {
    public static final Parcelable.Creator<NotesInfoStub> CREATOR = new C445510HSg(NotesInfoStub.class);

    @SerializedName("create_time")
    public final Long createTime;

    @SerializedName("duration")
    public final Double duration;
    public final String fakeId;

    @SerializedName("has_digged")
    public boolean hasDigg;

    @SerializedName("item_id")
    public final String itemId;

    @SerializedName("notes_type")
    public final Integer notesType;
    public final String publishId;
    public final Integer scope;

    @SerializedName("text")
    public final String text;

    @SerializedName("text_ttl")
    public final Long textTtl;

    @SerializedName("texts")
    public List<String> texts;

    public final NotesInfoStub copy(String str, String str2, boolean z, Long l, Long l2, Integer num, Double d, List<String> list, String str3, Integer num2, String str4) {
        return new NotesInfoStub(str, str2, z, l, l2, num, d, list, str3, num2, str4);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NotesInfoStub)) {
            return false;
        }
        NotesInfoStub notesInfoStub = (NotesInfoStub) obj;
        return Intrinsics.areEqual(this.itemId, notesInfoStub.itemId) && Intrinsics.areEqual(this.text, notesInfoStub.text) && this.hasDigg == notesInfoStub.hasDigg && Intrinsics.areEqual(this.createTime, notesInfoStub.createTime) && Intrinsics.areEqual(this.textTtl, notesInfoStub.textTtl) && Intrinsics.areEqual(this.notesType, notesInfoStub.notesType) && Intrinsics.areEqual((Object) this.duration, (Object) notesInfoStub.duration) && Intrinsics.areEqual(this.texts, notesInfoStub.texts) && Intrinsics.areEqual(this.fakeId, notesInfoStub.fakeId) && Intrinsics.areEqual(this.scope, notesInfoStub.scope) && Intrinsics.areEqual(this.publishId, notesInfoStub.publishId);
    }

    public int hashCode() {
        String str = this.itemId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.hasDigg ? 1231 : 1237)) * 31;
        Long l = this.createTime;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.textTtl;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.notesType;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Double d = this.duration;
        int iHashCode6 = (iHashCode5 + (d == null ? 0 : d.hashCode())) * 31;
        List<String> list = this.texts;
        int iHashCode7 = (iHashCode6 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.fakeId;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.scope;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str4 = this.publishId;
        return iHashCode9 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "NotesInfoStub(itemId=" + this.itemId + ", text=" + this.text + ", hasDigg=" + this.hasDigg + ", createTime=" + this.createTime + ", textTtl=" + this.textTtl + ", notesType=" + this.notesType + ", duration=" + this.duration + ", texts=" + this.texts + ", fakeId=" + this.fakeId + ", scope=" + this.scope + ", publishId=" + this.publishId + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.itemId);
        parcel.writeString(this.text);
        parcel.writeByte(this.hasDigg ? (byte) 1 : (byte) 0);
        if (this.createTime == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.createTime.longValue());
        }
        if (this.textTtl == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.textTtl.longValue());
        }
        if (this.notesType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.notesType.intValue());
        }
        if (this.duration == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.duration.doubleValue());
        }
        parcel.writeStringList(this.texts);
        parcel.writeString(this.fakeId);
        if (this.scope == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.scope.intValue());
        }
        parcel.writeString(this.publishId);
    }

    public final Long getCreateTime() {
        return this.createTime;
    }

    public final Double getDuration() {
        return this.duration;
    }

    public final String getFakeId() {
        return this.fakeId;
    }

    public final boolean getHasDigg() {
        return this.hasDigg;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final Integer getNotesType() {
        return this.notesType;
    }

    public final String getPublishId() {
        return this.publishId;
    }

    public final Integer getScope() {
        return this.scope;
    }

    public final String getText() {
        return this.text;
    }

    public final Long getTextTtl() {
        return this.textTtl;
    }

    public final List<String> getTexts() {
        return this.texts;
    }

    public NotesInfoStub() {
        this(null, null, false, null, null, null, null, null, null, null, null);
    }

    public final boolean hasItem() {
        String str = this.itemId;
        if (str != null && str.length() > 0) {
            return true;
        }
        String str2 = this.fakeId;
        if (str2 != null && str2.length() > 0) {
            return true;
        }
        return false;
    }

    public final void setHasDigg(boolean z) {
        this.hasDigg = z;
    }

    public final void setTexts(List<String> list) {
        this.texts = list;
    }

    public NotesInfoStub(Parcel parcel) {
        boolean z;
        this(null, null, false, null, null, null, null, null, null, null, null);
        this.itemId = parcel.readString();
        this.text = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasDigg = z;
        if (parcel.readByte() == 0) {
            this.createTime = null;
        } else {
            this.createTime = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.textTtl = null;
        } else {
            this.textTtl = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.notesType = null;
        } else {
            this.notesType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.duration = null;
        } else {
            this.duration = Double.valueOf(parcel.readDouble());
        }
        this.texts = parcel.createStringArrayList();
        this.fakeId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.scope = null;
        } else {
            this.scope = Integer.valueOf(parcel.readInt());
        }
        this.publishId = parcel.readString();
    }

    public NotesInfoStub(String str, String str2, boolean z, Long l, Long l2, Integer num, Double d, List<String> list, String str3, Integer num2, String str4) {
        this.itemId = str;
        this.text = str2;
        this.hasDigg = z;
        this.createTime = l;
        this.textTtl = l2;
        this.notesType = num;
        this.duration = d;
        this.texts = list;
        this.fakeId = str3;
        this.scope = num2;
        this.publishId = str4;
    }
}
