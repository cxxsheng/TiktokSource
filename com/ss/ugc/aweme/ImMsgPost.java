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
public final class ImMsgPost extends Message<ImMsgPost, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("action_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int actionType;

    @SerializedName("conversation_short_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long conversationShortId;

    @SerializedName("conversation_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String conversationType;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String schema;

    @SerializedName("ui_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int uiInfo;
    public static final Parcelable.Creator<ImMsgPost> CREATOR = new C445510HSg(ImMsgPost.class);
    public static final ProtoAdapter<ImMsgPost> ADAPTER = new ProtoAdapter_ImMsgPost();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.actionType);
        parcel.writeLong(this.conversationShortId);
        parcel.writeString(this.conversationType);
        parcel.writeInt(this.uiInfo);
        parcel.writeString(this.schema);
    }

    public static final class ProtoAdapter_ImMsgPost extends ProtoAdapter<ImMsgPost> {
        public ProtoAdapter_ImMsgPost() {
            super(FieldEncoding.LENGTH_DELIMITED, ImMsgPost.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImMsgPost decode(ProtoReader protoReader) {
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
                                        builder.schema(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.ui_info(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.conversation_type(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.action_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImMsgPost imMsgPost) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(imMsgPost.actionType)) + ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(imMsgPost.conversationShortId));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, imMsgPost.conversationType) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(imMsgPost.uiInfo)) + protoAdapter2.encodedSizeWithTag(5, imMsgPost.schema) + imMsgPost.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ImMsgPost imMsgPost) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(imMsgPost.actionType));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(imMsgPost.conversationShortId));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, imMsgPost.conversationType);
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(imMsgPost.uiInfo));
            protoAdapter2.encodeWithTag(protoWriter, 5, imMsgPost.schema);
            protoWriter.writeBytes(imMsgPost.unknownFields());
        }
    }

    public ImMsgPost() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ImMsgPost, Builder> {
        public int action_type;
        public long conversation_short_id;
        public String conversation_type;
        public String schema;
        public int ui_info;

        @Override // com.squareup.wire.Message.Builder
        public ImMsgPost build() {
            return new ImMsgPost(Integer.valueOf(this.action_type), Long.valueOf(this.conversation_short_id), this.conversation_type, Integer.valueOf(this.ui_info), this.schema, buildUnknownFields());
        }

        public Builder conversation_type(String str) {
            this.conversation_type = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder action_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.action_type = num.intValue();
            return this;
        }

        public Builder conversation_short_id(Long l) {
            if (l == null) {
                return this;
            }
            this.conversation_short_id = l.longValue();
            return this;
        }

        public Builder ui_info(Integer num) {
            if (num == null) {
                return this;
            }
            this.ui_info = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.actionType), Long.valueOf(this.conversationShortId), this.conversationType, Integer.valueOf(this.uiInfo), this.schema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.action_type = this.actionType;
        builder.conversation_short_id = this.conversationShortId;
        builder.conversation_type = this.conversationType;
        builder.ui_info = this.uiInfo;
        builder.schema = this.schema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", action_type=");
        sb.append(this.actionType);
        sb.append(", conversation_short_id=");
        sb.append(this.conversationShortId);
        if (this.conversationType != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversationType);
        }
        sb.append(", ui_info=");
        sb.append(this.uiInfo);
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.replace(0, 2, "ImMsgPost{");
        sb.append('}');
        return sb.toString();
    }

    public ImMsgPost(Parcel parcel) {
        super(parcel);
        this.actionType = parcel.readInt();
        this.conversationShortId = parcel.readLong();
        this.conversationType = parcel.readString();
        this.uiInfo = parcel.readInt();
        this.schema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImMsgPost)) {
            return false;
        }
        ImMsgPost imMsgPost = (ImMsgPost) obj;
        if (unknownFields().equals(imMsgPost.unknownFields()) && Internal.equals(Integer.valueOf(this.actionType), Integer.valueOf(imMsgPost.actionType)) && Internal.equals(Long.valueOf(this.conversationShortId), Long.valueOf(imMsgPost.conversationShortId)) && Internal.equals(this.conversationType, imMsgPost.conversationType) && Internal.equals(Integer.valueOf(this.uiInfo), Integer.valueOf(imMsgPost.uiInfo)) && Internal.equals(this.schema, imMsgPost.schema)) {
            return true;
        }
        return false;
    }

    public ImMsgPost(Integer num, Long l, String str, Integer num2, String str2) {
        this(num, l, str, num2, str2, ByteString.EMPTY);
    }

    public ImMsgPost(Integer num, Long l, String str, Integer num2, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.actionType = num.intValue();
        this.conversationShortId = l.longValue();
        this.conversationType = str;
        this.uiInfo = num2.intValue();
        this.schema = str2;
    }
}
