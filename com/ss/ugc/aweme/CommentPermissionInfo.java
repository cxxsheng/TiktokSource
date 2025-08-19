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
public final class CommentPermissionInfo extends Message<CommentPermissionInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("can_comment")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public boolean canComment;

    @SerializedName("comment_permission_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int commentPermissionStatus;

    @SerializedName("item_detail_entry")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 3)
    public boolean itemDetailEntry;

    @SerializedName("press_entry")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 4)
    public boolean pressEntry;

    @SerializedName("toast_guide")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 5)
    public boolean toastGuide;
    public static final Parcelable.Creator<CommentPermissionInfo> CREATOR = new C445510HSg(CommentPermissionInfo.class);
    public static final ProtoAdapter<CommentPermissionInfo> ADAPTER = new ProtoAdapter_CommentPermissionInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.commentPermissionStatus);
        parcel.writeByte(this.canComment ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.itemDetailEntry ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.pressEntry ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.toastGuide ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_CommentPermissionInfo extends ProtoAdapter<CommentPermissionInfo> {
        public ProtoAdapter_CommentPermissionInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, CommentPermissionInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommentPermissionInfo decode(ProtoReader protoReader) {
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
                                        builder.toast_guide(ProtoAdapter.BOOL.decode(protoReader));
                                    }
                                } else {
                                    builder.press_entry(ProtoAdapter.BOOL.decode(protoReader));
                                }
                            } else {
                                builder.item_detail_entry(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.can_comment(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.comment_permission_status(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CommentPermissionInfo commentPermissionInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(commentPermissionInfo.commentPermissionStatus));
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Boolean.valueOf(commentPermissionInfo.canComment)) + protoAdapter.encodedSizeWithTag(3, Boolean.valueOf(commentPermissionInfo.itemDetailEntry)) + protoAdapter.encodedSizeWithTag(4, Boolean.valueOf(commentPermissionInfo.pressEntry)) + protoAdapter.encodedSizeWithTag(5, Boolean.valueOf(commentPermissionInfo.toastGuide)) + commentPermissionInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CommentPermissionInfo commentPermissionInfo) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(commentPermissionInfo.commentPermissionStatus));
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 2, Boolean.valueOf(commentPermissionInfo.canComment));
            protoAdapter.encodeWithTag(protoWriter, 3, Boolean.valueOf(commentPermissionInfo.itemDetailEntry));
            protoAdapter.encodeWithTag(protoWriter, 4, Boolean.valueOf(commentPermissionInfo.pressEntry));
            protoAdapter.encodeWithTag(protoWriter, 5, Boolean.valueOf(commentPermissionInfo.toastGuide));
            protoWriter.writeBytes(commentPermissionInfo.unknownFields());
        }
    }

    public CommentPermissionInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CommentPermissionInfo, Builder> {
        public boolean can_comment;
        public int comment_permission_status;
        public boolean item_detail_entry;
        public boolean press_entry;
        public boolean toast_guide;

        @Override // com.squareup.wire.Message.Builder
        public CommentPermissionInfo build() {
            return new CommentPermissionInfo(Integer.valueOf(this.comment_permission_status), Boolean.valueOf(this.can_comment), Boolean.valueOf(this.item_detail_entry), Boolean.valueOf(this.press_entry), Boolean.valueOf(this.toast_guide), buildUnknownFields());
        }

        public Builder can_comment(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.can_comment = bool.booleanValue();
            return this;
        }

        public Builder comment_permission_status(Integer num) {
            if (num == null) {
                return this;
            }
            this.comment_permission_status = num.intValue();
            return this;
        }

        public Builder item_detail_entry(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.item_detail_entry = bool.booleanValue();
            return this;
        }

        public Builder press_entry(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.press_entry = bool.booleanValue();
            return this;
        }

        public Builder toast_guide(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.toast_guide = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.comment_permission_status = this.commentPermissionStatus;
        builder.can_comment = this.canComment;
        builder.item_detail_entry = this.itemDetailEntry;
        builder.press_entry = this.pressEntry;
        builder.toast_guide = this.toastGuide;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.commentPermissionStatus), Boolean.valueOf(this.canComment), Boolean.valueOf(this.itemDetailEntry), Boolean.valueOf(this.pressEntry), Boolean.valueOf(this.toastGuide));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", comment_permission_status=");
        sb.append(this.commentPermissionStatus);
        sb.append(", can_comment=");
        sb.append(this.canComment);
        sb.append(", item_detail_entry=");
        sb.append(this.itemDetailEntry);
        sb.append(", press_entry=");
        sb.append(this.pressEntry);
        sb.append(", toast_guide=");
        sb.append(this.toastGuide);
        sb.replace(0, 2, "CommentPermissionInfo{");
        sb.append('}');
        return sb.toString();
    }

    public CommentPermissionInfo(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        super(parcel);
        this.commentPermissionStatus = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.canComment = z;
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.itemDetailEntry = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.pressEntry = z3;
        this.toastGuide = parcel.readByte() != 0;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommentPermissionInfo)) {
            return false;
        }
        CommentPermissionInfo commentPermissionInfo = (CommentPermissionInfo) obj;
        if (unknownFields().equals(commentPermissionInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.commentPermissionStatus), Integer.valueOf(commentPermissionInfo.commentPermissionStatus)) && Internal.equals(Boolean.valueOf(this.canComment), Boolean.valueOf(commentPermissionInfo.canComment)) && Internal.equals(Boolean.valueOf(this.itemDetailEntry), Boolean.valueOf(commentPermissionInfo.itemDetailEntry)) && Internal.equals(Boolean.valueOf(this.pressEntry), Boolean.valueOf(commentPermissionInfo.pressEntry)) && Internal.equals(Boolean.valueOf(this.toastGuide), Boolean.valueOf(commentPermissionInfo.toastGuide))) {
            return true;
        }
        return false;
    }

    public CommentPermissionInfo(Integer num, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
        this(num, bool, bool2, bool3, bool4, ByteString.EMPTY);
    }

    public CommentPermissionInfo(Integer num, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.commentPermissionStatus = num.intValue();
        this.canComment = bool.booleanValue();
        this.itemDetailEntry = bool2.booleanValue();
        this.pressEntry = bool3.booleanValue();
        this.toastGuide = bool4.booleanValue();
    }
}
