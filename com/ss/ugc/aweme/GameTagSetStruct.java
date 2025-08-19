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
public final class GameTagSetStruct extends Message<GameTagSetStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("content_type_tag")
    @WireField(adapter = "com.ss.ugc.aweme.ContentTypeTagInfo#ADAPTER", tag = 3)
    public ContentTypeTagInfo contentTypeTag;

    @SerializedName("game_name_tag")
    @WireField(adapter = "com.ss.ugc.aweme.GameTagInfo#ADAPTER", tag = 2)
    public GameTagInfo gameNameTag;

    @SerializedName("is_game")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean isGame;
    public static final Parcelable.Creator<GameTagSetStruct> CREATOR = new C445510HSg(GameTagSetStruct.class);
    public static final ProtoAdapter<GameTagSetStruct> ADAPTER = new ProtoAdapter_GameTagSetStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.isGame ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.gameNameTag, i);
        parcel.writeParcelable(this.contentTypeTag, i);
    }

    public static final class ProtoAdapter_GameTagSetStruct extends ProtoAdapter<GameTagSetStruct> {
        public ProtoAdapter_GameTagSetStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, GameTagSetStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GameTagSetStruct gameTagSetStruct) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(gameTagSetStruct.isGame)) + GameTagInfo.ADAPTER.encodedSizeWithTag(2, gameTagSetStruct.gameNameTag) + ContentTypeTagInfo.ADAPTER.encodedSizeWithTag(3, gameTagSetStruct.contentTypeTag) + gameTagSetStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GameTagSetStruct decode(ProtoReader protoReader) {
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
                                builder.content_type_tag(ContentTypeTagInfo.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.game_name_tag(GameTagInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.is_game(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GameTagSetStruct gameTagSetStruct) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(gameTagSetStruct.isGame));
            GameTagInfo.ADAPTER.encodeWithTag(protoWriter, 2, gameTagSetStruct.gameNameTag);
            ContentTypeTagInfo.ADAPTER.encodeWithTag(protoWriter, 3, gameTagSetStruct.contentTypeTag);
            protoWriter.writeBytes(gameTagSetStruct.unknownFields());
        }
    }

    public GameTagSetStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<GameTagSetStruct, Builder> {
        public ContentTypeTagInfo content_type_tag;
        public GameTagInfo game_name_tag;
        public boolean is_game;

        @Override // com.squareup.wire.Message.Builder
        public GameTagSetStruct build() {
            return new GameTagSetStruct(Boolean.valueOf(this.is_game), this.game_name_tag, this.content_type_tag, buildUnknownFields());
        }

        public Builder content_type_tag(ContentTypeTagInfo contentTypeTagInfo) {
            this.content_type_tag = contentTypeTagInfo;
            return this;
        }

        public Builder game_name_tag(GameTagInfo gameTagInfo) {
            this.game_name_tag = gameTagInfo;
            return this;
        }

        public Builder is_game(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_game = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_game = this.isGame;
        builder.game_name_tag = this.gameNameTag;
        builder.content_type_tag = this.contentTypeTag;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.isGame), this.gameNameTag, this.contentTypeTag);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_game=");
        sb.append(this.isGame);
        if (this.gameNameTag != null) {
            sb.append(", game_name_tag=");
            sb.append(this.gameNameTag);
        }
        if (this.contentTypeTag != null) {
            sb.append(", content_type_tag=");
            sb.append(this.contentTypeTag);
        }
        sb.replace(0, 2, "GameTagSetStruct{");
        sb.append('}');
        return sb.toString();
    }

    public GameTagSetStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isGame = z;
        this.gameNameTag = (GameTagInfo) parcel.readParcelable(GameTagInfo.class.getClassLoader());
        this.contentTypeTag = (ContentTypeTagInfo) parcel.readParcelable(ContentTypeTagInfo.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GameTagSetStruct)) {
            return false;
        }
        GameTagSetStruct gameTagSetStruct = (GameTagSetStruct) obj;
        if (unknownFields().equals(gameTagSetStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.isGame), Boolean.valueOf(gameTagSetStruct.isGame)) && Internal.equals(this.gameNameTag, gameTagSetStruct.gameNameTag) && Internal.equals(this.contentTypeTag, gameTagSetStruct.contentTypeTag)) {
            return true;
        }
        return false;
    }

    public GameTagSetStruct(Boolean bool, GameTagInfo gameTagInfo, ContentTypeTagInfo contentTypeTagInfo) {
        this(bool, gameTagInfo, contentTypeTagInfo, ByteString.EMPTY);
    }

    public GameTagSetStruct(Boolean bool, GameTagInfo gameTagInfo, ContentTypeTagInfo contentTypeTagInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isGame = bool.booleanValue();
        this.gameNameTag = gameTagInfo;
        this.contentTypeTag = contentTypeTagInfo;
    }
}
