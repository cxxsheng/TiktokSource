package com.ss.ugc.live.sdk.msg.unify.data.idl;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class UMGWCustomData extends AndroidMessage<UMGWCustomData, Builder> {
    public static final ProtoAdapter<UMGWCustomData> ADAPTER;
    public static final Parcelable.Creator<UMGWCustomData> CREATOR;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String value;

    public static final class ProtoAdapter_UMGWCustomData extends ProtoAdapter<UMGWCustomData> {
        public ProtoAdapter_UMGWCustomData() {
            super(FieldEncoding.LENGTH_DELIMITED, UMGWCustomData.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UMGWCustomData redact(UMGWCustomData uMGWCustomData) {
            Builder builderNewBuilder = uMGWCustomData.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UMGWCustomData uMGWCustomData) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, uMGWCustomData.key) + protoAdapter.encodedSizeWithTag(2, uMGWCustomData.value) + uMGWCustomData.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UMGWCustomData decode(ProtoReader protoReader) {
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
                            builder.value(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.key(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UMGWCustomData uMGWCustomData) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, uMGWCustomData.key);
            protoAdapter.encodeWithTag(protoWriter, 2, uMGWCustomData.value);
            protoWriter.writeBytes(uMGWCustomData.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UMGWCustomData, Builder> {
        public String key = "";
        public String value = "";

        @Override // com.squareup.wire.Message.Builder
        public UMGWCustomData build() {
            return new UMGWCustomData(this.key, this.value, buildUnknownFields());
        }

        public Builder key(String str) {
            this.key = str;
            return this;
        }

        public Builder value(String str) {
            this.value = str;
            return this;
        }
    }

    static {
        ProtoAdapter_UMGWCustomData protoAdapter_UMGWCustomData = new ProtoAdapter_UMGWCustomData();
        ADAPTER = protoAdapter_UMGWCustomData;
        CREATOR = AndroidMessage.newCreator(protoAdapter_UMGWCustomData);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.key = this.key;
        builder.value = this.value;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.key;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            String str2 = this.value;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.key != null) {
            sb.append(", key=");
            sb.append(this.key);
        }
        if (this.value != null) {
            sb.append(", value=");
            sb.append(this.value);
        }
        sb.replace(0, 2, "UMGWCustomData{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UMGWCustomData)) {
            return false;
        }
        UMGWCustomData uMGWCustomData = (UMGWCustomData) obj;
        if (unknownFields().equals(uMGWCustomData.unknownFields()) && Internal.equals(this.key, uMGWCustomData.key) && Internal.equals(this.value, uMGWCustomData.value)) {
            return true;
        }
        return false;
    }

    public UMGWCustomData(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public UMGWCustomData(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.key = str;
        this.value = str2;
    }
}
