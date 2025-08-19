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
public final class SicilyCommentBar extends Message<SicilyCommentBar, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String desc;

    @SerializedName("prefix")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String prefix;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String schema;
    public static final Parcelable.Creator<SicilyCommentBar> CREATOR = new C445510HSg(SicilyCommentBar.class);
    public static final ProtoAdapter<SicilyCommentBar> ADAPTER = new ProtoAdapter_SicilyCommentBar();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.prefix);
        parcel.writeString(this.desc);
        parcel.writeString(this.schema);
    }

    public static final class ProtoAdapter_SicilyCommentBar extends ProtoAdapter<SicilyCommentBar> {
        public ProtoAdapter_SicilyCommentBar() {
            super(FieldEncoding.LENGTH_DELIMITED, SicilyCommentBar.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SicilyCommentBar sicilyCommentBar) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, sicilyCommentBar.prefix) + protoAdapter.encodedSizeWithTag(2, sicilyCommentBar.desc) + protoAdapter.encodedSizeWithTag(3, sicilyCommentBar.schema) + sicilyCommentBar.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SicilyCommentBar decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.desc(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.prefix(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SicilyCommentBar sicilyCommentBar) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, sicilyCommentBar.prefix);
            protoAdapter.encodeWithTag(protoWriter, 2, sicilyCommentBar.desc);
            protoAdapter.encodeWithTag(protoWriter, 3, sicilyCommentBar.schema);
            protoWriter.writeBytes(sicilyCommentBar.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SicilyCommentBar, Builder> {
        public String desc;
        public String prefix;
        public String schema;

        @Override // com.squareup.wire.Message.Builder
        public SicilyCommentBar build() {
            return new SicilyCommentBar(this.prefix, this.desc, this.schema, buildUnknownFields());
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder prefix(String str) {
            this.prefix = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }
    }

    public SicilyCommentBar() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.prefix = this.prefix;
        builder.desc = this.desc;
        builder.schema = this.schema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.prefix, this.desc, this.schema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.prefix != null) {
            sb.append(", prefix=");
            sb.append(this.prefix);
        }
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.replace(0, 2, "SicilyCommentBar{");
        sb.append('}');
        return sb.toString();
    }

    public SicilyCommentBar(Parcel parcel) {
        super(parcel);
        this.prefix = parcel.readString();
        this.desc = parcel.readString();
        this.schema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SicilyCommentBar)) {
            return false;
        }
        SicilyCommentBar sicilyCommentBar = (SicilyCommentBar) obj;
        if (unknownFields().equals(sicilyCommentBar.unknownFields()) && Internal.equals(this.prefix, sicilyCommentBar.prefix) && Internal.equals(this.desc, sicilyCommentBar.desc) && Internal.equals(this.schema, sicilyCommentBar.schema)) {
            return true;
        }
        return false;
    }

    public SicilyCommentBar(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public SicilyCommentBar(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.prefix = str;
        this.desc = str2;
        this.schema = str3;
    }
}
