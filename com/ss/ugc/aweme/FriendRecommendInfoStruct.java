package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class FriendRecommendInfoStruct extends Message<FriendRecommendInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("disable_friend_recommend_guide_label")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 10)
    public boolean disableFriendRecommendGuideLabel;

    @SerializedName("force_friend_recommend_guide_label")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public boolean forceFriendRecommendGuideLabel;

    @SerializedName("friend_recommend_source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int friendRecommendSource;

    @SerializedName("from_app")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long fromApp;

    @SerializedName("is_friend_recommend")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String isFriendRecommend;

    @SerializedName("label_user_list")
    @WireField(adapter = "com.ss.ugc.aweme.FriendRecommendLabelUserStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 8)
    public List<FriendRecommendLabelUserStruct> labelUserList;

    @SerializedName("primary_label_user")
    @WireField(adapter = "com.ss.ugc.aweme.FriendRecommendLabelUserStruct#ADAPTER", tag = 7)
    public FriendRecommendLabelUserStruct primaryLabelUser;

    @SerializedName("recommend_predict_rate")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public double recommendPredictRate;

    @SerializedName("recommend_predict_score")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 1)
    public double recommendPredictScore;

    @SerializedName("recommend_user_app_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String recommendUserAppList;
    public static final Parcelable.Creator<FriendRecommendInfoStruct> CREATOR = new C445510HSg(FriendRecommendInfoStruct.class);
    public static final ProtoAdapter<FriendRecommendInfoStruct> ADAPTER = new ProtoAdapter_FriendRecommendInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeDouble(this.recommendPredictScore);
        parcel.writeDouble(this.recommendPredictRate);
        parcel.writeString(this.isFriendRecommend);
        parcel.writeLong(this.fromApp);
        parcel.writeString(this.recommendUserAppList);
        parcel.writeInt(this.friendRecommendSource);
        parcel.writeParcelable(this.primaryLabelUser, i);
        parcel.writeTypedList(this.labelUserList);
        parcel.writeByte(this.forceFriendRecommendGuideLabel ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableFriendRecommendGuideLabel ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_FriendRecommendInfoStruct extends ProtoAdapter<FriendRecommendInfoStruct> {
        public ProtoAdapter_FriendRecommendInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, FriendRecommendInfoStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FriendRecommendInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.recommend_predict_score(ProtoAdapter.DOUBLE.decode(protoReader));
                            break;
                        case 2:
                            builder.recommend_predict_rate(ProtoAdapter.DOUBLE.decode(protoReader));
                            break;
                        case 3:
                            builder.is_friend_recommend(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.from_app(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.recommend_user_app_list(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.friend_recommend_source(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.primary_label_user(FriendRecommendLabelUserStruct.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.label_user_list.add(FriendRecommendLabelUserStruct.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.force_friend_recommend_guide_label(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 10:
                            builder.disable_friend_recommend_guide_label(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FriendRecommendInfoStruct friendRecommendInfoStruct) {
            ProtoAdapter<Double> protoAdapter = ProtoAdapter.DOUBLE;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Double.valueOf(friendRecommendInfoStruct.recommendPredictScore)) + protoAdapter.encodedSizeWithTag(2, Double.valueOf(friendRecommendInfoStruct.recommendPredictRate));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, friendRecommendInfoStruct.isFriendRecommend) + ProtoAdapter.INT64.encodedSizeWithTag(4, Long.valueOf(friendRecommendInfoStruct.fromApp)) + protoAdapter2.encodedSizeWithTag(5, friendRecommendInfoStruct.recommendUserAppList) + ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(friendRecommendInfoStruct.friendRecommendSource));
            ProtoAdapter<FriendRecommendLabelUserStruct> protoAdapter3 = FriendRecommendLabelUserStruct.ADAPTER;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(7, friendRecommendInfoStruct.primaryLabelUser) + protoAdapter3.asRepeated().encodedSizeWithTag(8, friendRecommendInfoStruct.labelUserList);
            ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(9, Boolean.valueOf(friendRecommendInfoStruct.forceFriendRecommendGuideLabel)) + protoAdapter4.encodedSizeWithTag(10, Boolean.valueOf(friendRecommendInfoStruct.disableFriendRecommendGuideLabel)) + friendRecommendInfoStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FriendRecommendInfoStruct friendRecommendInfoStruct) {
            ProtoAdapter<Double> protoAdapter = ProtoAdapter.DOUBLE;
            protoAdapter.encodeWithTag(protoWriter, 1, Double.valueOf(friendRecommendInfoStruct.recommendPredictScore));
            protoAdapter.encodeWithTag(protoWriter, 2, Double.valueOf(friendRecommendInfoStruct.recommendPredictRate));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, friendRecommendInfoStruct.isFriendRecommend);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, Long.valueOf(friendRecommendInfoStruct.fromApp));
            protoAdapter2.encodeWithTag(protoWriter, 5, friendRecommendInfoStruct.recommendUserAppList);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(friendRecommendInfoStruct.friendRecommendSource));
            ProtoAdapter<FriendRecommendLabelUserStruct> protoAdapter3 = FriendRecommendLabelUserStruct.ADAPTER;
            protoAdapter3.encodeWithTag(protoWriter, 7, friendRecommendInfoStruct.primaryLabelUser);
            protoAdapter3.asRepeated().encodeWithTag(protoWriter, 8, friendRecommendInfoStruct.labelUserList);
            ProtoAdapter<Boolean> protoAdapter4 = ProtoAdapter.BOOL;
            protoAdapter4.encodeWithTag(protoWriter, 9, Boolean.valueOf(friendRecommendInfoStruct.forceFriendRecommendGuideLabel));
            protoAdapter4.encodeWithTag(protoWriter, 10, Boolean.valueOf(friendRecommendInfoStruct.disableFriendRecommendGuideLabel));
            protoWriter.writeBytes(friendRecommendInfoStruct.unknownFields());
        }
    }

    public FriendRecommendInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FriendRecommendInfoStruct, Builder> {
        public boolean disable_friend_recommend_guide_label;
        public boolean force_friend_recommend_guide_label;
        public int friend_recommend_source;
        public long from_app;
        public String is_friend_recommend;
        public List<FriendRecommendLabelUserStruct> label_user_list = Internal.newMutableList();
        public FriendRecommendLabelUserStruct primary_label_user;
        public double recommend_predict_rate;
        public double recommend_predict_score;
        public String recommend_user_app_list;

        @Override // com.squareup.wire.Message.Builder
        public FriendRecommendInfoStruct build() {
            return new FriendRecommendInfoStruct(Double.valueOf(this.recommend_predict_score), Double.valueOf(this.recommend_predict_rate), this.is_friend_recommend, Long.valueOf(this.from_app), this.recommend_user_app_list, Integer.valueOf(this.friend_recommend_source), this.primary_label_user, this.label_user_list, Boolean.valueOf(this.force_friend_recommend_guide_label), Boolean.valueOf(this.disable_friend_recommend_guide_label), buildUnknownFields());
        }

        public Builder is_friend_recommend(String str) {
            this.is_friend_recommend = str;
            return this;
        }

        public Builder primary_label_user(FriendRecommendLabelUserStruct friendRecommendLabelUserStruct) {
            this.primary_label_user = friendRecommendLabelUserStruct;
            return this;
        }

        public Builder recommend_user_app_list(String str) {
            this.recommend_user_app_list = str;
            return this;
        }

        public Builder label_user_list(List<FriendRecommendLabelUserStruct> list) {
            Internal.checkElementsNotNull(list);
            this.label_user_list = list;
            return this;
        }

        public Builder disable_friend_recommend_guide_label(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.disable_friend_recommend_guide_label = bool.booleanValue();
            return this;
        }

        public Builder force_friend_recommend_guide_label(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.force_friend_recommend_guide_label = bool.booleanValue();
            return this;
        }

        public Builder friend_recommend_source(Integer num) {
            if (num == null) {
                return this;
            }
            this.friend_recommend_source = num.intValue();
            return this;
        }

        public Builder from_app(Long l) {
            if (l == null) {
                return this;
            }
            this.from_app = l.longValue();
            return this;
        }

        public Builder recommend_predict_rate(Double d) {
            if (d == null) {
                return this;
            }
            this.recommend_predict_rate = d.doubleValue();
            return this;
        }

        public Builder recommend_predict_score(Double d) {
            if (d == null) {
                return this;
            }
            this.recommend_predict_score = d.doubleValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.recommend_predict_score = this.recommendPredictScore;
        builder.recommend_predict_rate = this.recommendPredictRate;
        builder.is_friend_recommend = this.isFriendRecommend;
        builder.from_app = this.fromApp;
        builder.recommend_user_app_list = this.recommendUserAppList;
        builder.friend_recommend_source = this.friendRecommendSource;
        builder.primary_label_user = this.primaryLabelUser;
        builder.label_user_list = Internal.copyOf("labelUserList", this.labelUserList);
        builder.force_friend_recommend_guide_label = this.forceFriendRecommendGuideLabel;
        builder.disable_friend_recommend_guide_label = this.disableFriendRecommendGuideLabel;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Double.valueOf(this.recommendPredictScore), Double.valueOf(this.recommendPredictRate), this.isFriendRecommend, Long.valueOf(this.fromApp), this.recommendUserAppList, Integer.valueOf(this.friendRecommendSource), this.primaryLabelUser, this.labelUserList, Boolean.valueOf(this.forceFriendRecommendGuideLabel), Boolean.valueOf(this.disableFriendRecommendGuideLabel));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", recommend_predict_score=");
        sb.append(this.recommendPredictScore);
        sb.append(", recommend_predict_rate=");
        sb.append(this.recommendPredictRate);
        if (this.isFriendRecommend != null) {
            sb.append(", is_friend_recommend=");
            sb.append(this.isFriendRecommend);
        }
        sb.append(", from_app=");
        sb.append(this.fromApp);
        if (this.recommendUserAppList != null) {
            sb.append(", recommend_user_app_list=");
            sb.append(this.recommendUserAppList);
        }
        sb.append(", friend_recommend_source=");
        sb.append(this.friendRecommendSource);
        if (this.primaryLabelUser != null) {
            sb.append(", primary_label_user=");
            sb.append(this.primaryLabelUser);
        }
        List<FriendRecommendLabelUserStruct> list = this.labelUserList;
        if (list != null && !list.isEmpty()) {
            sb.append(", label_user_list=");
            sb.append(this.labelUserList);
        }
        sb.append(", force_friend_recommend_guide_label=");
        sb.append(this.forceFriendRecommendGuideLabel);
        sb.append(", disable_friend_recommend_guide_label=");
        sb.append(this.disableFriendRecommendGuideLabel);
        sb.replace(0, 2, "FriendRecommendInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public FriendRecommendInfoStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.recommendPredictScore = parcel.readDouble();
        this.recommendPredictRate = parcel.readDouble();
        this.isFriendRecommend = parcel.readString();
        this.fromApp = parcel.readLong();
        this.recommendUserAppList = parcel.readString();
        this.friendRecommendSource = parcel.readInt();
        this.primaryLabelUser = (FriendRecommendLabelUserStruct) parcel.readParcelable(FriendRecommendLabelUserStruct.class.getClassLoader());
        this.labelUserList = parcel.createTypedArrayList(FriendRecommendLabelUserStruct.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.forceFriendRecommendGuideLabel = z;
        this.disableFriendRecommendGuideLabel = parcel.readByte() != 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FriendRecommendInfoStruct)) {
            return false;
        }
        FriendRecommendInfoStruct friendRecommendInfoStruct = (FriendRecommendInfoStruct) obj;
        if (unknownFields().equals(friendRecommendInfoStruct.unknownFields()) && Internal.equals(Double.valueOf(this.recommendPredictScore), Double.valueOf(friendRecommendInfoStruct.recommendPredictScore)) && Internal.equals(Double.valueOf(this.recommendPredictRate), Double.valueOf(friendRecommendInfoStruct.recommendPredictRate)) && Internal.equals(this.isFriendRecommend, friendRecommendInfoStruct.isFriendRecommend) && Internal.equals(Long.valueOf(this.fromApp), Long.valueOf(friendRecommendInfoStruct.fromApp)) && Internal.equals(this.recommendUserAppList, friendRecommendInfoStruct.recommendUserAppList) && Internal.equals(Integer.valueOf(this.friendRecommendSource), Integer.valueOf(friendRecommendInfoStruct.friendRecommendSource)) && Internal.equals(this.primaryLabelUser, friendRecommendInfoStruct.primaryLabelUser) && Internal.equals(this.labelUserList, friendRecommendInfoStruct.labelUserList) && Internal.equals(Boolean.valueOf(this.forceFriendRecommendGuideLabel), Boolean.valueOf(friendRecommendInfoStruct.forceFriendRecommendGuideLabel)) && Internal.equals(Boolean.valueOf(this.disableFriendRecommendGuideLabel), Boolean.valueOf(friendRecommendInfoStruct.disableFriendRecommendGuideLabel))) {
            return true;
        }
        return false;
    }

    public FriendRecommendInfoStruct(Double d, Double d2, String str, Long l, String str2, Integer num, FriendRecommendLabelUserStruct friendRecommendLabelUserStruct, List<FriendRecommendLabelUserStruct> list, Boolean bool, Boolean bool2) {
        this(d, d2, str, l, str2, num, friendRecommendLabelUserStruct, list, bool, bool2, ByteString.EMPTY);
    }

    public FriendRecommendInfoStruct(Double d, Double d2, String str, Long l, String str2, Integer num, FriendRecommendLabelUserStruct friendRecommendLabelUserStruct, List<FriendRecommendLabelUserStruct> list, Boolean bool, Boolean bool2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.recommendPredictScore = d.doubleValue();
        this.recommendPredictRate = d2.doubleValue();
        this.isFriendRecommend = str;
        this.fromApp = l.longValue();
        this.recommendUserAppList = str2;
        this.friendRecommendSource = num.intValue();
        this.primaryLabelUser = friendRecommendLabelUserStruct;
        this.labelUserList = Internal.immutableCopyOf("labelUserList", list);
        this.forceFriendRecommendGuideLabel = bool.booleanValue();
        this.disableFriendRecommendGuideLabel = bool2.booleanValue();
    }
}
