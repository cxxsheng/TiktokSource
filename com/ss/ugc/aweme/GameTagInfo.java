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
public final class GameTagInfo extends Message<GameTagInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("game_id_list")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public List<String> gameIdList;

    @SerializedName("tag_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long tagId;

    @SerializedName("tag_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String tagName;
    public static final Parcelable.Creator<GameTagInfo> CREATOR = new C445510HSg(GameTagInfo.class);
    public static final ProtoAdapter<GameTagInfo> ADAPTER = new ProtoAdapter_GameTagInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.tagId);
        parcel.writeString(this.tagName);
        parcel.writeStringList(this.gameIdList);
    }

    public static final class ProtoAdapter_GameTagInfo extends ProtoAdapter<GameTagInfo> {
        public ProtoAdapter_GameTagInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, GameTagInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GameTagInfo gameTagInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(gameTagInfo.tagId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, gameTagInfo.tagName) + protoAdapter.asRepeated().encodedSizeWithTag(3, gameTagInfo.gameIdList) + gameTagInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GameTagInfo decode(ProtoReader protoReader) {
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
                                builder.game_id_list.add(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.tag_name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.tag_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GameTagInfo gameTagInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(gameTagInfo.tagId));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, gameTagInfo.tagName);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, gameTagInfo.gameIdList);
            protoWriter.writeBytes(gameTagInfo.unknownFields());
        }
    }

    public GameTagInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<GameTagInfo, Builder> {
        public List<String> game_id_list = Internal.newMutableList();
        public long tag_id;
        public String tag_name;

        @Override // com.squareup.wire.Message.Builder
        public GameTagInfo build() {
            return new GameTagInfo(Long.valueOf(this.tag_id), this.tag_name, this.game_id_list, buildUnknownFields());
        }

        public Builder tag_name(String str) {
            this.tag_name = str;
            return this;
        }

        public Builder game_id_list(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.game_id_list = list;
            return this;
        }

        public Builder tag_id(Long l) {
            if (l == null) {
                return this;
            }
            this.tag_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tag_id = this.tagId;
        builder.tag_name = this.tagName;
        builder.game_id_list = Internal.copyOf("gameIdList", this.gameIdList);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.tagId), this.tagName, this.gameIdList);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", tag_id=");
        sb.append(this.tagId);
        if (this.tagName != null) {
            sb.append(", tag_name=");
            sb.append(this.tagName);
        }
        List<String> list = this.gameIdList;
        if (list != null && !list.isEmpty()) {
            sb.append(", game_id_list=");
            sb.append(this.gameIdList);
        }
        sb.replace(0, 2, "GameTagInfo{");
        sb.append('}');
        return sb.toString();
    }

    public GameTagInfo(Parcel parcel) {
        super(parcel);
        this.tagId = parcel.readLong();
        this.tagName = parcel.readString();
        this.gameIdList = parcel.createStringArrayList();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GameTagInfo)) {
            return false;
        }
        GameTagInfo gameTagInfo = (GameTagInfo) obj;
        if (unknownFields().equals(gameTagInfo.unknownFields()) && Internal.equals(Long.valueOf(this.tagId), Long.valueOf(gameTagInfo.tagId)) && Internal.equals(this.tagName, gameTagInfo.tagName) && Internal.equals(this.gameIdList, gameTagInfo.gameIdList)) {
            return true;
        }
        return false;
    }

    public GameTagInfo(Long l, String str, List<String> list) {
        this(l, str, list, ByteString.EMPTY);
    }

    public GameTagInfo(Long l, String str, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tagId = l.longValue();
        this.tagName = str;
        this.gameIdList = Internal.immutableCopyOf("gameIdList", list);
    }
}
