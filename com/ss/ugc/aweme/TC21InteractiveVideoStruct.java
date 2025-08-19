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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class TC21InteractiveVideoStruct extends Message<TC21InteractiveVideoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("activity_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String activityId;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String extra;

    @SerializedName("schema_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schemaUrl;

    @SerializedName("show_delay_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long showDelayTime;

    @SerializedName("tag_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String tagText;
    public static final Parcelable.Creator<TC21InteractiveVideoStruct> CREATOR = new C445510HSg(TC21InteractiveVideoStruct.class);
    public static final ProtoAdapter<TC21InteractiveVideoStruct> ADAPTER = new ProtoAdapter_TC21InteractiveVideoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.activityId);
        parcel.writeString(this.schemaUrl);
        parcel.writeLong(this.showDelayTime);
        parcel.writeString(this.tagText);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_TC21InteractiveVideoStruct extends ProtoAdapter<TC21InteractiveVideoStruct> {
        public ProtoAdapter_TC21InteractiveVideoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, TC21InteractiveVideoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(TC21InteractiveVideoStruct tC21InteractiveVideoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, tC21InteractiveVideoStruct.activityId) + protoAdapter.encodedSizeWithTag(2, tC21InteractiveVideoStruct.schemaUrl) + ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(tC21InteractiveVideoStruct.showDelayTime)) + protoAdapter.encodedSizeWithTag(4, tC21InteractiveVideoStruct.tagText) + protoAdapter.encodedSizeWithTag(5, tC21InteractiveVideoStruct.extra) + tC21InteractiveVideoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TC21InteractiveVideoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.extra(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.tag_text(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.show_delay_time(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.schema_url(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.activity_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, TC21InteractiveVideoStruct tC21InteractiveVideoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, tC21InteractiveVideoStruct.activityId);
            protoAdapter.encodeWithTag(protoWriter, 2, tC21InteractiveVideoStruct.schemaUrl);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(tC21InteractiveVideoStruct.showDelayTime));
            protoAdapter.encodeWithTag(protoWriter, 4, tC21InteractiveVideoStruct.tagText);
            protoAdapter.encodeWithTag(protoWriter, 5, tC21InteractiveVideoStruct.extra);
            protoWriter.writeBytes(tC21InteractiveVideoStruct.unknownFields());
        }
    }

    public TC21InteractiveVideoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<TC21InteractiveVideoStruct, Builder> {
        public String activity_id;
        public String extra;
        public String schema_url;
        public long show_delay_time;
        public String tag_text;

        @Override // com.squareup.wire.Message.Builder
        public TC21InteractiveVideoStruct build() {
            return new TC21InteractiveVideoStruct(this.activity_id, this.schema_url, Long.valueOf(this.show_delay_time), this.tag_text, this.extra, buildUnknownFields());
        }

        public Builder activity_id(String str) {
            this.activity_id = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder schema_url(String str) {
            this.schema_url = str;
            return this;
        }

        public Builder tag_text(String str) {
            this.tag_text = str;
            return this;
        }

        public Builder show_delay_time(Long l) {
            if (l == null) {
                return this;
            }
            this.show_delay_time = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.activityId, this.schemaUrl, Long.valueOf(this.showDelayTime), this.tagText, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.activity_id = this.activityId;
        builder.schema_url = this.schemaUrl;
        builder.show_delay_time = this.showDelayTime;
        builder.tag_text = this.tagText;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.activityId != null) {
            sb.append(", activity_id=");
            sb.append(this.activityId);
        }
        if (this.schemaUrl != null) {
            sb.append(", schema_url=");
            sb.append(this.schemaUrl);
        }
        sb.append(", show_delay_time=");
        sb.append(this.showDelayTime);
        if (this.tagText != null) {
            sb.append(", tag_text=");
            sb.append(this.tagText);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "TC21InteractiveVideoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public TC21InteractiveVideoStruct(Parcel parcel) {
        super(parcel);
        this.activityId = parcel.readString();
        this.schemaUrl = parcel.readString();
        this.showDelayTime = parcel.readLong();
        this.tagText = parcel.readString();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TC21InteractiveVideoStruct)) {
            return false;
        }
        TC21InteractiveVideoStruct tC21InteractiveVideoStruct = (TC21InteractiveVideoStruct) obj;
        if (unknownFields().equals(tC21InteractiveVideoStruct.unknownFields()) && Internal.equals(this.activityId, tC21InteractiveVideoStruct.activityId) && Internal.equals(this.schemaUrl, tC21InteractiveVideoStruct.schemaUrl) && Internal.equals(Long.valueOf(this.showDelayTime), Long.valueOf(tC21InteractiveVideoStruct.showDelayTime)) && Internal.equals(this.tagText, tC21InteractiveVideoStruct.tagText) && Internal.equals(this.extra, tC21InteractiveVideoStruct.extra)) {
            return true;
        }
        return false;
    }

    public TC21InteractiveVideoStruct(String str, String str2, Long l, String str3, String str4) {
        this(str, str2, l, str3, str4, ByteString.EMPTY);
    }

    public TC21InteractiveVideoStruct(String str, String str2, Long l, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.activityId = str;
        this.schemaUrl = str2;
        this.showDelayTime = l.longValue();
        this.tagText = str3;
        this.extra = str4;
    }
}
