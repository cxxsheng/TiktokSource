package com.ss.android.ugc.aweme.shortvideo.reaction;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.shortvideo.reaction.ReactionParams;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes11.dex */
public class ReactionParams implements Serializable, Parcelable {
    public static final Parcelable.Creator<ReactionParams> CREATOR = new Parcelable.Creator<ReactionParams>() { // from class: X.0TGp
        @Override // android.os.Parcelable.Creator
        public final ReactionParams[] newArray(int i) {
            return new ReactionParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ReactionParams createFromParcel(Parcel parcel) {
            return new ReactionParams(parcel);
        }
    };

    @SerializedName("non_reacted_video")
    public boolean nonReacted;

    @SerializedName("reaction_from_id")
    public String reactionFromId;

    @SerializedName("reaction_origin_id")
    public String reactionOriginId;

    @SerializedName("reaction_view_id")
    public String reactionViewId;

    @SerializedName("video_height")
    public int videoHeight;

    @SerializedName("video_path")
    public String videoPath;

    @SerializedName("video_width")
    public int videoWidth;

    @SerializedName("wav_path")
    public String wavPath;

    @SerializedName("react_shape_list")
    public List<CopiedReactionWindowInfo> windowInfoList;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public ReactionParams() {
        this.windowInfoList = new ArrayList();
    }

    public boolean removeReactionWindowInfo() {
        if (this.windowInfoList.size() > 0) {
            List<CopiedReactionWindowInfo> list = this.windowInfoList;
            list.remove(list.size() - 1);
            return true;
        }
        return false;
    }

    public void addReactionWindowInfo(CopiedReactionWindowInfo copiedReactionWindowInfo) {
        this.windowInfoList.add(copiedReactionWindowInfo);
    }

    public ReactionParams(Parcel parcel) {
        boolean z;
        this.windowInfoList = new ArrayList();
        this.videoPath = parcel.readString();
        this.wavPath = parcel.readString();
        this.videoWidth = parcel.readInt();
        this.videoHeight = parcel.readInt();
        this.reactionViewId = parcel.readString();
        this.reactionOriginId = parcel.readString();
        this.reactionFromId = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.nonReacted = z;
        this.windowInfoList = parcel.createTypedArrayList(CopiedReactionWindowInfo.CREATOR);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.videoPath);
        parcel.writeString(this.wavPath);
        parcel.writeInt(this.videoWidth);
        parcel.writeInt(this.videoHeight);
        parcel.writeString(this.reactionViewId);
        parcel.writeString(this.reactionOriginId);
        parcel.writeString(this.reactionFromId);
        parcel.writeByte(this.nonReacted ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.windowInfoList);
    }
}
