package com.ss.android.ugc.aweme.comment.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes5.dex */
public final class CreateAwemeTextExtra implements Serializable, Parcelable {
    public static final Parcelable.Creator<CreateAwemeTextExtra> CREATOR = new C445510HSg(CreateAwemeTextExtra.class);

    @SerializedName("end")
    public Integer end;

    @SerializedName("hashtag_id")
    public Long hashTagId;

    @SerializedName("start")
    public Integer start;

    @SerializedName("type")
    public Integer type;

    @SerializedName("uid")
    public Long uid;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
        if (this.start == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.start.intValue());
        }
        if (this.end == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.end.intValue());
        }
        if (this.uid == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.uid.longValue());
        }
        if (this.hashTagId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.hashTagId.longValue());
        }
    }

    public CreateAwemeTextExtra() {
    }

    public final Integer getEnd() {
        return this.end;
    }

    public final Long getHashTagId() {
        return this.hashTagId;
    }

    public final Integer getStart() {
        return this.start;
    }

    public final Integer getType() {
        return this.type;
    }

    public final Long getUid() {
        return this.uid;
    }

    public final void setEnd(Integer num) {
        this.end = num;
    }

    public final void setHashTagId(Long l) {
        this.hashTagId = l;
    }

    public final void setStart(Integer num) {
        this.start = num;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUid(Long l) {
        this.uid = l;
    }

    public CreateAwemeTextExtra(Parcel parcel) {
        if (parcel.readByte() == 0) {
            this.type = null;
        } else {
            this.type = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.start = null;
        } else {
            this.start = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.end = null;
        } else {
            this.end = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.uid = null;
        } else {
            this.uid = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.hashTagId = null;
        } else {
            this.hashTagId = Long.valueOf(parcel.readLong());
        }
    }
}
