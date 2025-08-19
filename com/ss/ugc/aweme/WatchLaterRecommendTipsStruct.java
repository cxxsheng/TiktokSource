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
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class WatchLaterRecommendTipsStruct extends Message<WatchLaterRecommendTipsStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = CameraPositionSearchWaitTime.DEFAULT)
    public String extra;

    @SerializedName("tips_show_timestamp")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long tipsShowTimestamp;

    @SerializedName("tips_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String tipsText;

    @SerializedName("tips_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long tipsType;
    public static final Parcelable.Creator<WatchLaterRecommendTipsStruct> CREATOR = new C445510HSg(WatchLaterRecommendTipsStruct.class);
    public static final ProtoAdapter<WatchLaterRecommendTipsStruct> ADAPTER = new ProtoAdapter_WatchLaterRecommendTipsStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.tipsType);
        parcel.writeString(this.tipsText);
        parcel.writeLong(this.tipsShowTimestamp);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_WatchLaterRecommendTipsStruct extends ProtoAdapter<WatchLaterRecommendTipsStruct> {
        public ProtoAdapter_WatchLaterRecommendTipsStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, WatchLaterRecommendTipsStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(WatchLaterRecommendTipsStruct watchLaterRecommendTipsStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Long.valueOf(watchLaterRecommendTipsStruct.tipsType));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, watchLaterRecommendTipsStruct.tipsText) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(watchLaterRecommendTipsStruct.tipsShowTimestamp)) + protoAdapter2.encodedSizeWithTag(CameraPositionSearchWaitTime.DEFAULT, watchLaterRecommendTipsStruct.extra) + watchLaterRecommendTipsStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public WatchLaterRecommendTipsStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 200) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.extra(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.tips_show_timestamp(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.tips_text(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.tips_type(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, WatchLaterRecommendTipsStruct watchLaterRecommendTipsStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(watchLaterRecommendTipsStruct.tipsType));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, watchLaterRecommendTipsStruct.tipsText);
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(watchLaterRecommendTipsStruct.tipsShowTimestamp));
            protoAdapter2.encodeWithTag(protoWriter, CameraPositionSearchWaitTime.DEFAULT, watchLaterRecommendTipsStruct.extra);
            protoWriter.writeBytes(watchLaterRecommendTipsStruct.unknownFields());
        }
    }

    public WatchLaterRecommendTipsStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<WatchLaterRecommendTipsStruct, Builder> {
        public String extra;
        public long tips_show_timestamp;
        public String tips_text;
        public long tips_type;

        @Override // com.squareup.wire.Message.Builder
        public WatchLaterRecommendTipsStruct build() {
            return new WatchLaterRecommendTipsStruct(Long.valueOf(this.tips_type), this.tips_text, Long.valueOf(this.tips_show_timestamp), this.extra, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder tips_text(String str) {
            this.tips_text = str;
            return this;
        }

        public Builder tips_show_timestamp(Long l) {
            if (l == null) {
                return this;
            }
            this.tips_show_timestamp = l.longValue();
            return this;
        }

        public Builder tips_type(Long l) {
            if (l == null) {
                return this;
            }
            this.tips_type = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tips_type = this.tipsType;
        builder.tips_text = this.tipsText;
        builder.tips_show_timestamp = this.tipsShowTimestamp;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.tipsType), this.tipsText, Long.valueOf(this.tipsShowTimestamp), this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", tips_type=");
        sb.append(this.tipsType);
        if (this.tipsText != null) {
            sb.append(", tips_text=");
            sb.append(this.tipsText);
        }
        sb.append(", tips_show_timestamp=");
        sb.append(this.tipsShowTimestamp);
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "WatchLaterRecommendTipsStruct{");
        sb.append('}');
        return sb.toString();
    }

    public WatchLaterRecommendTipsStruct(Parcel parcel) {
        super(parcel);
        this.tipsType = parcel.readLong();
        this.tipsText = parcel.readString();
        this.tipsShowTimestamp = parcel.readLong();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WatchLaterRecommendTipsStruct)) {
            return false;
        }
        WatchLaterRecommendTipsStruct watchLaterRecommendTipsStruct = (WatchLaterRecommendTipsStruct) obj;
        if (unknownFields().equals(watchLaterRecommendTipsStruct.unknownFields()) && Internal.equals(Long.valueOf(this.tipsType), Long.valueOf(watchLaterRecommendTipsStruct.tipsType)) && Internal.equals(this.tipsText, watchLaterRecommendTipsStruct.tipsText) && Internal.equals(Long.valueOf(this.tipsShowTimestamp), Long.valueOf(watchLaterRecommendTipsStruct.tipsShowTimestamp)) && Internal.equals(this.extra, watchLaterRecommendTipsStruct.extra)) {
            return true;
        }
        return false;
    }

    public WatchLaterRecommendTipsStruct(Long l, String str, Long l2, String str2) {
        this(l, str, l2, str2, ByteString.EMPTY);
    }

    public WatchLaterRecommendTipsStruct(Long l, String str, Long l2, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tipsType = l.longValue();
        this.tipsText = str;
        this.tipsShowTimestamp = l2.longValue();
        this.extra = str2;
    }
}
