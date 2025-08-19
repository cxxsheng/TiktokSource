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
public final class NavigatorInfoStruct extends Message<NavigatorInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("navigator_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String navigatorName;

    @SerializedName("navigator_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int navigatorType;
    public static final Parcelable.Creator<NavigatorInfoStruct> CREATOR = new C445510HSg(NavigatorInfoStruct.class);
    public static final ProtoAdapter<NavigatorInfoStruct> ADAPTER = new ProtoAdapter_NavigatorInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.navigatorType);
        parcel.writeString(this.navigatorName);
    }

    public static final class ProtoAdapter_NavigatorInfoStruct extends ProtoAdapter<NavigatorInfoStruct> {
        public ProtoAdapter_NavigatorInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, NavigatorInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(NavigatorInfoStruct navigatorInfoStruct) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(navigatorInfoStruct.navigatorType)) + ProtoAdapter.STRING.encodedSizeWithTag(2, navigatorInfoStruct.navigatorName) + navigatorInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public NavigatorInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.navigator_name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.navigator_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, NavigatorInfoStruct navigatorInfoStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(navigatorInfoStruct.navigatorType));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, navigatorInfoStruct.navigatorName);
            protoWriter.writeBytes(navigatorInfoStruct.unknownFields());
        }
    }

    public NavigatorInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<NavigatorInfoStruct, Builder> {
        public String navigator_name;
        public int navigator_type;

        @Override // com.squareup.wire.Message.Builder
        public NavigatorInfoStruct build() {
            return new NavigatorInfoStruct(Integer.valueOf(this.navigator_type), this.navigator_name, buildUnknownFields());
        }

        public Builder navigator_name(String str) {
            this.navigator_name = str;
            return this;
        }

        public Builder navigator_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.navigator_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.navigator_type = this.navigatorType;
        builder.navigator_name = this.navigatorName;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.navigatorType), this.navigatorName);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", navigator_type=");
        sb.append(this.navigatorType);
        if (this.navigatorName != null) {
            sb.append(", navigator_name=");
            sb.append(this.navigatorName);
        }
        sb.replace(0, 2, "NavigatorInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public NavigatorInfoStruct(Parcel parcel) {
        super(parcel);
        this.navigatorType = parcel.readInt();
        this.navigatorName = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NavigatorInfoStruct)) {
            return false;
        }
        NavigatorInfoStruct navigatorInfoStruct = (NavigatorInfoStruct) obj;
        if (unknownFields().equals(navigatorInfoStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.navigatorType), Integer.valueOf(navigatorInfoStruct.navigatorType)) && Internal.equals(this.navigatorName, navigatorInfoStruct.navigatorName)) {
            return true;
        }
        return false;
    }

    public NavigatorInfoStruct(Integer num, String str) {
        this(num, str, ByteString.EMPTY);
    }

    public NavigatorInfoStruct(Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.navigatorType = num.intValue();
        this.navigatorName = str;
    }
}
