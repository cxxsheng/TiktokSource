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
public final class AiSearchStruct extends Message<AiSearchStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ai_search_share_replay_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String aiSearchShareReplaySchema;

    @SerializedName("has_ai_search_summary")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean hasAiSearchSummary;

    @SerializedName("show_ai_entrance")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean showAiEntrance;
    public static final Parcelable.Creator<AiSearchStruct> CREATOR = new C445510HSg(AiSearchStruct.class);
    public static final ProtoAdapter<AiSearchStruct> ADAPTER = new ProtoAdapter_AiSearchStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.hasAiSearchSummary ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.showAiEntrance ? (byte) 1 : (byte) 0);
        parcel.writeString(this.aiSearchShareReplaySchema);
    }

    public static final class ProtoAdapter_AiSearchStruct extends ProtoAdapter<AiSearchStruct> {
        public ProtoAdapter_AiSearchStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, AiSearchStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AiSearchStruct aiSearchStruct) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            return protoAdapter.encodedSizeWithTag(1, Boolean.valueOf(aiSearchStruct.hasAiSearchSummary)) + protoAdapter.encodedSizeWithTag(2, Boolean.valueOf(aiSearchStruct.showAiEntrance)) + ProtoAdapter.STRING.encodedSizeWithTag(3, aiSearchStruct.aiSearchShareReplaySchema) + aiSearchStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AiSearchStruct decode(ProtoReader protoReader) {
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
                                builder.ai_search_share_replay_schema(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.show_ai_entrance(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.has_ai_search_summary(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AiSearchStruct aiSearchStruct) {
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 1, Boolean.valueOf(aiSearchStruct.hasAiSearchSummary));
            protoAdapter.encodeWithTag(protoWriter, 2, Boolean.valueOf(aiSearchStruct.showAiEntrance));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, aiSearchStruct.aiSearchShareReplaySchema);
            protoWriter.writeBytes(aiSearchStruct.unknownFields());
        }
    }

    public AiSearchStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<AiSearchStruct, Builder> {
        public String ai_search_share_replay_schema;
        public boolean has_ai_search_summary;
        public boolean show_ai_entrance;

        @Override // com.squareup.wire.Message.Builder
        public AiSearchStruct build() {
            return new AiSearchStruct(Boolean.valueOf(this.has_ai_search_summary), Boolean.valueOf(this.show_ai_entrance), this.ai_search_share_replay_schema, buildUnknownFields());
        }

        public Builder ai_search_share_replay_schema(String str) {
            this.ai_search_share_replay_schema = str;
            return this;
        }

        public Builder has_ai_search_summary(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_ai_search_summary = bool.booleanValue();
            return this;
        }

        public Builder show_ai_entrance(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.show_ai_entrance = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.has_ai_search_summary = this.hasAiSearchSummary;
        builder.show_ai_entrance = this.showAiEntrance;
        builder.ai_search_share_replay_schema = this.aiSearchShareReplaySchema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.hasAiSearchSummary), Boolean.valueOf(this.showAiEntrance), this.aiSearchShareReplaySchema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", has_ai_search_summary=");
        sb.append(this.hasAiSearchSummary);
        sb.append(", show_ai_entrance=");
        sb.append(this.showAiEntrance);
        if (this.aiSearchShareReplaySchema != null) {
            sb.append(", ai_search_share_replay_schema=");
            sb.append(this.aiSearchShareReplaySchema);
        }
        sb.replace(0, 2, "AiSearchStruct{");
        sb.append('}');
        return sb.toString();
    }

    public AiSearchStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasAiSearchSummary = z;
        this.showAiEntrance = parcel.readByte() != 0;
        this.aiSearchShareReplaySchema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AiSearchStruct)) {
            return false;
        }
        AiSearchStruct aiSearchStruct = (AiSearchStruct) obj;
        if (unknownFields().equals(aiSearchStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.hasAiSearchSummary), Boolean.valueOf(aiSearchStruct.hasAiSearchSummary)) && Internal.equals(Boolean.valueOf(this.showAiEntrance), Boolean.valueOf(aiSearchStruct.showAiEntrance)) && Internal.equals(this.aiSearchShareReplaySchema, aiSearchStruct.aiSearchShareReplaySchema)) {
            return true;
        }
        return false;
    }

    public AiSearchStruct(Boolean bool, Boolean bool2, String str) {
        this(bool, bool2, str, ByteString.EMPTY);
    }

    public AiSearchStruct(Boolean bool, Boolean bool2, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.hasAiSearchSummary = bool.booleanValue();
        this.showAiEntrance = bool2.booleanValue();
        this.aiSearchShareReplaySchema = str;
    }
}
