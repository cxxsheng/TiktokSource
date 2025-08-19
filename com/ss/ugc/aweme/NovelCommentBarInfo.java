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
public final class NovelCommentBarInfo extends Message<NovelCommentBarInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("book_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String bookId;

    @SerializedName("dark_icon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String darkIcon;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String desc;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String extra;

    @SerializedName("icon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String icon;

    @SerializedName("popup_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 11)
    public String popupData;

    @SerializedName("source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public int source;

    @SerializedName("state")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public int state;

    @SerializedName("tag")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String tag;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String title;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String type;
    public static final Parcelable.Creator<NovelCommentBarInfo> CREATOR = new C445510HSg(NovelCommentBarInfo.class);
    public static final ProtoAdapter<NovelCommentBarInfo> ADAPTER = new ProtoAdapter_NovelCommentBarInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.type);
        parcel.writeString(this.icon);
        parcel.writeString(this.tag);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeString(this.extra);
        parcel.writeInt(this.state);
        parcel.writeString(this.darkIcon);
        parcel.writeString(this.bookId);
        parcel.writeInt(this.source);
        parcel.writeString(this.popupData);
    }

    public static final class ProtoAdapter_NovelCommentBarInfo extends ProtoAdapter<NovelCommentBarInfo> {
        public ProtoAdapter_NovelCommentBarInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, NovelCommentBarInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(NovelCommentBarInfo novelCommentBarInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, novelCommentBarInfo.type) + protoAdapter.encodedSizeWithTag(2, novelCommentBarInfo.icon) + protoAdapter.encodedSizeWithTag(3, novelCommentBarInfo.tag) + protoAdapter.encodedSizeWithTag(4, novelCommentBarInfo.title) + protoAdapter.encodedSizeWithTag(5, novelCommentBarInfo.desc) + protoAdapter.encodedSizeWithTag(6, novelCommentBarInfo.extra);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(7, Integer.valueOf(novelCommentBarInfo.state)) + protoAdapter.encodedSizeWithTag(8, novelCommentBarInfo.darkIcon) + protoAdapter.encodedSizeWithTag(9, novelCommentBarInfo.bookId) + protoAdapter2.encodedSizeWithTag(10, Integer.valueOf(novelCommentBarInfo.source)) + protoAdapter.encodedSizeWithTag(11, novelCommentBarInfo.popupData) + novelCommentBarInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public NovelCommentBarInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.icon(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.tag(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.state(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.dark_icon(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.book_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.source(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 11:
                            builder.popup_data(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, NovelCommentBarInfo novelCommentBarInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, novelCommentBarInfo.type);
            protoAdapter.encodeWithTag(protoWriter, 2, novelCommentBarInfo.icon);
            protoAdapter.encodeWithTag(protoWriter, 3, novelCommentBarInfo.tag);
            protoAdapter.encodeWithTag(protoWriter, 4, novelCommentBarInfo.title);
            protoAdapter.encodeWithTag(protoWriter, 5, novelCommentBarInfo.desc);
            protoAdapter.encodeWithTag(protoWriter, 6, novelCommentBarInfo.extra);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 7, Integer.valueOf(novelCommentBarInfo.state));
            protoAdapter.encodeWithTag(protoWriter, 8, novelCommentBarInfo.darkIcon);
            protoAdapter.encodeWithTag(protoWriter, 9, novelCommentBarInfo.bookId);
            protoAdapter2.encodeWithTag(protoWriter, 10, Integer.valueOf(novelCommentBarInfo.source));
            protoAdapter.encodeWithTag(protoWriter, 11, novelCommentBarInfo.popupData);
            protoWriter.writeBytes(novelCommentBarInfo.unknownFields());
        }
    }

    public NovelCommentBarInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<NovelCommentBarInfo, Builder> {
        public String book_id;
        public String dark_icon;
        public String desc;
        public String extra;
        public String icon;
        public String popup_data;
        public int source;
        public int state;
        public String tag;
        public String title;
        public String type;

        @Override // com.squareup.wire.Message.Builder
        public NovelCommentBarInfo build() {
            return new NovelCommentBarInfo(this.type, this.icon, this.tag, this.title, this.desc, this.extra, Integer.valueOf(this.state), this.dark_icon, this.book_id, Integer.valueOf(this.source), this.popup_data, buildUnknownFields());
        }

        public Builder book_id(String str) {
            this.book_id = str;
            return this;
        }

        public Builder dark_icon(String str) {
            this.dark_icon = str;
            return this;
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder icon(String str) {
            this.icon = str;
            return this;
        }

        public Builder popup_data(String str) {
            this.popup_data = str;
            return this;
        }

        public Builder tag(String str) {
            this.tag = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder type(String str) {
            this.type = str;
            return this;
        }

        public Builder source(Integer num) {
            if (num == null) {
                return this;
            }
            this.source = num.intValue();
            return this;
        }

        public Builder state(Integer num) {
            if (num == null) {
                return this;
            }
            this.state = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.icon = this.icon;
        builder.tag = this.tag;
        builder.title = this.title;
        builder.desc = this.desc;
        builder.extra = this.extra;
        builder.state = this.state;
        builder.dark_icon = this.darkIcon;
        builder.book_id = this.bookId;
        builder.source = this.source;
        builder.popup_data = this.popupData;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.type, this.icon, this.tag, this.title, this.desc, this.extra, Integer.valueOf(this.state), this.darkIcon, this.bookId, Integer.valueOf(this.source), this.popupData);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        if (this.icon != null) {
            sb.append(", icon=");
            sb.append(this.icon);
        }
        if (this.tag != null) {
            sb.append(", tag=");
            sb.append(this.tag);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.append(", state=");
        sb.append(this.state);
        if (this.darkIcon != null) {
            sb.append(", dark_icon=");
            sb.append(this.darkIcon);
        }
        if (this.bookId != null) {
            sb.append(", book_id=");
            sb.append(this.bookId);
        }
        sb.append(", source=");
        sb.append(this.source);
        if (this.popupData != null) {
            sb.append(", popup_data=");
            sb.append(this.popupData);
        }
        sb.replace(0, 2, "NovelCommentBarInfo{");
        sb.append('}');
        return sb.toString();
    }

    public NovelCommentBarInfo(Parcel parcel) {
        super(parcel);
        this.type = parcel.readString();
        this.icon = parcel.readString();
        this.tag = parcel.readString();
        this.title = parcel.readString();
        this.desc = parcel.readString();
        this.extra = parcel.readString();
        this.state = parcel.readInt();
        this.darkIcon = parcel.readString();
        this.bookId = parcel.readString();
        this.source = parcel.readInt();
        this.popupData = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NovelCommentBarInfo)) {
            return false;
        }
        NovelCommentBarInfo novelCommentBarInfo = (NovelCommentBarInfo) obj;
        if (unknownFields().equals(novelCommentBarInfo.unknownFields()) && Internal.equals(this.type, novelCommentBarInfo.type) && Internal.equals(this.icon, novelCommentBarInfo.icon) && Internal.equals(this.tag, novelCommentBarInfo.tag) && Internal.equals(this.title, novelCommentBarInfo.title) && Internal.equals(this.desc, novelCommentBarInfo.desc) && Internal.equals(this.extra, novelCommentBarInfo.extra) && Internal.equals(Integer.valueOf(this.state), Integer.valueOf(novelCommentBarInfo.state)) && Internal.equals(this.darkIcon, novelCommentBarInfo.darkIcon) && Internal.equals(this.bookId, novelCommentBarInfo.bookId) && Internal.equals(Integer.valueOf(this.source), Integer.valueOf(novelCommentBarInfo.source)) && Internal.equals(this.popupData, novelCommentBarInfo.popupData)) {
            return true;
        }
        return false;
    }

    public NovelCommentBarInfo(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, Integer num2, String str9) {
        this(str, str2, str3, str4, str5, str6, num, str7, str8, num2, str9, ByteString.EMPTY);
    }

    public NovelCommentBarInfo(String str, String str2, String str3, String str4, String str5, String str6, Integer num, String str7, String str8, Integer num2, String str9, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = str;
        this.icon = str2;
        this.tag = str3;
        this.title = str4;
        this.desc = str5;
        this.extra = str6;
        this.state = num.intValue();
        this.darkIcon = str7;
        this.bookId = str8;
        this.source = num2.intValue();
        this.popupData = str9;
    }
}
