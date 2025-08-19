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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class CommentBarStruct extends Message<CommentBarStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("dark_icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 9)
    public UrlModel darkIcon;

    @SerializedName("expira_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public long expiraTime;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String extra;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String id;

    @SerializedName("intro")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String intro;

    @SerializedName("light_icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 8)
    public UrlModel lightIcon;

    @SerializedName("priority_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 10)
    public int priorityType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String title;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;

    @SerializedName("url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String url;
    public static final Parcelable.Creator<CommentBarStruct> CREATOR = new C445510HSg(CommentBarStruct.class);
    public static final ProtoAdapter<CommentBarStruct> ADAPTER = new ProtoAdapter_CommentBarStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeString(this.id);
        parcel.writeString(this.title);
        parcel.writeString(this.url);
        parcel.writeString(this.intro);
        parcel.writeString(this.extra);
        parcel.writeLong(this.expiraTime);
        parcel.writeParcelable(this.lightIcon, i);
        parcel.writeParcelable(this.darkIcon, i);
        parcel.writeInt(this.priorityType);
    }

    public static final class ProtoAdapter_CommentBarStruct extends ProtoAdapter<CommentBarStruct> {
        public ProtoAdapter_CommentBarStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, CommentBarStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CommentBarStruct commentBarStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(commentBarStruct.type));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, commentBarStruct.id) + protoAdapter2.encodedSizeWithTag(3, commentBarStruct.title) + protoAdapter2.encodedSizeWithTag(4, commentBarStruct.url) + protoAdapter2.encodedSizeWithTag(5, commentBarStruct.intro) + protoAdapter2.encodedSizeWithTag(6, commentBarStruct.extra) + ProtoAdapter.INT64.encodedSizeWithTag(7, Long.valueOf(commentBarStruct.expiraTime));
            ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(8, commentBarStruct.lightIcon) + protoAdapter3.encodedSizeWithTag(9, commentBarStruct.darkIcon) + protoAdapter.encodedSizeWithTag(10, Integer.valueOf(commentBarStruct.priorityType)) + commentBarStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CommentBarStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.intro(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.expira_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.light_icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.dark_icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 10:
                            builder.priority_type(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, CommentBarStruct commentBarStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(commentBarStruct.type));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, commentBarStruct.id);
            protoAdapter2.encodeWithTag(protoWriter, 3, commentBarStruct.title);
            protoAdapter2.encodeWithTag(protoWriter, 4, commentBarStruct.url);
            protoAdapter2.encodeWithTag(protoWriter, 5, commentBarStruct.intro);
            protoAdapter2.encodeWithTag(protoWriter, 6, commentBarStruct.extra);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 7, Long.valueOf(commentBarStruct.expiraTime));
            ProtoAdapter<UrlModel> protoAdapter3 = UrlModel.ADAPTER;
            protoAdapter3.encodeWithTag(protoWriter, 8, commentBarStruct.lightIcon);
            protoAdapter3.encodeWithTag(protoWriter, 9, commentBarStruct.darkIcon);
            protoAdapter.encodeWithTag(protoWriter, 10, Integer.valueOf(commentBarStruct.priorityType));
            protoWriter.writeBytes(commentBarStruct.unknownFields());
        }
    }

    public CommentBarStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<CommentBarStruct, Builder> {
        public UrlModel dark_icon;
        public long expira_time;
        public String extra;
        public String id;
        public String intro;
        public UrlModel light_icon;
        public int priority_type;
        public String title;
        public int type;
        public String url;

        @Override // com.squareup.wire.Message.Builder
        public CommentBarStruct build() {
            return new CommentBarStruct(Integer.valueOf(this.type), this.id, this.title, this.url, this.intro, this.extra, Long.valueOf(this.expira_time), this.light_icon, this.dark_icon, Integer.valueOf(this.priority_type), buildUnknownFields());
        }

        public Builder dark_icon(UrlModel urlModel) {
            this.dark_icon = urlModel;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder intro(String str) {
            this.intro = str;
            return this;
        }

        public Builder light_icon(UrlModel urlModel) {
            this.light_icon = urlModel;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder url(String str) {
            this.url = str;
            return this;
        }

        public Builder expira_time(Long l) {
            if (l == null) {
                return this;
            }
            this.expira_time = l.longValue();
            return this;
        }

        public Builder priority_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.priority_type = num.intValue();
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
        builder.id = this.id;
        builder.title = this.title;
        builder.url = this.url;
        builder.intro = this.intro;
        builder.extra = this.extra;
        builder.expira_time = this.expiraTime;
        builder.light_icon = this.lightIcon;
        builder.dark_icon = this.darkIcon;
        builder.priority_type = this.priorityType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), this.id, this.title, this.url, this.intro, this.extra, Long.valueOf(this.expiraTime), this.lightIcon, this.darkIcon, Integer.valueOf(this.priorityType));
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
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.url != null) {
            sb.append(", url=");
            sb.append(this.url);
        }
        if (this.intro != null) {
            sb.append(", intro=");
            sb.append(this.intro);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.append(", expira_time=");
        sb.append(this.expiraTime);
        if (this.lightIcon != null) {
            sb.append(", light_icon=");
            sb.append(this.lightIcon);
        }
        if (this.darkIcon != null) {
            sb.append(", dark_icon=");
            sb.append(this.darkIcon);
        }
        sb.append(", priority_type=");
        sb.append(this.priorityType);
        sb.replace(0, 2, "CommentBarStruct{");
        sb.append('}');
        return sb.toString();
    }

    public CommentBarStruct(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.id = parcel.readString();
        this.title = parcel.readString();
        this.url = parcel.readString();
        this.intro = parcel.readString();
        this.extra = parcel.readString();
        this.expiraTime = parcel.readLong();
        this.lightIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.darkIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.priorityType = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CommentBarStruct)) {
            return false;
        }
        CommentBarStruct commentBarStruct = (CommentBarStruct) obj;
        if (unknownFields().equals(commentBarStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(commentBarStruct.type)) && Internal.equals(this.id, commentBarStruct.id) && Internal.equals(this.title, commentBarStruct.title) && Internal.equals(this.url, commentBarStruct.url) && Internal.equals(this.intro, commentBarStruct.intro) && Internal.equals(this.extra, commentBarStruct.extra) && Internal.equals(Long.valueOf(this.expiraTime), Long.valueOf(commentBarStruct.expiraTime)) && Internal.equals(this.lightIcon, commentBarStruct.lightIcon) && Internal.equals(this.darkIcon, commentBarStruct.darkIcon) && Internal.equals(Integer.valueOf(this.priorityType), Integer.valueOf(commentBarStruct.priorityType))) {
            return true;
        }
        return false;
    }

    public CommentBarStruct(Integer num, String str, String str2, String str3, String str4, String str5, Long l, UrlModel urlModel, UrlModel urlModel2, Integer num2) {
        this(num, str, str2, str3, str4, str5, l, urlModel, urlModel2, num2, ByteString.EMPTY);
    }

    public CommentBarStruct(Integer num, String str, String str2, String str3, String str4, String str5, Long l, UrlModel urlModel, UrlModel urlModel2, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.id = str;
        this.title = str2;
        this.url = str3;
        this.intro = str4;
        this.extra = str5;
        this.expiraTime = l.longValue();
        this.lightIcon = urlModel;
        this.darkIcon = urlModel2;
        this.priorityType = num2.intValue();
    }
}
