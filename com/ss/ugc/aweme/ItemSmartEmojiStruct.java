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
public final class ItemSmartEmojiStruct extends Message<ItemSmartEmojiStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String content;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String name;
    public static final Parcelable.Creator<ItemSmartEmojiStruct> CREATOR = new C445510HSg(ItemSmartEmojiStruct.class);
    public static final ProtoAdapter<ItemSmartEmojiStruct> ADAPTER = new ProtoAdapter_ItemSmartEmojiStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.name);
        parcel.writeString(this.content);
    }

    public static final class ProtoAdapter_ItemSmartEmojiStruct extends ProtoAdapter<ItemSmartEmojiStruct> {
        public ProtoAdapter_ItemSmartEmojiStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemSmartEmojiStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ItemSmartEmojiStruct itemSmartEmojiStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, itemSmartEmojiStruct.name) + protoAdapter.encodedSizeWithTag(2, itemSmartEmojiStruct.content) + itemSmartEmojiStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ItemSmartEmojiStruct decode(ProtoReader protoReader) {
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
                            builder.content(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.name(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ItemSmartEmojiStruct itemSmartEmojiStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, itemSmartEmojiStruct.name);
            protoAdapter.encodeWithTag(protoWriter, 2, itemSmartEmojiStruct.content);
            protoWriter.writeBytes(itemSmartEmojiStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ItemSmartEmojiStruct, Builder> {
        public String content;
        public String name;

        @Override // com.squareup.wire.Message.Builder
        public ItemSmartEmojiStruct build() {
            return new ItemSmartEmojiStruct(this.name, this.content, buildUnknownFields());
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }
    }

    public ItemSmartEmojiStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.name = this.name;
        builder.content = this.content;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.name, this.content);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        sb.replace(0, 2, "ItemSmartEmojiStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ItemSmartEmojiStruct(Parcel parcel) {
        super(parcel);
        this.name = parcel.readString();
        this.content = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemSmartEmojiStruct)) {
            return false;
        }
        ItemSmartEmojiStruct itemSmartEmojiStruct = (ItemSmartEmojiStruct) obj;
        if (unknownFields().equals(itemSmartEmojiStruct.unknownFields()) && Internal.equals(this.name, itemSmartEmojiStruct.name) && Internal.equals(this.content, itemSmartEmojiStruct.content)) {
            return true;
        }
        return false;
    }

    public ItemSmartEmojiStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public ItemSmartEmojiStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.content = str2;
    }
}
