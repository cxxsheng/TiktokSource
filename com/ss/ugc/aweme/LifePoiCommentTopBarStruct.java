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
public final class LifePoiCommentTopBarStruct extends Message<LifePoiCommentTopBarStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String extra;

    @SerializedName("priority_high_suggest_word")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public boolean priorityHighSuggestWord;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String schema;

    @SerializedName("tips_word")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String tipsWord;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String title;

    @SerializedName("track_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String trackInfo;
    public static final Parcelable.Creator<LifePoiCommentTopBarStruct> CREATOR = new C445510HSg(LifePoiCommentTopBarStruct.class);
    public static final ProtoAdapter<LifePoiCommentTopBarStruct> ADAPTER = new ProtoAdapter_LifePoiCommentTopBarStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeString(this.tipsWord);
        parcel.writeString(this.schema);
        parcel.writeString(this.trackInfo);
        parcel.writeString(this.extra);
        parcel.writeByte(this.priorityHighSuggestWord ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_LifePoiCommentTopBarStruct extends ProtoAdapter<LifePoiCommentTopBarStruct> {
        public ProtoAdapter_LifePoiCommentTopBarStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LifePoiCommentTopBarStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LifePoiCommentTopBarStruct lifePoiCommentTopBarStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, lifePoiCommentTopBarStruct.title) + protoAdapter.encodedSizeWithTag(2, lifePoiCommentTopBarStruct.tipsWord) + protoAdapter.encodedSizeWithTag(3, lifePoiCommentTopBarStruct.schema) + protoAdapter.encodedSizeWithTag(4, lifePoiCommentTopBarStruct.trackInfo) + protoAdapter.encodedSizeWithTag(5, lifePoiCommentTopBarStruct.extra) + ProtoAdapter.BOOL.encodedSizeWithTag(6, Boolean.valueOf(lifePoiCommentTopBarStruct.priorityHighSuggestWord)) + lifePoiCommentTopBarStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LifePoiCommentTopBarStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.tips_word(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.track_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.priority_high_suggest_word(ProtoAdapter.BOOL.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, LifePoiCommentTopBarStruct lifePoiCommentTopBarStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, lifePoiCommentTopBarStruct.title);
            protoAdapter.encodeWithTag(protoWriter, 2, lifePoiCommentTopBarStruct.tipsWord);
            protoAdapter.encodeWithTag(protoWriter, 3, lifePoiCommentTopBarStruct.schema);
            protoAdapter.encodeWithTag(protoWriter, 4, lifePoiCommentTopBarStruct.trackInfo);
            protoAdapter.encodeWithTag(protoWriter, 5, lifePoiCommentTopBarStruct.extra);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, Boolean.valueOf(lifePoiCommentTopBarStruct.priorityHighSuggestWord));
            protoWriter.writeBytes(lifePoiCommentTopBarStruct.unknownFields());
        }
    }

    public LifePoiCommentTopBarStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LifePoiCommentTopBarStruct, Builder> {
        public String extra;
        public boolean priority_high_suggest_word;
        public String schema;
        public String tips_word;
        public String title;
        public String track_info;

        @Override // com.squareup.wire.Message.Builder
        public LifePoiCommentTopBarStruct build() {
            return new LifePoiCommentTopBarStruct(this.title, this.tips_word, this.schema, this.track_info, this.extra, Boolean.valueOf(this.priority_high_suggest_word), buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }

        public Builder tips_word(String str) {
            this.tips_word = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder track_info(String str) {
            this.track_info = str;
            return this;
        }

        public Builder priority_high_suggest_word(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.priority_high_suggest_word = bool.booleanValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, this.tipsWord, this.schema, this.trackInfo, this.extra, Boolean.valueOf(this.priorityHighSuggestWord));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.tips_word = this.tipsWord;
        builder.schema = this.schema;
        builder.track_info = this.trackInfo;
        builder.extra = this.extra;
        builder.priority_high_suggest_word = this.priorityHighSuggestWord;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.tipsWord != null) {
            sb.append(", tips_word=");
            sb.append(this.tipsWord);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        if (this.trackInfo != null) {
            sb.append(", track_info=");
            sb.append(this.trackInfo);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.append(", priority_high_suggest_word=");
        sb.append(this.priorityHighSuggestWord);
        sb.replace(0, 2, "LifePoiCommentTopBarStruct{");
        sb.append('}');
        return sb.toString();
    }

    public LifePoiCommentTopBarStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.title = parcel.readString();
        this.tipsWord = parcel.readString();
        this.schema = parcel.readString();
        this.trackInfo = parcel.readString();
        this.extra = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.priorityHighSuggestWord = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LifePoiCommentTopBarStruct)) {
            return false;
        }
        LifePoiCommentTopBarStruct lifePoiCommentTopBarStruct = (LifePoiCommentTopBarStruct) obj;
        if (unknownFields().equals(lifePoiCommentTopBarStruct.unknownFields()) && Internal.equals(this.title, lifePoiCommentTopBarStruct.title) && Internal.equals(this.tipsWord, lifePoiCommentTopBarStruct.tipsWord) && Internal.equals(this.schema, lifePoiCommentTopBarStruct.schema) && Internal.equals(this.trackInfo, lifePoiCommentTopBarStruct.trackInfo) && Internal.equals(this.extra, lifePoiCommentTopBarStruct.extra) && Internal.equals(Boolean.valueOf(this.priorityHighSuggestWord), Boolean.valueOf(lifePoiCommentTopBarStruct.priorityHighSuggestWord))) {
            return true;
        }
        return false;
    }

    public LifePoiCommentTopBarStruct(String str, String str2, String str3, String str4, String str5, Boolean bool) {
        this(str, str2, str3, str4, str5, bool, ByteString.EMPTY);
    }

    public LifePoiCommentTopBarStruct(String str, String str2, String str3, String str4, String str5, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.tipsWord = str2;
        this.schema = str3;
        this.trackInfo = str4;
        this.extra = str5;
        this.priorityHighSuggestWord = bool.booleanValue();
    }
}
