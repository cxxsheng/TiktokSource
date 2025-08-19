package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes28.dex */
public class StoryIdStruct implements Serializable, Parcelable {

    @SerializedName("offset")
    public int offset;

    @SerializedName("pic_count")
    public Integer picCount;

    @SerializedName("id")
    public String storyId;
    public static final Parcelable.Creator<StoryIdStruct> CREATOR = new C445510HSg(StoryIdStruct.class);
    public static final ProtoAdapter<StoryIdStruct> ADAPTER = new ProtobufNewStoryIdStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.storyId);
        parcel.writeInt(this.offset);
        if (this.picCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.picCount.intValue());
        }
    }

    public StoryIdStruct() {
    }

    public int getOffset() {
        return this.offset;
    }

    public String getStoryId() {
        return this.storyId;
    }

    public void setOffset(int i) {
        this.offset = i;
    }

    public void setStoryId(String str) {
        this.storyId = str;
    }

    public StoryIdStruct(Parcel parcel) {
        Integer numValueOf;
        this.storyId = parcel.readString();
        this.offset = parcel.readInt();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.picCount = numValueOf;
    }
}
