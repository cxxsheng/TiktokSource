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
public final class FastReplyComment extends Message<FastReplyComment, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("cid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String cid;

    @SerializedName("digg_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 3)
    public int diggCount;

    @SerializedName("reply_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String replyId;

    @SerializedName("reply_to_reply_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String replyToReplyId;

    @SerializedName("text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String text;

    @SerializedName("user_buried")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 5)
    public boolean userBuried;

    @SerializedName("user_digged")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 4)
    public boolean userDigged;
    public static final Parcelable.Creator<FastReplyComment> CREATOR = new C445510HSg(FastReplyComment.class);
    public static final ProtoAdapter<FastReplyComment> ADAPTER = new ProtoAdapter_FastReplyComment();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.cid);
        parcel.writeString(this.text);
        parcel.writeInt(this.diggCount);
        parcel.writeByte(this.userDigged ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.userBuried ? (byte) 1 : (byte) 0);
        parcel.writeString(this.replyId);
        parcel.writeString(this.replyToReplyId);
    }

    public static final class ProtoAdapter_FastReplyComment extends ProtoAdapter<FastReplyComment> {
        public ProtoAdapter_FastReplyComment() {
            super(FieldEncoding.LENGTH_DELIMITED, FastReplyComment.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FastReplyComment fastReplyComment) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, fastReplyComment.cid) + protoAdapter.encodedSizeWithTag(2, fastReplyComment.text) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(fastReplyComment.diggCount));
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, Boolean.valueOf(fastReplyComment.userDigged)) + protoAdapter2.encodedSizeWithTag(5, Boolean.valueOf(fastReplyComment.userBuried)) + protoAdapter.encodedSizeWithTag(6, fastReplyComment.replyId) + protoAdapter.encodedSizeWithTag(7, fastReplyComment.replyToReplyId) + fastReplyComment.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FastReplyComment decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.cid(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.digg_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.user_digged(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.user_buried(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 6:
                            builder.reply_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.reply_to_reply_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FastReplyComment fastReplyComment) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, fastReplyComment.cid);
            protoAdapter.encodeWithTag(protoWriter, 2, fastReplyComment.text);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(fastReplyComment.diggCount));
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            protoAdapter2.encodeWithTag(protoWriter, 4, Boolean.valueOf(fastReplyComment.userDigged));
            protoAdapter2.encodeWithTag(protoWriter, 5, Boolean.valueOf(fastReplyComment.userBuried));
            protoAdapter.encodeWithTag(protoWriter, 6, fastReplyComment.replyId);
            protoAdapter.encodeWithTag(protoWriter, 7, fastReplyComment.replyToReplyId);
            protoWriter.writeBytes(fastReplyComment.unknownFields());
        }
    }

    public FastReplyComment() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FastReplyComment, Builder> {
        public String cid;
        public int digg_count;
        public String reply_id;
        public String reply_to_reply_id;
        public String text;
        public boolean user_buried;
        public boolean user_digged;

        @Override // com.squareup.wire.Message.Builder
        public FastReplyComment build() {
            return new FastReplyComment(this.cid, this.text, Integer.valueOf(this.digg_count), Boolean.valueOf(this.user_digged), Boolean.valueOf(this.user_buried), this.reply_id, this.reply_to_reply_id, buildUnknownFields());
        }

        public Builder cid(String str) {
            this.cid = str;
            return this;
        }

        public Builder reply_id(String str) {
            this.reply_id = str;
            return this;
        }

        public Builder reply_to_reply_id(String str) {
            this.reply_to_reply_id = str;
            return this;
        }

        public Builder text(String str) {
            this.text = str;
            return this;
        }

        public Builder digg_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.digg_count = num.intValue();
            return this;
        }

        public Builder user_buried(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.user_buried = bool.booleanValue();
            return this;
        }

        public Builder user_digged(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.user_digged = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cid = this.cid;
        builder.text = this.text;
        builder.digg_count = this.diggCount;
        builder.user_digged = this.userDigged;
        builder.user_buried = this.userBuried;
        builder.reply_id = this.replyId;
        builder.reply_to_reply_id = this.replyToReplyId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.cid, this.text, Integer.valueOf(this.diggCount), Boolean.valueOf(this.userDigged), Boolean.valueOf(this.userBuried), this.replyId, this.replyToReplyId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cid != null) {
            sb.append(", cid=");
            sb.append(this.cid);
        }
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        sb.append(", digg_count=");
        sb.append(this.diggCount);
        sb.append(", user_digged=");
        sb.append(this.userDigged);
        sb.append(", user_buried=");
        sb.append(this.userBuried);
        if (this.replyId != null) {
            sb.append(", reply_id=");
            sb.append(this.replyId);
        }
        if (this.replyToReplyId != null) {
            sb.append(", reply_to_reply_id=");
            sb.append(this.replyToReplyId);
        }
        sb.replace(0, 2, "FastReplyComment{");
        sb.append('}');
        return sb.toString();
    }

    public FastReplyComment(Parcel parcel) {
        boolean z;
        super(parcel);
        this.cid = parcel.readString();
        this.text = parcel.readString();
        this.diggCount = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.userDigged = z;
        this.userBuried = parcel.readByte() != 0;
        this.replyId = parcel.readString();
        this.replyToReplyId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FastReplyComment)) {
            return false;
        }
        FastReplyComment fastReplyComment = (FastReplyComment) obj;
        if (unknownFields().equals(fastReplyComment.unknownFields()) && Internal.equals(this.cid, fastReplyComment.cid) && Internal.equals(this.text, fastReplyComment.text) && Internal.equals(Integer.valueOf(this.diggCount), Integer.valueOf(fastReplyComment.diggCount)) && Internal.equals(Boolean.valueOf(this.userDigged), Boolean.valueOf(fastReplyComment.userDigged)) && Internal.equals(Boolean.valueOf(this.userBuried), Boolean.valueOf(fastReplyComment.userBuried)) && Internal.equals(this.replyId, fastReplyComment.replyId) && Internal.equals(this.replyToReplyId, fastReplyComment.replyToReplyId)) {
            return true;
        }
        return false;
    }

    public FastReplyComment(String str, String str2, Integer num, Boolean bool, Boolean bool2, String str3, String str4) {
        this(str, str2, num, bool, bool2, str3, str4, ByteString.EMPTY);
    }

    public FastReplyComment(String str, String str2, Integer num, Boolean bool, Boolean bool2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cid = str;
        this.text = str2;
        this.diggCount = num.intValue();
        this.userDigged = bool.booleanValue();
        this.userBuried = bool2.booleanValue();
        this.replyId = str3;
        this.replyToReplyId = str4;
    }
}
