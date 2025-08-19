package com.ss.ugc.aweme.creative;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.ugc.aweme.creative.TextExtraModel;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public class TextExtraModel implements Parcelable, Serializable {
    public static final Parcelable.Creator<TextExtraModel> CREATOR = new Parcelable.Creator<TextExtraModel>() { // from class: X.0FoT
        @Override // android.os.Parcelable.Creator
        public final TextExtraModel[] newArray(int i) {
            return new TextExtraModel[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TextExtraModel createFromParcel(Parcel parcel) {
            Integer numValueOf;
            Integer numValueOf2;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            Integer numValueOf3 = null;
            if (parcel.readInt() == 0) {
                numValueOf = null;
            } else {
                numValueOf = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                numValueOf2 = null;
            } else {
                numValueOf2 = Integer.valueOf(parcel.readInt());
            }
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() != 0) {
                numValueOf3 = Integer.valueOf(parcel.readInt());
            }
            return new TextExtraModel(numValueOf, numValueOf2, string, string2, string3, numValueOf3);
        }
    };

    @SerializedName("end")
    public Integer end;

    @SerializedName("nick_name")
    public String nickName;

    @SerializedName("sec_user_id")
    public String secUserId;

    @SerializedName("start")
    public Integer start;

    @SerializedName("type")
    public Integer type;

    @SerializedName("user_id")
    public String userId;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.start;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.end;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeString(this.userId);
        dest.writeString(this.secUserId);
        dest.writeString(this.nickName);
        Integer num3 = this.type;
        if (num3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num3.intValue());
        }
    }

    public final Integer getEnd() {
        return this.end;
    }

    public final String getNickName() {
        return this.nickName;
    }

    public final String getSecUserId() {
        return this.secUserId;
    }

    public final Integer getStart() {
        return this.start;
    }

    public final Integer getType() {
        return this.type;
    }

    public final String getUserId() {
        return this.userId;
    }

    public TextExtraModel() {
        this(null, null, null, null, null, null);
    }

    public final void setEnd(Integer num) {
        this.end = num;
    }

    public final void setNickName(String str) {
        this.nickName = str;
    }

    public final void setSecUserId(String str) {
        this.secUserId = str;
    }

    public final void setStart(Integer num) {
        this.start = num;
    }

    public final void setType(Integer num) {
        this.type = num;
    }

    public final void setUserId(String str) {
        this.userId = str;
    }

    public TextExtraModel(Integer num, Integer num2, String str, String str2, String str3, Integer num3) {
        this.start = num;
        this.end = num2;
        this.userId = str;
        this.secUserId = str2;
        this.nickName = str3;
        this.type = num3;
    }
}
