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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class AwemeAnchorListStruct extends Message<AwemeAnchorListStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("anchors_info")
    @WireField(adapter = "com.ss.ugc.aweme.AwemeAnchorsInfoStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<AwemeAnchorsInfoStruct> anchorsInfo;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 99)
    public String extra;

    @SerializedName("log_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 100)
    public String logExtra;

    @SerializedName("style")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String style;
    public static final Parcelable.Creator<AwemeAnchorListStruct> CREATOR = new C445510HSg(AwemeAnchorListStruct.class);
    public static final ProtoAdapter<AwemeAnchorListStruct> ADAPTER = new ProtoAdapter_AwemeAnchorListStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.anchorsInfo);
        parcel.writeString(this.style);
        parcel.writeString(this.extra);
        parcel.writeString(this.logExtra);
    }

    public static final class ProtoAdapter_AwemeAnchorListStruct extends ProtoAdapter<AwemeAnchorListStruct> {
        public ProtoAdapter_AwemeAnchorListStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AwemeAnchorListStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AwemeAnchorListStruct awemeAnchorListStruct) {
            int iEncodedSizeWithTag = AwemeAnchorsInfoStruct.ADAPTER.asRepeated().encodedSizeWithTag(1, awemeAnchorListStruct.anchorsInfo);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, awemeAnchorListStruct.style) + protoAdapter.encodedSizeWithTag(99, awemeAnchorListStruct.extra) + protoAdapter.encodedSizeWithTag(100, awemeAnchorListStruct.logExtra) + awemeAnchorListStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AwemeAnchorListStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 99) {
                                if (iNextTag != 100) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.log_extra(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.style(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.anchors_info.add(AwemeAnchorsInfoStruct.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AwemeAnchorListStruct awemeAnchorListStruct) {
            AwemeAnchorsInfoStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, awemeAnchorListStruct.anchorsInfo);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, awemeAnchorListStruct.style);
            protoAdapter.encodeWithTag(protoWriter, 99, awemeAnchorListStruct.extra);
            protoAdapter.encodeWithTag(protoWriter, 100, awemeAnchorListStruct.logExtra);
            protoWriter.writeBytes(awemeAnchorListStruct.unknownFields());
        }
    }

    public AwemeAnchorListStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AwemeAnchorListStruct, Builder> {
        public List<AwemeAnchorsInfoStruct> anchors_info = Internal.newMutableList();
        public String extra;
        public String log_extra;
        public String style;

        @Override // com.squareup.wire.Message.Builder
        public AwemeAnchorListStruct build() {
            return new AwemeAnchorListStruct(this.anchors_info, this.style, this.extra, this.log_extra, buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder log_extra(String str) {
            this.log_extra = str;
            return this;
        }

        public Builder style(String str) {
            this.style = str;
            return this;
        }

        public Builder anchors_info(List<AwemeAnchorsInfoStruct> list) {
            Internal.checkElementsNotNull(list);
            this.anchors_info = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.anchorsInfo, this.style, this.extra, this.logExtra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.anchors_info = Internal.copyOf("anchorsInfo", this.anchorsInfo);
        builder.style = this.style;
        builder.extra = this.extra;
        builder.log_extra = this.logExtra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<AwemeAnchorsInfoStruct> list = this.anchorsInfo;
        if (list != null && !list.isEmpty()) {
            sb.append(", anchors_info=");
            sb.append(this.anchorsInfo);
        }
        if (this.style != null) {
            sb.append(", style=");
            sb.append(this.style);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        if (this.logExtra != null) {
            sb.append(", log_extra=");
            sb.append(this.logExtra);
        }
        sb.replace(0, 2, "AwemeAnchorListStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AwemeAnchorListStruct(Parcel parcel) {
        super(parcel);
        this.anchorsInfo = parcel.createTypedArrayList(AwemeAnchorsInfoStruct.CREATOR);
        this.style = parcel.readString();
        this.extra = parcel.readString();
        this.logExtra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AwemeAnchorListStruct)) {
            return false;
        }
        AwemeAnchorListStruct awemeAnchorListStruct = (AwemeAnchorListStruct) obj;
        if (unknownFields().equals(awemeAnchorListStruct.unknownFields()) && Internal.equals(this.anchorsInfo, awemeAnchorListStruct.anchorsInfo) && Internal.equals(this.style, awemeAnchorListStruct.style) && Internal.equals(this.extra, awemeAnchorListStruct.extra) && Internal.equals(this.logExtra, awemeAnchorListStruct.logExtra)) {
            return true;
        }
        return false;
    }

    public AwemeAnchorListStruct(List<AwemeAnchorsInfoStruct> list, String str, String str2, String str3) {
        this(list, str, str2, str3, ByteString.EMPTY);
    }

    public AwemeAnchorListStruct(List<AwemeAnchorsInfoStruct> list, String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.anchorsInfo = Internal.immutableCopyOf("anchorsInfo", list);
        this.style = str;
        this.extra = str2;
        this.logExtra = str3;
    }
}
