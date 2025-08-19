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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class JumpConfirmParam extends Message<JumpConfirmParam, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("check_box_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String checkBoxTitle;

    @SerializedName("enable_replay_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long enableReplayCount;

    @SerializedName("ground_picture")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 9)
    public UrlModel groundPicture;

    @SerializedName("jump_button_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String jumpButtonTitle;

    @SerializedName("show_frequent_day")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public long showFrequentDay;

    @SerializedName("stay_button_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String stayButtonTitle;

    @SerializedName("sub_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String title;

    @SerializedName("video_picture")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 8)
    public UrlModel videoPicture;
    public static final Parcelable.Creator<JumpConfirmParam> CREATOR = new C445510HSg(JumpConfirmParam.class);
    public static final ProtoAdapter<JumpConfirmParam> ADAPTER = new ProtoAdapter_JumpConfirmParam();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.checkBoxTitle);
        parcel.writeString(this.stayButtonTitle);
        parcel.writeString(this.jumpButtonTitle);
        parcel.writeLong(this.enableReplayCount);
        parcel.writeLong(this.showFrequentDay);
        parcel.writeParcelable(this.videoPicture, i);
        parcel.writeParcelable(this.groundPicture, i);
    }

    public static final class ProtoAdapter_JumpConfirmParam extends ProtoAdapter<JumpConfirmParam> {
        public ProtoAdapter_JumpConfirmParam() {
            super(FieldEncoding.LENGTH_DELIMITED, JumpConfirmParam.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(JumpConfirmParam jumpConfirmParam) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, jumpConfirmParam.title) + protoAdapter.encodedSizeWithTag(2, jumpConfirmParam.subTitle) + protoAdapter.encodedSizeWithTag(3, jumpConfirmParam.checkBoxTitle) + protoAdapter.encodedSizeWithTag(4, jumpConfirmParam.stayButtonTitle) + protoAdapter.encodedSizeWithTag(5, jumpConfirmParam.jumpButtonTitle);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(6, Long.valueOf(jumpConfirmParam.enableReplayCount)) + protoAdapter2.encodedSizeWithTag(7, Long.valueOf(jumpConfirmParam.showFrequentDay));
            ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(8, jumpConfirmParam.videoPicture) + protoAdapter3.encodedSizeWithTag(9, jumpConfirmParam.groundPicture) + jumpConfirmParam.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public JumpConfirmParam decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.sub_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.check_box_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.stay_button_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.jump_button_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.enable_replay_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.show_frequent_day(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.video_picture(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.ground_picture(UrlModel.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, JumpConfirmParam jumpConfirmParam) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, jumpConfirmParam.title);
            protoAdapter.encodeWithTag(protoWriter, 2, jumpConfirmParam.subTitle);
            protoAdapter.encodeWithTag(protoWriter, 3, jumpConfirmParam.checkBoxTitle);
            protoAdapter.encodeWithTag(protoWriter, 4, jumpConfirmParam.stayButtonTitle);
            protoAdapter.encodeWithTag(protoWriter, 5, jumpConfirmParam.jumpButtonTitle);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 6, Long.valueOf(jumpConfirmParam.enableReplayCount));
            protoAdapter2.encodeWithTag(protoWriter, 7, Long.valueOf(jumpConfirmParam.showFrequentDay));
            ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
            protoAdapter3.encodeWithTag(protoWriter, 8, jumpConfirmParam.videoPicture);
            protoAdapter3.encodeWithTag(protoWriter, 9, jumpConfirmParam.groundPicture);
            protoWriter.writeBytes(jumpConfirmParam.unknownFields());
        }
    }

    public JumpConfirmParam() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<JumpConfirmParam, Builder> {
        public String check_box_title;
        public long enable_replay_count;
        public UrlModel ground_picture;
        public String jump_button_title;
        public long show_frequent_day;
        public String stay_button_title;
        public String sub_title;
        public String title;
        public UrlModel video_picture;

        @Override // com.squareup.wire.Message.Builder
        public JumpConfirmParam build() {
            return new JumpConfirmParam(this.title, this.sub_title, this.check_box_title, this.stay_button_title, this.jump_button_title, Long.valueOf(this.enable_replay_count), Long.valueOf(this.show_frequent_day), this.video_picture, this.ground_picture, buildUnknownFields());
        }

        public Builder check_box_title(String str) {
            this.check_box_title = str;
            return this;
        }

        public Builder ground_picture(UrlModel urlModel) {
            this.ground_picture = urlModel;
            return this;
        }

        public Builder jump_button_title(String str) {
            this.jump_button_title = str;
            return this;
        }

        public Builder stay_button_title(String str) {
            this.stay_button_title = str;
            return this;
        }

        public Builder sub_title(String str) {
            this.sub_title = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder video_picture(UrlModel urlModel) {
            this.video_picture = urlModel;
            return this;
        }

        public Builder enable_replay_count(Long l) {
            if (l == null) {
                return this;
            }
            this.enable_replay_count = l.longValue();
            return this;
        }

        public Builder show_frequent_day(Long l) {
            if (l == null) {
                return this;
            }
            this.show_frequent_day = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.sub_title = this.subTitle;
        builder.check_box_title = this.checkBoxTitle;
        builder.stay_button_title = this.stayButtonTitle;
        builder.jump_button_title = this.jumpButtonTitle;
        builder.enable_replay_count = this.enableReplayCount;
        builder.show_frequent_day = this.showFrequentDay;
        builder.video_picture = this.videoPicture;
        builder.ground_picture = this.groundPicture;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, this.subTitle, this.checkBoxTitle, this.stayButtonTitle, this.jumpButtonTitle, Long.valueOf(this.enableReplayCount), Long.valueOf(this.showFrequentDay), this.videoPicture, this.groundPicture);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.subTitle != null) {
            sb.append(", sub_title=");
            sb.append(this.subTitle);
        }
        if (this.checkBoxTitle != null) {
            sb.append(", check_box_title=");
            sb.append(this.checkBoxTitle);
        }
        if (this.stayButtonTitle != null) {
            sb.append(", stay_button_title=");
            sb.append(this.stayButtonTitle);
        }
        if (this.jumpButtonTitle != null) {
            sb.append(", jump_button_title=");
            sb.append(this.jumpButtonTitle);
        }
        sb.append(", enable_replay_count=");
        sb.append(this.enableReplayCount);
        sb.append(", show_frequent_day=");
        sb.append(this.showFrequentDay);
        if (this.videoPicture != null) {
            sb.append(", video_picture=");
            sb.append(this.videoPicture);
        }
        if (this.groundPicture != null) {
            sb.append(", ground_picture=");
            sb.append(this.groundPicture);
        }
        sb.replace(0, 2, "JumpConfirmParam{");
        sb.append('}');
        return sb.toString();
    }

    public JumpConfirmParam(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.subTitle = parcel.readString();
        this.checkBoxTitle = parcel.readString();
        this.stayButtonTitle = parcel.readString();
        this.jumpButtonTitle = parcel.readString();
        this.enableReplayCount = parcel.readLong();
        this.showFrequentDay = parcel.readLong();
        this.videoPicture = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.groundPicture = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof JumpConfirmParam)) {
            return false;
        }
        JumpConfirmParam jumpConfirmParam = (JumpConfirmParam) obj;
        if (unknownFields().equals(jumpConfirmParam.unknownFields()) && Internal.equals(this.title, jumpConfirmParam.title) && Internal.equals(this.subTitle, jumpConfirmParam.subTitle) && Internal.equals(this.checkBoxTitle, jumpConfirmParam.checkBoxTitle) && Internal.equals(this.stayButtonTitle, jumpConfirmParam.stayButtonTitle) && Internal.equals(this.jumpButtonTitle, jumpConfirmParam.jumpButtonTitle) && Internal.equals(Long.valueOf(this.enableReplayCount), Long.valueOf(jumpConfirmParam.enableReplayCount)) && Internal.equals(Long.valueOf(this.showFrequentDay), Long.valueOf(jumpConfirmParam.showFrequentDay)) && Internal.equals(this.videoPicture, jumpConfirmParam.videoPicture) && Internal.equals(this.groundPicture, jumpConfirmParam.groundPicture)) {
            return true;
        }
        return false;
    }

    public JumpConfirmParam(String str, String str2, String str3, String str4, String str5, Long l, Long l2, UrlModel urlModel, UrlModel urlModel2) {
        this(str, str2, str3, str4, str5, l, l2, urlModel, urlModel2, ByteString.EMPTY);
    }

    public JumpConfirmParam(String str, String str2, String str3, String str4, String str5, Long l, Long l2, UrlModel urlModel, UrlModel urlModel2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.subTitle = str2;
        this.checkBoxTitle = str3;
        this.stayButtonTitle = str4;
        this.jumpButtonTitle = str5;
        this.enableReplayCount = l.longValue();
        this.showFrequentDay = l2.longValue();
        this.videoPicture = urlModel;
        this.groundPicture = urlModel2;
    }
}
