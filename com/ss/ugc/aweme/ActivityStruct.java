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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ActivityStruct extends Message<ActivityStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("digg_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int diggCount;

    @SerializedName("music_cover_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel musicCoverUrl;

    @SerializedName("music_qrcode_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel musicQrcodeUrl;

    @SerializedName("use_music_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int useMusicCount;
    public static final Parcelable.Creator<ActivityStruct> CREATOR = new C445510HSg(ActivityStruct.class);
    public static final ProtoAdapter<ActivityStruct> ADAPTER = new ProtoAdapter_ActivityStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.useMusicCount);
        parcel.writeInt(this.diggCount);
        parcel.writeParcelable(this.musicCoverUrl, i);
        parcel.writeParcelable(this.musicQrcodeUrl, i);
    }

    public static final class ProtoAdapter_ActivityStruct extends ProtoAdapter<ActivityStruct> {
        public ProtoAdapter_ActivityStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ActivityStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ActivityStruct activityStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(activityStruct.useMusicCount)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(activityStruct.diggCount));
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, activityStruct.musicCoverUrl) + protoAdapter2.encodedSizeWithTag(4, activityStruct.musicQrcodeUrl) + activityStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ActivityStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.music_qrcode_url(UrlModel.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.music_cover_url(UrlModel.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.digg_count(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.use_music_count(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ActivityStruct activityStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(activityStruct.useMusicCount));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(activityStruct.diggCount));
            ProtoAdapter<UrlModel> protoAdapter2 = UrlModel.ADAPTER;
            protoAdapter2.encodeWithTag(protoWriter, 3, activityStruct.musicCoverUrl);
            protoAdapter2.encodeWithTag(protoWriter, 4, activityStruct.musicQrcodeUrl);
            protoWriter.writeBytes(activityStruct.unknownFields());
        }
    }

    public ActivityStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ActivityStruct, Builder> {
        public int digg_count;
        public UrlModel music_cover_url;
        public UrlModel music_qrcode_url;
        public int use_music_count;

        @Override // com.squareup.wire.Message.Builder
        public ActivityStruct build() {
            return new ActivityStruct(Integer.valueOf(this.use_music_count), Integer.valueOf(this.digg_count), this.music_cover_url, this.music_qrcode_url, buildUnknownFields());
        }

        public Builder music_cover_url(UrlModel urlModel) {
            this.music_cover_url = urlModel;
            return this;
        }

        public Builder music_qrcode_url(UrlModel urlModel) {
            this.music_qrcode_url = urlModel;
            return this;
        }

        public Builder digg_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.digg_count = num.intValue();
            return this;
        }

        public Builder use_music_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.use_music_count = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.use_music_count = this.useMusicCount;
        builder.digg_count = this.diggCount;
        builder.music_cover_url = this.musicCoverUrl;
        builder.music_qrcode_url = this.musicQrcodeUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.useMusicCount), Integer.valueOf(this.diggCount), this.musicCoverUrl, this.musicQrcodeUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", use_music_count=");
        sb.append(this.useMusicCount);
        sb.append(", digg_count=");
        sb.append(this.diggCount);
        if (this.musicCoverUrl != null) {
            sb.append(", music_cover_url=");
            sb.append(this.musicCoverUrl);
        }
        if (this.musicQrcodeUrl != null) {
            sb.append(", music_qrcode_url=");
            sb.append(this.musicQrcodeUrl);
        }
        sb.replace(0, 2, "ActivityStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ActivityStruct(Parcel parcel) {
        super(parcel);
        this.useMusicCount = parcel.readInt();
        this.diggCount = parcel.readInt();
        this.musicCoverUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.musicQrcodeUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ActivityStruct)) {
            return false;
        }
        ActivityStruct activityStruct = (ActivityStruct) obj;
        if (unknownFields().equals(activityStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.useMusicCount), Integer.valueOf(activityStruct.useMusicCount)) && Internal.equals(Integer.valueOf(this.diggCount), Integer.valueOf(activityStruct.diggCount)) && Internal.equals(this.musicCoverUrl, activityStruct.musicCoverUrl) && Internal.equals(this.musicQrcodeUrl, activityStruct.musicQrcodeUrl)) {
            return true;
        }
        return false;
    }

    public ActivityStruct(Integer num, Integer num2, UrlModel urlModel, UrlModel urlModel2) {
        this(num, num2, urlModel, urlModel2, ByteString.EMPTY);
    }

    public ActivityStruct(Integer num, Integer num2, UrlModel urlModel, UrlModel urlModel2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.useMusicCount = num.intValue();
        this.diggCount = num2.intValue();
        this.musicCoverUrl = urlModel;
        this.musicQrcodeUrl = urlModel2;
    }
}
