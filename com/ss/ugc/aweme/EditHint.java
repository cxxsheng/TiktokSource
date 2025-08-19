package com.ss.ugc.aweme;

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
public final class EditHint extends Message<EditHint, Builder> {
    public static final ProtoAdapter<EditHint> ADAPTER = new ProtoAdapter_EditHint();
    public static final long serialVersionUID = 0;

    @SerializedName("hint")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String hint;

    @SerializedName("language")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String language;

    public static final class ProtoAdapter_EditHint extends ProtoAdapter<EditHint> {
        public ProtoAdapter_EditHint() {
            super(FieldEncoding.LENGTH_DELIMITED, EditHint.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EditHint editHint) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, editHint.language) + protoAdapter.encodedSizeWithTag(2, editHint.hint) + editHint.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EditHint decode(ProtoReader protoReader) {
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
                            builder.hint(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.language(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EditHint editHint) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, editHint.language);
            protoAdapter.encodeWithTag(protoWriter, 2, editHint.hint);
            protoWriter.writeBytes(editHint.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<EditHint, Builder> {
        public String hint;
        public String language;

        @Override // com.squareup.wire.Message.Builder
        public EditHint build() {
            return new EditHint(this.language, this.hint, buildUnknownFields());
        }

        public Builder hint(String str) {
            this.hint = str;
            return this;
        }

        public Builder language(String str) {
            this.language = str;
            return this;
        }
    }

    public EditHint() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.language = this.language;
        builder.hint = this.hint;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.language, this.hint);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.language != null) {
            sb.append(", language=");
            sb.append(this.language);
        }
        if (this.hint != null) {
            sb.append(", hint=");
            sb.append(this.hint);
        }
        sb.replace(0, 2, "EditHint{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EditHint)) {
            return false;
        }
        EditHint editHint = (EditHint) obj;
        if (unknownFields().equals(editHint.unknownFields()) && Internal.equals(this.language, editHint.language) && Internal.equals(this.hint, editHint.hint)) {
            return true;
        }
        return false;
    }

    public EditHint(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public EditHint(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.language = str;
        this.hint = str2;
    }
}
