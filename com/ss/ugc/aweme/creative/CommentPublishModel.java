package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.CommentPublishModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public class CommentPublishModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<CommentPublishModel> CREATOR = new Parcelable.Creator<CommentPublishModel>() { // from class: X.0TGM
        @Override // android.os.Parcelable.Creator
        public final CommentPublishModel[] newArray(int i) {
            return new CommentPublishModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final CommentPublishModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            return new CommentPublishModel(string, string2, string3, numValueOf);
        }
    };

    @SerializedName("comment_item_id")
    public String commentItemId;

    @SerializedName("comment_item_user_id")
    public String commentItemUserId;

    @SerializedName("image_comment_id")
    public String imageCommentId;

    @SerializedName("image_comment_version")
    public Integer imageCommentVersion;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.imageCommentId);
        dest.writeString(this.commentItemId);
        dest.writeString(this.commentItemUserId);
        Integer num = this.imageCommentVersion;
        if (num == null) {
            iIntValue = 0;
        } else {
            dest.writeInt(1);
            iIntValue = num.intValue();
        }
        dest.writeInt(iIntValue);
    }

    public final String getCommentItemId() {
        return this.commentItemId;
    }

    public final String getCommentItemUserId() {
        return this.commentItemUserId;
    }

    public final String getImageCommentId() {
        return this.imageCommentId;
    }

    public final Integer getImageCommentVersion() {
        return this.imageCommentVersion;
    }

    public CommentPublishModel() {
        this(null, null, null, null);
    }

    public final void setCommentItemId(String str) {
        this.commentItemId = str;
    }

    public final void setCommentItemUserId(String str) {
        this.commentItemUserId = str;
    }

    public final void setImageCommentId(String str) {
        this.imageCommentId = str;
    }

    public final void setImageCommentVersion(Integer num) {
        this.imageCommentVersion = num;
    }

    public CommentPublishModel(String str, String str2, String str3, Integer num) {
        this.imageCommentId = str;
        this.commentItemId = str2;
        this.commentItemUserId = str3;
        this.imageCommentVersion = num;
    }
}
