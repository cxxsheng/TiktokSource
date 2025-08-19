package com.ss.android.ugc.aweme.profile.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import java.io.Serializable;

/* loaded from: classes33.dex */
public class StoryBlockInfo implements Serializable, Parcelable {

    @SerializedName("life_story_block")
    public boolean isBlock;

    @SerializedName("life_story_blocked")
    public boolean isBlocked;
    public static final Parcelable.Creator<StoryBlockInfo> CREATOR = new C445510HSg(StoryBlockInfo.class);
    public static final ProtoAdapter<StoryBlockInfo> ADAPTER = new ProtobufLifeStoryBlockStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeByte(this.isBlock ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isBlocked ? (byte) 1 : (byte) 0);
    }

    public StoryBlockInfo() {
    }

    public boolean isBlock() {
        return this.isBlock;
    }

    public boolean isBlocked() {
        return this.isBlocked;
    }

    public void setBlock(boolean z) {
        this.isBlock = z;
    }

    public void setBlocked(boolean z) {
        this.isBlocked = z;
    }

    public StoryBlockInfo(Parcel parcel) {
        boolean z;
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isBlock = z;
        this.isBlocked = parcel.readByte() != 0;
    }
}
