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
public final class SeriesCommentTopBar extends Message<SeriesCommentTopBar, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("pre_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String preTitle;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String schema;

    @SerializedName("sub_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String subTitle;
    public static final Parcelable.Creator<SeriesCommentTopBar> CREATOR = new C445510HSg(SeriesCommentTopBar.class);
    public static final ProtoAdapter<SeriesCommentTopBar> ADAPTER = new ProtoAdapter_SeriesCommentTopBar();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.preTitle);
        parcel.writeString(this.subTitle);
        parcel.writeString(this.schema);
    }

    public static final class ProtoAdapter_SeriesCommentTopBar extends ProtoAdapter<SeriesCommentTopBar> {
        public ProtoAdapter_SeriesCommentTopBar() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesCommentTopBar.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesCommentTopBar seriesCommentTopBar) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, seriesCommentTopBar.preTitle) + protoAdapter.encodedSizeWithTag(2, seriesCommentTopBar.subTitle) + protoAdapter.encodedSizeWithTag(3, seriesCommentTopBar.schema) + seriesCommentTopBar.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesCommentTopBar decode(ProtoReader protoReader) {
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
                            builder.sub_title(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.pre_title(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesCommentTopBar seriesCommentTopBar) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, seriesCommentTopBar.preTitle);
            protoAdapter.encodeWithTag(protoWriter, 2, seriesCommentTopBar.subTitle);
            protoAdapter.encodeWithTag(protoWriter, 3, seriesCommentTopBar.schema);
            protoWriter.writeBytes(seriesCommentTopBar.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SeriesCommentTopBar, Builder> {
        public String pre_title;
        public String schema;
        public String sub_title;

        @Override // com.squareup.wire.Message.Builder
        public SeriesCommentTopBar build() {
            return new SeriesCommentTopBar(this.pre_title, this.sub_title, this.schema, buildUnknownFields());
        }

        public Builder pre_title(String str) {
            this.pre_title = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder sub_title(String str) {
            this.sub_title = str;
            return this;
        }
    }

    public SeriesCommentTopBar() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.pre_title = this.preTitle;
        builder.sub_title = this.subTitle;
        builder.schema = this.schema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.preTitle, this.subTitle, this.schema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.preTitle != null) {
            sb.append(", pre_title=");
            sb.append(this.preTitle);
        }
        if (this.subTitle != null) {
            sb.append(", sub_title=");
            sb.append(this.subTitle);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.replace(0, 2, "SeriesCommentTopBar{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesCommentTopBar(Parcel parcel) {
        super(parcel);
        this.preTitle = parcel.readString();
        this.subTitle = parcel.readString();
        this.schema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesCommentTopBar)) {
            return false;
        }
        SeriesCommentTopBar seriesCommentTopBar = (SeriesCommentTopBar) obj;
        if (unknownFields().equals(seriesCommentTopBar.unknownFields()) && Internal.equals(this.preTitle, seriesCommentTopBar.preTitle) && Internal.equals(this.subTitle, seriesCommentTopBar.subTitle) && Internal.equals(this.schema, seriesCommentTopBar.schema)) {
            return true;
        }
        return false;
    }

    public SeriesCommentTopBar(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public SeriesCommentTopBar(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.preTitle = str;
        this.subTitle = str2;
        this.schema = str3;
    }
}
