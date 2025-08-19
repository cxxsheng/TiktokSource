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
public final class WatchLaterInfoStruct extends Message<WatchLaterInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("add_timestamp")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long addTimestamp;

    @SerializedName("button_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String buttonText;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = CameraPositionSearchWaitTime.DEFAULT)
    public String extra;

    @SerializedName("list_num")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long listNum;

    @SerializedName("tag")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String tag;
    public static final Parcelable.Creator<WatchLaterInfoStruct> CREATOR = new C445510HSg(WatchLaterInfoStruct.class);
    public static final ProtoAdapter<WatchLaterInfoStruct> ADAPTER = new ProtoAdapter_WatchLaterInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.listNum);
        parcel.writeString(this.tag);
        parcel.writeString(this.buttonText);
        parcel.writeLong(this.addTimestamp);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_WatchLaterInfoStruct extends ProtoAdapter<WatchLaterInfoStruct> {
        public ProtoAdapter_WatchLaterInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, WatchLaterInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(WatchLaterInfoStruct watchLaterInfoStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Long.valueOf(watchLaterInfoStruct.listNum));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, watchLaterInfoStruct.tag) + protoAdapter2.encodedSizeWithTag(3, watchLaterInfoStruct.buttonText) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(watchLaterInfoStruct.addTimestamp)) + protoAdapter2.encodedSizeWithTag(CameraPositionSearchWaitTime.DEFAULT, watchLaterInfoStruct.extra) + watchLaterInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public WatchLaterInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 200) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.extra(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.add_timestamp(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.button_text(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.tag(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.list_num(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, WatchLaterInfoStruct watchLaterInfoStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(watchLaterInfoStruct.listNum));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, watchLaterInfoStruct.tag);
            protoAdapter2.encodeWithTag(protoWriter, 3, watchLaterInfoStruct.buttonText);
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(watchLaterInfoStruct.addTimestamp));
            protoAdapter2.encodeWithTag(protoWriter, CameraPositionSearchWaitTime.DEFAULT, watchLaterInfoStruct.extra);
            protoWriter.writeBytes(watchLaterInfoStruct.unknownFields());
        }
    }

    public WatchLaterInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<WatchLaterInfoStruct, Builder> {
        public long add_timestamp;
        public String button_text;
        public String extra;
        public long list_num;
        public String tag;

        @Override // com.squareup.wire.Message.Builder
        public WatchLaterInfoStruct build() {
            return new WatchLaterInfoStruct(Long.valueOf(this.list_num), this.tag, this.button_text, Long.valueOf(this.add_timestamp), this.extra, buildUnknownFields());
        }

        public Builder button_text(String str) {
            this.button_text = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder tag(String str) {
            this.tag = str;
            return this;
        }

        public Builder add_timestamp(Long l) {
            if (l == null) {
                return this;
            }
            this.add_timestamp = l.longValue();
            return this;
        }

        public Builder list_num(Long l) {
            if (l == null) {
                return this;
            }
            this.list_num = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.listNum), this.tag, this.buttonText, Long.valueOf(this.addTimestamp), this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.list_num = this.listNum;
        builder.tag = this.tag;
        builder.button_text = this.buttonText;
        builder.add_timestamp = this.addTimestamp;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", list_num=");
        sb.append(this.listNum);
        if (this.tag != null) {
            sb.append(", tag=");
            sb.append(this.tag);
        }
        if (this.buttonText != null) {
            sb.append(", button_text=");
            sb.append(this.buttonText);
        }
        sb.append(", add_timestamp=");
        sb.append(this.addTimestamp);
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "WatchLaterInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public WatchLaterInfoStruct(Parcel parcel) {
        super(parcel);
        this.listNum = parcel.readLong();
        this.tag = parcel.readString();
        this.buttonText = parcel.readString();
        this.addTimestamp = parcel.readLong();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WatchLaterInfoStruct)) {
            return false;
        }
        WatchLaterInfoStruct watchLaterInfoStruct = (WatchLaterInfoStruct) obj;
        if (unknownFields().equals(watchLaterInfoStruct.unknownFields()) && Internal.equals(Long.valueOf(this.listNum), Long.valueOf(watchLaterInfoStruct.listNum)) && Internal.equals(this.tag, watchLaterInfoStruct.tag) && Internal.equals(this.buttonText, watchLaterInfoStruct.buttonText) && Internal.equals(Long.valueOf(this.addTimestamp), Long.valueOf(watchLaterInfoStruct.addTimestamp)) && Internal.equals(this.extra, watchLaterInfoStruct.extra)) {
            return true;
        }
        return false;
    }

    public WatchLaterInfoStruct(Long l, String str, String str2, Long l2, String str3) {
        this(l, str, str2, l2, str3, ByteString.EMPTY);
    }

    public WatchLaterInfoStruct(Long l, String str, String str2, Long l2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.listNum = l.longValue();
        this.tag = str;
        this.buttonText = str2;
        this.addTimestamp = l2.longValue();
        this.extra = str3;
    }
}
