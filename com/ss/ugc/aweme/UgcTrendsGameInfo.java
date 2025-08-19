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
public final class UgcTrendsGameInfo extends Message<UgcTrendsGameInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("game_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String gameId;

    @SerializedName("map_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String mapId;
    public static final Parcelable.Creator<UgcTrendsGameInfo> CREATOR = new C445510HSg(UgcTrendsGameInfo.class);
    public static final ProtoAdapter<UgcTrendsGameInfo> ADAPTER = new ProtoAdapter_UgcTrendsGameInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.gameId);
        parcel.writeString(this.mapId);
    }

    public static final class ProtoAdapter_UgcTrendsGameInfo extends ProtoAdapter<UgcTrendsGameInfo> {
        public ProtoAdapter_UgcTrendsGameInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, UgcTrendsGameInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UgcTrendsGameInfo ugcTrendsGameInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, ugcTrendsGameInfo.gameId) + protoAdapter.encodedSizeWithTag(2, ugcTrendsGameInfo.mapId) + ugcTrendsGameInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UgcTrendsGameInfo decode(ProtoReader protoReader) {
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
                            builder.map_id(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.game_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UgcTrendsGameInfo ugcTrendsGameInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, ugcTrendsGameInfo.gameId);
            protoAdapter.encodeWithTag(protoWriter, 2, ugcTrendsGameInfo.mapId);
            protoWriter.writeBytes(ugcTrendsGameInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UgcTrendsGameInfo, Builder> {
        public String game_id;
        public String map_id;

        @Override // com.squareup.wire.Message.Builder
        public UgcTrendsGameInfo build() {
            return new UgcTrendsGameInfo(this.game_id, this.map_id, buildUnknownFields());
        }

        public Builder game_id(String str) {
            this.game_id = str;
            return this;
        }

        public Builder map_id(String str) {
            this.map_id = str;
            return this;
        }
    }

    public UgcTrendsGameInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.game_id = this.gameId;
        builder.map_id = this.mapId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.gameId, this.mapId);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.gameId != null) {
            sb.append(", game_id=");
            sb.append(this.gameId);
        }
        if (this.mapId != null) {
            sb.append(", map_id=");
            sb.append(this.mapId);
        }
        sb.replace(0, 2, "UgcTrendsGameInfo{");
        sb.append('}');
        return sb.toString();
    }

    public UgcTrendsGameInfo(Parcel parcel) {
        super(parcel);
        this.gameId = parcel.readString();
        this.mapId = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UgcTrendsGameInfo)) {
            return false;
        }
        UgcTrendsGameInfo ugcTrendsGameInfo = (UgcTrendsGameInfo) obj;
        if (unknownFields().equals(ugcTrendsGameInfo.unknownFields()) && Internal.equals(this.gameId, ugcTrendsGameInfo.gameId) && Internal.equals(this.mapId, ugcTrendsGameInfo.mapId)) {
            return true;
        }
        return false;
    }

    public UgcTrendsGameInfo(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public UgcTrendsGameInfo(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.gameId = str;
        this.mapId = str2;
    }
}
