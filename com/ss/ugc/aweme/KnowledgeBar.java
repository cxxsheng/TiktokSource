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
public final class KnowledgeBar extends Message<KnowledgeBar, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String content;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String extra;

    @SerializedName("knowledge_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String knowledgeSchema;
    public static final Parcelable.Creator<KnowledgeBar> CREATOR = new C445510HSg(KnowledgeBar.class);
    public static final ProtoAdapter<KnowledgeBar> ADAPTER = new ProtoAdapter_KnowledgeBar();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.content);
        parcel.writeString(this.knowledgeSchema);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_KnowledgeBar extends ProtoAdapter<KnowledgeBar> {
        public ProtoAdapter_KnowledgeBar() {
            super(FieldEncoding.LENGTH_DELIMITED, KnowledgeBar.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(KnowledgeBar knowledgeBar) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, knowledgeBar.content) + protoAdapter.encodedSizeWithTag(2, knowledgeBar.knowledgeSchema) + protoAdapter.encodedSizeWithTag(3, knowledgeBar.extra) + knowledgeBar.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public KnowledgeBar decode(ProtoReader protoReader) {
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
                                builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.knowledge_schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.content(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, KnowledgeBar knowledgeBar) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, knowledgeBar.content);
            protoAdapter.encodeWithTag(protoWriter, 2, knowledgeBar.knowledgeSchema);
            protoAdapter.encodeWithTag(protoWriter, 3, knowledgeBar.extra);
            protoWriter.writeBytes(knowledgeBar.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<KnowledgeBar, Builder> {
        public String content;
        public String extra;
        public String knowledge_schema;

        @Override // com.squareup.wire.Message.Builder
        public KnowledgeBar build() {
            return new KnowledgeBar(this.content, this.knowledge_schema, this.extra, buildUnknownFields());
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder knowledge_schema(String str) {
            this.knowledge_schema = str;
            return this;
        }
    }

    public KnowledgeBar() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.content = this.content;
        builder.knowledge_schema = this.knowledgeSchema;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.content, this.knowledgeSchema, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (this.knowledgeSchema != null) {
            sb.append(", knowledge_schema=");
            sb.append(this.knowledgeSchema);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "KnowledgeBar{");
        sb.append('}');
        return sb.toString();
    }

    public KnowledgeBar(Parcel parcel) {
        super(parcel);
        this.content = parcel.readString();
        this.knowledgeSchema = parcel.readString();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof KnowledgeBar)) {
            return false;
        }
        KnowledgeBar knowledgeBar = (KnowledgeBar) obj;
        if (unknownFields().equals(knowledgeBar.unknownFields()) && Internal.equals(this.content, knowledgeBar.content) && Internal.equals(this.knowledgeSchema, knowledgeBar.knowledgeSchema) && Internal.equals(this.extra, knowledgeBar.extra)) {
            return true;
        }
        return false;
    }

    public KnowledgeBar(String str, String str2, String str3) {
        this(str, str2, str3, ByteString.EMPTY);
    }

    public KnowledgeBar(String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.content = str;
        this.knowledgeSchema = str2;
        this.extra = str3;
    }
}
