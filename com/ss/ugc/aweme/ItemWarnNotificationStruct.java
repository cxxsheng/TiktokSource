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
public final class ItemWarnNotificationStruct extends Message<ItemWarnNotificationStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public String content;

    @SerializedName("show")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public boolean show;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int type;

    @SerializedName("url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String url;
    public static final Parcelable.Creator<ItemWarnNotificationStruct> CREATOR = new C445510HSg(ItemWarnNotificationStruct.class);
    public static final ProtoAdapter<ItemWarnNotificationStruct> ADAPTER = new ProtoAdapter_ItemWarnNotificationStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeByte(this.show ? (byte) 1 : (byte) 0);
        parcel.writeString(this.content);
        parcel.writeString(this.url);
    }

    public static final class ProtoAdapter_ItemWarnNotificationStruct extends ProtoAdapter<ItemWarnNotificationStruct> {
        public ProtoAdapter_ItemWarnNotificationStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ItemWarnNotificationStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ItemWarnNotificationStruct itemWarnNotificationStruct) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(itemWarnNotificationStruct.type)) + ProtoAdapter.BOOL.encodedSizeWithTag(2, Boolean.valueOf(itemWarnNotificationStruct.show));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, itemWarnNotificationStruct.content) + protoAdapter.encodedSizeWithTag(4, itemWarnNotificationStruct.url) + itemWarnNotificationStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ItemWarnNotificationStruct decode(ProtoReader protoReader) {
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
                                    builder.url(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.content(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.show(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ItemWarnNotificationStruct itemWarnNotificationStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(itemWarnNotificationStruct.type));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, Boolean.valueOf(itemWarnNotificationStruct.show));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, itemWarnNotificationStruct.content);
            protoAdapter.encodeWithTag(protoWriter, 4, itemWarnNotificationStruct.url);
            protoWriter.writeBytes(itemWarnNotificationStruct.unknownFields());
        }
    }

    public ItemWarnNotificationStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ItemWarnNotificationStruct, Builder> {
        public String content;
        public boolean show;
        public int type;
        public String url;

        @Override // com.squareup.wire.Message.Builder
        public ItemWarnNotificationStruct build() {
            return new ItemWarnNotificationStruct(Integer.valueOf(this.type), Boolean.valueOf(this.show), this.content, this.url, buildUnknownFields());
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }

        public Builder url(String str) {
            this.url = str;
            return this;
        }

        public Builder show(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show = bool.booleanValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.show = this.show;
        builder.content = this.content;
        builder.url = this.url;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), Boolean.valueOf(this.show), this.content, this.url);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", show=");
        sb.append(this.show);
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (this.url != null) {
            sb.append(", url=");
            sb.append(this.url);
        }
        sb.replace(0, 2, "ItemWarnNotificationStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ItemWarnNotificationStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.type = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.show = z;
        this.content = parcel.readString();
        this.url = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ItemWarnNotificationStruct)) {
            return false;
        }
        ItemWarnNotificationStruct itemWarnNotificationStruct = (ItemWarnNotificationStruct) obj;
        if (unknownFields().equals(itemWarnNotificationStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(itemWarnNotificationStruct.type)) && Internal.equals(Boolean.valueOf(this.show), Boolean.valueOf(itemWarnNotificationStruct.show)) && Internal.equals(this.content, itemWarnNotificationStruct.content) && Internal.equals(this.url, itemWarnNotificationStruct.url)) {
            return true;
        }
        return false;
    }

    public ItemWarnNotificationStruct(Integer num, Boolean bool, String str, String str2) {
        this(num, bool, str, str2, ByteString.EMPTY);
    }

    public ItemWarnNotificationStruct(Integer num, Boolean bool, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.show = bool.booleanValue();
        this.content = str;
        this.url = str2;
    }
}
