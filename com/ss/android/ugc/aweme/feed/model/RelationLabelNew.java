package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class RelationLabelNew implements Serializable, Parcelable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @JsonAdapter(StringJsonAdapterFactory.class)
    public RelationLabelExtra extra;

    @SerializedName("type")
    public Integer type;

    @SerializedName("user_list")
    public List<RelationLabelUser> userList;
    public static final Parcelable.Creator<RelationLabelNew> CREATOR = new C445510HSg(RelationLabelNew.class);
    public static final ProtoAdapter<RelationLabelNew> ADAPTER = new ProtobufRelationLabelStructV2Adapter();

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
        parcel.writeTypedList(this.userList);
        parcel.writeParcelable(this.extra, i);
    }

    public RelationLabelExtra getExtra() {
        return this.extra;
    }

    public Integer getType() {
        return this.type;
    }

    public List<RelationLabelUser> getUserList() {
        return this.userList;
    }

    public RelationLabelNew() {
        this.type = 0;
    }

    public void setExtra(RelationLabelExtra relationLabelExtra) {
        this.extra = relationLabelExtra;
    }

    public void setType(Integer num) {
        this.type = num;
    }

    public void setUserList(List<RelationLabelUser> list) {
        this.userList = list;
    }

    public RelationLabelNew(Parcel parcel) {
        Integer numValueOf;
        this.type = 0;
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.type = numValueOf;
        this.userList = parcel.createTypedArrayList(RelationLabelUser.CREATOR);
        this.extra = (RelationLabelExtra) parcel.readParcelable(RelationLabelExtra.class.getClassLoader());
    }
}
