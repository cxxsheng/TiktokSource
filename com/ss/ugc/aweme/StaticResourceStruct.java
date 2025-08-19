package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class StaticResourceStruct extends Message<StaticResourceStruct, Builder> {
    public static final ProtoAdapter<StaticResourceStruct> ADAPTER = new ProtoAdapter_StaticResourceStruct();
    public static final long serialVersionUID = 0;

    @SerializedName("author_monthly_logo")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String authorMonthlyLogo;

    @SerializedName("share_picture")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public List<String> sharePicture;

    public static final class ProtoAdapter_StaticResourceStruct extends ProtoAdapter<StaticResourceStruct> {
        public ProtoAdapter_StaticResourceStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, StaticResourceStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(StaticResourceStruct staticResourceStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, staticResourceStruct.sharePicture) + protoAdapter.encodedSizeWithTag(2, staticResourceStruct.authorMonthlyLogo) + staticResourceStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public StaticResourceStruct decode(ProtoReader protoReader) {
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
                            builder.author_monthly_logo(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.share_picture.add(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, StaticResourceStruct staticResourceStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, staticResourceStruct.sharePicture);
            protoAdapter.encodeWithTag(protoWriter, 2, staticResourceStruct.authorMonthlyLogo);
            protoWriter.writeBytes(staticResourceStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<StaticResourceStruct, Builder> {
        public String author_monthly_logo;
        public List<String> share_picture = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public StaticResourceStruct build() {
            return new StaticResourceStruct(this.share_picture, this.author_monthly_logo, buildUnknownFields());
        }

        public Builder author_monthly_logo(String str) {
            this.author_monthly_logo = str;
            return this;
        }

        public Builder share_picture(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.share_picture = list;
            return this;
        }
    }

    public StaticResourceStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.share_picture = Internal.copyOf("sharePicture", this.sharePicture);
        builder.author_monthly_logo = this.authorMonthlyLogo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.sharePicture, this.authorMonthlyLogo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<String> list = this.sharePicture;
        if (list != null && !list.isEmpty()) {
            sb.append(", share_picture=");
            sb.append(this.sharePicture);
        }
        if (this.authorMonthlyLogo != null) {
            sb.append(", author_monthly_logo=");
            sb.append(this.authorMonthlyLogo);
        }
        sb.replace(0, 2, "StaticResourceStruct{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof StaticResourceStruct)) {
            return false;
        }
        StaticResourceStruct staticResourceStruct = (StaticResourceStruct) obj;
        if (unknownFields().equals(staticResourceStruct.unknownFields()) && Internal.equals(this.sharePicture, staticResourceStruct.sharePicture) && Internal.equals(this.authorMonthlyLogo, staticResourceStruct.authorMonthlyLogo)) {
            return true;
        }
        return false;
    }

    public StaticResourceStruct(List<String> list, String str) {
        this(list, str, ByteString.EMPTY);
    }

    public StaticResourceStruct(List<String> list, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.sharePicture = Internal.immutableCopyOf("sharePicture", list);
        this.authorMonthlyLogo = str;
    }
}
