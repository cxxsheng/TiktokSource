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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class YummeStatisticsStruct extends Message<YummeStatisticsStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("aweme_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String awemeId;

    @SerializedName("collect_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public long collectCount;

    @SerializedName("comment_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long commentCount;

    @SerializedName("digg_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long diggCount;

    @SerializedName("play_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long playCount;

    @SerializedName("share_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long shareCount;
    public static final Parcelable.Creator<YummeStatisticsStruct> CREATOR = new C445510HSg(YummeStatisticsStruct.class);
    public static final ProtoAdapter<YummeStatisticsStruct> ADAPTER = new ProtoAdapter_YummeStatisticsStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.awemeId);
        parcel.writeLong(this.commentCount);
        parcel.writeLong(this.diggCount);
        parcel.writeLong(this.playCount);
        parcel.writeLong(this.shareCount);
        parcel.writeLong(this.collectCount);
    }

    public static final class ProtoAdapter_YummeStatisticsStruct extends ProtoAdapter<YummeStatisticsStruct> {
        public ProtoAdapter_YummeStatisticsStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, YummeStatisticsStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(YummeStatisticsStruct yummeStatisticsStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, yummeStatisticsStruct.awemeId);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Long.valueOf(yummeStatisticsStruct.commentCount)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(yummeStatisticsStruct.diggCount)) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(yummeStatisticsStruct.playCount)) + protoAdapter.encodedSizeWithTag(6, Long.valueOf(yummeStatisticsStruct.shareCount)) + protoAdapter.encodedSizeWithTag(11, Long.valueOf(yummeStatisticsStruct.collectCount)) + yummeStatisticsStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public YummeStatisticsStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 5) {
                                    if (iNextTag != 6) {
                                        if (iNextTag != 11) {
                                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        } else {
                                            builder.collect_count(ProtoAdapter.INT64.decode(protoReader));
                                        }
                                    } else {
                                        builder.share_count(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.play_count(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.digg_count(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.comment_count(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.aweme_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, YummeStatisticsStruct yummeStatisticsStruct) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, yummeStatisticsStruct.awemeId);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(yummeStatisticsStruct.commentCount));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(yummeStatisticsStruct.diggCount));
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(yummeStatisticsStruct.playCount));
            protoAdapter.encodeWithTag(protoWriter, 6, Long.valueOf(yummeStatisticsStruct.shareCount));
            protoAdapter.encodeWithTag(protoWriter, 11, Long.valueOf(yummeStatisticsStruct.collectCount));
            protoWriter.writeBytes(yummeStatisticsStruct.unknownFields());
        }
    }

    public YummeStatisticsStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<YummeStatisticsStruct, Builder> {
        public String aweme_id;
        public long collect_count;
        public long comment_count;
        public long digg_count;
        public long play_count;
        public long share_count;

        @Override // com.squareup.wire.Message.Builder
        public YummeStatisticsStruct build() {
            return new YummeStatisticsStruct(this.aweme_id, Long.valueOf(this.comment_count), Long.valueOf(this.digg_count), Long.valueOf(this.play_count), Long.valueOf(this.share_count), Long.valueOf(this.collect_count), buildUnknownFields());
        }

        public Builder aweme_id(String str) {
            this.aweme_id = str;
            return this;
        }

        public Builder collect_count(Long l) {
            if (l == null) {
                return this;
            }
            this.collect_count = l.longValue();
            return this;
        }

        public Builder comment_count(Long l) {
            if (l == null) {
                return this;
            }
            this.comment_count = l.longValue();
            return this;
        }

        public Builder digg_count(Long l) {
            if (l == null) {
                return this;
            }
            this.digg_count = l.longValue();
            return this;
        }

        public Builder play_count(Long l) {
            if (l == null) {
                return this;
            }
            this.play_count = l.longValue();
            return this;
        }

        public Builder share_count(Long l) {
            if (l == null) {
                return this;
            }
            this.share_count = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.aweme_id = this.awemeId;
        builder.comment_count = this.commentCount;
        builder.digg_count = this.diggCount;
        builder.play_count = this.playCount;
        builder.share_count = this.shareCount;
        builder.collect_count = this.collectCount;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.awemeId, Long.valueOf(this.commentCount), Long.valueOf(this.diggCount), Long.valueOf(this.playCount), Long.valueOf(this.shareCount), Long.valueOf(this.collectCount));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.awemeId != null) {
            sb.append(", aweme_id=");
            sb.append(this.awemeId);
        }
        sb.append(", comment_count=");
        sb.append(this.commentCount);
        sb.append(", digg_count=");
        sb.append(this.diggCount);
        sb.append(", play_count=");
        sb.append(this.playCount);
        sb.append(", share_count=");
        sb.append(this.shareCount);
        sb.append(", collect_count=");
        sb.append(this.collectCount);
        sb.replace(0, 2, "YummeStatisticsStruct{");
        sb.append('}');
        return sb.toString();
    }

    public YummeStatisticsStruct(Parcel parcel) {
        super(parcel);
        this.awemeId = parcel.readString();
        this.commentCount = parcel.readLong();
        this.diggCount = parcel.readLong();
        this.playCount = parcel.readLong();
        this.shareCount = parcel.readLong();
        this.collectCount = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof YummeStatisticsStruct)) {
            return false;
        }
        YummeStatisticsStruct yummeStatisticsStruct = (YummeStatisticsStruct) obj;
        if (unknownFields().equals(yummeStatisticsStruct.unknownFields()) && Internal.equals(this.awemeId, yummeStatisticsStruct.awemeId) && Internal.equals(Long.valueOf(this.commentCount), Long.valueOf(yummeStatisticsStruct.commentCount)) && Internal.equals(Long.valueOf(this.diggCount), Long.valueOf(yummeStatisticsStruct.diggCount)) && Internal.equals(Long.valueOf(this.playCount), Long.valueOf(yummeStatisticsStruct.playCount)) && Internal.equals(Long.valueOf(this.shareCount), Long.valueOf(yummeStatisticsStruct.shareCount)) && Internal.equals(Long.valueOf(this.collectCount), Long.valueOf(yummeStatisticsStruct.collectCount))) {
            return true;
        }
        return false;
    }

    public YummeStatisticsStruct(String str, Long l, Long l2, Long l3, Long l4, Long l5) {
        this(str, l, l2, l3, l4, l5, ByteString.EMPTY);
    }

    public YummeStatisticsStruct(String str, Long l, Long l2, Long l3, Long l4, Long l5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.awemeId = str;
        this.commentCount = l.longValue();
        this.diggCount = l2.longValue();
        this.playCount = l3.longValue();
        this.shareCount = l4.longValue();
        this.collectCount = l5.longValue();
    }
}
