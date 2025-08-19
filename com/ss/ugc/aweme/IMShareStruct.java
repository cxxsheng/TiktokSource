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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class IMShareStruct extends Message<IMShareStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("share_records")
    @WireField(adapter = "com.ss.ugc.aweme.IMShareRecordStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<IMShareRecordStruct> shareRecords;

    @SerializedName("show_quick_reply")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean showQuickReply;

    @SerializedName("smart_emoji_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String smartEmojiExtra;

    @SerializedName("smart_emojis")
    @WireField(adapter = "com.ss.ugc.aweme.IMSmartEmojiStruct#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public List<IMSmartEmojiStruct> smartEmojis;
    public static final Parcelable.Creator<IMShareStruct> CREATOR = new C445510HSg(IMShareStruct.class);
    public static final ProtoAdapter<IMShareStruct> ADAPTER = new ProtoAdapter_IMShareStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.shareRecords);
        parcel.writeByte(this.showQuickReply ? (byte) 1 : (byte) 0);
        parcel.writeTypedList(this.smartEmojis);
        parcel.writeString(this.smartEmojiExtra);
    }

    public static final class ProtoAdapter_IMShareStruct extends ProtoAdapter<IMShareStruct> {
        public ProtoAdapter_IMShareStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, IMShareStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(IMShareStruct iMShareStruct) {
            return IMShareRecordStruct.ADAPTER.asRepeated().encodedSizeWithTag(1, iMShareStruct.shareRecords) + ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(iMShareStruct.showQuickReply)) + IMSmartEmojiStruct.ADAPTER.asRepeated().encodedSizeWithTag(3, iMShareStruct.smartEmojis) + ProtoAdapter.STRING.encodedSizeWithTag(4, iMShareStruct.smartEmojiExtra) + iMShareStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public IMShareStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.smart_emoji_extra(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.smart_emojis.add(IMSmartEmojiStruct.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.show_quick_reply(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.share_records.add(IMShareRecordStruct.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, IMShareStruct iMShareStruct) {
            IMShareRecordStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, iMShareStruct.shareRecords);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(iMShareStruct.showQuickReply));
            IMSmartEmojiStruct.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, iMShareStruct.smartEmojis);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, iMShareStruct.smartEmojiExtra);
            protoWriter.writeBytes(iMShareStruct.unknownFields());
        }
    }

    public IMShareStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<IMShareStruct, Builder> {
        public boolean show_quick_reply;
        public String smart_emoji_extra;
        public List<IMShareRecordStruct> share_records = Internal.newMutableList();
        public List<IMSmartEmojiStruct> smart_emojis = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public IMShareStruct build() {
            return new IMShareStruct(this.share_records, Boolean.valueOf(this.show_quick_reply), this.smart_emojis, this.smart_emoji_extra, buildUnknownFields());
        }

        public Builder smart_emoji_extra(String str) {
            this.smart_emoji_extra = str;
            return this;
        }

        public Builder share_records(List<IMShareRecordStruct> list) {
            Internal.checkElementsNotNull(list);
            this.share_records = list;
            return this;
        }

        public Builder smart_emojis(List<IMSmartEmojiStruct> list) {
            Internal.checkElementsNotNull(list);
            this.smart_emojis = list;
            return this;
        }

        public Builder show_quick_reply(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_quick_reply = bool.booleanValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.shareRecords, Boolean.valueOf(this.showQuickReply), this.smartEmojis, this.smartEmojiExtra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.share_records = Internal.copyOf("shareRecords", this.shareRecords);
        builder.show_quick_reply = this.showQuickReply;
        builder.smart_emojis = Internal.copyOf("smartEmojis", this.smartEmojis);
        builder.smart_emoji_extra = this.smartEmojiExtra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<IMShareRecordStruct> list = this.shareRecords;
        if (list != null && !list.isEmpty()) {
            sb.append(", share_records=");
            sb.append(this.shareRecords);
        }
        sb.append(", show_quick_reply=");
        sb.append(this.showQuickReply);
        List<IMSmartEmojiStruct> list2 = this.smartEmojis;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", smart_emojis=");
            sb.append(this.smartEmojis);
        }
        if (this.smartEmojiExtra != null) {
            sb.append(", smart_emoji_extra=");
            sb.append(this.smartEmojiExtra);
        }
        sb.replace(0, 2, "IMShareStruct{");
        sb.append('}');
        return sb.toString();
    }

    public IMShareStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.shareRecords = parcel.createTypedArrayList(IMShareRecordStruct.CREATOR);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.showQuickReply = z;
        this.smartEmojis = parcel.createTypedArrayList(IMSmartEmojiStruct.CREATOR);
        this.smartEmojiExtra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IMShareStruct)) {
            return false;
        }
        IMShareStruct iMShareStruct = (IMShareStruct) obj;
        if (unknownFields().equals(iMShareStruct.unknownFields()) && Internal.equals(this.shareRecords, iMShareStruct.shareRecords) && Internal.equals(Boolean.valueOf(this.showQuickReply), Boolean.valueOf(iMShareStruct.showQuickReply)) && Internal.equals(this.smartEmojis, iMShareStruct.smartEmojis) && Internal.equals(this.smartEmojiExtra, iMShareStruct.smartEmojiExtra)) {
            return true;
        }
        return false;
    }

    public IMShareStruct(List<IMShareRecordStruct> list, Boolean bool, List<IMSmartEmojiStruct> list2, String str) {
        this(list, bool, list2, str, ByteString.EMPTY);
    }

    public IMShareStruct(List<IMShareRecordStruct> list, Boolean bool, List<IMSmartEmojiStruct> list2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.shareRecords = Internal.immutableCopyOf("shareRecords", list);
        this.showQuickReply = bool.booleanValue();
        this.smartEmojis = Internal.immutableCopyOf("smartEmojis", list2);
        this.smartEmojiExtra = str;
    }
}
