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
import com.ss.android.ugc.aweme.sticker.data.HashtagStruct;
import com.ss.android.ugc.aweme.sticker.data.MentionStruct;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class TextInteractionStickerStruct extends Message<TextInteractionStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("hashtag_info")
    @WireField(adapter = "com.ss.android.ugc.aweme.sticker.data.HashtagStruct#ADAPTER", tag = 4)
    public HashtagStruct hashtagInfo;

    @SerializedName("hotspot_info")
    @WireField(adapter = "com.ss.ugc.aweme.HotspotInfoStruct#ADAPTER", tag = 5)
    public HotspotInfoStruct hotspotInfo;

    @SerializedName("index")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 2)
    public int index;

    @SerializedName("mention_info")
    @WireField(adapter = "com.ss.android.ugc.aweme.sticker.data.MentionStruct#ADAPTER", tag = 3)
    public MentionStruct mentionInfo;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int type;
    public static final Parcelable.Creator<TextInteractionStickerStruct> CREATOR = new C445510HSg(TextInteractionStickerStruct.class);
    public static final ProtoAdapter<TextInteractionStickerStruct> ADAPTER = new ProtoAdapter_TextInteractionStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeInt(this.index);
        parcel.writeParcelable(this.mentionInfo, i);
        parcel.writeParcelable(this.hashtagInfo, i);
        parcel.writeParcelable(this.hotspotInfo, i);
    }

    public static final class ProtoAdapter_TextInteractionStickerStruct extends ProtoAdapter<TextInteractionStickerStruct> {
        public ProtoAdapter_TextInteractionStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, TextInteractionStickerStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TextInteractionStickerStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.hotspot_info(HotspotInfoStruct.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.hashtag_info(HashtagStruct.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.mention_info(MentionStruct.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.index(ProtoAdapter.INT32.decode(protoReader));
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
        public int encodedSize(TextInteractionStickerStruct textInteractionStickerStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(textInteractionStickerStruct.type)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(textInteractionStickerStruct.index)) + MentionStruct.ADAPTER.encodedSizeWithTag(3, textInteractionStickerStruct.mentionInfo) + HashtagStruct.ADAPTER.encodedSizeWithTag(4, textInteractionStickerStruct.hashtagInfo) + HotspotInfoStruct.ADAPTER.encodedSizeWithTag(5, textInteractionStickerStruct.hotspotInfo) + textInteractionStickerStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, TextInteractionStickerStruct textInteractionStickerStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(textInteractionStickerStruct.type));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(textInteractionStickerStruct.index));
            MentionStruct.ADAPTER.encodeWithTag(protoWriter, 3, textInteractionStickerStruct.mentionInfo);
            HashtagStruct.ADAPTER.encodeWithTag(protoWriter, 4, textInteractionStickerStruct.hashtagInfo);
            HotspotInfoStruct.ADAPTER.encodeWithTag(protoWriter, 5, textInteractionStickerStruct.hotspotInfo);
            protoWriter.writeBytes(textInteractionStickerStruct.unknownFields());
        }
    }

    public TextInteractionStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<TextInteractionStickerStruct, Builder> {
        public HashtagStruct hashtag_info;
        public HotspotInfoStruct hotspot_info;
        public int index;
        public MentionStruct mention_info;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public TextInteractionStickerStruct build() {
            return new TextInteractionStickerStruct(Integer.valueOf(this.type), Integer.valueOf(this.index), this.mention_info, this.hashtag_info, this.hotspot_info, buildUnknownFields());
        }

        public Builder hashtag_info(HashtagStruct hashtagStruct) {
            this.hashtag_info = hashtagStruct;
            return this;
        }

        public Builder hotspot_info(HotspotInfoStruct hotspotInfoStruct) {
            this.hotspot_info = hotspotInfoStruct;
            return this;
        }

        public Builder mention_info(MentionStruct mentionStruct) {
            this.mention_info = mentionStruct;
            return this;
        }

        public Builder index(Integer num) {
            if (num == null) {
                return this;
            }
            this.index = num.intValue();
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

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), Integer.valueOf(this.index), this.mentionInfo, this.hashtagInfo, this.hotspotInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.index = this.index;
        builder.mention_info = this.mentionInfo;
        builder.hashtag_info = this.hashtagInfo;
        builder.hotspot_info = this.hotspotInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", index=");
        sb.append(this.index);
        if (this.mentionInfo != null) {
            sb.append(", mention_info=");
            sb.append(this.mentionInfo);
        }
        if (this.hashtagInfo != null) {
            sb.append(", hashtag_info=");
            sb.append(this.hashtagInfo);
        }
        if (this.hotspotInfo != null) {
            sb.append(", hotspot_info=");
            sb.append(this.hotspotInfo);
        }
        sb.replace(0, 2, "TextInteractionStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public TextInteractionStickerStruct(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.index = parcel.readInt();
        this.mentionInfo = (MentionStruct) parcel.readParcelable(MentionStruct.class.getClassLoader());
        this.hashtagInfo = (HashtagStruct) parcel.readParcelable(HashtagStruct.class.getClassLoader());
        this.hotspotInfo = (HotspotInfoStruct) parcel.readParcelable(HotspotInfoStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TextInteractionStickerStruct)) {
            return false;
        }
        TextInteractionStickerStruct textInteractionStickerStruct = (TextInteractionStickerStruct) obj;
        if (unknownFields().equals(textInteractionStickerStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(textInteractionStickerStruct.type)) && Internal.equals(Integer.valueOf(this.index), Integer.valueOf(textInteractionStickerStruct.index)) && Internal.equals(this.mentionInfo, textInteractionStickerStruct.mentionInfo) && Internal.equals(this.hashtagInfo, textInteractionStickerStruct.hashtagInfo) && Internal.equals(this.hotspotInfo, textInteractionStickerStruct.hotspotInfo)) {
            return true;
        }
        return false;
    }

    public TextInteractionStickerStruct(Integer num, Integer num2, MentionStruct mentionStruct, HashtagStruct hashtagStruct, HotspotInfoStruct hotspotInfoStruct) {
        this(num, num2, mentionStruct, hashtagStruct, hotspotInfoStruct, ByteString.EMPTY);
    }

    public TextInteractionStickerStruct(Integer num, Integer num2, MentionStruct mentionStruct, HashtagStruct hashtagStruct, HotspotInfoStruct hotspotInfoStruct, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.index = num2.intValue();
        this.mentionInfo = mentionStruct;
        this.hashtagInfo = hashtagStruct;
        this.hotspotInfo = hotspotInfoStruct;
    }
}
